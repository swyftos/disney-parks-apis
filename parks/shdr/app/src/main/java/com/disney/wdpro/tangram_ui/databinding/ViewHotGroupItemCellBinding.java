package com.disney.wdpro.tangram_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.tangram_ui.R;
import com.disney.wdpro.tangram_ui.basicCell.widget.RoundedConnerConstraintLayout;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ViewHotGroupItemCellBinding implements ViewBinding {
    public final AppCompatImageView imageView;
    private final ConstraintLayout rootView;
    public final RoundedConnerConstraintLayout roundedConstraintLayout;
    public final MaterialTextView titleTextView;

    private ViewHotGroupItemCellBinding(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, RoundedConnerConstraintLayout roundedConnerConstraintLayout, MaterialTextView materialTextView) {
        this.rootView = constraintLayout;
        this.imageView = appCompatImageView;
        this.roundedConstraintLayout = roundedConnerConstraintLayout;
        this.titleTextView = materialTextView;
    }

    public static ViewHotGroupItemCellBinding bind(View view) {
        int i = R.id.imageView;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
        if (appCompatImageView != null) {
            i = R.id.roundedConstraintLayout;
            RoundedConnerConstraintLayout roundedConnerConstraintLayout = (RoundedConnerConstraintLayout) ViewBindings.findChildViewById(view, i);
            if (roundedConnerConstraintLayout != null) {
                i = R.id.titleTextView;
                MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                if (materialTextView != null) {
                    return new ViewHotGroupItemCellBinding((ConstraintLayout) view, appCompatImageView, roundedConnerConstraintLayout, materialTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewHotGroupItemCellBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewHotGroupItemCellBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_hot_group_item_cell, viewGroup, false);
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
