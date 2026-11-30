package com.disney.hkdlar.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.hkdlar.R;
import s9.a;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class FragmentUnityBinding implements a {
    public final FrameLayout fragmentUnity;
    private final FrameLayout rootView;

    private FragmentUnityBinding(FrameLayout frameLayout, FrameLayout frameLayout2) {
        this.rootView = frameLayout;
        this.fragmentUnity = frameLayout2;
    }

    public static FragmentUnityBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        FrameLayout frameLayout = (FrameLayout) view;
        return new FragmentUnityBinding(frameLayout, frameLayout);
    }

    public static FragmentUnityBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentUnityBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_unity, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
