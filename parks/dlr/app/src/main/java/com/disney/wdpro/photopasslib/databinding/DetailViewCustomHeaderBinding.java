package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.Toolbar;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.support.views.GlueTextView;
import com.google.android.material.appbar.AppBarLayout;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class DetailViewCustomHeaderBinding implements a {
    public final AppBarLayout detailViewCustomBarHeader;
    public final LinearLayout detailViewCustomHeader;
    public final RelativeLayout detailViewCustomHeaderContent;
    public final GlueTextView detailViewCustomHeaderTitle;
    public final Toolbar detailViewCustomToolbar;
    public final ImageView iconCustomHeaderClose;
    private final RelativeLayout rootView;

    private DetailViewCustomHeaderBinding(RelativeLayout relativeLayout, AppBarLayout appBarLayout, LinearLayout linearLayout, RelativeLayout relativeLayout2, GlueTextView glueTextView, Toolbar toolbar, ImageView imageView) {
        this.rootView = relativeLayout;
        this.detailViewCustomBarHeader = appBarLayout;
        this.detailViewCustomHeader = linearLayout;
        this.detailViewCustomHeaderContent = relativeLayout2;
        this.detailViewCustomHeaderTitle = glueTextView;
        this.detailViewCustomToolbar = toolbar;
        this.iconCustomHeaderClose = imageView;
    }

    public static DetailViewCustomHeaderBinding bind(View view) {
        Toolbar toolbarA;
        int i = R.id.detail_view_custom_bar_header;
        AppBarLayout appBarLayoutA = b.a(view, i);
        if (appBarLayoutA != null) {
            i = R.id.detail_view_custom_header;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                i = R.id.detail_view_custom_header_title;
                GlueTextView glueTextViewA = b.a(view, i);
                if (glueTextViewA != null && (toolbarA = b.a(view, (i = R.id.detail_view_custom_toolbar))) != null) {
                    i = R.id.icon_custom_header_close;
                    ImageView imageView = (ImageView) b.a(view, i);
                    if (imageView != null) {
                        return new DetailViewCustomHeaderBinding(relativeLayout, appBarLayoutA, linearLayout, relativeLayout, glueTextViewA, toolbarA, imageView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DetailViewCustomHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DetailViewCustomHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.detail_view_custom_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
