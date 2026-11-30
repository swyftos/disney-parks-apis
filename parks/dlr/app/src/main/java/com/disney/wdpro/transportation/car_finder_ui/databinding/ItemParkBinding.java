package com.disney.wdpro.transportation.car_finder_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.transportation.car_finder_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class ItemParkBinding implements a {
    public final ImageView iconImageView;
    public final AppCompatTextView parkTitle;
    private final ConstraintLayout rootView;

    private ItemParkBinding(ConstraintLayout constraintLayout, ImageView imageView, AppCompatTextView appCompatTextView) {
        this.rootView = constraintLayout;
        this.iconImageView = imageView;
        this.parkTitle = appCompatTextView;
    }

    public static ItemParkBinding bind(View view) {
        AppCompatTextView appCompatTextViewA;
        int i = R.id.icon_image_view;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView == null || (appCompatTextViewA = b.a(view, (i = R.id.park_title))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new ItemParkBinding((ConstraintLayout) view, imageView, appCompatTextViewA);
    }

    public static ItemParkBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemParkBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_park, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
