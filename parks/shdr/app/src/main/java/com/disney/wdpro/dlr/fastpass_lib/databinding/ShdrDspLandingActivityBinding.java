package com.disney.wdpro.dlr.fastpass_lib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.dlr.fastpass_lib.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ShdrDspLandingActivityBinding implements ViewBinding {
    public final ImageView backIcon;
    public final MaterialTextView dspTitle;
    public final FrameLayout fragmentContainer;
    private final ConstraintLayout rootView;
    public final View view;

    private ShdrDspLandingActivityBinding(ConstraintLayout constraintLayout, ImageView imageView, MaterialTextView materialTextView, FrameLayout frameLayout, View view) {
        this.rootView = constraintLayout;
        this.backIcon = imageView;
        this.dspTitle = materialTextView;
        this.fragmentContainer = frameLayout;
        this.view = view;
    }

    public static ShdrDspLandingActivityBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.backIcon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.dspTitle;
            MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
            if (materialTextView != null) {
                i = R.id.fragment_container;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                if (frameLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.view))) != null) {
                    return new ShdrDspLandingActivityBinding((ConstraintLayout) view, imageView, materialTextView, frameLayout, viewFindChildViewById);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ShdrDspLandingActivityBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ShdrDspLandingActivityBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.shdr_dsp_landing_activity, viewGroup, false);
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
