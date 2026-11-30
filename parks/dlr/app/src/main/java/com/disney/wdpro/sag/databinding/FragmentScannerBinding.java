package com.disney.wdpro.sag.databinding;

import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.sag.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class FragmentScannerBinding implements a {
    public final ComposeView bagButtonIconCompose;
    public final TextView closeButton;
    public final ImageButton flashButton;
    public final LinearLayout linearManualEnterCode;
    public final SurfaceView previewView;
    private final ConstraintLayout rootView;
    public final TextView scannerTitle;
    public final TextView textManualEnterCode;

    private FragmentScannerBinding(ConstraintLayout constraintLayout, ComposeView composeView, TextView textView, ImageButton imageButton, LinearLayout linearLayout, SurfaceView surfaceView, TextView textView2, TextView textView3) {
        this.rootView = constraintLayout;
        this.bagButtonIconCompose = composeView;
        this.closeButton = textView;
        this.flashButton = imageButton;
        this.linearManualEnterCode = linearLayout;
        this.previewView = surfaceView;
        this.scannerTitle = textView2;
        this.textManualEnterCode = textView3;
    }

    public static FragmentScannerBinding bind(View view) {
        int i = R.id.bagButtonIconCompose;
        ComposeView composeViewA = b.a(view, i);
        if (composeViewA != null) {
            i = R.id.closeButton;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.flashButton;
                ImageButton imageButton = (ImageButton) b.a(view, i);
                if (imageButton != null) {
                    i = R.id.linearManualEnterCode;
                    LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                    if (linearLayout != null) {
                        i = R.id.previewView;
                        SurfaceView surfaceView = (SurfaceView) b.a(view, i);
                        if (surfaceView != null) {
                            i = R.id.scannerTitle;
                            TextView textView2 = (TextView) b.a(view, i);
                            if (textView2 != null) {
                                i = R.id.textManualEnterCode;
                                TextView textView3 = (TextView) b.a(view, i);
                                if (textView3 != null) {
                                    return new FragmentScannerBinding((ConstraintLayout) view, composeViewA, textView, imageButton, linearLayout, surfaceView, textView2, textView3);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentScannerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentScannerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_scanner, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
