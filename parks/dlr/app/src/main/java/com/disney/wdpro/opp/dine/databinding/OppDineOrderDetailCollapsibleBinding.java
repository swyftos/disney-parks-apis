package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineOrderDetailCollapsibleBinding implements a {
    public final View oppDineCollapsibleBottomDivider;
    public final ConstraintLayout oppDineCollapsibleContainer;
    public final ImageView oppDineCollapsibleOrderArrow;
    public final TextView oppDineCollapsibleOrderItem;
    public final TextView oppDineCollapsibleOrderItems;
    public final TextView oppDineCollapsibleOrderNumber;
    public final TextView oppDineCollapsibleOrderSummary;
    public final View oppDineCollapsibleTopDivider;
    private final ConstraintLayout rootView;

    private OppDineOrderDetailCollapsibleBinding(ConstraintLayout constraintLayout, View view, ConstraintLayout constraintLayout2, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4, View view2) {
        this.rootView = constraintLayout;
        this.oppDineCollapsibleBottomDivider = view;
        this.oppDineCollapsibleContainer = constraintLayout2;
        this.oppDineCollapsibleOrderArrow = imageView;
        this.oppDineCollapsibleOrderItem = textView;
        this.oppDineCollapsibleOrderItems = textView2;
        this.oppDineCollapsibleOrderNumber = textView3;
        this.oppDineCollapsibleOrderSummary = textView4;
        this.oppDineCollapsibleTopDivider = view2;
    }

    public static OppDineOrderDetailCollapsibleBinding bind(View view) {
        View viewA;
        int i = R.id.opp_dine_collapsible_bottom_divider;
        View viewA2 = b.a(view, i);
        if (viewA2 != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.opp_dine_collapsible_order_arrow;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.opp_dine_collapsible_order_item;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    i = R.id.opp_dine_collapsible_order_items;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        i = R.id.opp_dine_collapsible_order_number;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null) {
                            i = R.id.opp_dine_collapsible_order_summary;
                            TextView textView4 = (TextView) b.a(view, i);
                            if (textView4 != null && (viewA = b.a(view, (i = R.id.opp_dine_collapsible_top_divider))) != null) {
                                return new OppDineOrderDetailCollapsibleBinding(constraintLayout, viewA2, constraintLayout, imageView, textView, textView2, textView3, textView4, viewA);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineOrderDetailCollapsibleBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineOrderDetailCollapsibleBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_order_detail_collapsible, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
