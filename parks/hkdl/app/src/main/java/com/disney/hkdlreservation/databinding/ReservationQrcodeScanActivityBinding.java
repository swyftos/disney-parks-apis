package com.disney.hkdlreservation.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.hkdlreservation.R;
import com.disney.hkdlreservation.camera.view.QRCodeScanOverlay;
import com.google.android.material.appbar.AppBarLayout;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class ReservationQrcodeScanActivityBinding implements a {
    public final TextView EnterManualButton;
    public final TextView QRScanHintText;
    public final PreviewView activityMainPreviewView;
    public final AppBarLayout headerContainer;
    public final QRCodeScanOverlay qrcodeScannerOverlay;
    public final ImageView qrcodeToolbarClose;
    public final TextView qrcodeToolbarTitle;
    public final Toolbar qrscanToolbar;
    private final ConstraintLayout rootView;
    public final FrameLayout tabContainer;

    private ReservationQrcodeScanActivityBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2, PreviewView previewView, AppBarLayout appBarLayout, QRCodeScanOverlay qRCodeScanOverlay, ImageView imageView, TextView textView3, Toolbar toolbar, FrameLayout frameLayout) {
        this.rootView = constraintLayout;
        this.EnterManualButton = textView;
        this.QRScanHintText = textView2;
        this.activityMainPreviewView = previewView;
        this.headerContainer = appBarLayout;
        this.qrcodeScannerOverlay = qRCodeScanOverlay;
        this.qrcodeToolbarClose = imageView;
        this.qrcodeToolbarTitle = textView3;
        this.qrscanToolbar = toolbar;
        this.tabContainer = frameLayout;
    }

    public static ReservationQrcodeScanActivityBinding bind(View view) {
        PreviewView previewViewA;
        AppBarLayout appBarLayoutA;
        Toolbar toolbarA;
        int i = R.id.EnterManualButton;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.QRScanHintText;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null && (previewViewA = b.a(view, (i = R.id.activity_main_previewView))) != null && (appBarLayoutA = b.a(view, (i = R.id.header_container))) != null) {
                i = R.id.qrcode_scanner_overlay;
                QRCodeScanOverlay qRCodeScanOverlay = (QRCodeScanOverlay) b.a(view, i);
                if (qRCodeScanOverlay != null) {
                    i = R.id.qrcode_toolbar_close;
                    ImageView imageView = (ImageView) b.a(view, i);
                    if (imageView != null) {
                        i = R.id.qrcode_toolbar_title;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null && (toolbarA = b.a(view, (i = R.id.qrscan_toolbar))) != null) {
                            i = R.id.tabContainer;
                            FrameLayout frameLayout = (FrameLayout) b.a(view, i);
                            if (frameLayout != null) {
                                return new ReservationQrcodeScanActivityBinding((ConstraintLayout) view, textView, textView2, previewViewA, appBarLayoutA, qRCodeScanOverlay, imageView, textView3, toolbarA, frameLayout);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ReservationQrcodeScanActivityBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ReservationQrcodeScanActivityBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.reservation_qrcode_scan_activity, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
