package com.example.android_bgk_cau_3;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.LinearLayout;

public class MainActivity extends AppCompatActivity {

    private LinearLayout layoutMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        layoutMain = findViewById(R.id.layoutMain);

        // Gắn Toolbar thay cho ActionBar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        menu.setGroupCheckable(0, true, true); // Cho phép check dạng radio
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.menu_green) {
            item.setChecked(true);
            layoutMain.setBackgroundColor(Color.GREEN);
            return true;
        } else if (id == R.id.menu_red) {
            item.setChecked(true);
            layoutMain.setBackgroundColor(Color.RED);
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

}
