package com.disney.wdpro.guestphotolib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.guestphotolib.R;
import com.disney.wdpro.support.views.RoundedCornerImageView;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class DspPhotoLayoutBinding implements ViewBinding {
    public final MaterialTextView backTextView;
    public final RoundedCornerImageView photoImage;
    private final ConstraintLayout rootView;
    public final MaterialTextView ticketNumberTv;
    public final View viewBg;

    private DspPhotoLayoutBinding(ConstraintLayout constraintLayout, MaterialTextView materialTextView, RoundedCornerImageView roundedCornerImageView, MaterialTextView materialTextView2, View view) {
        this.rootView = constraintLayout;
        this.backTextView = materialTextView;
        this.photoImage = roundedCornerImageView;
        this.ticketNumberTv = materialTextView2;
        this.viewBg = view;
    }

    public static DspPhotoLayoutBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.backTextView;
        MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
        if (materialTextView != null) {
            i = R.id.photoImage;
            RoundedCornerImageView roundedCornerImageView = (RoundedCornerImageView) ViewBindings.findChildViewById(view, i);
            if (roundedCornerImageView != null) {
                i = R.id.ticketNumberTv;
                MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                if (materialTextView2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.viewBg))) != null) {
                    return new DspPhotoLayoutBinding((ConstraintLayout) view, materialTextView, roundedCornerImageView, materialTextView2, viewFindChildViewById);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DspPhotoLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DspPhotoLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dsp_photo_layout, viewGroup, false);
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
