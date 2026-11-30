package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.disney.wdpro.ma.orion.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionMoveToTopLayoutBinding implements a {
    public final ImageView fabIconImageView;
    public final TextView fabText;
    private final View rootView;

    private OrionMoveToTopLayoutBinding(View view, ImageView imageView, TextView textView) {
        this.rootView = view;
        this.fabIconImageView = imageView;
        this.fabText = textView;
    }

    public static OrionMoveToTopLayoutBinding bind(View view) {
        int i = R.id.fabIconImageView;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R.id.fabText;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new OrionMoveToTopLayoutBinding(view, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OrionMoveToTopLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.orion_move_to_top_layout, viewGroup);
        return bind(viewGroup);
    }

    public View getRoot() {
        return this.rootView;
    }
}
