package com.example.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.model.Era
import com.example.model.WitnessStory

@Composable
fun DreadScoreBadge(
    score: Int,
    modifier: Modifier = Modifier
) {
    val accent = dreadColor(score)
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(accent.copy(alpha = 0.16f))
            .border(1.dp, accent.copy(alpha = 0.40f), RoundedCornerShape(50))
            .padding(horizontal = 10.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Box(
            modifier = Modifier
                .size(6.dp)
                .clip(RoundedCornerShape(50))
                .background(accent)
        )
        Text(
            text = "Kinh hãi $score/100",
            style = MaterialTheme.typography.labelSmall,
            color = accent,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
fun dreadColor(score: Int): Color {
    return when {
        score >= 90 -> MaterialTheme.colorScheme.tertiary
        score >= 75 -> MaterialTheme.colorScheme.primary
        else -> MaterialTheme.colorScheme.secondary
    }
}

@Composable
fun EraChipBadge(
    text: String,
    modifier: Modifier = Modifier
) {
    Text(
        text = text.uppercase(),
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.primary,
        modifier = modifier
            .clip(RoundedCornerShape(6.dp))
            .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.14f))
            .padding(horizontal = 8.dp, vertical = 3.dp)
    )
}

@Composable
fun AnimatedMetricBar(
    label: String,
    value: Float,
    color: Color,
    modifier: Modifier = Modifier
) {
    val animated by animateFloatAsState(
        targetValue = value.coerceIn(0f, 1f),
        animationSpec = tween(durationMillis = 450),
        label = "metric_bar"
    )
    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "${(animated * 100).toInt()}%",
                style = MaterialTheme.typography.labelMedium,
                color = color,
                fontWeight = FontWeight.SemiBold
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(50))
        ) {
            drawRoundRect(
                color = color.copy(alpha = 0.16f),
                cornerRadius = CornerRadius(size.height / 2f)
            )
            drawRoundRect(
                brush = Brush.horizontalGradient(listOf(color.copy(alpha = 0.72f), color)),
                size = Size(size.width * animated, size.height),
                cornerRadius = CornerRadius(size.height / 2f)
            )
        }
    }
}

@Composable
fun ProgressArcRing(
    readCount: Int,
    totalCount: Int,
    modifier: Modifier = Modifier,
    size: Dp = 112.dp
) {
    val targetFraction = if (totalCount == 0) 0f else readCount.toFloat() / totalCount.toFloat()
    val animated by animateFloatAsState(
        targetValue = targetFraction,
        animationSpec = tween(durationMillis = 600),
        label = "progress_arc"
    )
    val trackColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
    val activeColor = MaterialTheme.colorScheme.primary

    Box(modifier = modifier.size(size), contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.size(size)) {
            val strokePx = 9.dp.toPx()
            val inset = strokePx / 2f
            val arcSize = Size(this.size.width - strokePx, this.size.height - strokePx)
            drawArc(
                color = trackColor,
                startAngle = 140f,
                sweepAngle = 260f,
                useCenter = false,
                topLeft = Offset(inset, inset),
                size = arcSize,
                style = Stroke(width = strokePx, cap = StrokeCap.Round)
            )
            if (animated > 0f) {
                drawArc(
                    color = activeColor,
                    startAngle = 140f,
                    sweepAngle = 260f * animated,
                    useCenter = false,
                    topLeft = Offset(inset, inset),
                    size = arcSize,
                    style = Stroke(width = strokePx, cap = StrokeCap.Round)
                )
            }
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "$readCount/$totalCount",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "hồ sơ",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun BiosphereTrendChart(
    stories: List<WitnessStory>,
    selectedEra: Era?,
    onSelectStory: (WitnessStory) -> Unit,
    modifier: Modifier = Modifier
) {
    if (stories.isEmpty()) return
    val lineColor = MaterialTheme.colorScheme.primary
    val peakColor = MaterialTheme.colorScheme.tertiary
    val gridColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)
    val bgSurface = MaterialTheme.colorScheme.surfaceContainer

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(bgSurface)
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(20.dp))
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Mức độ kinh hãi theo dòng lịch sử",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "100 = đỉnh",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontStyle = FontStyle.Italic
            )
        }
        Spacer(modifier = Modifier.height(14.dp))
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(128.dp)
        ) {
            val w = this.size.width
            val h = this.size.height
            val padH = 12.dp.toPx()
            val padV = 14.dp.toPx()
            val chartW = w - padH * 2
            val chartH = h - padV * 2

            // Subtle reference horizontal lines
            listOf(0.25f, 0.5f, 0.75f, 1f).forEach { level ->
                val y = padV + chartH * (1f - level)
                drawLine(
                    color = gridColor,
                    start = Offset(padH, y),
                    end = Offset(w - padH, y),
                    strokeWidth = 1f
                )
            }

            val step = if (stories.size > 1) chartW / (stories.size - 1) else chartW
            val points = stories.mapIndexed { idx, s ->
                val x = padH + idx * step
                val y = padV + chartH * (1f - (s.dreadScore / 100f))
                Offset(x, y)
            }

            // Area fill
            val fillPath = Path().apply {
                moveTo(points.first().x, h - padV)
                points.forEachIndexed { idx, pt ->
                    if (idx == 0) lineTo(pt.x, pt.y)
                    else {
                        val prev = points[idx - 1]
                        val cx = (prev.x + pt.x) / 2f
                        cubicTo(cx, prev.y, cx, pt.y, pt.x, pt.y)
                    }
                }
                lineTo(points.last().x, h - padV)
                close()
            }
            drawPath(
                path = fillPath,
                brush = Brush.verticalGradient(
                    listOf(peakColor.copy(alpha = 0.30f), lineColor.copy(alpha = 0.04f))
                )
            )

            // Smooth stroke
            val linePath = Path().apply {
                points.forEachIndexed { idx, pt ->
                    if (idx == 0) moveTo(pt.x, pt.y)
                    else {
                        val prev = points[idx - 1]
                        val cx = (prev.x + pt.x) / 2f
                        cubicTo(cx, prev.y, cx, pt.y, pt.x, pt.y)
                    }
                }
            }
            drawPath(
                path = linePath,
                brush = Brush.horizontalGradient(listOf(lineColor, peakColor)),
                style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round)
            )

            // Dots
            points.forEachIndexed { idx, pt ->
                val story = stories[idx]
                val highlighted = selectedEra == null || story.era == selectedEra
                val dotColor = if (story.dreadScore >= 90) peakColor else lineColor
                val alpha = if (highlighted) 1f else 0.28f
                drawCircle(color = dotColor.copy(alpha = alpha * 0.28f), radius = 7.dp.toPx(), center = pt)
                drawCircle(color = dotColor.copy(alpha = alpha), radius = 3.8.dp.toPx(), center = pt)
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = stories.first().yearLabel,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = "Đỉnh điểm: 1945 (99/100)",
                style = MaterialTheme.typography.labelSmall,
                color = peakColor,
                modifier = Modifier.clickable {
                    stories.maxByOrNull { it.dreadScore }?.let(onSelectStory)
                }
            )
            Text(
                text = stories.last().yearLabel,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun QuotePlaqueCard(
    quote: String,
    attribution: String,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surfaceContainer)
            .let { if (onClick != null) it.clickable(onClick = onClick) else it }
            .padding(16.dp)
    ) {
        Box(
            modifier = Modifier
                .width(3.dp)
                .height(64.dp)
                .clip(RoundedCornerShape(2.dp))
                .background(MaterialTheme.colorScheme.primary)
        )
        Spacer(modifier = Modifier.width(14.dp))
        Column {
            Text(
                text = "“$quote”",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontFamily = MaterialTheme.typography.displayLarge.fontFamily,
                    fontStyle = FontStyle.Italic
                ),
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "— $attribution",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}
