package com.disney.wdpro.transportation.car_finder_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.transportation.car_finder_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class ItemGarageLotBinding implements a {
    public final ImageView iconImageView;
    private final ConstraintLayout rootView;
    public final TextView title;

    private ItemGarageLotBinding(ConstraintLayout constraintLayout, ImageView imageView, TextView textView) {
        this.rootView = constraintLayout;
        this.iconImageView = imageView;
        this.title = textView;
    }

    public static ItemGarageLotBinding bind(View view) {
        int i = R.id.icon_image_view;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R.id.title;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new ItemGarageLotBinding((ConstraintLayout) view, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemGarageLotBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemGarageLotBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_garage_lot, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
