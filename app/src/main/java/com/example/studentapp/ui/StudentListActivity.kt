package com.example.studentapp.ui

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.studentapp.R
import com.example.studentapp.model.Student
import com.example.studentapp.repository.StudentRepository

class StudentListActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: StudentAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student_list)

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = StudentAdapter(StudentRepository.getAll(),
            onCheckChanged = { studentId ->
                StudentRepository.toggleChecked(studentId)
                adapter.updateData(StudentRepository.getAll())
            },
            onRowClick = { studentId ->
                val intent = Intent(this, StudentDetailsActivity::class.java)
                intent.putExtra("studentId", studentId)
                startActivity(intent)
            }
        )
        recyclerView.adapter = adapter

        findViewById<View>(R.id.btnAddStudent).setOnClickListener {
            startActivity(Intent(this, NewStudentActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        adapter.updateData(StudentRepository.getAll())
    }
}