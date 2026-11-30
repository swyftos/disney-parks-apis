package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceBasketMissingItemsBinding implements a {
    public final CommerceBottomButtonsBinding bottomButtons;
    public final NestedScrollView nsv;
    private final LinearLayout rootView;
    public final RecyclerView rvMissingItems;
    public final HKDLToolbar toolBar;
    public final TextView tvHint;

    private CommerceBasketMissingItemsBinding(LinearLayout linearLayout, CommerceBottomButtonsBinding commerceBottomButtonsBinding, NestedScrollView nestedScrollView, RecyclerView recyclerView, HKDLToolbar hKDLToolbar, TextView textView) {
        this.rootView = linearLayout;
        this.bottomButtons = commerceBottomButtonsBinding;
        this.nsv = nestedScrollView;
        this.rvMissingItems = recyclerView;
        this.toolBar = hKDLToolbar;
        this.tvHint = textView;
    }

    public static CommerceBasketMissingItemsBinding bind(View view) {
        RecyclerView recyclerViewA;
        int i = R.id.bottomButtons;
        View viewA = b.a(view, i);
        if (viewA != null) {
            CommerceBottomButtonsBinding commerceBottomButtonsBindingBind = CommerceBottomButtonsBinding.bind(viewA);
            i = R.id.nsv;
            NestedScrollView nestedScrollViewA = b.a(view, i);
            if (nestedScrollViewA != null && (recyclerViewA = b.a(view, (i = R.id.rvMissingItems))) != null) {
                i = R.id.toolBar;
                HKDLToolbar hKDLToolbar = (HKDLToolbar) b.a(view, i);
                if (hKDLToolbar != null) {
                    i = R.id.tvHint;
                    TextView textView = (TextView) b.a(view, i);
                    if (textView != null) {
                        return new CommerceBasketMissingItemsBinding((LinearLayout) view, commerceBottomButtonsBindingBind, nestedScrollViewA, recyclerViewA, hKDLToolbar, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceBasketMissingItemsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceBasketMissingItemsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_basket_missing_items, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
