package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.example.R
import com.example.model.ArtKind
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun WitnessArtwork(
    artKind: ArtKind,
    contentDescription: String?,
    modifier: Modifier = Modifier
) {
    when (artKind) {
        ArtKind.MAMMOTH_PHOTO -> Image(
            painter = painterResource(R.drawable.img_hero_mammoth),
            contentDescription = contentDescription,
            contentScale = ContentScale.Crop,
            modifier = modifier
        )
        ArtKind.WHALE_PHOTO -> Image(
            painter = painterResource(R.drawable.img_whale_ocean),
            contentDescription = contentDescription,
            contentScale = ContentScale.Crop,
            modifier = modifier
        )
        ArtKind.CROW_PHOTO -> Image(
            painter = painterResource(R.drawable.img_crow_atomic),
            contentDescription = contentDescription,
            contentScale = ContentScale.Crop,
            modifier = modifier
        )
        ArtKind.LAIKA_PHOTO -> Image(
            painter = painterResource(R.drawable.img_laika_space),
            contentDescription = contentDescription,
            contentScale = ContentScale.Crop,
            modifier = modifier
        )
        ArtKind.WOLF_CANVAS -> ProceduralCanvasArt(modifier = modifier) { drawWolfFenceScene() }
        ArtKind.HORSE_CANVAS -> ProceduralCanvasArt(modifier = modifier) { drawHorseReinsScene() }
        ArtKind.PIGEON_CANVAS -> ProceduralCanvasArt(modifier = modifier) { drawPigeonCloudScene() }
        ArtKind.WAR_BIRD_CANVAS -> ProceduralCanvasArt(modifier = modifier) { drawWarSkyScene() }
        ArtKind.ORANGUTAN_CANVAS -> ProceduralCanvasArt(modifier = modifier) { drawOrangutanCanopyScene() }
        ArtKind.TURTLE_CANVAS -> ProceduralCanvasArt(modifier = modifier) { drawTurtleOceanScene() }
    }
}

@Composable
private fun ProceduralCanvasArt(
    modifier: Modifier = Modifier,
    onDrawArt: DrawScope.() -> Unit
) {
    Box(modifier = modifier.background(Color(0xFF0E1015))) {
        Canvas(modifier = Modifier.fillMaxSize(), onDraw = onDrawArt)
    }
}

private fun DrawScope.drawWolfFenceScene() {
    val w = size.width
    val h = size.height
    drawRect(
        brush = Brush.verticalGradient(
            listOf(Color(0xFF141B29), Color(0xFF1E2633), Color(0xFF12151C))
        )
    )
    // Pale atmospheric moon glow
    val moonCenter = Offset(w * 0.72f, h * 0.30f)
    drawCircle(
        brush = Brush.radialGradient(
            listOf(Color(0x66F1D79A), Color(0x22E5A952), Color.Transparent),
            center = moonCenter,
            radius = h * 0.50f
        ),
        radius = h * 0.50f,
        center = moonCenter
    )
    drawCircle(color = Color(0xFFEDE2C4), radius = h * 0.12f, center = moonCenter)

    // Distant pine ridge
    val ridge = Path().apply {
        moveTo(0f, h * 0.72f)
        lineTo(w * 0.18f, h * 0.58f)
        lineTo(w * 0.35f, h * 0.68f)
        lineTo(w * 0.56f, h * 0.56f)
        lineTo(w * 0.78f, h * 0.66f)
        lineTo(w, h * 0.60f)
        lineTo(w, h)
        lineTo(0f, h)
        close()
    }
    drawPath(ridge, color = Color(0xFF0F131A))

    // Wolf silhouette facing the divided meadow
    val wolf = Path().apply {
        val bx = w * 0.24f
        val by = h * 0.80f
        moveTo(bx - w * 0.08f, by)
        lineTo(bx - w * 0.06f, by - h * 0.14f)
        lineTo(bx - w * 0.02f, by - h * 0.22f)
        lineTo(bx + w * 0.03f, by - h * 0.28f) // head rise
        lineTo(bx + w * 0.06f, by - h * 0.38f) // snout howling up
        lineTo(bx + w * 0.08f, by - h * 0.36f)
        lineTo(bx + w * 0.055f, by - h * 0.27f)
        lineTo(bx + w * 0.085f, by - h * 0.18f)
        lineTo(bx + w * 0.09f, by)
        close()
    }
    drawPath(wolf, color = Color(0xFF080A0D))
    // Subtle moonlit rim highlight along wolf silhouette
    drawCircle(color = Color(0xFFE5A952), radius = h * 0.015f, center = Offset(w * 0.285f, h * 0.495f))

    // Dividing wooden/wire fence cutting straight across the land
    val fenceColor = Color(0xFF8E744B)
    for (i in 1..6) {
        val fx = w * (0.38f + i * 0.11f)
        drawLine(fenceColor, Offset(fx, h * 0.56f), Offset(fx, h * 0.96f), strokeWidth = w * 0.008f)
    }
    drawLine(Color(0xBBE5A952), Offset(w * 0.42f, h * 0.65f), Offset(w, h * 0.65f), strokeWidth = h * 0.008f)
    drawLine(Color(0x88E5A952), Offset(w * 0.42f, h * 0.77f), Offset(w, h * 0.77f), strokeWidth = h * 0.006f)
}

private fun DrawScope.drawHorseReinsScene() {
    val w = size.width
    val h = size.height
    drawRect(
        brush = Brush.verticalGradient(
            listOf(Color(0xFF281C15), Color(0xFF51341F), Color(0xFF171310))
        )
    )
    // Setting steppe sun
    val sunCenter = Offset(w * 0.28f, h * 0.44f)
    drawCircle(
        brush = Brush.radialGradient(
            listOf(Color(0xAAEDB35E), Color(0x33D96455), Color.Transparent),
            center = sunCenter,
            radius = h * 0.60f
        ),
        radius = h * 0.60f,
        center = sunCenter
    )
    // Rolling wind arcs
    for (i in 0..4) {
        val yBase = h * (0.24f + i * 0.10f)
        val arc = Path().apply {
            moveTo(0f, yBase)
            cubicTo(w * 0.35f, yBase - h * 0.08f, w * 0.65f, yBase + h * 0.06f, w, yBase - h * 0.02f)
        }
        drawPath(arc, color = Color(0x30F0EBE1), style = Stroke(width = 2f, cap = StrokeCap.Round))
    }
    // Steppe ground
    drawRect(
        brush = Brush.verticalGradient(listOf(Color(0xFF1F1712), Color(0xFF0C0A09))),
        topLeft = Offset(0f, h * 0.74f),
        size = Size(w, h * 0.26f)
    )
    // Stylized rearing horse head & neck silhouette
    val horse = Path().apply {
        moveTo(w * 0.56f, h)
        cubicTo(w * 0.52f, h * 0.65f, w * 0.58f, h * 0.35f, w * 0.72f, h * 0.25f)
        lineTo(w * 0.76f, h * 0.14f) // ear
        lineTo(w * 0.79f, h * 0.24f)
        lineTo(w * 0.89f, h * 0.42f) // nose bridge
        lineTo(w * 0.85f, h * 0.50f) // muzzle
        lineTo(w * 0.75f, h * 0.44f)
        cubicTo(w * 0.70f, h * 0.60f, w * 0.76f, h * 0.78f, w * 0.78f, h)
        close()
    }
    drawPath(horse, color = Color(0xFF0F0C0A))
    // Golden geometric bridle/reins pulling backward
    val bridle = Path().apply {
        moveTo(w * 0.85f, h * 0.46f)
        lineTo(w * 0.73f, h * 0.35f)
        moveTo(w * 0.82f, h * 0.48f)
        quadraticTo(w * 0.48f, h * 0.66f, 0f, h * 0.58f)
    }
    drawPath(bridle, color = Color(0xFFE5A952), style = Stroke(width = h * 0.014f, cap = StrokeCap.Round))
    drawCircle(color = Color(0xFFE5A952), radius = h * 0.022f, center = Offset(w * 0.82f, h * 0.48f))
}

private fun DrawScope.drawPigeonCloudScene() {
    val w = size.width
    val h = size.height
    drawRect(
        brush = Brush.verticalGradient(
            listOf(Color(0xFF1A222E), Color(0xFF3A3542), Color(0xFF1B191E))
        )
    )
    // Pale disappearing horizon band
    drawRect(
        brush = Brush.verticalGradient(listOf(Color.Transparent, Color(0x66E0A86E), Color(0xFF141316))),
        topLeft = Offset(0f, h * 0.55f),
        size = Size(w, h * 0.45f)
    )
    // Sweeping flock fading from dense left to empty right
    for (i in 0 until 42) {
        val t = i / 42f
        val px = w * (0.04f + (t * 0.72f))
        val wave = sin(t * PI * 3.0).toFloat()
        val spread = ((i * 73) % 100) / 100f - 0.5f
        val py = h * (0.40f + wave * 0.14f + spread * (0.34f * (1f - t * 0.65f)))
        val birdSize = (w * 0.026f) * (1f - t * 0.45f)
        val alpha = (0.90f * (1f - t * 0.82f)).coerceIn(0.10f, 0.90f)
        val wing = Path().apply {
            moveTo(px - birdSize, py - birdSize * 0.4f)
            quadraticTo(px - birdSize * 0.3f, py - birdSize * 0.8f, px, py)
            quadraticTo(px + birdSize * 0.3f, py - birdSize * 0.8f, px + birdSize, py - birdSize * 0.4f)
        }
        drawPath(wing, color = Color(0xFFECE3D2).copy(alpha = alpha), style = Stroke(width = 2.6f, cap = StrokeCap.Round))
    }
    // Lone telegraph poles along horizon
    for (i in 0..3) {
        val x = w * (0.15f + i * 0.24f)
        drawLine(Color(0xFF0F1013), Offset(x, h * 0.62f), Offset(x, h), strokeWidth = w * 0.012f)
        drawLine(Color(0xFF0F1013), Offset(x - w * 0.03f, h * 0.67f), Offset(x + w * 0.03f, h * 0.67f), strokeWidth = h * 0.014f)
    }
    drawLine(Color(0xAA8B7356), Offset(0f, h * 0.67f), Offset(w, h * 0.67f), strokeWidth = 1.6f)
}

private fun DrawScope.drawWarSkyScene() {
    val w = size.width
    val h = size.height
    drawRect(
        brush = Brush.verticalGradient(
            listOf(Color(0xFF1A191B), Color(0xFF3A2B26), Color(0xFF171312))
        )
    )
    // Dramatic diagonal searchlight cones
    val beam1 = Path().apply {
        moveTo(w * 0.16f, h)
        lineTo(w * 0.44f, 0f)
        lineTo(w * 0.56f, 0f)
        close()
    }
    drawPath(beam1, brush = Brush.verticalGradient(listOf(Color(0x18F4D8A0), Color(0x45E5A952))))
    val beam2 = Path().apply {
        moveTo(w * 0.85f, h)
        lineTo(w * 0.30f, 0f)
        lineTo(w * 0.40f, 0f)
        close()
    }
    drawPath(beam2, brush = Brush.verticalGradient(listOf(Color(0x12F0EBE1), Color(0x32D96455))))

    // Swirling sulfur haze layers
    for (i in 0..3) {
        drawOval(
            color = Color(0x28D97852),
            topLeft = Offset(w * (-0.1f + i * 0.25f), h * (0.58f + (i % 2) * 0.08f)),
            size = Size(w * 0.55f, h * 0.35f)
        )
    }
    // Brave messenger dove flying sharply across the storm
    val cx = w * 0.52f
    val cy = h * 0.42f
    val dove = Path().apply {
        moveTo(cx - w * 0.13f, cy - h * 0.14f)
        quadraticTo(cx - w * 0.02f, cy - h * 0.08f, cx + w * 0.02f, cy)
        lineTo(cx + w * 0.12f, cy - h * 0.06f)
        quadraticTo(cx + w * 0.04f, cy + h * 0.07f, cx - w * 0.06f, cy + h * 0.05f)
        close()
    }
    drawPath(dove, color = Color(0xFFF2ECE0))
    drawCircle(color = Color(0xFFE5A952), radius = h * 0.018f, center = Offset(cx + w * 0.02f, cy + h * 0.03f))
}

private fun DrawScope.drawOrangutanCanopyScene() {
    val w = size.width
    val h = size.height
    drawRect(
        brush = Brush.verticalGradient(
            listOf(Color(0xFF14241D), Color(0xFF1E372B), Color(0xFF1B1914))
        )
    )
    // Lush emerald canopy left vs harsh cleared amber gap right
    drawRect(
        brush = Brush.horizontalGradient(
            listOf(Color.Transparent, Color(0x45D97D45), Color(0x90E5A952))
        )
    )
    // Layered tree trunks on left
    for (i in 0..4) {
        val tx = w * (0.06f + i * 0.10f)
        val tw = w * (0.032f - i * 0.003f)
        drawRect(
            color = Color(0xFF0D1712).copy(alpha = 0.85f),
            topLeft = Offset(tx, h * 0.18f),
            size = Size(tw, h * 0.82f)
        )
    }
    // High canopy leaves top-left
    drawCircle(Color(0xFF193226), radius = h * 0.34f, center = Offset(w * 0.14f, h * 0.18f))
    drawCircle(Color(0xFF214232), radius = h * 0.28f, center = Offset(w * 0.35f, h * 0.12f))
    // Saw-cut stumps on the right
    for (i in 0..3) {
        val sx = w * (0.58f + i * 0.105f)
        val sh = h * (0.20f - (i % 2) * 0.05f)
        drawRect(color = Color(0xFF1F1611), topLeft = Offset(sx, h - sh), size = Size(w * 0.055f, sh))
        drawOval(
            color = Color(0xFFDC9C54),
            topLeft = Offset(sx - 2f, h - sh - h * 0.02f),
            size = Size(w * 0.055f + 4f, h * 0.04f)
        )
    }
    // Soft glowing sun disc sinking into cleared smoke
    drawCircle(
        brush = Brush.radialGradient(
            listOf(Color(0xAAF5C47B), Color.Transparent),
            center = Offset(w * 0.78f, h * 0.42f),
            radius = h * 0.35f
        ),
        radius = h * 0.35f,
        center = Offset(w * 0.78f, h * 0.42f)
    )
}

private fun DrawScope.drawTurtleOceanScene() {
    val w = size.width
    val h = size.height
    drawRect(
        brush = Brush.verticalGradient(
            listOf(Color(0xFF143C4A), Color(0xFF0E2633), Color(0xFF09131C))
        )
    )
    // City glow piercing water surface
    drawCircle(
        brush = Brush.radialGradient(
            listOf(Color(0x55F3C677), Color.Transparent),
            center = Offset(w * 0.75f, 0f),
            radius = h * 0.70f
        ),
        radius = h * 0.70f,
        center = Offset(w * 0.75f, 0f)
    )
    // Drifting translucent "ghost jellyfish" ribbons (plastic bags)
    for (i in 0..3) {
        val bx = w * (0.58f + i * 0.11f)
        val by = h * (0.26f + (i % 2) * 0.22f)
        val bag = Path().apply {
            moveTo(bx - w * 0.03f, by)
            quadraticTo(bx, by - h * 0.10f, bx + w * 0.03f, by)
            lineTo(bx + w * 0.04f, by + h * 0.12f)
            lineTo(bx + w * 0.01f, by + h * 0.08f)
            lineTo(bx - w * 0.02f, by + h * 0.14f)
            close()
        }
        drawPath(bag, color = Color(0x45E5F4F8))
        drawPath(bag, color = Color(0x88CFEBF2), style = Stroke(width = 1.5f))
    }
    // Sea turtle silhouette swimming calmly toward the right
    val tx = w * 0.34f
    val ty = h * 0.56f
    // Flippers
    val topFlipper = Path().apply {
        moveTo(tx + w * 0.02f, ty - h * 0.04f)
        quadraticTo(tx + w * 0.12f, ty - h * 0.22f, tx - w * 0.02f, ty - h * 0.20f)
        close()
    }
    val bottomFlipper = Path().apply {
        moveTo(tx + w * 0.02f, ty + h * 0.04f)
        quadraticTo(tx + w * 0.14f, ty + h * 0.26f, tx - w * 0.02f, ty + h * 0.16f)
        close()
    }
    drawPath(topFlipper, color = Color(0xFF0A171E))
    drawPath(bottomFlipper, color = Color(0xFF0A171E))
    // Shell
    drawOval(
        color = Color(0xFF0A171E),
        topLeft = Offset(tx - w * 0.15f, ty - h * 0.11f),
        size = Size(w * 0.24f, h * 0.22f)
    )
    drawOval(
        color = Color(0x8872A388),
        topLeft = Offset(tx - w * 0.12f, ty - h * 0.08f),
        size = Size(w * 0.18f, h * 0.16f),
        style = Stroke(width = 2.2f)
    )
    // Head
    drawOval(
        color = Color(0xFF0A171E),
        topLeft = Offset(tx + w * 0.07f, ty - h * 0.04f),
        size = Size(w * 0.09f, h * 0.08f)
    )
    // Ambient floating particles
    for (i in 0..14) {
        val angle = i * 2.4f
        val px = (cos(angle) * 0.42f + 0.5f) * w
        val py = (sin(angle * 1.3f) * 0.40f + 0.5f) * h
        drawCircle(color = Color(0x40F0EBE1), radius = 2.4f, center = Offset(px, py))
    }
}
