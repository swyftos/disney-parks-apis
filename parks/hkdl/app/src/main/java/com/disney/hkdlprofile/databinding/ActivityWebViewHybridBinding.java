package com.disney.hkdlprofile.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.disney.hkdlprofile.R;
import com.disney.wdpro.support.widget.Loader;
import com.google.android.material.appbar.AppBarLayout;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class ActivityWebViewHybridBinding implements a {
    public final AppBarLayout headerContainer;
    public final LinearLayout mainView;
    public final Loader nativeLoader;
    private final LinearLayout rootView;
    public final Toolbar toolbar;
    public final ImageView toolbarClose;
    public final TextView toolbarTitle;
    public final FrameLayout webViewLifeCycleExample;

    private ActivityWebViewHybridBinding(LinearLayout linearLayout, AppBarLayout appBarLayout, LinearLayout linearLayout2, Loader loader, Toolbar toolbar, ImageView imageView, TextView textView, FrameLayout frameLayout) {
        this.rootView = linearLayout;
        this.headerContainer = appBarLayout;
        this.mainView = linearLayout2;
        this.nativeLoader = loader;
        this.toolbar = toolbar;
        this.toolbarClose = imageView;
        this.toolbarTitle = textView;
        this.webViewLifeCycleExample = frameLayout;
    }

    public static ActivityWebViewHybridBinding bind(View view) {
        Toolbar toolbarA;
        int i = R.id.header_container;
        AppBarLayout appBarLayoutA = b.a(view, i);
        if (appBarLayoutA != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            i = R.id.native_loader;
            Loader loaderA = b.a(view, i);
            if (loaderA != null && (toolbarA = b.a(view, (i = R.id.toolbar))) != null) {
                i = R.id.toolbar_close;
                ImageView imageView = (ImageView) b.a(view, i);
                if (imageView != null) {
                    i = R.id.toolbar_title;
                    TextView textView = (TextView) b.a(view, i);
                    if (textView != null) {
                        i = R.id.web_view_life_cycle_example;
                        FrameLayout frameLayout = (FrameLayout) b.a(view, i);
                        if (frameLayout != null) {
                            return new ActivityWebViewHybridBinding(linearLayout, appBarLayoutA, linearLayout, loaderA, toolbarA, imageView, textView, frameLayout);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivityWebViewHybridBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityWebViewHybridBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_web_view_hybrid, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
