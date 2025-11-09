// ATENÇÃO: Verifique se esta linha está correta!
// Deve ser o nome do seu pacote, que você vê na árvore de arquivos.
package com.example.appclimamoderno;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.splashscreen.SplashScreen;

// Nossa classe SplashActivity "herda" (extends) as funções de AppCompatActivity
public class SplashActivity extends AppCompatActivity {

    // Tempo da Splash em milissegundos (3 segundos)
    private static final int SPLASH_TIME_OUT = 3000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // --- 1. Instalar a Splash Screen (O NOVO MÉTODO) ---
        // Isso deve ser chamado ANTES de super.onCreate()
        SplashScreen splashScreen = SplashScreen.installSplashScreen(this);

        super.onCreate(savedInstanceState);

        // --- 2. REMOVER o setContentView() ---
        // O tema no Manifest é que cuida do visual agora.
        // A linha "setContentView(R.layout.activity_splash);" foi REMOVIDA.
        // É ela que estava causando o crash!

        // --- 3. Manter o app na Splash (opcional, mas bom) ---
        // Isso impede que a próxima tela apareça antes da animação acabar
        splashScreen.setKeepOnScreenCondition(() -> true );

        // --- 4. Usar o Handler (requisito da APO) ---
        // Isso continua igual!
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
            @Override
            public void run() {
                // Ir para a próxima tela
                Intent i = new Intent(SplashActivity.this, MainActivity.class);
                startActivity(i);

                // Fechar a Splash
                finish();
            }
        }, SPLASH_TIME_OUT);
    }
}