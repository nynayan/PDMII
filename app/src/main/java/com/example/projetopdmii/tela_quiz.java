package com.example.projetopdmii;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

import java.util.ArrayList;

public class tela_quiz extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener, View.OnClickListener {

    private DrawerLayout drawerLayout;
    private Toolbar toolbar;
    private NavigationView navigationView;

    private ArrayList<Pergunta> listaPerguntas;
    private int indiceAtual = 0;
    private int acertos = 0;
    private int erros = 0;

    private TextView txtAcertos, txtErros, txtNumPergunta, txtPorcentagem, txtPergunta;
    private ProgressBar progressBarQuiz;
    private RadioGroup radioGroupOpcoes;
    private RadioButton radioA, radioB, radioC, radioD;
    private Button btnVerificar, btnProximo;

    private boolean respondido = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tela_quiz);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.idlayoutquiz), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
// eu sou nayann
        toolbar = findViewById(R.id.toolbarQuiz);
        setSupportActionBar(toolbar);

        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        txtAcertos = findViewById(R.id.txtAcertos);
        txtErros = findViewById(R.id.txtErros);
        txtNumPergunta = findViewById(R.id.txtNumPergunta);
        txtPorcentagem = findViewById(R.id.txtPorcentagem);
        txtPergunta = findViewById(R.id.txtPergunta);
        progressBarQuiz = findViewById(R.id.progressBarQuiz);
        radioGroupOpcoes = findViewById(R.id.radioGroupOpcoes);
        radioA = findViewById(R.id.radioA);
        radioB = findViewById(R.id.radioB);
        radioC = findViewById(R.id.radioC);
        radioD = findViewById(R.id.radioD);
        btnVerificar = findViewById(R.id.btnVerificar);
        btnProximo = findViewById(R.id.btnProximo);

        btnVerificar.setOnClickListener(this);
        btnProximo.setOnClickListener(this);

        inicializarPerguntas();
        carregarPergunta();
    }

    private void inicializarPerguntas() {
        listaPerguntas = new ArrayList<Pergunta>();
        listaPerguntas.add(new Pergunta("Qual componente do Android é usado para exibir um texto na tela?", "Button", "TextView", "ImageView", "SeekBar", "B"));
        listaPerguntas.add(new Pergunta("Qual componente é utilizado para criar um botão clicável na interface?", "TextView", "ImageView", "Button", "ProgressBar", "C"));
        listaPerguntas.add(new Pergunta("Qual arquivo define a estrutura visual (interface gráfica) de uma Activity no Android?", "AndroidManifest.xml", "strings.xml", "Arquivo XML de layout", "build.gradle", "C"));
        listaPerguntas.add(new Pergunta("Qual arquivo do projeto Android é responsável por declarar as Activities, permissões e componentes do app?", "AndroidManifest.xml", "MainActivity.java", "build.gradle", "colors.xml", "A"));
        listaPerguntas.add(new Pergunta("Qual linguagem de programação oficial é amplamente utilizada para o desenvolvimento Android moderno?", "C++", "Python", "Kotlin", "PHP", "C"));
        listaPerguntas.add(new Pergunta("O que significa a sigla APK no contexto do Android?", "Android Package Kit", "Application Program Key", "Android Process Kernel", "App Public Key", "A"));
        listaPerguntas.add(new Pergunta("Qual método do ciclo de vida de uma Activity é chamado quando ela é criada pela primeira vez?", "onResume()", "onCreate()", "onStart()", "onDestroy()", "B"));
        listaPerguntas.add(new Pergunta("Qual componente é usado para exibir imagens em uma interface Android?", "TextView", "Button", "ImageView", "CheckBox", "C"));
        listaPerguntas.add(new Pergunta("Qual layout organiza seus elementos em linha reta (vertical ou horizontal)?", "ConstraintLayout", "LinearLayout", "FrameLayout", "TableLayout", "B"));
        listaPerguntas.add(new Pergunta("Qual componente permite rolar o conteúdo da tela quando ele excede o tamanho visível?", "ScrollView", "ProgressBar", "Button", "ImageView", "A"));
        listaPerguntas.add(new Pergunta("Qual método inicia uma nova Activity no Android?", "runActivity()", "startActivity()", "openActivity()", "newActivity()", "B"));
        listaPerguntas.add(new Pergunta("Qual classe é utilizada para tocar arquivos de áudio no Android?", "SoundPlayer", "AudioStream", "MediaPlayer", "MusicManager", "C"));
        listaPerguntas.add(new Pergunta("Qual componente de UI permite ao usuário selecionar um valor arrastando um controle deslizante?", "Switch", "CheckBox", "SeekBar", "RadioButton", "C"));
        listaPerguntas.add(new Pergunta("Qual ferramenta de build system é padrão no Android Studio?", "Maven", "Gradle", "Ant", "Make", "B"));
        listaPerguntas.add(new Pergunta("Onde ficam armazenados os textos estáticos do aplicativo para facilitar a tradução?", "strings.xml", "colors.xml", "styles.xml", "AndroidManifest.xml", "A"));
        listaPerguntas.add(new Pergunta("Qual componente gerencia coleções de dados exibidas em listas roláveis de forma eficiente?", "RecyclerView", "ListViewAntigo", "ScrollView", "GridView", "A"));
        listaPerguntas.add(new Pergunta("Qual estrutura armazena pares de chave-valor para dados primitivos leves no Android?", "SQLite", "SharedPreferences", "RoomDatabase", "Intent", "B"));
        listaPerguntas.add(new Pergunta("Qual objeto é usado para passar dados e intenções entre Activities?", "Bundle", "Intent", "Extra", "Package", "B"));
        listaPerguntas.add(new Pergunta("Qual arquivo gradle define as dependências e versões do SDK do módulo app?", "build.gradle (Module: app)", "settings.gradle", "gradle.properties", "local.properties", "A"));
        listaPerguntas.add(new Pergunta("Qual componente permite navegação lateral (menu lateral deslizante) no Android?", "DrawerLayout", "ViewPager", "TabLayout", "BottomNavigationView", "A"));
    }

    private void carregarPergunta() {
        respondido = false;
        radioGroupOpcoes.clearCheck();
        resetarCoresOpcoes();

        Pergunta p = listaPerguntas.get(indiceAtual);
        txtPergunta.setText(p.getPergunta());
        radioA.setText(p.getOpcaoA());
        radioB.setText(p.getOpcaoB());
        radioC.setText(p.getOpcaoC());
        radioD.setText(p.getOpcaoD());

        int num = indiceAtual + 1;
        int total = listaPerguntas.size();
        txtNumPergunta.setText("Pergunta " + num + "/" + total);

        progressBarQuiz.setMax(total);
        progressBarQuiz.setProgress(num);

        int porcentagem = (num * 100) / total;
        txtPorcentagem.setText(porcentagem + "%");

        txtAcertos.setText("Acertos: " + acertos);
        txtErros.setText("Erros: " + erros);
    }

    private void resetarCoresOpcoes() {
        radioA.setBackgroundColor(Color.parseColor("#EFEFEF"));
        radioB.setBackgroundColor(Color.parseColor("#EFEFEF"));
        radioC.setBackgroundColor(Color.parseColor("#EFEFEF"));
        radioD.setBackgroundColor(Color.parseColor("#EFEFEF"));
    }

    @Override
    public void onClick(View view) {
        if (view == btnVerificar) {
            if (respondido) {
                Toast.makeText(this, "Você já respondeu esta pergunta. Clique em Próximo.", Toast.LENGTH_SHORT).show();
                return;
            }

            int selectedId = radioGroupOpcoes.getCheckedRadioButtonId();
            if (selectedId == -1) {
                Toast.makeText(this, "Selecione uma opção!", Toast.LENGTH_SHORT).show();
                return;
            }

            respondido = true;
            String respostaSelecionada = "";
            RadioButton rbSelecionado = findViewById(selectedId);
            if (selectedId == R.id.radioA) {
                respostaSelecionada = "A";
            } else if (selectedId == R.id.radioB) {
                respostaSelecionada = "B";
            } else if (selectedId == R.id.radioC) {
                respostaSelecionada = "C";
            } else if (selectedId == R.id.radioD) {
                respostaSelecionada = "D";
            }

            Pergunta p = listaPerguntas.get(indiceAtual);
            if (respostaSelecionada.equals(p.getGabarito())) {
                acertos++;
                rbSelecionado.setBackgroundColor(Color.parseColor("#C8E6C9"));
                Toast.makeText(this, "Acertou!", Toast.LENGTH_SHORT).show();
            } else {
                erros++;
                rbSelecionado.setBackgroundColor(Color.parseColor("#FFCDD2"));
                if (p.getGabarito().equals("A")) {
                    radioA.setBackgroundColor(Color.parseColor("#C8E6C9"));
                } else if (p.getGabarito().equals("B")) {
                    radioB.setBackgroundColor(Color.parseColor("#C8E6C9"));
                } else if (p.getGabarito().equals("C")) {
                    radioC.setBackgroundColor(Color.parseColor("#C8E6C9"));
                } else if (p.getGabarito().equals("D")) {
                    radioD.setBackgroundColor(Color.parseColor("#C8E6C9"));
                }
                Toast.makeText(this, "Errou!", Toast.LENGTH_SHORT).show();
            }

            txtAcertos.setText("Acertos: " + acertos);
            txtErros.setText("Erros: " + erros);

        } else if (view == btnProximo) {
            indiceAtual++;
            if (indiceAtual < listaPerguntas.size()) {
                carregarPergunta();
            } else {
                AlertDialog.Builder dialogo = new AlertDialog.Builder(this);
                dialogo.setTitle("Quiz Finalizado!");
                dialogo.setMessage("Parabéns por concluir o quiz!\n\nAcertos: " + acertos + "\nErros: " + erros);
                dialogo.setPositiveButton("Reiniciar", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        indiceAtual = 0;
                        acertos = 0;
                        erros = 0;
                        carregarPergunta();
                    }
                });
                dialogo.setNegativeButton("Voltar ao Menu", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        finish();
                    }
                });
                dialogo.setCancelable(false);
                dialogo.show();
            }
        }
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.nav_home) {
            startActivity(new Intent(this, MainActivity.class));
            finish();
        } else if (id == R.id.nav_quiz) {
            // ja estamos aqui
        } else if (id == R.id.nav_playlist) {
            startActivity(new Intent(this, Tela02.class));
            finish();
        } else if (id == R.id.nav_sobre) {
            startActivity(new Intent(this, TelaSobre.class));
            finish();
        }
        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }
}
