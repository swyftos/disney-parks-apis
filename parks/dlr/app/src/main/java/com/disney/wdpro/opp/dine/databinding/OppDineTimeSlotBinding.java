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
public final class OppDineTimeSlotBinding implements a {
    public final View dineTimeSlotSeparator;
    private final LinearLayout rootView;
    public final TextView tvDineTimeSlotFrom;
    public final TextView tvDineTimeSlotTo;

    private OppDineTimeSlotBinding(LinearLayout linearLayout, View view, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.dineTimeSlotSeparator = view;
        this.tvDineTimeSlotFrom = textView;
        this.tvDineTimeSlotTo = textView2;
    }

    public static OppDineTimeSlotBinding bind(View view) {
        int i = R.id.dine_time_slot_separator;
        View viewA = b.a(view, i);
        if (viewA != null) {
            i = R.id.tv_dine_time_slot_from;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.tv_dine_time_slot_to;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new OppDineTimeSlotBinding((LinearLayout) view, viewA, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineTimeSlotBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineTimeSlotBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_time_slot, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
