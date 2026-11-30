package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import com.disney.wdpro.photopasslib.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassGalleryToolbarBinding implements a {
    public final ComposeView filterComposeView;
    public final LinearLayout galleryHeader;
    public final TextView galleryTitle;
    public final View galleryToolDivider;
    public final ImageButton ibBackArrow;
    public final ImageButton overflowButton;
    private final LinearLayout rootView;

    private PhotoPassGalleryToolbarBinding(LinearLayout linearLayout, ComposeView composeView, LinearLayout linearLayout2, TextView textView, View view, ImageButton imageButton, ImageButton imageButton2) {
        this.rootView = linearLayout;
        this.filterComposeView = composeView;
        this.galleryHeader = linearLayout2;
        this.galleryTitle = textView;
        this.galleryToolDivider = view;
        this.ibBackArrow = imageButton;
        this.overflowButton = imageButton2;
    }

    public static PhotoPassGalleryToolbarBinding bind(View view) {
        View viewA;
        int i = R.id.filter_compose_view;
        ComposeView composeViewA = b.a(view, i);
        if (composeViewA != null) {
            i = R.id.gallery_header;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null) {
                i = R.id.gallery_title;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null && (viewA = b.a(view, (i = R.id.gallery_tool_divider))) != null) {
                    i = R.id.ib_back_arrow;
                    ImageButton imageButton = (ImageButton) b.a(view, i);
                    if (imageButton != null) {
                        i = R.id.overflow_button;
                        ImageButton imageButton2 = (ImageButton) b.a(view, i);
                        if (imageButton2 != null) {
                            return new PhotoPassGalleryToolbarBinding((LinearLayout) view, composeViewA, linearLayout, textView, viewA, imageButton, imageButton2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static PhotoPassGalleryToolbarBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PhotoPassGalleryToolbarBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.photo_pass_gallery_toolbar, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
