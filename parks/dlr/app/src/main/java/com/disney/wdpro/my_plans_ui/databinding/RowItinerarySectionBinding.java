package com.disney.wdpro.my_plans_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.my_plans_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class RowItinerarySectionBinding implements a {
    public final ImageView myPlansStickyHeaderShadow;
    private final LinearLayout rootView;
    public final TextView tvItinerarySection;

    private RowItinerarySectionBinding(LinearLayout linearLayout, ImageView imageView, TextView textView) {
        this.rootView = linearLayout;
        this.myPlansStickyHeaderShadow = imageView;
        this.tvItinerarySection = textView;
    }

    public static RowItinerarySectionBinding bind(View view) {
        int i = R.id.my_plans_sticky_header_shadow;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R.id.tv_itinerary_section;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new RowItinerarySectionBinding((LinearLayout) view, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static RowItinerarySectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static RowItinerarySectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.row_itinerary_section, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
