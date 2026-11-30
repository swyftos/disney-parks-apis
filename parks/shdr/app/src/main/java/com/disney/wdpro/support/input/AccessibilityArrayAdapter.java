package com.disney.wdpro.support.input;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class AccessibilityArrayAdapter<T> extends ArrayAdapter<T> {
    private String[] accesibility;

    public AccessibilityArrayAdapter(Context context, int i, T[] tArr, String[] strArr) {
        super(context, i, tArr);
        this.accesibility = strArr;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i, view, viewGroup);
        String[] strArr = this.accesibility;
        if (strArr != null && i < strArr.length) {
            view2.setContentDescription(strArr[i]);
        }
        return view2;
    }
}
