package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.recommender.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class ItineraryIndicatorHeaderBinding implements a {
    public final TextView itineraryIndicatorDescriptionText;
    public final LinearLayout itineraryIndicatorHeader;
    public final TextView itineraryIndicatorHeaderText;
    public final TextView itineraryIndicatorIcon;
    private final ConstraintLayout rootView;

    private ItineraryIndicatorHeaderBinding(ConstraintLayout constraintLayout, TextView textView, LinearLayout linearLayout, TextView textView2, TextView textView3) {
        this.rootView = constraintLayout;
        this.itineraryIndicatorDescriptionText = textView;
        this.itineraryIndicatorHeader = linearLayout;
        this.itineraryIndicatorHeaderText = textView2;
        this.itineraryIndicatorIcon = textView3;
    }

    public static ItineraryIndicatorHeaderBinding bind(View view) {
        int i = R.id.itinerary_indicator_description_text;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.itinerary_indicator_header;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null) {
                i = R.id.itinerary_indicator_header_text;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.itinerary_indicator_icon;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        return new ItineraryIndicatorHeaderBinding((ConstraintLayout) view, textView, linearLayout, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItineraryIndicatorHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItineraryIndicatorHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.itinerary_indicator_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
