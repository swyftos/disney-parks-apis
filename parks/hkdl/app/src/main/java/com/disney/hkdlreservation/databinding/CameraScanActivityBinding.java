package com.disney.hkdlreservation.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.disney.hkdlreservation.R;
import com.google.android.material.appbar.AppBarLayout;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class CameraScanActivityBinding implements a {
    public final AppBarLayout cameraActivityHeaderContainer;
    public final Toolbar cameraActivityToolbar;
    public final ImageView cameraToolbarClose;
    public final TextView cameraToolbarTitle;
    private final LinearLayout rootView;

    private CameraScanActivityBinding(LinearLayout linearLayout, AppBarLayout appBarLayout, Toolbar toolbar, ImageView imageView, TextView textView) {
        this.rootView = linearLayout;
        this.cameraActivityHeaderContainer = appBarLayout;
        this.cameraActivityToolbar = toolbar;
        this.cameraToolbarClose = imageView;
        this.cameraToolbarTitle = textView;
    }

    public static CameraScanActivityBinding bind(View view) {
        Toolbar toolbarA;
        int i = R.id.camera_activity_header_container;
        AppBarLayout appBarLayoutA = b.a(view, i);
        if (appBarLayoutA != null && (toolbarA = b.a(view, (i = R.id.camera_activity_toolbar))) != null) {
            i = R.id.camera_toolbar_close;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.camera_toolbar_title;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    return new CameraScanActivityBinding((LinearLayout) view, appBarLayoutA, toolbarA, imageView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CameraScanActivityBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CameraScanActivityBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.camera_scan_activity, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
