package com.disney.wdpro.dinecheckin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.support.views.ExpandableFlowLayout;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInDietaryRequestOptionsViewBinding implements a {
    public final ExpandableFlowLayout checkInDietaryExpandableFlowLayout;
    private final ExpandableFlowLayout rootView;

    private DineCheckInDietaryRequestOptionsViewBinding(ExpandableFlowLayout expandableFlowLayout, ExpandableFlowLayout expandableFlowLayout2) {
        this.rootView = expandableFlowLayout;
        this.checkInDietaryExpandableFlowLayout = expandableFlowLayout2;
    }

    public static DineCheckInDietaryRequestOptionsViewBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ExpandableFlowLayout expandableFlowLayout = (ExpandableFlowLayout) view;
        return new DineCheckInDietaryRequestOptionsViewBinding(expandableFlowLayout, expandableFlowLayout);
    }

    public static DineCheckInDietaryRequestOptionsViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineCheckInDietaryRequestOptionsViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_check_in_dietary_request_options_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ExpandableFlowLayout getRoot() {
        return this.rootView;
    }
}
