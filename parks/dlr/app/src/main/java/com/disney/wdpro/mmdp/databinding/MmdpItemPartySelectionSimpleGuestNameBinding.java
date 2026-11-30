package com.disney.wdpro.mmdp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.mmdp.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpItemPartySelectionSimpleGuestNameBinding implements a {
    private final TextView rootView;

    private MmdpItemPartySelectionSimpleGuestNameBinding(TextView textView) {
        this.rootView = textView;
    }

    public static MmdpItemPartySelectionSimpleGuestNameBinding bind(View view) {
        if (view != null) {
            return new MmdpItemPartySelectionSimpleGuestNameBinding((TextView) view);
        }
        throw new NullPointerException("rootView");
    }

    public static MmdpItemPartySelectionSimpleGuestNameBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MmdpItemPartySelectionSimpleGuestNameBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mmdp_item_party_selection_simple_guest_name, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public TextView getRoot() {
        return this.rootView;
    }
}
