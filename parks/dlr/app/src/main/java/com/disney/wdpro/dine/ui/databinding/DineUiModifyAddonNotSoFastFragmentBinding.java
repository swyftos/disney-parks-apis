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
public final class DineUiModifyAddonNotSoFastFragmentBinding implements a {
    public final HyperionButton dineNotSoFastContinueButton;
    public final FrameLayout dineNotSoFastContinueButtonBkg;
    public final WhiteLoaderLayoutBinding dineNotSoFastLoader;
    public final RecyclerView dineNotSoFastRecyclerView;
    private final ConstraintLayout rootView;

    private DineUiModifyAddonNotSoFastFragmentBinding(ConstraintLayout constraintLayout, HyperionButton hyperionButton, FrameLayout frameLayout, WhiteLoaderLayoutBinding whiteLoaderLayoutBinding, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.dineNotSoFastContinueButton = hyperionButton;
        this.dineNotSoFastContinueButtonBkg = frameLayout;
        this.dineNotSoFastLoader = whiteLoaderLayoutBinding;
        this.dineNotSoFastRecyclerView = recyclerView;
    }

    public static DineUiModifyAddonNotSoFastFragmentBinding bind(View view) {
        View viewA;
        int i = R.id.dineNotSoFastContinueButton;
        HyperionButton hyperionButtonA = b.a(view, i);
        if (hyperionButtonA != null) {
            i = R.id.dineNotSoFastContinueButtonBkg;
            FrameLayout frameLayout = (FrameLayout) b.a(view, i);
            if (frameLayout != null && (viewA = b.a(view, (i = R.id.dineNotSoFastLoader))) != null) {
                WhiteLoaderLayoutBinding whiteLoaderLayoutBindingBind = WhiteLoaderLayoutBinding.bind(viewA);
                i = R.id.dineNotSoFastRecyclerView;
                RecyclerView recyclerViewA = b.a(view, i);
                if (recyclerViewA != null) {
                    return new DineUiModifyAddonNotSoFastFragmentBinding((ConstraintLayout) view, hyperionButtonA, frameLayout, whiteLoaderLayoutBindingBind, recyclerViewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiModifyAddonNotSoFastFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiModifyAddonNotSoFastFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_modify_addon_not_so_fast_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
