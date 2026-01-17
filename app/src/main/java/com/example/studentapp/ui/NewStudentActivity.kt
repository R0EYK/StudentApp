package com.example.studentapp.ui

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.example.studentapp.R
import com.example.studentapp.model.Student
import com.example.studentapp.repository.StudentRepository

class NewStudentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_new_student)

        val edtName = findViewById<EditText>(R.id.edtName)
        val edtId = findViewById<EditText>(R.id.edtId)
        val btnSave = findViewById<Button>(R.id.btnSave)

        btnSave.setOnClickListener {
            val name = edtName.text.toString()
            val id = edtId.text.toString()
            if (name.isNotBlank() && id.isNotBlank()) {
                StudentRepository.add(Student(id, name))
                finish()
            }
        }
    }
}