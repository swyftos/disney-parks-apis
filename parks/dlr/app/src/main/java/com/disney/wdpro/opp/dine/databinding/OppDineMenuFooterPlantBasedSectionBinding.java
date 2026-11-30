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
public final class OppDineMenuFooterPlantBasedSectionBinding implements a {
    public final TextView menuFooterTwoDesc;
    public final TextView menuFooterTwoTitle;
    private final LinearLayout rootView;

    private OppDineMenuFooterPlantBasedSectionBinding(LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.menuFooterTwoDesc = textView;
        this.menuFooterTwoTitle = textView2;
    }

    public static OppDineMenuFooterPlantBasedSectionBinding bind(View view) {
        int i = R.id.menu_footer_two_desc;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.menu_footer_two_title;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new OppDineMenuFooterPlantBasedSectionBinding((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineMenuFooterPlantBasedSectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineMenuFooterPlantBasedSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_menu_footer_plant_based_section, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
