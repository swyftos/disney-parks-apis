package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.support.widget.Loader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiBinderLoaderWithTextViewBinding implements a {
    public final Loader dineBinderLoaderText;
    private final FrameLayout rootView;

    private DineUiBinderLoaderWithTextViewBinding(FrameLayout frameLayout, Loader loader) {
        this.rootView = frameLayout;
        this.dineBinderLoaderText = loader;
    }

    public static DineUiBinderLoaderWithTextViewBinding bind(View view) {
        int i = R.id.dineBinderLoaderText;
        Loader loaderA = b.a(view, i);
        if (loaderA != null) {
            return new DineUiBinderLoaderWithTextViewBinding((FrameLayout) view, loaderA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiBinderLoaderWithTextViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiBinderLoaderWithTextViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_binder_loader_with_text_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
