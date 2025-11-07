package com.vlv.gestor

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.card.MaterialCardView
import com.vlv.gestor.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val onNavigationItemSelectedListener =
        BottomNavigationView.OnNavigationItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_home -> {
                    show.Toast("Início selecionado")
                    return@OnNavigationItemSelectedListener true
                }

                R.id.navigation_sales -> {
                    startActivity(Intent(this, SalesActivity::class.java))
                    return@OnNavigationItemSelectedListener true
                }

                R.id.navigation_clientes -> {
                    startActivity(Intent(this, ClientsActivity::class.java))
                    return@OnNavigationItemSelectedListener
                }

                R.id.navigation_reports -> {
                    showToast("Relatórios em desenvolvimento")
                    return@OnNavigationItemSelectedListener true
                }

            }
            false
        }

    override fun onCreate(saveInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutflater)
        setContentView(binding.root)

        setupToolbar()
        setupNavigation()
        setupClickListeners()
    }

    private fun setupToolbar() {
        setupSupportActionBar(binding.toolbar)
    }

    private fun setupNavigation() {
        binding.bottomNavigation.setOnNavigationItemSelectedListener(
            onNavigationItemSelectedListener
        )
    }

    private fun setupClickListeners() {
        findViewById<MaterialCardView>(R.id.card_sales).setOnClickListeners {
            startActivity(Intent(this, SalesActivity::class.java))
        }

        findViewById<MaterialCardView>(R.id.card_clients).setOnClickListeners {
            startActivity(Intent(this, ClientActivity::class.java))
        }

        findViewById<MaterialCardView>(R.id.card_products).setOnClickListeners {
            showToast("Gestão de Produtos em desenvolvimento")
        }

        findViewById<MaterialCardView>(R.id.card_reports).setOnClickListeners {
            showToast("Relatórios em desenvolvimento")
        }
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
