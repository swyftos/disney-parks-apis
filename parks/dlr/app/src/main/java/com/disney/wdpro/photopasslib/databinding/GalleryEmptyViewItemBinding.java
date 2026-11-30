package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ScrollView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class GalleryEmptyViewItemBinding implements a {
    public final ImageView emptyGalleryBuyPhotosArrow;
    public final ConstraintLayout emptyGalleryBuyPhotosContainer;
    public final GlueTextView emptyGalleryBuyPhotosDescription;
    public final GlueTextView emptyGalleryBuyPhotosHeader;
    public final ImageView emptyGalleryBuyPhotosIcon;
    public final MissingPhotosBannerBinding emptyGalleryMissingPhotosBanner;
    public final ConstraintLayout galleryEmptyContent;
    public final ImageView galleryEmptyIcon;
    public final Guideline guidelineBegin;
    public final Guideline guidelineEnd;
    private final ScrollView rootView;
    public final ScrollView scrollViewEmptyViewContainer;
    public final AppCompatTextView txtEmptyGalleryHeader;

    private GalleryEmptyViewItemBinding(ScrollView scrollView, ImageView imageView, ConstraintLayout constraintLayout, GlueTextView glueTextView, GlueTextView glueTextView2, ImageView imageView2, MissingPhotosBannerBinding missingPhotosBannerBinding, ConstraintLayout constraintLayout2, ImageView imageView3, Guideline guideline, Guideline guideline2, ScrollView scrollView2, AppCompatTextView appCompatTextView) {
        this.rootView = scrollView;
        this.emptyGalleryBuyPhotosArrow = imageView;
        this.emptyGalleryBuyPhotosContainer = constraintLayout;
        this.emptyGalleryBuyPhotosDescription = glueTextView;
        this.emptyGalleryBuyPhotosHeader = glueTextView2;
        this.emptyGalleryBuyPhotosIcon = imageView2;
        this.emptyGalleryMissingPhotosBanner = missingPhotosBannerBinding;
        this.galleryEmptyContent = constraintLayout2;
        this.galleryEmptyIcon = imageView3;
        this.guidelineBegin = guideline;
        this.guidelineEnd = guideline2;
        this.scrollViewEmptyViewContainer = scrollView2;
        this.txtEmptyGalleryHeader = appCompatTextView;
    }

    public static GalleryEmptyViewItemBinding bind(View view) {
        ConstraintLayout constraintLayoutA;
        GlueTextView glueTextViewA;
        GlueTextView glueTextViewA2;
        View viewA;
        Guideline guidelineA;
        Guideline guidelineA2;
        int i = R.id.empty_gallery_buy_photos_arrow;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null && (constraintLayoutA = b.a(view, (i = R.id.empty_gallery_buy_photos_container))) != null && (glueTextViewA = b.a(view, (i = R.id.empty_gallery_buy_photos_description))) != null && (glueTextViewA2 = b.a(view, (i = R.id.empty_gallery_buy_photos_header))) != null) {
            i = R.id.empty_gallery_buy_photos_icon;
            ImageView imageView2 = (ImageView) b.a(view, i);
            if (imageView2 != null && (viewA = b.a(view, (i = R.id.empty_gallery_missing_photos_banner))) != null) {
                MissingPhotosBannerBinding missingPhotosBannerBindingBind = MissingPhotosBannerBinding.bind(viewA);
                i = R.id.gallery_empty_content;
                ConstraintLayout constraintLayoutA2 = b.a(view, i);
                if (constraintLayoutA2 != null) {
                    i = R.id.gallery_empty_icon;
                    ImageView imageView3 = (ImageView) b.a(view, i);
                    if (imageView3 != null && (guidelineA = b.a(view, (i = R.id.guidelineBegin))) != null && (guidelineA2 = b.a(view, (i = R.id.guidelineEnd))) != null) {
                        ScrollView scrollView = (ScrollView) view;
                        i = R.id.txt_empty_gallery_header;
                        AppCompatTextView appCompatTextViewA = b.a(view, i);
                        if (appCompatTextViewA != null) {
                            return new GalleryEmptyViewItemBinding(scrollView, imageView, constraintLayoutA, glueTextViewA, glueTextViewA2, imageView2, missingPhotosBannerBindingBind, constraintLayoutA2, imageView3, guidelineA, guidelineA2, scrollView, appCompatTextViewA);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static GalleryEmptyViewItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static GalleryEmptyViewItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.gallery_empty_view_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ScrollView getRoot() {
        return this.rootView;
    }
}
