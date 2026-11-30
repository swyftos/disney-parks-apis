package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.support.views.HyperionButton;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiSpecialRequestsCtaRecyclerItemBinding implements a {
    public final HyperionButton btnAddSpecialRequest;
    private final LinearLayout rootView;

    private DineUiSpecialRequestsCtaRecyclerItemBinding(LinearLayout linearLayout, HyperionButton hyperionButton) {
        this.rootView = linearLayout;
        this.btnAddSpecialRequest = hyperionButton;
    }

    public static DineUiSpecialRequestsCtaRecyclerItemBinding bind(View view) {
        int i = R.id.btn_add_special_request;
        HyperionButton hyperionButtonA = b.a(view, i);
        if (hyperionButtonA != null) {
            return new DineUiSpecialRequestsCtaRecyclerItemBinding((LinearLayout) view, hyperionButtonA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiSpecialRequestsCtaRecyclerItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiSpecialRequestsCtaRecyclerItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_special_requests_cta_recycler_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
