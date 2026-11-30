package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceBasketListBinding implements a {
    public final View emptyView;
    public final ImageView imgAlert;
    public final CommerceCheckoutFooterBinding loCheckout;
    public final LinearLayout loMissingItems;
    public final NestedScrollView nestedScrollView;
    public final RecyclerView recyclerView;
    private final LinearLayout rootView;
    public final HKDLToolbar toolBar;
    public final TextView tvMissingItems;
    public final TextView tvViewMissingItems;

    private CommerceBasketListBinding(LinearLayout linearLayout, View view, ImageView imageView, CommerceCheckoutFooterBinding commerceCheckoutFooterBinding, LinearLayout linearLayout2, NestedScrollView nestedScrollView, RecyclerView recyclerView, HKDLToolbar hKDLToolbar, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.emptyView = view;
        this.imgAlert = imageView;
        this.loCheckout = commerceCheckoutFooterBinding;
        this.loMissingItems = linearLayout2;
        this.nestedScrollView = nestedScrollView;
        this.recyclerView = recyclerView;
        this.toolBar = hKDLToolbar;
        this.tvMissingItems = textView;
        this.tvViewMissingItems = textView2;
    }

    public static CommerceBasketListBinding bind(View view) {
        View viewA;
        NestedScrollView nestedScrollViewA;
        RecyclerView recyclerViewA;
        int i = R.id.emptyView;
        View viewA2 = b.a(view, i);
        if (viewA2 != null) {
            i = R.id.imgAlert;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null && (viewA = b.a(view, (i = R.id.loCheckout))) != null) {
                CommerceCheckoutFooterBinding commerceCheckoutFooterBindingBind = CommerceCheckoutFooterBinding.bind(viewA);
                i = R.id.loMissingItems;
                LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                if (linearLayout != null && (nestedScrollViewA = b.a(view, (i = R.id.nestedScrollView))) != null && (recyclerViewA = b.a(view, (i = R.id.recyclerView))) != null) {
                    i = R.id.toolBar;
                    HKDLToolbar hKDLToolbar = (HKDLToolbar) b.a(view, i);
                    if (hKDLToolbar != null) {
                        i = R.id.tvMissingItems;
                        TextView textView = (TextView) b.a(view, i);
                        if (textView != null) {
                            i = R.id.tvViewMissingItems;
                            TextView textView2 = (TextView) b.a(view, i);
                            if (textView2 != null) {
                                return new CommerceBasketListBinding((LinearLayout) view, viewA2, imageView, commerceCheckoutFooterBindingBind, linearLayout, nestedScrollViewA, recyclerViewA, hKDLToolbar, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceBasketListBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceBasketListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_basket_list, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
