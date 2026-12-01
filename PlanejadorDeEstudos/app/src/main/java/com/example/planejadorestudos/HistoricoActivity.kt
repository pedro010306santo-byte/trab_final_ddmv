package com.example.planejadorestudos

import android.app.Activity
import android.os.Bundle
import android.widget.ArrayAdapter
import com.example.planejadorestudos.databinding.ActivityHistoricoBinding

class HistoricoActivity : Activity() {
    private lateinit var binding: ActivityHistoricoBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHistoricoBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.root.aplicarMargensDoSistema()

        binding.listaPlanos.emptyView = binding.textoVazio
        binding.btnVoltar.setOnClickListener { finish() }
    }

    override fun onResume() {
        super.onResume()
        val planos = BancoEstudos(this).use { it.listar() }
        val itens = planos.map { plano ->
            val foco = if (plano.foco) "ligado" else "desligado"
            """
                ${plano.disciplina}
                ${plano.tarefas} · Prioridade ${plano.prioridade} · Foco $foco
                ${plano.minutos} min de estudo · ${plano.blocos} blocos
                ${plano.pausaMinutos} min de pausas · ${plano.totalMinutos} min no total
            """.trimIndent()
        }
        val quantidade = itens.size
        binding.textoContagem.text =
            if (quantidade == 1) "1 plano registrado" else "$quantidade planos registrados"
        binding.listaPlanos.adapter = ArrayAdapter(this, R.layout.item_plano, R.id.texto_plano, itens)
    }
}
