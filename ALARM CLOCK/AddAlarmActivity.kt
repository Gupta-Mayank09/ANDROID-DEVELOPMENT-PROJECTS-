package com.example.alarmclock

import android.app.TimePickerDialog
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar

class AddAlarmActivity : AppCompatActivity() {
    private var hour = 7
    private var minute = 30
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState); setContentView(R.layout.activity_add_alarm)
        val picker = findViewById<TimePicker>(R.id.timePicker)
        picker.setIs24HourView(false)
        picker.hour = hour; picker.minute = minute
        val repeat = findViewById<Spinner>(R.id.repeatSpinner)
        repeat.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item,
            listOf("Never", "Every day", "Weekdays", "Weekends"))
        val ringtone = findViewById<Spinner>(R.id.ringtoneSpinner)
        ringtone.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item,
            listOf("Default (Cesium)", "Classic Bell", "Gentle", "Digital"))
        findViewById<Button>(R.id.saveAlarm).setOnClickListener {
            hour = picker.hour; minute = picker.minute
            val label = findViewById<EditText>(R.id.alarmLabelInput).text.toString().ifBlank { "Good Morning" }
            val a = AlarmModel((System.currentTimeMillis() % Int.MAX_VALUE).toInt(), hour, minute, label,
                repeat.selectedItem.toString(), ringtone.selectedItem.toString(),
                findViewById<Switch>(R.id.vibrateSwitch).isChecked, true)
            val list = AlarmStore.get(this); list.add(a); AlarmStore.save(this, list); AlarmScheduler.schedule(this, a)
            Toast.makeText(this, "Alarm saved", Toast.LENGTH_SHORT).show(); finish()
        }
        findViewById<TextView>(R.id.cancel).setOnClickListener { finish() }
    }
}
