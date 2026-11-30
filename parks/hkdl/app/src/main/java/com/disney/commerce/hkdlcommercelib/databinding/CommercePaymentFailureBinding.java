package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommercePaymentFailureBinding implements a {
    public final CommerceBottomButtonsBinding bottomButtons;
    public final View emptyView;
    private final LinearLayout rootView;
    public final HKDLToolbar toolbar;

    private CommercePaymentFailureBinding(LinearLayout linearLayout, CommerceBottomButtonsBinding commerceBottomButtonsBinding, View view, HKDLToolbar hKDLToolbar) {
        this.rootView = linearLayout;
        this.bottomButtons = commerceBottomButtonsBinding;
        this.emptyView = view;
        this.toolbar = hKDLToolbar;
    }

    public static CommercePaymentFailureBinding bind(View view) {
        int i = R.id.bottomButtons;
        View viewA = b.a(view, i);
        if (viewA != null) {
            CommerceBottomButtonsBinding commerceBottomButtonsBindingBind = CommerceBottomButtonsBinding.bind(viewA);
            int i2 = R.id.emptyView;
            View viewA2 = b.a(view, i2);
            if (viewA2 != null) {
                i2 = R.id.toolbar;
                HKDLToolbar hKDLToolbar = (HKDLToolbar) b.a(view, i2);
                if (hKDLToolbar != null) {
                    return new CommercePaymentFailureBinding((LinearLayout) view, commerceBottomButtonsBindingBind, viewA2, hKDLToolbar);
                }
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommercePaymentFailureBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommercePaymentFailureBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_payment_failure, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
