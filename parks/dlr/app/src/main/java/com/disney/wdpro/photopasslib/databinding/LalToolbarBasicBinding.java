package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.disney.wdpro.photopasslib.R;
import com.google.android.material.appbar.AppBarLayout;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class LalToolbarBasicBinding implements a {
    public final Toolbar basicToolbar;
    private final AppBarLayout rootView;
    public final AppBarLayout toolbarFragment;
    public final TextView toolbarTitle;

    private LalToolbarBasicBinding(AppBarLayout appBarLayout, Toolbar toolbar, AppBarLayout appBarLayout2, TextView textView) {
        this.rootView = appBarLayout;
        this.basicToolbar = toolbar;
        this.toolbarFragment = appBarLayout2;
        this.toolbarTitle = textView;
    }

    public static LalToolbarBasicBinding bind(View view) {
        int i = R.id.basic_toolbar;
        Toolbar toolbarA = b.a(view, i);
        if (toolbarA != null) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            int i2 = R.id.toolbar_title;
            TextView textView = (TextView) b.a(view, i2);
            if (textView != null) {
                return new LalToolbarBasicBinding(appBarLayout, toolbarA, appBarLayout, textView);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static LalToolbarBasicBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LalToolbarBasicBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.lal_toolbar_basic, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public AppBarLayout getRoot() {
        return this.rootView;
    }
}
