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
public final class OppMenuCategoryItemBinding implements a {
    public final TextView headerTitle;
    public final View menuCategoryDivider;
    private final LinearLayout rootView;

    private OppMenuCategoryItemBinding(LinearLayout linearLayout, TextView textView, View view) {
        this.rootView = linearLayout;
        this.headerTitle = textView;
        this.menuCategoryDivider = view;
    }

    public static OppMenuCategoryItemBinding bind(View view) {
        View viewA;
        int i = R.id.headerTitle;
        TextView textView = (TextView) b.a(view, i);
        if (textView == null || (viewA = b.a(view, (i = R.id.menu_category_divider))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new OppMenuCategoryItemBinding((LinearLayout) view, textView, viewA);
    }

    public static OppMenuCategoryItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppMenuCategoryItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_menu_category_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
