package com.disney.wdpro.park.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.park.R;
import com.disney.wdpro.tangram_ui.SecondFloorRefreshLayout;
import com.disney.wdpro.tangram_ui.TangramRecyclerView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FragmentHomePageBinding implements ViewBinding {
    public final TangramRecyclerView recyclerView;
    public final SecondFloorRefreshLayout refreshLayout;
    private final RelativeLayout rootView;
    public final View viewDynamicErrorLayout;

    private FragmentHomePageBinding(RelativeLayout relativeLayout, TangramRecyclerView tangramRecyclerView, SecondFloorRefreshLayout secondFloorRefreshLayout, View view) {
        this.rootView = relativeLayout;
        this.recyclerView = tangramRecyclerView;
        this.refreshLayout = secondFloorRefreshLayout;
        this.viewDynamicErrorLayout = view;
    }

    public static FragmentHomePageBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.recycler_view;
        TangramRecyclerView tangramRecyclerView = (TangramRecyclerView) ViewBindings.findChildViewById(view, i);
        if (tangramRecyclerView != null) {
            i = R.id.refresh_layout;
            SecondFloorRefreshLayout secondFloorRefreshLayout = (SecondFloorRefreshLayout) ViewBindings.findChildViewById(view, i);
            if (secondFloorRefreshLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.view_dynamic_error_layout))) != null) {
                return new FragmentHomePageBinding((RelativeLayout) view, tangramRecyclerView, secondFloorRefreshLayout, viewFindChildViewById);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentHomePageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentHomePageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_home_page, viewGroup, false);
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
