package com.disney.wdpro.my_plans_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.my_plans_ui.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class RowAvoidStickyHeaderFirstPositionBinding implements a {
    private final View rootView;

    private RowAvoidStickyHeaderFirstPositionBinding(View view) {
        this.rootView = view;
    }

    public static RowAvoidStickyHeaderFirstPositionBinding bind(View view) {
        if (view != null) {
            return new RowAvoidStickyHeaderFirstPositionBinding(view);
        }
        throw new NullPointerException("rootView");
    }

    public static RowAvoidStickyHeaderFirstPositionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public View getRoot() {
        return this.rootView;
    }

    public static RowAvoidStickyHeaderFirstPositionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.row_avoid_sticky_header_first_position, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
