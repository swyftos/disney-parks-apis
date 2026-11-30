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
public final class ViewMyPlansCardItineraryItemsExtrasBinding implements a {
    private final LinearLayout rootView;
    public final TextView tvItineraryCardAttribute;
    public final TextView tvItineraryCardAttributeValue;

    private ViewMyPlansCardItineraryItemsExtrasBinding(LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.tvItineraryCardAttribute = textView;
        this.tvItineraryCardAttributeValue = textView2;
    }

    public static ViewMyPlansCardItineraryItemsExtrasBinding bind(View view) {
        int i = R.id.tv_itinerary_card_attribute;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.tv_itinerary_card_attribute_value;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new ViewMyPlansCardItineraryItemsExtrasBinding((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewMyPlansCardItineraryItemsExtrasBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewMyPlansCardItineraryItemsExtrasBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_my_plans_card_itinerary_items_extras, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
