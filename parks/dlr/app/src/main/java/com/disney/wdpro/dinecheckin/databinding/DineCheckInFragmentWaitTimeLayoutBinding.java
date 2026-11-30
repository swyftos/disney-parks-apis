package com.disney.wdpro.dinecheckin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dinecheckin.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInFragmentWaitTimeLayoutBinding implements a {
    private final ConstraintLayout rootView;
    public final DineCheckInWaitTimeContinueCtaLayoutBinding waitTimeCtaContainer;
    public final RecyclerView waitTimeRecyclerview;

    private DineCheckInFragmentWaitTimeLayoutBinding(ConstraintLayout constraintLayout, DineCheckInWaitTimeContinueCtaLayoutBinding dineCheckInWaitTimeContinueCtaLayoutBinding, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.waitTimeCtaContainer = dineCheckInWaitTimeContinueCtaLayoutBinding;
        this.waitTimeRecyclerview = recyclerView;
    }

    public static DineCheckInFragmentWaitTimeLayoutBinding bind(View view) {
        int i = R.id.waitTimeCtaContainer;
        View viewA = b.a(view, i);
        if (viewA != null) {
            DineCheckInWaitTimeContinueCtaLayoutBinding dineCheckInWaitTimeContinueCtaLayoutBindingBind = DineCheckInWaitTimeContinueCtaLayoutBinding.bind(viewA);
            int i2 = R.id.waitTimeRecyclerview;
            RecyclerView recyclerViewA = b.a(view, i2);
            if (recyclerViewA != null) {
                return new DineCheckInFragmentWaitTimeLayoutBinding((ConstraintLayout) view, dineCheckInWaitTimeContinueCtaLayoutBindingBind, recyclerViewA);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineCheckInFragmentWaitTimeLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineCheckInFragmentWaitTimeLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_check_in_fragment_wait_time_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
