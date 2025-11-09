package com.example.appclimamoderno;

import android.os.Bundle;
import androidx.annotation.NonNull; // Import que você talvez precise adicionar
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator; // O novo import
import android.content.Intent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;

public class MainActivity extends AppCompatActivity {

    // --- 1. Declaração dos nossos componentes visuais ---
    private MaterialToolbar toolbar;
    private TabLayout tabLayout;
    private ViewPager2 viewPager;


    // --- 2. Variável para o Adapter ---
    private ViewPagerAdapter viewPagerAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // --- 3. "Encontrar" os componentes ---
        toolbar = findViewById(R.id.main_toolbar);
        tabLayout = findViewById(R.id.main_tab_layout);
        viewPager = findViewById(R.id.main_view_pager);


        // --- 4. Configurar a Toolbar (AppBar) ---
        setSupportActionBar(toolbar);

        // --- 5. Configurar as Abas ---

        // Inicializa o nosso "gerente" (o adapter)
        viewPagerAdapter = new ViewPagerAdapter(this);

        // Diz ao ViewPager (o container) para usar o nosso adapter
        viewPager.setAdapter(viewPagerAdapter);

        // Conecta o TabLayout (as abas) ao ViewPager (o conteúdo)
        new TabLayoutMediator(tabLayout, viewPager, new TabLayoutMediator.TabConfigurationStrategy() {
            @Override
            public void onConfigureTab(@NonNull TabLayout.Tab tab, int position) {
                if (position == 0) {
                    tab.setText("Clima"); // Nome da Aba 1
                } else {
                    tab.setText("Mapa");  // Nome da Aba 2
                }
            }
        }).attach();
    }
    // Método 1: Este método "infla" (cria) o menu na AppBar
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.main_menu, menu); // Diz para usar o main_menu.xml
        return true;
    }

    // Método 2: Este método é chamado quando um item do menu é clicado
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        // Verifica qual item foi clicado
        if (item.getItemId() == R.id.menu_item_sobre) {

            // Abre a tela "Sobre"
            Intent i = new Intent(MainActivity.this, AboutActivity.class);
            startActivity(i);

            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}