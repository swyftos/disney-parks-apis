package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.views.CouponPriceView;
import com.disney.wdpro.support.views.RoundedCornerImageView;
import com.disney.wdpro.support.widget.TextFlowLayout;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FinderDetailCouponListItemBinding implements ViewBinding {
    public final RoundedCornerImageView imageView;
    public final CouponPriceView priceView;
    private final LinearLayout rootView;
    public final View spacingView;
    public final MaterialTextView subTextView;
    public final TextFlowLayout textFlowLayout;
    public final MaterialTextView titleTextView;

    private FinderDetailCouponListItemBinding(LinearLayout linearLayout, RoundedCornerImageView roundedCornerImageView, CouponPriceView couponPriceView, View view, MaterialTextView materialTextView, TextFlowLayout textFlowLayout, MaterialTextView materialTextView2) {
        this.rootView = linearLayout;
        this.imageView = roundedCornerImageView;
        this.priceView = couponPriceView;
        this.spacingView = view;
        this.subTextView = materialTextView;
        this.textFlowLayout = textFlowLayout;
        this.titleTextView = materialTextView2;
    }

    public static FinderDetailCouponListItemBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.imageView;
        RoundedCornerImageView roundedCornerImageView = (RoundedCornerImageView) ViewBindings.findChildViewById(view, i);
        if (roundedCornerImageView != null) {
            i = R.id.priceView;
            CouponPriceView couponPriceView = (CouponPriceView) ViewBindings.findChildViewById(view, i);
            if (couponPriceView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.spacingView))) != null) {
                i = R.id.subTextView;
                MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                if (materialTextView != null) {
                    i = R.id.textFlowLayout;
                    TextFlowLayout textFlowLayout = (TextFlowLayout) ViewBindings.findChildViewById(view, i);
                    if (textFlowLayout != null) {
                        i = R.id.titleTextView;
                        MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                        if (materialTextView2 != null) {
                            return new FinderDetailCouponListItemBinding((LinearLayout) view, roundedCornerImageView, couponPriceView, viewFindChildViewById, materialTextView, textFlowLayout, materialTextView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FinderDetailCouponListItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FinderDetailCouponListItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.finder_detail_coupon_list_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
