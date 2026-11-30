package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.photopasslib.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class InfoScreenViewItemBinding implements a {
    public final TextView itemDescription;
    public final ImageView itemPicture;
    public final TextView itemTitle;
    private final ConstraintLayout rootView;

    private InfoScreenViewItemBinding(ConstraintLayout constraintLayout, TextView textView, ImageView imageView, TextView textView2) {
        this.rootView = constraintLayout;
        this.itemDescription = textView;
        this.itemPicture = imageView;
        this.itemTitle = textView2;
    }

    public static InfoScreenViewItemBinding bind(View view) {
        int i = R.id.item_description;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.item_picture;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.item_title;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new InfoScreenViewItemBinding((ConstraintLayout) view, textView, imageView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static InfoScreenViewItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static InfoScreenViewItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.info_screen_view_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
