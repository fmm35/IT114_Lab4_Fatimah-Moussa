//////////////////////////////////////////////////////////////////////////////////
//
// Fatimah Moussa
// IT114, Section 006
// Dr. Halper
// Lab Assignment 4
// Mar. 10, 2026
// This displays the house data from the web file
// Link for my web image: https://web.njit.edu/~fmm35/mypic.jpeg
//
/////////////////////////////////////////////////////////////////////////////////
package com.example.displayimage;

import android.net.Uri;
import android.os.Bundle;
import android.os.StrictMode;
import android.view.View;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.facebook.drawee.view.SimpleDraweeView;

import java.net.MalformedURLException;
import java.net.URL;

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
        //thread policy
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        //tool bar
        Toolbar myToolbar = (Toolbar) findViewById(R.id.my_toolbar);
        setSupportActionBar(myToolbar);
    }

    public void displayImage(View view) throws MalformedURLException {
        //get url
        EditText et = findViewById(R.id.edit_file);
        URL image_url = new URL(et.getText().toString());
        Uri uri = Uri.parse(String.valueOf(image_url));
        //set the image from the url to the drawee view
        SimpleDraweeView draweeView = findViewById(R.id.image_area);
        draweeView.setImageURI(uri);


    }
}