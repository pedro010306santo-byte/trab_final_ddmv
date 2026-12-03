package com.example.planejadorestudos

import android.app.Activity
import android.os.Bundle
import com.example.planejadorestudos.databinding.ActivityComoFuncionaBinding

class ComoFuncionaActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityComoFuncionaBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.root.aplicarMargensDoSistema()

        binding.btnVoltar.setOnClickListener { finish() }
    }
}
