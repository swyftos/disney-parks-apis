package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.opp.dine.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineIncludeViewDividerBinding implements a {
    private final View rootView;
    public final View viewDivider;

    private OppDineIncludeViewDividerBinding(View view, View view2) {
        this.rootView = view;
        this.viewDivider = view2;
    }

    public static OppDineIncludeViewDividerBinding bind(View view) {
        if (view != null) {
            return new OppDineIncludeViewDividerBinding(view, view);
        }
        throw new NullPointerException("rootView");
    }

    public static OppDineIncludeViewDividerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public View getRoot() {
        return this.rootView;
    }

    public static OppDineIncludeViewDividerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_include_view_divider, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
