package com.disney.wdpro.hybrid_framework.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.hybrid_framework.R;
import com.disney.wdpro.share_lib.widget.ShareButton;
import com.disney.wdpro.support.views.AnimatedMulanLoadingView;
import com.disney.wdpro.support.views.WatermarkView;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FragmentWebViewBinding implements ViewBinding {
    public final AppCompatImageView closeImageview;
    public final View layoutNetworkError;
    private final RelativeLayout rootView;
    public final ShareButton shareBtn;
    public final MaterialTextView titleTv;
    public final WatermarkView watermarkView;
    public final FrameLayout webViewLayout;
    public final AnimatedMulanLoadingView webViewLoader;

    private FragmentWebViewBinding(RelativeLayout relativeLayout, AppCompatImageView appCompatImageView, View view, ShareButton shareButton, MaterialTextView materialTextView, WatermarkView watermarkView, FrameLayout frameLayout, AnimatedMulanLoadingView animatedMulanLoadingView) {
        this.rootView = relativeLayout;
        this.closeImageview = appCompatImageView;
        this.layoutNetworkError = view;
        this.shareBtn = shareButton;
        this.titleTv = materialTextView;
        this.watermarkView = watermarkView;
        this.webViewLayout = frameLayout;
        this.webViewLoader = animatedMulanLoadingView;
    }

    public static FragmentWebViewBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.close_imageview;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
        if (appCompatImageView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.layout_network_error))) != null) {
            i = R.id.shareBtn;
            ShareButton shareButton = (ShareButton) ViewBindings.findChildViewById(view, i);
            if (shareButton != null) {
                i = R.id.title_tv;
                MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                if (materialTextView != null) {
                    i = R.id.watermarkView;
                    WatermarkView watermarkView = (WatermarkView) ViewBindings.findChildViewById(view, i);
                    if (watermarkView != null) {
                        i = R.id.webView_layout;
                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                        if (frameLayout != null) {
                            i = R.id.webView_loader;
                            AnimatedMulanLoadingView animatedMulanLoadingView = (AnimatedMulanLoadingView) ViewBindings.findChildViewById(view, i);
                            if (animatedMulanLoadingView != null) {
                                return new FragmentWebViewBinding((RelativeLayout) view, appCompatImageView, viewFindChildViewById, shareButton, materialTextView, watermarkView, frameLayout, animatedMulanLoadingView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentWebViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentWebViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_web_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
