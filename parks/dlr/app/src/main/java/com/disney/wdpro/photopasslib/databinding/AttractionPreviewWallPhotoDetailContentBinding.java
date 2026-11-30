package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.photopasslib.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class AttractionPreviewWallPhotoDetailContentBinding implements a {
    public final RecyclerView recyclerAttractionPhotoDetail;
    private final RelativeLayout rootView;

    private AttractionPreviewWallPhotoDetailContentBinding(RelativeLayout relativeLayout, RecyclerView recyclerView) {
        this.rootView = relativeLayout;
        this.recyclerAttractionPhotoDetail = recyclerView;
    }

    public static AttractionPreviewWallPhotoDetailContentBinding bind(View view) {
        int i = R.id.recycler_attraction_photo_detail;
        RecyclerView recyclerViewA = b.a(view, i);
        if (recyclerViewA != null) {
            return new AttractionPreviewWallPhotoDetailContentBinding((RelativeLayout) view, recyclerViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static AttractionPreviewWallPhotoDetailContentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static AttractionPreviewWallPhotoDetailContentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.attraction_preview_wall_photo_detail_content, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
