package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextView;
import com.disney.wdpro.qr_core.scan.ui.QrCodeScannerView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FragmentAddFriendByQrCodeScannerSectionBinding implements a {
    public final LinearLayout manualQrCodeBtn;
    public final GlueTextView qrCodeScanAcceptanceMsg;
    public final GlueTextView qrCodeScanMsg;
    public final QrCodeScannerView qrCodeScanner;
    public final ScrollView qrScrollView;
    private final ConstraintLayout rootView;
    public final ConstraintLayout scanQrCodeSection;

    private FragmentAddFriendByQrCodeScannerSectionBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, GlueTextView glueTextView, GlueTextView glueTextView2, QrCodeScannerView qrCodeScannerView, ScrollView scrollView, ConstraintLayout constraintLayout2) {
        this.rootView = constraintLayout;
        this.manualQrCodeBtn = linearLayout;
        this.qrCodeScanAcceptanceMsg = glueTextView;
        this.qrCodeScanMsg = glueTextView2;
        this.qrCodeScanner = qrCodeScannerView;
        this.qrScrollView = scrollView;
        this.scanQrCodeSection = constraintLayout2;
    }

    public static FragmentAddFriendByQrCodeScannerSectionBinding bind(View view) {
        QrCodeScannerView qrCodeScannerViewA;
        int i = R.id.manual_qr_code_btn;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null) {
            i = R.id.qr_code_scan_acceptance_msg;
            GlueTextView glueTextView = (GlueTextView) b.a(view, i);
            if (glueTextView != null) {
                i = R.id.qr_code_scan_msg;
                GlueTextView glueTextView2 = (GlueTextView) b.a(view, i);
                if (glueTextView2 != null && (qrCodeScannerViewA = b.a(view, (i = R.id.qr_code_scanner))) != null) {
                    i = R.id.qr_scroll_view;
                    ScrollView scrollView = (ScrollView) b.a(view, i);
                    if (scrollView != null) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) view;
                        return new FragmentAddFriendByQrCodeScannerSectionBinding(constraintLayout, linearLayout, glueTextView, glueTextView2, qrCodeScannerViewA, scrollView, constraintLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentAddFriendByQrCodeScannerSectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentAddFriendByQrCodeScannerSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_add_friend_by_qr_code_scanner_section, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
