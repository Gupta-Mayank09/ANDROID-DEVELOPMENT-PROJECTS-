package com.example.universityattendance
import android.os.Bundle
import android.view.*
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.*
class CoursesActivity:AppCompatActivity(){override fun onCreate(b:Bundle?){super.onCreate(b);setContentView(R.layout.activity_courses);findViewById<TextView>(R.id.back).setOnClickListener{finish()}
 val rv=findViewById<RecyclerView>(R.id.list);rv.layoutManager=LinearLayoutManager(this);rv.adapter=object:RecyclerView.Adapter<H>(){
 override fun onCreateViewHolder(p:ViewGroup,t:Int)=H(layoutInflater.inflate(R.layout.item_course,p,false))
 override fun getItemCount()=Data.courses.size
 override fun onBindViewHolder(h:H,i:Int){val c=Data.courses[i];h.name.text=c.name;h.code.text=c.code;h.teacher.text=c.teacher;h.percent.text="${c.percent}%"}
 };}}
class H(v:View):RecyclerView.ViewHolder(v){val name:TextView=v.findViewById(R.id.name);val code:TextView=v.findViewById(R.id.code);val teacher:TextView=v.findViewById(R.id.teacher);val percent:TextView=v.findViewById(R.id.percent)}
