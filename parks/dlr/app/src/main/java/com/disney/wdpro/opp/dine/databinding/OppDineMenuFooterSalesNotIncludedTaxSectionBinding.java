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
public final class OppDineMenuFooterSalesNotIncludedTaxSectionBinding implements a {
    public final TextView menuFooterTwoSalesTax;
    private final LinearLayout rootView;

    private OppDineMenuFooterSalesNotIncludedTaxSectionBinding(LinearLayout linearLayout, TextView textView) {
        this.rootView = linearLayout;
        this.menuFooterTwoSalesTax = textView;
    }

    public static OppDineMenuFooterSalesNotIncludedTaxSectionBinding bind(View view) {
        int i = R.id.menu_footer_two_sales_tax;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            return new OppDineMenuFooterSalesNotIncludedTaxSectionBinding((LinearLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineMenuFooterSalesNotIncludedTaxSectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineMenuFooterSalesNotIncludedTaxSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_menu_footer_sales_not_included_tax_section, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
