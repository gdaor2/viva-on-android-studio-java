package com.example.vivaon;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class CustomBaseAdapter extends BaseAdapter {
Context context;
String listLogo [];
int listImages[];
LayoutInflater inflater;

    public CustomBaseAdapter(Context ctx, String [] list, int [] images){
        this.context=ctx;
        this.listLogo=list;
        this.listImages=images;
        inflater = LayoutInflater.from(ctx);
    }
    @Override
    public int getCount() {
        return listLogo.length;
    }

    @Override
    public Object getItem(int i) {
        return null;
    }

    @Override
    public long getItemId(int i) {
        return 0;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        convertView = inflater.inflate(R.layout.activity_custom_list_view, null);
        TextView txtView = (TextView) convertView.findViewById(R.id.textView);
        ImageView logoImg = (ImageView) convertView.findViewById(R.id.imageIcon);
        txtView.setText(listLogo[position]);
        logoImg.setImageResource(listImages[position]);
        return convertView;
    }
}
