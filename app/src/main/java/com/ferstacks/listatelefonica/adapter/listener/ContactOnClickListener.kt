package com.ferstacks.listatelefonica.adapter.listener

import com.ferstacks.listatelefonica.model.Contact

class ContactOnClickListener(val clickListener: (contact: Contact) -> Unit) {
    fun onClick(contact: Contact) = clickListener
}