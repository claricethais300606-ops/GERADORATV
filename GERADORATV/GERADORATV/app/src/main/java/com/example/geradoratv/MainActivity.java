package com.example.geradoratv;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    TextView citacao;
    Button botaoNovaCitacao;
    ImageButton botaoLimpar;

    String[] citacoes = {
            "A vida e aquilo que acontece enquanto voce esta ocupado fazendo outros planos.",
            "A educacao e a arma mais poderosa que voce pode usar para mudar o mundo.",
            "O unico modo de fazer um excelente trabalho e amar o que voce faz.",
            "Tudo o que temos de decidir e o que fazer com o tempo que nos e dado.",
            "A persistencia e o caminho para alcancar seus objetivos.",
            "Nunca e tarde para aprender algo novo."
    };

    String[] autores = {
            "John Lennon",
            "Nelson Mandela",
            "Steve Jobs",
            "J. R. R. Tolkien",
            "Autor desconhecido",
            "Autor desconhecido"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        citacao = findViewById(R.id.citacao);
        botaoNovaCitacao = findViewById(R.id.botaoNovaCitacao);
        botaoLimpar = findViewById(R.id.botaoLimpar);

        botaoNovaCitacao.setOnClickListener(v -> {

            Random random = new Random();
            int numero = random.nextInt(citacoes.length);

            String texto = citacoes[numero]
                    + "\n\n- " + autores[numero];

            citacao.setText(texto);
        });

        botaoLimpar.setOnClickListener(v -> {

            citacao.setText("Clique em 'Nova citacao' para comecar!");
        });
    }
}

