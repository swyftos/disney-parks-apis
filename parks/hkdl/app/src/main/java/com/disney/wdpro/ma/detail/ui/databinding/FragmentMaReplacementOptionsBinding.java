package com.disney.wdpro.ma.detail.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facilityui.maps.provider.google.GoogleMapWrapperLayout;
import com.disney.wdpro.ma.detail.ui.R;
import com.google.android.gms.maps.MapView;
import com.google.android.material.tabs.TabLayout;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class FragmentMaReplacementOptionsBinding implements a {
    public final View mapClickInterceptor;
    public final View mapUnavailableWrapper;
    public final MapView mapView;
    public final GoogleMapWrapperLayout mapWrapper;
    public final TabLayout parkTabLayout;
    public final RecyclerView replacementOptionsRecyclerView;
    private final ConstraintLayout rootView;

    private FragmentMaReplacementOptionsBinding(ConstraintLayout constraintLayout, View view, View view2, MapView mapView, GoogleMapWrapperLayout googleMapWrapperLayout, TabLayout tabLayout, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.mapClickInterceptor = view;
        this.mapUnavailableWrapper = view2;
        this.mapView = mapView;
        this.mapWrapper = googleMapWrapperLayout;
        this.parkTabLayout = tabLayout;
        this.replacementOptionsRecyclerView = recyclerView;
    }

    public static FragmentMaReplacementOptionsBinding bind(View view) {
        View viewA;
        MapView mapViewA;
        GoogleMapWrapperLayout googleMapWrapperLayoutA;
        RecyclerView recyclerViewA;
        int i = R.id.mapClickInterceptor;
        View viewA2 = b.a(view, i);
        if (viewA2 != null && (viewA = b.a(view, (i = R.id.map_unavailable_wrapper))) != null && (mapViewA = b.a(view, (i = R.id.map_view))) != null && (googleMapWrapperLayoutA = b.a(view, (i = R.id.map_wrapper))) != null) {
            i = R.id.parkTabLayout;
            TabLayout tabLayout = (TabLayout) b.a(view, i);
            if (tabLayout != null && (recyclerViewA = b.a(view, (i = R.id.replacementOptionsRecyclerView))) != null) {
                return new FragmentMaReplacementOptionsBinding((ConstraintLayout) view, viewA2, viewA, mapViewA, googleMapWrapperLayoutA, tabLayout, recyclerViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentMaReplacementOptionsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentMaReplacementOptionsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_ma_replacement_options, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
