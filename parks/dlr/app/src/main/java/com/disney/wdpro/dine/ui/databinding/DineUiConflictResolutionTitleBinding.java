package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.dine.ui.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiConflictResolutionTitleBinding implements a {
    private final LinearLayout rootView;

    private DineUiConflictResolutionTitleBinding(LinearLayout linearLayout) {
        this.rootView = linearLayout;
    }

    public static DineUiConflictResolutionTitleBinding bind(View view) {
        if (view != null) {
            return new DineUiConflictResolutionTitleBinding((LinearLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    public static DineUiConflictResolutionTitleBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiConflictResolutionTitleBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_conflict_resolution_title, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
