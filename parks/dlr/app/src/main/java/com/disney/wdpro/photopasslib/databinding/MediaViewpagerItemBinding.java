package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.disney.wdpro.photopasslib.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class MediaViewpagerItemBinding implements a {
    public final ImageView mediaImageItem;
    private final FrameLayout rootView;
    public final ImageView videoBadgePlayItem;

    private MediaViewpagerItemBinding(FrameLayout frameLayout, ImageView imageView, ImageView imageView2) {
        this.rootView = frameLayout;
        this.mediaImageItem = imageView;
        this.videoBadgePlayItem = imageView2;
    }

    public static MediaViewpagerItemBinding bind(View view) {
        int i = R.id.media_image_item;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R.id.video_badge_play_item;
            ImageView imageView2 = (ImageView) b.a(view, i);
            if (imageView2 != null) {
                return new MediaViewpagerItemBinding((FrameLayout) view, imageView, imageView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MediaViewpagerItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MediaViewpagerItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.media_viewpager_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
