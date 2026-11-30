package com.disney.wdpro.myplanrevamp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.myplanrevamp.widget.DisneyTitleBarView;
import com.disney.wdpro.support.views.LoadFailedView;
import com.disney.wdpro.support.views.SlideRecyclerView;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class TemplateListLayoutBinding implements ViewBinding {
    public final ConstraintLayout contentCl;
    public final LoadFailedView loadFailedLayout;
    public final SlideRecyclerView recyclerView;
    public final PtrBaseContainer refreshLayout;
    private final ConstraintLayout rootView;
    public final DisneyTitleBarView titleBar;

    private TemplateListLayoutBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, LoadFailedView loadFailedView, SlideRecyclerView slideRecyclerView, PtrBaseContainer ptrBaseContainer, DisneyTitleBarView disneyTitleBarView) {
        this.rootView = constraintLayout;
        this.contentCl = constraintLayout2;
        this.loadFailedLayout = loadFailedView;
        this.recyclerView = slideRecyclerView;
        this.refreshLayout = ptrBaseContainer;
        this.titleBar = disneyTitleBarView;
    }

    public static TemplateListLayoutBinding bind(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.load_failed_layout;
        LoadFailedView loadFailedView = (LoadFailedView) ViewBindings.findChildViewById(view, i);
        if (loadFailedView != null) {
            i = R.id.recycler_view;
            SlideRecyclerView slideRecyclerView = (SlideRecyclerView) ViewBindings.findChildViewById(view, i);
            if (slideRecyclerView != null) {
                i = com.disney.wdpro.tangram_ui.R.id.refresh_layout;
                PtrBaseContainer ptrBaseContainer = (PtrBaseContainer) ViewBindings.findChildViewById(view, i);
                if (ptrBaseContainer != null) {
                    i = R.id.title_bar;
                    DisneyTitleBarView disneyTitleBarView = (DisneyTitleBarView) ViewBindings.findChildViewById(view, i);
                    if (disneyTitleBarView != null) {
                        return new TemplateListLayoutBinding(constraintLayout, constraintLayout, loadFailedView, slideRecyclerView, ptrBaseContainer, disneyTitleBarView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static TemplateListLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static TemplateListLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.template_list_layout, viewGroup, false);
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
