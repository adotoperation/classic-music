package com.example.classicguide.data

import android.content.Context
import java.text.Normalizer
import com.example.classicguide.R
import com.example.classicguide.model.Composer
import com.example.classicguide.model.EraType
import com.example.classicguide.model.Piece
import com.example.classicguide.model.RelationTag

object SampleMusicRepository {

    private var loadedComposers: List<Composer> = emptyList()
    private val eraMetaMap = mutableMapOf<EraType, Pair<String, String>>()

    fun ensureLoaded(context: Context) {
        if (loadedComposers.isNotEmpty()) return
        val jsonEras = ComposerRepository.load(context)

        val tempList = mutableListOf<Triple<EraType, String, JsonComposer>>()
        jsonEras.forEach { jsonEra ->
            val eraType = mapEraType(jsonEra.era)
            eraMetaMap[eraType] = jsonEra.period to jsonEra.description
            jsonEra.composers.forEach { jc ->
                tempList.add(Triple(eraType, slugify(jc.nameOriginal), jc))
            }
        }

        // 연결고리 문장에서 다른 작곡가 이름을 찾아 이동 가능한 태그 생성
        val nameKeywords = tempList.map { (_, id, jc) ->
            val shortName = jc.nameKo.substringAfterLast(" ")
            Triple(id, jc.nameKo, shortName)
        }

        loadedComposers = tempList.map { (eraType, id, jc) ->
            val relations = nameKeywords
                .filter { (otherId, fullName, shortName) ->
                    otherId != id && (
                        jc.connection.contains(fullName) ||
                            (shortName.length >= 2 && jc.connection.contains(shortName))
                        )
                }
                .map { (otherId, fullName, _) ->
                    RelationTag(label = fullName, targetComposerId = otherId)
                }
                .distinctBy { it.targetComposerId }

            Composer(
                id = id,
                era = eraType,
                name = jc.nameKo,
                englishName = jc.nameOriginal,
                lifespan = "${jc.birth}~${jc.death}",
                tagline = jc.musicColor.firstOrNull().orEmpty(),
                portraitRes = portraitFor(id),
                musicalColors = jc.musicColor,
                episode = jc.episode,
                connectionText = jc.connection,
                relations = relations,
                pieces = jc.works.mapIndexed { idx, w ->
                    val displayTitle = if (w.catalog.isNotBlank()) {
                        "${w.titleKo} (${w.catalog})"
                    } else {
                        w.titleKo
                    }
                    Piece(
                        id = "$id-${idx + 1}",
                        title = displayTitle,
                        titleOriginal = w.titleOriginal,
                        catalog = w.catalog,
                        youtubeId = extractYoutubeId(w.youtubeUrl),
                        youtubeTitle = w.youtubeTitle,
                        youtubeUrl = w.youtubeUrl,
                        orchestra = w.youtubeChannel,
                        description = w.description
                    )
                }
            )
        }
    }

    fun getEraPeriod(era: EraType): String =
        eraMetaMap[era]?.first ?: era.period

    fun getEraDescription(era: EraType): String =
        eraMetaMap[era]?.second ?: era.oneLineSummary

    fun getByEra(era: EraType): List<Composer> =
        loadedComposers.filter { it.era == era }

    fun getById(id: String): Composer? =
        loadedComposers.find { it.id == id }

    fun getAllPiecesWithComposer(): List<Pair<Composer, Piece>> =
        loadedComposers.flatMap { composer ->
            composer.pieces.map { piece -> composer to piece }
        }

    private fun mapEraType(eraName: String): EraType = when (eraName.trim()) {
        "바로크" -> EraType.BAROQUE
        "고전주의" -> EraType.CLASSICAL
        "전기 낭만주의", "전기 낭만" -> EraType.EARLY_ROMANTIC
        "후기 낭만주의", "후기 낭만" -> EraType.LATE_ROMANTIC
        "근대" -> EraType.MODERN
        else -> EraType.MODERN
    }

    private fun slugify(nameOriginal: String): String =
        Normalizer.normalize(nameOriginal, Normalizer.Form.NFD)
            .replace(Regex("\\p{InCombiningDiacriticalMarks}+"), "")
            .lowercase()
            .replace(Regex("[^a-z0-9]+"), "_")
            .trim('_')

    private fun extractYoutubeId(url: String): String {
        val match = Regex("[?&]v=([a-zA-Z0-9_-]{11})").find(url)
        return match?.groupValues?.getOrNull(1) ?: ""
    }

    private fun portraitFor(id: String): Int? = when (id) {
        "claudio_monteverdi" -> R.drawable.portrait_claudio_monteverdi
        "henry_purcell" -> R.drawable.portrait_purcell
        "johann_pachelbel" -> R.drawable.portrait_johann_pachelbel
        "antonio_vivaldi" -> R.drawable.portrait_vivaldi
        "georg_friedrich_handel" -> R.drawable.portrait_handel
        "johann_sebastian_bach" -> R.drawable.portrait_bach
        "domenico_scarlatti" -> R.drawable.portrait_scarlatti
        "carl_philipp_emanuel_bach" -> R.drawable.portrait_cpe_bach
        "christoph_willibald_gluck" -> R.drawable.portrait_gluck
        "franz_joseph_haydn" -> R.drawable.portrait_haydn
        "luigi_boccherini" -> R.drawable.portrait_luigi_boccherini
        "wolfgang_amadeus_mozart" -> R.drawable.portrait_mozart
        "muzio_clementi" -> R.drawable.portrait_clementi
        "ludwig_van_beethoven" -> R.drawable.portrait_beethoven
        "carl_maria_von_weber" -> R.drawable.portrait_carl_maria_von_weber
        "franz_schubert" -> R.drawable.portrait_schubert
        "hector_berlioz" -> R.drawable.portrait_hector_berlioz
        "felix_mendelssohn" -> R.drawable.portrait_felix_mendelssohn
        "frederic_chopin" -> R.drawable.portrait_chopin
        "robert_schumann" -> R.drawable.portrait_schumann
        "franz_liszt" -> R.drawable.portrait_franz_liszt
        "giuseppe_verdi" -> R.drawable.portrait_giuseppe_verdi
        "richard_wagner" -> R.drawable.portrait_richard_wagner
        "johannes_brahms" -> R.drawable.portrait_brahms
        "anton_bruckner" -> R.drawable.portrait_anton_bruckner
        "pyotr_ilyich_tchaikovsky" -> R.drawable.portrait_tchaikovsky
        "antonin_dvorak" -> R.drawable.portrait_antonin_dvorak
        "gustav_mahler" -> R.drawable.portrait_gustav_mahler
        "claude_debussy" -> R.drawable.portrait_claude_debussy
        "maurice_ravel" -> R.drawable.portrait_maurice_ravel
        "igor_stravinsky" -> R.drawable.portrait_igor_stravinsky
        "sergei_rachmaninoff" -> R.drawable.portrait_sergei_rachmaninoff
        "sergei_prokofiev" -> R.drawable.portrait_sergei_prokofiev
        "dmitri_shostakovich" -> R.drawable.portrait_dmitri_shostakovich
        "bela_bartok" -> R.drawable.portrait_bela_bartok
        else -> null
    }
}
