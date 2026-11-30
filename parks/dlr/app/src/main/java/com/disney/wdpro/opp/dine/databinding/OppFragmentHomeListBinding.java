package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import androidx.cardview.widget.CardView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.widget.AnimatingLabelView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppFragmentHomeListBinding implements a {
    public final ComposeView arrivalWindowsFilterContainer;
    public final View arrivalWindowsMapClick;
    public final CardView arrivalWindowsMapPeekCard;
    public final FrameLayout arrivalWindowsMapPeekContainer;
    public final ComposeView errorScreenView;
    public final AnimatingLabelView locationsListMapIcon;
    public final ScrollView locationsListScrollView;
    public final View mapSeparator;
    public final ComposeView mobileOrderListContainer;
    private final ConstraintLayout rootView;
    public final ComposeView storeListAppBar;
    public final FrameLayout storeListContainer;
    public final FrameLayout viewMapButtons;

    private OppFragmentHomeListBinding(ConstraintLayout constraintLayout, ComposeView composeView, View view, CardView cardView, FrameLayout frameLayout, ComposeView composeView2, AnimatingLabelView animatingLabelView, ScrollView scrollView, View view2, ComposeView composeView3, ComposeView composeView4, FrameLayout frameLayout2, FrameLayout frameLayout3) {
        this.rootView = constraintLayout;
        this.arrivalWindowsFilterContainer = composeView;
        this.arrivalWindowsMapClick = view;
        this.arrivalWindowsMapPeekCard = cardView;
        this.arrivalWindowsMapPeekContainer = frameLayout;
        this.errorScreenView = composeView2;
        this.locationsListMapIcon = animatingLabelView;
        this.locationsListScrollView = scrollView;
        this.mapSeparator = view2;
        this.mobileOrderListContainer = composeView3;
        this.storeListAppBar = composeView4;
        this.storeListContainer = frameLayout2;
        this.viewMapButtons = frameLayout3;
    }

    public static OppFragmentHomeListBinding bind(View view) {
        View viewA;
        CardView cardViewA;
        ComposeView composeViewA;
        AnimatingLabelView animatingLabelViewA;
        View viewA2;
        ComposeView composeViewA2;
        ComposeView composeViewA3;
        int i = R.id.arrival_windows_filter_container;
        ComposeView composeViewA4 = b.a(view, i);
        if (composeViewA4 != null && (viewA = b.a(view, (i = R.id.arrival_windows_map_click))) != null && (cardViewA = b.a(view, (i = R.id.arrival_windows_map_peek_card))) != null) {
            i = R.id.arrival_windows_map_peek_container;
            FrameLayout frameLayout = (FrameLayout) b.a(view, i);
            if (frameLayout != null && (composeViewA = b.a(view, (i = R.id.error_screen_view))) != null && (animatingLabelViewA = b.a(view, (i = R.id.locations_list_map_icon))) != null) {
                i = R.id.locations_list_scroll_view;
                ScrollView scrollView = (ScrollView) b.a(view, i);
                if (scrollView != null && (viewA2 = b.a(view, (i = R.id.map_separator))) != null && (composeViewA2 = b.a(view, (i = R.id.mobile_order_list_container))) != null && (composeViewA3 = b.a(view, (i = R.id.store_list_app_bar))) != null) {
                    i = R.id.store_list_container;
                    FrameLayout frameLayout2 = (FrameLayout) b.a(view, i);
                    if (frameLayout2 != null) {
                        i = R.id.view_map_buttons;
                        FrameLayout frameLayout3 = (FrameLayout) b.a(view, i);
                        if (frameLayout3 != null) {
                            return new OppFragmentHomeListBinding((ConstraintLayout) view, composeViewA4, viewA, cardViewA, frameLayout, composeViewA, animatingLabelViewA, scrollView, viewA2, composeViewA2, composeViewA3, frameLayout2, frameLayout3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppFragmentHomeListBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppFragmentHomeListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_fragment_home_list, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
