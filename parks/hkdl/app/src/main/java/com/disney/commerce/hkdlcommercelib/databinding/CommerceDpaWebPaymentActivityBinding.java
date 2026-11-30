package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceDpaWebPaymentActivityBinding implements a {
    private final LinearLayout rootView;
    public final HKDLToolbar toolbar;
    public final FrameLayout webContainer;

    private CommerceDpaWebPaymentActivityBinding(LinearLayout linearLayout, HKDLToolbar hKDLToolbar, FrameLayout frameLayout) {
        this.rootView = linearLayout;
        this.toolbar = hKDLToolbar;
        this.webContainer = frameLayout;
    }

    public static CommerceDpaWebPaymentActivityBinding bind(View view) {
        int i = R.id.toolbar;
        HKDLToolbar hKDLToolbar = (HKDLToolbar) b.a(view, i);
        if (hKDLToolbar != null) {
            i = R.id.webContainer;
            FrameLayout frameLayout = (FrameLayout) b.a(view, i);
            if (frameLayout != null) {
                return new CommerceDpaWebPaymentActivityBinding((LinearLayout) view, hKDLToolbar, frameLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceDpaWebPaymentActivityBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceDpaWebPaymentActivityBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_dpa_web_payment_activity, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
