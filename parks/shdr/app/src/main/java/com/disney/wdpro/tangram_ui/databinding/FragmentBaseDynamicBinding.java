package com.disney.wdpro.tangram_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import com.disney.wdpro.tangram_ui.R;
import com.disney.wdpro.tangram_ui.TangramRecyclerView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class FragmentBaseDynamicBinding implements ViewBinding {
    public final TangramRecyclerView recyclerView;
    public final PtrBaseContainer refreshLayout;
    private final RelativeLayout rootView;
    public final ViewDynamicErrorLayoutBinding viewDynamicErrorLayout;

    private FragmentBaseDynamicBinding(RelativeLayout relativeLayout, TangramRecyclerView tangramRecyclerView, PtrBaseContainer ptrBaseContainer, ViewDynamicErrorLayoutBinding viewDynamicErrorLayoutBinding) {
        this.rootView = relativeLayout;
        this.recyclerView = tangramRecyclerView;
        this.refreshLayout = ptrBaseContainer;
        this.viewDynamicErrorLayout = viewDynamicErrorLayoutBinding;
    }

    public static FragmentBaseDynamicBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.recycler_view;
        TangramRecyclerView tangramRecyclerView = (TangramRecyclerView) ViewBindings.findChildViewById(view, i);
        if (tangramRecyclerView != null) {
            i = R.id.refresh_layout;
            PtrBaseContainer ptrBaseContainer = (PtrBaseContainer) ViewBindings.findChildViewById(view, i);
            if (ptrBaseContainer != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.view_dynamic_error_layout))) != null) {
                return new FragmentBaseDynamicBinding((RelativeLayout) view, tangramRecyclerView, ptrBaseContainer, ViewDynamicErrorLayoutBinding.bind(viewFindChildViewById));
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentBaseDynamicBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentBaseDynamicBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_base_dynamic, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
