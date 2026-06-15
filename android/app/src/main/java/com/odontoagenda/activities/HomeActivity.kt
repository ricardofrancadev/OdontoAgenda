package com.odontoagenda.activities

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.odontoagenda.R
import com.odontoagenda.databinding.ActivityHomeBinding
import com.odontoagenda.fragments.ConsultasFragment
import com.odontoagenda.fragments.InicioFragment
import com.odontoagenda.fragments.PerfilFragment

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        carregarFragment(InicioFragment())

        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_inicio -> { carregarFragment(InicioFragment()); true }
                R.id.nav_consultas -> { carregarFragment(ConsultasFragment()); true }
                R.id.nav_perfil -> { carregarFragment(PerfilFragment()); true }
                else -> false
            }
        }

        binding.fabAgendar.setOnClickListener {
            startActivity(Intent(this, AgendarConsultaActivity::class.java))
        }
    }

    private fun carregarFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }

    override fun onResume() {
        super.onResume()
        // Atualiza a tela ao voltar de AgendarConsulta
        val currentFragment = supportFragmentManager.findFragmentById(R.id.fragmentContainer)
        if (currentFragment is ConsultasFragment) {
            currentFragment.carregarConsultas()
        }
    }
}
