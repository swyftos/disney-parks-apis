package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class FragmentPamPartyLoaderBinding implements a {
    public final MALoaderLayout pamShowPartyLoader;
    private final MALoaderLayout rootView;

    private FragmentPamPartyLoaderBinding(MALoaderLayout mALoaderLayout, MALoaderLayout mALoaderLayout2) {
        this.rootView = mALoaderLayout;
        this.pamShowPartyLoader = mALoaderLayout2;
    }

    public static FragmentPamPartyLoaderBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        MALoaderLayout mALoaderLayout = (MALoaderLayout) view;
        return new FragmentPamPartyLoaderBinding(mALoaderLayout, mALoaderLayout);
    }

    public static FragmentPamPartyLoaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentPamPartyLoaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_pam_party_loader, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public MALoaderLayout getRoot() {
        return this.rootView;
    }
}
