package com.example.planets;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    ImageView i;
    Button b;
    Canvas c;
    Paint p;
    Bitmap bg;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);

            b = findViewById(R.id.button);
            i = findViewById(R.id.imageView);

            bg = Bitmap.createBitmap(1080, 1920, Bitmap.Config.ARGB_8888);
            i.setBackground(new BitmapDrawable(getResources(), bg));

            c = new Canvas(bg);

            p = new Paint();
            p.setColor(Color.WHITE);
            p.setTextSize(35);

            Paint planetPaint = new Paint();
            planetPaint.setStyle(Paint.Style.FILL);

            b.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    // Background
                    c.drawColor(Color.BLACK);

                    // Sun
                    planetPaint.setColor(Color.YELLOW);
                    c.drawCircle(540, 960, 120, planetPaint);
                    c.drawText("Sun", 520, 960, p);

                    // Mercury
                    planetPaint.setColor(Color.RED);
                    c.drawCircle(200, 400, 40, planetPaint);
                    c.drawText("Mercury", 230, 400, p);

                    // Venus
                    planetPaint.setColor(Color.BLUE);
                    c.drawCircle(300, 600, 35, planetPaint);
                    c.drawText("Venus", 330, 600, p);

                    // Earth
                    planetPaint.setColor(Color.MAGENTA);
                    c.drawCircle(450, 700, 25, planetPaint);
                    c.drawText("Earth", 490, 700, p);

                    // Mars
                    planetPaint.setColor(Color.GRAY);
                    c.drawCircle(650, 800, 20, planetPaint);
                    c.drawText("Mars", 680, 800, p);

                    // Jupiter
                    planetPaint.setColor(Color.rgb(255, 165, 0));
                    c.drawCircle(300, 1100, 70, planetPaint);
                    c.drawText("Jupiter", 380, 1100, p);

                    // Saturn
                    planetPaint.setColor(Color.rgb(210, 180, 140));
                    c.drawCircle(700, 1200, 60, planetPaint);
                    c.drawText("Saturn", 780, 1200, p);

                    // Uranus
                    planetPaint.setColor(Color.CYAN);
                    c.drawCircle(400, 1400, 50, planetPaint);
                    c.drawText("Uranus", 470, 1400, p);

                    // Neptune
                    planetPaint.setColor(Color.rgb(0, 0, 128));
                    c.drawCircle(800, 1500, 45, planetPaint);
                    c.drawText("Neptune", 870, 1500, p);
                }
            });

            return insets;
        });
    }
}