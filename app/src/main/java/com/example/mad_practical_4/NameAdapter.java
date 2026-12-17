package com.example.mad_practical_4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

public class NameAdapter extends ArrayAdapter<String> {

    public NameAdapter(Context context, String name[]) {
        super(context, R.layout.name_item, name);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.name_item, parent, false);
        }

        TextView txtname = convertView.findViewById(R.id.txtname);

        txtname.setText(getItem(position));

        return convertView;
    }
}