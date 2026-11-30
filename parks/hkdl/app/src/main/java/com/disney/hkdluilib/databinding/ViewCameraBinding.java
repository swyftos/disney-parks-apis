package com.disney.hkdluilib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.hkdluilib.R;
import com.disney.hkdluilib.view.scanner.CameraCaptureAreaView;
import com.disney.wdpro.support.views.HyperionButton;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class ViewCameraBinding implements a {
    public final CameraCaptureAreaView cameraCaptureAreaView;
    public final ConstraintLayout container;
    public final TextView disabledLabel;
    public final View overlay;
    public final HyperionButton permissionDeniedButton;
    public final LinearLayout permissionDeniedContainer;
    public final TextView permissionDeniedLabel;
    public final PreviewView preview;
    private final ConstraintLayout rootView;
    public final TextView scanHints;
    public final TextView scanPrompt;

    private ViewCameraBinding(ConstraintLayout constraintLayout, CameraCaptureAreaView cameraCaptureAreaView, ConstraintLayout constraintLayout2, TextView textView, View view, HyperionButton hyperionButton, LinearLayout linearLayout, TextView textView2, PreviewView previewView, TextView textView3, TextView textView4) {
        this.rootView = constraintLayout;
        this.cameraCaptureAreaView = cameraCaptureAreaView;
        this.container = constraintLayout2;
        this.disabledLabel = textView;
        this.overlay = view;
        this.permissionDeniedButton = hyperionButton;
        this.permissionDeniedContainer = linearLayout;
        this.permissionDeniedLabel = textView2;
        this.preview = previewView;
        this.scanHints = textView3;
        this.scanPrompt = textView4;
    }

    public static ViewCameraBinding bind(View view) {
        View viewA;
        HyperionButton hyperionButtonA;
        PreviewView previewViewA;
        int i = R.id.cameraCaptureAreaView;
        CameraCaptureAreaView cameraCaptureAreaView = (CameraCaptureAreaView) b.a(view, i);
        if (cameraCaptureAreaView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.disabledLabel;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null && (viewA = b.a(view, (i = R.id.overlay))) != null && (hyperionButtonA = b.a(view, (i = R.id.permissionDeniedButton))) != null) {
                i = R.id.permissionDeniedContainer;
                LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                if (linearLayout != null) {
                    i = R.id.permissionDeniedLabel;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null && (previewViewA = b.a(view, (i = R.id.preview))) != null) {
                        i = R.id.scanHints;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null) {
                            i = R.id.scanPrompt;
                            TextView textView4 = (TextView) b.a(view, i);
                            if (textView4 != null) {
                                return new ViewCameraBinding(constraintLayout, cameraCaptureAreaView, constraintLayout, textView, viewA, hyperionButtonA, linearLayout, textView2, previewViewA, textView3, textView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewCameraBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewCameraBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_camera, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
