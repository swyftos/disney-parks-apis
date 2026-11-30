package com.disney.wdpro.myplanrevamp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.myplanrevamp.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class DisneyTitleBarLayoutBinding implements ViewBinding {
    public final AppCompatImageView backIv;
    public final View bottomDivider;
    public final Guideline endGl;
    public final View matchBottomDivider;
    public final AppCompatImageView rightIv;
    public final LinearLayout rightLl;
    public final MaterialTextView rightTv;
    private final ConstraintLayout rootView;
    public final AppCompatImageView secondRightIv;
    public final Guideline startGl;
    public final ConstraintLayout titleBarCl;
    public final MaterialTextView titleTv;

    private DisneyTitleBarLayoutBinding(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, View view, Guideline guideline, View view2, AppCompatImageView appCompatImageView2, LinearLayout linearLayout, MaterialTextView materialTextView, AppCompatImageView appCompatImageView3, Guideline guideline2, ConstraintLayout constraintLayout2, MaterialTextView materialTextView2) {
        this.rootView = constraintLayout;
        this.backIv = appCompatImageView;
        this.bottomDivider = view;
        this.endGl = guideline;
        this.matchBottomDivider = view2;
        this.rightIv = appCompatImageView2;
        this.rightLl = linearLayout;
        this.rightTv = materialTextView;
        this.secondRightIv = appCompatImageView3;
        this.startGl = guideline2;
        this.titleBarCl = constraintLayout2;
        this.titleTv = materialTextView2;
    }

    public static DisneyTitleBarLayoutBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R.id.back_iv;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
        if (appCompatImageView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.bottom_divider))) != null) {
            i = R.id.end_gl;
            Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
            if (guideline != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.match_bottom_divider))) != null) {
                i = R.id.right_iv;
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                if (appCompatImageView2 != null) {
                    i = R.id.right_ll;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout != null) {
                        i = R.id.right_tv;
                        MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                        if (materialTextView != null) {
                            i = R.id.second_right_iv;
                            AppCompatImageView appCompatImageView3 = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                            if (appCompatImageView3 != null) {
                                i = R.id.start_gl;
                                Guideline guideline2 = (Guideline) ViewBindings.findChildViewById(view, i);
                                if (guideline2 != null) {
                                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                    i = R.id.title_tv;
                                    MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                    if (materialTextView2 != null) {
                                        return new DisneyTitleBarLayoutBinding(constraintLayout, appCompatImageView, viewFindChildViewById, guideline, viewFindChildViewById2, appCompatImageView2, linearLayout, materialTextView, appCompatImageView3, guideline2, constraintLayout, materialTextView2);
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

    public static DisneyTitleBarLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DisneyTitleBarLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.disney_title_bar_layout, viewGroup, false);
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
