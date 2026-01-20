package com.ferstacks.listatelefonica.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ferstacks.listatelefonica.R
import com.ferstacks.listatelefonica.adapter.listener.ContactOnClickListener
import com.ferstacks.listatelefonica.adapter.viewholder.ContactViewHolder
import com.ferstacks.listatelefonica.model.Contact

class ContactListAdapter (
    private val contactList: List<Contact>,
    private val contactOnClickListener: ContactOnClickListener
) : RecyclerView.Adapter<ContactViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContactViewHolder {
        return ContactViewHolder(
            LayoutInflater.from(parent.context).inflate(R.layout.row_contact, parent, false)
        )
    }

    override fun getItemCount(): Int {
        return contactList.size
    }

    override fun onBindViewHolder(holder: ContactViewHolder, position: Int) {
        val contact = contactList[position]

        holder.textName.text = contact.name
        if (contact.imageId > 0) {
            holder.image.setImageResource(contact.imageId)
        } else {
            holder.image.setImageResource(R.drawable.profiledefault)
        }

        holder.itemView.setOnClickListener {
            contactOnClickListener.clickListener(contact)
        }
    }

}