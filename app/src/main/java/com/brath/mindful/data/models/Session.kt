package com.brath.mindful.data.models

data class Session(
    val id: String = "",
    val userId: String = "",
    val timestamp: Long = System.currentTimeMillis(),
    val totalDurationMs: Long = 0L,
    val complexId: String? = null,
    val metrics: SessionMetrics = SessionMetrics()
)

data class SessionMetrics(
    val avgHeartRate: Int = 0,
    val avgCadence: Int = 0,
    // gpsRoute could be a list of custom GeoPoint data classes, simplified for now
    val gpsRoute: List<GeoPoint> = emptyList()
)

data class GeoPoint(
    val latitude: Double = 0.0,
    val longitude: Double = 0.0
)
