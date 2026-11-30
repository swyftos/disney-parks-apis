package com.disney.wdpro.tangram_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.tangram_ui.R;
import com.disney.wdpro.tangram_ui.basicCell.widget.RoundedConnerConstraintLayout;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ViewColdKnowledCardBinding implements ViewBinding {
    public final MaterialTextView desc;
    public final ConstraintLayout fCover;
    public final Guideline gEnd;
    public final Guideline gStart;
    public final AppCompatImageView image;
    private final ConstraintLayout rootView;
    public final RoundedConnerConstraintLayout roundedConstraintLayout;
    public final MaterialTextView title;

    private ViewColdKnowledCardBinding(ConstraintLayout constraintLayout, MaterialTextView materialTextView, ConstraintLayout constraintLayout2, Guideline guideline, Guideline guideline2, AppCompatImageView appCompatImageView, RoundedConnerConstraintLayout roundedConnerConstraintLayout, MaterialTextView materialTextView2) {
        this.rootView = constraintLayout;
        this.desc = materialTextView;
        this.fCover = constraintLayout2;
        this.gEnd = guideline;
        this.gStart = guideline2;
        this.image = appCompatImageView;
        this.roundedConstraintLayout = roundedConnerConstraintLayout;
        this.title = materialTextView2;
    }

    public static ViewColdKnowledCardBinding bind(View view) {
        int i = R.id.desc;
        MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
        if (materialTextView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.g_end;
            Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
            if (guideline != null) {
                i = R.id.g_start;
                Guideline guideline2 = (Guideline) ViewBindings.findChildViewById(view, i);
                if (guideline2 != null) {
                    i = R.id.image;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                    if (appCompatImageView != null) {
                        i = R.id.roundedConstraintLayout;
                        RoundedConnerConstraintLayout roundedConnerConstraintLayout = (RoundedConnerConstraintLayout) ViewBindings.findChildViewById(view, i);
                        if (roundedConnerConstraintLayout != null) {
                            i = R.id.title;
                            MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                            if (materialTextView2 != null) {
                                return new ViewColdKnowledCardBinding(constraintLayout, materialTextView, constraintLayout, guideline, guideline2, appCompatImageView, roundedConnerConstraintLayout, materialTextView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewColdKnowledCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewColdKnowledCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_cold_knowled_card, viewGroup, false);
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
