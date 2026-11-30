package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.opp.dine.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineEmptyViewBinding implements a {
    private final View rootView;

    private OppDineEmptyViewBinding(View view) {
        this.rootView = view;
    }

    public static OppDineEmptyViewBinding bind(View view) {
        if (view != null) {
            return new OppDineEmptyViewBinding(view);
        }
        throw new NullPointerException("rootView");
    }

    public static OppDineEmptyViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public View getRoot() {
        return this.rootView;
    }

    public static OppDineEmptyViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_empty_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
