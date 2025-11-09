// Em WeatherFragment.java
package com.example.appclimamoderno; // ⚠️ ATENÇÃO: Verifique se este é o seu pacote!

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.appclimamoderno.adapters.ForecastAdapter;
import com.example.appclimamoderno.models.WeatherResponse;
import com.example.appclimamoderno.models.WeatherResults;
import com.example.appclimamoderno.network.HgBrasilApiService;
import com.example.appclimamoderno.network.RetrofitClient;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.journeyapps.barcodescanner.ScanContract;
import com.journeyapps.barcodescanner.ScanOptions;
import com.journeyapps.barcodescanner.CaptureActivity;


import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

// Esta é a classe completa da sua "Aba Clima"
public class WeatherFragment extends Fragment {

    // --- 1. Declaração dos componentes visuais ---
    private ProgressBar progressBar;
    private Group weatherContentGroup;
    private TextView tvCity, tvTemp, tvDesc, tvError;
    private RecyclerView recyclerView;
    private ForecastAdapter forecastAdapter;
    private FloatingActionButton fabQrWeather; // O botão que você moveu

    // --- 2. Variáveis da API e Scanner ---
    private HgBrasilApiService apiService;
    private ActivityResultLauncher<ScanOptions> scanLauncher; // O "lançador" do scanner
    private static final String TAG = "WeatherFragment";


    // --- 3. onCreate (Criação Visual) ---
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Este método não muda. Apenas "infla" (carrega) o layout XML
        return inflater.inflate(R.layout.fragment_weather, container, false);
    }

    // --- 4. onViewCreated (Criação Lógica) ---
    // Chamado DEPOIS que o layout foi criado. É aqui que a mágica acontece.
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // "Encontra" os componentes do XML
        progressBar = view.findViewById(R.id.weather_progress_bar);
        weatherContentGroup = view.findViewById(R.id.weather_content_group);
        tvCity = view.findViewById(R.id.weather_tv_city);
        tvTemp = view.findViewById(R.id.weather_tv_temp);
        tvDesc = view.findViewById(R.id.weather_tv_desc);
        tvError = view.findViewById(R.id.weather_tv_error);
        recyclerView = view.findViewById(R.id.weather_recycler_view);
        fabQrWeather = view.findViewById(R.id.fab_qr_weather); // Encontra o novo FAB

        // "Contrata" o serviço de API
        apiService = RetrofitClient.getApiService();

        // --- LÓGICA DO SCANNER ---
        // 1. Configura o "lançador" do scanner
        // Dizemos o que fazer QUANDO o scanner retornar um resultado
        scanLauncher = registerForActivityResult(new ScanContract(), result -> {
            if(result.getContents() != null) {
                // SUCESSO! O scanner leu alguma coisa
                String wooId = result.getContents();
                Log.d(TAG, "QR Code lido: " + wooId);

                // Chama nosso método de busca de dados com o novo código!
                fetchWeatherData(wooId);
            } else {
                // O usuário cancelou (apertou "voltar")
                Log.d(TAG, "Scan cancelado");
            }
        });

        // 2. Configura o clique do botão
        fabQrWeather.setOnClickListener(v -> {
            // Quando o botão for clicado, CHAMA O LANÇADOR
            launchScanner();
        });
        // --- FIM DA LÓGICA DO SCANNER ---


        // Inicia a busca pelos dados!
        // Vamos usar o "455827" (Francisco Beltrão) que a APO sugeriu como exemplo
        fetchWeatherData("457197");
    }

    // --- 5. O Método que Abre a Câmera ---
    private void launchScanner() {
        // Configura as opções do scanner (título, som, etc.)
        ScanOptions options = new ScanOptions();
        options.setPrompt("Aponte para um QR code de WOEID");
        options.setBeepEnabled(true); // Faz um "bip" ao ler
        options.setOrientationLocked(true); // Trava em modo retrato
        options.setCaptureActivity(CaptureActivity.class);


        // Inicia o scanner!
        scanLauncher.launch(options);
    }


    // --- 6. O Método de Busca de Dados (que você já tinha) ---
    private void fetchWeatherData(String wooId) {
        // Mostra o "Carregando..."
        progressBar.setVisibility(View.VISIBLE);
        tvError.setVisibility(View.GONE);
        weatherContentGroup.setVisibility(View.GONE);

        // Cria a "chamada" para a API
        Call<WeatherResponse> call = apiService.getWeatherByWooId(wooId);

        // "Enfileira" a chamada. O Retrofit vai fazer o trabalho em outra thread
        call.enqueue(new Callback<WeatherResponse>() {

            // O que fazer se a API RESPONDER (com sucesso ou erro)
            @Override
            public void onResponse(Call<WeatherResponse> call, Response<WeatherResponse> response) {
                // Esconde o "Carregando..."
                progressBar.setVisibility(View.GONE);

                if (response.isSuccessful() && response.body() != null && response.body().results != null) {
                    // SUCESSO!
                    WeatherResults results = response.body().results;

                    // Coloca os dados nos TextViews
                    tvCity.setText(results.city_name);
                    tvTemp.setText(results.temp + "°");
                    tvDesc.setText(results.description);

                    // --- Configura o RecyclerView ---
                    // 1. Configura o "gerente da lista" (Adapter)
                    forecastAdapter = new ForecastAdapter(results.forecast);

                    // 2. Configura o RecyclerView
                    recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

                    // 3. "Contrata" o adapter
                    recyclerView.setAdapter(forecastAdapter);
                    // --- Fim do RecyclerView ---

                    // Mostra o grupo de conteúdo
                    weatherContentGroup.setVisibility(View.VISIBLE);

                    // Mostra no Logcat que deu certo
                    Log.d(TAG, "Dados recebidos: " + results.city_name);

                } else {
                    // A API respondeu, mas com um erro (ex: 404 ou 500)
                    onFailure(call, new Throwable("Resposta não foi bem-sucedida: " + response.code()));
                }
            }

            // O que fazer se a API FALHAR (ex: sem internet)
            @Override
            public void onFailure(Call<WeatherResponse> call, Throwable t) {
                // Esconde o "Carregando..."
                progressBar.setVisibility(View.GONE);

                // Mostra a mensagem de erro
                tvError.setVisibility(View.VISIBLE);

                // Mostra no Logcat o que deu errado
                Log.e(TAG, "Falha ao buscar dados", t);
            }
        });
    }
}