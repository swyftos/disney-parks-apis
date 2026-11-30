package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.views.NestedScrollingPtrContainer;
import com.disney.wdpro.ma.orion.ui.common.views.OrionFabView;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class FragmentOrionExperienceTimeBinding implements a {
    public final ConstraintLayout experienceContainer;
    public final NestedScrollingPtrContainer experiencesPtr;
    private final ConstraintLayout rootView;
    public final RecyclerView rvExperienceList;
    public final OrionFabView topFab;
    public final VistaRadialLoader transparentLoader;
    public final FrameLayout transparentLoaderOverlay;

    private FragmentOrionExperienceTimeBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, NestedScrollingPtrContainer nestedScrollingPtrContainer, RecyclerView recyclerView, OrionFabView orionFabView, VistaRadialLoader vistaRadialLoader, FrameLayout frameLayout) {
        this.rootView = constraintLayout;
        this.experienceContainer = constraintLayout2;
        this.experiencesPtr = nestedScrollingPtrContainer;
        this.rvExperienceList = recyclerView;
        this.topFab = orionFabView;
        this.transparentLoader = vistaRadialLoader;
        this.transparentLoaderOverlay = frameLayout;
    }

    public static FragmentOrionExperienceTimeBinding bind(View view) {
        RecyclerView recyclerViewA;
        VistaRadialLoader vistaRadialLoaderA;
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.experiencesPtr;
        NestedScrollingPtrContainer nestedScrollingPtrContainer = (NestedScrollingPtrContainer) b.a(view, i);
        if (nestedScrollingPtrContainer != null && (recyclerViewA = b.a(view, (i = R.id.rvExperienceList))) != null) {
            i = R.id.topFab;
            OrionFabView orionFabView = (OrionFabView) b.a(view, i);
            if (orionFabView != null && (vistaRadialLoaderA = b.a(view, (i = R.id.transparentLoader))) != null) {
                i = R.id.transparentLoaderOverlay;
                FrameLayout frameLayout = (FrameLayout) b.a(view, i);
                if (frameLayout != null) {
                    return new FragmentOrionExperienceTimeBinding(constraintLayout, constraintLayout, nestedScrollingPtrContainer, recyclerViewA, orionFabView, vistaRadialLoaderA, frameLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentOrionExperienceTimeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentOrionExperienceTimeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_orion_experience_time, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
