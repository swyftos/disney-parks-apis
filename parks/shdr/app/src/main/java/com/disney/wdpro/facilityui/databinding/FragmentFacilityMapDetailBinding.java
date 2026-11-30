package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.views.FinderDetailMapView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FragmentFacilityMapDetailBinding implements ViewBinding {
    public final FinderDetailMapView detailMapView;
    private final FinderDetailMapView rootView;

    private FragmentFacilityMapDetailBinding(FinderDetailMapView finderDetailMapView, FinderDetailMapView finderDetailMapView2) {
        this.rootView = finderDetailMapView;
        this.detailMapView = finderDetailMapView2;
    }

    public static FragmentFacilityMapDetailBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        FinderDetailMapView finderDetailMapView = (FinderDetailMapView) view;
        return new FragmentFacilityMapDetailBinding(finderDetailMapView, finderDetailMapView);
    }

    public static FragmentFacilityMapDetailBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentFacilityMapDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_facility_map_detail, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public FinderDetailMapView getRoot() {
        return this.rootView;
    }
}
