package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.ui.tab.TabMenuView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class CategoryTabMenuViewBinding implements a {
    public final View bottomDivider;
    private final LinearLayout rootView;
    public final LinearLayout tabMenuCategoryContainer;
    public final TabMenuView tabMenuCategoryTabs;
    public final View tabMenuDivider;

    private CategoryTabMenuViewBinding(LinearLayout linearLayout, View view, LinearLayout linearLayout2, TabMenuView tabMenuView, View view2) {
        this.rootView = linearLayout;
        this.bottomDivider = view;
        this.tabMenuCategoryContainer = linearLayout2;
        this.tabMenuCategoryTabs = tabMenuView;
        this.tabMenuDivider = view2;
    }

    public static CategoryTabMenuViewBinding bind(View view) {
        View viewA;
        int i = R.id.bottom_divider;
        View viewA2 = b.a(view, i);
        if (viewA2 != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            i = R.id.tab_menu_category_tabs;
            TabMenuView tabMenuViewA = b.a(view, i);
            if (tabMenuViewA != null && (viewA = b.a(view, (i = R.id.tab_menu_divider))) != null) {
                return new CategoryTabMenuViewBinding(linearLayout, viewA2, linearLayout, tabMenuViewA, viewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CategoryTabMenuViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CategoryTabMenuViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.category_tab_menu_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
