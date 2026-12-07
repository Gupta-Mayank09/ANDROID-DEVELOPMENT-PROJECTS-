package com.example.alarmclock

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

object AlarmStore {
    private const val PREF = "alarm_store"
    private const val KEY = "alarms"
    fun get(context: Context): MutableList<AlarmModel> {
        val raw = context.getSharedPreferences(PREF, 0).getString(KEY, "[]") ?: "[]"
        val result = mutableListOf<AlarmModel>()
        try {
            val arr = JSONArray(raw)
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                result.add(AlarmModel(o.getInt("id"), o.getInt("hour"), o.getInt("minute"),
                    o.optString("label", "Alarm"), o.optString("repeat", "Never"),
                    o.optString("ringtone", "Default (Cesium)"), o.optBoolean("vibrate", true),
                    o.optBoolean("enabled", true)))
            }
        } catch (_: Exception) { }
        return result
    }
    fun save(context: Context, alarms: List<AlarmModel>) {
        val arr = JSONArray()
        alarms.forEach { a ->
            arr.put(JSONObject().put("id", a.id).put("hour", a.hour).put("minute", a.minute)
                .put("label", a.label).put("repeat", a.repeat).put("ringtone", a.ringtone)
                .put("vibrate", a.vibrate).put("enabled", a.enabled))
        }
        context.getSharedPreferences(PREF, 0).edit().putString(KEY, arr.toString()).apply()
    }
}
