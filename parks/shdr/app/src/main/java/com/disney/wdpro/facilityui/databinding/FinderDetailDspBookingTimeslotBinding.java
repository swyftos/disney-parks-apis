package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FinderDetailDspBookingTimeslotBinding implements ViewBinding {
    public final MaterialTextView playTimeOrNotice;
    private final FrameLayout rootView;
    public final LinearLayoutCompat timeSlotLayout;
    public final MaterialTextView timeWindow;

    private FinderDetailDspBookingTimeslotBinding(FrameLayout frameLayout, MaterialTextView materialTextView, LinearLayoutCompat linearLayoutCompat, MaterialTextView materialTextView2) {
        this.rootView = frameLayout;
        this.playTimeOrNotice = materialTextView;
        this.timeSlotLayout = linearLayoutCompat;
        this.timeWindow = materialTextView2;
    }

    public static FinderDetailDspBookingTimeslotBinding bind(View view) {
        int i = R.id.playTimeOrNotice;
        MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
        if (materialTextView != null) {
            i = R.id.timeSlotLayout;
            LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
            if (linearLayoutCompat != null) {
                i = R.id.timeWindow;
                MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                if (materialTextView2 != null) {
                    return new FinderDetailDspBookingTimeslotBinding((FrameLayout) view, materialTextView, linearLayoutCompat, materialTextView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FinderDetailDspBookingTimeslotBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FinderDetailDspBookingTimeslotBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.finder_detail_dsp_booking_timeslot, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
