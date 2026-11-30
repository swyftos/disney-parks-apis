package com.disney.wdpro.sag.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.sag.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoDvicBannerBinding implements a {
    public final ConstraintLayout containerView;
    public final TextView dvicDisclaimerCta;
    public final TextView dvicDisclaimerText;
    public final TextView dvicPeptasiaIcon;
    private final ConstraintLayout rootView;

    private ScanAndGoDvicBannerBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = constraintLayout;
        this.containerView = constraintLayout2;
        this.dvicDisclaimerCta = textView;
        this.dvicDisclaimerText = textView2;
        this.dvicPeptasiaIcon = textView3;
    }

    public static ScanAndGoDvicBannerBinding bind(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.dvicDisclaimerCta;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.dvicDisclaimerText;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.dvicPeptasiaIcon;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null) {
                    return new ScanAndGoDvicBannerBinding(constraintLayout, constraintLayout, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ScanAndGoDvicBannerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScanAndGoDvicBannerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.scan_and_go_dvic_banner, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
