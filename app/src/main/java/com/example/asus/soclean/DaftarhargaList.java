package com.example.asus.soclean;

import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import com.example.asus.soclean.Common.Daftar;
import com.example.asus.soclean.Interface.ItemClickListener;
import com.example.asus.soclean.ViewHolder.DaftarViewHolder;
import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.squareup.picasso.Picasso;

public class DaftarhargaList extends AppCompatActivity {

    RecyclerView recyclerView;
    RecyclerView.LayoutManager layoutManager;

    FirebaseDatabase database;
    DatabaseReference daftarlist;
    String laundryId="";

    FirebaseRecyclerAdapter<Daftar,DaftarViewHolder> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_daftarharga_list);

        //firebase
        database = FirebaseDatabase.getInstance();
        daftarlist = database.getReference("Deskripsi");

        recyclerView = (RecyclerView)findViewById(R.id.recycler_daftar);
        recyclerView.setHasFixedSize(true);
        layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);

        if(getIntent() != null)
            laundryId = getIntent().getStringExtra("LaundryId");
        if(laundryId.isEmpty() && laundryId != null){
            loadDaftarList(laundryId);
        }
    }

    private void loadDaftarList(String laundryId) {

        adapter = new FirebaseRecyclerAdapter<Daftar, DaftarViewHolder>(Daftar.class,
                R.layout.daftar_item,
                DaftarViewHolder.class,
                daftarlist.orderByChild("MenuID").equalTo(laundryId)) {
            @Override
            protected void populateViewHolder(DaftarViewHolder viewHolder, Daftar model, int position) {
                viewHolder.daftar_Tipe.setText(model.getTipe());
                Picasso.with(getBaseContext()).load(model.getImage())
                        .into(viewHolder.daftar_Image);

                final  Daftar local = model;
                viewHolder.setItemClickListener(new ItemClickListener() {
                    @Override
                    public void onClick(View view, int position, boolean isLongClick) {
                        Toast.makeText(DaftarhargaList.this,""+local.getTipe(),Toast.LENGTH_SHORT).show();
                    }
                });

            }
        };

        recyclerView.setAdapter(adapter);
    }
}
