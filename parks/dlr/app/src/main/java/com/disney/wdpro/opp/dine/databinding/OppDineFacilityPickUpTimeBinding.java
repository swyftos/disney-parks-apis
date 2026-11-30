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
public final class OppDineFacilityPickUpTimeBinding implements a {
    public final TextView oppDineFacilityPickupHeaderTimeText;
    public final LinearLayout oppDineFacilityPickupTimeContainer;
    public final TextView oppDineFacilityPickupValueTimeText;
    private final LinearLayout rootView;

    private OppDineFacilityPickUpTimeBinding(LinearLayout linearLayout, TextView textView, LinearLayout linearLayout2, TextView textView2) {
        this.rootView = linearLayout;
        this.oppDineFacilityPickupHeaderTimeText = textView;
        this.oppDineFacilityPickupTimeContainer = linearLayout2;
        this.oppDineFacilityPickupValueTimeText = textView2;
    }

    public static OppDineFacilityPickUpTimeBinding bind(View view) {
        int i = R.id.opp_dine_facility_pickup_header_time_text;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.opp_dine_facility_pickup_time_container;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null) {
                i = R.id.opp_dine_facility_pickup_value_time_text;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new OppDineFacilityPickUpTimeBinding((LinearLayout) view, textView, linearLayout, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineFacilityPickUpTimeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineFacilityPickUpTimeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_facility_pick_up_time, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
