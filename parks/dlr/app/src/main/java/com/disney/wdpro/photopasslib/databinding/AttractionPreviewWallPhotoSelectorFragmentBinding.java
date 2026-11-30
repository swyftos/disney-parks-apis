package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.disney.wdpro.photopasslib.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class AttractionPreviewWallPhotoSelectorFragmentBinding implements a {
    private final RelativeLayout rootView;

    private AttractionPreviewWallPhotoSelectorFragmentBinding(RelativeLayout relativeLayout) {
        this.rootView = relativeLayout;
    }

    public static AttractionPreviewWallPhotoSelectorFragmentBinding bind(View view) {
        if (view != null) {
            return new AttractionPreviewWallPhotoSelectorFragmentBinding((RelativeLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    public static AttractionPreviewWallPhotoSelectorFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static AttractionPreviewWallPhotoSelectorFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.attraction_preview_wall_photo_selector_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
