package com.example.alarmclock

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : AppCompatActivity() {
    private lateinit var adapter: AlarmAdapter
    private val alarms = mutableListOf<AlarmModel>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        findViewById<TextView>(R.id.currentTime).text = SimpleDateFormat("hh:mm:ss", Locale.getDefault()).format(Date())
        findViewById<TextView>(R.id.currentDate).text = SimpleDateFormat("EEEE, dd MMMM yyyy", Locale.getDefault()).format(Date())
        alarms.addAll(AlarmStore.get(this))
        adapter = AlarmAdapter(alarms, { a ->
            if (a.enabled) AlarmScheduler.schedule(this, a) else AlarmScheduler.cancel(this, a.id)
            AlarmStore.save(this, alarms)
        }, { a ->
            AlarmScheduler.cancel(this, a.id); alarms.remove(a); AlarmStore.save(this, alarms); adapter.notifyDataSetChanged()
        })
        val list = findViewById<RecyclerView>(R.id.alarmList)
        list.layoutManager = LinearLayoutManager(this); list.adapter = adapter
        findViewById<Button>(R.id.addAlarm).setOnClickListener { startActivity(Intent(this, AddAlarmActivity::class.java)) }
        findViewById<TextView>(R.id.tabAlarm).setOnClickListener { }
        findViewById<TextView>(R.id.tabClock).setOnClickListener { Toast.makeText(this, "Clock tab", Toast.LENGTH_SHORT).show() }
        findViewById<TextView>(R.id.tabTimer).setOnClickListener { Toast.makeText(this, "Timer feature can be added next", Toast.LENGTH_SHORT).show() }
        findViewById<TextView>(R.id.tabStopwatch).setOnClickListener { Toast.makeText(this, "Stopwatch feature can be added next", Toast.LENGTH_SHORT).show() }
    }
    override fun onResume() { super.onResume(); if (::adapter.isInitialized) { val latest=AlarmStore.get(this); alarms.clear(); alarms.addAll(latest); adapter.notifyDataSetChanged() } }
}
