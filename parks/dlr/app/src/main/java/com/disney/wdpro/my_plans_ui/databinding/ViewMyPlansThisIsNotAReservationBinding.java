package com.disney.wdpro.my_plans_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.my_plans_ui.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class ViewMyPlansThisIsNotAReservationBinding implements a {
    private final TextView rootView;
    public final TextView tvPersonalScheduleDescription;

    private ViewMyPlansThisIsNotAReservationBinding(TextView textView, TextView textView2) {
        this.rootView = textView;
        this.tvPersonalScheduleDescription = textView2;
    }

    public static ViewMyPlansThisIsNotAReservationBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) view;
        return new ViewMyPlansThisIsNotAReservationBinding(textView, textView);
    }

    public static ViewMyPlansThisIsNotAReservationBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewMyPlansThisIsNotAReservationBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_my_plans_this_is_not_a_reservation, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public TextView getRoot() {
        return this.rootView;
    }
}
