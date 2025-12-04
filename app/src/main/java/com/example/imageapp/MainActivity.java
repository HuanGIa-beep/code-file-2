package com.example.imageapp;


import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

public class MainActivity extends AppCompatActivity {

    ImageView imgViewer;
    Button btnNext, btnPrev;

    int[] images = {
            R.drawable.dog,
            R.drawable.images,
            R.drawable.lonelywolf
    };

    int index = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imgViewer = findViewById(R.id.imgViewer);
        btnNext = findViewById(R.id.btnNext);
        btnPrev = findViewById(R.id.btnPrev);

        // hiển thị hình đầu tiên
        imgViewer.setImageResource(images[index]);

        btnNext.setOnClickListener(v -> {
            index++;
            if (index == images.length) index = 0;
            imgViewer.setImageResource(images[index]);
        });

        btnPrev.setOnClickListener(v -> {
            index--;
            if (index < 0) index = images.length - 1;
            imgViewer.setImageResource(images[index]);
        });
    }
}
