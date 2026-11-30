package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.views.ParkHoursHeader;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ParkHoursFiltersBinding implements ViewBinding {
    public final ParkHoursHeader parkHoursFilterHeader;
    private final ParkHoursHeader rootView;

    private ParkHoursFiltersBinding(ParkHoursHeader parkHoursHeader, ParkHoursHeader parkHoursHeader2) {
        this.rootView = parkHoursHeader;
        this.parkHoursFilterHeader = parkHoursHeader2;
    }

    public static ParkHoursFiltersBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ParkHoursHeader parkHoursHeader = (ParkHoursHeader) view;
        return new ParkHoursFiltersBinding(parkHoursHeader, parkHoursHeader);
    }

    public static ParkHoursFiltersBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ParkHoursFiltersBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.park_hours_filters, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public ParkHoursHeader getRoot() {
        return this.rootView;
    }
}
