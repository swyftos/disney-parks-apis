package com.disney.wdpro.support.input;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class AccessibilityArrayAdapter<T> extends ArrayAdapter<T> {
    private String[] accesibility;

    public AccessibilityArrayAdapter(Context context, int resource, T[] objects, String[] accesibility) {
        super(context, resource, objects);
        this.accesibility = accesibility;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        View view = super.getView(position, convertView, parent);
        String[] strArr = this.accesibility;
        if (strArr != null && position < strArr.length) {
            view.setContentDescription(strArr[position]);
        }
        return view;
    }
}
