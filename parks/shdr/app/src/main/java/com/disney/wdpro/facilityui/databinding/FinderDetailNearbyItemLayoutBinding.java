package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.views.NearbyItemView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FinderDetailNearbyItemLayoutBinding implements ViewBinding {
    public final NearbyItemView nearbyItemView;
    private final NearbyItemView rootView;

    private FinderDetailNearbyItemLayoutBinding(NearbyItemView nearbyItemView, NearbyItemView nearbyItemView2) {
        this.rootView = nearbyItemView;
        this.nearbyItemView = nearbyItemView2;
    }

    public static FinderDetailNearbyItemLayoutBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        NearbyItemView nearbyItemView = (NearbyItemView) view;
        return new FinderDetailNearbyItemLayoutBinding(nearbyItemView, nearbyItemView);
    }

    public static FinderDetailNearbyItemLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FinderDetailNearbyItemLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.finder_detail_nearby_item_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public NearbyItemView getRoot() {
        return this.rootView;
    }
}
