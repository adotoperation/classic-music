package com.example.classicguide.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Link
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.PlaylistPlay
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material.icons.rounded.SkipNext
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.classicguide.data.SampleMusicRepository
import com.example.classicguide.model.Composer
import com.example.classicguide.model.Piece
import com.example.classicguide.ui.components.AdBannerBar
import com.example.classicguide.ui.components.YouTubePlayerView

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComposerDetailScreen(
    composerId: String,
    onBack: () -> Unit,
    onNavigateToComposer: (String) -> Unit
) {
    val composer = SampleMusicRepository.getById(composerId) ?: return
    val allTracks = remember { SampleMusicRepository.getAllPiecesWithComposer() }
    var selectedSubTab by rememberSaveable(composerId) { mutableStateOf(0) }
    var activePiece by remember(composerId) { mutableStateOf<Piece?>(null) }
    var activeComposerName by remember(composerId) { mutableStateOf(composer.name) }
    var playMode by remember(composerId) { mutableStateOf("single") } // single, sequence, random
    var seqIndex by remember(composerId) { mutableStateOf(0) }

    fun startSequence() {
        if (composer.pieces.isEmpty()) return
        playMode = "sequence"
        seqIndex = 0
        activeComposerName = composer.name
        activePiece = composer.pieces.first()
    }

    fun playNextRandom() {
        if (allTracks.isEmpty()) return
        val pool = if (allTracks.size > 1 && activePiece != null) {
            allTracks.filter { it.second.id != activePiece?.id }
        } else {
            allTracks
        }
        val (rc, rp) = pool.random()
        playMode = "random"
        activeComposerName = rc.name
        activePiece = rp
    }

    fun handleEnded() {
        when (playMode) {
            "sequence" -> {
                val next = seqIndex + 1
                if (next < composer.pieces.size) {
                    seqIndex = next
                    activeComposerName = composer.name
                    activePiece = composer.pieces[next]
                } else {
                    playMode = "single"
                    activePiece = null
                }
            }
            "random" -> playNextRandom()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "뒤로가기"
                        )
                    }
                },
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        if (composer.portraitRes != null) {
                            Image(
                                painter = painterResource(id = composer.portraitRes),
                                contentDescription = composer.name,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(38.dp)
                                    .clip(CircleShape)
                                    .border(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.5f), CircleShape)
                            )
                        } else {
                            Box(
                                modifier = Modifier
                                    .size(38.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.primaryContainer)
                                    .border(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.5f), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = composer.name.substringAfterLast(" ").take(1),
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                        Column {
                            Text(
                                text = composer.name,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "${composer.era.title} · ${composer.lifespan}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        },
        bottomBar = {
            AdBannerBar()
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // 3단계 — 상단 고정(Sticky) 16:9 유튜브 임베드 플레이어 + 감상 포인트 1줄 가이드
            activePiece?.let { piece ->
                Surface(
                    color = MaterialTheme.colorScheme.surface,
                    shadowElevation = 4.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column {
                        YouTubePlayerView(
                            youtubeId = piece.youtubeId,
                            embeddable = piece.embeddable,
                            onVideoEnded = { handleEnded() }
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                if (playMode == "sequence") {
                                    Text(
                                        text = "▶ 대표곡 연속듣기 (${seqIndex + 1}/${composer.pieces.size})",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.Bold
                                    )
                                } else if (playMode == "random") {
                                    Text(
                                        text = "🔀 전 작곡가 랜덤 듣기 · $activeComposerName",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Text(
                                    text = "${piece.title} · ${piece.orchestra}",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(3.dp))
                                Text(
                                    text = piece.description,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                if (piece.youtubeTitle.isNotBlank()) {
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = piece.youtubeTitle,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                            if (playMode == "sequence" || playMode == "random") {
                                IconButton(onClick = { handleEnded() }) {
                                    Icon(
                                        imageVector = Icons.Rounded.SkipNext,
                                        contentDescription = "다음 곡"
                                    )
                                }
                            }
                            IconButton(onClick = {
                                playMode = "single"
                                activePiece = null
                            }) {
                                Icon(
                                    imageVector = Icons.Rounded.Close,
                                    contentDescription = "플레이어 닫기"
                                )
                            }
                        }
                    }
                }
            }

            // 2단계 — 내부 서브 탭 (특징·생애 / 대표곡 목록)
            TabRow(
                selectedTabIndex = selectedSubTab,
                containerColor = MaterialTheme.colorScheme.background
            ) {
                Tab(
                    selected = selectedSubTab == 0,
                    onClick = { selectedSubTab = 0 },
                    text = { Text("특징 · 생애") }
                )
                Tab(
                    selected = selectedSubTab == 1,
                    onClick = { selectedSubTab = 1 },
                    text = { Text("대표곡 (${composer.pieces.size})") }
                )
            }

            when (selectedSubTab) {
                0 -> ProfileAndEpisodeTab(
                    composer = composer,
                    onNavigateToComposer = onNavigateToComposer
                )
                1 -> PiecesTab(
                    pieces = composer.pieces,
                    activePieceId = activePiece?.id,
                    onStartSequence = { startSequence() },
                    onStartRandom = { playNextRandom() },
                    onPieceClick = { piece ->
                        playMode = "single"
                        activeComposerName = composer.name
                        activePiece = piece
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ProfileAndEpisodeTab(
    composer: Composer,
    onNavigateToComposer: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // ① 음악적 색깔 (3줄 요약)
        item {
            SectionCard(title = "① 음악적 색깔 (3줄 요약)") {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    composer.musicalColors.forEachIndexed { idx, line ->
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                text = "${idx + 1}.",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = line,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }
            }
        }

        // ② 흥미로운 생애 에피소드
        item {
            SectionCard(title = "② 흥미로운 생애 에피소드") {
                Text(
                    text = composer.episode,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }

        // ③ 연결고리
        item {
            SectionCard(title = "③ 음악사 연결고리") {
                if (composer.connectionText.isNotBlank()) {
                    Text(
                        text = composer.connectionText,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
                if (composer.relations.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(10.dp))
                }
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    composer.relations.forEach { relation ->
                        val clickable = relation.targetComposerId != null
                        Surface(
                            color = if (clickable) {
                                MaterialTheme.colorScheme.primaryContainer
                            } else {
                                MaterialTheme.colorScheme.secondaryContainer
                            },
                            shape = RoundedCornerShape(999.dp),
                            modifier = if (clickable) {
                                Modifier.clickable {
                                    relation.targetComposerId?.let(onNavigateToComposer)
                                }
                            } else {
                                Modifier
                            }
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                if (clickable) {
                                    Icon(
                                        imageVector = Icons.Rounded.Link,
                                        contentDescription = null,
                                        modifier = Modifier.size(14.dp),
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                                Text(
                                    text = relation.label,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (clickable) {
                                        MaterialTheme.colorScheme.onPrimaryContainer
                                    } else {
                                        MaterialTheme.colorScheme.onSecondaryContainer
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PiecesTab(
    pieces: List<Piece>,
    activePieceId: String?,
    onStartSequence: () -> Unit,
    onStartRandom: () -> Unit,
    onPieceClick: (Piece) -> Unit
) {
    val indexedPieces = remember(pieces) {
        pieces.mapIndexed { index, piece -> (index + 1) to piece }
    }
    val activeIdx = indexedPieces.indexOfFirst { it.second.id == activePieceId }
    val orderedPieces = if (activeIdx >= 0) {
        indexedPieces.drop(activeIdx + 1) + indexedPieces.take(activeIdx + 1)
    } else {
        indexedPieces
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = onStartSequence,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.PlaylistPlay,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.size(4.dp))
                    Text("대표곡 연속듣기", fontWeight = FontWeight.Bold, maxLines = 1)
                }
                OutlinedButton(
                    onClick = onStartRandom,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Shuffle,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.size(4.dp))
                    Text("전 작곡가 랜덤", fontWeight = FontWeight.Bold, maxLines = 1)
                }
            }
        }
        if (activeIdx >= 0) {
            item {
                Text(
                    text = "재생 대기 순서: ${orderedPieces.joinToString(" - ") { it.first.toString() }}",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
        }
        items(orderedPieces, key = { it.second.id }) { (_, piece) ->
            val isPlaying = piece.id == activePieceId
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onPieceClick(piece) },
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isPlaying) {
                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                    } else {
                        MaterialTheme.colorScheme.surface
                    }
                ),
                border = BorderStroke(
                    width = if (isPlaying) 1.5.dp else 1.dp,
                    color = if (isPlaying) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.outline.copy(alpha = 0.6f)
                    }
                )
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Surface(
                            color = if (isPlaying) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.surfaceVariant
                            },
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.size(40.dp)
                        ) {
                            Icon(
                                imageVector = if (isPlaying) Icons.Rounded.VolumeUp else Icons.Rounded.PlayArrow,
                                contentDescription = "재생",
                                tint = if (isPlaying) {
                                    MaterialTheme.colorScheme.onPrimary
                                } else {
                                    MaterialTheme.colorScheme.primary
                                },
                                modifier = Modifier.padding(8.dp)
                            )
                        }

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = piece.title,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            if (piece.titleOriginal.isNotBlank()) {
                                Text(
                                    text = piece.titleOriginal,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Text(
                                text = piece.orchestra,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = piece.description,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (piece.youtubeTitle.isNotBlank()) {
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.AutoAwesome,
                                contentDescription = null,
                                modifier = Modifier.size(14.dp),
                                tint = MaterialTheme.colorScheme.secondary
                            )
                            Text(
                                text = piece.youtubeTitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SectionCard(
    title: String,
    content: @Composable () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.55f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(10.dp))
            content()
        }
    }
}
