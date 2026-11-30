package com.disney.wdpro.smed_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.smed_ui.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ActivityWallPaperRedemptionBinding implements ViewBinding {
    public final AppCompatImageView autoGraphImage;
    public final ProgressBar imageProgressBar;
    public final AppCompatImageView resultRootView;
    private final FrameLayout rootView;
    public final LinearLayoutCompat savePicLinearLayout;
    public final AppCompatImageView titleBackImageView;
    public final LinearLayoutCompat titleBackLinearLayout;

    private ActivityWallPaperRedemptionBinding(FrameLayout frameLayout, AppCompatImageView appCompatImageView, ProgressBar progressBar, AppCompatImageView appCompatImageView2, LinearLayoutCompat linearLayoutCompat, AppCompatImageView appCompatImageView3, LinearLayoutCompat linearLayoutCompat2) {
        this.rootView = frameLayout;
        this.autoGraphImage = appCompatImageView;
        this.imageProgressBar = progressBar;
        this.resultRootView = appCompatImageView2;
        this.savePicLinearLayout = linearLayoutCompat;
        this.titleBackImageView = appCompatImageView3;
        this.titleBackLinearLayout = linearLayoutCompat2;
    }

    public static ActivityWallPaperRedemptionBinding bind(View view) {
        int i = R.id.autoGraphImage;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
        if (appCompatImageView != null) {
            i = R.id.imageProgressBar;
            ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i);
            if (progressBar != null) {
                i = R.id.resultRootView;
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                if (appCompatImageView2 != null) {
                    i = R.id.savePicLinearLayout;
                    LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
                    if (linearLayoutCompat != null) {
                        i = R.id.titleBackImageView;
                        AppCompatImageView appCompatImageView3 = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                        if (appCompatImageView3 != null) {
                            i = R.id.titleBackLinearLayout;
                            LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
                            if (linearLayoutCompat2 != null) {
                                return new ActivityWallPaperRedemptionBinding((FrameLayout) view, appCompatImageView, progressBar, appCompatImageView2, linearLayoutCompat, appCompatImageView3, linearLayoutCompat2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivityWallPaperRedemptionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityWallPaperRedemptionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_wall_paper_redemption, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
