// Em ViewPagerAdapter.java
package com.example.appclimamoderno; // Verifique se seu pacote está correto

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

// Nossa classe "herda" as funções de um FragmentStateAdapter
public class ViewPagerAdapter extends FragmentStateAdapter {

    // Este é o "construtor". É como a classe é inicializada.
    // Ela precisa saber qual Activity a está "contratando".
    public ViewPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    // Este é o método mais importante!
    // Ele é chamado quando o ViewPager precisa de um fragment para uma posição.
    @NonNull
    @Override
    public Fragment createFragment(int position) {
        // Usamos um 'switch' para decidir qual fragment criar
        switch (position) {
            case 0: // Posição 0 (a primeira aba)
                return new WeatherFragment(); // Retorna um NOVO WeatherFragment
            case 1: // Posição 1 (a segunda aba)
                return new MapFragment(); // Retorna um NOVO MapFragment
            default:
                // Como segurança, retorne o primeiro fragment
                return new WeatherFragment();
        }
    }

    // Este método diz ao ViewPager quantas abas nós temos no total.
    @Override
    public int getItemCount() {
        return 2; // Nós temos 2 abas (Clima e Mapa)
    }
}