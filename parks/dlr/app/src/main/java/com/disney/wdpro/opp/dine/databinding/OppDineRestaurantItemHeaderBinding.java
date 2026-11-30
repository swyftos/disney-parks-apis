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
public final class OppDineRestaurantItemHeaderBinding implements a {
    public final View headerBottomLine;
    public final TextView headerTitle;
    private final LinearLayout rootView;

    private OppDineRestaurantItemHeaderBinding(LinearLayout linearLayout, View view, TextView textView) {
        this.rootView = linearLayout;
        this.headerBottomLine = view;
        this.headerTitle = textView;
    }

    public static OppDineRestaurantItemHeaderBinding bind(View view) {
        int i = R.id.header_bottom_line;
        View viewA = b.a(view, i);
        if (viewA != null) {
            i = R.id.header_title;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new OppDineRestaurantItemHeaderBinding((LinearLayout) view, viewA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineRestaurantItemHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineRestaurantItemHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_restaurant_item_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
