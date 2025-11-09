// Em network/HgBrasilApiService.java
package com.example.appclimamoderno.network; // Verifique o pacote!

import com.example.appclimamoderno.models.WeatherResponse; // Importa nossa classe-modelo
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

// Esta é a nossa interface de API
public interface HgBrasilApiService {

    // A APO pede para usar o endpoint "weather"
    // O @GET define o caminho do endpoint
    // O @Query adiciona parâmetros na URL (ex: ?woeid=455827)
    @GET("weather")
    Call<WeatherResponse> getWeatherByWooId(
            @Query("woeid") String wooId
            // A API gratuita não precisa de chave, como a APO diz [cite: 34]
    );
}