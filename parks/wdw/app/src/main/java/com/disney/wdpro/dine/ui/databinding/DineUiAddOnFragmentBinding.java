package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.GradientView;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.ParallaxView;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.support.views.HyperionButton;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes34.dex */
public final class DineUiAddOnFragmentBinding implements a {
    public final View addOnBottomSheetBackground;
    public final GradientView addOnGradient;
    public final RecyclerView addOnRecyclerView;
    public final ParallaxView addOnStars;
    public final ConstraintLayout buttonFrameLayout;
    public final HyperionButton cancelButton;
    public final DineUiAddOnBottomSheetViewBinding dineAddOnBottomSheet;
    public final HyperionButton mainButton;
    private final ConstraintLayout rootView;
    public final Guideline starsGuideline;

    private DineUiAddOnFragmentBinding(ConstraintLayout constraintLayout, View view, GradientView gradientView, RecyclerView recyclerView, ParallaxView parallaxView, ConstraintLayout constraintLayout2, HyperionButton hyperionButton, DineUiAddOnBottomSheetViewBinding dineUiAddOnBottomSheetViewBinding, HyperionButton hyperionButton2, Guideline guideline) {
        this.rootView = constraintLayout;
        this.addOnBottomSheetBackground = view;
        this.addOnGradient = gradientView;
        this.addOnRecyclerView = recyclerView;
        this.addOnStars = parallaxView;
        this.buttonFrameLayout = constraintLayout2;
        this.cancelButton = hyperionButton;
        this.dineAddOnBottomSheet = dineUiAddOnBottomSheetViewBinding;
        this.mainButton = hyperionButton2;
        this.starsGuideline = guideline;
    }

    public static DineUiAddOnFragmentBinding bind(View view) {
        GradientView gradientViewA;
        RecyclerView recyclerViewA;
        ParallaxView parallaxViewA;
        ConstraintLayout constraintLayoutA;
        HyperionButton hyperionButtonA;
        View viewA;
        Guideline guidelineA;
        int i = R.id.addOnBottomSheetBackground;
        View viewA2 = b.a(view, i);
        if (viewA2 != null && (gradientViewA = b.a(view, (i = R.id.addOnGradient))) != null && (recyclerViewA = b.a(view, (i = R.id.addOnRecyclerView))) != null && (parallaxViewA = b.a(view, (i = R.id.addOnStars))) != null && (constraintLayoutA = b.a(view, (i = R.id.buttonFrameLayout))) != null && (hyperionButtonA = b.a(view, (i = R.id.cancelButton))) != null && (viewA = b.a(view, (i = R.id.dineAddOnBottomSheet))) != null) {
            DineUiAddOnBottomSheetViewBinding dineUiAddOnBottomSheetViewBindingBind = DineUiAddOnBottomSheetViewBinding.bind(viewA);
            i = R.id.mainButton;
            HyperionButton hyperionButtonA2 = b.a(view, i);
            if (hyperionButtonA2 != null && (guidelineA = b.a(view, (i = R.id.starsGuideline))) != null) {
                return new DineUiAddOnFragmentBinding((ConstraintLayout) view, viewA2, gradientViewA, recyclerViewA, parallaxViewA, constraintLayoutA, hyperionButtonA, dineUiAddOnBottomSheetViewBindingBind, hyperionButtonA2, guidelineA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiAddOnFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiAddOnFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_add_on_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
