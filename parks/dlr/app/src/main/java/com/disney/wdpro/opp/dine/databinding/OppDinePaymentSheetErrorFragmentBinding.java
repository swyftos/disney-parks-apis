package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDinePaymentSheetErrorFragmentBinding implements a {
    public final RecyclerView paymentSheetErrorRecyclerView;
    private final FrameLayout rootView;

    private OppDinePaymentSheetErrorFragmentBinding(FrameLayout frameLayout, RecyclerView recyclerView) {
        this.rootView = frameLayout;
        this.paymentSheetErrorRecyclerView = recyclerView;
    }

    public static OppDinePaymentSheetErrorFragmentBinding bind(View view) {
        int i = R.id.payment_sheet_error_recycler_view;
        RecyclerView recyclerViewA = b.a(view, i);
        if (recyclerViewA != null) {
            return new OppDinePaymentSheetErrorFragmentBinding((FrameLayout) view, recyclerViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDinePaymentSheetErrorFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDinePaymentSheetErrorFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_payment_sheet_error_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
