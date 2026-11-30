package com.disney.hkdluilib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.hkdluilib.R;
import com.disney.hkdluilib.view.imagestyletextlayout.ImageStyleTextLayout;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class ViewTextIconButtonBinding implements a {
    public final ImageView buttonImage;
    public final ConstraintLayout container;
    public final View divider;
    public final ImageStyleTextLayout label;
    private final ConstraintLayout rootView;

    private ViewTextIconButtonBinding(ConstraintLayout constraintLayout, ImageView imageView, ConstraintLayout constraintLayout2, View view, ImageStyleTextLayout imageStyleTextLayout) {
        this.rootView = constraintLayout;
        this.buttonImage = imageView;
        this.container = constraintLayout2;
        this.divider = view;
        this.label = imageStyleTextLayout;
    }

    public static ViewTextIconButtonBinding bind(View view) {
        int i = R.id.buttonImage;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.divider;
            View viewA = b.a(view, i);
            if (viewA != null) {
                i = R.id.label;
                ImageStyleTextLayout imageStyleTextLayout = (ImageStyleTextLayout) b.a(view, i);
                if (imageStyleTextLayout != null) {
                    return new ViewTextIconButtonBinding(constraintLayout, imageView, constraintLayout, viewA, imageStyleTextLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewTextIconButtonBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewTextIconButtonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_text_icon_button, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
