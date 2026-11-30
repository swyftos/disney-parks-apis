package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import com.disney.wdpro.photopasslib.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class MmPurchaseNewViewBinding implements a {
    public final Button entitlementBtnBuyNew;
    public final LinearLayout entitlementPurchaseNewContainer;
    private final LinearLayout rootView;

    private MmPurchaseNewViewBinding(LinearLayout linearLayout, Button button, LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.entitlementBtnBuyNew = button;
        this.entitlementPurchaseNewContainer = linearLayout2;
    }

    public static MmPurchaseNewViewBinding bind(View view) {
        int i = R.id.entitlement_btn_buy_new;
        Button button = (Button) b.a(view, i);
        if (button == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        LinearLayout linearLayout = (LinearLayout) view;
        return new MmPurchaseNewViewBinding(linearLayout, button, linearLayout);
    }

    public static MmPurchaseNewViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MmPurchaseNewViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mm_purchase_new_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
