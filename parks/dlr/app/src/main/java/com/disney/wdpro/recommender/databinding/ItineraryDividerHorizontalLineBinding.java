package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.recommender.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class ItineraryDividerHorizontalLineBinding implements a {
    private final View rootView;

    private ItineraryDividerHorizontalLineBinding(View view) {
        this.rootView = view;
    }

    public static ItineraryDividerHorizontalLineBinding bind(View view) {
        if (view != null) {
            return new ItineraryDividerHorizontalLineBinding(view);
        }
        throw new NullPointerException("rootView");
    }

    public static ItineraryDividerHorizontalLineBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public View getRoot() {
        return this.rootView;
    }

    public static ItineraryDividerHorizontalLineBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.itinerary_divider_horizontal_line, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
