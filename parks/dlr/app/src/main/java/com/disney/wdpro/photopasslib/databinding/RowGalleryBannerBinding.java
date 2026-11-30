package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.support.views.HyperionButton;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class RowGalleryBannerBinding implements a {
    public final HyperionButton btnGalleryBanner;
    public final ConstraintLayout clStorybookGalleryBanner;
    public final Guideline guidelineBottom;
    public final Guideline guidelineHorizontalCenter;
    public final Guideline guidelineLeft;
    public final Guideline guidelineRight;
    public final Guideline guidelineTop;
    public final ImageView ivBackground;
    private final ConstraintLayout rootView;
    public final TextView tvDescription;
    public final TextView tvTitle;

    private RowGalleryBannerBinding(ConstraintLayout constraintLayout, HyperionButton hyperionButton, ConstraintLayout constraintLayout2, Guideline guideline, Guideline guideline2, Guideline guideline3, Guideline guideline4, Guideline guideline5, ImageView imageView, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.btnGalleryBanner = hyperionButton;
        this.clStorybookGalleryBanner = constraintLayout2;
        this.guidelineBottom = guideline;
        this.guidelineHorizontalCenter = guideline2;
        this.guidelineLeft = guideline3;
        this.guidelineRight = guideline4;
        this.guidelineTop = guideline5;
        this.ivBackground = imageView;
        this.tvDescription = textView;
        this.tvTitle = textView2;
    }

    public static RowGalleryBannerBinding bind(View view) {
        Guideline guidelineA;
        Guideline guidelineA2;
        Guideline guidelineA3;
        Guideline guidelineA4;
        int i = R.id.btn_gallery_banner;
        HyperionButton hyperionButtonA = b.a(view, i);
        if (hyperionButtonA != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.guideline_bottom;
            Guideline guidelineA5 = b.a(view, i);
            if (guidelineA5 != null && (guidelineA = b.a(view, (i = R.id.guideline_horizontal_center))) != null && (guidelineA2 = b.a(view, (i = R.id.guideline_left))) != null && (guidelineA3 = b.a(view, (i = R.id.guideline_right))) != null && (guidelineA4 = b.a(view, (i = R.id.guideline_top))) != null) {
                i = R.id.iv_background;
                ImageView imageView = (ImageView) b.a(view, i);
                if (imageView != null) {
                    i = R.id.tv_description;
                    TextView textView = (TextView) b.a(view, i);
                    if (textView != null) {
                        i = R.id.tv_title;
                        TextView textView2 = (TextView) b.a(view, i);
                        if (textView2 != null) {
                            return new RowGalleryBannerBinding(constraintLayout, hyperionButtonA, constraintLayout, guidelineA5, guidelineA, guidelineA2, guidelineA3, guidelineA4, imageView, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static RowGalleryBannerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static RowGalleryBannerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.row_gallery_banner, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
