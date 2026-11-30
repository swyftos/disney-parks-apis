package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FinderDetailFacilityDiscountsDetailsBinding implements ViewBinding {
    public final LinearLayout finderDetailFacilityDiscountsList;
    public final TextView finderDetailFacilityDiscountsPolicies;
    public final LinearLayout finderDetailGuestApContainer;
    private final LinearLayout rootView;

    private FinderDetailFacilityDiscountsDetailsBinding(LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, LinearLayout linearLayout3) {
        this.rootView = linearLayout;
        this.finderDetailFacilityDiscountsList = linearLayout2;
        this.finderDetailFacilityDiscountsPolicies = textView;
        this.finderDetailGuestApContainer = linearLayout3;
    }

    public static FinderDetailFacilityDiscountsDetailsBinding bind(View view) {
        int i = R.id.finder_detail_facility_discounts_list;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.finder_detail_facility_discounts_policies;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                LinearLayout linearLayout2 = (LinearLayout) view;
                return new FinderDetailFacilityDiscountsDetailsBinding(linearLayout2, linearLayout, textView, linearLayout2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FinderDetailFacilityDiscountsDetailsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FinderDetailFacilityDiscountsDetailsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.finder_detail_facility_discounts_details, viewGroup, false);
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
