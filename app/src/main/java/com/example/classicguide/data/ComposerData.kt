// 클래식 음악 앱 — composers.json 읽기용 데이터 클래스와 로더
package com.example.classicguide.data

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

data class JsonEra(
    val era: String,          // 예: "바로크"
    val period: String,       // 예: "약 1600~1750"
    val description: String,  // 시대 특징 1~2문장
    val composers: List<JsonComposer>
)

data class JsonComposer(
    val nameKo: String,
    val nameOriginal: String,
    val birth: Int,
    val death: Int,
    val musicColor: List<String>, // 음악적 색깔 3줄
    val episode: String,          // 생애 에피소드
    val connection: String,       // 음악사 연결고리
    val works: List<JsonWork>
) {
    /** 예: "클라우디오 몬테베르디 (1567~1643)" */
    val displayName: String get() = "$nameKo ($birth~$death)"
}

data class JsonWork(
    val titleKo: String,
    val titleOriginal: String,
    val catalog: String,        // 작품번호. 없으면 빈 문자열일 수 있음
    val description: String,
    val youtubeTitle: String,
    val youtubeChannel: String, // 오케스트라·방송국 등 공식 채널
    val youtubeUrl: String      // 작품 전체 연주 링크
)

object ComposerRepository {

    /** assets/composers.json 을 읽어 시대 목록으로 돌려줍니다. */
    fun load(context: Context, assetName: String = "composers.json"): List<JsonEra> {
        val json = context.assets.open(assetName)
            .bufferedReader(Charsets.UTF_8)
            .use { it.readText() }
        return parse(json)
    }

    /** JSON 문자열을 직접 파싱합니다. (테스트할 때 쓰기 좋습니다) */
    fun parse(json: String): List<JsonEra> {
        val erasArray = JSONObject(json).getJSONArray("eras")
        return List(erasArray.length()) { i -> parseEra(erasArray.getJSONObject(i)) }
    }

    private fun parseEra(obj: JSONObject): JsonEra = JsonEra(
        era = obj.getString("era"),
        period = obj.getString("period"),
        description = obj.getString("description"),
        composers = obj.getJSONArray("composers").mapObjects(::parseComposer)
    )

    private fun parseComposer(obj: JSONObject): JsonComposer = JsonComposer(
        nameKo = obj.getString("nameKo"),
        nameOriginal = obj.getString("nameOriginal"),
        birth = obj.getInt("birth"),
        death = obj.getInt("death"),
        musicColor = obj.getJSONArray("musicColor").mapStrings(),
        episode = obj.getString("episode"),
        connection = obj.getString("connection"),
        works = obj.getJSONArray("works").mapObjects(::parseWork)
    )

    private fun parseWork(obj: JSONObject): JsonWork = JsonWork(
        titleKo = obj.getString("titleKo"),
        titleOriginal = obj.getString("titleOriginal"),
        catalog = obj.optString("catalog"),
        description = obj.getString("description"),
        youtubeTitle = obj.getString("youtubeTitle"),
        youtubeChannel = obj.getString("youtubeChannel"),
        youtubeUrl = obj.getString("youtubeUrl")
    )

    private fun <T> JSONArray.mapObjects(transform: (JSONObject) -> T): List<T> =
        List(length()) { i -> transform(getJSONObject(i)) }

    private fun JSONArray.mapStrings(): List<String> =
        List(length()) { i -> getString(i) }
}
