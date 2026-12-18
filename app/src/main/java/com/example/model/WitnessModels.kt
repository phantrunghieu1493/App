package com.example.model

enum class Era(val label: String, val periodLabel: String, val threatBaseline: Float) {
    PREHISTORIC("Tiền Sử", "40.000–10.000 TCN", 0.25f),
    AGRICULTURAL("Nông Nghiệp", "10.000–3.500 TCN", 0.42f),
    INDUSTRIAL("Công Nghiệp", "1850–1918", 0.72f),
    ATOMIC("Nguyên Tử & Vũ Trụ", "1945–1969", 0.92f),
    MODERN("Kỷ Nhân Sinh", "1990–Hiện tại", 0.88f)
}

enum class ArtKind {
    MAMMOTH_PHOTO,
    WOLF_CANVAS,
    HORSE_CANVAS,
    WHALE_PHOTO,
    PIGEON_CANVAS,
    WAR_BIRD_CANVAS,
    CROW_PHOTO,
    LAIKA_PHOTO,
    ORANGUTAN_CANVAS,
    TURTLE_CANVAS
}

enum class FontScalePreset(val label: String, val multiplier: Float) {
    SMALL("Nhỏ", 0.92f),
    MEDIUM("Vừa", 1.0f),
    LARGE("Lớn", 1.15f)
}

data class SensorySnapshot(
    val sight: String,
    val sound: String,
    val smell: String,
    val feeling: String
)

data class PerceptionMetrics(
    val hearingShock: Float,    // 0f..1f
    val habitatLoss: Float,     // 0f..1f
    val skyChange: Float,       // 0f..1f
    val dreadIndex: Float       // 0f..1f
)

data class TimelineStatComparison(
    val label: String,
    val beforeValue: String,
    val afterValue: String,
    val note: String
)

data class WitnessStory(
    val id: String,
    val catalogCode: String,
    val animalName: String,
    val latinName: String,
    val era: Era,
    val yearLabel: String,
    val locationLabel: String,
    val title: String,
    val humanEventTitle: String,
    val hauntingQuote: String,
    val shortHook: String,
    val monologueParagraphs: List<String>,
    val historicalSummary: String,
    val historicalFacts: List<String>,
    val humanTextbookView: String,
    val animalWitnessView: String,
    val humanCallsIt: String,
    val animalUnderstandsIt: String,
    val sensory: SensorySnapshot,
    val metrics: PerceptionMetrics,
    val statComparison: TimelineStatComparison,
    val dreadScore: Int, // 1..100
    val readingMinutes: Int,
    val artKind: ArtKind,
    val isFeatured: Boolean = false
)

enum class AppTab(val route: String) {
    DISCOVER("discover"),
    TIMELINE("timeline"),
    LENS("lens"),
    ARCHIVE("archive")
}

data class MainUiState(
    val stories: List<WitnessStory> = emptyList(),
    val selectedEraFilter: Era? = null,
    val selectedLensStoryId: String = "mammoth",
    val lensBalance: Float = 0.72f, // 0f = human textbook, 1f = animal witness
    val readIds: Set<String> = emptySet(),
    val bookmarkedIds: Set<String> = emptySet(),
    val savedQuotes: Set<String> = emptySet(),
    val darkTheme: Boolean = true,
    val fontScale: FontScalePreset = FontScalePreset.MEDIUM,
    val activeStoryId: String? = null
) {
    val filteredStories: List<WitnessStory>
        get() = if (selectedEraFilter == null) stories else stories.filter { it.era == selectedEraFilter }

    val featuredStories: List<WitnessStory>
        get() = stories.filter { it.isFeatured }

    val activeStory: WitnessStory?
        get() = stories.firstOrNull { it.id == activeStoryId }

    val selectedLensStory: WitnessStory?
        get() = stories.firstOrNull { it.id == selectedLensStoryId } ?: stories.firstOrNull()

    val bookmarkedStories: List<WitnessStory>
        get() = stories.filter { bookmarkedIds.contains(it.id) }
}
