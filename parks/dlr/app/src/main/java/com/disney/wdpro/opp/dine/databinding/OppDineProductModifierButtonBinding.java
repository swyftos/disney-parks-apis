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
public final class OppDineProductModifierButtonBinding implements a {
    public final TextView buttonActualText;
    public final TextView buttonSupportText;
    private final FrameLayout rootView;

    private OppDineProductModifierButtonBinding(FrameLayout frameLayout, TextView textView, TextView textView2) {
        this.rootView = frameLayout;
        this.buttonActualText = textView;
        this.buttonSupportText = textView2;
    }

    public static OppDineProductModifierButtonBinding bind(View view) {
        int i = R.id.button_actual_text;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.button_support_text;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new OppDineProductModifierButtonBinding((FrameLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineProductModifierButtonBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineProductModifierButtonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_product_modifier_button, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
