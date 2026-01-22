package com.example.asus.soclean.Database;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQueryBuilder;

import com.example.asus.soclean.Model.Order;
import com.readystatesoftware.sqliteasset.SQLiteAssetHelper;

import java.security.PublicKey;
import java.util.ArrayList;
import java.util.List;







/**
 * Created by ASUS on 1/1/2018.
 */

public class Database extends SQLiteAssetHelper{


    private static final String DB_NAME = "SOClean.db";


    private static final int DB_VER=1;


    public Database(Context context) {
        super(context,DB_NAME, null,DB_VER);
    }

    public List<Order> getCarts()
    {
        SQLiteDatabase db = getReadableDatabase();
        SQLiteQueryBuilder qb = new SQLiteQueryBuilder();

        String[] sqlSelect = {"Productid","ProductName","Quantity","Price"};
        String sqlTable="OrderDetail";


        qb.setTables(sqlTable);


        Cursor c = qb.query(db,sqlSelect,null,null,null,null,null);
        final List<Order> result = new ArrayList<>();
        if (c.moveToFirst())    {
            do {
                result.add(new Order(c.getString(c.getColumnIndex("Productid")),
                        c.getString(c.getColumnIndex("ProductName")),
                        c.getString(c.getColumnIndex("Quantity")),
                        c.getString(c.getColumnIndex("Price"))));
            } while (c.moveToNext());
        } return result;



    }

    public void addCart(Order order){
        SQLiteDatabase db = getReadableDatabase();
        String query = String.format("INSERT INTO OrderDetail(Productid,ProductName,Quantity,Price)VALUES('%s','%s','%s','%s');",
                order.getProductid(),
                order.getProductName(),
                order.getQuantity(),
                order.getPrice());
        db.execSQL(query);

    }
    public void cleanCart(){


    }
}
