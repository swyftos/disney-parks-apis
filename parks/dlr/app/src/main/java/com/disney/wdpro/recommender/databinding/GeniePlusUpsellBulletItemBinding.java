package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.recommender.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class GeniePlusUpsellBulletItemBinding implements a {
    public final LinearLayout bulletItemContainer;
    public final TextView bulletItemDescription;
    public final ImageView bulletItemImage;
    public final TextView bulletItemTitle;
    public final ConstraintLayout bulletItemTitleAndDescriptionContainer;
    public final TextView bulletItemsLink;
    private final LinearLayout rootView;

    private GeniePlusUpsellBulletItemBinding(LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, ImageView imageView, TextView textView2, ConstraintLayout constraintLayout, TextView textView3) {
        this.rootView = linearLayout;
        this.bulletItemContainer = linearLayout2;
        this.bulletItemDescription = textView;
        this.bulletItemImage = imageView;
        this.bulletItemTitle = textView2;
        this.bulletItemTitleAndDescriptionContainer = constraintLayout;
        this.bulletItemsLink = textView3;
    }

    public static GeniePlusUpsellBulletItemBinding bind(View view) {
        ConstraintLayout constraintLayoutA;
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R.id.bullet_item_description;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.bullet_item_image;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.bullet_item_title;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null && (constraintLayoutA = b.a(view, (i = R.id.bullet_item_title_and_description_container))) != null) {
                    i = R.id.bullet_items_link;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        return new GeniePlusUpsellBulletItemBinding(linearLayout, linearLayout, textView, imageView, textView2, constraintLayoutA, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static GeniePlusUpsellBulletItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static GeniePlusUpsellBulletItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.genie_plus_upsell_bullet_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
