package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FinderDetailMultiLocationItemLayoutBinding implements ViewBinding {
    public final ImageView arrowIv;
    public final MaterialTextView distanceTv;
    public final View dividerView;
    public final ImageView locationIcon;
    public final MaterialTextView locationNameTv;
    private final ConstraintLayout rootView;

    private FinderDetailMultiLocationItemLayoutBinding(ConstraintLayout constraintLayout, ImageView imageView, MaterialTextView materialTextView, View view, ImageView imageView2, MaterialTextView materialTextView2) {
        this.rootView = constraintLayout;
        this.arrowIv = imageView;
        this.distanceTv = materialTextView;
        this.dividerView = view;
        this.locationIcon = imageView2;
        this.locationNameTv = materialTextView2;
    }

    public static FinderDetailMultiLocationItemLayoutBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.arrow_iv;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.distance_tv;
            MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
            if (materialTextView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.divider_view))) != null) {
                i = R.id.location_icon;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView2 != null) {
                    i = R.id.location_name_tv;
                    MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                    if (materialTextView2 != null) {
                        return new FinderDetailMultiLocationItemLayoutBinding((ConstraintLayout) view, imageView, materialTextView, viewFindChildViewById, imageView2, materialTextView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FinderDetailMultiLocationItemLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FinderDetailMultiLocationItemLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.finder_detail_multi_location_item_layout, viewGroup, false);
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
