package com.ferstacks.listatelefonica.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.ferstacks.listatelefonica.databinding.ActivityNewContactBinding
import com.ferstacks.listatelefonica.viewmodel.NewContactViewModel

class NewContactActivity : AppCompatActivity() {
    private lateinit var binding: ActivityNewContactBinding
    private lateinit var viewModel: NewContactViewModel
    private lateinit var launcher: ActivityResultLauncher<Intent>
    private lateinit var i: Intent
    private var imageId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNewContactBinding.inflate(layoutInflater)
        setContentView(binding.root)

        i = intent

        viewModel = ViewModelProvider(this)[NewContactViewModel::class.java]
        observe()

        binding.imageContact.setOnClickListener{
            launcher.launch(
                Intent(
                    applicationContext,
                SelectContactImageActivity::class.java))
        }

        binding.buttonSave.setOnClickListener {
            val name = binding.editName.text.toString()
            val email = binding.editEmail.text.toString()
            val address = binding.editAddress.text.toString()
            val phone = binding.editPhone.text.toString()
            viewModel.insert(name, email, address, phone, imageId)
        }

        binding.buttonCancel.setOnClickListener {
            setResult(0, i)
            finish()
        }

        launcher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
            if (it.data != null && it.resultCode == 1) {
                imageId = it.data?.getIntExtra("id", 0)!!
                if (imageId > 0) {
                    binding.imageContact.setImageResource(imageId)
                }
            }
        }
    }

    private fun observe() {
        viewModel.newContact().observe(this, Observer {
            Toast.makeText(applicationContext, it.toString(), Toast.LENGTH_SHORT).show()
            setResult(1, i)
            finish()
        })
    }
}