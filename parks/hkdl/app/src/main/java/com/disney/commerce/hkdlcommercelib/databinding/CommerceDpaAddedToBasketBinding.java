package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import com.disney.wdpro.support.views.HyperionButton;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceDpaAddedToBasketBinding implements a {
    public final HyperionButton btnSelectMore;
    public final HyperionButton btnViewBag;
    public final TextView lblAddedToBasket;
    public final TextView lblLumpSum;
    public final TextView lblRMBIDescription;
    public final TextView lblTMBITitle;
    public final CommerceDpaBasketItemBinding loBasket;
    public final LinearLayout loYMBI;
    public final RecyclerView recyclerViewYMBI;
    private final LinearLayout rootView;
    public final HKDLToolbar toolBar;

    private CommerceDpaAddedToBasketBinding(LinearLayout linearLayout, HyperionButton hyperionButton, HyperionButton hyperionButton2, TextView textView, TextView textView2, TextView textView3, TextView textView4, CommerceDpaBasketItemBinding commerceDpaBasketItemBinding, LinearLayout linearLayout2, RecyclerView recyclerView, HKDLToolbar hKDLToolbar) {
        this.rootView = linearLayout;
        this.btnSelectMore = hyperionButton;
        this.btnViewBag = hyperionButton2;
        this.lblAddedToBasket = textView;
        this.lblLumpSum = textView2;
        this.lblRMBIDescription = textView3;
        this.lblTMBITitle = textView4;
        this.loBasket = commerceDpaBasketItemBinding;
        this.loYMBI = linearLayout2;
        this.recyclerViewYMBI = recyclerView;
        this.toolBar = hKDLToolbar;
    }

    public static CommerceDpaAddedToBasketBinding bind(View view) {
        HyperionButton hyperionButtonA;
        View viewA;
        RecyclerView recyclerViewA;
        int i = R.id.btnSelectMore;
        HyperionButton hyperionButtonA2 = b.a(view, i);
        if (hyperionButtonA2 != null && (hyperionButtonA = b.a(view, (i = R.id.btnViewBag))) != null) {
            i = R.id.lblAddedToBasket;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.lblLumpSum;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.lblRMBIDescription;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        i = R.id.lblTMBITitle;
                        TextView textView4 = (TextView) b.a(view, i);
                        if (textView4 != null && (viewA = b.a(view, (i = R.id.loBasket))) != null) {
                            CommerceDpaBasketItemBinding commerceDpaBasketItemBindingBind = CommerceDpaBasketItemBinding.bind(viewA);
                            i = R.id.loYMBI;
                            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                            if (linearLayout != null && (recyclerViewA = b.a(view, (i = R.id.recyclerViewYMBI))) != null) {
                                i = R.id.toolBar;
                                HKDLToolbar hKDLToolbar = (HKDLToolbar) b.a(view, i);
                                if (hKDLToolbar != null) {
                                    return new CommerceDpaAddedToBasketBinding((LinearLayout) view, hyperionButtonA2, hyperionButtonA, textView, textView2, textView3, textView4, commerceDpaBasketItemBindingBind, linearLayout, recyclerViewA, hKDLToolbar);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceDpaAddedToBasketBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceDpaAddedToBasketBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_dpa_added_to_basket, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
