package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.commerce.hkdlcommercelib.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceDpaBasketItemBinding implements a {
    public final TextView btnModify;
    public final TextView btnRemove;
    public final ImageView imageView;
    public final LinearLayout loAdjustment;
    public final LinearLayout loInfo;
    public final RecyclerView recyclerViewShowtime;
    private final LinearLayout rootView;
    public final TextView tvCheckoutTotal;
    public final TextView tvDescription;
    public final TextView tvDescriptionHint;
    public final TextView tvExpiryDate;
    public final TextView tvLocation;
    public final TextView tvName;
    public final TextView tvQuantity;
    public final TextView tvTotal;
    public final View vSeparatorTop;
    public final View vShowtimeSeparatorBottom;
    public final View vShowtimeSeparatorTop;

    private CommerceDpaBasketItemBinding(LinearLayout linearLayout, TextView textView, TextView textView2, ImageView imageView, LinearLayout linearLayout2, LinearLayout linearLayout3, RecyclerView recyclerView, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, View view, View view2, View view3) {
        this.rootView = linearLayout;
        this.btnModify = textView;
        this.btnRemove = textView2;
        this.imageView = imageView;
        this.loAdjustment = linearLayout2;
        this.loInfo = linearLayout3;
        this.recyclerViewShowtime = recyclerView;
        this.tvCheckoutTotal = textView3;
        this.tvDescription = textView4;
        this.tvDescriptionHint = textView5;
        this.tvExpiryDate = textView6;
        this.tvLocation = textView7;
        this.tvName = textView8;
        this.tvQuantity = textView9;
        this.tvTotal = textView10;
        this.vSeparatorTop = view;
        this.vShowtimeSeparatorBottom = view2;
        this.vShowtimeSeparatorTop = view3;
    }

    public static CommerceDpaBasketItemBinding bind(View view) {
        RecyclerView recyclerViewA;
        View viewA;
        View viewA2;
        View viewA3;
        int i = R.id.btnModify;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.btnRemove;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.imageView;
                ImageView imageView = (ImageView) b.a(view, i);
                if (imageView != null) {
                    i = R.id.loAdjustment;
                    LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                    if (linearLayout != null) {
                        i = R.id.loInfo;
                        LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                        if (linearLayout2 != null && (recyclerViewA = b.a(view, (i = R.id.recyclerViewShowtime))) != null) {
                            i = R.id.tvCheckoutTotal;
                            TextView textView3 = (TextView) b.a(view, i);
                            if (textView3 != null) {
                                i = R.id.tvDescription;
                                TextView textView4 = (TextView) b.a(view, i);
                                if (textView4 != null) {
                                    i = R.id.tvDescriptionHint;
                                    TextView textView5 = (TextView) b.a(view, i);
                                    if (textView5 != null) {
                                        i = R.id.tvExpiryDate;
                                        TextView textView6 = (TextView) b.a(view, i);
                                        if (textView6 != null) {
                                            i = R.id.tvLocation;
                                            TextView textView7 = (TextView) b.a(view, i);
                                            if (textView7 != null) {
                                                i = R.id.tvName;
                                                TextView textView8 = (TextView) b.a(view, i);
                                                if (textView8 != null) {
                                                    i = R.id.tvQuantity;
                                                    TextView textView9 = (TextView) b.a(view, i);
                                                    if (textView9 != null) {
                                                        i = R.id.tvTotal;
                                                        TextView textView10 = (TextView) b.a(view, i);
                                                        if (textView10 != null && (viewA = b.a(view, (i = R.id.vSeparatorTop))) != null && (viewA2 = b.a(view, (i = R.id.vShowtimeSeparatorBottom))) != null && (viewA3 = b.a(view, (i = R.id.vShowtimeSeparatorTop))) != null) {
                                                            return new CommerceDpaBasketItemBinding((LinearLayout) view, textView, textView2, imageView, linearLayout, linearLayout2, recyclerViewA, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, viewA, viewA2, viewA3);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceDpaBasketItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceDpaBasketItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_dpa_basket_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
