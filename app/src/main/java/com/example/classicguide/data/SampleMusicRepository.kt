package com.example.classicguide.data

import com.example.classicguide.R
import com.example.classicguide.model.Composer
import com.example.classicguide.model.EraType
import com.example.classicguide.model.Piece
import com.example.classicguide.model.RelationTag

object SampleMusicRepository {

    val composers: List<Composer> = listOf(
        // ── 바로크 (8명) ──
        Composer(
            id = "bach",
            era = EraType.BAROQUE,
            name = "요한 제바스티안 바흐",
            englishName = "J. S. Bach",
            lifespan = "1685–1750",
            tagline = "서양 음악의 아버지, 수학적 정교함과 경건함",
            portraitRes = R.drawable.portrait_bach,
            musicalColors = listOf(
                "여러 성부가 독립적으로 어우러지는 대위법과 푸가의 완성자입니다.",
                "즉흥적이고 화려한 바로크 양식을 치밀한 구조 속에 녹여냈습니다.",
                "종교 음악부터 건반·현악 독주까지 후대 작곡가들의 교과서가 되었습니다."
            ),
            episode = "바흐는 젊은 시절 오르간 거장 북스테후데의 연주를 듣기 위해 무려 400km가 넘는 거리를 걸어서 여행했습니다. 원래 4주 휴가를 받았으나 4개월 만에 돌아와 교회에서 시말서를 썼다는 일화가 유명합니다.",
            relations = listOf(
                RelationTag("비발디의 협주곡을 편곡·연구한 바흐", "vivaldi"),
                RelationTag("모차르트·베토벤의 대위법 스승", "beethoven")
            ),
            pieces = listOf(
                Piece(
                    id = "bach-1",
                    title = "G선상의 아리아 (관현악 모음곡 3번 BWV 1068 중)",
                    genre = "관현악 모음곡",
                    duration = "22:10",
                    youtubeId = "oqU4rF_ysQo",
                    orchestra = "Netherlands Bach Society",
                    description = "현악기의 차분하고 우아한 선율이 돋보이는 바흐의 대표 입문곡입니다.",
                    listeningGuide = "도입부의 장엄한 서곡 뒤 이어지는 2악장 아리아의 느리고 따뜻한 현악 선율에 몸을 맡겨 보세요."
                ),
                Piece(
                    id = "bach-2",
                    title = "토카타와 푸가 D단조 (BWV 565)",
                    genre = "오르간",
                    duration = "9:15",
                    youtubeId = "Pi0IuyTS_ic",
                    orchestra = "Netherlands Bach Society",
                    description = "강렬한 파이프오르간 화음으로 시작하는 극적인 명곡입니다.",
                    listeningGuide = "첫 10초 만에 귀를 사로잡는 강렬한 오르간 하강 음형과 공간감 넘치는 울림이 핵심입니다."
                ),
                Piece(
                    id = "bach-3",
                    title = "무반주 첼로 모음곡 1번 '프렐류드' (BWV 1007)",
                    genre = "첼로 독주",
                    duration = "18:40",
                    youtubeId = "cGnZHIY_hoQ",
                    orchestra = "Netherlands Bach Society",
                    description = "첼로 한 대만으로 깊은 울림을 만드는 친숙한 곡입니다.",
                    listeningGuide = "프렐류드 첫 마디부터 흐르는 물결 같은 아르페지오가 춤곡 악장들로 어떻게 이어지는지 느껴 보세요."
                ),
                Piece(
                    id = "bach-4",
                    title = "골드베르크 변주곡 '아리아' (BWV 988)",
                    genre = "건반 변주곡",
                    duration = "4:50",
                    youtubeId = "chQ7cbSUU-s",
                    orchestra = "Netherlands Bach Society",
                    description = "고요하고 명상적인 분위기의 건반 변주곡으로, 30개 변주의 출발점이자 종착점입니다.",
                    listeningGuide = "불면증에 시달리던 백작을 위해 쓰였다는 일화처럼, 한 음 한 음 고요하게 스며드는 선율에 집중해 보세요."
                ),
                Piece(
                    id = "bach-5",
                    title = "칸타타 147번 중 '예수, 인간 소망의 기쁨' (BWV 147)",
                    genre = "칸타타·합창",
                    duration = "16:20",
                    youtubeId = "h97JE4--p84",
                    orchestra = "Netherlands Bach Society",
                    description = "따뜻하고 평온한 선율로 결혼식 등에서도 자주 연주되는 축복 같은 곡입니다.",
                    listeningGuide = "오보에와 현악기가 엮어내는 유려한 셋잇단음표 반주 위로 합창이 평화롭게 흐릅니다."
                ),
                Piece(
                    id = "bach-6",
                    title = "브란덴부르크 협주곡 3번 G장조 (BWV 1048)",
                    genre = "합주 협주곡",
                    duration = "11:40",
                    youtubeId = "qr0f6t2UbOo",
                    orchestra = "Netherlands Bach Society",
                    description = "현악기들이 쉴 새 없이 주고받는 활기찬 리듬의 협주곡입니다.",
                    listeningGuide = "바이올린 3대·비올라 3대·첼로 3대가 서로 메아리치며 만들어내는 역동적인 에너지를 즐겨 보세요."
                ),
                Piece(
                    id = "bach-7",
                    title = "평균율 클라비어곡집 1권 1번 '프렐류드 C장조' (BWV 846)",
                    genre = "건반 독주",
                    duration = "4:20",
                    youtubeId = "xCqWH9bKzQE",
                    orchestra = "Netherlands Bach Society",
                    description = "물 흐르듯 맑은 아르페지오가 이어지는 피아노·건반 입문 명곡입니다.",
                    listeningGuide = "단순한 화음 분산화음이 미묘하게 조바꿈하며 빚어내는 투명한 색채 변화를 들어보세요."
                ),
                Piece(
                    id = "bach-8",
                    title = "두 대의 바이올린을 위한 협주곡 D단조 (BWV 1043)",
                    genre = "바이올린 협주곡",
                    duration = "15:10",
                    youtubeId = "ILKJcsET-NM",
                    orchestra = "Netherlands Bach Society",
                    description = "두 대의 바이올린이 팽팽하게 대화를 나누는 1악장이 백미인 협주곡입니다.",
                    listeningGuide = "두 독주 바이올린이 서로 쫓고 쫓기며 대위법적 대화를 나누는 1악장과 2악장의 서정미를 비교해 보세요."
                ),
                Piece(
                    id = "bach-9",
                    title = "관현악 모음곡 2번 중 '바디네리' (BWV 1067)",
                    genre = "플루트·관현악",
                    duration = "20:30",
                    youtubeId = "x8Rv9ppP6A8",
                    orchestra = "Netherlands Bach Society",
                    description = "플루트의 경쾌하고 재치 있는 독주가 돋보이는 짧은 곡(모음곡 마지막 악장)입니다.",
                    listeningGuide = "'장난'이라는 뜻의 제목처럼 플루트가 경쾌하게 뛰어노는 마지막 바디네리 악장을 기다려 보세요."
                ),
                Piece(
                    id = "bach-10",
                    title = "무반주 바이올린 파르티타 2번 중 '샤콘느' (BWV 1004)",
                    genre = "바이올린 독주",
                    duration = "29:15",
                    youtubeId = "44Wz92zQe04",
                    orchestra = "Netherlands Bach Society",
                    description = "바이올린 독주곡의 정점으로 꼽히는 장엄한 걸작입니다.",
                    listeningGuide = "단 4줄의 현만으로 오케스트라 같은 웅장한 비극과 구원을 그려내는 마지막 샤콘느 악장에 빠져보세요."
                )
            )
        ),
        Composer(
            id = "handel",
            era = EraType.BAROQUE,
            name = "게오르크 프리드리히 헨델",
            englishName = "G. F. Handel",
            lifespan = "1685–1759",
            tagline = "웅장한 합창과 극적인 선율의 오라토리오·오페라 거장",
            portraitRes = R.drawable.portrait_handel,
            musicalColors = listOf(
                "웅장한 합창과 극적인 선율이 돋보이는 오라토리오·오페라의 거장입니다.",
                "이탈리아의 화려한 성악 양식과 독일의 대위법, 영국의 합창 전통을 하나로 결합했습니다.",
                "대중의 취향을 정확히 읽어낸 극장 흥행사이자 화려한 관현악의 대가입니다."
            ),
            episode = "어린 시절 법률가가 되길 바랐던 아버지의 반대로 다락방에 작은 건반 악기를 숨겨두고 밤마다 몰래 연습했다는 일화가 전해집니다. 훗날 영국으로 건너가 큰 성공을 거두었고, 영국의 국민적 작곡가로 추앙받으며 웨스트민스터 사원에 안장되었습니다.",
            relations = listOf(
                RelationTag("바흐와 같은 해(1685년)에 태어났지만 평생 한 번도 만나지 못한 헨델", "bach"),
                RelationTag("스카를라티와 로마에서 건반 대결을 펼친 동갑내기", "scarlatti"),
                RelationTag("하이든·모차르트에게 큰 감명을 준 오라토리오", "mozart")
            ),
            pieces = listOf(
                Piece(
                    id = "han-1",
                    title = "오라토리오 《메시아》 중 '할렐루야' (HWV 56)",
                    genre = "오라토리오·합창",
                    duration = "4:15",
                    youtubeId = "fe64B-wBg-U",
                    orchestra = "WDR Sinfonieorchester · Rundfunkchor",
                    description = "웅장한 합창과 오케스트라가 어우러지는 최고의 클라이맥스입니다.",
                    listeningGuide = "초연 당시 국왕이 감동해 자리에서 일어났다는 일화처럼 웅장하게 치솟는 '할렐루야' 합창을 느껴 보세요."
                ),
                Piece(
                    id = "han-2",
                    title = "수상 음악 모음곡 중 '알라 혼파이프' (HWV 349)",
                    genre = "관현악 모음곡",
                    duration = "52:00",
                    youtubeId = "r7Ki-lH2ZdE",
                    orchestra = "Berliner Philharmoniker",
                    description = "템스강 뱃놀이용으로 작곡된 화려하고 축제 같은 금관 선율입니다.",
                    listeningGuide = "물 위에서도 멀리 울려 퍼지도록 편성된 호른과 트럼펫의 경쾌한 '알라 혼파이프'를 기다려 보세요."
                ),
                Piece(
                    id = "han-3",
                    title = "왕궁의 불꽃놀이 서곡 (HWV 351)",
                    genre = "관현악",
                    duration = "21:30",
                    youtubeId = "x5Ek5uJLI3U",
                    orchestra = "hr-Sinfonieorchester",
                    description = "대규모 관악기와 타악기가 뿜어내는 장대한 야외 음악입니다.",
                    listeningGuide = "트럼펫과 호른, 팀파니가 어우러져 왕실 축제의 화려한 불꽃을 소리로 터뜨리는 서곡을 들어보세요."
                ),
                Piece(
                    id = "han-4",
                    title = "오페라 《리날도》 중 '울게 하소서(Lascia ch'io pianga)' (HWV 7)",
                    genre = "오페라 아리아",
                    duration = "4:35",
                    youtubeId = "E6lV3nKg-nc",
                    orchestra = "Deutsche Grammophon (Sonya Yoncheva)",
                    description = "애절하고 느린 선율이 깊은 여운을 남기는 아리아입니다.",
                    listeningGuide = "느린 사라방드 리듬 위에서 자유를 갈망하며 절절하게 호소하는 소프라노 선율에 귀 기울여 보세요."
                ),
                Piece(
                    id = "han-5",
                    title = "오페라 《세르세》 중 '라르고(Ombra mai fu)' (HWV 40)",
                    genre = "오페라 아리아",
                    duration = "3:20",
                    youtubeId = "GQocMNvBSp4",
                    orchestra = "Deutsche Grammophon (Rolando Villazón)",
                    description = "나무 그늘의 고마움을 노래한 온화하고 품격 있는 아리아입니다.",
                    listeningGuide = "플라타너스 나무 아래서 부르는 평온하고 기품 있는 첫 성악 선율의 울림을 느껴 보세요."
                ),
                Piece(
                    id = "han-6",
                    title = "하프시코드 모음곡 4번 중 '사라방드' (HWV 437)",
                    genre = "현악·건반 춤곡",
                    duration = "4:10",
                    youtubeId = "xOLQd_pUbxs",
                    orchestra = "Voices of Music",
                    description = "영화 《배리 린든》에도 쓰인 비장하고 묵직한 춤곡입니다.",
                    listeningGuide = "느린 3박자의 둘째 박자에 강세가 실리며 만들어내는 비장하고 묵직한 긴장감을 감상해 보세요."
                )
            )
        ),
        Composer(
            id = "vivaldi",
            era = EraType.BAROQUE,
            name = "안토니오 비발디",
            englishName = "Antonio Vivaldi",
            lifespan = "1678–1741",
            tagline = "붉은 사제, 계절과 자연을 그린 협주곡의 선구자",
            portraitRes = R.drawable.portrait_vivaldi,
            musicalColors = listOf(
                "독주 악기와 오케스트라가 대화를 주고받는 3악장 협주곡 형식을 확립했습니다.",
                "강렬한 리듬감과 선명한 멜로디로 누구나 직관적으로 즐길 수 있는 음악을 썼습니다.",
                "계절, 폭풍, 새소리 같은 자연의 풍경을 소리로 생생하게 묘사한 표제 음악의 선구자입니다."
            ),
            episode = "붉은 머리카락 때문에 '붉은 사제(Il Prete Rosso)'라는 별명으로 불렸습니다. 사제 서품을 받았으나 지병인 천식 때문에 미사를 집전하기 어려워지자, 베네치아의 피에타 자선원(고아원)에서 소녀들에게 음악을 가르치며 500여 곡에 달하는 협주곡을 쏟아냈습니다.",
            relations = listOf(
                RelationTag("코렐리의 현악 기법을 발전시킨 비발디", "corelli"),
                RelationTag("비발디의 협주곡을 편곡하며 공부한 바흐", "bach")
            ),
            pieces = listOf(
                Piece(
                    id = "viv-1",
                    title = "바이올린 협주곡 《사계》 중 '봄' 1악장 (RV 269)",
                    genre = "바이올린 협주곡",
                    duration = "10:15",
                    youtubeId = "0FP9N2SbWn4",
                    orchestra = "Netherlands Bach Society",
                    description = "새소리와 시냇물을 묘사한 가장 친숙한 바로크 곡입니다.",
                    listeningGuide = "1악장에서 독주 바이올린이 지저귀는 새소리를 흉내 내고, 갑자기 소나기가 쏟아지는 장면을 찾아보세요."
                ),
                Piece(
                    id = "viv-2",
                    title = "바이올린 협주곡 《사계》 중 '겨울' 1악장 (RV 297)",
                    genre = "바이올린 협주곡",
                    duration = "9:10",
                    youtubeId = "31tkGPvdMjs",
                    orchestra = "Netherlands Bach Society",
                    description = "매서운 겨울바람을 연상시키는 날카롭고 긴장감 넘치는 연주입니다.",
                    listeningGuide = "1악장 시작부터 추위에 이를 덜덜 떠는 듯한 스타카토 현악 리듬이 긴장감을 만듭니다."
                ),
                Piece(
                    id = "viv-3",
                    title = "바이올린 협주곡 《사계》 중 '여름' 3악장 (RV 315)",
                    genre = "바이올린 협주곡",
                    duration = "10:30",
                    youtubeId = "_xyn5MQrIvU",
                    orchestra = "Classical Archive",
                    description = "여름 폭풍우가 몰아치는 듯한 강렬하고 빠른 속도감이 압권인 곡입니다.",
                    listeningGuide = "3악장 '프레스토'에서 우박과 천둥이 몰아치듯 폭주하는 현악기들의 빠른 패시지를 들어보세요."
                ),
                Piece(
                    id = "viv-4",
                    title = "두 대의 첼로를 위한 협주곡 G단조 (RV 531)",
                    genre = "첼로 협주곡",
                    duration = "11:05",
                    youtubeId = "7BbpNukE8yY",
                    orchestra = "Stéphane Tétreault Ensemble",
                    description = "두 첼로의 묵직하고 격정적인 호흡이 돋보이는 곡입니다.",
                    listeningGuide = "두 대의 첼로가 반주 없이 단둘이 격정적으로 대화를 시작하는 1악장 도입부가 강렬합니다."
                ),
                Piece(
                    id = "viv-5",
                    title = "글로리아 D장조 중 1곡 'Gloria in excelsis Deo' (RV 589)",
                    genre = "합창",
                    duration = "2:25",
                    youtubeId = "RMHguvZPcZ8",
                    orchestra = "Voices of Music",
                    description = "밝고 힘찬 합창으로 시작하는 비발디의 대표 종교 음악입니다.",
                    listeningGuide = "트럼펫과 오보에가 합창과 어우러지는 첫 악장의 축제 분위기를 즐겨 보세요."
                )
            )
        ),
        Composer(
            id = "corelli",
            era = EraType.BAROQUE,
            name = "아르칸젤로 코렐리",
            englishName = "Arcangelo Corelli",
            lifespan = "1653–1713",
            tagline = "합주 협주곡의 완성자이자 전 유럽 바이올린의 스승",
            portraitRes = R.drawable.portrait_corelli,
            musicalColors = listOf(
                "소수의 독주 악기군과 전체 합주단이 대비를 이루는 '합주 협주곡' 양식을 완성했습니다.",
                "과격한 기교보다 우아하고 균형 잡힌 바이올린 선율을 중시했습니다.",
                "이탈리아 현악 음악의 표준을 세워 전 유럽 바이올린 연주자들의 스승이 되었습니다."
            ),
            episode = "고집스러울 정도로 완벽주의를 추구해 평생 공식 출판한 작품집이 6개(Op. 1~6)뿐입니다. 말년에 나폴리 연주회에서 낯선 고음 패시지를 초견으로 연주하다 실수를 한 뒤, 큰 충격을 받아 은퇴했다는 이야기가 전해집니다.",
            relations = listOf(
                RelationTag("비발디에게 직접적인 영향을 준 스승", "vivaldi"),
                RelationTag("헨델에게 이탈리아 현악 양식을 전수", "handel")
            ),
            pieces = listOf(
                Piece(
                    id = "cor-1",
                    title = "합주 협주곡 Op.6 No.8 '크리스마스 협주곡' (전곡)",
                    genre = "합주 협주곡",
                    duration = "14:45",
                    youtubeId = "DV5hkE_D_q4",
                    orchestra = "Voices of Music",
                    description = "성탄절 전야 미사를 위해 쓰인 작품으로, 독주 트리오와 현악 합주단이 주고받는 음향이 포근합니다.",
                    listeningGuide = "마지막 악장 '파스토랄레'에서 들리는 고요하고 따뜻한 성탄절 밤의 정취를 느껴 보세요."
                ),
                Piece(
                    id = "cor-2",
                    title = "라 폴리아 (La Follia) Op.5 No.12 (전곡)",
                    genre = "실내악·변주곡",
                    duration = "11:20",
                    youtubeId = "sRKy0nAXDsY",
                    orchestra = "Voices of Music",
                    description = "포르투갈 민속 춤곡 '폴리아' 선율을 바탕으로 20여 개의 화려한 변주를 쌓아 올린 바로크 현악 명곡입니다.",
                    listeningGuide = "단순한 춤곡 주제가 점차 화려하고 격정적인 바이올린 변주로 발전하는 과정을 따라가 보세요."
                )
            )
        ),
        Composer(
            id = "purcell",
            era = EraType.BAROQUE,
            name = "헨리 퍼셀",
            englishName = "Henry Purcell",
            lifespan = "1659–1695",
            tagline = "영국 바로크의 별, 깊은 비극미와 극적 긴장감",
            portraitRes = R.drawable.portrait_purcell,
            musicalColors = listOf(
                "영어 가사의 억양과 리듬을 음악에 가장 자연스럽게 녹여낸 영국 바로크의 거장입니다.",
                "반음계적 화성과 불협화음을 과감히 사용해 깊은 비극미와 극적 긴장감을 표현했습니다.",
                "오페라, 극음악, 교회 음악, 왕실 행사 음악까지 모든 장르를 두루 아울렀습니다."
            ),
            episode = "어린 시절부터 웨스트민스터 사원 성가대와 왕실 예배당에서 활동한 신동이었으나 36세에 요절했습니다. 그가 세상을 떠난 뒤 영국에서는 약 200년 동안 그에 필적할 자국 출신 대작곡가가 나오지 못했다는 평가를 받습니다.",
            relations = listOf(
                RelationTag("20세기 벤자민 브리튼이 오마주한 '압델라제르' 주제"),
                RelationTag("영국 바로크의 선구자 → 헨델로 이어진 계보", "handel")
            ),
            pieces = listOf(
                Piece(
                    id = "pur-1",
                    title = "오페라 《디도와 아이네아스》 중 '디도의 탄식'",
                    genre = "오페라 아리아",
                    duration = "4:20",
                    youtubeId = "-H--Z9UzQYE",
                    orchestra = "Voices of Music",
                    description = "반복되는 저음 위에서 흐르는 비극적이고 아름다운 아리아입니다.",
                    listeningGuide = "저음 현악기가 반음계로 천천히 하강하는 그라운드 베이스 위에서 펼쳐지는 깊은 슬픔을 느껴 보세요."
                ),
                Piece(
                    id = "pur-2",
                    title = "극음악 《압델라제르》 중 '론도'",
                    genre = "관현악",
                    duration = "2:15",
                    youtubeId = "VVivtti-n-w",
                    orchestra = "Voices of Music",
                    description = "영화 《오만과 편견》 등에도 등장한 웅장하고 고풍스러운 춤곡입니다.",
                    listeningGuide = "고악기 앙상블이 들려주는 당당하고 우아한 현악 론도 선율을 감상해 보세요."
                ),
                Piece(
                    id = "pur-3",
                    title = "세미오페라 《아서 왕》 중 '차가운 정령의 노래(Cold Song)'",
                    genre = "오페라 아리아",
                    duration = "3:40",
                    youtubeId = "jlCVwzVM4LQ",
                    orchestra = "Erato / Warner Classics (Jakub Józef Orliński)",
                    description = "추위에 떨며 노래하는 듯한 스타카토가 인상적인 곡입니다.",
                    listeningGuide = "얼어붙은 정령이 몸을 떨며 한 음씩 끊어 부르는 독특한 리듬과 반음계 화성이 압권입니다."
                )
            )
        ),
        Composer(
            id = "telemann",
            era = EraType.BAROQUE,
            name = "게오르크 필리프 텔레만",
            englishName = "G. P. Telemann",
            lifespan = "1681–1767",
            tagline = "3,000여 곡을 남긴 다작의 거장, 우아한 갈랑 양식",
            portraitRes = R.drawable.portrait_telemann,
            musicalColors = listOf(
                "3,000여 곡에 달하는 방대한 작품을 남긴 서양 음악사 손꼽히는 다작의 거장입니다.",
                "무거운 대위법보다 가볍고 산뜻하며 듣기 편한 우아한 양식(갈랑 양식)을 선도했습니다.",
                "독일·프랑스·이탈리아 양식은 물론 폴란드 민속 음악까지 폭넓게 수용했습니다."
            ),
            episode = "어머니가 음악을 반대해 악기를 모두 압수당하자 몰래 악보를 베껴 쓰며 독학으로 작곡을 익혔습니다. 생전에는 바흐보다 인기가 훨씬 높아서, 라이프치히 성 토마스 교회 음악감독 자리를 1순위로 제안받았으나 거절했고 그 덕분에 바흐가 임용되었습니다.",
            relations = listOf(
                RelationTag("바흐의 절친이자 C.P.E. 바흐의 대부였던 텔레만", "bach"),
                RelationTag("헨델과도 평생 우정을 나눈 음악적 동지", "handel")
            ),
            pieces = listOf(
                Piece(
                    id = "tel-1",
                    title = "비올라 협주곡 G장조 (TWV 51:G9)",
                    genre = "비올라 협주곡",
                    duration = "14:20",
                    youtubeId = "gFGP8ZjQViY",
                    orchestra = "hr-Sinfonieorchester",
                    description = "역사상 최초의 비올라 협주곡으로 꼽히며 따뜻하고 온화한 음색이 매력적입니다.",
                    listeningGuide = "비올라 특유의 따뜻하고 중후한 음색이 오케스트라와 주고받는 산뜻한 대화를 들어보세요."
                ),
                Piece(
                    id = "tel-2",
                    title = "관현악 모음곡 '물의 음악(함부르크의 밀물과 썰물)' (TWV 55:C3)",
                    genre = "관현악 모음곡",
                    duration = "3:10",
                    youtubeId = "oTJHO3bsOss",
                    orchestra = "Deutsche Grammophon (Musica Antiqua Köln)",
                    description = "강물의 흐름과 신화 속 장면을 묘사한 유쾌한 모음곡입니다.",
                    listeningGuide = "물결이 일렁이듯 유쾌하게 흐르는 바로크 관현악의 생생한 표제 묘사를 즐겨 보세요."
                ),
                Piece(
                    id = "tel-3",
                    title = "트럼펫 협주곡 D장조 (TWV 51:D7)",
                    genre = "트럼펫 협주곡",
                    duration = "2:50",
                    youtubeId = "_YQyg1YU_j8",
                    orchestra = "Deutsche Grammophon (Friedemann Immer)",
                    description = "맑고 화려한 트럼펫의 고음 기교가 돋보이는 밝은 협주곡입니다.",
                    listeningGuide = "밸브 없는 바로크 내추럴 트럼펫이 뿜어내는 눈부신 고음의 화려함을 감상해 보세요."
                )
            )
        ),
        Composer(
            id = "rameau",
            era = EraType.BAROQUE,
            name = "장필리프 라모",
            englishName = "Jean-Philippe Rameau",
            lifespan = "1683–1764",
            tagline = "근대 화성학의 아버지, 프랑스 바로크의 우아한 색채",
            portraitRes = R.drawable.portrait_rameau,
            musicalColors = listOf(
                "오늘날 우리가 배우는 근대 화성학(화음과 코드 진행 원리)의 이론적 기초를 세웠습니다.",
                "프랑스 바로크 특유의 우아한 춤곡 리듬과 화려한 관현악 색채를 결합했습니다.",
                "클라브생(하프시코드) 독주곡에서 자연의 소리나 동물의 움직임을 재치 있게 묘사했습니다."
            ),
            episode = "40대까지는 주로 음악 이론가와 오르가니스트로 살다가, 50세에 첫 오페라 《이폴리트와 아리시》를 발표하며 뒤늦게 오페라 작곡가로 대성공을 거두었습니다. 당시 보수적인 평론가들이 그의 음악이 너무 복잡하다며 격렬한 논쟁을 벌이기도 했습니다.",
            relations = listOf(
                RelationTag("드뷔시·라벨 등 프랑스 인상주의가 재발견한 라모"),
                RelationTag("근대 화성학의 이론적 토대를 세운 거장")
            ),
            pieces = listOf(
                Piece(
                    id = "ram-1",
                    title = "오페라 발레 《우아한 인도의 나라들》 중 '야만인들의 춤'",
                    genre = "관현악 모음곡",
                    duration = "29:40",
                    youtubeId = "tAd2Ro3sr54",
                    orchestra = "hr-Sinfonieorchester",
                    description = "이국적이고 역동적인 리듬이 중독성 있는 관현악 춤곡입니다.",
                    listeningGuide = "유명한 '야만인들의 춤' 대목에서 터져 나오는 박력 있는 리듬과 생동감을 만끽해 보세요."
                ),
                Piece(
                    id = "ram-2",
                    title = "클라브생 모음곡 중 '암탉(La Poule)'",
                    genre = "건반 독주",
                    duration = "5:10",
                    youtubeId = "WwuQKkq7_Ck",
                    orchestra = "Deutsche Grammophon (Bruce Liu)",
                    description = "꼬꼬댁거리는 암탉의 울음소리를 건반으로 재치 있게 흉내 낸 곡입니다.",
                    listeningGuide = "빠르게 반복되는 동음 연타로 암탉이 울고 돌아다니는 모습을 유머러스하게 표현한 부분을 찾아보세요."
                ),
                Piece(
                    id = "ram-3",
                    title = "클라브생 모음곡 중 '새들의 지저귐'",
                    genre = "건반 독주",
                    duration = "3:05",
                    youtubeId = "LSBu_joZf4M",
                    orchestra = "Deutsche Grammophon (Víkingur Ólafsson)",
                    description = "새들이 지저귀는 소리를 섬세하게 묘사한 서정적인 소품입니다.",
                    listeningGuide = "맑은 트릴과 장식음들이 숲속에서 새들이 서로 부르며 지저귀는 듯한 풍경을 그려냅니다."
                )
            )
        ),
        Composer(
            id = "scarlatti",
            era = EraType.BAROQUE,
            name = "도메니코 스카를라티",
            englishName = "Domenico Scarlatti",
            lifespan = "1685–1757",
            tagline = "555곡의 건반 소나타, 현대 피아노 기교의 개척자",
            portraitRes = R.drawable.portrait_scarlatti,
            musicalColors = listOf(
                "555곡의 단악장 건반 소나타를 통해 화려하고 입체적인 건반 연주 기교를 개척했습니다.",
                "양손 교차, 빠른 동음 연타, 도약 등 현대 피아노 기교의 원형을 일찍이 선보였습니다.",
                "스페인 궁정에서 활동하며 플라멩코와 기타 주법 같은 스페인 민속 색채를 건반에 녹여냈습니다."
            ),
            episode = "젊은 시절 로마에서 동갑내기 헨델과 건반 악기 대결을 펼쳐 하프시코드 부문 무승부(오르간은 헨델 승)를 기록할 만큼 당대 최고의 연주자였습니다. 이후 스페인 왕실의 공주를 가르치며 평생 스페인에 머물렀습니다.",
            relations = listOf(
                RelationTag("1685년생 동갑내기 헨델과 건반 대결을 펼친 스카를라티", "handel"),
                RelationTag("후대 쇼팽과 리스트의 피아노 기교에 영감", "chopin")
            ),
            pieces = listOf(
                Piece(
                    id = "sca-1",
                    title = "건반 소나타 E장조 K. 380",
                    genre = "건반 소나타",
                    duration = "4:45",
                    youtubeId = "mlOQ-RBlMWg",
                    orchestra = "Deutsche Grammophon (Daniel Barenboim)",
                    description = "우아하고 서정적인 선율 속에 스페인 궁정의 정취가 담긴 대표곡입니다.",
                    listeningGuide = "스페인 궁정 행렬을 연상시키는 화사하고 정갈한 트릴과 반복 리듬을 느껴 보세요."
                ),
                Piece(
                    id = "sca-2",
                    title = "건반 소나타 D단조 K. 9 '파스토랄레'",
                    genre = "건반 소나타",
                    duration = "3:30",
                    youtubeId = "-xvluNs-xGk",
                    orchestra = "Deutsche Grammophon (Daniel Barenboim)",
                    description = "목가적이고 차분한 분위기의 짧은 건반 소품입니다.",
                    listeningGuide = "전원적인 고요함 속에 스페인 민속 선율의 은은한 애수가 배어나는 터치를 들어보세요."
                ),
                Piece(
                    id = "sca-3",
                    title = "건반 소나타 D단조 K. 141 '토카타'",
                    genre = "건반 소나타",
                    duration = "4:00",
                    youtubeId = "nXFOX4F-KVA",
                    orchestra = "Warner Classics (Jean Rondeau)",
                    description = "빠른 동음 연타가 기타 연주처럼 화려하게 울리는 기교곡입니다.",
                    listeningGuide = "스페인 기타를 튕기는 듯한 폭발적인 동음 연타와 양손 교차 기교가 숨 돌릴 틈 없이 몰아칩니다."
                ),
                Piece(
                    id = "sca-4",
                    title = "건반 소나타 G단조 K. 30 '고양이 푸가'",
                    genre = "건반 소나타",
                    duration = "4:15",
                    youtubeId = "ebmMBvuxRkg",
                    orchestra = "Racha Arodaky",
                    description = "고양이가 건반 위를 걸어간 듯한 독특한 도약 주제가 특징인 곡입니다.",
                    listeningGuide = "기묘하게 도약하는 첫 주제가 푸가 형식으로 얽히며 빚어내는 재치 있는 흐름을 따라가 보세요."
                )
            )
        ),

        // ── 고전주의 (7명) ──
        Composer(
            id = "gluck",
            era = EraType.CLASSICAL,
            name = "크리스토프 빌리발트 글루크",
            englishName = "C. W. Gluck",
            lifespan = "1714–1787",
            tagline = "극과 음악의 조화를 이끈 고전주의 오페라 개혁가",
            portraitRes = R.drawable.portrait_gluck,
            musicalColors = listOf(
                "가수의 기교 과시용이었던 바로크 오페라를 '극과 음악이 조화를 이루는' 고전주의 오페라로 개혁했습니다.",
                "과도한 장식을 덜어내고, 누구나 공감할 수 있는 단순하고 숭고한 선율을 추구했습니다.",
                "서곡이 본편 오페라의 분위기와 직접 연결되도록 극적 구성을 체계화했습니다."
            ),
            episode = "글루크는 빈 궁정에서 오스트리아 황실 자녀들에게 음악을 가르쳤는데, 그중 한 명이 훗날 프랑스 왕비가 된 마리 앙투아네트였습니다. 글루크가 파리에서 오페라 개혁을 시도하며 보수파의 거센 반발에 부딪혔을 때, 옛 제자였던 마리 앙투아네트가 든든한 후원자가 되어주며 큰 성공을 거두었습니다.",
            relations = listOf(
                RelationTag("글루크의 오페라 개혁 정신을 이어받은 모차르트", "mozart"),
                RelationTag("후대 바그너 악극의 출발점")
            ),
            pieces = listOf(
                Piece(
                    id = "glu-1",
                    title = "오페라 《오르페오와 에우리디체》",
                    genre = "오페라",
                    duration = "5:10",
                    youtubeId = "OvxE0g4e92A",
                    orchestra = "Deutsche Grammophon (Ferenc Fricsay)",
                    description = "고전주의 오페라 개혁을 알린 대표작 (유명 아리아 '에우리디체 없이 어찌 살리오' 수록)입니다.",
                    listeningGuide = "과장된 기교 대신 진실한 비애를 담아낸 맑고 숭고한 성악 선율에 귀 기울여 보세요."
                ),
                Piece(
                    id = "glu-2",
                    title = "오페라 《알체스테》 (정령들의 춤)",
                    genre = "오페라·관현악",
                    duration = "4:05",
                    youtubeId = "rc1fJxGfVjI",
                    orchestra = "Deutsche Grammophon (Evgeny Kissin)",
                    description = "극과 음악의 통일성을 강조한 비극 오페라로, 숭고하고 절제된 고전미가 돋보입니다.",
                    listeningGuide = "서정적인 플루트·건반 선율이 빚어내는 고요하고 품격 있는 애수를 느껴 보세요."
                ),
                Piece(
                    id = "glu-3",
                    title = "오페라 《타우리스의 이피게니아》",
                    genre = "오페라",
                    duration = "4:25",
                    youtubeId = "Cg1PC86SIYs",
                    orchestra = "Deutsche Grammophon (Marc Minkowski)",
                    description = "글루크 말년의 완성도 높은 비극 걸작입니다.",
                    listeningGuide = "등장인물의 내면 갈등을 관현악 반주가 긴장감 있게 뒷받침하는 극적 구성을 감상해 보세요."
                )
            )
        ),
        Composer(
            id = "cpe_bach",
            era = EraType.CLASSICAL,
            name = "카를 필리프 에마누엘 바흐",
            englishName = "C. P. E. Bach",
            lifespan = "1714–1788",
            tagline = "아버지 바흐를 넘어 고전주의의 문을 연 다감 양식의 거장",
            portraitRes = R.drawable.portrait_cpe_bach,
            musicalColors = listOf(
                "아버지 J.S. 바흐의 무거운 대위법에서 벗어나 명쾌하고 감정 표현이 풍부한 '다감 양식'을 이끌었습니다.",
                "바로크에서 고전주의로 넘어가는 과도기에 소나타 형식의 기틀을 다진 핵심 인물입니다.",
                "갑작스러운 화성 변화와 극적인 강약 대비를 통해 이후 낭만주의적 감성의 싹까지 틔웠습니다."
            ),
            episode = "J.S. 바흐의 둘째 아들로, 프로이센의 프리드리히 대왕 궁정에서 약 28년간 쳄발로 주자로 일했습니다. 플루트 연주광이었던 왕의 보수적인 음악 취향에 맞추느라 답답함을 겪다가, 대부였던 텔레만이 세상을 떠나자 그의 뒤를 이어 함부르크 음악감독으로 자리를 옮겨 자유롭게 창작 활동을 펼쳤습니다.",
            relations = listOf(
                RelationTag("아버지 J.S. 바흐의 그늘을 벗어난 아들", "bach"),
                RelationTag("대부였던 텔레만의 뒤를 이어 함부르크 음악감독 취임", "telemann"),
                RelationTag("모차르트가 '그가 아버지이고 우리는 자식들'이라 극찬", "mozart")
            ),
            pieces = listOf(
                Piece(
                    id = "cpe-1",
                    title = "〈솔페지에토(Solfeggietto)〉 C단조 (Wq. 117/2)",
                    genre = "건반 독주",
                    duration = "1:20",
                    youtubeId = "6TNx4c3ufxE",
                    orchestra = "Deutsche Grammophon (Daniel Barenboim)",
                    description = "양손이 쉴 새 없이 교차하며 빠르게 질주하는 짧고 강렬한 건반 소품입니다.",
                    listeningGuide = "1분 남짓한 짧은 시간 동안 단음의 16분음표가 폭풍처럼 몰아치는 질주감을 느껴 보세요."
                ),
                Piece(
                    id = "cpe-2",
                    title = "플루트 협주곡 D단조 (Wq. 22)",
                    genre = "플루트 협주곡",
                    duration = "21:40",
                    youtubeId = "bDSGrQadsEM",
                    orchestra = "Württembergisches Kammerorchester (James Galway)",
                    description = "고전주의 특유의 극적인 에너지와 화려한 플루트 기교가 돋보이는 협주곡입니다.",
                    listeningGuide = "1악장 도입부부터 폭발하는 질풍노도(Sturm und Drang)의 역동적인 현악 리듬을 들어보세요."
                )
            )
        ),
        Composer(
            id = "haydn",
            era = EraType.CLASSICAL,
            name = "요제프 하이든",
            englishName = "Joseph Haydn",
            lifespan = "1732–1809",
            tagline = "교향곡과 현악 사중주의 아버지, 유머와 질서의 거장",
            portraitRes = R.drawable.portrait_haydn,
            musicalColors = listOf(
                "오늘날 우리가 아는 '4악장 교향곡'과 '현악 사중주'의 표준 형식을 확립해 '교향곡의 아버지'로 불립니다.",
                "유머와 재치가 넘치는 선율 속에 예상치 못한 강약 변화나 깜짝 효과를 즐겨 넣었습니다.",
                "안정된 형식미 속에서 밝고 낙천적이며 질서 정연한 고전주의의 미학을 완성했습니다."
            ),
            episode = "에스테르하지 후작 가문에서 30년 가까이 악장으로 일하던 시절, 여름 별궁 생활이 너무 길어져 단원들이 가족을 그리워하자 〈고별 교향곡(45번)〉을 작곡했습니다. 연주 도중 단원들이 하나둘 악보대의 촛불을 끄고 무대를 떠나 마지막엔 바이올린 두 대만 남게 만들었고, 이를 본 후작이 눈치를 채고 곧바로 휴가를 주었다는 일화가 유명합니다.",
            relations = listOf(
                RelationTag("나이를 뛰어넘어 서로 영감을 주고받은 절친 모차르트", "mozart"),
                RelationTag("하이든에게 작곡을 배운 제자 베토벤", "beethoven")
            ),
            pieces = listOf(
                Piece(
                    id = "hay-1",
                    title = "교향곡 94번 G장조 '놀람'",
                    genre = "교향곡",
                    duration = "24:10",
                    youtubeId = "ympNv3Wbv0M",
                    orchestra = "Berliner Philharmoniker",
                    description = "조용하게 흐르다 갑자기 '쾅!' 하고 터지는 화음이 유쾌한 대표 교향곡입니다.",
                    listeningGuide = "2악장에서 나긋나긋한 주제가 반복되다가 갑자기 전 오케스트라가 '쾅!' 터지는 깜짝 순간을 기다려 보세요."
                ),
                Piece(
                    id = "hay-2",
                    title = "교향곡 45번 F♯단조 '고별'",
                    genre = "교향곡",
                    duration = "26:30",
                    youtubeId = "NeMzBPFhaX8",
                    orchestra = "Karajan-Akademie der Berliner Philharmoniker",
                    description = "마지막 악장에서 연주자들이 한 명씩 무대를 퇴장하는 독특한 구성의 교향곡입니다.",
                    listeningGuide = "마지막 악장 후반부에 연주자들이 하나둘 퇴장하며 소리가 점점 여려지는 유쾌한 퍼포먼스를 감상해 보세요."
                ),
                Piece(
                    id = "hay-3",
                    title = "교향곡 101번 D장조 '시계'",
                    genre = "교향곡",
                    duration = "29:00",
                    youtubeId = "jN8sV0CPXr8",
                    orchestra = "Berliner Philharmoniker",
                    description = "시계 초침처럼 똑딱거리는 리듬 위로 우아한 선율이 흐르는 교향곡입니다.",
                    listeningGuide = "2악장 시작부터 바순과 피치카토 현악기가 '똑딱똑딱' 시계 소리를 흉내 내는 리듬을 찾아보세요."
                ),
                Piece(
                    id = "hay-4",
                    title = "현악 사중주 C장조 '황제' (Op. 76 No. 3)",
                    genre = "현악 사중주",
                    duration = "6:20",
                    youtubeId = "QUZ3AbyFAdM",
                    orchestra = "Decca / Takács Quartet",
                    description = "훗날 독일 국가의 멜로디로 쓰인 장엄하고 아름다운 변주곡이 포함된 사중주입니다.",
                    listeningGuide = "네 대의 현악기가 완벽한 균형을 이루며 주고받는 치밀하고 박진감 넘치는 앙상블을 들어보세요."
                ),
                Piece(
                    id = "hay-5",
                    title = "트럼펫 협주곡 E♭장조",
                    genre = "트럼펫 협주곡",
                    duration = "16:10",
                    youtubeId = "MOFxUMUjFEk",
                    orchestra = "hr-Sinfonieorchester",
                    description = "트럼펫 특유의 밝고 경쾌한 음색이 돋보이는 인기 협주곡입니다.",
                    listeningGuide = "눈부신 1악장 카덴차와 3악장의 경쾌하고 당당한 론도 선율이 듣는 이의 기분을 단번에 띄워 줍니다."
                ),
                Piece(
                    id = "hay-6",
                    title = "오라토리오 《천지창조》",
                    genre = "오라토리오·합창",
                    duration = "108:00",
                    youtubeId = "BszM8qtAe08",
                    orchestra = "Berliner Philharmoniker (Simon Rattle)",
                    description = "빛과 우주의 탄생을 웅장한 합창과 오케스트라로 그린 대작입니다.",
                    listeningGuide = "서곡 '혼돈의 묘사' 뒤 합창이 '빛이 있으라!'고 외치며 C장조로 폭발하는 장엄한 순간을 만나보세요."
                )
            )
        ),
        Composer(
            id = "salieri",
            era = EraType.CLASSICAL,
            name = "안토니오 살리에리",
            englishName = "Antonio Salieri",
            lifespan = "1750–1825",
            tagline = "빈 궁정의 최고 음악감독이자 베토벤·슈베르트·리스트의 스승",
            portraitRes = R.drawable.portrait_salieri,
            musicalColors = listOf(
                "이탈리아 오페라의 유려한 선율미와 빈 고전파의 세련된 관현악법을 조화시켰습니다.",
                "극장 무대의 효과를 정확히 계산한 생동감 넘치는 오페라와 협주곡을 많이 썼습니다.",
                "당대 빈 음악계의 중심에서 독일·오스트리아 음악의 성악과 교육 수준을 크게 끌어올렸습니다."
            ),
            episode = "영화 《아마데우스》로 인해 모차르트를 질투해 독살했다는 억울한 누명을 썼지만, 실제로는 당대 빈 궁정에서 가장 존경받는 최고 음악감독이자 자선 활동에 앞장선 인물이었습니다. 오히려 모차르트의 아들에게 직접 음악을 가르쳐주었을 만큼 교육열이 넘쳤고, 당대 수많은 거장들이 그의 제자였습니다.",
            relations = listOf(
                RelationTag("모차르트의 라이벌로 오해받았지만 아들을 가르친 스승", "mozart"),
                RelationTag("베토벤과 슈베르트를 모두 가르친 빈의 대스승", "beethoven")
            ),
            pieces = listOf(
                Piece(
                    id = "sal-1",
                    title = "오페라 《다나오스의 딸들》",
                    genre = "오페라",
                    duration = "128:00",
                    youtubeId = "TQ36JLVhcmU",
                    orchestra = "Slovak Radio Symphony Orchestra",
                    description = "긴장감 넘치고 극적인 추진력이 돋보이는 살리에리의 대표 오페라입니다.",
                    listeningGuide = "격정적인 서곡부터 비극적인 복수의 드라마가 몰아치는 살리에리 특유의 강렬한 극장 감각을 느껴 보세요."
                ),
                Piece(
                    id = "sal-2",
                    title = "〈스페인 폴리아 주제에 의한 변주곡〉",
                    genre = "관현악 변주곡",
                    duration = "15:30",
                    youtubeId = "GbC1wRk20vA",
                    orchestra = "WDR Sinfonieorchester",
                    description = "고전적인 선율을 다채로운 관현악 색채로 풀어낸 화려한 변주곡입니다.",
                    listeningGuide = "바로크 시절 코렐리의 '라 폴리아' 주제가 고전파 오케스트라의 26가지 변주로 화려하게 탈바꿈합니다."
                )
            )
        ),
        Composer(
            id = "clementi",
            era = EraType.CLASSICAL,
            name = "무치오 클레멘티",
            englishName = "Muzio Clementi",
            lifespan = "1752–1832",
            tagline = "피아노포르테의 아버지, 모차르트와 세기의 건반 대결",
            portraitRes = R.drawable.portrait_clementi,
            musicalColors = listOf(
                "하프시코드에서 '피아노'로 넘어가는 시대에 피아노 고유의 강약 표현과 역동적인 주법을 개척해 '피아노포르테의 아버지'로 불립니다.",
                "한국에서도 피아노 입문 교재로 유명한 〈소나티네〉를 비롯해 교육적이고 구조적인 건반 작품을 다수 남겼습니다.",
                "화려한 오른손 기교와 힘 있는 화음으로 베토벤 이전 피아노 소나타의 수준을 한 단계 끌어올렸습니다."
            ),
            episode = "1781년 오스트리아 황제 요제프 2세의 주선으로 빈 궁정에서 모차르트와 즉흥 피아노 연주 대결을 펼쳤습니다. 공식 결과는 무승부였는데, 이후 클레멘티는 모차르트의 노래하듯 부드러운 선율미에 감탄해 자신의 연주 스타일을 유연하게 바꿨습니다. 음악가로서뿐만 아니라 피아노 제조사와 악보 출판사를 경영한 사업가로도 큰 부를 일구었습니다.",
            relations = listOf(
                RelationTag("모차르트와 세기의 피아노 대결을 펼친 클레멘티", "mozart"),
                RelationTag("베토벤이 그의 소나타를 극찬하며 연구", "beethoven")
            ),
            pieces = listOf(
                Piece(
                    id = "cle-1",
                    title = "피아노 소나티네 C장조 (Op. 36 No. 1)",
                    genre = "피아노 소품",
                    duration = "3:20",
                    youtubeId = "Onwor2xqZ2c",
                    orchestra = "Piano Classical",
                    description = "피아노를 배워본 사람이라면 누구나 한 번쯤 쳐본 친숙하고 명쾌한 소품입니다.",
                    listeningGuide = "군더더기 없이 맑고 규칙적인 고전주의 소나타 형식의 가장 귀여운 입문 모델을 들어보세요."
                ),
                Piece(
                    id = "cle-2",
                    title = "피아노 소나타 B♭장조 (Op. 24 No. 2)",
                    genre = "피아노 소나타",
                    duration = "4:15",
                    youtubeId = "YAkImJ0fkQk",
                    orchestra = "Vladimir Horowitz Archive",
                    description = "모차르트와의 대결에서 연주한 곡으로, 훗날 모차르트 《마술피리》 서곡 주제와 닮아 유명한 곡입니다.",
                    listeningGuide = "1악장 첫 주제가 모차르트 오페라 《마술피리》 서곡의 경쾌한 멜로디와 얼마나 닮았는지 비교해 보세요."
                ),
                Piece(
                    id = "cle-3",
                    title = "피아노 소나타 F♯단조 (Op. 25 No. 5)",
                    genre = "피아노 소나타",
                    duration = "12:30",
                    youtubeId = "fI8Zjz1Xj9A",
                    orchestra = "Vladimir Horowitz",
                    description = "고전적 형식 속에 낭만적인 비극미가 진하게 배어 있는 대표 소나타입니다.",
                    listeningGuide = "베토벤의 비창·월광 소나타를 예고하는 듯한 어둡고 격정적인 낭만적 호소력을 느껴 보세요."
                )
            )
        ),
        Composer(
            id = "mozart",
            era = EraType.CLASSICAL,
            name = "볼프강 아마데우스 모차르트",
            englishName = "W. A. Mozart",
            lifespan = "1756–1791",
            tagline = "맑고 투명한 선율과 빈틈없는 균형미, 고전주의의 정점",
            portraitRes = R.drawable.portrait_mozart,
            musicalColors = listOf(
                "맑고 자연스러운 선율과 빈틈없는 균형미로 고전주의 음악의 정점을 찍었습니다.",
                "교향곡, 협주곡, 실내악, 오페라까지 당대의 모든 장르에서 고르게 걸작을 남겼습니다.",
                "밝고 우아한 표면 아래에 인간의 깊은 고독과 비극미를 자연스럽게 녹여냈습니다."
            ),
            episode = "6살 때부터 유럽 전역을 돌며 눈을 가리고 연주하거나 한 번 들은 곡을 그대로 악보에 옮겨 적는 신동으로 이름을 날렸습니다. 성인이 된 뒤에는 귀족의 하인 취급을 거부하고 음악사상 최초의 본격적인 프리랜서 작곡가로 독립했지만, 자유로운 씀씀이와 잦은 병치레로 35세의 나이에 빈곤 속에서 세상을 떠났습니다.",
            relations = listOf(
                RelationTag("하이든의 형식을 가장 완벽하게 꽃피운 모차르트", "haydn"),
                RelationTag("베토벤·쇼팽·차이콥스키가 평생 흠모한 우상", "beethoven")
            ),
            pieces = listOf(
                Piece(
                    id = "moz-1",
                    title = "〈아이네 클라이네 나흐트무지크〉 (K. 525)",
                    genre = "세레나데",
                    duration = "17:40",
                    youtubeId = "156u4nV2uGE",
                    orchestra = "hr-Sinfonieorchester",
                    description = "첫 네 음만 들어도 누구나 아는 밝고 경쾌한 세레나데입니다.",
                    listeningGuide = "1악장 첫 4마디의 당당한 유니즌 선율 뒤 이어지는 현악기들의 우아한 대화를 들어보세요."
                ),
                Piece(
                    id = "moz-2",
                    title = "교향곡 40번 G단조 (K. 550)",
                    genre = "교향곡",
                    duration = "27:30",
                    youtubeId = "QyQ-POuTNn8",
                    orchestra = "hr-Sinfonieorchester",
                    description = "우아함 속에 애절하고 불안한 긴장감이 흐르는 대표 교향곡입니다.",
                    listeningGuide = "1악장 비올라의 반주 위로 속삭이듯 시작해 점차 격정적으로 치닫는 선율에 집중해 보세요."
                ),
                Piece(
                    id = "moz-3",
                    title = "교향곡 41번 C장조 '주피터' (K. 551)",
                    genre = "교향곡",
                    duration = "32:40",
                    youtubeId = "yZpFrydm6G4",
                    orchestra = "hr-Sinfonieorchester",
                    description = "다섯 개의 주제가 웅장하게 얽히는 모차르트 최후의 교향곡입니다.",
                    listeningGuide = "4악장 코다에서 다섯 개의 주제가 동시에 푸가로 결합하는 경이로운 대위법적 클라이맥스를 들어보세요."
                ),
                Piece(
                    id = "moz-4",
                    title = "피아노 협주곡 21번 C장조 (K. 467)",
                    genre = "피아노 협주곡",
                    duration = "29:50",
                    youtubeId = "cBf4nc3TRa4",
                    orchestra = "hr-Sinfonieorchester (Fazıl Say)",
                    description = "영화 《엘비라 마디간》에 쓰인 꿈결 같은 선율로 유명한 협주곡입니다.",
                    listeningGuide = "2악장 약음기를 낀 현악기 위를 떠다니는 듯한 몽환적인 피아노 독주 선율이 백미입니다."
                ),
                Piece(
                    id = "moz-5",
                    title = "피아노 소나타 11번 A장조 (K. 331)",
                    genre = "피아노 소나타",
                    duration = "3:45",
                    youtubeId = "Y_JOLu_Shx0",
                    orchestra = "Deutsche Grammophon (Christoph Eschenbach)",
                    description = "마지막 악장 '터키 행진곡'으로 잘 알려진 친숙한 피아노 소나타입니다.",
                    listeningGuide = "경쾌한 터키 군악대 북소리를 흉내 낸 3악장 론도의 리드미컬한 옥타브 진행을 즐겨 보세요."
                ),
                Piece(
                    id = "moz-6",
                    title = "피아노 소나타 16번 C장조 (K. 545)",
                    genre = "피아노 소나타",
                    duration = "4:20",
                    youtubeId = "sKKCG6RxZVM",
                    orchestra = "Deutsche Grammophon (Kun-Woo Paik)",
                    description = "'초보자를 위한 소나타'로 불릴 만큼 맑고 경쾌한 피아노 곡입니다.",
                    listeningGuide = "유리구슬이 굴러가듯 투명하고 군더더기 없는 1악장의 알베르티 베이스와 선율을 들어보세요."
                ),
                Piece(
                    id = "moz-7",
                    title = "오페라 《마술피리》 (K. 620)",
                    genre = "오페라 서곡",
                    duration = "7:10",
                    youtubeId = "qKE7yrm0EP4",
                    orchestra = "hr-Sinfonieorchester",
                    description = "'밤의 여왕 아리아' 등 명곡이 가득한 환상적인 동화풍 오페라입니다.",
                    listeningGuide = "서곡 도입부의 장엄한 세 번의 화음 뒤 경쾌하게 질주하는 푸가풍 선율이 클레멘티의 소나타와 닮았습니다."
                ),
                Piece(
                    id = "moz-8",
                    title = "오페라 《피가로의 결혼》 (K. 492)",
                    genre = "오페라 서곡",
                    duration = "4:25",
                    youtubeId = "J02j_bjTO7k",
                    orchestra = "hr-Sinfonieorchester",
                    description = "생동감 넘치는 서곡과 재치 있는 극 전개가 돋보이는 희극 오페라입니다.",
                    listeningGuide = "시작부터 현악기가 속삭이듯 빠르게 몰아치며 유쾌한 소동극의 막을 여는 4분짜리 서곡을 즐겨 보세요."
                ),
                Piece(
                    id = "moz-9",
                    title = "클라리넷 협주곡 A장조 (K. 622)",
                    genre = "클라리넷 협주곡",
                    duration = "12:40",
                    youtubeId = "QR6MdMfWDME",
                    orchestra = "Berliner Philharmoniker",
                    description = "말년의 모차르트가 남긴 가장 따뜻하고 영혼을 위로하는 협주곡입니다.",
                    listeningGuide = "클라리넷 특유의 포근하고 목가적인 저음과 맑은 고음이 오케스트라와 어우러지는 아름다움을 느껴 보세요."
                ),
                Piece(
                    id = "moz-10",
                    title = "《레퀴엠》 D단조 (K. 626)",
                    genre = "진혼곡·합창",
                    duration = "52:30",
                    youtubeId = "8Ra0wDScRwg",
                    orchestra = "Mozart Requiem Complete",
                    description = "모차르트가 죽기 직전까지 쓰다 미완성으로 남긴 비장한 진혼곡입니다.",
                    listeningGuide = "'진노의 날(Dies Irae)'의 폭풍 같은 합창과 '눈물의 날(Lacrimosa)'의 애절한 현악 상행 선율이 압권입니다."
                )
            )
        ),
        Composer(
            id = "beethoven",
            era = EraType.CLASSICAL,
            name = "루트비히 판 베토벤",
            englishName = "Ludwig van Beethoven",
            lifespan = "1770–1827",
            tagline = "고전의 완성자이자 낭만주의의 문을 연 악성(樂聖)",
            portraitRes = R.drawable.portrait_beethoven,
            musicalColors = listOf(
                "고전주의의 엄격한 형식 안에 인간의 고뇌, 투쟁, 환희라는 강렬한 서사를 불어넣었습니다.",
                "교향곡에 합창을 도입하고 피아노의 표현 한계를 넓히며 고전에서 낭만주의로 넘어가는 다리를 놓았습니다.",
                "귀족의 전유물이었던 음악을 인류 보편의 메시지로 확장한 '악성(樂聖)'입니다."
            ),
            episode = "20대 후반부터 청력을 잃어가며 절망에 빠졌고, 1802년 동생들에게 남긴 '하일리겐슈타트 유서'에 죽음까지 고민했던 심경을 토로했습니다. 하지만 \"운명의 목덜미를 움켜쥐겠다\"며 음악으로 역경을 이겨냈고, 완전히 귀가 들리지 않는 상태에서 불멸의 걸작 〈교향곡 9번 '합창'〉을 완성했습니다.",
            relations = listOf(
                RelationTag("모차르트와 하이든의 뒤를 이은 거장", "haydn"),
                RelationTag("슈베르트·브람스·바그너의 절대적 출발점", "brahms")
            ),
            pieces = listOf(
                Piece(
                    id = "bee-1",
                    title = "교향곡 5번 C단조 '운명' (Op. 67)",
                    genre = "교향곡",
                    duration = "34:50",
                    youtubeId = "fuPrcnpIRx8",
                    orchestra = "hr-Sinfonieorchester",
                    description = "'따다다단~' 운명의 노크 소리로 시작해 환희의 승리로 끝나는 대표 교향곡입니다.",
                    listeningGuide = "네 음의 짧은 동기가 1악장의 투쟁에서 4악장의 찬란한 승리로 어떻게 변모하는지 따라가 보세요."
                ),
                Piece(
                    id = "bee-2",
                    title = "교향곡 9번 D단조 '합창' (Op. 125)",
                    genre = "교향곡·합창",
                    duration = "67:20",
                    youtubeId = "gT91esZK90I",
                    orchestra = "hr-Sinfonieorchester · MDR Rundfunkchor",
                    description = "인류애를 노래하는 '환희의 송가' 합창이 터져 나오는 불멸의 걸작입니다.",
                    listeningGuide = "4악장 저음 현악기가 조용히 부르는 '환희의 송가' 주제가 전 합창으로 폭발하는 순간을 기다려 보세요."
                ),
                Piece(
                    id = "bee-3",
                    title = "교향곡 6번 F장조 '전원' (Op. 68)",
                    genre = "교향곡",
                    duration = "41:30",
                    youtubeId = "Zv4PIFRpYcw",
                    orchestra = "hr-Sinfonieorchester",
                    description = "시골의 평화로운 풍경과 소나기, 맑은 개임을 그린 온화한 교향곡입니다.",
                    listeningGuide = "2악장 시냇물 곁의 새소리와 4악장 갑작스러운 뇌우 뒤 5악장의 평화로운 목동의 노래를 따라가 보세요."
                ),
                Piece(
                    id = "bee-4",
                    title = "교향곡 3번 E♭장조 '영웅' (Op. 55)",
                    genre = "교향곡",
                    duration = "50:10",
                    youtubeId = "ufZ4VzELhZg",
                    orchestra = "KIT Sinfonieorchester",
                    description = "낭만주의 교향곡의 거대한 스케일을 본격적으로 연 혁명적 작품입니다.",
                    listeningGuide = "1악장을 여는 두 번의 강렬한 화음과 2악장 장송 행진곡의 비장한 웅장함을 느껴 보세요."
                ),
                Piece(
                    id = "bee-5",
                    title = "피아노 소나타 14번 C♯단조 '월광' (Op. 27 No. 2)",
                    genre = "피아노 독주",
                    duration = "6:10",
                    youtubeId = "gMMjMy-n4iA",
                    orchestra = "Deutsche Grammophon (Daniel Barenboim)",
                    description = "달빛 비치는 호수처럼 고요하고 애절하게 흐르는 피아노 명곡입니다.",
                    listeningGuide = "잔잔한 셋잇단음표 물결 위로 고독하게 울려 퍼지는 1악장 오른손 멜로디를 느껴 보세요."
                ),
                Piece(
                    id = "bee-6",
                    title = "피아노 소나타 8번 C단조 '비창' (Op. 13)",
                    genre = "피아노 독주",
                    duration = "19:40",
                    youtubeId = "-Vn0imk60CA",
                    orchestra = "EuroArts (Daniel Barenboim)",
                    description = "장중한 서주와 서정적인 선율이 교차하는 극적인 소나타입니다.",
                    listeningGuide = "무겁고 비극적인 1악장 도입부 뒤, 따뜻하게 영혼을 어루만지는 2악장 아다지오 선율이 유명합니다."
                ),
                Piece(
                    id = "bee-7",
                    title = "피아노 소나타 23번 F단조 '열정' (Op. 57)",
                    genre = "피아노 독주",
                    duration = "9:15",
                    youtubeId = "gtIequCb0kU",
                    orchestra = "Deutsche Grammophon (Daniel Barenboim)",
                    description = "폭풍처럼 몰아치는 격정적인 피아노 연주의 진수입니다.",
                    listeningGuide = "숨 쉴 틈 없이 휘몰아치는 피날레 악장의 에너지와 극적인 강약 대비를 만끽해 보세요."
                ),
                Piece(
                    id = "bee-8",
                    title = "바이올린 소나타 5번 F장조 '봄' (Op. 24)",
                    genre = "실내악",
                    duration = "10:15",
                    youtubeId = "62V7LBGGkhw",
                    orchestra = "Deutsche Grammophon (Antje Weithaas)",
                    description = "봄날의 햇살처럼 싱그럽고 화사한 바이올린과 피아노의 이중주입니다.",
                    listeningGuide = "첫 마디부터 바이올린이 노래하는 화사한 봄의 선율과 피아노의 경쾌한 호응을 들어보세요."
                ),
                Piece(
                    id = "bee-9",
                    title = "피아노 협주곡 5번 E♭장조 '황제' (Op. 73)",
                    genre = "피아노 협주곡",
                    duration = "40:20",
                    youtubeId = "oYLyfaRxh9o",
                    orchestra = "hr-Sinfonieorchester (Francesco Piemontesi)",
                    description = "웅장하고 당당한 기품이 넘치는 '협주곡의 제왕'입니다.",
                    listeningGuide = "오케스트라의 첫 화음 직후 피아노가 화려한 카덴차로 주도권을 잡는 당당한 도입부가 압권입니다."
                ),
                Piece(
                    id = "bee-10",
                    title = "〈엘리제를 위하여〉 (WoO 59)",
                    genre = "피아노 소품",
                    duration = "3:15",
                    youtubeId = "oIbO6YYNLd8",
                    orchestra = "Deutsche Grammophon (Lang Lang)",
                    description = "누구나 한 번쯤 들어본 애틋하고 아기자기한 피아노 소품입니다.",
                    listeningGuide = "친숙한 메인 테마 사이에 숨은 밝은 중간부와 긴장감 넘치는 단조 에피소드까지 함께 들어보세요."
                )
            )
        ),

        // ── 전기 낭만 ──
        Composer(
            id = "schubert",
            era = EraType.EARLY_ROMANTIC,
            name = "프란츠 슈베르트",
            englishName = "Franz Schubert",
            lifespan = "1797–1828",
            tagline = "가곡의 왕, 31년의 짧은 생애에 600여 곡의 노래를 남긴 서정시인",
            portraitRes = R.drawable.portrait_schubert,
            musicalColors = listOf(
                "시(詩)의 감정을 피아노 반주와 성악 선율로 완벽하게 결합했습니다.",
                "장조와 단조를 순식간에 오가며 빛과 그림자를 교차시키는 화성이 특징입니다.",
                "화려한 기교보다 소박하고 따뜻한 멜로디로 깊은 여운을 남깁니다."
            ),
            episode = "친한 친구들과 카페나 집에 모여 자신의 신곡을 연주하며 밤새 예술을 논하는 모임을 자주 열었는데, 친구들이 이를 '슈베르티아데(Schubertiade)'라고 부르며 아꼈습니다.",
            relations = listOf(
                RelationTag("베토벤의 장례식 운구를 맡은 슈베르트", "beethoven"),
                RelationTag("슈만이 발굴해 세상에 알린 명곡들", "schumann")
            ),
            pieces = listOf(
                Piece(
                    id = "schu-1",
                    title = "교향곡 7(8)번 b단조 D.759 '미완성' (전악장)",
                    genre = "교향곡",
                    duration = "24:30",
                    youtubeId = "onyN4VcqoQs",
                    orchestra = "hr-Sinfonieorchester",
                    description = "2악장까지만 완성되었음에도 불구하고 낭만주의 교향곡 중 가장 완벽한 서정미와 비극미를 품은 걸작입니다.",
                    listeningGuide = "1악장 오보에와 클라리넷이 부르는 애수 띤 선율과 첼로의 따뜻한 제2주제에 귀 기울여 보세요."
                )
            )
        ),
        Composer(
            id = "chopin",
            era = EraType.EARLY_ROMANTIC,
            name = "프레데리크 쇼팽",
            englishName = "Frédéric Chopin",
            lifespan = "1810–1849",
            tagline = "피아노의 시인, 조국 폴란드의 향수를 건반에 새기다",
            portraitRes = R.drawable.portrait_chopin,
            musicalColors = listOf(
                "작품 대부분을 피아노 독주곡으로 쓰며 피아노 표현력의 한계를 넓혔습니다.",
                "오페라 아리아처럼 노래하는 오른손 선율과 유연한 템포(루바토)가 매력입니다.",
                "섬세한 서정 속에 폴란드 민속 춤곡의 강렬한 리듬을 녹여냈습니다."
            ),
            episode = "고국 폴란드를 떠나 파리로 갈 때 친구들이 은잔에 폴란드의 흙을 담아 선물했습니다. 쇼팽은 평생 그 흙을 간직했고, 사후 유언에 따라 심장만은 고향 바르샤바 성당 기둥에 묻혔습니다.",
            relations = listOf(
                RelationTag("슈만이 '모자를 벗으시오, 천재요!'라 극찬", "schumann"),
                RelationTag("스카를라티·모차르트의 건반 전통 계승", "scarlatti")
            ),
            pieces = listOf(
                Piece(
                    id = "cho-1",
                    title = "녹턴 D♭장조 Op.27 No.2 (야상곡)",
                    genre = "피아노 독주",
                    duration = "6:15",
                    youtubeId = "Nx3GoVe2vE4",
                    orchestra = "The Chopin Institute (쇼팽 콩쿠르 실황)",
                    description = "쇼팽의 야상곡 중 가장 서정적이고 황홀한 화성 변화를 보여주는 대표작입니다.",
                    listeningGuide = "왼손의 넓은 아르페지오 위에서 벨칸토 오페라처럼 노래하는 오른손 이중창에 빠져보세요."
                ),
                Piece(
                    id = "cho-2",
                    title = "녹턴 E♭장조 Op.55 No.2",
                    genre = "피아노 독주",
                    duration = "5:20",
                    youtubeId = "2PNYfLjXs_8",
                    orchestra = "Deutsche Grammophon (Martha Argerich)",
                    description = "즉흥 환상곡처럼 자유롭게 흐르는 두 성부의 대위법적 어우러짐이 일품인 후기 야상곡입니다.",
                    listeningGuide = "아르헤리치의 섬세한 터치로 살아나는 밤의 서정과 미묘한 루바토 호흡을 느껴 보세요."
                )
            )
        ),
        Composer(
            id = "schumann",
            era = EraType.EARLY_ROMANTIC,
            name = "로베르트 슈만",
            englishName = "Robert Schumann",
            lifespan = "1810–1856",
            tagline = "문학과 음악을 사랑한 낭만주의 비평가이자 작곡가",
            portraitRes = R.drawable.portrait_schumann,
            musicalColors = listOf(
                "문학 작품에서 영감을 얻어 짧은 피아노 소품들을 이야기처럼 엮어냅니다.",
                "내면의 열정적인 자아(플로레스탄)와 몽상적 자아(오이제비우스)가 교차합니다.",
                "음악 평론지를 창간해 쇼팽과 브람스 같은 천재들을 세상에 소개했습니다."
            ),
            episode = "피아니스트가 되기 위해 손가락 힘을 기르는 기계를 무리하게 사용하다 오른손 약지가 마비되는 사고를 겪었습니다. 이후 연주자의 꿈을 접고 작곡과 평론의 길로 들어서며 위대한 명곡들을 남겼습니다.",
            relations = listOf(
                RelationTag("쇼팽의 천재성을 가장 먼저 알아본 슈만", "chopin"),
                RelationTag("슈만이 극찬한 신예 브람스", "brahms")
            ),
            pieces = listOf(
                Piece(
                    id = "schm-1",
                    title = "어린이 정경 Op.15 중 '트로이메라이(꿈)'",
                    genre = "피아노 독주",
                    duration = "3:05",
                    youtubeId = "gG9vu_vg5kw",
                    orchestra = "Deutsche Grammophon (Martha Argerich)",
                    description = "어른이 되어 어린 시절을 회상하며 쓴 모음곡 중 일곱 번째 곡으로, 순수한 동심과 그리움을 담았습니다.",
                    listeningGuide = "나지막이 상승하며 꿈을 꾸듯 아련하게 퍼져 나가는 첫 구절의 여운에 귀 기울여 보세요."
                )
            )
        ),

        // ── 후기 낭만 ──
        Composer(
            id = "brahms",
            era = EraType.LATE_ROMANTIC,
            name = "요하네스 브람스",
            englishName = "Johannes Brahms",
            lifespan = "1833–1897",
            tagline = "낭만의 시대에 고전의 옷을 입은 묵직한 장인",
            portraitRes = R.drawable.portrait_brahms,
            musicalColors = listOf(
                "후기 낭만의 화려한 유행 속에서도 베토벤식 교향곡·실내악의 전통을 지켰습니다.",
                "가을날의 낙엽처럼 깊고 중후하며 서글픈 서정미를 자아냅니다.",
                "치밀한 리듬 교차(헤미올라)와 겹겹이 쌓인 풍성한 화음이 매력입니다."
            ),
            episode = "완벽주의자였던 브람스는 '베토벤의 거인이 내 뒤를 걷는 발소리'에 압도되어 첫 교향곡을 완성하는 데 무려 21년이나 걸렸습니다. 교향곡 1번이 초연되자 사람들은 '베토벤의 10번 교향곡'이라 극찬했습니다.",
            relations = listOf(
                RelationTag("슈만이 극찬한 신예 브람스", "schumann"),
                RelationTag("베토벤의 정통 계승자", "beethoven")
            ),
            pieces = listOf(
                Piece(
                    id = "bra-1",
                    title = "교향곡 3번 F장조 Op.90 (전악장)",
                    genre = "교향곡",
                    duration = "38:10",
                    youtubeId = "u68ETRjNQME",
                    orchestra = "hr-Sinfonieorchester",
                    description = "'자유롭지만 고독하게(Frei aber froh)'라는 모토를 담은 브람스 교향곡 중 가장 내면적이고 가을빛이 짙은 작품입니다.",
                    listeningGuide = "3악장 포코 알레그레토에서 첼로가 부르는 애수의 선율이 호른으로 넘어가는 순간이 압권입니다."
                )
            )
        ),
        Composer(
            id = "tchaikovsky",
            era = EraType.LATE_ROMANTIC,
            name = "표트르 일리치 차이콥스키",
            englishName = "P. I. Tchaikovsky",
            lifespan = "1840–1893",
            tagline = "러시아의 영혼, 애절한 멜로디와 발레 음악의 제왕",
            portraitRes = R.drawable.portrait_tchaikovsky,
            musicalColors = listOf(
                "한 번 들으면 잊히지 않는 극적이고 호소력 짙은 멜로디의 천재입니다.",
                "화려한 관현악 색채와 폭발적인 클라이맥스로 청중의 감정을 단숨에 사로잡습니다.",
                "발레 음악을 단순한 반주에서 독립된 교향적 예술로 끌어올렸습니다."
            ),
            episode = "부유한 미망인 폰 메크 부인으로부터 14년간 막대한 경제적 후원을 받았는데, 두 사람은 편지만 수천 통을 주고받았을 뿐 평생 단 한 번도 직접 얼굴을 마주 보지 않기로 약속하고 이를 지켰습니다.",
            relations = listOf(
                RelationTag("모차르트를 평생 동경한 차이콥스키", "mozart"),
                RelationTag("러시아 낭만주의의 세계화")
            ),
            pieces = listOf(
                Piece(
                    id = "tch-1",
                    title = "호두까기 인형 모음곡 Op.71a (전곡)",
                    genre = "발레 모음곡",
                    duration = "23:40",
                    youtubeId = "aB1eMfylQhE",
                    orchestra = "hr-Sinfonieorchester",
                    description = "크리스마스이브의 환상적인 동화를 바탕으로 한 발레 음악에서 가장 사랑받는 8곡을 추린 관현악 모음곡입니다.",
                    listeningGuide = "첼레스타의 영롱한 '사탕 요정의 춤'과 하프 카덴차 뒤 펼쳐지는 '꽃의 왈츠'를 감상해 보세요."
                ),
                Piece(
                    id = "tch-2",
                    title = "피아노 협주곡 1번 b♭단조 Op.23 (전악장)",
                    genre = "피아노 협주곡",
                    duration = "34:15",
                    youtubeId = "wZBz_zpzreA",
                    orchestra = "Berliner Philharmoniker",
                    description = "낭만주의 피아노 협주곡의 대명사로, 웅장한 도입부와 러시아 서정이 어우러진 대작입니다.",
                    listeningGuide = "호른의 신호 뒤로 쏟아지는 피아노의 거대한 화음 연타와 현악기의 낭만적 주제가 압도적입니다."
                ),
                Piece(
                    id = "tch-3",
                    title = "발레 '백조의 호수' Op.20 (전곡)",
                    genre = "발레 전곡",
                    duration = "145:00",
                    youtubeId = "NEDMCM2evq0",
                    orchestra = "London Symphony Orchestra",
                    description = "단순한 무용 반주에 머물던 발레 음악을 교향곡 수준의 극적 예술로 끌어올린 차이콥스키의 첫 발레 걸작입니다.",
                    listeningGuide = "1막의 유명한 '정경(Scene)'에서 오보에와 하프가 그려내는 비극적인 호수의 밤을 만나보세요."
                )
            )
        )
    )

    fun getByEra(era: EraType): List<Composer> = composers.filter { it.era == era }

    fun getById(id: String): Composer? = composers.find { it.id == id }
}
