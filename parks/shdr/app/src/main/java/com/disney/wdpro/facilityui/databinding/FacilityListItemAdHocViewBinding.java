package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.views.CustomizeCropImageView;
import com.disney.wdpro.support.widget.TextFlowLayout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityListItemAdHocViewBinding implements ViewBinding {
    public final ConstraintLayout adHockCL;
    public final TextView descriptionTv;
    public final CustomizeCropImageView rightIv;
    private final ConstraintLayout rootView;
    public final TextFlowLayout textFlowLayout;
    public final TextView titleTv;

    private FacilityListItemAdHocViewBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, CustomizeCropImageView customizeCropImageView, TextFlowLayout textFlowLayout, TextView textView2) {
        this.rootView = constraintLayout;
        this.adHockCL = constraintLayout2;
        this.descriptionTv = textView;
        this.rightIv = customizeCropImageView;
        this.textFlowLayout = textFlowLayout;
        this.titleTv = textView2;
    }

    public static FacilityListItemAdHocViewBinding bind(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.descriptionTv;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.rightIv;
            CustomizeCropImageView customizeCropImageView = (CustomizeCropImageView) ViewBindings.findChildViewById(view, i);
            if (customizeCropImageView != null) {
                i = R.id.textFlowLayout;
                TextFlowLayout textFlowLayout = (TextFlowLayout) ViewBindings.findChildViewById(view, i);
                if (textFlowLayout != null) {
                    i = R.id.titleTv;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        return new FacilityListItemAdHocViewBinding(constraintLayout, constraintLayout, textView, customizeCropImageView, textFlowLayout, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FacilityListItemAdHocViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FacilityListItemAdHocViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.facility_list_item_ad_hoc_view, viewGroup, false);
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
