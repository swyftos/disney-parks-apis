package com.disney.wdpro.ma.support.ma_loader.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import com.disney.wdpro.ma.support.ma_loader.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
public final class MaFragmentFullScreenLoaderBinding implements a {
    public final MALoaderLayout maLoaderLayout;
    private final FrameLayout rootView;

    private MaFragmentFullScreenLoaderBinding(FrameLayout frameLayout, MALoaderLayout mALoaderLayout) {
        this.rootView = frameLayout;
        this.maLoaderLayout = mALoaderLayout;
    }

    public static MaFragmentFullScreenLoaderBinding bind(View view) {
        int i = R.id.maLoaderLayout;
        MALoaderLayout mALoaderLayout = (MALoaderLayout) b.a(view, i);
        if (mALoaderLayout != null) {
            return new MaFragmentFullScreenLoaderBinding((FrameLayout) view, mALoaderLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MaFragmentFullScreenLoaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MaFragmentFullScreenLoaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ma_fragment_full_screen_loader, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
