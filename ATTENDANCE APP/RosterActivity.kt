package com.example.universityattendance
import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.*
class RosterActivity:AppCompatActivity(){override fun onCreate(b:Bundle?){super.onCreate(b);setContentView(R.layout.activity_roster);findViewById<TextView>(R.id.back).setOnClickListener{finish()}
 val sp=findViewById<Spinner>(R.id.course);sp.adapter=ArrayAdapter(this,android.R.layout.simple_spinner_dropdown_item,Data.courses.map{"${it.name} (${it.code})"})
 findViewById<TextView>(R.id.count).text="Total Students: ${Data.students.size}"
 val rv=findViewById<RecyclerView>(R.id.rosterList);rv.layoutManager=LinearLayoutManager(this);rv.adapter=object:RecyclerView.Adapter<SH>(){
 override fun onCreateViewHolder(p:ViewGroup,t:Int)=SH(layoutInflater.inflate(R.layout.item_student,p,false));override fun getItemCount()=Data.students.size
 override fun onBindViewHolder(h:SH,i:Int){val s=Data.students[i];h.name.text=s.name;h.id.text=s.id;fun draw(){h.status.text=if(s.present)"P" else "A";h.status.setBackgroundResource(if(s.present)R.drawable.present_bg else R.drawable.absent_bg)};draw();h.status.setOnClickListener{s.present=!s.present;draw()}}
 }}}
class SH(v:View):RecyclerView.ViewHolder(v){val name:TextView=v.findViewById(R.id.name);val id:TextView=v.findViewById(R.id.sid);val status:TextView=v.findViewById(R.id.status)}
