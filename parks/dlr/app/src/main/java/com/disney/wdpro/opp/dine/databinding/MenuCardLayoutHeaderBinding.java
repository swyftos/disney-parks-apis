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
public final class MenuCardLayoutHeaderBinding implements a {
    private final LinearLayout rootView;
    public final View todayItemSeparator;
    public final TextView txtTitleMeal;

    private MenuCardLayoutHeaderBinding(LinearLayout linearLayout, View view, TextView textView) {
        this.rootView = linearLayout;
        this.todayItemSeparator = view;
        this.txtTitleMeal = textView;
    }

    public static MenuCardLayoutHeaderBinding bind(View view) {
        int i = R.id.today_item_separator;
        View viewA = b.a(view, i);
        if (viewA != null) {
            i = R.id.txt_title_meal;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new MenuCardLayoutHeaderBinding((LinearLayout) view, viewA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MenuCardLayoutHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MenuCardLayoutHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.menu_card_layout_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
