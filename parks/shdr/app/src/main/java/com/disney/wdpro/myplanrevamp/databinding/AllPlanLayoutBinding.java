package com.disney.wdpro.myplanrevamp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.myplanrevamp.widget.DisneyTitleBarView;
import com.disney.wdpro.support.views.LoadFailedView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class AllPlanLayoutBinding implements ViewBinding {
    public final RecyclerView allPlanListRv;
    public final MaterialButton createNewPlanBtn;
    public final MaterialTextView emptyFirstTipTv;
    public final AppCompatImageView emptyIv;
    public final LinearLayout emptyLl;
    public final MaterialTextView emptySecondTipTv;
    public final LinearLayout hasListLl;
    public final LoadFailedView loadFailedLayout;
    private final ConstraintLayout rootView;
    public final DisneyTitleBarView titleBar;

    private AllPlanLayoutBinding(ConstraintLayout constraintLayout, RecyclerView recyclerView, MaterialButton materialButton, MaterialTextView materialTextView, AppCompatImageView appCompatImageView, LinearLayout linearLayout, MaterialTextView materialTextView2, LinearLayout linearLayout2, LoadFailedView loadFailedView, DisneyTitleBarView disneyTitleBarView) {
        this.rootView = constraintLayout;
        this.allPlanListRv = recyclerView;
        this.createNewPlanBtn = materialButton;
        this.emptyFirstTipTv = materialTextView;
        this.emptyIv = appCompatImageView;
        this.emptyLl = linearLayout;
        this.emptySecondTipTv = materialTextView2;
        this.hasListLl = linearLayout2;
        this.loadFailedLayout = loadFailedView;
        this.titleBar = disneyTitleBarView;
    }

    public static AllPlanLayoutBinding bind(View view) {
        int i = R.id.all_plan_list_rv;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
        if (recyclerView != null) {
            i = R.id.create_new_plan_btn;
            MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(view, i);
            if (materialButton != null) {
                i = R.id.empty_first_tip_tv;
                MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                if (materialTextView != null) {
                    i = R.id.empty_iv;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                    if (appCompatImageView != null) {
                        i = R.id.empty_ll;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout != null) {
                            i = R.id.empty_second_tip_tv;
                            MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                            if (materialTextView2 != null) {
                                i = R.id.has_list_ll;
                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                if (linearLayout2 != null) {
                                    i = R.id.load_failed_layout;
                                    LoadFailedView loadFailedView = (LoadFailedView) ViewBindings.findChildViewById(view, i);
                                    if (loadFailedView != null) {
                                        i = R.id.title_bar;
                                        DisneyTitleBarView disneyTitleBarView = (DisneyTitleBarView) ViewBindings.findChildViewById(view, i);
                                        if (disneyTitleBarView != null) {
                                            return new AllPlanLayoutBinding((ConstraintLayout) view, recyclerView, materialButton, materialTextView, appCompatImageView, linearLayout, materialTextView2, linearLayout2, loadFailedView, disneyTitleBarView);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static AllPlanLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static AllPlanLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.all_plan_layout, viewGroup, false);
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
