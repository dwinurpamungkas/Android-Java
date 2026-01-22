package com.example.asus.soclean;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.support.design.widget.FloatingActionButton;
import android.support.design.widget.Snackbar;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.support.design.widget.NavigationView;
import android.support.v4.view.GravityCompat;
import android.support.v4.widget.DrawerLayout;
import android.support.v7.app.ActionBarDrawerToggle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.Toolbar;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

import com.example.asus.soclean.Common.Common;
import com.example.asus.soclean.Common.Laundry;
import com.example.asus.soclean.Interface.ItemClickListener;
import com.example.asus.soclean.ViewHolder.MenuViewHolder;
import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.squareup.picasso.Picasso;

public class Home extends AppCompatActivity
        implements NavigationView.OnNavigationItemSelectedListener {

    FirebaseDatabase database;
    DatabaseReference laundry;
    TextView txtFullName,txtAddress;
    RecyclerView recycler_menu;
    RecyclerView.LayoutManager layoutManager;

    FirebaseRecyclerAdapter<Laundry,MenuViewHolder> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        toolbar.setTitle("SOClean");
        setSupportActionBar(toolbar);

        //init firebase
        database = FirebaseDatabase.getInstance();
        laundry = database.getReference("Laundry");


        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawer, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();

        NavigationView navigationView = (NavigationView) findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);


        //set Name for User
        View headerView = navigationView.getHeaderView(0);
        txtFullName = (TextView)headerView.findViewById(R.id.FullNAme);
        txtFullName.setText(Common.currentUser.getName());

        txtAddress = (TextView)headerView.findViewById(R.id.Alamat);
        txtAddress.setText(Common.currentUser.getAddress());

        //Load Menu
        recycler_menu = (RecyclerView)findViewById(R.id.recycle_menu);
        recycler_menu.setHasFixedSize(true);
        layoutManager = new LinearLayoutManager(this);
        recycler_menu.setLayoutManager(layoutManager);

        loadMenu();

    }

    private void loadMenu() {
         adapter = new FirebaseRecyclerAdapter<Laundry,MenuViewHolder>(Laundry.class,R.layout.menu_item,MenuViewHolder.class,laundry){
            @Override
            protected void populateViewHolder(MenuViewHolder viewHolder, Laundry model, int position){
                viewHolder.txtLaundryName.setText(model.getName());
                viewHolder.txtLaundryAddress.setText(model.getAddress());
                Picasso.with(getBaseContext()).load(model.getImage())
                        .into(viewHolder.imageView);
                final Laundry clickItem = model;
                viewHolder.setItemClickListener(new ItemClickListener() {
                    @Override
                    public void onClick(View view, int position, boolean isLongClick) {
                        //get tipe and send new activity
                        Intent foodList = new Intent(Home.this,FoodList.class);
                        // karena laundry id adalah kunci, jadi kita ambil item ini
                        foodList.putExtra("LaundryId",adapter.getRef(position).getKey());
                        startActivity(foodList);
                    }
                });
            }
        };
        recycler_menu.setAdapter(adapter);
    }

    @Override
    public void onBackPressed() {
        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        if (drawer.isDrawerOpen(GravityCompat.START)) {
            drawer.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.home, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {


        return super.onOptionsItemSelected(item);
    }

    @SuppressWarnings("StatementWithEmptyBody")
    @Override
    public boolean onNavigationItemSelected(MenuItem item) {
        // Handle navigation view item clicks here.
        int id = item.getItemId();

        if (id == R.id.home) {
            // Handle the camera action
        } else if (id == R.id.pesan) {
            Intent cartIntent = new Intent(Home.this,Cart.class);
            startActivity(cartIntent);

        } else if (id == R.id.status) {

        } else if (id == R.id.lokasi) {
            String googleMap="com.google.android.apps.maps";
            Uri glmp;
            Intent mapIntent;
            String lokasi ="-6.9905036,110.4229581";
            glmp= Uri.parse("google.navigation:q="+lokasi);
            mapIntent = new Intent(Intent.ACTION_VIEW, glmp);
            mapIntent.setPackage(googleMap);

            if(mapIntent.resolveActivity(getPackageManager())!=null)
            {
                startActivity(mapIntent);
            }
            else
            {
                Toast.makeText(Home.this, "maaf Alamat tidak di temukan", Toast.LENGTH_SHORT).show();
            }


        } else if (id == R.id.signout) {
            startActivity(new Intent(getApplicationContext(),LoginActivity.class));
            finish();

        }

        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        drawer.closeDrawer(GravityCompat.START);
        return true;
    }
}
