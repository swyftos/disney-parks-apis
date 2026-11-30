package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.support.dashboard.PillButton;
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class AttractionPreviewWallEmptyViewBinding implements a {
    public final RelativeLayout attractionEmptyViewContent;
    public final PillButton btnGoToGallery;
    public final FrameLayout btnGoToGalleryFrameLayout;
    public final LottieAnimationView lottieAnimationViewCastle;
    private final RelativeLayout rootView;
    public final GlueTextView textEmptyAttractionBody;

    private AttractionPreviewWallEmptyViewBinding(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, PillButton pillButton, FrameLayout frameLayout, LottieAnimationView lottieAnimationView, GlueTextView glueTextView) {
        this.rootView = relativeLayout;
        this.attractionEmptyViewContent = relativeLayout2;
        this.btnGoToGallery = pillButton;
        this.btnGoToGalleryFrameLayout = frameLayout;
        this.lottieAnimationViewCastle = lottieAnimationView;
        this.textEmptyAttractionBody = glueTextView;
    }

    public static AttractionPreviewWallEmptyViewBinding bind(View view) {
        LottieAnimationView lottieAnimationViewA;
        GlueTextView glueTextViewA;
        RelativeLayout relativeLayout = (RelativeLayout) view;
        int i = R.id.btn_go_to_gallery;
        PillButton pillButtonA = b.a(view, i);
        if (pillButtonA != null) {
            i = R.id.btn_go_to_gallery_frameLayout;
            FrameLayout frameLayout = (FrameLayout) b.a(view, i);
            if (frameLayout != null && (lottieAnimationViewA = b.a(view, (i = R.id.lottie_animation_view_castle))) != null && (glueTextViewA = b.a(view, (i = R.id.text_empty_attraction_body))) != null) {
                return new AttractionPreviewWallEmptyViewBinding(relativeLayout, relativeLayout, pillButtonA, frameLayout, lottieAnimationViewA, glueTextViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static AttractionPreviewWallEmptyViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static AttractionPreviewWallEmptyViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.attraction_preview_wall_empty_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
