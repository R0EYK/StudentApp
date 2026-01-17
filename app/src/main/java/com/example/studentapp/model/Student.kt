package com.example.studentapp.model

// Data class representing a student

data class Student(
    var id: String,
    var name: String,
    var isChecked: Boolean = false
)