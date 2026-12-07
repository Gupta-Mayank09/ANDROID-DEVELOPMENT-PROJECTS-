package com.example.universityattendance
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
class LoginActivity:AppCompatActivity(){
 override fun onCreate(b:Bundle?){super.onCreate(b);setContentView(R.layout.activity_login)
 val email=findViewById<EditText>(R.id.email);val pass=findViewById<EditText>(R.id.password)
 findViewById<TextView>(R.id.registerLink).setOnClickListener{startActivity(Intent(this,RegisterActivity::class.java))}
 findViewById<TextView>(R.id.forgot).setOnClickListener{Toast.makeText(this,"Contact university administrator to reset password",Toast.LENGTH_LONG).show()}
 findViewById<Button>(R.id.login).setOnClickListener{
 val e=email.text.toString().trim();val p=pass.text.toString()
 if(e.isBlank()){email.error="Enter email";return@setOnClickListener};if(p.isBlank()){pass.error="Enter password";return@setOnClickListener}
 val pref=getSharedPreferences("account",0);val saved=pref.getString("email",null)
 val role:String;val name:String;val id:String
 if(saved!=null){if(e!=saved||p!=pref.getString("password","")){Toast.makeText(this,"Invalid login details",Toast.LENGTH_SHORT).show();return@setOnClickListener}
 role=pref.getString("role","Student")!!;name=pref.getString("name","Student")!!;id=pref.getString("id","STU2023001")!!
 }else{role=if(e.contains("instructor",true)||e.contains("teacher",true))"Instructor" else "Student";name=if(role=="Instructor")"Dr. Amit Sharma" else "Rahul Verma";id=if(role=="Instructor")"INS1001" else "STU2023001"}
 Session.save(this,name,id,role,e);startActivity(Intent(this,if(role=="Instructor")InstructorActivity::class.java else StudentActivity::class.java));finish()
 }}
}
