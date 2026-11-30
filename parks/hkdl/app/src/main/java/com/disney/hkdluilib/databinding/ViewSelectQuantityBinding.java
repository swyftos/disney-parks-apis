package com.disney.hkdluilib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.hkdluilib.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class ViewSelectQuantityBinding implements a {
    public final ConstraintLayout container;
    public final ImageView minus;
    public final ImageView plus;
    public final TextView quantity;
    private final ConstraintLayout rootView;

    private ViewSelectQuantityBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageView imageView, ImageView imageView2, TextView textView) {
        this.rootView = constraintLayout;
        this.container = constraintLayout2;
        this.minus = imageView;
        this.plus = imageView2;
        this.quantity = textView;
    }

    public static ViewSelectQuantityBinding bind(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.minus;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R.id.plus;
            ImageView imageView2 = (ImageView) b.a(view, i);
            if (imageView2 != null) {
                i = R.id.quantity;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    return new ViewSelectQuantityBinding(constraintLayout, constraintLayout, imageView, imageView2, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewSelectQuantityBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewSelectQuantityBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_select_quantity, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
