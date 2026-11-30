package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.support.widget.Loader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class FragmentDineReservationConflictBinding implements a {
    public final Loader conflictExperienceLoader;
    public final ScrollView dineConflictScrollView;
    public final LayoutDineReservationConflictExperienceBinding layoutDineConflictExperience;
    private final FrameLayout rootView;
    public final TextView tvDineConflictSelection;

    private FragmentDineReservationConflictBinding(FrameLayout frameLayout, Loader loader, ScrollView scrollView, LayoutDineReservationConflictExperienceBinding layoutDineReservationConflictExperienceBinding, TextView textView) {
        this.rootView = frameLayout;
        this.conflictExperienceLoader = loader;
        this.dineConflictScrollView = scrollView;
        this.layoutDineConflictExperience = layoutDineReservationConflictExperienceBinding;
        this.tvDineConflictSelection = textView;
    }

    public static FragmentDineReservationConflictBinding bind(View view) {
        View viewA;
        int i = R.id.conflictExperienceLoader;
        Loader loaderA = b.a(view, i);
        if (loaderA != null) {
            i = R.id.dine_conflict_scroll_view;
            ScrollView scrollView = (ScrollView) b.a(view, i);
            if (scrollView != null && (viewA = b.a(view, (i = R.id.layout_dine_conflict_experience))) != null) {
                LayoutDineReservationConflictExperienceBinding layoutDineReservationConflictExperienceBindingBind = LayoutDineReservationConflictExperienceBinding.bind(viewA);
                i = R.id.tv_dine_conflict_selection;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    return new FragmentDineReservationConflictBinding((FrameLayout) view, loaderA, scrollView, layoutDineReservationConflictExperienceBindingBind, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentDineReservationConflictBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentDineReservationConflictBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_dine_reservation_conflict, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
