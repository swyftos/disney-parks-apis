package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.recommender.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class FragmentParkTimeBinding implements a {
    public final Button continueButton;
    public final ConstraintLayout continueButtonContainer;
    public final View continueButtonContainerElevationGradient2;
    public final CardView parkTimeCardview;
    private final ConstraintLayout rootView;
    public final RecyclerView rvContent;

    private FragmentParkTimeBinding(ConstraintLayout constraintLayout, Button button, ConstraintLayout constraintLayout2, View view, CardView cardView, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.continueButton = button;
        this.continueButtonContainer = constraintLayout2;
        this.continueButtonContainerElevationGradient2 = view;
        this.parkTimeCardview = cardView;
        this.rvContent = recyclerView;
    }

    public static FragmentParkTimeBinding bind(View view) {
        ConstraintLayout constraintLayoutA;
        View viewA;
        CardView cardViewA;
        RecyclerView recyclerViewA;
        int i = R.id.continue_button;
        Button button = (Button) b.a(view, i);
        if (button == null || (constraintLayoutA = b.a(view, (i = R.id.continue_button_container))) == null || (viewA = b.a(view, (i = R.id.continue_button_container_elevation_gradient2))) == null || (cardViewA = b.a(view, (i = R.id.park_time_cardview))) == null || (recyclerViewA = b.a(view, (i = R.id.rv_content))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new FragmentParkTimeBinding((ConstraintLayout) view, button, constraintLayoutA, viewA, cardViewA, recyclerViewA);
    }

    public static FragmentParkTimeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentParkTimeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_park_time, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
