package com.example.planejadorestudos

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View
import com.example.planejadorestudos.databinding.ActivityPlanejarBinding

class PlanejarActivity : Activity() {
    private lateinit var binding: ActivityPlanejarBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPlanejarBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.root.aplicarMargensDoSistema()

        binding.btnCalcular.setOnClickListener { calcular() }
        binding.btnVoltar.setOnClickListener { finish() }
    }

    private fun calcular() {
        binding.textoErro.visibility = View.GONE
        val disciplina = binding.campoDisciplina.text.toString().trim()
        if (disciplina.isEmpty()) {
            binding.campoDisciplina.error = "Informe a disciplina."
            return
        }
        val minutos = binding.campoMinutos.text.toString().toIntOrNull()
        if (minutos == null || minutos !in 1..480) {
            binding.campoMinutos.error = "Informe de 1 a 480 minutos."
            return
        }

        val tarefas = mutableListOf<String>()
        if (binding.checkRevisao.isChecked) tarefas.add("Revisão")
        if (binding.checkExercicios.isChecked) tarefas.add("Exercícios")
        if (tarefas.isEmpty()) {
            mostrarErro("Selecione pelo menos uma atividade.")
            return
        }
        val prioridade = when (binding.grupoPrioridade.checkedRadioButtonId) {
            R.id.radio_baixa -> "Baixa"
            R.id.radio_alta -> "Alta"
            else -> {
                mostrarErro("Escolha a prioridade da sessão.")
                return
            }
        }

        val foco = binding.toggleFoco.isChecked
        val bloco: Int
        val intervalo: Int
        if (foco || prioridade == "Alta") {
            bloco = 25
            intervalo = 5
        } else {
            bloco = 50
            intervalo = 10
        }
        val blocos = (minutos + bloco - 1) / bloco
        val pausaMinutos = (blocos - 1) * intervalo

        val resultado = Intent(this, ResultadoActivity::class.java).apply {
            putExtra("disciplina", disciplina)
            putExtra("minutos", minutos)
            putExtra("foco", foco)
            putExtra("prioridade", prioridade)
            putExtra("tarefas", tarefas.joinToString(" e "))
            putExtra("bloco", bloco)
            putExtra("intervalo", intervalo)
            putExtra("blocos", blocos)
            putExtra("pausaMinutos", pausaMinutos)
            putExtra("totalMinutos", minutos + pausaMinutos)
        }
        startActivity(resultado)
    }

    private fun mostrarErro(mensagem: String) {
        binding.textoErro.text = mensagem
        binding.textoErro.visibility = View.VISIBLE
    }
}
