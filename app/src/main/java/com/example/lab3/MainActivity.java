package com.example.myapplication;

import android.os.Bundle;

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
    }

    public static void main(String[] args) {
        Note Note1 = new Note();
        Note Note2 = new Note();
        User User1 = new User();
        User User2 = new User();

        Note1.title = "Book";
        Note1.content = "Text";
        Note1.createdDate = "17/7/2568";

        Note2.title = "Book2";
        Note2.content = "Text2";
        Note2.createdDate = "17/5/2568";

        User1.username = "Kiettisak_Phatchanee";
        User1.password = "Night_02";

        User2.username = " Nightkiettisak";
        User2.password = "Night_02";
    }
}