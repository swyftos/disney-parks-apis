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
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrDisneyContainer;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class FragmentJoinVqBinding implements a {
    public final ConstraintLayout bounds;
    public final Button continueButton;
    public final ConstraintLayout continueButtonContainer;
    public final View continueButtonContainerElevationGradient;
    public final TextView continueLoaderText;
    public final Group joinQueueGroup;
    public final CardView joinVqCardview;
    public final LottieAnimationView loaderAnimationView;
    public final PtrDisneyContainer pullToRefreshContainer;
    private final ConstraintLayout rootView;
    public final RecyclerView rvContent;
    public final LinearLayout spinnerAnimationView;

    private FragmentJoinVqBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, Button button, ConstraintLayout constraintLayout3, View view, TextView textView, Group group, CardView cardView, LottieAnimationView lottieAnimationView, PtrDisneyContainer ptrDisneyContainer, RecyclerView recyclerView, LinearLayout linearLayout) {
        this.rootView = constraintLayout;
        this.bounds = constraintLayout2;
        this.continueButton = button;
        this.continueButtonContainer = constraintLayout3;
        this.continueButtonContainerElevationGradient = view;
        this.continueLoaderText = textView;
        this.joinQueueGroup = group;
        this.joinVqCardview = cardView;
        this.loaderAnimationView = lottieAnimationView;
        this.pullToRefreshContainer = ptrDisneyContainer;
        this.rvContent = recyclerView;
        this.spinnerAnimationView = linearLayout;
    }

    public static FragmentJoinVqBinding bind(View view) {
        ConstraintLayout constraintLayoutA;
        View viewA;
        Group groupA;
        CardView cardViewA;
        LottieAnimationView lottieAnimationViewA;
        PtrDisneyContainer ptrDisneyContainerA;
        RecyclerView recyclerViewA;
        int i = R.id.bounds;
        ConstraintLayout constraintLayoutA2 = b.a(view, i);
        if (constraintLayoutA2 != null) {
            i = R.id.continue_button;
            Button button = (Button) b.a(view, i);
            if (button != null && (constraintLayoutA = b.a(view, (i = R.id.continue_button_container))) != null && (viewA = b.a(view, (i = R.id.continue_button_container_elevation_gradient))) != null) {
                i = R.id.continue_loader_text;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null && (groupA = b.a(view, (i = R.id.join_queue_group))) != null && (cardViewA = b.a(view, (i = R.id.join_vq_cardview))) != null && (lottieAnimationViewA = b.a(view, (i = R.id.loader_animation_view))) != null && (ptrDisneyContainerA = b.a(view, (i = R.id.pullToRefreshContainer))) != null && (recyclerViewA = b.a(view, (i = R.id.rv_content))) != null) {
                    i = R.id.spinner_animation_view;
                    LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                    if (linearLayout != null) {
                        return new FragmentJoinVqBinding((ConstraintLayout) view, constraintLayoutA2, button, constraintLayoutA, viewA, textView, groupA, cardViewA, lottieAnimationViewA, ptrDisneyContainerA, recyclerViewA, linearLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentJoinVqBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentJoinVqBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_join_vq, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
