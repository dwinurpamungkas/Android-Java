package com.example.asus.soclean;

import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

import com.example.asus.soclean.Common.Common;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class ProfileActivity extends AppCompatActivity {

    FirebaseDatabase database;
    DatabaseReference User;
    TextView txtFullName;
    TextView txtAlamat;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);


        database = FirebaseDatabase.getInstance();
        User = database.getReference("User");

        txtFullName = (TextView)findViewById(R.id.nameProfile);
        txtFullName.setText(Common.currentUser.getName());

        txtAlamat = (TextView)findViewById(R.id.alamatProfile);
        txtAlamat.setText(Common.currentUser.getAddress());






    }
}
