package com.disney.wdpro.ma.das.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.ma.das.ui.R;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class ActivityBookingBinding implements a {
    public final FrameLayout fragmentContainer;
    public final MALoaderLayout loaderLayout;
    private final FrameLayout rootView;

    private ActivityBookingBinding(FrameLayout frameLayout, FrameLayout frameLayout2, MALoaderLayout mALoaderLayout) {
        this.rootView = frameLayout;
        this.fragmentContainer = frameLayout2;
        this.loaderLayout = mALoaderLayout;
    }

    public static ActivityBookingBinding bind(View view) {
        MALoaderLayout mALoaderLayoutA;
        int i = R.id.fragment_container;
        FrameLayout frameLayout = (FrameLayout) b.a(view, i);
        if (frameLayout == null || (mALoaderLayoutA = b.a(view, (i = R.id.loaderLayout))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new ActivityBookingBinding((FrameLayout) view, frameLayout, mALoaderLayoutA);
    }

    public static ActivityBookingBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityBookingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_booking, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
