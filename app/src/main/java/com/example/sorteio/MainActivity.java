package com.example.sorteio;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    int rodadas=0;
    int pontos1=0;
    int pontos2=0;
    TextView resultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        resultado = findViewById(R.id.textView2);

        TextView rodada = findViewById(R.id.textView3);
        rodada.setText("Rodada: " + rodadas);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    public void sorteador(View view){
        if(!validarNumero()) {
            return;
        }
        if(rodadas < 5) {
            rodadas++;
            int numeroSorteado = sortearNumero();
            mostrarResultado(numeroSorteado);
        }

        if(rodadas == 5){
            if(pontos1 > pontos2){
                resultado.setText("Jogador 1 venceu a disputa! " + pontos1 + " x " + pontos2);
            }else if(pontos1 < pontos2){
                resultado.setText("Jogador 2 venceu a disputa! " + pontos2 + " x " + pontos1);
            }
            else{
                resultado.setText("A disputa empatou! " + pontos1 + " x " + pontos2);
            }

            Button resetButton = findViewById(R.id.buttonReset);
            resetButton.setVisibility(View.VISIBLE);
        }
    }

    public void resetar(View view){
        pontos1 = 0;
        pontos2 = 0;
        rodadas = 0;

        EditText numeroInput1 = findViewById(R.id.jogador1Input);
        EditText numeroInput2 = findViewById(R.id.jogador2Input);
        TextView texto = findViewById(R.id.textView1);
        TextView resultado = findViewById(R.id.textView2);
        TextView aviso1 = findViewById(R.id.avisoJogador1);
        TextView aviso2 = findViewById(R.id.avisoJogador2);
        TextView rodada = findViewById(R.id.textView3);

        numeroInput1.setText("");
        numeroInput2.setText("");
        texto.setText("Número sorteado: ");
        resultado.setText("Vencedor da rodada: ");
        aviso1.setText("");
        aviso2.setText("");
        rodada.setText("Rodada: " + rodadas);

        Button resetButton = findViewById(R.id.buttonReset);
        resetButton.setVisibility(View.GONE);
    }

    private boolean validarNumero(){
        EditText numeroInput1 = findViewById(R.id.jogador1Input);
        TextView aviso1 = findViewById(R.id.avisoJogador1);
        EditText numeroInput2 = findViewById(R.id.jogador2Input);
        TextView aviso2 = findViewById(R.id.avisoJogador2);

        String input1 = numeroInput1.getText().toString();
        String input2 = numeroInput2.getText().toString();

        boolean valido = true;

        if (input1.isEmpty()) {
            aviso1.setText("Digite um número!");
            valido = false;
        } else {
            int numeroDigitado1 = Integer.parseInt(input1);
            if (numeroDigitado1 < 0 || numeroDigitado1 > 10) {
                aviso1.setText("O número deve ser de 0 a 10!");
                valido = false;
            } else {
                aviso1.setText("");
            }
        }

        if (input2.isEmpty()) {
            aviso2.setText("Digite um número!");
            valido = false;
        } else {
            int numeroDigitado2 = Integer.parseInt(input2);
            if (numeroDigitado2 < 0 || numeroDigitado2 > 10) {
                aviso2.setText("O número deve ser de 0 a 10!");
                valido = false;
            } else {
                aviso2.setText("");
            }
        }

        return valido;
    }

    private int sortearNumero(){
        Random random = new Random();
        return random.nextInt(11);
    }

    private void mostrarResultado(int numeroSorteado){
        EditText numeroInput1 = findViewById(R.id.jogador1Input);
        EditText numeroInput2 = findViewById(R.id.jogador2Input);
        TextView texto = findViewById(R.id.textView1);
        TextView rodada = findViewById(R.id.textView3);

        int numeroDigitado1 = Integer.parseInt(numeroInput1.getText().toString());
        int numeroDigitado2 = Integer.parseInt(numeroInput2.getText().toString());
        texto.setText("Número sorteado: " + numeroSorteado);
        rodada.setText("Rodada: " + rodadas);

        if(numeroDigitado1 != numeroSorteado && numeroDigitado2 != numeroSorteado){
            resultado.setText("Ninguem venceu a rodada.");
        } else if(numeroDigitado1 == numeroSorteado && numeroDigitado2 != numeroSorteado){
            resultado.setText("Vencedor da rodada: Jogador 1");
            pontos1++;
        } else if(numeroDigitado1 != numeroSorteado && numeroDigitado2 == numeroSorteado){
            resultado.setText("Vencedor da rodada: Jogador 2");
            pontos2++;
        } else {
            resultado.setText("Ambos acertaram.");
            pontos1++;
            pontos2++;
        }
    }
}