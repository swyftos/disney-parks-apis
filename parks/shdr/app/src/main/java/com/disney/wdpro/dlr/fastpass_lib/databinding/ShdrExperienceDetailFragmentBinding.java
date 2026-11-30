package com.disney.wdpro.dlr.fastpass_lib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.dlr.fastpass_lib.R;
import com.disney.wdpro.facilityui.fragments.detail.split.SplitRecyclerView;
import com.disney.wdpro.media_player_lib.banner.SimpleBanner;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ShdrExperienceDetailFragmentBinding implements ViewBinding {
    public final MaterialButton confirmButton;
    public final SplitRecyclerView facilityRecycler;
    public final NestedScrollView nestedScrollView;
    private final LinearLayoutCompat rootView;
    public final SimpleBanner simpleBanner;

    private ShdrExperienceDetailFragmentBinding(LinearLayoutCompat linearLayoutCompat, MaterialButton materialButton, SplitRecyclerView splitRecyclerView, NestedScrollView nestedScrollView, SimpleBanner simpleBanner) {
        this.rootView = linearLayoutCompat;
        this.confirmButton = materialButton;
        this.facilityRecycler = splitRecyclerView;
        this.nestedScrollView = nestedScrollView;
        this.simpleBanner = simpleBanner;
    }

    public static ShdrExperienceDetailFragmentBinding bind(View view) {
        int i = R.id.confirmButton;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(view, i);
        if (materialButton != null) {
            i = R.id.facilityRecycler;
            SplitRecyclerView splitRecyclerView = (SplitRecyclerView) ViewBindings.findChildViewById(view, i);
            if (splitRecyclerView != null) {
                i = R.id.nestedScrollView;
                NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(view, i);
                if (nestedScrollView != null) {
                    i = R.id.simpleBanner;
                    SimpleBanner simpleBanner = (SimpleBanner) ViewBindings.findChildViewById(view, i);
                    if (simpleBanner != null) {
                        return new ShdrExperienceDetailFragmentBinding((LinearLayoutCompat) view, materialButton, splitRecyclerView, nestedScrollView, simpleBanner);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ShdrExperienceDetailFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ShdrExperienceDetailFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.shdr_experience_detail_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayoutCompat getRoot() {
        return this.rootView;
    }
}
