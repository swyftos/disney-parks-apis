package com.disney.hkdluilib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.hkdluilib.R;
import com.disney.hkdluilib.view.styletextview.StyleTextView;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class ViewImageStyleTextBinding implements a {
    public final ConstraintLayout container;
    public final ImageView image;
    private final ConstraintLayout rootView;
    public final StyleTextView styleText;

    private ViewImageStyleTextBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageView imageView, StyleTextView styleTextView) {
        this.rootView = constraintLayout;
        this.container = constraintLayout2;
        this.image = imageView;
        this.styleText = styleTextView;
    }

    public static ViewImageStyleTextBinding bind(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.image;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R.id.styleText;
            StyleTextView styleTextView = (StyleTextView) b.a(view, i);
            if (styleTextView != null) {
                return new ViewImageStyleTextBinding(constraintLayout, constraintLayout, imageView, styleTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewImageStyleTextBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewImageStyleTextBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_image_style_text, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
