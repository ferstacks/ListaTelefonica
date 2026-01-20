package com.ferstacks.listatelefonica.adapter.viewholder

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.ferstacks.listatelefonica.R

class ContactViewHolder(view: View) : RecyclerView.ViewHolder(view) {
    val image: ImageView = view.findViewById(R.id.img_photo)
    val textName: TextView = view.findViewById(R.id.text_name)
}