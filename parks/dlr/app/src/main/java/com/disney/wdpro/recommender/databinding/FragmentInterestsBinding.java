package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.ui.tab.TabMenuView;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class FragmentInterestsBinding implements a {
    public final ConstraintLayout bounds;
    public final Button continueButton;
    public final ConstraintLayout continueButtonContainer;
    public final View continueButtonContainerElevationGradient;
    public final TextView continueLoaderText;
    public final CardView interestsCardview;
    public final VistaRadialLoader loader;
    private final ConstraintLayout rootView;
    public final RecyclerView rvContent;
    public final Group selectionGroup;
    public final LinearLayout spinnerAnimationView;
    public final View tabMenuGradient;
    public final TabMenuView tabMenuList;

    private FragmentInterestsBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, Button button, ConstraintLayout constraintLayout3, View view, TextView textView, CardView cardView, VistaRadialLoader vistaRadialLoader, RecyclerView recyclerView, Group group, LinearLayout linearLayout, View view2, TabMenuView tabMenuView) {
        this.rootView = constraintLayout;
        this.bounds = constraintLayout2;
        this.continueButton = button;
        this.continueButtonContainer = constraintLayout3;
        this.continueButtonContainerElevationGradient = view;
        this.continueLoaderText = textView;
        this.interestsCardview = cardView;
        this.loader = vistaRadialLoader;
        this.rvContent = recyclerView;
        this.selectionGroup = group;
        this.spinnerAnimationView = linearLayout;
        this.tabMenuGradient = view2;
        this.tabMenuList = tabMenuView;
    }

    public static FragmentInterestsBinding bind(View view) {
        ConstraintLayout constraintLayoutA;
        View viewA;
        CardView cardViewA;
        VistaRadialLoader vistaRadialLoaderA;
        RecyclerView recyclerViewA;
        Group groupA;
        View viewA2;
        TabMenuView tabMenuViewA;
        int i = R.id.bounds;
        ConstraintLayout constraintLayoutA2 = b.a(view, i);
        if (constraintLayoutA2 != null) {
            i = R.id.continue_button;
            Button button = (Button) b.a(view, i);
            if (button != null && (constraintLayoutA = b.a(view, (i = R.id.continue_button_container))) != null && (viewA = b.a(view, (i = R.id.continue_button_container_elevation_gradient))) != null) {
                i = R.id.continue_loader_text;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null && (cardViewA = b.a(view, (i = R.id.interests_cardview))) != null && (vistaRadialLoaderA = b.a(view, (i = R.id.loader))) != null && (recyclerViewA = b.a(view, (i = R.id.rv_content))) != null && (groupA = b.a(view, (i = R.id.selection_group))) != null) {
                    i = R.id.spinner_animation_view;
                    LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                    if (linearLayout != null && (viewA2 = b.a(view, (i = R.id.tab_menu_gradient))) != null && (tabMenuViewA = b.a(view, (i = R.id.tab_menu_list))) != null) {
                        return new FragmentInterestsBinding((ConstraintLayout) view, constraintLayoutA2, button, constraintLayoutA, viewA, textView, cardViewA, vistaRadialLoaderA, recyclerViewA, groupA, linearLayout, viewA2, tabMenuViewA);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentInterestsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentInterestsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_interests, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
