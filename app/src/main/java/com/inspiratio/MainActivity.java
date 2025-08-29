package com.inspiratio;

import static android.view.View.GONE;
import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private String[] frases = {
            "Fortes razões fazem fortes ações\n-\nWilliam Shakespeare",
            "Só é lutador quem sabe lutar consigo mesmo\n-\nCarlos Drummond de Andrade",
            "Ser feliz sem motivo é a mais autêntica forma de felicidade\n-\nCarlos Drummond de Andrade",
            "Somos feitos de carne, mas temos de viver como se fôssemos de ferro\n-\nSigmund Freud",
            "A história da sociedade até os nossos dias é a história da luta de classes\n-\nKarl Marx",
            "Os trabalhadores não têm nada a perder em uma revolução comunista, a não ser suas correntes\n-\nKarl Marx",
            "Por mais que os reacionários tentem impedir o avanço da roda da história, a revolução acontecerá mais cedo ou mais tarde e certamente triunfará\n-\nMao Tse-Tung",
            "Amo como ama o amor. Não conheço nenhuma outra razão para amar senão amar. Que queres que te diga, além de que te amo, se o que quero dizer-te é que te amo?\n-\nFernando Pessoa",
            "Até cortar os próprios defeitos pode ser perigoso. Nunca se sabe qual é o defeito que sustenta nosso edifício inteiro\n-\nClarice Lispector",
            "Todo mundo é capaz de dominar uma dor, exceto quem a sente\n-\nWilliam Shakespeare",

            "A vida é para quem topa qualquer parada, não para quem para em qualquer topada\n-\nBob Marley",
            "O sucesso nasce do querer, da determinação e persistência em se chegar a um objetivo\n-\nMario Sergio Cortella",
            "Não existe um caminho para a felicidade. A felicidade é o caminho\n-\nMahatma Gandhi",
            "Acredite em si próprio e chegará um dia em que os outros não terão outra escolha senão acreditar com você\n-\nCynthia Kersey",
            "O que me preocupa não é o grito dos maus. É o silêncio dos bons\n-\nMartin Luther King",
            "Nada é permanente, exceto a mudança\n-\nHeráclito",
            "A persistência é o caminho do êxito\n-\nCharles Chaplin",
            "O insucesso é apenas uma oportunidade para recomeçar com mais inteligência\n-\nHenry Ford",
            "A maior glória em viver não está em nunca cair, mas em nos levantar cada vez que caímos\n-\nNelson Mandela",
            "O que não provoca minha morte faz com que eu fique mais forte\n-\nFriedrich Nietzsche",
            "Você nunca sabe que resultados virão da sua ação. Mas se você não fizer nada, não existirão resultados\n-\nMahatma Gandhi",
            "A vida é 10% o que acontece comigo e 90% de como eu reajo a isso\n-\nCharles Swindoll",
            "O verdadeiro homem mede a sua força quando se defronta com o obstáculo\n-\nAntoine de Saint-Exupéry",
            "A coragem não é a ausência do medo, mas a triunfo sobre ele\n-\nNelson Mandela",
            "O importante não é aquilo que fazem de nós, mas o que nós mesmos fazemos do que os outros fizeram de nós\n-\nJean-Paul Sartre",
            "Não espere por uma crise para descobrir o que é importante em sua vida\n-\nPlatão",
            "A felicidade não está em fazer o que a gente quer, mas em querer o que a gente faz\n-\nJean-Paul Sartre",
            "O tempo dura bastante para aqueles que sabem aproveitá-lo\n-\nLeonardo da Vinci",
            "A educação é a arma mais poderosa que você pode usar para mudar o mundo\n-\nNelson Mandela",

            "A simplicidade é o último grau de sofisticação\n-\nLeonardo da Vinci",
            "O que faz a diferença não é o tamanho do passo, mas a direção em que se caminha\n-\nAugusto Cury",
            "A paciência é amarga, mas seus frutos são doces\n-\nJean-Jacques Rousseau",
            "O maior risco é não correr nenhum risco\n-\nMark Zuckerberg",
            "A vida é como andar de bicicleta: para manter o equilíbrio, você deve se manter em movimento\n-\nAlbert Einstein",
            "Nunca é tarde demais para ser aquilo que sempre desejou ser\n-\nGeorge Eliot",
            "A criatividade é a inteligência se divertindo\n-\nAlbert Einstein",
            "O sucesso consiste em ir de fracasso em fracasso sem perder o entusiasmo\n-\nWinston Churchill",
            "A melhor maneira de prever o futuro é criá-lo\n-\nPeter Drucker",
            "A gratidão transforma o que temos em suficiente\n-\nAesop",
            "O único limite para nossa realização de amanhã serão as nossas dúvidas de hoje\n-\nFranklin Roosevelt",
            "A verdadeira viagem de descobrimento não consiste em buscar novas paisagens, mas em ter novos olhos\n-\nMarcel Proust",
            "A mente que se abre a uma nova ideia jamais voltará ao seu tamanho original\n-\nAlbert Einstein",
            "O ontem é história, o amanhã é um mistério, mas o hoje é uma dádiva\n-\nKung Fu Panda",
            "A persistência realiza o impossível\n-\nProvérbio Chinês",
            "O sorriso enriquece os receptores, sem empobrecer os doadores\n-\nWinston Churchill",
            "A maior aventura que você pode ter é viver a vida dos seus sonhos\n-\nOprah Winfrey",
            "O conhecimento fala, mas a sabedoria escuta\n-\nJimi Hendrix",
            "A melhor revolução é aquela que fazemos sobre nós mesmos\n-\nGandhi",
            "O tempo é muito lento para os que esperam, muito rápido para os que temem, muito longo para os que lamentam, muito curto para os que celebram\n-\nHenry Van Dyke"

    };

    Random random = new Random();

    int frase_escolhida;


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
        ProgressBar progressBar = findViewById(R.id.progressBar);
        ImageView quotation_mark = findViewById(R.id.quotation_mark);
        ImageView quotation_mark_flipped = findViewById(R.id.quotation_mark_flipped);

        btnSortear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                textView.setVisibility(INVISIBLE);
                quotation_mark.setVisibility(VISIBLE);
                quotation_mark_flipped.setVisibility(VISIBLE);
                progressBar.setVisibility(VISIBLE);

                btnSortear.setEnabled(false);

                textView.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        frase_escolhida = random.nextInt(frases.length);
                        textView.setText(frases[frase_escolhida]);

                        textView.setVisibility(VISIBLE);
                        quotation_mark.setVisibility(VISIBLE);
                        quotation_mark_flipped.setVisibility(VISIBLE);
                        progressBar.setVisibility(GONE);

                        btnSortear.setEnabled(true);
                    }
                },300);


            }
        });
    }
}