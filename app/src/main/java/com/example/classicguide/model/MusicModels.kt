package com.example.classicguide.model

import androidx.annotation.DrawableRes

enum class EraType(
    val title: String,
    val period: String,
    val oneLineSummary: String
) {
    BAROQUE(
        title = "바로크",
        period = "1600–1750",
        oneLineSummary = "바로크 — 화려한 장식과 대위법이 빚어낸 웅장한 건축미"
    ),
    CLASSICAL(
        title = "고전주의",
        period = "1750–1820",
        oneLineSummary = "고전주의 — 균형과 질서, 명확한 형식미의 시대"
    ),
    EARLY_ROMANTIC(
        title = "전기 낭만",
        period = "1820–1850",
        oneLineSummary = "전기 낭만 — 개인의 감정과 서정, 피아노 시인의 탄생"
    ),
    LATE_ROMANTIC(
        title = "후기 낭만",
        period = "1850–1910",
        oneLineSummary = "후기 낭만 — 거대한 오케스트라와 극적인 서사의 정점"
    )
}

data class RelationTag(
    val label: String,
    val targetComposerId: String? = null
)

data class Piece(
    val id: String,
    val title: String,
    val genre: String,
    val duration: String,
    val youtubeId: String,
    val orchestra: String,
    val description: String,
    val listeningGuide: String,
    val embeddable: Boolean = true
)

data class Composer(
    val id: String,
    val era: EraType,
    val name: String,
    val englishName: String,
    val lifespan: String,
    val tagline: String,
    @DrawableRes val portraitRes: Int,
    val musicalColors: List<String>,
    val episode: String,
    val relations: List<RelationTag>,
    val pieces: List<Piece>
)
