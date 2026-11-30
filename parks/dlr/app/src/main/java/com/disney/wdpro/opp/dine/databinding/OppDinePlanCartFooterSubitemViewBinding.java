package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDinePlanCartFooterSubitemViewBinding implements a {
    public final RelativeLayout oppDineCartFooterSubitemContainer;
    public final TextView oppDineCartFooterSubitemLabel;
    public final TextView oppDineCartFooterSubitemPrimaryText;
    private final RelativeLayout rootView;

    private OppDinePlanCartFooterSubitemViewBinding(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, TextView textView, TextView textView2) {
        this.rootView = relativeLayout;
        this.oppDineCartFooterSubitemContainer = relativeLayout2;
        this.oppDineCartFooterSubitemLabel = textView;
        this.oppDineCartFooterSubitemPrimaryText = textView2;
    }

    public static OppDinePlanCartFooterSubitemViewBinding bind(View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view;
        int i = R.id.opp_dine_cart_footer_subitem_label;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.opp_dine_cart_footer_subitem_primary_text;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new OppDinePlanCartFooterSubitemViewBinding(relativeLayout, relativeLayout, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDinePlanCartFooterSubitemViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDinePlanCartFooterSubitemViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_plan_cart_footer_subitem_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
