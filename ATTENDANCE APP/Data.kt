package com.example.universityattendance
import android.content.Context
data class Course(val code:String,val name:String,val teacher:String,val percent:Int)
data class Student(val id:String,val name:String,var present:Boolean)
object Data {
 val courses=listOf(Course("DS202","Data Structures","Mr. Amit Sharma",85),Course("DB203","Database Management","Ms. Neha Singh",78),Course("OS204","Operating Systems","Mr. Rajesh Kumar",90),Course("CN205","Computer Networks","Mr. Sandeep Patel",88))
 val students= mutableListOf(Student("STU2023001","Rahul Verma",true),Student("STU2023002","Priya Singh",true),Student("STU2023003","Aman Gupta",false),Student("STU2023004","Sneha Patel",true),Student("STU2023005","Rohit Yadav",true),Student("STU2023006","Karan Shah",true))
}
object Session {
 fun save(c:Context,n:String,id:String,r:String,e:String){c.getSharedPreferences("session",0).edit().putString("name",n).putString("id",id).putString("role",r).putString("email",e).apply()}
 fun get(c:Context,k:String,d:String)=c.getSharedPreferences("session",0).getString(k,d)?:d
}
