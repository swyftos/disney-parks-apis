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
public final class OppDineComboModifierItemBinding implements a {
    public final ExpandableFlowLayout containerModifiers;
    public final View graySeparator;
    private final LinearLayout rootView;
    public final TextView textTitle;

    private OppDineComboModifierItemBinding(LinearLayout linearLayout, ExpandableFlowLayout expandableFlowLayout, View view, TextView textView) {
        this.rootView = linearLayout;
        this.containerModifiers = expandableFlowLayout;
        this.graySeparator = view;
        this.textTitle = textView;
    }

    public static OppDineComboModifierItemBinding bind(View view) {
        View viewA;
        int i = R.id.container_modifiers;
        ExpandableFlowLayout expandableFlowLayoutA = b.a(view, i);
        if (expandableFlowLayoutA != null && (viewA = b.a(view, (i = R.id.gray_separator))) != null) {
            i = R.id.text_title;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new OppDineComboModifierItemBinding((LinearLayout) view, expandableFlowLayoutA, viewA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineComboModifierItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineComboModifierItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_combo_modifier_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
