package com.disney.wdpro.myplanrevamp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.myplanrevamp.widget.DisneyTitleBarView;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class EditPlanLayoutBinding implements ViewBinding {
    public final MaterialTextView deletePlanTv;
    public final View divider;
    public final ConstraintLayout planDateCl;
    public final MaterialTextView planDateKeyTv;
    public final MaterialTextView planDateValueTv;
    public final ConstraintLayout planNameCl;
    public final MaterialTextView planNameKeyTv;
    public final MaterialTextView planNameValueTv;
    private final ConstraintLayout rootView;
    public final DisneyTitleBarView titleBar;

    private EditPlanLayoutBinding(ConstraintLayout constraintLayout, MaterialTextView materialTextView, View view, ConstraintLayout constraintLayout2, MaterialTextView materialTextView2, MaterialTextView materialTextView3, ConstraintLayout constraintLayout3, MaterialTextView materialTextView4, MaterialTextView materialTextView5, DisneyTitleBarView disneyTitleBarView) {
        this.rootView = constraintLayout;
        this.deletePlanTv = materialTextView;
        this.divider = view;
        this.planDateCl = constraintLayout2;
        this.planDateKeyTv = materialTextView2;
        this.planDateValueTv = materialTextView3;
        this.planNameCl = constraintLayout3;
        this.planNameKeyTv = materialTextView4;
        this.planNameValueTv = materialTextView5;
        this.titleBar = disneyTitleBarView;
    }

    public static EditPlanLayoutBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.delete_plan_tv;
        MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
        if (materialTextView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.divider))) != null) {
            i = R.id.plan_date_cl;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
            if (constraintLayout != null) {
                i = R.id.plan_date_key_tv;
                MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                if (materialTextView2 != null) {
                    i = R.id.plan_date_value_tv;
                    MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                    if (materialTextView3 != null) {
                        i = R.id.plan_name_cl;
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                        if (constraintLayout2 != null) {
                            i = R.id.plan_name_key_tv;
                            MaterialTextView materialTextView4 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                            if (materialTextView4 != null) {
                                i = R.id.plan_name_value_tv;
                                MaterialTextView materialTextView5 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                if (materialTextView5 != null) {
                                    i = R.id.title_bar;
                                    DisneyTitleBarView disneyTitleBarView = (DisneyTitleBarView) ViewBindings.findChildViewById(view, i);
                                    if (disneyTitleBarView != null) {
                                        return new EditPlanLayoutBinding((ConstraintLayout) view, materialTextView, viewFindChildViewById, constraintLayout, materialTextView2, materialTextView3, constraintLayout2, materialTextView4, materialTextView5, disneyTitleBarView);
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

    public static EditPlanLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EditPlanLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.edit_plan_layout, viewGroup, false);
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
