package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.dine.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ViewDineRestaurantDetailAvailabilityTimeItemBinding implements a {
    public final LinearLayout llAvailableTimesPerShowtime;
    private final LinearLayout rootView;
    public final TextView tvDineSearchShowtimeName;

    private ViewDineRestaurantDetailAvailabilityTimeItemBinding(LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView) {
        this.rootView = linearLayout;
        this.llAvailableTimesPerShowtime = linearLayout2;
        this.tvDineSearchShowtimeName = textView;
    }

    public static ViewDineRestaurantDetailAvailabilityTimeItemBinding bind(View view) {
        int i = R.id.ll_available_times_per_showtime;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null) {
            i = R.id.tv_dine_search_showtime_name;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new ViewDineRestaurantDetailAvailabilityTimeItemBinding((LinearLayout) view, linearLayout, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewDineRestaurantDetailAvailabilityTimeItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewDineRestaurantDetailAvailabilityTimeItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_dine_restaurant_detail_availability_time_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
