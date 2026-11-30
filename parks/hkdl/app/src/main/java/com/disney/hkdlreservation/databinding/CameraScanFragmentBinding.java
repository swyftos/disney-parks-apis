package com.disney.hkdlreservation.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.hkdlreservation.R;
import com.google.android.material.appbar.AppBarLayout;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class CameraScanFragmentBinding implements a {
    public final AppBarLayout cameraActivityHeaderContainer;
    public final Toolbar cameraActivityToolbar;
    public final ImageView cameraToolbarClose;
    public final TextView cameraToolbarTitle;
    private final ConstraintLayout rootView;
    public final ImageView scannedSnapshot;
    public final LinearLayout scannerFragmentContainer;
    public final FrameLayout scannerFrameLayout;
    public final TextView scannerHintText;

    private CameraScanFragmentBinding(ConstraintLayout constraintLayout, AppBarLayout appBarLayout, Toolbar toolbar, ImageView imageView, TextView textView, ImageView imageView2, LinearLayout linearLayout, FrameLayout frameLayout, TextView textView2) {
        this.rootView = constraintLayout;
        this.cameraActivityHeaderContainer = appBarLayout;
        this.cameraActivityToolbar = toolbar;
        this.cameraToolbarClose = imageView;
        this.cameraToolbarTitle = textView;
        this.scannedSnapshot = imageView2;
        this.scannerFragmentContainer = linearLayout;
        this.scannerFrameLayout = frameLayout;
        this.scannerHintText = textView2;
    }

    public static CameraScanFragmentBinding bind(View view) {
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
                    i = R.id.scannedSnapshot;
                    ImageView imageView2 = (ImageView) b.a(view, i);
                    if (imageView2 != null) {
                        i = R.id.scannerFragmentContainer;
                        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                        if (linearLayout != null) {
                            i = R.id.scanner_frame_layout;
                            FrameLayout frameLayout = (FrameLayout) b.a(view, i);
                            if (frameLayout != null) {
                                i = R.id.scannerHintText;
                                TextView textView2 = (TextView) b.a(view, i);
                                if (textView2 != null) {
                                    return new CameraScanFragmentBinding((ConstraintLayout) view, appBarLayoutA, toolbarA, imageView, textView, imageView2, linearLayout, frameLayout, textView2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CameraScanFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CameraScanFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.camera_scan_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
