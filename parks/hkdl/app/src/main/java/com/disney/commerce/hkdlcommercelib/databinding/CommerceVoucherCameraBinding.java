package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.features.voucher.camera.ScanAreaView;
import com.disney.wdpro.support.views.HyperionButton;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceVoucherCameraBinding implements a {
    public final TextView exceedLimit;
    public final View overlay;
    public final HyperionButton permissionDeniedButton;
    public final LinearLayout permissionDeniedContainer;
    public final TextView permissionDeniedLabel;
    public final PreviewView preview;
    private final ConstraintLayout rootView;
    public final ScanAreaView scanArea;
    public final TextView scanHints;
    public final TextView scanPrompt;

    private CommerceVoucherCameraBinding(ConstraintLayout constraintLayout, TextView textView, View view, HyperionButton hyperionButton, LinearLayout linearLayout, TextView textView2, PreviewView previewView, ScanAreaView scanAreaView, TextView textView3, TextView textView4) {
        this.rootView = constraintLayout;
        this.exceedLimit = textView;
        this.overlay = view;
        this.permissionDeniedButton = hyperionButton;
        this.permissionDeniedContainer = linearLayout;
        this.permissionDeniedLabel = textView2;
        this.preview = previewView;
        this.scanArea = scanAreaView;
        this.scanHints = textView3;
        this.scanPrompt = textView4;
    }

    public static CommerceVoucherCameraBinding bind(View view) {
        View viewA;
        HyperionButton hyperionButtonA;
        PreviewView previewViewA;
        int i = R.id.exceedLimit;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null && (viewA = b.a(view, (i = R.id.overlay))) != null && (hyperionButtonA = b.a(view, (i = R.id.permissionDeniedButton))) != null) {
            i = R.id.permissionDeniedContainer;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null) {
                i = R.id.permissionDeniedLabel;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null && (previewViewA = b.a(view, (i = R.id.preview))) != null) {
                    i = R.id.scanArea;
                    ScanAreaView scanAreaView = (ScanAreaView) b.a(view, i);
                    if (scanAreaView != null) {
                        i = R.id.scanHints;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null) {
                            i = R.id.scanPrompt;
                            TextView textView4 = (TextView) b.a(view, i);
                            if (textView4 != null) {
                                return new CommerceVoucherCameraBinding((ConstraintLayout) view, textView, viewA, hyperionButtonA, linearLayout, textView2, previewViewA, scanAreaView, textView3, textView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceVoucherCameraBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceVoucherCameraBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_voucher_camera, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
