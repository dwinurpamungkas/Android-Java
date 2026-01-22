package com.example.asus.soclean;

import android.content.Intent;
import android.os.Build;
import android.support.v4.content.ContextCompat;
import android.support.v4.view.ViewPager;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;

public class SliderActivity extends AppCompatActivity implements View.OnClickListener{

    private ViewPager mPager;
    private int[] layout = {R.layout.slider_1,R.layout.slider_2,R.layout.slider_3,R.layout.slider_4};
    private MpagerAdapter mpagerAdapter;

    private LinearLayout Dots_Layout;
    private ImageView [] dots;

    private Button BtnSkip,BtnNext;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_slider);
        /*if(new PreferenceManager(this).checkPreference()){
            loadHome();
        }*/

        if(Build.VERSION.SDK_INT>=19){
            getWindow().addFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
        }else{
            getWindow().clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
        }

        mPager = (ViewPager) findViewById(R.id.viewPager);
        mpagerAdapter = new MpagerAdapter(layout,this);
        mPager.setAdapter(mpagerAdapter);

        Dots_Layout = (LinearLayout) findViewById(R.id.dotsLayout);
        BtnNext = (Button) findViewById(R.id.btnNext);
        BtnSkip = (Button) findViewById(R.id.btnSkip);
        BtnNext.setOnClickListener(this);
        BtnSkip.setOnClickListener(this);
        createDots(0);

        mPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener(){
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }

            @Override
            public void onPageSelected(int position) {
                createDots(position);
                    // sudah mencapai slide terakhir dan button next diganti menjadi login
                if(position==layout.length-1){
                    BtnNext.setText("Login");
                    BtnSkip.setVisibility(View.INVISIBLE);
                }else{
                    BtnNext.setText("Next");
                    BtnSkip.setVisibility(View.VISIBLE);
                }

            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });

    }
    private void createDots(int current_position){
        if(Dots_Layout!=null)
            Dots_Layout.removeAllViews();

        dots = new ImageView[layout.length];

        for(int i = 0; i<layout.length ;i++){
            dots[i] = new ImageView(this);
            if(i==current_position){
                dots[i].setImageDrawable(ContextCompat.getDrawable(this,R.drawable.active_dots));
            }else {
                dots[i].setImageDrawable(ContextCompat.getDrawable(this,R.drawable.inactive_dots));
            }

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT);
            params.setMargins(4,0,4,0);

            Dots_Layout.addView(dots[i],params);
        }
    }

    @Override
    public void onClick(View view) {

        switch (view.getId()){
            case R.id.btnNext:
                loadNextDisplay();
                break;
            case R.id.btnSkip:
                loadHome();
                new PreferenceManager(this).writePreference();
                break;
        }

    }
    private  void loadHome(){
        startActivity(new Intent(this,LoginActivity.class));
        finish();
    }

    private void loadNextDisplay(){
        int next_slide = mPager.getCurrentItem()+1;

        if(next_slide<layout.length){
            mPager.setCurrentItem(next_slide);
        }else{
            loadHome();
            new PreferenceManager(this).writePreference();
        }
    }

}
