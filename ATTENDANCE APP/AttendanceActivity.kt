package com.example.universityattendance
import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.*
class AttendanceActivity:AppCompatActivity(){override fun onCreate(b:Bundle?){super.onCreate(b);setContentView(R.layout.activity_attendance);findViewById<TextView>(R.id.back).setOnClickListener{finish()}
 val sp=findViewById<Spinner>(R.id.course);sp.adapter=ArrayAdapter(this,android.R.layout.simple_spinner_dropdown_item,Data.courses.map{"${it.name} (${it.code})"})
 val progress=findViewById<ProgressBar>(R.id.progress);val pct=findViewById<TextView>(R.id.percent)
 sp.onItemSelectedListener=object:AdapterView.OnItemSelectedListener{override fun onNothingSelected(p:AdapterView<*>?){};override fun onItemSelected(p:AdapterView<*>?,v:View?,i:Int,id:Long){progress.progress=Data.courses[i].percent;pct.text="${Data.courses[i].percent}%"}}
 val rv=findViewById<RecyclerView>(R.id.records);rv.layoutManager=LinearLayoutManager(this);rv.adapter=object:RecyclerView.Adapter<RH>(){
 val dates=listOf("14 May 2024","12 May 2024","10 May 2024","07 May 2024","05 May 2024")
 override fun onCreateViewHolder(p:ViewGroup,t:Int)=RH(layoutInflater.inflate(R.layout.item_record,p,false));override fun getItemCount()=dates.size
 override fun onBindViewHolder(h:RH,i:Int){h.date.text=dates[i];h.status.text=if(i==2)"Absent" else "Present"}
 }}}
class RH(v:View):RecyclerView.ViewHolder(v){val date:TextView=v.findViewById(R.id.date);val status:TextView=v.findViewById(R.id.status)}
