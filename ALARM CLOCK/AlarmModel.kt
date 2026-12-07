package com.example.alarmclock

data class AlarmModel(
    val id: Int,
    val hour: Int,
    val minute: Int,
    val label: String = "Alarm",
    val repeat: String = "Never",
    val ringtone: String = "Default (Cesium)",
    val vibrate: Boolean = true,
    var enabled: Boolean = true
) {
    fun timeText(): String {
        val h = if (hour % 12 == 0) 12 else hour % 12
        return "%02d:%02d %s".format(h, minute, if (hour < 12) "AM" else "PM")
    }
}
