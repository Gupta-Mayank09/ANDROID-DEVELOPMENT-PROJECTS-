package com.example.alarmclock

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Switch
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class AlarmAdapter(
    private val items: MutableList<AlarmModel>,
    private val onToggle: (AlarmModel) -> Unit,
    private val onDelete: (AlarmModel) -> Unit
) : RecyclerView.Adapter<AlarmAdapter.Holder>() {
    class Holder(v: View) : RecyclerView.ViewHolder(v) {
        val time: TextView = v.findViewById(R.id.alarmTime)
        val repeat: TextView = v.findViewById(R.id.alarmRepeat)
        val label: TextView = v.findViewById(R.id.alarmLabel)
        val enabled: Switch = v.findViewById(R.id.alarmEnabled)
        val delete: TextView = v.findViewById(R.id.deleteAlarm)
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        Holder(LayoutInflater.from(parent.context).inflate(R.layout.item_alarm, parent, false))
    override fun getItemCount() = items.size
    override fun onBindViewHolder(h: Holder, position: Int) {
        val item = items[position]
        h.time.text = item.timeText()
        h.repeat.text = item.repeat
        h.label.text = item.label
        h.enabled.setOnCheckedChangeListener(null)
        h.enabled.isChecked = item.enabled
        h.enabled.setOnCheckedChangeListener { _, checked -> item.enabled = checked; onToggle(item) }
        h.delete.setOnClickListener { onDelete(item) }
    }
}
