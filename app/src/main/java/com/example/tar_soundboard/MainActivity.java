package com.example.tar_soundboard;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.afollestad.materialdialogs.MaterialDialog;

public class MainActivity extends AppCompatActivity {

    int[] sonidos = {R.raw.charizard, R.raw.eevee, R.raw.gyarados, R.raw.pikachu, R.raw.porigon_no_es, R.raw.snorlax};
    String[] name_sonidos = {"charizard", "eevee", "gyarados", "pikachu", "porigon", "snorlax"};
    int[] asignaciones = {0, 1, 2, 3, 4, 5};

    ImageButton[] botones = new ImageButton[6];

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        botones[0] = findViewById(R.id.imageButton);
        botones[1] = findViewById(R.id.imageButton2);
        botones[2] = findViewById(R.id.imageButton3);
        botones[3] = findViewById(R.id.imageButton4);
        botones[4] = findViewById(R.id.imageButton5);
        botones[5] = findViewById(R.id.imageButton7);

        View.OnClickListener clickListener = v -> {
            int index = Integer.parseInt(v.getTag().toString());
            MediaPlayer mp = MediaPlayer.create(this, sonidos[asignaciones[index]]);
            mp.start();
        };

        View.OnLongClickListener longClickListener = v -> {
            int index = Integer.parseInt(v.getTag().toString());
            new MaterialDialog.Builder(MainActivity.this)
                    .title("Selecciona un sonido")
                    .items(name_sonidos)
                    .itemsCallbackSingleChoice(asignaciones[index], (dialog, view, which, text) -> {
                        asignaciones[index] = which; // guardar nueva asignación
                        return true;
                    })
                    .positiveText("OK")
                    .show();
            return true;
        };

        for (int i = 0; i < botones.length; i++) {
            botones[i].setTag(i);
            botones[i].setOnClickListener(clickListener);
            botones[i].setOnLongClickListener(longClickListener);
        }
    }
}