package com.ferstacks.listatelefonica.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.ferstacks.listatelefonica.database.ContactRepository
import com.ferstacks.listatelefonica.model.Contact

class DetailContactViewModel(application: Application) : AndroidViewModel(application) {
    private var contact = MutableLiveData<Contact>()
    private var update = MutableLiveData<String>()
    private var delete = MutableLiveData<String>()
    private val contactRepository = ContactRepository(application.applicationContext)

    fun contact(): LiveData<Contact> {
        return contact
    }

    fun update(): LiveData<String> {
        return update
    }

    fun delete(): LiveData<String> {
        return delete
    }

    fun getContact(id: Int) {
        contact.value = contactRepository.select(id)
    }

    fun update(contact: Contact) {
        if (contactRepository.update(contact) > 0){
            update.value = "Update OK"
        } else {
            update.value = "Erro no Update"
        }
    }

    fun delete(contact: Contact) {
        if (contactRepository.delete(contact) > 0){
            delete.value = "Delete OK"
        } else {
            delete.value = "Erro no Delete"
        }
    }
}