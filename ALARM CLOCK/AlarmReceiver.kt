package com.example.alarmclock

import android.app.*
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat

class AlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val id = intent.getIntExtra("alarm_id", 1)
        val label = intent.getStringExtra("label") ?: "Alarm"
        val time = intent.getStringExtra("time") ?: ""
        val channelId = "alarm_channel"
        val nm = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        if (Build.VERSION.SDK_INT >= 26) nm.createNotificationChannel(
            NotificationChannel(channelId, "Alarms", NotificationManager.IMPORTANCE_HIGH).apply {
                description = "Scheduled alarm notifications"
                lockscreenVisibility = Notification.VISIBILITY_PUBLIC
            })
        val open = Intent(context, AlarmTriggerActivity::class.java).putExtra("alarm_id", id)
            .putExtra("label", label).putExtra("time", time)
        val pi = PendingIntent.getActivity(context, id, open,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
        val notification = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
            .setContentTitle(label).setContentText("$time • Good Morning")
            .setCategory(NotificationCompat.CATEGORY_ALARM).setPriority(NotificationCompat.PRIORITY_MAX)
            .setFullScreenIntent(pi, true).setContentIntent(pi).setAutoCancel(true).build()
        try { NotificationManagerCompat.from(context).notify(id, notification) } catch (_: SecurityException) { }
        val alarms = AlarmStore.get(context)
        val alarm = alarms.find { it.id == id }
        if (alarm != null) {
            if (alarm.repeat == "Never") { alarm.enabled = false; AlarmStore.save(context, alarms) }
            else AlarmScheduler.schedule(context, alarm)
        }
    }
}
