package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.dine.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiBinderDiningPartyAddGuestCtaBinding implements a {
    private final LinearLayout rootView;
    public final TextView tvDineChoosePartyAddGuest;

    private DineUiBinderDiningPartyAddGuestCtaBinding(LinearLayout linearLayout, TextView textView) {
        this.rootView = linearLayout;
        this.tvDineChoosePartyAddGuest = textView;
    }

    public static DineUiBinderDiningPartyAddGuestCtaBinding bind(View view) {
        int i = R.id.tv_dine_choose_party_add_guest;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            return new DineUiBinderDiningPartyAddGuestCtaBinding((LinearLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiBinderDiningPartyAddGuestCtaBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiBinderDiningPartyAddGuestCtaBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_binder_dining_party_add_guest_cta, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
