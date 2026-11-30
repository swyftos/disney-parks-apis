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
public final class OppDineOptionalModifierItemBinding implements a {
    public final ExpandableFlowLayout containerModifiers;
    private final LinearLayout rootView;
    public final TextView textPrice;
    public final TextView textTitle;

    private OppDineOptionalModifierItemBinding(LinearLayout linearLayout, ExpandableFlowLayout expandableFlowLayout, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.containerModifiers = expandableFlowLayout;
        this.textPrice = textView;
        this.textTitle = textView2;
    }

    public static OppDineOptionalModifierItemBinding bind(View view) {
        int i = R.id.container_modifiers;
        ExpandableFlowLayout expandableFlowLayoutA = b.a(view, i);
        if (expandableFlowLayoutA != null) {
            i = R.id.text_price;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.text_title;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new OppDineOptionalModifierItemBinding((LinearLayout) view, expandableFlowLayoutA, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineOptionalModifierItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineOptionalModifierItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_optional_modifier_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
