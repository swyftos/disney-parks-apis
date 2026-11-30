package com.disney.hkdluilib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.hkdluilib.R;
import com.disney.hkdluilib.view.imagestyletextlayout.ImageStyleTextLayout;
import com.disney.hkdluilib.view.styletextview.StyleTextView;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class ViewLabelContentBinding implements a {
    public final ConstraintLayout container;
    public final StyleTextView content;
    public final View divider;
    public final ImageStyleTextLayout label;
    private final ConstraintLayout rootView;

    private ViewLabelContentBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, StyleTextView styleTextView, View view, ImageStyleTextLayout imageStyleTextLayout) {
        this.rootView = constraintLayout;
        this.container = constraintLayout2;
        this.content = styleTextView;
        this.divider = view;
        this.label = imageStyleTextLayout;
    }

    public static ViewLabelContentBinding bind(View view) {
        View viewA;
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.content;
        StyleTextView styleTextView = (StyleTextView) b.a(view, i);
        if (styleTextView != null && (viewA = b.a(view, (i = R.id.divider))) != null) {
            i = R.id.label;
            ImageStyleTextLayout imageStyleTextLayout = (ImageStyleTextLayout) b.a(view, i);
            if (imageStyleTextLayout != null) {
                return new ViewLabelContentBinding(constraintLayout, constraintLayout, styleTextView, viewA, imageStyleTextLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewLabelContentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewLabelContentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_label_content, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
