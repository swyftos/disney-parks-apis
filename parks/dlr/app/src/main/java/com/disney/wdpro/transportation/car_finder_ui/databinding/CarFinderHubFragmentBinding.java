package com.disney.wdpro.transportation.car_finder_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.disney.wdpro.support.widget.LoadingSpinner;
import com.disney.wdpro.transportation.car_finder_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class CarFinderHubFragmentBinding implements a {
    public final Barrier barrier;
    public final View divider;
    public final Group hubGroup;
    public final AboutSectionBinding includeAbout;
    public final ActionSectionBinding includeAction;
    public final LoadingSpinner loader;
    public final View loaderTool;
    private final ConstraintLayout rootView;

    private CarFinderHubFragmentBinding(ConstraintLayout constraintLayout, Barrier barrier, View view, Group group, AboutSectionBinding aboutSectionBinding, ActionSectionBinding actionSectionBinding, LoadingSpinner loadingSpinner, View view2) {
        this.rootView = constraintLayout;
        this.barrier = barrier;
        this.divider = view;
        this.hubGroup = group;
        this.includeAbout = aboutSectionBinding;
        this.includeAction = actionSectionBinding;
        this.loader = loadingSpinner;
        this.loaderTool = view2;
    }

    public static CarFinderHubFragmentBinding bind(View view) {
        View viewA;
        Group groupA;
        View viewA2;
        View viewA3;
        int i = R.id.barrier;
        Barrier barrierA = b.a(view, i);
        if (barrierA != null && (viewA = b.a(view, (i = R.id.divider))) != null && (groupA = b.a(view, (i = R.id.hub_group))) != null && (viewA2 = b.a(view, (i = R.id.include_about))) != null) {
            AboutSectionBinding aboutSectionBindingBind = AboutSectionBinding.bind(viewA2);
            i = R.id.include_action;
            View viewA4 = b.a(view, i);
            if (viewA4 != null) {
                ActionSectionBinding actionSectionBindingBind = ActionSectionBinding.bind(viewA4);
                i = R.id.loader;
                LoadingSpinner loadingSpinnerA = b.a(view, i);
                if (loadingSpinnerA != null && (viewA3 = b.a(view, (i = R.id.loader_tool))) != null) {
                    return new CarFinderHubFragmentBinding((ConstraintLayout) view, barrierA, viewA, groupA, aboutSectionBindingBind, actionSectionBindingBind, loadingSpinnerA, viewA3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CarFinderHubFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CarFinderHubFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.car_finder_hub_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
