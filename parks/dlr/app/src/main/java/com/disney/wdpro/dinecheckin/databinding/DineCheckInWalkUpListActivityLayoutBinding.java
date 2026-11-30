package com.disney.wdpro.dinecheckin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.dinecheckin.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInWalkUpListActivityLayoutBinding implements a {
    private final FrameLayout rootView;

    private DineCheckInWalkUpListActivityLayoutBinding(FrameLayout frameLayout) {
        this.rootView = frameLayout;
    }

    public static DineCheckInWalkUpListActivityLayoutBinding bind(View view) {
        if (view != null) {
            return new DineCheckInWalkUpListActivityLayoutBinding((FrameLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    public static DineCheckInWalkUpListActivityLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineCheckInWalkUpListActivityLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_check_in_walk_up_list_activity_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
