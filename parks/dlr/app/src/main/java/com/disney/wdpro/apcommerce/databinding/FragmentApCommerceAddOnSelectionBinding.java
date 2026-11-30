package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class FragmentApCommerceAddOnSelectionBinding implements a {
    public final RecyclerView apCommerceAddonSectionRecyclerView;
    public final Button buttonContinue;
    private final LinearLayout rootView;

    private FragmentApCommerceAddOnSelectionBinding(LinearLayout linearLayout, RecyclerView recyclerView, Button button) {
        this.rootView = linearLayout;
        this.apCommerceAddonSectionRecyclerView = recyclerView;
        this.buttonContinue = button;
    }

    public static FragmentApCommerceAddOnSelectionBinding bind(View view) {
        int i = R.id.ap_commerce_addon_section_recycler_view;
        RecyclerView recyclerViewA = b.a(view, i);
        if (recyclerViewA != null) {
            i = R.id.button_continue;
            Button button = (Button) b.a(view, i);
            if (button != null) {
                return new FragmentApCommerceAddOnSelectionBinding((LinearLayout) view, recyclerViewA, button);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentApCommerceAddOnSelectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentApCommerceAddOnSelectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_ap_commerce_add_on_selection, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
