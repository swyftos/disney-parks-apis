package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.support.widget.ExpandableView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiAboutSpecialRequestsRecyclerItemBinding implements a {
    public final ExpandableView devAboutSpecialRequests;
    private final LinearLayout rootView;

    private DineUiAboutSpecialRequestsRecyclerItemBinding(LinearLayout linearLayout, ExpandableView expandableView) {
        this.rootView = linearLayout;
        this.devAboutSpecialRequests = expandableView;
    }

    public static DineUiAboutSpecialRequestsRecyclerItemBinding bind(View view) {
        int i = R.id.dev_about_special_requests;
        ExpandableView expandableViewA = b.a(view, i);
        if (expandableViewA != null) {
            return new DineUiAboutSpecialRequestsRecyclerItemBinding((LinearLayout) view, expandableViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiAboutSpecialRequestsRecyclerItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiAboutSpecialRequestsRecyclerItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_about_special_requests_recycler_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
