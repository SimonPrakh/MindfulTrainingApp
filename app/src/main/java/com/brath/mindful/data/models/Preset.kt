package com.brath.mindful.data.models

data class Preset(
    val id: String = "",
    val userId: String = "",
    val type: PresetType = PresetType.STATIC,
    val baseTimeMs: Long = 0L,
    val breathingPhases: BreathingPhases? = null,
    val psychologicalTimer: PsychologicalTimer? = null,
    val isAiGenerated: Boolean = false
)

enum class PresetType {
    STATIC, PRANAYAMA, RUN
}

data class BreathingPhases(
    val inhale: Int = 0,
    val hold1: Int = 0,
    val exhale: Int = 0,
    val hold2: Int = 0
)

data class PsychologicalTimer(
    val duckingStartPct: Int = 30,
    val silenceStartPct: Int = 70
)
