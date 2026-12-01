package com.example.projetopdmii;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener, View.OnClickListener {

    private DrawerLayout drawerLayout;
    private Toolbar toolbar;
    private Button btnIrQuiz, btnIrPlaylist, btnIrSobre;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.idlayouthome), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        toolbar = findViewById(R.id.toolbarHome);
        setSupportActionBar(toolbar);

        drawerLayout = findViewById(R.id.drawer_layout);
        NavigationView navigationView = findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        btnIrQuiz = findViewById(R.id.btnIrQuiz);
        btnIrPlaylist = findViewById(R.id.btnIrPlaylist);
        btnIrSobre = findViewById(R.id.btnIrSobre);

        btnIrQuiz.setOnClickListener(this);
        btnIrPlaylist.setOnClickListener(this);
        btnIrSobre.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if (v == btnIrQuiz) {
            startActivity(new Intent(this, tela_quiz.class));
        } else if (v == btnIrPlaylist) {
            startActivity(new Intent(this, Tela02.class));
        } else if (v == btnIrSobre) {
            startActivity(new Intent(this, TelaSobre.class));
        }
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.nav_home) {
            // ja estamos aqui
        } else if (id == R.id.nav_quiz) {
            startActivity(new Intent(this, tela_quiz.class));
        } else if (id == R.id.nav_playlist) {
            startActivity(new Intent(this, Tela02.class));
        } else if (id == R.id.nav_sobre) {
            startActivity(new Intent(this, TelaSobre.class));
        }
        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }
}
