package com.disney.hkdlar.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.hkdlar.R;
import s9.a;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class FragmentUnityLoadingBinding implements a {
    public final FrameLayout fragmentUnityLoading;
    private final FrameLayout rootView;

    private FragmentUnityLoadingBinding(FrameLayout frameLayout, FrameLayout frameLayout2) {
        this.rootView = frameLayout;
        this.fragmentUnityLoading = frameLayout2;
    }

    public static FragmentUnityLoadingBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        FrameLayout frameLayout = (FrameLayout) view;
        return new FragmentUnityLoadingBinding(frameLayout, frameLayout);
    }

    public static FragmentUnityLoadingBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentUnityLoadingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_unity_loading, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
