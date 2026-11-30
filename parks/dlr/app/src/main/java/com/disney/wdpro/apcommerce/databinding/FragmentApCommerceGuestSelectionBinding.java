package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class FragmentApCommerceGuestSelectionBinding implements a {
    public final RecyclerView apCommerceGuestSelectionRecyclerView;
    public final Button buttonContinue;
    private final RelativeLayout rootView;

    private FragmentApCommerceGuestSelectionBinding(RelativeLayout relativeLayout, RecyclerView recyclerView, Button button) {
        this.rootView = relativeLayout;
        this.apCommerceGuestSelectionRecyclerView = recyclerView;
        this.buttonContinue = button;
    }

    public static FragmentApCommerceGuestSelectionBinding bind(View view) {
        int i = R.id.ap_commerce_guest_selection_recycler_view;
        RecyclerView recyclerViewA = b.a(view, i);
        if (recyclerViewA != null) {
            i = R.id.button_continue;
            Button button = (Button) b.a(view, i);
            if (button != null) {
                return new FragmentApCommerceGuestSelectionBinding((RelativeLayout) view, recyclerViewA, button);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentApCommerceGuestSelectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentApCommerceGuestSelectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_ap_commerce_guest_selection, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
