package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.share_lib.widget.ShareButton;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FragmentFacilityDetailTitleBarBinding implements ViewBinding {
    public final AppCompatImageView backIcon;
    public final View backView;
    public final LottieAnimationView collectLottieAnimationView;
    public final View collectView;
    private final ConstraintLayout rootView;
    public final ShareButton shareBtn;
    public final ConstraintLayout titleBar;
    public final View titleBarDividerView;
    public final MaterialTextView titleText;
    public final AppCompatImageView toolbarBackIcon;
    public final LottieAnimationView toolbarCollectLottieView;

    private FragmentFacilityDetailTitleBarBinding(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, View view, LottieAnimationView lottieAnimationView, View view2, ShareButton shareButton, ConstraintLayout constraintLayout2, View view3, MaterialTextView materialTextView, AppCompatImageView appCompatImageView2, LottieAnimationView lottieAnimationView2) {
        this.rootView = constraintLayout;
        this.backIcon = appCompatImageView;
        this.backView = view;
        this.collectLottieAnimationView = lottieAnimationView;
        this.collectView = view2;
        this.shareBtn = shareButton;
        this.titleBar = constraintLayout2;
        this.titleBarDividerView = view3;
        this.titleText = materialTextView;
        this.toolbarBackIcon = appCompatImageView2;
        this.toolbarCollectLottieView = lottieAnimationView2;
    }

    public static FragmentFacilityDetailTitleBarBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R.id.backIcon;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
        if (appCompatImageView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.backView))) != null) {
            i = R.id.collectLottieAnimationView;
            LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
            if (lottieAnimationView != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.collectView))) != null) {
                i = R.id.shareBtn;
                ShareButton shareButton = (ShareButton) ViewBindings.findChildViewById(view, i);
                if (shareButton != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i = R.id.titleBarDividerView;
                    View viewFindChildViewById3 = ViewBindings.findChildViewById(view, i);
                    if (viewFindChildViewById3 != null) {
                        i = R.id.titleText;
                        MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                        if (materialTextView != null) {
                            i = R.id.toolbarBackIcon;
                            AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                            if (appCompatImageView2 != null) {
                                i = R.id.toolbarCollectLottieView;
                                LottieAnimationView lottieAnimationView2 = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
                                if (lottieAnimationView2 != null) {
                                    return new FragmentFacilityDetailTitleBarBinding(constraintLayout, appCompatImageView, viewFindChildViewById, lottieAnimationView, viewFindChildViewById2, shareButton, constraintLayout, viewFindChildViewById3, materialTextView, appCompatImageView2, lottieAnimationView2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentFacilityDetailTitleBarBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentFacilityDetailTitleBarBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_facility_detail_title_bar, viewGroup, false);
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
