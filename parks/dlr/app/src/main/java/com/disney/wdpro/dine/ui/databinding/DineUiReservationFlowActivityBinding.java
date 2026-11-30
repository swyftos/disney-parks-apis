package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.dine.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiReservationFlowActivityBinding implements a {
    public final FrameLayout filterContainer;
    public final FrameLayout fragmentContainer;
    public final FrameLayout mainContainer;
    public final View overlayContainer;
    private final FrameLayout rootView;

    private DineUiReservationFlowActivityBinding(FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, FrameLayout frameLayout4, View view) {
        this.rootView = frameLayout;
        this.filterContainer = frameLayout2;
        this.fragmentContainer = frameLayout3;
        this.mainContainer = frameLayout4;
        this.overlayContainer = view;
    }

    public static DineUiReservationFlowActivityBinding bind(View view) {
        int i = R.id.filter_container;
        FrameLayout frameLayout = (FrameLayout) b.a(view, i);
        if (frameLayout != null) {
            i = R.id.fragment_container;
            FrameLayout frameLayout2 = (FrameLayout) b.a(view, i);
            if (frameLayout2 != null) {
                FrameLayout frameLayout3 = (FrameLayout) view;
                i = R.id.overlay_container;
                View viewA = b.a(view, i);
                if (viewA != null) {
                    return new DineUiReservationFlowActivityBinding(frameLayout3, frameLayout, frameLayout2, frameLayout3, viewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiReservationFlowActivityBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiReservationFlowActivityBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_reservation_flow_activity, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
