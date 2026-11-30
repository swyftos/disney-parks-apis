package com.disney.wdpro.ticketsandpasses.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ExpandableListView;
import android.widget.RelativeLayout;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrDisneyContainer;
import com.disney.wdpro.ticketsandpasses.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class FragmentTicketsAndPassesViewBinding implements a {
    public final FragmentTicketsAndPassesEmptyBinding emptyContainer;
    public final ExpandableListView expandablePassportInfo;
    public final PtrDisneyContainer ptrContainer;
    private final RelativeLayout rootView;

    private FragmentTicketsAndPassesViewBinding(RelativeLayout relativeLayout, FragmentTicketsAndPassesEmptyBinding fragmentTicketsAndPassesEmptyBinding, ExpandableListView expandableListView, PtrDisneyContainer ptrDisneyContainer) {
        this.rootView = relativeLayout;
        this.emptyContainer = fragmentTicketsAndPassesEmptyBinding;
        this.expandablePassportInfo = expandableListView;
        this.ptrContainer = ptrDisneyContainer;
    }

    public static FragmentTicketsAndPassesViewBinding bind(View view) {
        PtrDisneyContainer ptrDisneyContainerA;
        int i = R.id.empty_container;
        View viewA = b.a(view, i);
        if (viewA != null) {
            FragmentTicketsAndPassesEmptyBinding fragmentTicketsAndPassesEmptyBindingBind = FragmentTicketsAndPassesEmptyBinding.bind(viewA);
            int i2 = R.id.expandable_passport_info;
            ExpandableListView expandableListView = (ExpandableListView) b.a(view, i2);
            if (expandableListView != null && (ptrDisneyContainerA = b.a(view, (i2 = R.id.ptr_container))) != null) {
                return new FragmentTicketsAndPassesViewBinding((RelativeLayout) view, fragmentTicketsAndPassesEmptyBindingBind, expandableListView, ptrDisneyContainerA);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentTicketsAndPassesViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentTicketsAndPassesViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_tickets_and_passes_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
