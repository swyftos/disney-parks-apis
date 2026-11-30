package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.views.FinderDetailSubTitleView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FinderitemRowDetailBinding implements ViewBinding {
    public final View dividerLineView;
    private final LinearLayout rootView;
    public final FinderDetailSubTitleView titleBar;

    private FinderitemRowDetailBinding(LinearLayout linearLayout, View view, FinderDetailSubTitleView finderDetailSubTitleView) {
        this.rootView = linearLayout;
        this.dividerLineView = view;
        this.titleBar = finderDetailSubTitleView;
    }

    public static FinderitemRowDetailBinding bind(View view) {
        int i = R.id.divider_line_view;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById != null) {
            i = R.id.titleBar;
            FinderDetailSubTitleView finderDetailSubTitleView = (FinderDetailSubTitleView) ViewBindings.findChildViewById(view, i);
            if (finderDetailSubTitleView != null) {
                return new FinderitemRowDetailBinding((LinearLayout) view, viewFindChildViewById, finderDetailSubTitleView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FinderitemRowDetailBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FinderitemRowDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.finderitem_row_detail, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
