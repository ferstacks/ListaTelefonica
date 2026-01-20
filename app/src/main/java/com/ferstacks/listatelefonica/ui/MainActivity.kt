package com.ferstacks.listatelefonica.ui

import android.content.Intent
import android.os.Bundle
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.ferstacks.listatelefonica.adapter.ContactListAdapter
import com.ferstacks.listatelefonica.adapter.listener.ContactOnClickListener
import com.ferstacks.listatelefonica.databinding.ActivityMainBinding
import com.ferstacks.listatelefonica.model.Contact
import com.ferstacks.listatelefonica.viewmodel.MainViewModel

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: MainViewModel
    private lateinit var launcher: ActivityResultLauncher<Intent>
    private lateinit var adapter: ContactListAdapter
    private var listContacts: List<Contact> = listOf()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this)[MainViewModel::class.java]

        binding.recyclerViewContacts.layoutManager = LinearLayoutManager(this)
        viewModel.getContactList()
        observe()

        launcher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
            if (it.data != null && it.resultCode == 1) {
                viewModel.getContactList()
            }
        }

        binding.buttonNewContact.setOnClickListener{
            launcher.launch(Intent(applicationContext, NewContactActivity::class.java))
        }
    }

    private fun observe() {
        viewModel.contactList().observe(this, Observer {
            listContacts = it
            placeAdapter()
        })
    }

    private fun placeAdapter() {
        adapter = ContactListAdapter(listContacts, ContactOnClickListener {
            val i = Intent(this, ContactDetailsActivity::class.java)
            i.putExtra("id", it.id)
            launcher.launch(i)
        })
        binding.recyclerViewContacts.adapter = adapter
    }
}