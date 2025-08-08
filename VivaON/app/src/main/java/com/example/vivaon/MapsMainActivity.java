package com.example.vivaon;

import android.os.Bundle;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

public class MapsMainActivity extends AppCompatActivity {
    String List[] = {"Carris","CP", "Fertagus","Metro","Transtejo", "TST", "Vimeca"};
    int images []= {R.drawable.carris, R.drawable.cp, R.drawable.fertagus,R.drawable.metro,R.drawable.transtejo, R.drawable.tst, R.drawable.vimeca};

    ListView listView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        listView = (ListView) findViewById(R.id.customListView);
        CustomBaseAdapter customBaseAdapter = new CustomBaseAdapter(getApplicationContext(),List, images);
        listView.setAdapter(customBaseAdapter);
    }
}