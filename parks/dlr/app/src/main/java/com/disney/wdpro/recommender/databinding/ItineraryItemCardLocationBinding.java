package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.recommender.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class ItineraryItemCardLocationBinding implements a {
    private final LinearLayout rootView;
    public final TextView tvItineraryLocationDetail;

    private ItineraryItemCardLocationBinding(LinearLayout linearLayout, TextView textView) {
        this.rootView = linearLayout;
        this.tvItineraryLocationDetail = textView;
    }

    public static ItineraryItemCardLocationBinding bind(View view) {
        int i = R.id.tv_itinerary_location_detail;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            return new ItineraryItemCardLocationBinding((LinearLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItineraryItemCardLocationBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItineraryItemCardLocationBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.itinerary_item_card_location, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
