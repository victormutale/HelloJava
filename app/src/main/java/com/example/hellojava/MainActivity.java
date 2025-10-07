package com.example.hellojava;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
public class MainActivity extends AppCompatActivity {
    private int clicks = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        TextView textGreeting =
                findViewById(R.id.textGreeting);
        TextView textCounter =
                findViewById(R.id.textCounter);
        Button btnIncrement
                =
                findViewById(R.id.btnIncrement);
// Optional: personalize the greeting
        textGreeting.setText(R.string.greeting);
        btnIncrement.setOnClickListener(v -> {
            clicks++;
            String counterText = getResources().getQuantityString(R.plurals.click_counter, clicks, clicks);
            textCounter.setText(counterText);
        });
    }
}