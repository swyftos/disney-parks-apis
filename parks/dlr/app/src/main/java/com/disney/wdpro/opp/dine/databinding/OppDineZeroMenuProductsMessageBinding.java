package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineZeroMenuProductsMessageBinding implements a {
    public final TextView oppDineSubMenuWarnButton;
    public final LinearLayout oppDineSubMenuWarnContainer;
    public final TextView oppDineSubMenuWarnText;
    public final TextView oppDineSubMenuWarnTitle;
    private final LinearLayout rootView;

    private OppDineZeroMenuProductsMessageBinding(LinearLayout linearLayout, TextView textView, LinearLayout linearLayout2, TextView textView2, TextView textView3) {
        this.rootView = linearLayout;
        this.oppDineSubMenuWarnButton = textView;
        this.oppDineSubMenuWarnContainer = linearLayout2;
        this.oppDineSubMenuWarnText = textView2;
        this.oppDineSubMenuWarnTitle = textView3;
    }

    public static OppDineZeroMenuProductsMessageBinding bind(View view) {
        int i = R.id.opp_dine_sub_menu_warn_button;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.opp_dine_sub_menu_warn_container;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null) {
                i = R.id.opp_dine_sub_menu_warn_text;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.opp_dine_sub_menu_warn_title;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        return new OppDineZeroMenuProductsMessageBinding((LinearLayout) view, textView, linearLayout, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineZeroMenuProductsMessageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineZeroMenuProductsMessageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_zero_menu_products_message, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
