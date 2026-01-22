package com.example.asus.soclean.ViewHolder;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.asus.soclean.Interface.ItemClickListener;
import com.example.asus.soclean.R;

/**
 * Created by ASUS on 12/31/2017.
 */

public class DaftarViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

    public TextView daftar_Tipe;
    public ImageView daftar_Image;

    private ItemClickListener itemClickListener;

    public void  setItemClickListener(ItemClickListener itemClickListener){
        this.itemClickListener = itemClickListener;
    }
    public DaftarViewHolder(View itemView){
        super(itemView);

        daftar_Tipe = (TextView)itemView.findViewById(R.id.daftar_tipe);
        daftar_Image = (ImageView)itemView.findViewById(R.id.daftar_image);

        itemView.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        itemClickListener.onClick(view, getAdapterPosition(),false);
    }
}
