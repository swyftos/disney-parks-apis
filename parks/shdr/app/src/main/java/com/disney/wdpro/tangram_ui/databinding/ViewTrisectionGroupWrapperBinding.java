package com.disney.wdpro.tangram_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.tangram_ui.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ViewTrisectionGroupWrapperBinding implements ViewBinding {
    public final LinearLayoutCompat header;
    public final ViewTitleSubtitleCellBinding headerInclude;
    private final ConstraintLayout rootView;
    public final ViewTrisectionGroupCellBinding trisectionGroupView;

    private ViewTrisectionGroupWrapperBinding(ConstraintLayout constraintLayout, LinearLayoutCompat linearLayoutCompat, ViewTitleSubtitleCellBinding viewTitleSubtitleCellBinding, ViewTrisectionGroupCellBinding viewTrisectionGroupCellBinding) {
        this.rootView = constraintLayout;
        this.header = linearLayoutCompat;
        this.headerInclude = viewTitleSubtitleCellBinding;
        this.trisectionGroupView = viewTrisectionGroupCellBinding;
    }

    public static ViewTrisectionGroupWrapperBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.header;
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
        if (linearLayoutCompat != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.headerInclude))) != null) {
            ViewTitleSubtitleCellBinding viewTitleSubtitleCellBindingBind = ViewTitleSubtitleCellBinding.bind(viewFindChildViewById);
            int i2 = R.id.trisectionGroupView;
            View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i2);
            if (viewFindChildViewById2 != null) {
                return new ViewTrisectionGroupWrapperBinding((ConstraintLayout) view, linearLayoutCompat, viewTitleSubtitleCellBindingBind, ViewTrisectionGroupCellBinding.bind(viewFindChildViewById2));
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewTrisectionGroupWrapperBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewTrisectionGroupWrapperBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_trisection_group_wrapper, viewGroup, false);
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
