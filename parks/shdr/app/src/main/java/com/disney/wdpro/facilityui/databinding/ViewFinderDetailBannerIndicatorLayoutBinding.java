package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ViewFinderDetailBannerIndicatorLayoutBinding implements ViewBinding {
    public final MaterialTextView bannerIndicator;
    private final ConstraintLayout rootView;
    public final View transparentView;

    private ViewFinderDetailBannerIndicatorLayoutBinding(ConstraintLayout constraintLayout, MaterialTextView materialTextView, View view) {
        this.rootView = constraintLayout;
        this.bannerIndicator = materialTextView;
        this.transparentView = view;
    }

    public static ViewFinderDetailBannerIndicatorLayoutBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.banner_indicator;
        MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
        if (materialTextView == null || (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.transparentView))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new ViewFinderDetailBannerIndicatorLayoutBinding((ConstraintLayout) view, materialTextView, viewFindChildViewById);
    }

    public static ViewFinderDetailBannerIndicatorLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewFinderDetailBannerIndicatorLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_finder_detail_banner_indicator_layout, viewGroup, false);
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
