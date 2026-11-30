package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineRestaurantEmptyViewBinding implements a {
    private final LinearLayout rootView;
    public final TextView viewNoResultsSubtitle;
    public final TextView viewNoResultsTitle;

    private OppDineRestaurantEmptyViewBinding(LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.viewNoResultsSubtitle = textView;
        this.viewNoResultsTitle = textView2;
    }

    public static OppDineRestaurantEmptyViewBinding bind(View view) {
        int i = R.id.view_no_results_subtitle;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.view_no_results_title;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new OppDineRestaurantEmptyViewBinding((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineRestaurantEmptyViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineRestaurantEmptyViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_restaurant_empty_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
