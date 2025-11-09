// Em adapters/ForecastAdapter.java
package com.example.appclimamoderno.adapters; // Verifique o pacote!

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.appclimamoderno.R;
import com.example.appclimamoderno.models.Forecast; // Nosso modelo de dados
import java.util.List;

// Nosso Adapter precisa "herdar" de RecyclerView.Adapter
// E precisa saber qual é o nosso "ViewHolder" (a classe interna que segura os TextViews)
public class ForecastAdapter extends RecyclerView.Adapter<ForecastAdapter.ForecastViewHolder> {

    // 1. A lista de dados que o adapter vai gerenciar
    private List<Forecast> forecastList;

    // 2. O Construtor: como o adapter recebe os dados
    public ForecastAdapter(List<Forecast> forecastList) {
        this.forecastList = forecastList;
    }

    // --- MÉTODOS OBRIGATÓRIOS DO ADAPTER ---

    // 3. onCreateViewHolder: Chamado quando o RecyclerView precisa de um *novo* card
    @NonNull
    @Override
    public ForecastViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // "Infla" (cria) o layout do nosso "molde" (item_forecast_card.xml)
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_forecast_card, parent, false);

        // Retorna um novo "ViewHolder" com esse layout
        return new ForecastViewHolder(itemView);
    }

    // 4. onBindViewHolder: Chamado para *preencher* um card com os dados
    @Override
    public void onBindViewHolder(@NonNull ForecastViewHolder holder, int position) {
        // Pega o item da previsão para esta posição
        Forecast forecastItem = forecastList.get(position);

        // Preenche os TextViews do ViewHolder com os dados
        holder.tvWeekday.setText(forecastItem.weekday);
        holder.tvDate.setText(forecastItem.date);
        holder.tvDesc.setText(forecastItem.description);
        holder.tvMax.setText(forecastItem.max + "°");
        holder.tvMin.setText(forecastItem.min + "°");
    }

    // 5. getItemCount: Diz ao RecyclerView quantos itens existem na lista
    @Override
    public int getItemCount() {
        return forecastList.size();
    }

    // --- NOSSA CLASSE "VIEWHOLDER" ---
    // Esta classe interna age como um "cache" para os TextViews de cada card
    // Isso é para performance, para não ter que usar "findViewById" toda hora
    public static class ForecastViewHolder extends RecyclerView.ViewHolder {
        // Declara os componentes visuais do card
        public TextView tvWeekday, tvDate, tvDesc, tvMax, tvMin;

        public ForecastViewHolder(@NonNull View itemView) {
            super(itemView);
            // "Encontra" os componentes do card (item_forecast_card.xml)
            tvWeekday = itemView.findViewById(R.id.card_tv_weekday);
            tvDate = itemView.findViewById(R.id.card_tv_date);
            tvDesc = itemView.findViewById(R.id.card_tv_desc);
            tvMax = itemView.findViewById(R.id.card_tv_max);
            tvMin = itemView.findViewById(R.id.card_tv_min);
        }
    }
}