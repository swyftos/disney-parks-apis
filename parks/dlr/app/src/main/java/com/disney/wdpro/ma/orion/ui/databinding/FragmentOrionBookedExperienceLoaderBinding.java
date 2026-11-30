package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class FragmentOrionBookedExperienceLoaderBinding implements a {
    public final MALoaderLayout bookedExperienceLoader;
    private final MALoaderLayout rootView;

    private FragmentOrionBookedExperienceLoaderBinding(MALoaderLayout mALoaderLayout, MALoaderLayout mALoaderLayout2) {
        this.rootView = mALoaderLayout;
        this.bookedExperienceLoader = mALoaderLayout2;
    }

    public static FragmentOrionBookedExperienceLoaderBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        MALoaderLayout mALoaderLayout = (MALoaderLayout) view;
        return new FragmentOrionBookedExperienceLoaderBinding(mALoaderLayout, mALoaderLayout);
    }

    public static FragmentOrionBookedExperienceLoaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentOrionBookedExperienceLoaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_orion_booked_experience_loader, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public MALoaderLayout getRoot() {
        return this.rootView;
    }
}
