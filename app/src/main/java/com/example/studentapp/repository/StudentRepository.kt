package com.example.studentapp.repository

import com.example.studentapp.model.Student

// In-memory repository for students (simulates a DB)
object StudentRepository {
    private val students = mutableListOf<Student>()

    fun getAll(): List<Student> = students

    fun add(student: Student) {
        students.add(student)
    }

    fun update(student: Student) {
        val index = students.indexOfFirst { it.id == student.id }
        if (index != -1) {
            students[index] = student
        }
    }

    fun delete(studentId: String) {
        students.removeAll { it.id == studentId }
    }

    fun getById(studentId: String): Student? {
        return students.find { it.id == studentId }
    }

    fun toggleChecked(studentId: String) {
        val student = getById(studentId)
        student?.let { it.isChecked = !it.isChecked }
    }
}