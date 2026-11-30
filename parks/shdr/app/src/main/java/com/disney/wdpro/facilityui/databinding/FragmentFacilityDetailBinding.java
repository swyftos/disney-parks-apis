package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.fragments.detail.split.SplitRecyclerView;
import com.disney.wdpro.media_player_lib.banner.SimpleBanner;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FragmentFacilityDetailBinding implements ViewBinding {
    public final SplitRecyclerView facilityRecycler;
    public final NestedScrollView nestedScrollView;
    private final FrameLayout rootView;
    public final SimpleBanner simpleBanner;

    private FragmentFacilityDetailBinding(FrameLayout frameLayout, SplitRecyclerView splitRecyclerView, NestedScrollView nestedScrollView, SimpleBanner simpleBanner) {
        this.rootView = frameLayout;
        this.facilityRecycler = splitRecyclerView;
        this.nestedScrollView = nestedScrollView;
        this.simpleBanner = simpleBanner;
    }

    public static FragmentFacilityDetailBinding bind(View view) {
        int i = R.id.facilityRecycler;
        SplitRecyclerView splitRecyclerView = (SplitRecyclerView) ViewBindings.findChildViewById(view, i);
        if (splitRecyclerView != null) {
            i = R.id.nestedScrollView;
            NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(view, i);
            if (nestedScrollView != null) {
                i = R.id.simpleBanner;
                SimpleBanner simpleBanner = (SimpleBanner) ViewBindings.findChildViewById(view, i);
                if (simpleBanner != null) {
                    return new FragmentFacilityDetailBinding((FrameLayout) view, splitRecyclerView, nestedScrollView, simpleBanner);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentFacilityDetailBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentFacilityDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_facility_detail, viewGroup, false);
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
