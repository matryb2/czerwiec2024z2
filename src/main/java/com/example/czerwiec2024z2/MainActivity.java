package com.example.czerwiec2024z2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.w3c.dom.Text;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    int id;
    int aktualnyIndeks = 0;
    List<Album> albumy = new ArrayList<>();
    TextView piosenka, albumNazwa, rokWydania, iloscUtworow, iloscPobran;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        piosenka = findViewById(R.id.infoPiosenkaTV);
        albumNazwa = findViewById(R.id.nazwaAlbumTV);
        rokWydania = findViewById(R.id.rokWydaniaTV);
        iloscUtworow = findViewById(R.id.liczbaUtworowTV);
        iloscPobran = findViewById(R.id.liczbaPobranTV);
        Button poprzedni = findViewById(R.id.poprzedniBtn);
        Button nastepny = findViewById(R.id.nastepnyBtn);
        Button pobierz = findViewById(R.id.pobierzBtn);


        List<String> linie = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(getResources().openRawResource(R.raw.data), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    linie.add(line.trim());
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        id = 1;
        piosenka.setText(linie.get(0));
        albumNazwa.setText(linie.get(1));
        iloscUtworow.setText(linie.get(2));
        rokWydania.setText(linie.get(3));
        iloscPobran.setText(linie.get(4));

        for (int i = 0; i + 4 < linie.size(); i += 5) {
            String artist = linie.get(i);
            String title = linie.get(i + 1).replace("\"", "");
            int songs = Integer.parseInt(linie.get(i + 2));
            int year = Integer.parseInt(linie.get(i + 3));
            long downloads = Long.parseLong(linie.get(i + 4));

            albumy.add(new Album(id++, artist, title, songs, year, downloads));
        }

        if (!albumy.isEmpty()) {
            wyswietlAlbum(aktualnyIndeks);
        }

        poprzedni.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (albumy.isEmpty()) return;
                aktualnyIndeks--;
                if (aktualnyIndeks < 0) {
                    aktualnyIndeks = albumy.size() - 1;
                }
                wyswietlAlbum(aktualnyIndeks);
            }
        });

        nastepny.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (albumy.isEmpty()) return;
                aktualnyIndeks++;
                if (aktualnyIndeks >= albumy.size()) {
                    aktualnyIndeks = 0;
                }
                wyswietlAlbum(aktualnyIndeks);
            }
        });

        pobierz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (albumy.isEmpty()) return;
                Album obecny = albumy.get(aktualnyIndeks);
                obecny.downloadNumber++;
                iloscPobran.setText(String.valueOf(obecny.downloadNumber));
            }
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void wyswietlAlbum(int indeks) {
        Album obecny = albumy.get(indeks);
        piosenka.setText(obecny.artist);
        albumNazwa.setText(obecny.album);
        iloscUtworow.setText(obecny.songsNumber + " utworów");
        rokWydania.setText(String.valueOf(obecny.year));
        iloscPobran.setText(String.valueOf(obecny.downloadNumber));
    }
}
