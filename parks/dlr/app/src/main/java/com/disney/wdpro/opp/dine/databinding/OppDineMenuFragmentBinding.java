package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.menu.presentation.tab.MenuTabsView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineMenuFragmentBinding implements a {
    public final MenuTabsView oppDineMenuTabList;
    public final RecyclerView oppMenuRecyclerView;
    public final FrameLayout oppMenuViewBottomSection;
    public final Button oppMenuViewMyorderBtn;
    private final RelativeLayout rootView;

    private OppDineMenuFragmentBinding(RelativeLayout relativeLayout, MenuTabsView menuTabsView, RecyclerView recyclerView, FrameLayout frameLayout, Button button) {
        this.rootView = relativeLayout;
        this.oppDineMenuTabList = menuTabsView;
        this.oppMenuRecyclerView = recyclerView;
        this.oppMenuViewBottomSection = frameLayout;
        this.oppMenuViewMyorderBtn = button;
    }

    public static OppDineMenuFragmentBinding bind(View view) {
        RecyclerView recyclerViewA;
        int i = R.id.opp_dine_menu_tab_list;
        MenuTabsView menuTabsViewA = b.a(view, i);
        if (menuTabsViewA != null && (recyclerViewA = b.a(view, (i = R.id.opp_menu_recycler_view))) != null) {
            i = R.id.opp_menu_view_bottom_section;
            FrameLayout frameLayout = (FrameLayout) b.a(view, i);
            if (frameLayout != null) {
                i = R.id.opp_menu_view_myorder_btn;
                Button button = (Button) b.a(view, i);
                if (button != null) {
                    return new OppDineMenuFragmentBinding((RelativeLayout) view, menuTabsViewA, recyclerViewA, frameLayout, button);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineMenuFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineMenuFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_menu_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
