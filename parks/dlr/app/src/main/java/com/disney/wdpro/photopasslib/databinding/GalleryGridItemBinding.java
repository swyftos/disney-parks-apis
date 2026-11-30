package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.photopasslib.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class GalleryGridItemBinding implements a {
    public final CardView gridItemCard;
    public final ImageView imgEncounterPhoto;
    public final ImageView imgVideoPlay;
    public final ImageView imgVideoThumbnailWatermark;
    public final ConstraintLayout itemContainer;
    private final CardView rootView;

    private GalleryGridItemBinding(CardView cardView, CardView cardView2, ImageView imageView, ImageView imageView2, ImageView imageView3, ConstraintLayout constraintLayout) {
        this.rootView = cardView;
        this.gridItemCard = cardView2;
        this.imgEncounterPhoto = imageView;
        this.imgVideoPlay = imageView2;
        this.imgVideoThumbnailWatermark = imageView3;
        this.itemContainer = constraintLayout;
    }

    public static GalleryGridItemBinding bind(View view) {
        ConstraintLayout constraintLayoutA;
        CardView cardView = (CardView) view;
        int i = R.id.imgEncounterPhoto;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R.id.img_video_play;
            ImageView imageView2 = (ImageView) b.a(view, i);
            if (imageView2 != null) {
                i = R.id.img_video_thumbnail_watermark;
                ImageView imageView3 = (ImageView) b.a(view, i);
                if (imageView3 != null && (constraintLayoutA = b.a(view, (i = R.id.itemContainer))) != null) {
                    return new GalleryGridItemBinding(cardView, cardView, imageView, imageView2, imageView3, constraintLayoutA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static GalleryGridItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static GalleryGridItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.gallery_grid_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CardView getRoot() {
        return this.rootView;
    }
}
