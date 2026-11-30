package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.support.dashboard.PillButton;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class SwapExperiencesSelectButtonBinding implements a {
    private final ConstraintLayout rootView;
    public final PillButton swapExperiencesSelectButton;
    public final ConstraintLayout swapExperiencesSelectButtonContainer;

    private SwapExperiencesSelectButtonBinding(ConstraintLayout constraintLayout, PillButton pillButton, ConstraintLayout constraintLayout2) {
        this.rootView = constraintLayout;
        this.swapExperiencesSelectButton = pillButton;
        this.swapExperiencesSelectButtonContainer = constraintLayout2;
    }

    public static SwapExperiencesSelectButtonBinding bind(View view) {
        int i = R.id.swap_experiences_select_button;
        PillButton pillButtonA = b.a(view, i);
        if (pillButtonA == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        return new SwapExperiencesSelectButtonBinding(constraintLayout, pillButtonA, constraintLayout);
    }

    public static SwapExperiencesSelectButtonBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SwapExperiencesSelectButtonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.swap_experiences_select_button, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
