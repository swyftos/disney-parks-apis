package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.dine.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiBinderDiningPartyHeaderBinding implements a {
    public final TextView diningPartyHeader;
    public final ImageView diningPartyShadow;
    public final TextView diningPartySubHeader;
    public final LinearLayout headerContainer;
    private final LinearLayout rootView;

    private DineUiBinderDiningPartyHeaderBinding(LinearLayout linearLayout, TextView textView, ImageView imageView, TextView textView2, LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.diningPartyHeader = textView;
        this.diningPartyShadow = imageView;
        this.diningPartySubHeader = textView2;
        this.headerContainer = linearLayout2;
    }

    public static DineUiBinderDiningPartyHeaderBinding bind(View view) {
        int i = R.id.diningPartyHeader;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.diningPartyShadow;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.diningPartySubHeader;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.header_container;
                    LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                    if (linearLayout != null) {
                        return new DineUiBinderDiningPartyHeaderBinding((LinearLayout) view, textView, imageView, textView2, linearLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiBinderDiningPartyHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiBinderDiningPartyHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_binder_dining_party_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
