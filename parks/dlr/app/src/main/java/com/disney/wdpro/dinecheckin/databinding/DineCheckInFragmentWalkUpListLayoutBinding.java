package com.disney.wdpro.dinecheckin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.support.widget.ProgressWheel;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInFragmentWalkUpListLayoutBinding implements a {
    private final FrameLayout rootView;
    public final ProgressWheel walkUpListProgressWheel;
    public final RecyclerView walkUpListRecyclerView;

    private DineCheckInFragmentWalkUpListLayoutBinding(FrameLayout frameLayout, ProgressWheel progressWheel, RecyclerView recyclerView) {
        this.rootView = frameLayout;
        this.walkUpListProgressWheel = progressWheel;
        this.walkUpListRecyclerView = recyclerView;
    }

    public static DineCheckInFragmentWalkUpListLayoutBinding bind(View view) {
        RecyclerView recyclerViewA;
        int i = R.id.walkUpListProgressWheel;
        ProgressWheel progressWheelA = b.a(view, i);
        if (progressWheelA == null || (recyclerViewA = b.a(view, (i = R.id.walkUpListRecyclerView))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new DineCheckInFragmentWalkUpListLayoutBinding((FrameLayout) view, progressWheelA, recyclerViewA);
    }

    public static DineCheckInFragmentWalkUpListLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineCheckInFragmentWalkUpListLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_check_in_fragment_walk_up_list_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
