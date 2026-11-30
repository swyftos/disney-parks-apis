package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.support.views.HyperionButton;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiSpecialRequestsFragmentBinding implements a {
    private final ConstraintLayout rootView;
    public final HyperionButton saveCta;
    public final FrameLayout saveCtaFrameLayout;
    public final RecyclerView specialRequestsRecyclerView;

    private DineUiSpecialRequestsFragmentBinding(ConstraintLayout constraintLayout, HyperionButton hyperionButton, FrameLayout frameLayout, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.saveCta = hyperionButton;
        this.saveCtaFrameLayout = frameLayout;
        this.specialRequestsRecyclerView = recyclerView;
    }

    public static DineUiSpecialRequestsFragmentBinding bind(View view) {
        RecyclerView recyclerViewA;
        int i = R.id.save_cta;
        HyperionButton hyperionButtonA = b.a(view, i);
        if (hyperionButtonA != null) {
            i = R.id.saveCtaFrameLayout;
            FrameLayout frameLayout = (FrameLayout) b.a(view, i);
            if (frameLayout != null && (recyclerViewA = b.a(view, (i = R.id.special_requests_recycler_view))) != null) {
                return new DineUiSpecialRequestsFragmentBinding((ConstraintLayout) view, hyperionButtonA, frameLayout, recyclerViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiSpecialRequestsFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiSpecialRequestsFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_special_requests_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
