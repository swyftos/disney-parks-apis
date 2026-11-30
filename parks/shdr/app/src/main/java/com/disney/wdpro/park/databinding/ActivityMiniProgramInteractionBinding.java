package com.disney.wdpro.park.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.disney.wdpro.park.R;
import com.disney.wdpro.support.views.DisneySlidingUpPanelLayout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ActivityMiniProgramInteractionBinding implements ViewBinding {
    private final DisneySlidingUpPanelLayout rootView;
    public final DisneySlidingUpPanelLayout slidingLayout;

    private ActivityMiniProgramInteractionBinding(DisneySlidingUpPanelLayout disneySlidingUpPanelLayout, DisneySlidingUpPanelLayout disneySlidingUpPanelLayout2) {
        this.rootView = disneySlidingUpPanelLayout;
        this.slidingLayout = disneySlidingUpPanelLayout2;
    }

    public static ActivityMiniProgramInteractionBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        DisneySlidingUpPanelLayout disneySlidingUpPanelLayout = (DisneySlidingUpPanelLayout) view;
        return new ActivityMiniProgramInteractionBinding(disneySlidingUpPanelLayout, disneySlidingUpPanelLayout);
    }

    public static ActivityMiniProgramInteractionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityMiniProgramInteractionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_mini_program_interaction, viewGroup, false);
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
