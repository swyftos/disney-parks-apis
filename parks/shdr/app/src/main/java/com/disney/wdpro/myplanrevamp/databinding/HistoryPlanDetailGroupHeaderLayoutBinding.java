package com.disney.wdpro.myplanrevamp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.myplanrevamp.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class HistoryPlanDetailGroupHeaderLayoutBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final MaterialTextView titleParkTv;
    public final View verticalLine;

    private HistoryPlanDetailGroupHeaderLayoutBinding(LinearLayout linearLayout, MaterialTextView materialTextView, View view) {
        this.rootView = linearLayout;
        this.titleParkTv = materialTextView;
        this.verticalLine = view;
    }

    public static HistoryPlanDetailGroupHeaderLayoutBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.title_park_tv;
        MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
        if (materialTextView == null || (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.vertical_line))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new HistoryPlanDetailGroupHeaderLayoutBinding((LinearLayout) view, materialTextView, viewFindChildViewById);
    }

    public static HistoryPlanDetailGroupHeaderLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static HistoryPlanDetailGroupHeaderLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.history_plan_detail_group_header_layout, viewGroup, false);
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
