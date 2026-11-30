package com.disney.wdpro.facialpass.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facialpass.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ActivityPicturePreviewWithAlbumBinding implements ViewBinding {
    public final AppCompatImageView cardPreviewImage;
    public final AppCompatButton manuallyFillWithButton;
    public final ConstraintLayout previewBottomLayout;
    public final AppCompatButton reselectButton;
    private final ConstraintLayout rootView;
    public final View titlebar;

    private ActivityPicturePreviewWithAlbumBinding(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, AppCompatButton appCompatButton, ConstraintLayout constraintLayout2, AppCompatButton appCompatButton2, View view) {
        this.rootView = constraintLayout;
        this.cardPreviewImage = appCompatImageView;
        this.manuallyFillWithButton = appCompatButton;
        this.previewBottomLayout = constraintLayout2;
        this.reselectButton = appCompatButton2;
        this.titlebar = view;
    }

    public static ActivityPicturePreviewWithAlbumBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.card_preview_image;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
        if (appCompatImageView != null) {
            i = R.id.manually_fill_with_button;
            AppCompatButton appCompatButton = (AppCompatButton) ViewBindings.findChildViewById(view, i);
            if (appCompatButton != null) {
                i = R.id.preview_bottom_layout;
                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                if (constraintLayout != null) {
                    i = R.id.reselect_button;
                    AppCompatButton appCompatButton2 = (AppCompatButton) ViewBindings.findChildViewById(view, i);
                    if (appCompatButton2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.titlebar))) != null) {
                        return new ActivityPicturePreviewWithAlbumBinding((ConstraintLayout) view, appCompatImageView, appCompatButton, constraintLayout, appCompatButton2, viewFindChildViewById);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivityPicturePreviewWithAlbumBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityPicturePreviewWithAlbumBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_picture_preview_with_album, viewGroup, false);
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
