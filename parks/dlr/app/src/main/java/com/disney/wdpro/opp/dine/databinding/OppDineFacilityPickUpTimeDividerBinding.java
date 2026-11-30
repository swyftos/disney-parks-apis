package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.opp.dine.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineFacilityPickUpTimeDividerBinding implements a {
    private final LinearLayout rootView;

    private OppDineFacilityPickUpTimeDividerBinding(LinearLayout linearLayout) {
        this.rootView = linearLayout;
    }

    public static OppDineFacilityPickUpTimeDividerBinding bind(View view) {
        if (view != null) {
            return new OppDineFacilityPickUpTimeDividerBinding((LinearLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    public static OppDineFacilityPickUpTimeDividerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineFacilityPickUpTimeDividerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_facility_pick_up_time_divider, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
