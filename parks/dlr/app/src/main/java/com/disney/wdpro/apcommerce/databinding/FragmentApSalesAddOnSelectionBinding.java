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
public final class FragmentApSalesAddOnSelectionBinding implements a {
    public final Button apSaleAddonContinueBtn;
    public final RecyclerView apSaleAddonSectionRecyclerView;
    private final LinearLayout rootView;

    private FragmentApSalesAddOnSelectionBinding(LinearLayout linearLayout, Button button, RecyclerView recyclerView) {
        this.rootView = linearLayout;
        this.apSaleAddonContinueBtn = button;
        this.apSaleAddonSectionRecyclerView = recyclerView;
    }

    public static FragmentApSalesAddOnSelectionBinding bind(View view) {
        RecyclerView recyclerViewA;
        int i = R.id.ap_sale_addon_continue_btn;
        Button button = (Button) b.a(view, i);
        if (button == null || (recyclerViewA = b.a(view, (i = R.id.ap_sale_addon_section_recycler_view))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new FragmentApSalesAddOnSelectionBinding((LinearLayout) view, button, recyclerViewA);
    }

    public static FragmentApSalesAddOnSelectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentApSalesAddOnSelectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_ap_sales_add_on_selection, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
