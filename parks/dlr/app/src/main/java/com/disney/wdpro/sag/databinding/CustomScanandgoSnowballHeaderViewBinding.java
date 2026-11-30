package com.disney.wdpro.sag.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.disney.wdpro.sag.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class CustomScanandgoSnowballHeaderViewBinding implements a {
    private final LinearLayout rootView;
    public final View snowballHeaderHr;
    public final TextView snowballHeaderScreenName;
    public final TextView snowballHeaderTextButton;
    public final Toolbar snowballToolbar;

    private CustomScanandgoSnowballHeaderViewBinding(LinearLayout linearLayout, View view, TextView textView, TextView textView2, Toolbar toolbar) {
        this.rootView = linearLayout;
        this.snowballHeaderHr = view;
        this.snowballHeaderScreenName = textView;
        this.snowballHeaderTextButton = textView2;
        this.snowballToolbar = toolbar;
    }

    public static CustomScanandgoSnowballHeaderViewBinding bind(View view) {
        Toolbar toolbarA;
        int i = R.id.snowball_header_hr;
        View viewA = b.a(view, i);
        if (viewA != null) {
            i = R.id.snowballHeaderScreenName;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.snowballHeaderTextButton;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null && (toolbarA = b.a(view, (i = R.id.snowballToolbar))) != null) {
                    return new CustomScanandgoSnowballHeaderViewBinding((LinearLayout) view, viewA, textView, textView2, toolbarA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CustomScanandgoSnowballHeaderViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CustomScanandgoSnowballHeaderViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.custom_scanandgo_snowball_header_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
