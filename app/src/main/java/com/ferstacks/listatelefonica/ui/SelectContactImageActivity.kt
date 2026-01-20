package com.ferstacks.listatelefonica.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.ferstacks.listatelefonica.R
import com.ferstacks.listatelefonica.databinding.ActivitySelectContactImageBinding

class SelectContactImageActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySelectContactImageBinding
    private lateinit var i: Intent

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySelectContactImageBinding.inflate(layoutInflater)
        setContentView(binding.root)

        i = intent

        binding.imageProfile1.setOnClickListener { sendID(R.drawable.profile1) }
        binding.imageProfile2.setOnClickListener { sendID(R.drawable.profile2) }
        binding.imageProfile3.setOnClickListener { sendID(R.drawable.profile3) }
        binding.imageProfile4.setOnClickListener { sendID(R.drawable.profile4) }
        binding.imageProfile5.setOnClickListener { sendID(R.drawable.profile5) }
        binding.imageProfile6.setOnClickListener { sendID(R.drawable.profile6) }
        binding.buttonRemoveImg.setOnClickListener { sendID(R.drawable.profiledefault) }
    }

    private fun sendID(imageId: Int) {
        i.putExtra("id", imageId)
        setResult(1, i)
        finish()
    }
}