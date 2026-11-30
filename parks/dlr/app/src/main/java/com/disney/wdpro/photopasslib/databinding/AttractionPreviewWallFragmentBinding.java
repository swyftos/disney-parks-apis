package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.Toolbar;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.support.views.GlueTextView;
import com.google.android.material.appbar.AppBarLayout;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class AttractionPreviewWallFragmentBinding implements a {
    public final RelativeLayout apwLoader;
    public final AppBarLayout attractionPreviewWallBarHeader;
    public final LinearLayout attractionPreviewWallHeader;
    public final GlueTextView attractionPreviewWallHeaderTitle;
    public final Toolbar attractionPreviewWallToolbar;
    public final ImageButton ibBackArrow;
    private final RelativeLayout rootView;

    private AttractionPreviewWallFragmentBinding(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, AppBarLayout appBarLayout, LinearLayout linearLayout, GlueTextView glueTextView, Toolbar toolbar, ImageButton imageButton) {
        this.rootView = relativeLayout;
        this.apwLoader = relativeLayout2;
        this.attractionPreviewWallBarHeader = appBarLayout;
        this.attractionPreviewWallHeader = linearLayout;
        this.attractionPreviewWallHeaderTitle = glueTextView;
        this.attractionPreviewWallToolbar = toolbar;
        this.ibBackArrow = imageButton;
    }

    public static AttractionPreviewWallFragmentBinding bind(View view) {
        AppBarLayout appBarLayoutA;
        GlueTextView glueTextViewA;
        Toolbar toolbarA;
        int i = R.id.apw_loader;
        RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i);
        if (relativeLayout != null && (appBarLayoutA = b.a(view, (i = R.id.attraction_preview_wall_bar_header))) != null) {
            i = R.id.attraction_preview_wall_header;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null && (glueTextViewA = b.a(view, (i = R.id.attraction_preview_wall_header_title))) != null && (toolbarA = b.a(view, (i = R.id.attraction_preview_wall_toolbar))) != null) {
                i = R.id.ib_back_arrow;
                ImageButton imageButton = (ImageButton) b.a(view, i);
                if (imageButton != null) {
                    return new AttractionPreviewWallFragmentBinding((RelativeLayout) view, relativeLayout, appBarLayoutA, linearLayout, glueTextViewA, toolbarA, imageButton);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static AttractionPreviewWallFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static AttractionPreviewWallFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.attraction_preview_wall_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
