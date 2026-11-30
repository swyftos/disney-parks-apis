package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FinderDetailModuleThreeLineFacetBinding implements ViewBinding {
    public final LinearLayout finderDetailThreeLineContainer;
    public final MaterialTextView finderDetailThreeLineHeading;
    public final MaterialTextView finderDetailThreeLineMiddle;
    public final MaterialTextView finderDetailThreeLineSubHeading;
    private final LinearLayout rootView;

    private FinderDetailModuleThreeLineFacetBinding(LinearLayout linearLayout, LinearLayout linearLayout2, MaterialTextView materialTextView, MaterialTextView materialTextView2, MaterialTextView materialTextView3) {
        this.rootView = linearLayout;
        this.finderDetailThreeLineContainer = linearLayout2;
        this.finderDetailThreeLineHeading = materialTextView;
        this.finderDetailThreeLineMiddle = materialTextView2;
        this.finderDetailThreeLineSubHeading = materialTextView3;
    }

    public static FinderDetailModuleThreeLineFacetBinding bind(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R.id.finder_detail_three_line_heading;
        MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
        if (materialTextView != null) {
            i = R.id.finder_detail_three_line_middle;
            MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
            if (materialTextView2 != null) {
                i = R.id.finder_detail_three_line_sub_heading;
                MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                if (materialTextView3 != null) {
                    return new FinderDetailModuleThreeLineFacetBinding(linearLayout, linearLayout, materialTextView, materialTextView2, materialTextView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FinderDetailModuleThreeLineFacetBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FinderDetailModuleThreeLineFacetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.finder_detail_module_three_line_facet, viewGroup, false);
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
