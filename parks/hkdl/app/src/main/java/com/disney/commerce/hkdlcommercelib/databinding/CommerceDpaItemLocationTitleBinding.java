package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.commerce.hkdlcommercelib.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceDpaItemLocationTitleBinding implements a {
    private final LinearLayout rootView;
    public final TextView tvContent;
    public final View vSeparatorTop;

    private CommerceDpaItemLocationTitleBinding(LinearLayout linearLayout, TextView textView, View view) {
        this.rootView = linearLayout;
        this.tvContent = textView;
        this.vSeparatorTop = view;
    }

    public static CommerceDpaItemLocationTitleBinding bind(View view) {
        View viewA;
        int i = R.id.tvContent;
        TextView textView = (TextView) b.a(view, i);
        if (textView == null || (viewA = b.a(view, (i = R.id.vSeparatorTop))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new CommerceDpaItemLocationTitleBinding((LinearLayout) view, textView, viewA);
    }

    public static CommerceDpaItemLocationTitleBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceDpaItemLocationTitleBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_dpa_item_location_title, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
