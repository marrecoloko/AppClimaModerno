// Em MapFragment.java
package com.example.appclimamoderno; // Verifique seu pacote!

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

// Imports do Google Maps
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

// 1. Diga que a classe "implementa" (obedece) a OnMapReadyCallback
public class MapFragment extends Fragment implements OnMapReadyCallback {

    private GoogleMap mMap;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Infla o layout que acabamos de criar (fragment_map.xml)
        return inflater.inflate(R.layout.fragment_map, container, false);
    }

    // 2. Este método é chamado DEPOIS do onCreateView
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // 3. Encontra o fragmento do mapa que está dentro do nosso layout
        // É um pouco diferente de "findViewById"
        SupportMapFragment mapFragment = (SupportMapFragment) getChildFragmentManager()
                .findFragmentById(R.id.map);

        // 4. Se encontrou, pede para o Google preparar o mapa
        // e nos avisar (com o "this") quando estiver pronto
        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }
    }

    // --- O MÉTODO MAIS IMPORTANTE ---
    // 5. Este método é chamado pelo Google quando o mapa está PRONTO
    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        mMap = googleMap; // Salva o mapa em uma variável

        // 6. Criar um marcador para Francisco Beltrão (WOEID 455827)
        // (Você pode pesquisar a latitude/longitude da sua cidade)
        LatLng Franciscobeltrao = new LatLng(-26.08, -53.05);

        // 7. Adiciona o marcador no mapa
        mMap.addMarker(new MarkerOptions()
                .position(Franciscobeltrao)
                .title("Marcador de Francisco Beltrão"));

        // 8. Move a câmera do mapa para o marcador e aplica zoom
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(Franciscobeltrao, 10)); // Zoom 10
    }
}