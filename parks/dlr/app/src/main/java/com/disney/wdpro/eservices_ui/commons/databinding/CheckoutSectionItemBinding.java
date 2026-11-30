package com.disney.wdpro.eservices_ui.commons.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.disney.wdpro.eservices_ui.commons.R;
import com.disney.wdpro.eservices_ui.commons.checkout.CheckOutView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class CheckoutSectionItemBinding implements a {
    public final ImageView checkOutDividerEnd;
    public final View checkOutDividerEndForDtr;
    public final ImageView checkOutDividerStart;
    public final View checkOutDividerStartForDtr;
    public final CheckOutView checkOutItemId;
    public final LinearLayout checkOutSectionId;
    private final LinearLayout rootView;

    private CheckoutSectionItemBinding(LinearLayout linearLayout, ImageView imageView, View view, ImageView imageView2, View view2, CheckOutView checkOutView, LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.checkOutDividerEnd = imageView;
        this.checkOutDividerEndForDtr = view;
        this.checkOutDividerStart = imageView2;
        this.checkOutDividerStartForDtr = view2;
        this.checkOutItemId = checkOutView;
        this.checkOutSectionId = linearLayout2;
    }

    public static CheckoutSectionItemBinding bind(View view) {
        View viewA;
        View viewA2;
        int i = R.id.check_out_divider_end;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null && (viewA = b.a(view, (i = R.id.check_out_divider_end_for_dtr))) != null) {
            i = R.id.check_out_divider_start;
            ImageView imageView2 = (ImageView) b.a(view, i);
            if (imageView2 != null && (viewA2 = b.a(view, (i = R.id.check_out_divider_start_for_dtr))) != null) {
                i = R.id.check_out_item_id;
                CheckOutView checkOutView = (CheckOutView) b.a(view, i);
                if (checkOutView != null) {
                    LinearLayout linearLayout = (LinearLayout) view;
                    return new CheckoutSectionItemBinding(linearLayout, imageView, viewA, imageView2, viewA2, checkOutView, linearLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CheckoutSectionItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CheckoutSectionItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.checkout_section_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
