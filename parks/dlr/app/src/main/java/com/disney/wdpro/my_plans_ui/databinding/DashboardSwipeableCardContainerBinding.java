package com.disney.wdpro.my_plans_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.disney.wdpro.my_plans_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class DashboardSwipeableCardContainerBinding implements a {
    private final RelativeLayout rootView;
    public final FrameLayout swipeableContainer;
    public final View swipeableIndicator;
    public final FrameLayout swipeableIndicatorButton;
    public final RelativeLayout swipeableLayout;
    public final RelativeLayout swipeableParentContainer;

    private DashboardSwipeableCardContainerBinding(RelativeLayout relativeLayout, FrameLayout frameLayout, View view, FrameLayout frameLayout2, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3) {
        this.rootView = relativeLayout;
        this.swipeableContainer = frameLayout;
        this.swipeableIndicator = view;
        this.swipeableIndicatorButton = frameLayout2;
        this.swipeableLayout = relativeLayout2;
        this.swipeableParentContainer = relativeLayout3;
    }

    public static DashboardSwipeableCardContainerBinding bind(View view) {
        View viewA;
        int i = R.id.swipeable_container;
        FrameLayout frameLayout = (FrameLayout) b.a(view, i);
        if (frameLayout != null && (viewA = b.a(view, (i = R.id.swipeable_indicator))) != null) {
            i = R.id.swipeable_indicator_button;
            FrameLayout frameLayout2 = (FrameLayout) b.a(view, i);
            if (frameLayout2 != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                i = R.id.swipeable_parent_container;
                RelativeLayout relativeLayout2 = (RelativeLayout) b.a(view, i);
                if (relativeLayout2 != null) {
                    return new DashboardSwipeableCardContainerBinding(relativeLayout, frameLayout, viewA, frameLayout2, relativeLayout, relativeLayout2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DashboardSwipeableCardContainerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DashboardSwipeableCardContainerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dashboard_swipeable_card_container, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
