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
public final class OppDineMenuFooterDisneyCheckBinding implements a {
    public final TextView menuFooterDesc;
    public final LinearLayout menuFooterDisneyCheckContainer;
    public final TextView menuFooterIcon;
    public final TextView menuFooterTitle;
    private final LinearLayout rootView;

    private OppDineMenuFooterDisneyCheckBinding(LinearLayout linearLayout, TextView textView, LinearLayout linearLayout2, TextView textView2, TextView textView3) {
        this.rootView = linearLayout;
        this.menuFooterDesc = textView;
        this.menuFooterDisneyCheckContainer = linearLayout2;
        this.menuFooterIcon = textView2;
        this.menuFooterTitle = textView3;
    }

    public static OppDineMenuFooterDisneyCheckBinding bind(View view) {
        int i = R.id.menu_footer_desc;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.menu_footer_disney_check_container;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null) {
                i = R.id.menu_footer_icon;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.menu_footer_title;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        return new OppDineMenuFooterDisneyCheckBinding((LinearLayout) view, textView, linearLayout, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineMenuFooterDisneyCheckBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineMenuFooterDisneyCheckBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_menu_footer_disney_check, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
