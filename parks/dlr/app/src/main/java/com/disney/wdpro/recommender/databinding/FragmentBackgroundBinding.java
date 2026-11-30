package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.recommender.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class FragmentBackgroundBinding implements a {
    public final ImageView backgroundImage;
    private final ConstraintLayout rootView;

    private FragmentBackgroundBinding(ConstraintLayout constraintLayout, ImageView imageView) {
        this.rootView = constraintLayout;
        this.backgroundImage = imageView;
    }

    public static FragmentBackgroundBinding bind(View view) {
        int i = R.id.background_image;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            return new FragmentBackgroundBinding((ConstraintLayout) view, imageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentBackgroundBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentBackgroundBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_background, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
