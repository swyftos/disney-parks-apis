package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class MissingPhotosBannerBinding implements a {
    public final ImageView linkPhotosArrow;
    public final GlueTextView linkPhotosHeadline;
    public final ImageView linkPhotosIcon;
    public final ConstraintLayout linkPhotosRowContainer;
    public final View missingPhotosBannerDivider;
    private final ConstraintLayout rootView;
    public final GlueTextView titleHeaderMissingPhotos;
    public final GlueTextView titleSubheaderMissingPhotos;
    public final ImageView visitSupportArrow;
    public final GlueTextView visitSupportHeadline;
    public final ImageView visitSupportIcon;
    public final ConstraintLayout visitSupportRowContainer;

    private MissingPhotosBannerBinding(ConstraintLayout constraintLayout, ImageView imageView, GlueTextView glueTextView, ImageView imageView2, ConstraintLayout constraintLayout2, View view, GlueTextView glueTextView2, GlueTextView glueTextView3, ImageView imageView3, GlueTextView glueTextView4, ImageView imageView4, ConstraintLayout constraintLayout3) {
        this.rootView = constraintLayout;
        this.linkPhotosArrow = imageView;
        this.linkPhotosHeadline = glueTextView;
        this.linkPhotosIcon = imageView2;
        this.linkPhotosRowContainer = constraintLayout2;
        this.missingPhotosBannerDivider = view;
        this.titleHeaderMissingPhotos = glueTextView2;
        this.titleSubheaderMissingPhotos = glueTextView3;
        this.visitSupportArrow = imageView3;
        this.visitSupportHeadline = glueTextView4;
        this.visitSupportIcon = imageView4;
        this.visitSupportRowContainer = constraintLayout3;
    }

    public static MissingPhotosBannerBinding bind(View view) {
        GlueTextView glueTextViewA;
        ConstraintLayout constraintLayoutA;
        View viewA;
        GlueTextView glueTextViewA2;
        GlueTextView glueTextViewA3;
        GlueTextView glueTextViewA4;
        ConstraintLayout constraintLayoutA2;
        int i = R.id.link_photos_arrow;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null && (glueTextViewA = b.a(view, (i = R.id.link_photos_headline))) != null) {
            i = R.id.link_photos_icon;
            ImageView imageView2 = (ImageView) b.a(view, i);
            if (imageView2 != null && (constraintLayoutA = b.a(view, (i = R.id.link_photos_row_container))) != null && (viewA = b.a(view, (i = R.id.missing_photos_banner_divider))) != null && (glueTextViewA2 = b.a(view, (i = R.id.title_header_missing_photos))) != null && (glueTextViewA3 = b.a(view, (i = R.id.title_subheader_missing_photos))) != null) {
                i = R.id.visit_support_arrow;
                ImageView imageView3 = (ImageView) b.a(view, i);
                if (imageView3 != null && (glueTextViewA4 = b.a(view, (i = R.id.visit_support_headline))) != null) {
                    i = R.id.visit_support_icon;
                    ImageView imageView4 = (ImageView) b.a(view, i);
                    if (imageView4 != null && (constraintLayoutA2 = b.a(view, (i = R.id.visit_support_row_container))) != null) {
                        return new MissingPhotosBannerBinding((ConstraintLayout) view, imageView, glueTextViewA, imageView2, constraintLayoutA, viewA, glueTextViewA2, glueTextViewA3, imageView3, glueTextViewA4, imageView4, constraintLayoutA2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MissingPhotosBannerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MissingPhotosBannerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.missing_photos_banner, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
