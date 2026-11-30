package com.disney.wdpro.glimmer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.glimmer.R$id;
import com.disney.wdpro.glimmer.R$layout;
import com.disney.wdpro.glimmer.widget.CustomVideoPlayView;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ViewGlimmerEntryBinding implements ViewBinding {
    public final LinearLayoutCompat bottomLayout;
    public final LinearLayoutCompat bottomSubtitleLayout;
    public final AppCompatTextView bottomSubtitleTextView;
    public final View clickAreaView;
    public final AppCompatImageView closeImageview;
    public final AppCompatImageView lastFrameImageview;
    public final AppCompatImageView lastFrameImageviewFront;
    public final RelativeLayout lastFrameLayout;
    public final LayoutInitLoadingViewBinding loadingLayout;
    public final LinearLayoutCompat ownedStarLayout;
    public final AppCompatTextView ownedStarTextView;
    private final ConstraintLayout rootView;
    public final RelativeLayout starTipLayout;
    public final MaterialTextView starTipsBottomTextView;
    public final AppCompatImageView starTipsImageView;
    public final AppCompatTextView starTipsTextView;
    public final MaterialTextView titleTipsTextView;
    public final CustomVideoPlayView videoView;

    private ViewGlimmerEntryBinding(ConstraintLayout constraintLayout, LinearLayoutCompat linearLayoutCompat, LinearLayoutCompat linearLayoutCompat2, AppCompatTextView appCompatTextView, View view, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, RelativeLayout relativeLayout, LayoutInitLoadingViewBinding layoutInitLoadingViewBinding, LinearLayoutCompat linearLayoutCompat3, AppCompatTextView appCompatTextView2, RelativeLayout relativeLayout2, MaterialTextView materialTextView, AppCompatImageView appCompatImageView4, AppCompatTextView appCompatTextView3, MaterialTextView materialTextView2, CustomVideoPlayView customVideoPlayView) {
        this.rootView = constraintLayout;
        this.bottomLayout = linearLayoutCompat;
        this.bottomSubtitleLayout = linearLayoutCompat2;
        this.bottomSubtitleTextView = appCompatTextView;
        this.clickAreaView = view;
        this.closeImageview = appCompatImageView;
        this.lastFrameImageview = appCompatImageView2;
        this.lastFrameImageviewFront = appCompatImageView3;
        this.lastFrameLayout = relativeLayout;
        this.loadingLayout = layoutInitLoadingViewBinding;
        this.ownedStarLayout = linearLayoutCompat3;
        this.ownedStarTextView = appCompatTextView2;
        this.starTipLayout = relativeLayout2;
        this.starTipsBottomTextView = materialTextView;
        this.starTipsImageView = appCompatImageView4;
        this.starTipsTextView = appCompatTextView3;
        this.titleTipsTextView = materialTextView2;
        this.videoView = customVideoPlayView;
    }

    public static ViewGlimmerEntryBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R$id.bottom_layout;
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
        if (linearLayoutCompat != null) {
            i = R$id.bottom_subtitle_layout;
            LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
            if (linearLayoutCompat2 != null) {
                i = R$id.bottom_subtitle_text_view;
                AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
                if (appCompatTextView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R$id.click_area_view))) != null) {
                    i = R$id.close_imageview;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                    if (appCompatImageView != null) {
                        i = R$id.last_frame_imageview;
                        AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                        if (appCompatImageView2 != null) {
                            i = R$id.last_frame_imageview_front;
                            AppCompatImageView appCompatImageView3 = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                            if (appCompatImageView3 != null) {
                                i = R$id.last_frame_layout;
                                RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                if (relativeLayout != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R$id.loading_layout))) != null) {
                                    LayoutInitLoadingViewBinding layoutInitLoadingViewBindingBind = LayoutInitLoadingViewBinding.bind(viewFindChildViewById2);
                                    i = R$id.owned_star_layout;
                                    LinearLayoutCompat linearLayoutCompat3 = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
                                    if (linearLayoutCompat3 != null) {
                                        i = R$id.owned_star_text_view;
                                        AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
                                        if (appCompatTextView2 != null) {
                                            i = R$id.star_tip_layout;
                                            RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                            if (relativeLayout2 != null) {
                                                i = R$id.star_tips_bottom_text_view;
                                                MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                                if (materialTextView != null) {
                                                    i = R$id.star_tips_image_view;
                                                    AppCompatImageView appCompatImageView4 = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                                                    if (appCompatImageView4 != null) {
                                                        i = R$id.star_tips_text_view;
                                                        AppCompatTextView appCompatTextView3 = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
                                                        if (appCompatTextView3 != null) {
                                                            i = R$id.title_tips_text_view;
                                                            MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                                            if (materialTextView2 != null) {
                                                                i = R$id.video_view;
                                                                CustomVideoPlayView customVideoPlayView = (CustomVideoPlayView) ViewBindings.findChildViewById(view, i);
                                                                if (customVideoPlayView != null) {
                                                                    return new ViewGlimmerEntryBinding((ConstraintLayout) view, linearLayoutCompat, linearLayoutCompat2, appCompatTextView, viewFindChildViewById, appCompatImageView, appCompatImageView2, appCompatImageView3, relativeLayout, layoutInitLoadingViewBindingBind, linearLayoutCompat3, appCompatTextView2, relativeLayout2, materialTextView, appCompatImageView4, appCompatTextView3, materialTextView2, customVideoPlayView);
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
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewGlimmerEntryBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewGlimmerEntryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.view_glimmer_entry, viewGroup, false);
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
