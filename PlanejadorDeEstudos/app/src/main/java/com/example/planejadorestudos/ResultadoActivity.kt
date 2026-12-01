package com.example.planejadorestudos

import android.app.Activity
import android.content.Intent
import android.database.sqlite.SQLiteException
import android.os.Bundle
import android.view.View
import com.example.planejadorestudos.databinding.ActivityResultadoBinding

class ResultadoActivity : Activity() {
    private lateinit var binding: ActivityResultadoBinding
    private var gravado = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultadoBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.root.aplicarMargensDoSistema()

        val plano = PlanoEstudo(
            disciplina = intent.getStringExtra("disciplina").orEmpty(),
            minutos = intent.getIntExtra("minutos", 0),
            foco = intent.getBooleanExtra("foco", false),
            prioridade = intent.getStringExtra("prioridade").orEmpty(),
            tarefas = intent.getStringExtra("tarefas").orEmpty(),
            blocos = intent.getIntExtra("blocos", 0),
            pausaMinutos = intent.getIntExtra("pausaMinutos", 0),
            totalMinutos = intent.getIntExtra("totalMinutos", 0)
        )

        val bloco = intent.getIntExtra("bloco", 0)
        val intervalo = intent.getIntExtra("intervalo", 0)
        val foco = if (plano.foco) "Ligado" else "Desligado"
        binding.textoResumo.text = """
            Disciplina: ${plano.disciplina}
            Atividades: ${plano.tarefas}
            Prioridade: ${plano.prioridade}
            Modo foco: $foco
            Tempo de estudo: ${plano.minutos} min
        """.trimIndent()
        binding.textoEstrategia.text = """
            Blocos de até $bloco min, com intervalos de $intervalo min.
            Blocos: ${plano.blocos}
            Pausas: ${plano.pausaMinutos} min
            Tempo total: ${plano.totalMinutos} min
        """.trimIndent()

        gravado = savedInstanceState?.getBoolean("gravado") == true
        if (gravado) mostrarGravado()

        binding.btnGravar.setOnClickListener { gravar(plano) }
        binding.btnVerHistorico.setOnClickListener {
            startActivity(Intent(this, HistoricoActivity::class.java))
        }
        binding.btnVoltar.setOnClickListener { finish() }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putBoolean("gravado", gravado)
        super.onSaveInstanceState(outState)
    }

    private fun gravar(plano: PlanoEstudo) {
        if (gravado) return
        val registro = try {
            BancoEstudos(this).use { it.salvar(plano) }
        } catch (_: SQLiteException) {
            -1L
        }
        if (registro > 0L) {
            gravado = true
            mostrarGravado()
        } else {
            binding.textoStatus.text = "Não foi possível gravar o plano. Tente novamente."
            binding.textoStatus.visibility = View.VISIBLE
        }
    }

    private fun mostrarGravado() {
        binding.btnGravar.isEnabled = false
        binding.textoStatus.text = "Plano gravado no histórico."
        binding.textoStatus.visibility = View.VISIBLE
    }
}
