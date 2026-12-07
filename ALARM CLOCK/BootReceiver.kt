package com.example.alarmclock
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED)
            AlarmStore.get(context).filter { it.enabled }.forEach { AlarmScheduler.schedule(context, it) }
    }
}
