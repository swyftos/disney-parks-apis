package com.disney.wdpro.myplanrevamp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.myplanrevamp.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class NoPlanLayoutBinding implements ViewBinding {
    public final ImageView allPlanIv;
    public final ImageView areaIv;
    public final LottieAnimationView areaLottieView;
    public final View bgView;
    public final Guideline guideLine;
    public final MaterialTextView neutralTv;
    public final Button positiveBtn;
    private final ConstraintLayout rootView;
    public final ImageView titleIv;

    private NoPlanLayoutBinding(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, LottieAnimationView lottieAnimationView, View view, Guideline guideline, MaterialTextView materialTextView, Button button, ImageView imageView3) {
        this.rootView = constraintLayout;
        this.allPlanIv = imageView;
        this.areaIv = imageView2;
        this.areaLottieView = lottieAnimationView;
        this.bgView = view;
        this.guideLine = guideline;
        this.neutralTv = materialTextView;
        this.positiveBtn = button;
        this.titleIv = imageView3;
    }

    public static NoPlanLayoutBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.all_plan_iv;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.area_iv;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView2 != null) {
                i = R.id.area_lottie_view;
                LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
                if (lottieAnimationView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.bg_view))) != null) {
                    i = R.id.guide_line;
                    Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
                    if (guideline != null) {
                        i = R.id.neutral_tv;
                        MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                        if (materialTextView != null) {
                            i = R.id.positive_btn;
                            Button button = (Button) ViewBindings.findChildViewById(view, i);
                            if (button != null) {
                                i = R.id.title_iv;
                                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                                if (imageView3 != null) {
                                    return new NoPlanLayoutBinding((ConstraintLayout) view, imageView, imageView2, lottieAnimationView, viewFindChildViewById, guideline, materialTextView, button, imageView3);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static NoPlanLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static NoPlanLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.no_plan_layout, viewGroup, false);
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
