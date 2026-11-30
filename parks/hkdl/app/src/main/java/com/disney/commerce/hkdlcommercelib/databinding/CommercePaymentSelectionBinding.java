package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommercePaymentSelectionBinding implements a {
    private final LinearLayout rootView;
    public final RecyclerView rvPaymentList;
    public final HKDLToolbar toolbar;

    private CommercePaymentSelectionBinding(LinearLayout linearLayout, RecyclerView recyclerView, HKDLToolbar hKDLToolbar) {
        this.rootView = linearLayout;
        this.rvPaymentList = recyclerView;
        this.toolbar = hKDLToolbar;
    }

    public static CommercePaymentSelectionBinding bind(View view) {
        int i = R.id.rvPaymentList;
        RecyclerView recyclerViewA = b.a(view, i);
        if (recyclerViewA != null) {
            i = R.id.toolbar;
            HKDLToolbar hKDLToolbar = (HKDLToolbar) b.a(view, i);
            if (hKDLToolbar != null) {
                return new CommercePaymentSelectionBinding((LinearLayout) view, recyclerViewA, hKDLToolbar);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommercePaymentSelectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommercePaymentSelectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_payment_selection, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
