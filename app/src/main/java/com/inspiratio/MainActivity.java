package com.inspiratio;

import static android.view.View.VISIBLE;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private String frases [] = {
            "Fortes razões fazem fortes ações\n-\nWilliam Shakespeare ",
            "Só é lutador quem sabe lutar consigo mesmo\n-\nCarlos Drummond de Andrade",
            "Ser feliz sem motivo é a mais autêntica forma de felicidade\n-\nCarlos Drummond de Andrade",
            "Somos feitos de carne, mas temos de viver como se fôssemos de ferro\n-\nSigmund Freud",
            "A história da sociedade até os nossos dias é a história da luta de classes\n-\nKarl Marx",
            "Os trabalhadores não têm nada a perder em uma revolução comunista, a não ser suas correntes\n-\nKarl Marx",
            "Por mais que os reacionários tentem impedir o avanço da roda da história, a revolução acontecerá mais cedo ou mais tarde e certamente triunfará\n-\nMao Tse-Tung",
            "Amo como ama o amor. Não conheço nenhuma outra razão para amar senão amar. Que queres que te diga, além de que te amo, se o que quero dizer-te é que te amo?\n-\nFernando Pessoa",
            "Até cortar os próprios defeitos pode ser perigoso. Nunca se sabe qual é o defeito que sustenta nosso edifício inteiro\n-\nClarice Lispector",
            "Todo mundo é capaz de dominar uma dor, exceto quem a sente\n-\nWilliam Shakespeare"

    };
    private Button btnSortear;
    private ImageView quotation_mark;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        TextView textView = findViewById(R.id.frase);
        Button btnSortear = findViewById(R.id.btnSortear);
        ImageView quotation_mark = findViewById(R.id.quotation_mark);
        ImageView quotation_mark_flipped = findViewById(R.id.quotation_mark_flipped);
        btnSortear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                quotation_mark.setVisibility(VISIBLE);
                quotation_mark_flipped.setVisibility(VISIBLE);
                Random random = new Random();
                int frase_escolhida = random.nextInt(frases.length);
                textView.setText(frases[frase_escolhida]);
            }
        });
    }
}