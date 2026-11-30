package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.commerce.hkdlcommercelib.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceCollectableDetailBadgeBinding implements a {
    public final CardView badgeCardView;
    public final ImageView badgeImageView;
    public final ImageView lockBackgroundImageView;
    private final ConstraintLayout rootView;

    private CommerceCollectableDetailBadgeBinding(ConstraintLayout constraintLayout, CardView cardView, ImageView imageView, ImageView imageView2) {
        this.rootView = constraintLayout;
        this.badgeCardView = cardView;
        this.badgeImageView = imageView;
        this.lockBackgroundImageView = imageView2;
    }

    public static CommerceCollectableDetailBadgeBinding bind(View view) {
        int i = R.id.badgeCardView;
        CardView cardViewA = b.a(view, i);
        if (cardViewA != null) {
            i = R.id.badgeImageView;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.lockBackgroundImageView;
                ImageView imageView2 = (ImageView) b.a(view, i);
                if (imageView2 != null) {
                    return new CommerceCollectableDetailBadgeBinding((ConstraintLayout) view, cardViewA, imageView, imageView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceCollectableDetailBadgeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceCollectableDetailBadgeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_collectable_detail_badge, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
