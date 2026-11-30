package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.photopasslib.R;
import com.google.android.material.appbar.AppBarLayout;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ArPlusHeaderBinding implements a {
    public final AppBarLayout ablToolbarContainer;
    public final ImageView arPlusHeaderBackButton;
    public final RelativeLayout arPlusHeaderContainer;
    public final TextView arPlusHeaderTitle;
    private final RelativeLayout rootView;

    private ArPlusHeaderBinding(RelativeLayout relativeLayout, AppBarLayout appBarLayout, ImageView imageView, RelativeLayout relativeLayout2, TextView textView) {
        this.rootView = relativeLayout;
        this.ablToolbarContainer = appBarLayout;
        this.arPlusHeaderBackButton = imageView;
        this.arPlusHeaderContainer = relativeLayout2;
        this.arPlusHeaderTitle = textView;
    }

    public static ArPlusHeaderBinding bind(View view) {
        int i = R.id.abl_toolbar_container;
        AppBarLayout appBarLayoutA = b.a(view, i);
        if (appBarLayoutA != null) {
            i = R.id.ar_plus_header_back_button;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                i = R.id.ar_plus_header_title;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    return new ArPlusHeaderBinding(relativeLayout, appBarLayoutA, imageView, relativeLayout, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ArPlusHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ArPlusHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ar_plus_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
