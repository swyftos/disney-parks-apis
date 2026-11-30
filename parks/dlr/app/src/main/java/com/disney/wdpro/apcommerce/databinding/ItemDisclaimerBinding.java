package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.apcommerce.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ItemDisclaimerBinding implements a {
    public final TextView disclaimer;
    public final View headerTopLine;
    private final LinearLayout rootView;

    private ItemDisclaimerBinding(LinearLayout linearLayout, TextView textView, View view) {
        this.rootView = linearLayout;
        this.disclaimer = textView;
        this.headerTopLine = view;
    }

    public static ItemDisclaimerBinding bind(View view) {
        View viewA;
        int i = R.id.disclaimer;
        TextView textView = (TextView) b.a(view, i);
        if (textView == null || (viewA = b.a(view, (i = R.id.header_top_line))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new ItemDisclaimerBinding((LinearLayout) view, textView, viewA);
    }

    public static ItemDisclaimerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemDisclaimerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_disclaimer, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
