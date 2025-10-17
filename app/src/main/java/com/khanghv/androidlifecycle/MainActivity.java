package com.khanghv.androidlifecycle;

import android.os.Bundle;
import android.os.Handler;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements InputFragment.OnInputListener {
    DisplayFragment displayFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Load InputFragment by default
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragmentContainer, new InputFragment())
                .commit();
    }

    @Override
    public void sendInput(String input) {
        // When receiving data from InputFragment → replace with DisplayFragment
        displayFragment = new DisplayFragment();
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragmentContainer, displayFragment)
                .addToBackStack(null)
                .commit();

        // Delay to ensure the fragment view is ready
        new Handler().postDelayed(() -> {
            displayFragment.updateText("Data from Fragment: " + input);
        }, 100);
    }




    @Override
    protected void onStart(){
        Log.d("MainActivity", "OnStart()");
        super.onStart();
    }

    @Override
    protected void onResume(){
        Log.d("MainActivity", "OnResume()");
        super.onResume();
    }

    @Override
    protected void onPause(){
        Log.d("MainActivity", "OnPause()");
        super.onPause();
    }

    @Override
    protected void onStop(){
        Log.d("MainActivity", "OnStop()");
        super.onStop();
    }

    @Override
    protected void onRestart(){
        Log.d("MainActivity", "OnRestart()");
        super.onRestart();
    }

    @Override
    protected void onDestroy(){
        Log.d("MainActivity", "OnDestroy()");
        super.onDestroy();
    }
}
