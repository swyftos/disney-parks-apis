package com.disney.wdpro.mstemplate.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.mstemplate.R;
import com.disney.wdpro.mstemplate.view.ProgressImageView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ActivityCutCompileBinding implements ViewBinding {
    public final View bgCompileCover;
    public final AppCompatImageView bgCompileLoadingTopImg;
    public final AppCompatImageView bgCompileTitleDes;
    public final ConstraintLayout compileLoadingContainer;
    public final View compileTitleDesCenterGuideline;
    public final AppCompatImageView imgCloseIcon;
    public final AppCompatImageView imgCompileCover;
    public final ProgressImageView progressImage;
    private final ConstraintLayout rootView;
    public final AppCompatTextView textCompileDescription;
    public final AppCompatTextView textCompileSuccessRetry;
    public final AppCompatTextView textCompileTitle;
    public final AppCompatTextView tvProgressText;

    private ActivityCutCompileBinding(ConstraintLayout constraintLayout, View view, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, ConstraintLayout constraintLayout2, View view2, AppCompatImageView appCompatImageView3, AppCompatImageView appCompatImageView4, ProgressImageView progressImageView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4) {
        this.rootView = constraintLayout;
        this.bgCompileCover = view;
        this.bgCompileLoadingTopImg = appCompatImageView;
        this.bgCompileTitleDes = appCompatImageView2;
        this.compileLoadingContainer = constraintLayout2;
        this.compileTitleDesCenterGuideline = view2;
        this.imgCloseIcon = appCompatImageView3;
        this.imgCompileCover = appCompatImageView4;
        this.progressImage = progressImageView;
        this.textCompileDescription = appCompatTextView;
        this.textCompileSuccessRetry = appCompatTextView2;
        this.textCompileTitle = appCompatTextView3;
        this.tvProgressText = appCompatTextView4;
    }

    public static ActivityCutCompileBinding bind(View view) {
        int i = R.id.bg_compile_cover;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById != null) {
            i = R.id.bg_compile_loading_top_img;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
            if (appCompatImageView != null) {
                i = R.id.bg_compile_title_des;
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                if (appCompatImageView2 != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i = R.id.compile_title_des_center_guideline;
                    View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i);
                    if (viewFindChildViewById2 != null) {
                        i = R.id.img_close_icon;
                        AppCompatImageView appCompatImageView3 = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                        if (appCompatImageView3 != null) {
                            i = R.id.img_compile_cover;
                            AppCompatImageView appCompatImageView4 = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                            if (appCompatImageView4 != null) {
                                i = R.id.progress_image;
                                ProgressImageView progressImageView = (ProgressImageView) ViewBindings.findChildViewById(view, i);
                                if (progressImageView != null) {
                                    i = R.id.text_compile_description;
                                    AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
                                    if (appCompatTextView != null) {
                                        i = R.id.text_compile_success_retry;
                                        AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
                                        if (appCompatTextView2 != null) {
                                            i = R.id.text_compile_title;
                                            AppCompatTextView appCompatTextView3 = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
                                            if (appCompatTextView3 != null) {
                                                i = R.id.tv_progress_text;
                                                AppCompatTextView appCompatTextView4 = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
                                                if (appCompatTextView4 != null) {
                                                    return new ActivityCutCompileBinding(constraintLayout, viewFindChildViewById, appCompatImageView, appCompatImageView2, constraintLayout, viewFindChildViewById2, appCompatImageView3, appCompatImageView4, progressImageView, appCompatTextView, appCompatTextView2, appCompatTextView3, appCompatTextView4);
                                                }
                                            }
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

    public static ActivityCutCompileBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityCutCompileBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_cut_compile, viewGroup, false);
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
