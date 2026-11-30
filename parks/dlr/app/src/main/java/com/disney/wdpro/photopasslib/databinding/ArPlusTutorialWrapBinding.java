package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.ar_plus.tutorial.presentation.ui.ARPlusTutorialView;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ArPlusTutorialWrapBinding implements a {
    private final ARPlusTutorialView rootView;

    private ArPlusTutorialWrapBinding(ARPlusTutorialView aRPlusTutorialView) {
        this.rootView = aRPlusTutorialView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ArPlusTutorialWrapBinding bind(View view) {
        if (view != 0) {
            return new ArPlusTutorialWrapBinding((ARPlusTutorialView) view);
        }
        throw new NullPointerException("rootView");
    }

    public static ArPlusTutorialWrapBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ArPlusTutorialWrapBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ar_plus_tutorial_wrap, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ARPlusTutorialView getRoot() {
        return this.rootView;
    }
}
