package com.example.universityattendance
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
class RegisterActivity:AppCompatActivity(){
 override fun onCreate(b:Bundle?){super.onCreate(b);setContentView(R.layout.activity_register)
 val n=findViewById<EditText>(R.id.fullName);val e=findViewById<EditText>(R.id.email);val id=findViewById<EditText>(R.id.userId);val p=findViewById<EditText>(R.id.password);val cp=findViewById<EditText>(R.id.confirm);val role=findViewById<Spinner>(R.id.role)
 role.adapter=ArrayAdapter(this,android.R.layout.simple_spinner_dropdown_item,listOf("Student","Instructor"))
 findViewById<TextView>(R.id.loginLink).setOnClickListener{finish()}
 findViewById<Button>(R.id.create).setOnClickListener{
 if(listOf(n.text.toString(),e.text.toString(),id.text.toString(),p.text.toString()).any{it.isBlank()}){Toast.makeText(this,"Complete all fields",Toast.LENGTH_SHORT).show();return@setOnClickListener}
 if(!e.text.contains("@")){e.error="Enter valid email";return@setOnClickListener};if(p.text.length<4){p.error="Minimum 4 characters";return@setOnClickListener};if(p.text.toString()!=cp.text.toString()){cp.error="Passwords do not match";return@setOnClickListener}
 getSharedPreferences("account",0).edit().putString("name",n.text.toString()).putString("email",e.text.toString()).putString("id",id.text.toString()).putString("password",p.text.toString()).putString("role",role.selectedItem.toString()).apply()
 Session.save(this,n.text.toString(),id.text.toString(),role.selectedItem.toString(),e.text.toString())
 startActivity(Intent(this,if(role.selectedItem=="Instructor")InstructorActivity::class.java else StudentActivity::class.java));finish()
 }}
}
