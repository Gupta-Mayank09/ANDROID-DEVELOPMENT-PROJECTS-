package com.example.universityattendance
import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
class StudentActivity:AppCompatActivity(){override fun onCreate(b:Bundle?){super.onCreate(b);setContentView(R.layout.activity_student)
 findViewById<TextView>(R.id.userName).text=Session.get(this,"name","Rahul Verma");findViewById<TextView>(R.id.userId).text="ID: "+Session.get(this,"id","STU2023001")
 findViewById<TextView>(R.id.courses).setOnClickListener{startActivity(Intent(this,CoursesActivity::class.java))}
 findViewById<TextView>(R.id.attendance).setOnClickListener{startActivity(Intent(this,AttendanceActivity::class.java))}
 findViewById<TextView>(R.id.navCourses).setOnClickListener{startActivity(Intent(this,CoursesActivity::class.java))}
 findViewById<TextView>(R.id.navAttendance).setOnClickListener{startActivity(Intent(this,AttendanceActivity::class.java))}
 listOf(R.id.profile,R.id.notices,R.id.calendar,R.id.settings,R.id.navProfile).forEach{findViewById<TextView>(it).setOnClickListener{android.widget.Toast.makeText(this,"Feature demo",0).show()}}
}}
