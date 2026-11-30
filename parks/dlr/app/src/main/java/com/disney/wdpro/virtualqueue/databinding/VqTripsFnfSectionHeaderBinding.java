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
public final class VqTripsFnfSectionHeaderBinding implements a {
    public final ImageView bottomShadow;
    public final TextView chevron;
    private final LinearLayout rootView;
    public final LinearLayout sectionHeader;
    public final TextView titleText;
    public final View topLine;

    private VqTripsFnfSectionHeaderBinding(LinearLayout linearLayout, ImageView imageView, TextView textView, LinearLayout linearLayout2, TextView textView2, View view) {
        this.rootView = linearLayout;
        this.bottomShadow = imageView;
        this.chevron = textView;
        this.sectionHeader = linearLayout2;
        this.titleText = textView2;
        this.topLine = view;
    }

    public static VqTripsFnfSectionHeaderBinding bind(View view) {
        View viewA;
        int i = R.id.bottomShadow;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R.id.chevron;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                i = R.id.titleText;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null && (viewA = b.a(view, (i = R.id.topLine))) != null) {
                    return new VqTripsFnfSectionHeaderBinding(linearLayout, imageView, textView, linearLayout, textView2, viewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static VqTripsFnfSectionHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static VqTripsFnfSectionHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.vq_trips_fnf_section_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
