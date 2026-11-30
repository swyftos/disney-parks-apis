package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.support.views.RoundedCornerImageView;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class HotMerchandiseItemLayoutBinding implements ViewBinding {
    public final RoundedCornerImageView imageView;
    public final View leftDividerLineView;
    private final ConstraintLayout rootView;
    public final MaterialTextView titleTextView;

    private HotMerchandiseItemLayoutBinding(ConstraintLayout constraintLayout, RoundedCornerImageView roundedCornerImageView, View view, MaterialTextView materialTextView) {
        this.rootView = constraintLayout;
        this.imageView = roundedCornerImageView;
        this.leftDividerLineView = view;
        this.titleTextView = materialTextView;
    }

    public static HotMerchandiseItemLayoutBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.imageView;
        RoundedCornerImageView roundedCornerImageView = (RoundedCornerImageView) ViewBindings.findChildViewById(view, i);
        if (roundedCornerImageView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.leftDividerLineView))) != null) {
            i = R.id.titleTextView;
            MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
            if (materialTextView != null) {
                return new HotMerchandiseItemLayoutBinding((ConstraintLayout) view, roundedCornerImageView, viewFindChildViewById, materialTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static HotMerchandiseItemLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static HotMerchandiseItemLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.hot_merchandise_item_layout, viewGroup, false);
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
