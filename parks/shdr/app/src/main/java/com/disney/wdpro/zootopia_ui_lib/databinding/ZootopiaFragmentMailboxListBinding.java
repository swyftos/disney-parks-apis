package com.disney.wdpro.zootopia_ui_lib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.support.views.SlideRecyclerView;
import com.disney.wdpro.support.widget.Loader;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import com.disney.wdpro.zootopia_ui_lib.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ZootopiaFragmentMailboxListBinding implements ViewBinding {
    public final LinearLayout llEmptyView;
    public final Loader loader;
    public final PtrBaseContainer refreshLayout;
    private final ConstraintLayout rootView;
    public final SlideRecyclerView rvMailList;
    public final TextView tvEmptyTips;

    private ZootopiaFragmentMailboxListBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, Loader loader, PtrBaseContainer ptrBaseContainer, SlideRecyclerView slideRecyclerView, TextView textView) {
        this.rootView = constraintLayout;
        this.llEmptyView = linearLayout;
        this.loader = loader;
        this.refreshLayout = ptrBaseContainer;
        this.rvMailList = slideRecyclerView;
        this.tvEmptyTips = textView;
    }

    public static ZootopiaFragmentMailboxListBinding bind(View view) {
        int i = R.id.llEmptyView;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.loader;
            Loader loader = (Loader) ViewBindings.findChildViewById(view, i);
            if (loader != null) {
                i = R.id.refreshLayout;
                PtrBaseContainer ptrBaseContainer = (PtrBaseContainer) ViewBindings.findChildViewById(view, i);
                if (ptrBaseContainer != null) {
                    i = R.id.rvMailList;
                    SlideRecyclerView slideRecyclerView = (SlideRecyclerView) ViewBindings.findChildViewById(view, i);
                    if (slideRecyclerView != null) {
                        i = R.id.tvEmptyTips;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            return new ZootopiaFragmentMailboxListBinding((ConstraintLayout) view, linearLayout, loader, ptrBaseContainer, slideRecyclerView, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ZootopiaFragmentMailboxListBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ZootopiaFragmentMailboxListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.zootopia_fragment_mailbox_list, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
