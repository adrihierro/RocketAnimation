package com.example.rocket;

import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.FrameLayout;
import android.animation.ValueAnimator;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        FrameLayout rocketContainer = findViewById(R.id.rocketContainer);

        // Fuego
        ImageView fireAnim = findViewById(R.id.fireAnim);
        AnimationDrawable anim = (AnimationDrawable) fireAnim.getBackground();

        ImageView rocket = findViewById(R.id.rocketView);

        rocket.setOnClickListener(v -> {
            anim.start(); // enciende el fuego

            // Zig-zag empieza inmediatamente
            startZigZag(rocketContainer);


            rocketContainer.animate()
                    .translationYBy(-1200f)
                    .setDuration(4000)
                    .withEndAction(() -> {


                        rocketContainer.animate()
                                .translationYBy(1200f)
                                .setDuration(4000)
                                .start();

                    })
                    .start();
        });


    }


    private void startZigZag(FrameLayout view) {

        float startX = view.getX();
        float amplitude = 40f;
        long speed = 300;

        ValueAnimator animator = ValueAnimator.ofFloat(-1f, 1f);
        animator.setDuration(speed);
        animator.setRepeatCount(ValueAnimator.INFINITE);
        animator.setRepeatMode(ValueAnimator.REVERSE);

        animator.addUpdateListener(a -> {
            float value = (float) a.getAnimatedValue();


            float x = startX + (value * amplitude);
            view.setX(x);
        });

        animator.start();
    }
}
