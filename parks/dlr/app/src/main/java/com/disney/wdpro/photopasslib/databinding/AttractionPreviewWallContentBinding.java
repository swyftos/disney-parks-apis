package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class AttractionPreviewWallContentBinding implements a {
    public final RelativeLayout attractionPreviewWallContent;
    public final RecyclerView attractionPreviewWallRecycler;
    private final RelativeLayout rootView;
    public final GlueTextView textAttractionPreviewWallSubtitle;

    private AttractionPreviewWallContentBinding(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, RecyclerView recyclerView, GlueTextView glueTextView) {
        this.rootView = relativeLayout;
        this.attractionPreviewWallContent = relativeLayout2;
        this.attractionPreviewWallRecycler = recyclerView;
        this.textAttractionPreviewWallSubtitle = glueTextView;
    }

    public static AttractionPreviewWallContentBinding bind(View view) {
        GlueTextView glueTextViewA;
        RelativeLayout relativeLayout = (RelativeLayout) view;
        int i = R.id.attraction_preview_wall_recycler;
        RecyclerView recyclerViewA = b.a(view, i);
        if (recyclerViewA == null || (glueTextViewA = b.a(view, (i = R.id.text_attraction_preview_wall_subtitle))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new AttractionPreviewWallContentBinding(relativeLayout, relativeLayout, recyclerViewA, glueTextViewA);
    }

    public static AttractionPreviewWallContentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static AttractionPreviewWallContentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.attraction_preview_wall_content, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
