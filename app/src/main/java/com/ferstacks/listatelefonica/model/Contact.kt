package com.ferstacks.listatelefonica.model

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "Contact")
data class Contact(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String ,
    val address: String ,
    val phone: String,
    val email: String,
    val imageId: Int = 0,
 )
