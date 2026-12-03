package com.example.planejadorestudos

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import com.example.planejadorestudos.databinding.ActivityMainBinding

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.root.aplicarMargensDoSistema()

        binding.btnPlanejar.setOnClickListener {
            startActivity(Intent(this, PlanejarActivity::class.java))
        }
        binding.btnHistorico.setOnClickListener {
            startActivity(Intent(this, HistoricoActivity::class.java))
        }
        binding.btnComoFunciona.setOnClickListener {
            startActivity(Intent(this, ComoFuncionaActivity::class.java))
        }
    }
}
