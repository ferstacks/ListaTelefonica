package com.ferstacks.listatelefonica.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.ferstacks.listatelefonica.database.ContactRepository
import com.ferstacks.listatelefonica.model.Contact

class NewContactViewModel(application: Application) : AndroidViewModel(application) {
    private val newContact = MutableLiveData<Long>()
    private val repository = ContactRepository(application)

    fun newContact(): LiveData<Long> {
        return newContact
    }

    fun insert(name: String, email: String, address: String, phone: String, imageID: Int) {
        newContact.value = repository.insert(
            Contact(
                name = name,
                email = email,
                address = address,
                phone = phone,
                imageId = imageID
            )
        )
    }
}