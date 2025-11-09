// Em network/RetrofitClient.java
package com.example.appclimamoderno.network; // Verifique o pacote!

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

// Esta classe gerencia a conexão com o Retrofit
public class RetrofitClient {

    // 1. A URL base da API 
    private static final String BASE_URL = "https://api.hgbrasil.com/";

    // 2. A variável estática para o Retrofit (para usarmos em todo o app)
    private static Retrofit retrofit = null;

    // 3. O método público que nosso app vai chamar
    public static HgBrasilApiService getApiService() {
        if (retrofit == null) {
            // Se ainda não foi criado, cria o Retrofit
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL) // Define a URL base
                    .addConverterFactory(GsonConverterFactory.create()) // Adiciona o conversor Gson
                    .build(); // Constrói o objeto
        }
        // Retorna a interface da API pronta para ser usada
        return retrofit.create(HgBrasilApiService.class);
    }
}