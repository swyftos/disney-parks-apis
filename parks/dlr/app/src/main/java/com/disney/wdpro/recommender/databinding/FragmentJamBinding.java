package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.recommender.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class FragmentJamBinding implements a {
    public final ConstraintLayout bounds;
    public final CardView conflictCardview;
    public final FrameLayout conflictContinueButtonWrapper;
    public final View conflictContinueLine;
    public final Button continueButton;
    public final View continueButtonContainerElevationGradient;
    public final RecyclerView itemList;
    private final ConstraintLayout rootView;

    private FragmentJamBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, CardView cardView, FrameLayout frameLayout, View view, Button button, View view2, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.bounds = constraintLayout2;
        this.conflictCardview = cardView;
        this.conflictContinueButtonWrapper = frameLayout;
        this.conflictContinueLine = view;
        this.continueButton = button;
        this.continueButtonContainerElevationGradient = view2;
        this.itemList = recyclerView;
    }

    public static FragmentJamBinding bind(View view) {
        CardView cardViewA;
        View viewA;
        View viewA2;
        RecyclerView recyclerViewA;
        int i = R.id.bounds;
        ConstraintLayout constraintLayoutA = b.a(view, i);
        if (constraintLayoutA != null && (cardViewA = b.a(view, (i = R.id.conflict_cardview))) != null) {
            i = R.id.conflict_continue_button_wrapper;
            FrameLayout frameLayout = (FrameLayout) b.a(view, i);
            if (frameLayout != null && (viewA = b.a(view, (i = R.id.conflict_continue_line))) != null) {
                i = R.id.continueButton;
                Button button = (Button) b.a(view, i);
                if (button != null && (viewA2 = b.a(view, (i = R.id.continue_button_container_elevation_gradient))) != null && (recyclerViewA = b.a(view, (i = R.id.itemList))) != null) {
                    return new FragmentJamBinding((ConstraintLayout) view, constraintLayoutA, cardViewA, frameLayout, viewA, button, viewA2, recyclerViewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentJamBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentJamBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_jam, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
