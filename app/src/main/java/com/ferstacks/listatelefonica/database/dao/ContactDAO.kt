package com.ferstacks.listatelefonica.database.dao

import androidx.room.*
import com.ferstacks.listatelefonica.model.Contact

@Dao
interface ContactDAO {
    @Insert
    fun insert(contact: Contact): Long

    @Update
    fun update(contact: Contact): Int

    @Delete
    fun delete(contact: Contact): Int

    @Query("SELECT * FROM Contact")
    fun selectAll(): List<Contact>

    @Query("SELECT * FROM Contact WHERE id=:id")
    fun select(id: Int): Contact
}