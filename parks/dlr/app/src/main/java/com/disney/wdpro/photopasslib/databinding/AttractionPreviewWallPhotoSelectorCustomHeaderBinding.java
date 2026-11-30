package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.Toolbar;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.support.views.GlueTextView;
import com.google.android.material.appbar.AppBarLayout;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class AttractionPreviewWallPhotoSelectorCustomHeaderBinding implements a {
    public final AppBarLayout attractionPreviewWallPhotoSelectorBarHeader;
    public final LinearLayout attractionPreviewWallPhotoSelectorHeader;
    public final GlueTextView attractionPreviewWallPhotoSelectorHeaderTitle;
    public final Toolbar attractionPreviewWallPhotoSelectorToolbar;
    public final RelativeLayout customSelectorHeaderContent;
    public final ImageView iconHeaderClose;
    private final RelativeLayout rootView;

    private AttractionPreviewWallPhotoSelectorCustomHeaderBinding(RelativeLayout relativeLayout, AppBarLayout appBarLayout, LinearLayout linearLayout, GlueTextView glueTextView, Toolbar toolbar, RelativeLayout relativeLayout2, ImageView imageView) {
        this.rootView = relativeLayout;
        this.attractionPreviewWallPhotoSelectorBarHeader = appBarLayout;
        this.attractionPreviewWallPhotoSelectorHeader = linearLayout;
        this.attractionPreviewWallPhotoSelectorHeaderTitle = glueTextView;
        this.attractionPreviewWallPhotoSelectorToolbar = toolbar;
        this.customSelectorHeaderContent = relativeLayout2;
        this.iconHeaderClose = imageView;
    }

    public static AttractionPreviewWallPhotoSelectorCustomHeaderBinding bind(View view) {
        GlueTextView glueTextViewA;
        Toolbar toolbarA;
        int i = R.id.attraction_preview_wall_photo_selector_bar_header;
        AppBarLayout appBarLayoutA = b.a(view, i);
        if (appBarLayoutA != null) {
            i = R.id.attraction_preview_wall__photo_selector_header;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null && (glueTextViewA = b.a(view, (i = R.id.attraction_preview_wall_photo_selector_header_title))) != null && (toolbarA = b.a(view, (i = R.id.attraction_preview_wall__photo_selector_toolbar))) != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                i = R.id.icon_header_close;
                ImageView imageView = (ImageView) b.a(view, i);
                if (imageView != null) {
                    return new AttractionPreviewWallPhotoSelectorCustomHeaderBinding(relativeLayout, appBarLayoutA, linearLayout, glueTextViewA, toolbarA, relativeLayout, imageView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static AttractionPreviewWallPhotoSelectorCustomHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static AttractionPreviewWallPhotoSelectorCustomHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.attraction_preview_wall_photo_selector_custom_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
