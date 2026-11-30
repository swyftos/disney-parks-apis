package com.disney.wdpro.share_lib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.share_lib.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ShareButtonLayoutBinding implements ViewBinding {
    private final FrameLayout rootView;
    public final AppCompatImageView shareIv;
    public final View shareView;

    private ShareButtonLayoutBinding(FrameLayout frameLayout, AppCompatImageView appCompatImageView, View view) {
        this.rootView = frameLayout;
        this.shareIv = appCompatImageView;
        this.shareView = view;
    }

    public static ShareButtonLayoutBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.shareIv;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
        if (appCompatImageView == null || (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.shareView))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new ShareButtonLayoutBinding((FrameLayout) view, appCompatImageView, viewFindChildViewById);
    }

    public static ShareButtonLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ShareButtonLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.share_button_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
