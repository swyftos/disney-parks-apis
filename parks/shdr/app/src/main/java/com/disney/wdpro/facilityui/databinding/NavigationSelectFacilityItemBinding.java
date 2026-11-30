package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.support.views.FontTextView;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class NavigationSelectFacilityItemBinding implements ViewBinding {
    public final View divider;
    public final MaterialTextView facilityDistance;
    public final FontTextView facilityFontImage;
    public final AppCompatImageView facilityImage;
    public final MaterialTextView facilityName;
    public final LinearLayoutCompat imageLayout;
    private final ConstraintLayout rootView;

    private NavigationSelectFacilityItemBinding(ConstraintLayout constraintLayout, View view, MaterialTextView materialTextView, FontTextView fontTextView, AppCompatImageView appCompatImageView, MaterialTextView materialTextView2, LinearLayoutCompat linearLayoutCompat) {
        this.rootView = constraintLayout;
        this.divider = view;
        this.facilityDistance = materialTextView;
        this.facilityFontImage = fontTextView;
        this.facilityImage = appCompatImageView;
        this.facilityName = materialTextView2;
        this.imageLayout = linearLayoutCompat;
    }

    public static NavigationSelectFacilityItemBinding bind(View view) {
        int i = R.id.divider;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById != null) {
            i = R.id.facilityDistance;
            MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
            if (materialTextView != null) {
                i = R.id.facilityFontImage;
                FontTextView fontTextView = (FontTextView) ViewBindings.findChildViewById(view, i);
                if (fontTextView != null) {
                    i = R.id.facilityImage;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                    if (appCompatImageView != null) {
                        i = R.id.facilityName;
                        MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                        if (materialTextView2 != null) {
                            i = R.id.imageLayout;
                            LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
                            if (linearLayoutCompat != null) {
                                return new NavigationSelectFacilityItemBinding((ConstraintLayout) view, viewFindChildViewById, materialTextView, fontTextView, appCompatImageView, materialTextView2, linearLayoutCompat);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static NavigationSelectFacilityItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static NavigationSelectFacilityItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.navigation_select_facility_item, viewGroup, false);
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
