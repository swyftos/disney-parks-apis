package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.views.FinderDetailSubTitleView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FinderDetailHorizontalListItemBinding implements ViewBinding {
    public final View dividerLineView;
    public final RecyclerView recyclerView;
    private final ConstraintLayout rootView;
    public final FinderDetailSubTitleView titleBar;

    private FinderDetailHorizontalListItemBinding(ConstraintLayout constraintLayout, View view, RecyclerView recyclerView, FinderDetailSubTitleView finderDetailSubTitleView) {
        this.rootView = constraintLayout;
        this.dividerLineView = view;
        this.recyclerView = recyclerView;
        this.titleBar = finderDetailSubTitleView;
    }

    public static FinderDetailHorizontalListItemBinding bind(View view) {
        int i = R.id.dividerLineView;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById != null) {
            i = R.id.recyclerView;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
            if (recyclerView != null) {
                i = R.id.titleBar;
                FinderDetailSubTitleView finderDetailSubTitleView = (FinderDetailSubTitleView) ViewBindings.findChildViewById(view, i);
                if (finderDetailSubTitleView != null) {
                    return new FinderDetailHorizontalListItemBinding((ConstraintLayout) view, viewFindChildViewById, recyclerView, finderDetailSubTitleView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FinderDetailHorizontalListItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FinderDetailHorizontalListItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.finder_detail_horizontal_list_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
