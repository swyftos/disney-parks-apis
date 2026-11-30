package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.support.widget.SnowballHeader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineArrivalWindowsErrorStateFragmentBinding implements a {
    private final LinearLayout rootView;
    public final SnowballHeader snowballHeader;

    private OppDineArrivalWindowsErrorStateFragmentBinding(LinearLayout linearLayout, SnowballHeader snowballHeader) {
        this.rootView = linearLayout;
        this.snowballHeader = snowballHeader;
    }

    public static OppDineArrivalWindowsErrorStateFragmentBinding bind(View view) {
        int i = R.id.snowball_header;
        SnowballHeader snowballHeaderA = b.a(view, i);
        if (snowballHeaderA != null) {
            return new OppDineArrivalWindowsErrorStateFragmentBinding((LinearLayout) view, snowballHeaderA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineArrivalWindowsErrorStateFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineArrivalWindowsErrorStateFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_arrival_windows_error_state_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
