package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineMenuCategoryGridViewBinding implements a {
    public final GridLayout oppDineMenuCategoryGrid;
    public final TextView oppDineMenuCategoryGridMoreButton;
    private final LinearLayout rootView;

    private OppDineMenuCategoryGridViewBinding(LinearLayout linearLayout, GridLayout gridLayout, TextView textView) {
        this.rootView = linearLayout;
        this.oppDineMenuCategoryGrid = gridLayout;
        this.oppDineMenuCategoryGridMoreButton = textView;
    }

    public static OppDineMenuCategoryGridViewBinding bind(View view) {
        int i = R.id.opp_dine_menu_category_grid;
        GridLayout gridLayout = (GridLayout) b.a(view, i);
        if (gridLayout != null) {
            i = R.id.opp_dine_menu_category_grid_more_button;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new OppDineMenuCategoryGridViewBinding((LinearLayout) view, gridLayout, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineMenuCategoryGridViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineMenuCategoryGridViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_menu_category_grid_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
