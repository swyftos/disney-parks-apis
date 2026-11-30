package com.disney.wdpro.virtualqueue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.virtualqueue.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class VqCommonSelectAllBinding implements a {
    public final CheckBox checkBox;
    private final LinearLayout rootView;
    public final LinearLayout selectAllItem;
    public final TextView textView;
    public final View topLine;

    private VqCommonSelectAllBinding(LinearLayout linearLayout, CheckBox checkBox, LinearLayout linearLayout2, TextView textView, View view) {
        this.rootView = linearLayout;
        this.checkBox = checkBox;
        this.selectAllItem = linearLayout2;
        this.textView = textView;
        this.topLine = view;
    }

    public static VqCommonSelectAllBinding bind(View view) {
        View viewA;
        int i = R.id.checkBox;
        CheckBox checkBox = (CheckBox) b.a(view, i);
        if (checkBox != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            i = R.id.textView;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null && (viewA = b.a(view, (i = R.id.topLine))) != null) {
                return new VqCommonSelectAllBinding(linearLayout, checkBox, linearLayout, textView, viewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static VqCommonSelectAllBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static VqCommonSelectAllBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.vq_common_select_all, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
