package com.disney.wdpro.mmdp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.mmdp.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpPartySelectionDisclaimerItemBinding implements a {
    public final TextView disclaimerInfoText;
    public final TextView iconTextView;
    private final LinearLayout rootView;

    private MmdpPartySelectionDisclaimerItemBinding(LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.disclaimerInfoText = textView;
        this.iconTextView = textView2;
    }

    public static MmdpPartySelectionDisclaimerItemBinding bind(View view) {
        int i = R.id.disclaimerInfoText;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.iconTextView;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new MmdpPartySelectionDisclaimerItemBinding((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MmdpPartySelectionDisclaimerItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MmdpPartySelectionDisclaimerItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mmdp_party_selection_disclaimer_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
