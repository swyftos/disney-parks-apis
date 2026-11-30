package com.disney.wdpro.mmdp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.mmdp.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpItemPartySelectionAllGuestsProvisionedBinding implements a {
    public final TextView emptyTitle;
    private final ConstraintLayout rootView;

    private MmdpItemPartySelectionAllGuestsProvisionedBinding(ConstraintLayout constraintLayout, TextView textView) {
        this.rootView = constraintLayout;
        this.emptyTitle = textView;
    }

    public static MmdpItemPartySelectionAllGuestsProvisionedBinding bind(View view) {
        int i = R.id.emptyTitle;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            return new MmdpItemPartySelectionAllGuestsProvisionedBinding((ConstraintLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MmdpItemPartySelectionAllGuestsProvisionedBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MmdpItemPartySelectionAllGuestsProvisionedBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mmdp_item_party_selection_all_guests_provisioned, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
