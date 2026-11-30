package com.disney.hkdlprofile.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.hkdlprofile.R;
import com.disney.wdpro.support.widget.Loader;
import com.google.android.material.appbar.AppBarLayout;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class HkdlProfileWebviewBinding implements a {
    public final AppBarLayout headerContainer;
    public final Loader nativeLoader;
    private final ConstraintLayout rootView;
    public final FrameLayout tabContainer;
    public final Toolbar toolbar;
    public final TextView toolbarTitle;
    public final FrameLayout webMessagingExample;

    private HkdlProfileWebviewBinding(ConstraintLayout constraintLayout, AppBarLayout appBarLayout, Loader loader, FrameLayout frameLayout, Toolbar toolbar, TextView textView, FrameLayout frameLayout2) {
        this.rootView = constraintLayout;
        this.headerContainer = appBarLayout;
        this.nativeLoader = loader;
        this.tabContainer = frameLayout;
        this.toolbar = toolbar;
        this.toolbarTitle = textView;
        this.webMessagingExample = frameLayout2;
    }

    public static HkdlProfileWebviewBinding bind(View view) {
        Loader loaderA;
        Toolbar toolbarA;
        int i = R.id.header_container;
        AppBarLayout appBarLayoutA = b.a(view, i);
        if (appBarLayoutA != null && (loaderA = b.a(view, (i = R.id.native_loader))) != null) {
            i = R.id.tabContainer;
            FrameLayout frameLayout = (FrameLayout) b.a(view, i);
            if (frameLayout != null && (toolbarA = b.a(view, (i = R.id.toolbar))) != null) {
                i = R.id.toolbar_title;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    i = R.id.web_messaging_example;
                    FrameLayout frameLayout2 = (FrameLayout) b.a(view, i);
                    if (frameLayout2 != null) {
                        return new HkdlProfileWebviewBinding((ConstraintLayout) view, appBarLayoutA, loaderA, frameLayout, toolbarA, textView, frameLayout2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static HkdlProfileWebviewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static HkdlProfileWebviewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.hkdl_profile_webview, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
