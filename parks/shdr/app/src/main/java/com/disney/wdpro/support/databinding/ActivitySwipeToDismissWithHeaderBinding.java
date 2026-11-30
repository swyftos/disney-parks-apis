package com.disney.wdpro.support.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.views.DisneySlidingUpPanelLayout;
import com.disney.wdpro.support.widget.SnowballHeader;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ActivitySwipeToDismissWithHeaderBinding implements ViewBinding {
    public final LinearLayout panelContainer;
    private final DisneySlidingUpPanelLayout rootView;
    public final DisneySlidingUpPanelLayout slidingLayout;
    public final SnowballHeader snowballHeader;
    public final LinearLayout snowballHeaderContainer;

    private ActivitySwipeToDismissWithHeaderBinding(DisneySlidingUpPanelLayout disneySlidingUpPanelLayout, LinearLayout linearLayout, DisneySlidingUpPanelLayout disneySlidingUpPanelLayout2, SnowballHeader snowballHeader, LinearLayout linearLayout2) {
        this.rootView = disneySlidingUpPanelLayout;
        this.panelContainer = linearLayout;
        this.slidingLayout = disneySlidingUpPanelLayout2;
        this.snowballHeader = snowballHeader;
        this.snowballHeaderContainer = linearLayout2;
    }

    public static ActivitySwipeToDismissWithHeaderBinding bind(View view) {
        int i = R.id.panel_container;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            DisneySlidingUpPanelLayout disneySlidingUpPanelLayout = (DisneySlidingUpPanelLayout) view;
            i = R.id.snowball_header;
            SnowballHeader snowballHeader = (SnowballHeader) ViewBindings.findChildViewById(view, i);
            if (snowballHeader != null) {
                i = R.id.snowball_header_container;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout2 != null) {
                    return new ActivitySwipeToDismissWithHeaderBinding(disneySlidingUpPanelLayout, linearLayout, disneySlidingUpPanelLayout, snowballHeader, linearLayout2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivitySwipeToDismissWithHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivitySwipeToDismissWithHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_swipe_to_dismiss_with_header, viewGroup, false);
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
