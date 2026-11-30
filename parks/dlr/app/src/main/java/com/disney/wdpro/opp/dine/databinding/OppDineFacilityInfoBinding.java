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
public final class OppDineFacilityInfoBinding implements a {
    public final LinearLayout oppDineFacilityContainer;
    public final TextView oppDineFacilityLocation;
    public final TextView oppDineFacilityMealPeriod;
    public final TextView oppDineFacilityName;
    private final LinearLayout rootView;

    private OppDineFacilityInfoBinding(LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = linearLayout;
        this.oppDineFacilityContainer = linearLayout2;
        this.oppDineFacilityLocation = textView;
        this.oppDineFacilityMealPeriod = textView2;
        this.oppDineFacilityName = textView3;
    }

    public static OppDineFacilityInfoBinding bind(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R.id.opp_dine_facility_location;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.opp_dine_facility_meal_period;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.opp_dine_facility_name;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null) {
                    return new OppDineFacilityInfoBinding(linearLayout, linearLayout, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineFacilityInfoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineFacilityInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_facility_info, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
