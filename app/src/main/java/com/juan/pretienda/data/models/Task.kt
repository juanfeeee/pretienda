package com.juan.pretienda.data.models

data class Task (
    val id : Int, // dni o numero de identificación (fun)
    val title : String,
    val description: String = "",
    val isCompleted : Boolean = false,
    val createAt: Long = System.currentTimeMillis()
)