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
public final class FragmentNavigationSelectListBinding implements ViewBinding {
    public final ViewNavigationSelectTitleLayoutBinding headerInclude;
    public final ViewNavigationNoDataErrorLayoutBinding noDataErrorLayout;
    private final LinearLayoutCompat rootView;
    public final RecyclerView selectListRecycleView;
    public final View separator;

    private FragmentNavigationSelectListBinding(LinearLayoutCompat linearLayoutCompat, ViewNavigationSelectTitleLayoutBinding viewNavigationSelectTitleLayoutBinding, ViewNavigationNoDataErrorLayoutBinding viewNavigationNoDataErrorLayoutBinding, RecyclerView recyclerView, View view) {
        this.rootView = linearLayoutCompat;
        this.headerInclude = viewNavigationSelectTitleLayoutBinding;
        this.noDataErrorLayout = viewNavigationNoDataErrorLayoutBinding;
        this.selectListRecycleView = recyclerView;
        this.separator = view;
    }

    public static FragmentNavigationSelectListBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.headerInclude;
        View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById2 != null) {
            ViewNavigationSelectTitleLayoutBinding viewNavigationSelectTitleLayoutBindingBind = ViewNavigationSelectTitleLayoutBinding.bind(viewFindChildViewById2);
            i = R.id.noDataErrorLayout;
            View viewFindChildViewById3 = ViewBindings.findChildViewById(view, i);
            if (viewFindChildViewById3 != null) {
                ViewNavigationNoDataErrorLayoutBinding viewNavigationNoDataErrorLayoutBindingBind = ViewNavigationNoDataErrorLayoutBinding.bind(viewFindChildViewById3);
                i = R.id.selectListRecycleView;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                if (recyclerView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.separator))) != null) {
                    return new FragmentNavigationSelectListBinding((LinearLayoutCompat) view, viewNavigationSelectTitleLayoutBindingBind, viewNavigationNoDataErrorLayoutBindingBind, recyclerView, viewFindChildViewById);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentNavigationSelectListBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentNavigationSelectListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_navigation_select_list, viewGroup, false);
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
