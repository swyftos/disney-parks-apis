package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.support.views.HyperionButton;
import com.disney.wdpro.support.widget.Loader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiModifyConfirmFragmentBinding implements a {
    public final HyperionButton btnSaveChanges;
    public final RecyclerView dineModifyConfirmRecyclerView;
    public final WhiteLoaderLayoutBinding flBlockerView;
    public final Loader progressLoader;
    private final FrameLayout rootView;

    private DineUiModifyConfirmFragmentBinding(FrameLayout frameLayout, HyperionButton hyperionButton, RecyclerView recyclerView, WhiteLoaderLayoutBinding whiteLoaderLayoutBinding, Loader loader) {
        this.rootView = frameLayout;
        this.btnSaveChanges = hyperionButton;
        this.dineModifyConfirmRecyclerView = recyclerView;
        this.flBlockerView = whiteLoaderLayoutBinding;
        this.progressLoader = loader;
    }

    public static DineUiModifyConfirmFragmentBinding bind(View view) {
        RecyclerView recyclerViewA;
        View viewA;
        int i = R.id.btn_save_changes;
        HyperionButton hyperionButtonA = b.a(view, i);
        if (hyperionButtonA != null && (recyclerViewA = b.a(view, (i = R.id.dineModifyConfirmRecyclerView))) != null && (viewA = b.a(view, (i = R.id.fl_blocker_view))) != null) {
            WhiteLoaderLayoutBinding whiteLoaderLayoutBindingBind = WhiteLoaderLayoutBinding.bind(viewA);
            i = R.id.progress_loader;
            Loader loaderA = b.a(view, i);
            if (loaderA != null) {
                return new DineUiModifyConfirmFragmentBinding((FrameLayout) view, hyperionButtonA, recyclerViewA, whiteLoaderLayoutBindingBind, loaderA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiModifyConfirmFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiModifyConfirmFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_modify_confirm_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
