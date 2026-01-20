package com.ferstacks.listatelefonica.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.ferstacks.listatelefonica.R
import com.ferstacks.listatelefonica.databinding.ActivityContactDetailsBinding
import com.ferstacks.listatelefonica.model.Contact
import com.ferstacks.listatelefonica.viewmodel.DetailContactViewModel

class ContactDetailsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityContactDetailsBinding
    private lateinit var viewModel: DetailContactViewModel
    private lateinit var launcher: ActivityResultLauncher<Intent>
    private lateinit var i: Intent
    private var imageId: Int = -1
    private lateinit var contact: Contact

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityContactDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        i = intent

        val id = i.getIntExtra("id", 0)
        if (id <= 0) {
            setResult(0, i)
            finish()
        }

        viewModel = ViewModelProvider(this)[DetailContactViewModel::class.java]
        observe()

        viewModel.getContact(id)

        binding.buttonCalcel.setOnClickListener {
            changeEditable(false)
            binding.layoutEdit.visibility = View.VISIBLE
            binding.layoutEditDelete.visibility = View.GONE
        }

        binding.buttonEdit.setOnClickListener {
            changeEditable(true)
            binding.layoutEdit.visibility = View.GONE
            binding.layoutEditDelete.visibility = View.VISIBLE
        }

        binding.imageContact.setOnClickListener {
            if (binding.editName.isEnabled) {
                val i = Intent(applicationContext, SelectContactImageActivity::class.java)
                launcher.launch(i)
            }
        }

        binding.buttonDelete.setOnClickListener {
            viewModel.delete(contact)
            setResult(1, i)
            finish()
        }

        binding.buttonSave.setOnClickListener {
            viewModel.update(
                Contact(
                    id = contact.id,
                    name = binding.editName.text.toString(),
                    address = binding.editAddress.text.toString(),
                    email = binding.editEmail.text.toString(),
                    phone = binding.editPhone.text.toString(),
                    imageId = imageId
                )
            )
            setResult(1, i)
            finish()
        }

        binding.buttonBack.setOnClickListener { finish() }

        binding.imagePhone.setOnClickListener {
            val dialIntent = Intent(Intent.ACTION_DIAL)
            dialIntent.data = Uri.parse("tel:" + contact.phone)
            startActivity(dialIntent)
        }

        binding.imageEmail.setOnClickListener {
            val destinationMail = contact.email
            val subjectMail = "Contato"
            val messageMail = "Enviado de ListaTelefonica APP"

            sendEmail(destinationMail, subjectMail, messageMail)
        }

        launcher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
            if (it.data != null && it.resultCode == 1) {
                imageId = it.data?.getIntExtra("id", 0)!!
                if (imageId > 0) {
                    binding.imageContact.setImageResource(imageId)
                }
            }
        }

        changeEditable(false)
    }

    private fun sendEmail(destinationMail: String, subjectMail: String, messageMail: String) {
        val i = Intent(Intent.ACTION_SEND)
        i.data = Uri.parse("mailto:")
        i.type = "text/plain"
        i.putExtra(Intent.EXTRA_EMAIL, arrayOf(destinationMail))
        i.putExtra(Intent.EXTRA_SUBJECT, subjectMail)
        i.putExtra(Intent.EXTRA_TEXT, messageMail)

        try {
            startActivity(Intent.createChooser(i, "Escolha o cliente de email"))
        } catch (e: java.lang.Exception) {
            Toast.makeText(this, e.message, Toast.LENGTH_SHORT).show()
        }
    }

    private fun changeEditable(status: Boolean) {
        binding.editName.isEnabled = status
        binding.editEmail.isEnabled = status
        binding.editAddress.isEnabled = status
        binding.editPhone.isEnabled = status
    }

    private fun observe() {
        viewModel.contact().observe(this, Observer {
            contact = it
            populate()
        })

        viewModel.delete().observe(this, Observer {
            Toast.makeText(applicationContext, it, Toast.LENGTH_SHORT).show()
        })

        viewModel.update().observe(this, Observer {
            Toast.makeText(applicationContext, it, Toast.LENGTH_SHORT).show()
        })
    }

    private fun populate() {
        binding.editName.setText(contact.name)
        binding.editAddress.setText(contact.address)
        binding.editEmail.setText(contact.email)
        binding.editPhone.setText(contact.phone)
        if (contact.imageId > 0) {
            imageId = contact.imageId
            binding.imageContact.setImageResource(contact.imageId)
        } else {
            binding.imageContact.setImageResource(R.drawable.profiledefault)
        }
    }
}