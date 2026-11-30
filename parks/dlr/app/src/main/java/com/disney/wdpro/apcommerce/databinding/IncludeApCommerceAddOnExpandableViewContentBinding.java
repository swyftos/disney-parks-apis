package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class IncludeApCommerceAddOnExpandableViewContentBinding implements a {
    public final RecyclerView apCommerceAddonGuestSelectionRecyclerView;
    private final LinearLayout rootView;

    private IncludeApCommerceAddOnExpandableViewContentBinding(LinearLayout linearLayout, RecyclerView recyclerView) {
        this.rootView = linearLayout;
        this.apCommerceAddonGuestSelectionRecyclerView = recyclerView;
    }

    public static IncludeApCommerceAddOnExpandableViewContentBinding bind(View view) {
        int i = R.id.ap_commerce_addon_guest_selection_recycler_view;
        RecyclerView recyclerViewA = b.a(view, i);
        if (recyclerViewA != null) {
            return new IncludeApCommerceAddOnExpandableViewContentBinding((LinearLayout) view, recyclerViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static IncludeApCommerceAddOnExpandableViewContentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static IncludeApCommerceAddOnExpandableViewContentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.include_ap_commerce_add_on_expandable_view_content, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
