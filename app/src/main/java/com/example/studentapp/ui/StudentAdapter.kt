package com.example.studentapp.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.studentapp.R
import com.example.studentapp.model.Student

class StudentAdapter(
    private var students: List<Student>,
    private val onCheckChanged: (String) -> Unit,
    private val onRowClick: (String) -> Unit
) : RecyclerView.Adapter<StudentAdapter.StudentViewHolder>() {

    class StudentViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgPic: ImageView = itemView.findViewById(R.id.imgStudentPic)
        val txtName: TextView = itemView.findViewById(R.id.txtStudentName)
        val txtId: TextView = itemView.findViewById(R.id.txtStudentId)
        val checkBox: CheckBox = itemView.findViewById(R.id.chkChecked)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StudentViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_student, parent, false)
        return StudentViewHolder(view)
    }

    override fun onBindViewHolder(holder: StudentViewHolder, position: Int) {
        val student = students[position]
        holder.imgPic.setImageResource(R.drawable.student_pic)
        holder.txtName.text = student.name
        holder.txtId.text = student.id
        holder.checkBox.isChecked = student.isChecked
        holder.checkBox.setOnClickListener {
            onCheckChanged(student.id)
        }
        holder.itemView.setOnClickListener {
            onRowClick(student.id)
        }
    }

    override fun getItemCount(): Int = students.size

    fun updateData(newStudents: List<Student>) {
        students = newStudents
        notifyDataSetChanged()
    }
}