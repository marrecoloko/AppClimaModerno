// Em models/WeatherResults.java
package com.example.appclimamoderno.models; // Verifique o pacote!

import java.util.List;

// Esta classe segura a lista de previsões e outros dados
public class WeatherResults {
    public String city_name;     // Nome da cidade
    public String temp;          // Temperatura atual
    public String description;   // Descrição (ex: "Tempo limpo")
    public List<Forecast> forecast; // A lista de previsão para os próximos dias
}