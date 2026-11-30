package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.widget.AspectRatioImageView;
import com.disney.wdpro.support.views.ExpandableFlowLayout;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MobileOrderProductDisplayLayoutBinding implements a {
    public final LinearLayout containerDescription;
    public final LinearLayout containerNameSubtitle;
    public final ConstraintLayout containerProductName;
    public final LinearLayout frameProductPrice;
    public final View graySeparatorAfterImage;
    public final AspectRatioImageView imageProduct;
    private final LinearLayout rootView;
    public final TextView textProductCents;
    public final TextView textProductDescription;
    public final TextView textProductDollars;
    public final TextView textProductSubtitle;
    public final ExpandableFlowLayout titleFlowLayout;

    private MobileOrderProductDisplayLayoutBinding(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, ConstraintLayout constraintLayout, LinearLayout linearLayout4, View view, AspectRatioImageView aspectRatioImageView, TextView textView, TextView textView2, TextView textView3, TextView textView4, ExpandableFlowLayout expandableFlowLayout) {
        this.rootView = linearLayout;
        this.containerDescription = linearLayout2;
        this.containerNameSubtitle = linearLayout3;
        this.containerProductName = constraintLayout;
        this.frameProductPrice = linearLayout4;
        this.graySeparatorAfterImage = view;
        this.imageProduct = aspectRatioImageView;
        this.textProductCents = textView;
        this.textProductDescription = textView2;
        this.textProductDollars = textView3;
        this.textProductSubtitle = textView4;
        this.titleFlowLayout = expandableFlowLayout;
    }

    public static MobileOrderProductDisplayLayoutBinding bind(View view) {
        ConstraintLayout constraintLayoutA;
        View viewA;
        AspectRatioImageView aspectRatioImageViewA;
        ExpandableFlowLayout expandableFlowLayoutA;
        int i = R.id.container_description;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null) {
            i = R.id.containerNameSubtitle;
            LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
            if (linearLayout2 != null && (constraintLayoutA = b.a(view, (i = R.id.container_product_name))) != null) {
                i = R.id.frame_product_price;
                LinearLayout linearLayout3 = (LinearLayout) b.a(view, i);
                if (linearLayout3 != null && (viewA = b.a(view, (i = R.id.gray_separator_after_image))) != null && (aspectRatioImageViewA = b.a(view, (i = R.id.image_product))) != null) {
                    i = R.id.text_product_cents;
                    TextView textView = (TextView) b.a(view, i);
                    if (textView != null) {
                        i = R.id.text_product_description;
                        TextView textView2 = (TextView) b.a(view, i);
                        if (textView2 != null) {
                            i = R.id.text_product_dollars;
                            TextView textView3 = (TextView) b.a(view, i);
                            if (textView3 != null) {
                                i = R.id.text_product_subtitle;
                                TextView textView4 = (TextView) b.a(view, i);
                                if (textView4 != null && (expandableFlowLayoutA = b.a(view, (i = R.id.title_flow_layout))) != null) {
                                    return new MobileOrderProductDisplayLayoutBinding((LinearLayout) view, linearLayout, linearLayout2, constraintLayoutA, linearLayout3, viewA, aspectRatioImageViewA, textView, textView2, textView3, textView4, expandableFlowLayoutA);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MobileOrderProductDisplayLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MobileOrderProductDisplayLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mobile_order_product_display_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
