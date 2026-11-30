package com.disney.wdpro.facialpass.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.facialpass.ui.views.AnnualPassCardView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class RealNamePassActivationSuccessFragmentBinding implements ViewBinding {
    public final ConstraintLayout activationCardLayout;
    public final AnnualPassCardView activationCardView;
    public final TextView bindAnnualPassTextView;
    public final AppCompatTextView footerContentTextView;
    private final ConstraintLayout rootView;
    public final LinearLayout submitLayout;
    public final AppCompatImageView successBackgroundImageView;
    public final AppCompatImageView titleBackImageView;

    private RealNamePassActivationSuccessFragmentBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, AnnualPassCardView annualPassCardView, TextView textView, AppCompatTextView appCompatTextView, LinearLayout linearLayout, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2) {
        this.rootView = constraintLayout;
        this.activationCardLayout = constraintLayout2;
        this.activationCardView = annualPassCardView;
        this.bindAnnualPassTextView = textView;
        this.footerContentTextView = appCompatTextView;
        this.submitLayout = linearLayout;
        this.successBackgroundImageView = appCompatImageView;
        this.titleBackImageView = appCompatImageView2;
    }

    public static RealNamePassActivationSuccessFragmentBinding bind(View view) {
        int i = R.id.activation_card_layout;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
        if (constraintLayout != null) {
            i = R.id.activation_card_view;
            AnnualPassCardView annualPassCardView = (AnnualPassCardView) ViewBindings.findChildViewById(view, i);
            if (annualPassCardView != null) {
                i = R.id.bind_annual_pass_text_view;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.footer_content_text_view;
                    AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
                    if (appCompatTextView != null) {
                        i = R.id.submit_layout;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout != null) {
                            i = R.id.success_background_image_view;
                            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                            if (appCompatImageView != null) {
                                i = R.id.title_back_imageView;
                                AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                                if (appCompatImageView2 != null) {
                                    return new RealNamePassActivationSuccessFragmentBinding((ConstraintLayout) view, constraintLayout, annualPassCardView, textView, appCompatTextView, linearLayout, appCompatImageView, appCompatImageView2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static RealNamePassActivationSuccessFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static RealNamePassActivationSuccessFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.real_name_pass_activation_success_fragment, viewGroup, false);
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
