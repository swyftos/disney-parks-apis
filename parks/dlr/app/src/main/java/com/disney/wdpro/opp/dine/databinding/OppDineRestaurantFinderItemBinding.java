package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.support.widget.CircleImageView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineRestaurantFinderItemBinding implements a {
    public final CircleImageView image;
    public final View listDivider;
    private final LinearLayout rootView;
    public final TextView txtLocation;
    public final TextView txtRestaurantClosed;
    public final TextView txtTitle;
    public final TextView txtWaitTime;

    private OppDineRestaurantFinderItemBinding(LinearLayout linearLayout, CircleImageView circleImageView, View view, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.rootView = linearLayout;
        this.image = circleImageView;
        this.listDivider = view;
        this.txtLocation = textView;
        this.txtRestaurantClosed = textView2;
        this.txtTitle = textView3;
        this.txtWaitTime = textView4;
    }

    public static OppDineRestaurantFinderItemBinding bind(View view) {
        View viewA;
        int i = R.id.image;
        CircleImageView circleImageViewA = b.a(view, i);
        if (circleImageViewA != null && (viewA = b.a(view, (i = R.id.list_divider))) != null) {
            i = R.id.txt_location;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.txt_restaurant_closed;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.txt_title;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        i = R.id.txt_wait_time;
                        TextView textView4 = (TextView) b.a(view, i);
                        if (textView4 != null) {
                            return new OppDineRestaurantFinderItemBinding((LinearLayout) view, circleImageViewA, viewA, textView, textView2, textView3, textView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineRestaurantFinderItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineRestaurantFinderItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_restaurant_finder_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
