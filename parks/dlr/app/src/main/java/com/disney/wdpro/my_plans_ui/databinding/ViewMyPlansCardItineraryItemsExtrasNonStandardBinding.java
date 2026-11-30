package com.disney.wdpro.my_plans_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.my_plans_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class ViewMyPlansCardItineraryItemsExtrasNonStandardBinding implements a {
    private final LinearLayout rootView;
    public final TextView tvItineraryRedemptionDetails;

    private ViewMyPlansCardItineraryItemsExtrasNonStandardBinding(LinearLayout linearLayout, TextView textView) {
        this.rootView = linearLayout;
        this.tvItineraryRedemptionDetails = textView;
    }

    public static ViewMyPlansCardItineraryItemsExtrasNonStandardBinding bind(View view) {
        int i = R.id.tv_itinerary_redemption_details;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            return new ViewMyPlansCardItineraryItemsExtrasNonStandardBinding((LinearLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewMyPlansCardItineraryItemsExtrasNonStandardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewMyPlansCardItineraryItemsExtrasNonStandardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_my_plans_card_itinerary_items_extras_non_standard, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
