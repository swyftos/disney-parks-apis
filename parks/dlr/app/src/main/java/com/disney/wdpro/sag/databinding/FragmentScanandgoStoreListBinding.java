package com.disney.wdpro.sag.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.sag.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class FragmentScanandgoStoreListBinding implements a {
    private final LinearLayout rootView;
    public final CustomScanandgoSnowballHeaderViewBinding storeListHeader;
    public final RecyclerView storeListRecyclerView;

    private FragmentScanandgoStoreListBinding(LinearLayout linearLayout, CustomScanandgoSnowballHeaderViewBinding customScanandgoSnowballHeaderViewBinding, RecyclerView recyclerView) {
        this.rootView = linearLayout;
        this.storeListHeader = customScanandgoSnowballHeaderViewBinding;
        this.storeListRecyclerView = recyclerView;
    }

    public static FragmentScanandgoStoreListBinding bind(View view) {
        int i = R.id.storeListHeader;
        View viewA = b.a(view, i);
        if (viewA != null) {
            CustomScanandgoSnowballHeaderViewBinding customScanandgoSnowballHeaderViewBindingBind = CustomScanandgoSnowballHeaderViewBinding.bind(viewA);
            int i2 = R.id.storeListRecyclerView;
            RecyclerView recyclerViewA = b.a(view, i2);
            if (recyclerViewA != null) {
                return new FragmentScanandgoStoreListBinding((LinearLayout) view, customScanandgoSnowballHeaderViewBindingBind, recyclerViewA);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentScanandgoStoreListBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentScanandgoStoreListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_scanandgo_store_list, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
