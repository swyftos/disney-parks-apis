package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineRestaurantsMapFragmentBinding implements a {
    public final ComposeView composeViewFilters;
    public final ComposeView errorScreenView;
    public final ComposeView mapAppBar;
    public final FrameLayout restaurantsMapFragmentContainer;
    private final ConstraintLayout rootView;

    private OppDineRestaurantsMapFragmentBinding(ConstraintLayout constraintLayout, ComposeView composeView, ComposeView composeView2, ComposeView composeView3, FrameLayout frameLayout) {
        this.rootView = constraintLayout;
        this.composeViewFilters = composeView;
        this.errorScreenView = composeView2;
        this.mapAppBar = composeView3;
        this.restaurantsMapFragmentContainer = frameLayout;
    }

    public static OppDineRestaurantsMapFragmentBinding bind(View view) {
        ComposeView composeViewA;
        ComposeView composeViewA2;
        int i = R.id.compose_view_filters;
        ComposeView composeViewA3 = b.a(view, i);
        if (composeViewA3 != null && (composeViewA = b.a(view, (i = R.id.error_screen_view))) != null && (composeViewA2 = b.a(view, (i = R.id.map_app_bar))) != null) {
            i = R.id.restaurants_map_fragment_container;
            FrameLayout frameLayout = (FrameLayout) b.a(view, i);
            if (frameLayout != null) {
                return new OppDineRestaurantsMapFragmentBinding((ConstraintLayout) view, composeViewA3, composeViewA, composeViewA2, frameLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineRestaurantsMapFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineRestaurantsMapFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_restaurants_map_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
