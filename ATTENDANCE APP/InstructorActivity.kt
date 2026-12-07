package com.example.universityattendance
import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
class InstructorActivity:AppCompatActivity(){override fun onCreate(b:Bundle?){super.onCreate(b);setContentView(R.layout.activity_instructor)
 findViewById<TextView>(R.id.instructorName).text=Session.get(this,"name","Dr. Amit Sharma");findViewById<TextView>(R.id.instructorId).text="ID: "+Session.get(this,"id","INS1001")
 findViewById<TextView>(R.id.roster).setOnClickListener{startActivity(Intent(this,RosterActivity::class.java))}
 findViewById<TextView>(R.id.mark).setOnClickListener{startActivity(Intent(this,RosterActivity::class.java))}
 findViewById<TextView>(R.id.myCourses).setOnClickListener{startActivity(Intent(this,CoursesActivity::class.java))}
 findViewById<TextView>(R.id.reports).setOnClickListener{android.widget.Toast.makeText(this,"Present: ${Data.students.count{it.present}} / ${Data.students.size}",1).show()}
 listOf(R.id.notice,R.id.settings).forEach{findViewById<TextView>(it).setOnClickListener{android.widget.Toast.makeText(this,"Feature demo",0).show()}}
}}
