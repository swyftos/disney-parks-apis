package com.disney.wdpro.virtualqueue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.virtualqueue.R;
import s9.a;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class VqMyQueuesLoadingBinding implements a {
    private final FrameLayout rootView;

    private VqMyQueuesLoadingBinding(FrameLayout frameLayout) {
        this.rootView = frameLayout;
    }

    public static VqMyQueuesLoadingBinding bind(View view) {
        if (view != null) {
            return new VqMyQueuesLoadingBinding((FrameLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    public static VqMyQueuesLoadingBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static VqMyQueuesLoadingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.vq_my_queues_loading, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
