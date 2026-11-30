package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MenuCardLayoutFooterBinding implements a {
    private final TextView rootView;
    public final TextView txtFooterLegalDisclaimer;

    private MenuCardLayoutFooterBinding(TextView textView, TextView textView2) {
        this.rootView = textView;
        this.txtFooterLegalDisclaimer = textView2;
    }

    public static MenuCardLayoutFooterBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) view;
        return new MenuCardLayoutFooterBinding(textView, textView);
    }

    public static MenuCardLayoutFooterBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MenuCardLayoutFooterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.menu_card_layout_footer, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public TextView getRoot() {
        return this.rootView;
    }
}
