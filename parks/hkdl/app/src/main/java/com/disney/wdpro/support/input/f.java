package com.disney.wdpro.support.input;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class f<T> extends ArrayAdapter<T> {
    private String[] accesibility;

    public f(Context context, int i, T[] tArr, String[] strArr) {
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
