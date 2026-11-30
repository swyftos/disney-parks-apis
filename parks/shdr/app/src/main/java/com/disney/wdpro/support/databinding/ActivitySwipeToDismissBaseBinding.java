package com.disney.wdpro.support.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.views.DisneySlidingUpPanelLayout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ActivitySwipeToDismissBaseBinding implements ViewBinding {
    private final DisneySlidingUpPanelLayout rootView;
    public final DisneySlidingUpPanelLayout slidingLayout;

    private ActivitySwipeToDismissBaseBinding(DisneySlidingUpPanelLayout disneySlidingUpPanelLayout, DisneySlidingUpPanelLayout disneySlidingUpPanelLayout2) {
        this.rootView = disneySlidingUpPanelLayout;
        this.slidingLayout = disneySlidingUpPanelLayout2;
    }

    public static ActivitySwipeToDismissBaseBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        DisneySlidingUpPanelLayout disneySlidingUpPanelLayout = (DisneySlidingUpPanelLayout) view;
        return new ActivitySwipeToDismissBaseBinding(disneySlidingUpPanelLayout, disneySlidingUpPanelLayout);
    }

    public static ActivitySwipeToDismissBaseBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivitySwipeToDismissBaseBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_swipe_to_dismiss_base, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public DisneySlidingUpPanelLayout getRoot() {
        return this.rootView;
    }
}
