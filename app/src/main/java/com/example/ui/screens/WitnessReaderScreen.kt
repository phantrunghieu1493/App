package com.example.ui.screens

import android.content.Intent
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.FormatQuote
import androidx.compose.material.icons.filled.Hearing
import androidx.compose.material.icons.filled.HistoryEdu
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.outlined.Air
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.FormatQuote
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.FontScalePreset
import com.example.model.WitnessStory
import com.example.ui.components.DreadScoreBadge
import com.example.ui.components.EraChipBadge
import com.example.ui.components.WitnessArtwork
import com.example.ui.components.dreadColor

@Composable
fun WitnessReaderScreen(
    story: WitnessStory,
    nextStory: WitnessStory?,
    isRead: Boolean,
    isBookmarked: Boolean,
    isQuoteSaved: Boolean,
    fontScale: FontScalePreset,
    onBack: () -> Unit,
    onToggleRead: () -> Unit,
    onToggleBookmark: () -> Unit,
    onToggleSaveQuote: () -> Unit,
    onOpenNext: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)

    val context = LocalContext.current
    var showHistoricalMode by rememberSaveable(story.id) { mutableStateOf(false) }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp),
            contentPadding = PaddingValues(bottom = 44.dp)
        ) {
            // Hero artwork header with overlaid top controls
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(340.dp)
                ) {
                    WitnessArtwork(
                        artKind = story.artKind,
                        contentDescription = story.animalName,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    0f to Color(0xBB0B0C10),
                                    0.35f to Color(0x220B0C10),
                                    0.72f to Color(0xDD0E0F12),
                                    1f to MaterialTheme.colorScheme.background
                                )
                            )
                    )

                    // Top bar overlay
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .windowInsetsPadding(WindowInsets.statusBars)
                            .padding(horizontal = 10.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = onBack,
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(Color(0x880E0F12))
                                .testTag("reader_back_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = stringResource(R.string.cd_back),
                                tint = Color(0xFFF5EFE3)
                            )
                        }

                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            IconButton(
                                onClick = {
                                    val shareIntent = Intent(Intent.ACTION_SEND).apply {
                                        type = "text/plain"
                                        putExtra(
                                            Intent.EXTRA_TEXT,
                                            "“${story.hauntingQuote}”\n— ${story.animalName} (${story.humanEventTitle}, ${story.yearLabel})\n\nTrích từ Nhân Chứng Lặng"
                                        )
                                    }
                                    context.startActivity(Intent.createChooser(shareIntent, "Chia sẻ trích dẫn"))
                                },
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .background(Color(0x880E0F12))
                                    .testTag("reader_share_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Share,
                                    contentDescription = stringResource(R.string.cd_share),
                                    tint = Color(0xFFF5EFE3)
                                )
                            }
                            IconButton(
                                onClick = onToggleBookmark,
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .background(Color(0x880E0F12))
                                    .testTag("reader_bookmark_button")
                            ) {
                                Icon(
                                    imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                                    contentDescription = stringResource(
                                        if (isBookmarked) R.string.cd_unbookmark else R.string.cd_bookmark
                                    ),
                                    tint = if (isBookmarked) Color(0xFFE5A952) else Color(0xFFF5EFE3)
                                )
                            }
                        }
                    }

                    // Bottom metadata overlay
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(horizontal = 20.dp, vertical = 14.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            EraChipBadge(text = "${story.catalogCode} · ${story.yearLabel}")
                            DreadScoreBadge(score = story.dreadScore)
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = story.animalName,
                            style = MaterialTheme.typography.displaySmall,
                            color = Color(0xFFF5EFE3)
                        )
                        Text(
                            text = "${story.latinName}  ·  ${story.locationLabel}",
                            style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
                            color = Color(0xFFD0C8B8)
                        )
                    }
                }
            }

            // Story title, mode toggle & content
            item {
                Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                    Text(
                        text = story.title,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Bối cảnh: ${story.humanEventTitle} · ${story.readingMinutes} phút đọc",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    // Mode switcher pill
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(MaterialTheme.colorScheme.surfaceContainer)
                            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(14.dp))
                            .padding(4.dp)
                    ) {
                        ModeTabButton(
                            label = stringResource(R.string.reader_mode_voice),
                            icon = Icons.Filled.Visibility,
                            selected = !showHistoricalMode,
                            onClick = { showHistoricalMode = false },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("reader_mode_voice")
                        )
                        ModeTabButton(
                            label = stringResource(R.string.reader_mode_fact),
                            icon = Icons.Filled.HistoryEdu,
                            selected = showHistoricalMode,
                            onClick = { showHistoricalMode = true },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("reader_mode_fact")
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    AnimatedContent(
                        targetState = showHistoricalMode,
                        transitionSpec = { fadeIn() togetherWith fadeOut() },
                        label = "reader_content_mode"
                    ) { isFactMode ->
                        if (!isFactMode) {
                            VoiceModeBody(
                                story = story,
                                fontScale = fontScale,
                                isQuoteSaved = isQuoteSaved,
                                onToggleSaveQuote = onToggleSaveQuote
                            )
                        } else {
                            HistoricalModeBody(
                                story = story,
                                fontScale = fontScale
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // Contrast plaque
                    val accent = dreadColor(story.dreadScore)
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(20.dp))
                            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(20.dp)),
                        color = MaterialTheme.colorScheme.surfaceContainerHigh
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Text(
                                text = "HAI TÊN GỌI CHO CÙNG MỘT KHOẢNH KHẮC",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = "Con người gọi đó là:",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = story.humanCallsIt,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.secondary,
                                fontWeight = FontWeight.SemiBold
                            )
                            HorizontalDivider(
                                modifier = Modifier.padding(vertical = 12.dp),
                                color = MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)
                            )
                            Text(
                                text = "Loài vật hiểu đó là:",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = story.animalUnderstandsIt,
                                style = MaterialTheme.typography.titleMedium.copy(fontStyle = FontStyle.Italic),
                                color = accent,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(22.dp))

                    // Mark read + next witness actions
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .windowInsetsPadding(WindowInsets.navigationBars),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = onToggleRead,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("reader_mark_read_button"),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Icon(
                                imageVector = if (isRead) Icons.Filled.CheckCircle else Icons.Outlined.CheckCircle,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = stringResource(
                                    if (isRead) R.string.reader_mark_read else R.string.reader_mark_unread
                                ),
                                style = MaterialTheme.typography.labelMedium,
                                maxLines = 1
                            )
                        }

                        if (nextStory != null) {
                            Button(
                                onClick = { onOpenNext(nextStory.id) },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("reader_next_button"),
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primary,
                                    contentColor = MaterialTheme.colorScheme.onPrimary
                                )
                            ) {
                                Text(
                                    text = stringResource(R.string.reader_next_witness),
                                    style = MaterialTheme.typography.labelMedium,
                                    maxLines = 1
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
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
private fun ModeTabButton(
    label: String,
    icon: ImageVector,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(if (selected) MaterialTheme.colorScheme.primaryContainer else Color.Transparent)
            .clickable(onClick = onClick)
            .padding(vertical = 11.dp, horizontal = 8.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = if (selected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(16.dp)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = if (selected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1
        )
    }
}

@Composable
private fun VoiceModeBody(
    story: WitnessStory,
    fontScale: FontScalePreset,
    isQuoteSaved: Boolean,
    onToggleSaveQuote: () -> Unit
) {
    val bodySize = (16f * fontScale.multiplier).sp
    val bodyLineHeight = (27f * fontScale.multiplier).sp

    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        // Highlighted quote plaque with save button
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(18.dp))
                .border(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f), RoundedCornerShape(18.dp)),
            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.08f)
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "“${story.hauntingQuote}”",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontStyle = FontStyle.Italic,
                            lineHeight = 27.sp
                        ),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                IconButton(
                    onClick = onToggleSaveQuote,
                    modifier = Modifier.testTag("reader_save_quote_button")
                ) {
                    Icon(
                        imageVector = if (isQuoteSaved) Icons.Filled.FormatQuote else Icons.Outlined.FormatQuote,
                        contentDescription = stringResource(R.string.cd_save_quote),
                        tint = if (isQuoteSaved) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // First-person monologue paragraphs
        story.monologueParagraphs.forEach { para ->
            Text(
                text = para,
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontSize = bodySize,
                    lineHeight = bodyLineHeight
                ),
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        Spacer(modifier = Modifier.height(6.dp))

        // Sensory breakdown cards
        Text(
            text = "Ký ức giác quan",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                SensoryCard(Icons.Filled.Visibility, "Thấy", story.sensory.sight, Modifier.weight(1f))
                SensoryCard(Icons.Filled.Hearing, "Nghe", story.sensory.sound, Modifier.weight(1f))
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                SensoryCard(Icons.Outlined.Air, "Ngửi", story.sensory.smell, Modifier.weight(1f))
                SensoryCard(Icons.Filled.Psychology, "Cảm giác", story.sensory.feeling, Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun HistoricalModeBody(
    story: WitnessStory,
    fontScale: FontScalePreset
) {
    val bodySize = (15.5f * fontScale.multiplier).sp
    val bodyLineHeight = (25f * fontScale.multiplier).sp

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text(
            text = story.historicalSummary,
            style = MaterialTheme.typography.bodyLarge.copy(
                fontSize = bodySize,
                lineHeight = bodyLineHeight
            ),
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = "Ghi chép lịch sử đáng chú ý",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary
        )
        story.historicalFacts.forEachIndexed { idx, fact ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(MaterialTheme.colorScheme.surfaceContainer)
                    .padding(14.dp),
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    text = "0${idx + 1}",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = fact,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontSize = (14.5f * fontScale.multiplier).sp,
                        lineHeight = (22f * fontScale.multiplier).sp
                    ),
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

@Composable
private fun SensoryCard(
    icon: ImageVector,
    title: String,
    detail: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(MaterialTheme.colorScheme.surfaceContainer)
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(14.dp))
            .padding(12.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(16.dp)
            )
            Text(
                text = title.uppercase(),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = detail,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}
