package com.example.hellotoast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private int mCount = 0;
    private TextView mShowCount;
    private Button mButtonZero;
    private Button mButtonCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mShowCount = (TextView) findViewById(R.id.show_count);
        mButtonZero = (Button) findViewById(R.id.button_zero);
        mButtonCount = (Button) findViewById(R.id.button_count);
    }

    public void showToast(View view) {
        Toast.makeText(this, "Hello Toast!", Toast.LENGTH_SHORT).show();
    }

    public void countUp(View view) {
        mCount++;
        if (mShowCount != null) {
            mShowCount.setText(Integer.toString(mCount));
        }

        if (mCount % 2 == 0) {
            mButtonCount.setBackgroundColor(ContextCompat.getColor(this, R.color.button_blue));
        } else {
            mButtonCount.setBackgroundColor(ContextCompat.getColor(this, R.color.button_green));
        }

        if (mCount > 0) {
            mButtonZero.setBackgroundColor(ContextCompat.getColor(this, R.color.button_magenta));
        }
    }

    public void showZero(View view) {
        mCount = 0;
        if (mShowCount != null) {
            mShowCount.setText(Integer.toString(mCount));
        }

        mButtonZero.setBackgroundColor(ContextCompat.getColor(this, R.color.button_gray));
        mButtonCount.setBackgroundColor(ContextCompat.getColor(this, R.color.colorPrimary));
    }
}