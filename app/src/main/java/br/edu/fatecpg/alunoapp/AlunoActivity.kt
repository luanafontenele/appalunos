package br.edu.fatecpg.alunoapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.floatingactionbutton.FloatingActionButton

class AlunoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_aluno)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val nome = findViewById<TextView>(R.id.txv_aluno)
        val matricula = findViewById<TextView>(R.id.txv_matricula)
        val btnGerarValor = findViewById<Button>(R.id.btn_gerar_valor)
        val fabVoltar = findViewById<FloatingActionButton>(R.id.fab_Voltar)

        // Recebe o nome enviado pela MainActivity
        val nomeAluno = intent.getStringExtra("nome_aluno") ?: "Não informado"
        nome.text = "Aluno: $nomeAluno"

        btnGerarValor.setOnClickListener {
            val matriculaAleatoria = (100000..999999).random()
            matricula.text = "Matrícula: $matriculaAleatoria"
        }
        fabVoltar.setOnClickListener {
            finish()
        }






    }
}