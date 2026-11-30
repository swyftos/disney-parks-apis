package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.opp.dine.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineMenuSpecialEventDividerLayoutBinding implements a {
    private final View rootView;

    private OppDineMenuSpecialEventDividerLayoutBinding(View view) {
        this.rootView = view;
    }

    public static OppDineMenuSpecialEventDividerLayoutBinding bind(View view) {
        if (view != null) {
            return new OppDineMenuSpecialEventDividerLayoutBinding(view);
        }
        throw new NullPointerException("rootView");
    }

    public static OppDineMenuSpecialEventDividerLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public View getRoot() {
        return this.rootView;
    }

    public static OppDineMenuSpecialEventDividerLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_menu_special_event_divider_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
