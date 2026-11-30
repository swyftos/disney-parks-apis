package com.disney.wdpro.virtualqueue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.virtualqueue.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class VqCreatePartyYourPartyHeaderBinding implements a {
    public final ImageView bottomShadow;
    private final LinearLayout rootView;
    public final LinearLayout sectionHeader;
    public final TextView titleCountText;
    public final TextView titleText;
    public final View topLine;

    private VqCreatePartyYourPartyHeaderBinding(LinearLayout linearLayout, ImageView imageView, LinearLayout linearLayout2, TextView textView, TextView textView2, View view) {
        this.rootView = linearLayout;
        this.bottomShadow = imageView;
        this.sectionHeader = linearLayout2;
        this.titleCountText = textView;
        this.titleText = textView2;
        this.topLine = view;
    }

    public static VqCreatePartyYourPartyHeaderBinding bind(View view) {
        View viewA;
        int i = R.id.bottomShadow;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            i = R.id.titleCountText;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.titleText;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null && (viewA = b.a(view, (i = R.id.topLine))) != null) {
                    return new VqCreatePartyYourPartyHeaderBinding(linearLayout, imageView, linearLayout, textView, textView2, viewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static VqCreatePartyYourPartyHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static VqCreatePartyYourPartyHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.vq_create_party_your_party_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
