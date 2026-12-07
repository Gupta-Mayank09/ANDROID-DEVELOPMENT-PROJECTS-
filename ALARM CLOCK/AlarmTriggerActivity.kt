package com.example.alarmclock

import android.app.NotificationManager
import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar

class AlarmTriggerActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState); setContentView(R.layout.alarm_trigger)
        val id = intent.getIntExtra("alarm_id", -1)
        findViewById<TextView>(R.id.triggerTime).text = intent.getStringExtra("time") ?: "07:30 AM"
        findViewById<TextView>(R.id.triggerLabel).text = intent.getStringExtra("label") ?: "Good Morning"
        findViewById<Button>(R.id.stopAlarm).setOnClickListener {
            (getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager).cancel(id)
            finish()
        }
        findViewById<Button>(R.id.snoozeAlarm).setOnClickListener {
            val alarms = AlarmStore.get(this); val a = alarms.find { it.id == id }
            if (a != null) {
                val cal = Calendar.getInstance().apply { add(Calendar.MINUTE, 5) }
                val snooze = a.copy(hour = cal.get(Calendar.HOUR_OF_DAY), minute = cal.get(Calendar.MINUTE), repeat = "Never", enabled = true)
                val temp = AlarmStore.get(this); temp.removeAll { it.id == id }; temp.add(snooze); AlarmStore.save(this, temp)
                AlarmScheduler.schedule(this, snooze)
            }
            (getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager).cancel(id); finish()
        }
    }
}
