package com.example.cutilah.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Employee")
data class EmployeeEntity(
    @PrimaryKey
    var emp_id: String,
    var emp_name: String,
    var emp_email: String,
    var emp_hpnum: String,
    var emp_password: String,
    var emp_department: String,
    var emp_address: String,
    var role: String//Role: "Employee", "Manager", "Admin"
    )