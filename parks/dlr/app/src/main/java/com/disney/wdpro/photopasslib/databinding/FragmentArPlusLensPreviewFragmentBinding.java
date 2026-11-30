package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Space;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.ui.PlayerView;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class FragmentArPlusLensPreviewFragmentBinding implements a {
    public final AppCompatImageView arPlusImagePreview;
    public final Space arPlusPreviewButtonsSpace;
    public final ConstraintLayout arPlusPreviewContainer;
    public final ImageView arPlusPreviewExitButton;
    public final ConstraintLayout arPlusPreviewSaveButton;
    public final ImageView arPlusPreviewSaveImage;
    public final GlueTextView arPlusPreviewSaveText;
    public final ConstraintLayout arPlusPreviewShareButton;
    public final ImageView arPlusPreviewShareImage;
    public final GlueTextView arPlusPreviewShareText;
    public final PlayerView arPlusVideoPreview;
    private final ConstraintLayout rootView;

    private FragmentArPlusLensPreviewFragmentBinding(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, Space space, ConstraintLayout constraintLayout2, ImageView imageView, ConstraintLayout constraintLayout3, ImageView imageView2, GlueTextView glueTextView, ConstraintLayout constraintLayout4, ImageView imageView3, GlueTextView glueTextView2, PlayerView playerView) {
        this.rootView = constraintLayout;
        this.arPlusImagePreview = appCompatImageView;
        this.arPlusPreviewButtonsSpace = space;
        this.arPlusPreviewContainer = constraintLayout2;
        this.arPlusPreviewExitButton = imageView;
        this.arPlusPreviewSaveButton = constraintLayout3;
        this.arPlusPreviewSaveImage = imageView2;
        this.arPlusPreviewSaveText = glueTextView;
        this.arPlusPreviewShareButton = constraintLayout4;
        this.arPlusPreviewShareImage = imageView3;
        this.arPlusPreviewShareText = glueTextView2;
        this.arPlusVideoPreview = playerView;
    }

    public static FragmentArPlusLensPreviewFragmentBinding bind(View view) {
        ConstraintLayout constraintLayoutA;
        GlueTextView glueTextViewA;
        ConstraintLayout constraintLayoutA2;
        GlueTextView glueTextViewA2;
        PlayerView playerViewA;
        int i = R.id.ar_plus_image_preview;
        AppCompatImageView appCompatImageViewA = b.a(view, i);
        if (appCompatImageViewA != null) {
            i = R.id.ar_plus_preview_buttons_space;
            Space space = (Space) b.a(view, i);
            if (space != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i = R.id.ar_plus_preview_exit_button;
                ImageView imageView = (ImageView) b.a(view, i);
                if (imageView != null && (constraintLayoutA = b.a(view, (i = R.id.ar_plus_preview_save_button))) != null) {
                    i = R.id.ar_plus_preview_save_image;
                    ImageView imageView2 = (ImageView) b.a(view, i);
                    if (imageView2 != null && (glueTextViewA = b.a(view, (i = R.id.ar_plus_preview_save_text))) != null && (constraintLayoutA2 = b.a(view, (i = R.id.ar_plus_preview_share_button))) != null) {
                        i = R.id.ar_plus_preview_share_image;
                        ImageView imageView3 = (ImageView) b.a(view, i);
                        if (imageView3 != null && (glueTextViewA2 = b.a(view, (i = R.id.ar_plus_preview_share_text))) != null && (playerViewA = b.a(view, (i = R.id.ar_plus_video_preview))) != null) {
                            return new FragmentArPlusLensPreviewFragmentBinding(constraintLayout, appCompatImageViewA, space, constraintLayout, imageView, constraintLayoutA, imageView2, glueTextViewA, constraintLayoutA2, imageView3, glueTextViewA2, playerViewA);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentArPlusLensPreviewFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentArPlusLensPreviewFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_ar_plus_lens_preview_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
