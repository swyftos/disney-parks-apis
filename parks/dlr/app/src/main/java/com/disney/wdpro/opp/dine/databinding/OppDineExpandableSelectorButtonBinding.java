package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineExpandableSelectorButtonBinding implements a {
    private final FrameLayout rootView;
    public final TextView selectorButton;

    private OppDineExpandableSelectorButtonBinding(FrameLayout frameLayout, TextView textView) {
        this.rootView = frameLayout;
        this.selectorButton = textView;
    }

    public static OppDineExpandableSelectorButtonBinding bind(View view) {
        int i = R.id.selectorButton;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            return new OppDineExpandableSelectorButtonBinding((FrameLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineExpandableSelectorButtonBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineExpandableSelectorButtonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_expandable_selector_button, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
