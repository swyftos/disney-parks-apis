package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.recommender.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class ParkSelectorFragmentBinding implements a {
    public final SelectNextParkItemBinding parkNotSelected;
    public final SelectParkContainerCardBinding parkSelected;
    public final ConstraintLayout parkSelectorContainer;
    private final ConstraintLayout rootView;

    private ParkSelectorFragmentBinding(ConstraintLayout constraintLayout, SelectNextParkItemBinding selectNextParkItemBinding, SelectParkContainerCardBinding selectParkContainerCardBinding, ConstraintLayout constraintLayout2) {
        this.rootView = constraintLayout;
        this.parkNotSelected = selectNextParkItemBinding;
        this.parkSelected = selectParkContainerCardBinding;
        this.parkSelectorContainer = constraintLayout2;
    }

    public static ParkSelectorFragmentBinding bind(View view) {
        int i = R.id.parkNotSelected;
        View viewA = b.a(view, i);
        if (viewA != null) {
            SelectNextParkItemBinding selectNextParkItemBindingBind = SelectNextParkItemBinding.bind(viewA);
            int i2 = R.id.parkSelected;
            View viewA2 = b.a(view, i2);
            if (viewA2 != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                return new ParkSelectorFragmentBinding(constraintLayout, selectNextParkItemBindingBind, SelectParkContainerCardBinding.bind(viewA2), constraintLayout);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ParkSelectorFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ParkSelectorFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.park_selector_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
