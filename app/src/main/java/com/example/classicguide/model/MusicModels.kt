package com.example.classicguide.model

import androidx.annotation.DrawableRes

enum class EraType(
    val title: String,
    val period: String,
    val oneLineSummary: String
) {
    BAROQUE(
        title = "바로크",
        period = "약 1600~1750",
        oneLineSummary = "통주저음 위에 여러 선율이 얽히는 대위법이 발달하고, 오페라와 협주곡이 태어난 시대입니다. 화려한 장식과 강한 대비로 감정을 극적으로 표현했습니다."
    ),
    CLASSICAL(
        title = "고전주의",
        period = "약 1750~1820",
        oneLineSummary = "균형과 명료함을 추구하며 소나타 형식 같은 짜임새 있는 악곡 구조가 완성된 시대입니다. 교향곡·현악사중주·피아노 소나타 등 오늘날 클래식의 기본 장르가 자리 잡았습니다."
    ),
    EARLY_ROMANTIC(
        title = "전기 낭만주의",
        period = "약 1820~1860",
        oneLineSummary = "이성보다 개인의 감정과 상상력을 앞세워, 문학에서 영감을 얻은 표제음악과 가곡·피아노 소품이 꽃핀 시대입니다. 작곡가 개인의 개성이 작품의 중심이 되었습니다."
    ),
    LATE_ROMANTIC(
        title = "후기 낭만주의",
        period = "약 1860~1910",
        oneLineSummary = "관현악 규모가 거대해지고 반음계 화성으로 감정 표현이 극한까지 확장된 시대입니다. 교향시와 악극처럼 문학·철학과 결합한 대작이 쏟아졌습니다."
    ),
    MODERN(
        title = "근대",
        period = "약 1900~1950",
        oneLineSummary = "후기 낭만주의의 거대한 감정 표현에 반발해, 인상주의의 음색, 원시주의의 리듬, 신고전주의의 명료함이 동시에 분출한 시대입니다."
    )
}

data class RelationTag(
    val label: String,
    val targetComposerId: String? = null
)

data class Piece(
    val id: String,
    val title: String,
    val titleOriginal: String = "",
    val catalog: String = "",
    val youtubeId: String,
    val youtubeTitle: String = "",
    val youtubeUrl: String = "",
    val orchestra: String,
    val description: String,
    val embeddable: Boolean = true
)

data class Composer(
    val id: String,
    val era: EraType,
    val name: String,
    val englishName: String,
    val lifespan: String,
    val tagline: String,
    @DrawableRes val portraitRes: Int? = null,
    val musicalColors: List<String>,
    val episode: String,
    val connectionText: String = "",
    val relations: List<RelationTag> = emptyList(),
    val pieces: List<Piece>
)
