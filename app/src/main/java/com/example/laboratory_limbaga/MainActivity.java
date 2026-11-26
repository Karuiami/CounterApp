package com.example.laboratory_limbaga;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "CounterLifecycle";
    private static final String KEY_COUNT = "count";

    private int count = 0;
    private TextView tvCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.d(TAG, "onCreate() | package: " + getPackageName());

        tvCount = findViewById(R.id.tvCount);
        Button btnIncrement = findViewById(R.id.btnIncrement);

        if (savedInstanceState != null) {
            count = savedInstanceState.getInt(KEY_COUNT, 0);
            Log.d(TAG, "Restored count = " + count);
        }
        tvCount.setText(String.valueOf(count));

        btnIncrement.setOnClickListener(v -> incrementCounter());
    }

    private void incrementCounter() {
        count ++;
        tvCount.setText(String.valueOf(count));
        Log.d(TAG, "Counter = " + count);
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(KEY_COUNT, count);
        Log.d(TAG, "onSaveInstanceState() | saved count = " + count);
    }

    @Override protected void onStart()   { super.onStart();   Log.d(TAG, "onStart()"); }
    @Override protected void onResume()  { super.onResume();  Log.d(TAG, "onResume()"); }
    @Override protected void onPause()   { super.onPause();   Log.d(TAG, "onPause()"); }
    @Override protected void onStop()    { super.onStop();    Log.d(TAG, "onStop()"); }
    @Override protected void onRestart() { super.onRestart(); Log.d(TAG, "onRestart()"); }
    @Override protected void onDestroy() { super.onDestroy(); Log.d(TAG, "onDestroy()"); }
}