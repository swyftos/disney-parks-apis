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
public final class ItineraryItemCardTimeBinding implements a {
    private final LinearLayout rootView;
    public final TextView tvItineraryTimeDetail;
    public final TextView tvItineraryTimeHeader;

    private ItineraryItemCardTimeBinding(LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.tvItineraryTimeDetail = textView;
        this.tvItineraryTimeHeader = textView2;
    }

    public static ItineraryItemCardTimeBinding bind(View view) {
        int i = R.id.tv_itinerary_time_detail;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.tv_itinerary_time_header;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new ItineraryItemCardTimeBinding((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItineraryItemCardTimeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItineraryItemCardTimeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.itinerary_item_card_time, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
