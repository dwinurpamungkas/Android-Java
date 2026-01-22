package com.example.asus.soclean;

import android.app.ProgressDialog;
import android.content.Intent;
import android.support.annotation.NonNull;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class RegisterActivity extends AppCompatActivity {

    private Button buttonRegister;
    private EditText editTextTelephone;
    private EditText editTextNama;
    private EditText editTextPassword;
    private EditText editTextAlamat;

    private ProgressDialog progressDialog;

    private FirebaseAuth firebaseAuth;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        firebaseAuth = FirebaseAuth.getInstance();

        buttonRegister = (Button) findViewById(R.id.buttonRegister);


        editTextTelephone = (EditText) findViewById(R.id.editTextTelephone);
        editTextNama = (EditText) findViewById(R.id.editTextNama);
        editTextAlamat = (EditText) findViewById(R.id.editTextAlamat);
        editTextPassword = (EditText) findViewById(R.id.editTextPassword);



        FirebaseDatabase database = FirebaseDatabase.getInstance();
        final DatabaseReference table_user = database.getReference("User");


        buttonRegister.setOnClickListener(new View.OnClickListener(){
            @Override
            public  void onClick(View view){

                final ProgressDialog mDialog = new ProgressDialog(RegisterActivity.this);
                mDialog.setMessage("Please Waiting ...");
                mDialog.show();

                table_user.addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(DataSnapshot dataSnapshot) {

                        if(dataSnapshot.child(editTextTelephone.getText().toString()).exists()){
                            mDialog.dismiss();
                            Toast.makeText(RegisterActivity.this,"Ulangi Kembali !",Toast.LENGTH_SHORT).show();
                        }else{
                            mDialog.dismiss();
                            User user = new User(editTextTelephone.getText().toString(),editTextPassword.getText().toString(),editTextAlamat.getText().toString(),editTextNama.getText().toString());
                            table_user.child(editTextTelephone.getText().toString()).setValue(user);

                            Toast.makeText(RegisterActivity.this,"Sign Up Berhasil !",Toast.LENGTH_SHORT).show();
                            finish();
                        }
                    }

                    @Override
                    public void onCancelled(DatabaseError databaseError) {

                    }
                });
            }
        });
    }

    public void toSignIn(View view) {
        startActivity(new Intent(this, LoginActivity.class));
    }


}
