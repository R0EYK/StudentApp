package com.example.studentapp.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.result.ActivityResultLauncher
import com.example.studentapp.R
import com.example.studentapp.repository.StudentRepository

class StudentDetailsActivity : AppCompatActivity() {
    private lateinit var editStudentLauncher: ActivityResultLauncher<Intent>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student_details)

        val studentId = intent.getStringExtra("studentId") ?: return
        setupEditLauncher()
        updateStudentDetails(studentId)

        findViewById<Button>(R.id.btnEdit).setOnClickListener {
            val intent = Intent(this, EditStudentActivity::class.java)
            intent.putExtra("studentId", studentId)
            editStudentLauncher.launch(intent)
        }
    }

    private fun setupEditLauncher() {
        editStudentLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK) {
                // Refresh details after edit
                val studentId = intent.getStringExtra("studentId") ?: return@registerForActivityResult
                updateStudentDetails(studentId)
            }
        }
    }

    private fun updateStudentDetails(studentId: String) {
        val student = StudentRepository.getById(studentId) ?: return
        findViewById<ImageView>(R.id.imgStudentPic).setImageResource(R.drawable.student_pic)
        findViewById<TextView>(R.id.txtName).text = student.name
        findViewById<TextView>(R.id.txtId).text = student.id
        findViewById<TextView>(R.id.txtChecked).text = if (student.isChecked) "Checked" else "Not Checked"
    }
}