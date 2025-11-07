package com.vlv.gestor

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.vlv.gestor.databinding.ActivityClientsBinding

class ClientsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityClentsBinding
    private val clientsList = mutableListOf<Client>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityClientsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupRecyclerView()
        setupClickListeners()
        loadSampleData()
    }
    private fun setupToolbar() {
        setSupportActionBar(binding.toolbarClients)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)
        binding.toolbarClients.setNavigationOnClickListener {
            onBackPressed()
        }
    }
    private fun setupRecyclerView() {
        binding.recyclerViewClients.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewClients.adapter = ClientsAdapter(clientsList)
    }
    private fun setupClickListeners() {
        binding.fabAddClient.setOnClickListener {
            Toast.makeText(this, "Adicionar Cliente", Toast.LENGTH_SHORT).show()
        }

    }
    private fun loadSampleData() {
        clientsList.add(Client("João Silva", "joao@email.com", "(11) 99999-9999"))
        clientsList.add(Client("Maria Santos", "maria@email.com", "(11) 98888-8888"))
        clientsList.add(Client("Pedro Oliveira", "pedro@email.com", "(11) 97777-7777"))
        binding.recyclerViewClients.adapter?.notifyDataSetChanged()
    }
}

data class Client(
    val name: String,
    val email: String,
    val phone: String
)
