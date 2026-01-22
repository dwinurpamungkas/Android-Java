package com.example.asus.soclean.ViewHolder;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.asus.soclean.Interface.ItemClickListener;
import com.example.asus.soclean.R;

/**
 * Created by ASUS on 12/31/2017.
 */

public class MenuViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {


    public TextView txtLaundryName;
    public TextView txtLaundryAddress;
    public ImageView imageView;

    private ItemClickListener itemClickListener;



    public MenuViewHolder(View itemView) {
        super(itemView);

        txtLaundryName = (TextView)itemView.findViewById(R.id.laundry_name);
        txtLaundryAddress = (TextView)itemView.findViewById(R.id.laundry_address);
        imageView = (ImageView)itemView.findViewById(R.id.laundry_image);

        itemView.setOnClickListener(this);
    }
    public void setItemClickListener(ItemClickListener itemClickListener) {
        this.itemClickListener = itemClickListener;
    }

    @Override
    public void onClick(View view) {
        itemClickListener.onClick(view,getAdapterPosition(),false);

    }
}
