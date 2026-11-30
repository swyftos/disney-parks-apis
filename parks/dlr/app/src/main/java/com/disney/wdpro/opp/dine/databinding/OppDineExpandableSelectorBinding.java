package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.widget.ExpandableFlowLayout;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineExpandableSelectorBinding implements a {
    public final LinearLayout container;
    public final TextView currentSelectionText;
    public final ExpandableFlowLayout expandableSelector;
    private final LinearLayout rootView;
    public final LinearLayout section;
    public final TextView titleText;

    private OppDineExpandableSelectorBinding(LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, ExpandableFlowLayout expandableFlowLayout, LinearLayout linearLayout3, TextView textView2) {
        this.rootView = linearLayout;
        this.container = linearLayout2;
        this.currentSelectionText = textView;
        this.expandableSelector = expandableFlowLayout;
        this.section = linearLayout3;
        this.titleText = textView2;
    }

    public static OppDineExpandableSelectorBinding bind(View view) {
        ExpandableFlowLayout expandableFlowLayoutA;
        int i = R.id.container;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null) {
            i = R.id.currentSelectionText;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null && (expandableFlowLayoutA = b.a(view, (i = R.id.expandableSelector))) != null) {
                LinearLayout linearLayout2 = (LinearLayout) view;
                i = R.id.titleText;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new OppDineExpandableSelectorBinding(linearLayout2, linearLayout, textView, expandableFlowLayoutA, linearLayout2, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineExpandableSelectorBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineExpandableSelectorBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_expandable_selector, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
