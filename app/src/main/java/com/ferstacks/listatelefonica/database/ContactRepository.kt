package com.ferstacks.listatelefonica.database

import android.content.Context
import com.ferstacks.listatelefonica.model.Contact

class ContactRepository(context: Context) {
    private val databaseHelper = DatabaseHelper.getDatabase(context).contactDao()

    fun insert(contact: Contact): Long {
        return databaseHelper.insert(contact)
    }

    fun update(contact: Contact): Int {
        return databaseHelper.update(contact)
    }

    fun delete(contact: Contact): Int {
        return databaseHelper.delete(contact)
    }

    fun selectAll(): List<Contact> {
        return databaseHelper.selectAll()
    }

    fun select(id: Int): Contact {
        return databaseHelper.select(id)
    }
}