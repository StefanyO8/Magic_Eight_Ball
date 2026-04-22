package com.example.magic_eight_ball_app;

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

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    Random random = new Random();
    int randomInt;

    Button btn;
    ImageView infinity;
    TextView prediction;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        infinity = findViewById(R.id.infiniteSymbol);
        btn = findViewById(R.id.askBtn);
        prediction = findViewById(R.id.predictionT);
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                randomInt = random.nextInt(20);

                infinity.setVisibility(View.INVISIBLE);
                switch (randomInt){
                    case 1: prediction.setText("It is certain"); break;
                    case 2: prediction.setText("It is decidedly so"); break;
                    case 3: prediction.setText("Without a doubt"); break;
                    case 4: prediction.setText("Yes, definitely"); break;
                    case 5: prediction.setText("You may rely on it"); break;
                    case 6: prediction.setText("As I see it, yes"); break;
                    case 7: prediction.setText("Most likely"); break;
                    case 8: prediction.setText("Outlook good"); break;
                    case 9: prediction.setText("Reply hazy, try again"); break;
                    case 10: prediction.setText("Ask again later"); break;
                    case 11: prediction.setText("Yes"); break;
                    case 12: prediction.setText("Signs point to yes "); break;
                    case 13: prediction.setText("Better not tell you now"); break;
                    case 14: prediction.setText("Cannot predict now"); break;
                    case 15: prediction.setText("Concentrate and ask again "); break;
                    case 16: prediction.setText("Don't count on it"); break;
                    case 17: prediction.setText("My reply is no"); break;
                    case 18: prediction.setText("My sources say no"); break;
                    case 19: prediction.setText("Outlook not so good"); break;
                    case 20: prediction.setText("Very doubtful "); break;
                }



            }
        });
    }
}