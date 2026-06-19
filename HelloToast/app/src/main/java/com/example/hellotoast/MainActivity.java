package com.example.hellotoast;

import androidx.appcompat.app.AppCompatActivity;
import android.graphics.Color;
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
            mButtonCount.setBackgroundColor(Color.parseColor("#3F51B5"));
        } else {
            mButtonCount.setBackgroundColor(Color.parseColor("#009688"));
        }

        // تفعيل زر ZERO باللون الوردي طالما العداد أكبر من صفر
        if (mCount > 0) {
            mButtonZero.setBackgroundColor(Color.parseColor("#E91E63"));
        }
    }

    public void showZero(View view) {
        mCount = 0;
        if (mShowCount != null) {
            mShowCount.setText(Integer.toString(mCount));
        }

        // إعادة الألوان الافتراضية عند التصفير
        mButtonZero.setBackgroundColor(Color.parseColor("#555555"));
        mButtonCount.setBackgroundColor(Color.parseColor("#4A148C"));
    }
}