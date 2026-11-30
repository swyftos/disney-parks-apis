package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FragmentNavigationSelectBinding implements ViewBinding {
    public final LinearLayoutCompat fragmentNavigationSelect;
    public final ViewNavigationSelectTitleLayoutBinding headerInclude;
    public final LinearLayoutCompat locationSelectLayout;
    private final LinearLayoutCompat rootView;
    public final RecyclerView selectRecycleView;
    public final View separator;
    public final ViewNavigationSelectStartEndLayoutBinding startEndLayout;

    private FragmentNavigationSelectBinding(LinearLayoutCompat linearLayoutCompat, LinearLayoutCompat linearLayoutCompat2, ViewNavigationSelectTitleLayoutBinding viewNavigationSelectTitleLayoutBinding, LinearLayoutCompat linearLayoutCompat3, RecyclerView recyclerView, View view, ViewNavigationSelectStartEndLayoutBinding viewNavigationSelectStartEndLayoutBinding) {
        this.rootView = linearLayoutCompat;
        this.fragmentNavigationSelect = linearLayoutCompat2;
        this.headerInclude = viewNavigationSelectTitleLayoutBinding;
        this.locationSelectLayout = linearLayoutCompat3;
        this.selectRecycleView = recyclerView;
        this.separator = view;
        this.startEndLayout = viewNavigationSelectStartEndLayoutBinding;
    }

    public static FragmentNavigationSelectBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) view;
        int i = R.id.headerInclude;
        View viewFindChildViewById3 = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById3 != null) {
            ViewNavigationSelectTitleLayoutBinding viewNavigationSelectTitleLayoutBindingBind = ViewNavigationSelectTitleLayoutBinding.bind(viewFindChildViewById3);
            i = R.id.locationSelectLayout;
            LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
            if (linearLayoutCompat2 != null) {
                i = R.id.selectRecycleView;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                if (recyclerView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.separator))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.start_end_layout))) != null) {
                    return new FragmentNavigationSelectBinding(linearLayoutCompat, linearLayoutCompat, viewNavigationSelectTitleLayoutBindingBind, linearLayoutCompat2, recyclerView, viewFindChildViewById, ViewNavigationSelectStartEndLayoutBinding.bind(viewFindChildViewById2));
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentNavigationSelectBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentNavigationSelectBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_navigation_select, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayoutCompat getRoot() {
        return this.rootView;
    }
}
