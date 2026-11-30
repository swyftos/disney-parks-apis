package com.disney.hkdlreservation.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.disney.hkdlreservation.R;
import com.disney.wdpro.support.widget.Loader;
import com.google.android.material.appbar.AppBarLayout;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class ReservationHybridActivityBinding implements a {
    public final AppBarLayout headerContainer;
    public final LinearLayout mainView;
    public final Loader nativeLoader;
    private final LinearLayout rootView;
    public final FrameLayout tabContainer;
    public final Toolbar toolbar;
    public final ImageView toolbarClose;
    public final TextView toolbarTitle;

    private ReservationHybridActivityBinding(LinearLayout linearLayout, AppBarLayout appBarLayout, LinearLayout linearLayout2, Loader loader, FrameLayout frameLayout, Toolbar toolbar, ImageView imageView, TextView textView) {
        this.rootView = linearLayout;
        this.headerContainer = appBarLayout;
        this.mainView = linearLayout2;
        this.nativeLoader = loader;
        this.tabContainer = frameLayout;
        this.toolbar = toolbar;
        this.toolbarClose = imageView;
        this.toolbarTitle = textView;
    }

    public static ReservationHybridActivityBinding bind(View view) {
        Toolbar toolbarA;
        int i = R.id.header_container;
        AppBarLayout appBarLayoutA = b.a(view, i);
        if (appBarLayoutA != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            i = R.id.native_loader;
            Loader loaderA = b.a(view, i);
            if (loaderA != null) {
                i = R.id.tabContainer;
                FrameLayout frameLayout = (FrameLayout) b.a(view, i);
                if (frameLayout != null && (toolbarA = b.a(view, (i = R.id.toolbar))) != null) {
                    i = R.id.toolbar_close;
                    ImageView imageView = (ImageView) b.a(view, i);
                    if (imageView != null) {
                        i = R.id.toolbar_title;
                        TextView textView = (TextView) b.a(view, i);
                        if (textView != null) {
                            return new ReservationHybridActivityBinding(linearLayout, appBarLayoutA, linearLayout, loaderA, frameLayout, toolbarA, imageView, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ReservationHybridActivityBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ReservationHybridActivityBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.reservation_hybrid_activity, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
