package com.disney.wdpro.media_player_lib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.media_player_lib.R$id;
import com.disney.wdpro.media_player_lib.R$layout;
import com.disney.wdpro.media_player_lib.banner.controller.progressIndicator.segmentedProgressBar.SegmentedProgressBar;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ViewProgressBannerIndicatorMergeBinding implements ViewBinding {
    public final SegmentedProgressBar progressBar;
    private final View rootView;
    public final MaterialTextView subTitle;
    public final MaterialTextView title;

    private ViewProgressBannerIndicatorMergeBinding(View view, SegmentedProgressBar segmentedProgressBar, MaterialTextView materialTextView, MaterialTextView materialTextView2) {
        this.rootView = view;
        this.progressBar = segmentedProgressBar;
        this.subTitle = materialTextView;
        this.title = materialTextView2;
    }

    public static ViewProgressBannerIndicatorMergeBinding bind(View view) {
        int i = R$id.progress_bar;
        SegmentedProgressBar segmentedProgressBar = (SegmentedProgressBar) ViewBindings.findChildViewById(view, i);
        if (segmentedProgressBar != null) {
            i = R$id.subTitle;
            MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
            if (materialTextView != null) {
                i = R$id.title;
                MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                if (materialTextView2 != null) {
                    return new ViewProgressBannerIndicatorMergeBinding(view, segmentedProgressBar, materialTextView, materialTextView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewProgressBannerIndicatorMergeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R$layout.view_progress_banner_indicator_merge, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.rootView;
    }
}
