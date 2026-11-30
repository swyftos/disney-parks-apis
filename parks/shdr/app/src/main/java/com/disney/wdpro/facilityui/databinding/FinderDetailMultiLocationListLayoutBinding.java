package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FinderDetailMultiLocationListLayoutBinding implements ViewBinding {
    public final View dividerLineView;
    public final MaterialTextView labelNameTv;
    public final ConstraintLayout locationLabelLayout;
    public final MaterialTextView openLocationTv;
    public final RecyclerView recyclerView;
    private final ConstraintLayout rootView;
    public final MaterialTextView titleTv;

    private FinderDetailMultiLocationListLayoutBinding(ConstraintLayout constraintLayout, View view, MaterialTextView materialTextView, ConstraintLayout constraintLayout2, MaterialTextView materialTextView2, RecyclerView recyclerView, MaterialTextView materialTextView3) {
        this.rootView = constraintLayout;
        this.dividerLineView = view;
        this.labelNameTv = materialTextView;
        this.locationLabelLayout = constraintLayout2;
        this.openLocationTv = materialTextView2;
        this.recyclerView = recyclerView;
        this.titleTv = materialTextView3;
    }

    public static FinderDetailMultiLocationListLayoutBinding bind(View view) {
        int i = R.id.divider_line_view;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById != null) {
            i = R.id.label_name_tv;
            MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
            if (materialTextView != null) {
                i = R.id.location_label_layout;
                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                if (constraintLayout != null) {
                    i = R.id.open_location_tv;
                    MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                    if (materialTextView2 != null) {
                        i = R.id.recycler_view;
                        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                        if (recyclerView != null) {
                            i = R.id.title_tv;
                            MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                            if (materialTextView3 != null) {
                                return new FinderDetailMultiLocationListLayoutBinding((ConstraintLayout) view, viewFindChildViewById, materialTextView, constraintLayout, materialTextView2, recyclerView, materialTextView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FinderDetailMultiLocationListLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FinderDetailMultiLocationListLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.finder_detail_multi_location_list_layout, viewGroup, false);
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
