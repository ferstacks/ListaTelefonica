package com.ferstacks.listatelefonica.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.ferstacks.listatelefonica.database.ContactRepository
import com.ferstacks.listatelefonica.model.Contact

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val contactList: MutableLiveData<List<Contact>> = MutableLiveData(listOf())
    private val contactRepository = ContactRepository(application.applicationContext)

    fun contactList(): LiveData<List<Contact>> {
        return contactList
    }

    fun getContactList() {
        contactList.value = contactRepository.selectAll()
    }
}