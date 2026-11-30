package com.disney.wdpro.tangram_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.tangram_ui.R;
import com.disney.wdpro.tangram_ui.basicCell.widget.RoundedConnerConstraintLayout;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ViewUpImageSubtitleBlurBgCellBinding implements ViewBinding {
    public final AppCompatImageView imageView;
    private final ConstraintLayout rootView;
    public final RoundedConnerConstraintLayout roundedConstraintLayout;
    public final MaterialTextView subTitleTextView;
    public final LinearLayoutCompat textContainer;
    public final MaterialTextView titleTextView;

    private ViewUpImageSubtitleBlurBgCellBinding(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, RoundedConnerConstraintLayout roundedConnerConstraintLayout, MaterialTextView materialTextView, LinearLayoutCompat linearLayoutCompat, MaterialTextView materialTextView2) {
        this.rootView = constraintLayout;
        this.imageView = appCompatImageView;
        this.roundedConstraintLayout = roundedConnerConstraintLayout;
        this.subTitleTextView = materialTextView;
        this.textContainer = linearLayoutCompat;
        this.titleTextView = materialTextView2;
    }

    public static ViewUpImageSubtitleBlurBgCellBinding bind(View view) {
        int i = R.id.imageView;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
        if (appCompatImageView != null) {
            i = R.id.roundedConstraintLayout;
            RoundedConnerConstraintLayout roundedConnerConstraintLayout = (RoundedConnerConstraintLayout) ViewBindings.findChildViewById(view, i);
            if (roundedConnerConstraintLayout != null) {
                i = R.id.subTitleTextView;
                MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                if (materialTextView != null) {
                    i = R.id.textContainer;
                    LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
                    if (linearLayoutCompat != null) {
                        i = R.id.titleTextView;
                        MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                        if (materialTextView2 != null) {
                            return new ViewUpImageSubtitleBlurBgCellBinding((ConstraintLayout) view, appCompatImageView, roundedConnerConstraintLayout, materialTextView, linearLayoutCompat, materialTextView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewUpImageSubtitleBlurBgCellBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewUpImageSubtitleBlurBgCellBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_up_image_subtitle_blur_bg_cell, viewGroup, false);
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
