package com.example.studentapp.ui

import android.os.Bundle
import android.content.Intent
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.example.studentapp.R
import com.example.studentapp.model.Student
import com.example.studentapp.repository.StudentRepository

class EditStudentActivity : AppCompatActivity() {
    private var originalId: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_student)

        originalId = intent.getStringExtra("studentId")
        val student = originalId?.let { StudentRepository.getById(it) } ?: return

        val edtName = findViewById<EditText>(R.id.edtName)
        val edtId = findViewById<EditText>(R.id.edtId)
        val chkChecked = findViewById<CheckBox>(R.id.chkChecked)
        val btnSave = findViewById<Button>(R.id.btnSave)
        val btnDelete = findViewById<Button>(R.id.btnDelete)

        edtName.setText(student.name)
        edtId.setText(student.id)
        chkChecked.isChecked = student.isChecked

        btnSave.setOnClickListener {
            val newName = edtName.text.toString()
            val newId = edtId.text.toString()
            val isChecked = chkChecked.isChecked
            if (newName.isNotBlank() && newId.isNotBlank()) {
                StudentRepository.delete(student.id)
                StudentRepository.add(Student(newId, newName, isChecked))
                val intent = Intent(this, StudentListActivity::class.java)
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
                startActivity(intent)
                finish()
            }
        }

        btnDelete.setOnClickListener {
            StudentRepository.delete(student.id)
            val intent = Intent(this, StudentListActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(intent)
            finish()
        }
    }
}