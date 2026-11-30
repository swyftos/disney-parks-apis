package com.disney.hkdluilib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.disney.hkdluilib.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class ViewImageCardBinding implements a {
    public final ImageView image;
    private final LinearLayout rootView;

    private ViewImageCardBinding(LinearLayout linearLayout, ImageView imageView) {
        this.rootView = linearLayout;
        this.image = imageView;
    }

    public static ViewImageCardBinding bind(View view) {
        int i = R.id.image;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            return new ViewImageCardBinding((LinearLayout) view, imageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewImageCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewImageCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_image_card, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
