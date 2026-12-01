package com.example.projetopdmii;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager2.widget.ViewPager2;

import java.util.ArrayList;

public class Tela03 extends AppCompatActivity implements View.OnClickListener{
    private ViewPager2 viewPager;
    private ArrayList<Slide> lista;
    private ImageView musica;
    private TextView texto;
    private MediaPlayer reprodutor;
    private Button voltar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tela03);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        musica = findViewById(R.id.imageView5);
        viewPager = findViewById(R.id.viewpager);
        texto = findViewById(R.id.textView7);
        voltar = findViewById(R.id.button2);
        lista = new ArrayList<Slide>();
        lista.add(new Slide("top 1 das mais bonitas", R.drawable.mg1, "rodovia com um contraste diferenciado "));
        lista.add(new Slide("top 2 das mais bonitas", R.drawable.mg2, "rodovia simples mas com um por do sol diferenciado"));
        lista.add(new Slide("top 3 das mais bonitas", R.drawable.mg3, "contraste mais o por do sol magnifico"));
        lista.add(new Slide("top 4 das mais bonitas", R.drawable.mg4, "esse por do sol numa rodovia mais afastada"));
        lista.add(new Slide("top 5 das mais bonitas", R.drawable.mg5, "esse céu com esse por do sol..."));
        SlideAdapter adapter = new SlideAdapter(lista,texto);
        viewPager.setAdapter(adapter);
        musica.setOnClickListener(this);
        voltar.setOnClickListener(this);
    }


    @Override
    public void onClick(View view) {
        if (view == musica) {
            if(reprodutor == null){
                reprodutor = MediaPlayer.create(this,R.raw.havana);
                reprodutor.start();

            }

            else if(reprodutor.isPlaying()){
                reprodutor.stop();
                reprodutor.release();
                reprodutor = null;

            }

        }
        if(view == voltar){
            startActivity(new Intent(this, MainActivity.class));
        }

    }
}