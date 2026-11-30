package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.ui.view.PhotoPassToolTip;
import com.disney.wdpro.support.dashboard.PillButton;
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class AttractionPreviewWallPhotoSelectorContentBinding implements a {
    public final PillButton previewSelectPhotosBtn;
    public final RecyclerView recyclerAttractionPhotoSelector;
    private final RelativeLayout rootView;
    public final RelativeLayout submitPhotosLoader;
    public final GlueTextView textAttractionPreviewWallPhotosTitle;
    public final PhotoPassToolTip toolTip;

    private AttractionPreviewWallPhotoSelectorContentBinding(RelativeLayout relativeLayout, PillButton pillButton, RecyclerView recyclerView, RelativeLayout relativeLayout2, GlueTextView glueTextView, PhotoPassToolTip photoPassToolTip) {
        this.rootView = relativeLayout;
        this.previewSelectPhotosBtn = pillButton;
        this.recyclerAttractionPhotoSelector = recyclerView;
        this.submitPhotosLoader = relativeLayout2;
        this.textAttractionPreviewWallPhotosTitle = glueTextView;
        this.toolTip = photoPassToolTip;
    }

    public static AttractionPreviewWallPhotoSelectorContentBinding bind(View view) {
        RecyclerView recyclerViewA;
        GlueTextView glueTextViewA;
        int i = R.id.preview_select_photos_btn;
        PillButton pillButtonA = b.a(view, i);
        if (pillButtonA != null && (recyclerViewA = b.a(view, (i = R.id.recycler_attraction_photo_selector))) != null) {
            i = R.id.submit_photos_loader;
            RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i);
            if (relativeLayout != null && (glueTextViewA = b.a(view, (i = R.id.text_attraction_preview_wall_photos_title))) != null) {
                i = R.id.tool_tip;
                PhotoPassToolTip photoPassToolTip = (PhotoPassToolTip) b.a(view, i);
                if (photoPassToolTip != null) {
                    return new AttractionPreviewWallPhotoSelectorContentBinding((RelativeLayout) view, pillButtonA, recyclerViewA, relativeLayout, glueTextViewA, photoPassToolTip);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static AttractionPreviewWallPhotoSelectorContentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static AttractionPreviewWallPhotoSelectorContentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.attraction_preview_wall_photo_selector_content, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
