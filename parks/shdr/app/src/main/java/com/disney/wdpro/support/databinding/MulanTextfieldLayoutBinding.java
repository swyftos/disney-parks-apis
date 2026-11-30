package com.disney.wdpro.support.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.views.MulanAnimatedLabelEditText;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class MulanTextfieldLayoutBinding implements ViewBinding {
    public final MulanAnimatedLabelEditText animatedLabelEditText;
    public final AppCompatImageView clearIv;
    public final FrameLayout editTextPaddingFLayout;
    public final MaterialTextView errorTv;
    public final MotionLayout motionLayout;
    private final MotionLayout rootView;
    public final LinearLayoutCompat tailingLLayout;
    public final MaterialTextView tailingTv;
    public final LinearLayoutCompat textFieldLLayout;

    private MulanTextfieldLayoutBinding(MotionLayout motionLayout, MulanAnimatedLabelEditText mulanAnimatedLabelEditText, AppCompatImageView appCompatImageView, FrameLayout frameLayout, MaterialTextView materialTextView, MotionLayout motionLayout2, LinearLayoutCompat linearLayoutCompat, MaterialTextView materialTextView2, LinearLayoutCompat linearLayoutCompat2) {
        this.rootView = motionLayout;
        this.animatedLabelEditText = mulanAnimatedLabelEditText;
        this.clearIv = appCompatImageView;
        this.editTextPaddingFLayout = frameLayout;
        this.errorTv = materialTextView;
        this.motionLayout = motionLayout2;
        this.tailingLLayout = linearLayoutCompat;
        this.tailingTv = materialTextView2;
        this.textFieldLLayout = linearLayoutCompat2;
    }

    public static MulanTextfieldLayoutBinding bind(View view) {
        int i = R.id.animatedLabelEditText;
        MulanAnimatedLabelEditText mulanAnimatedLabelEditText = (MulanAnimatedLabelEditText) ViewBindings.findChildViewById(view, i);
        if (mulanAnimatedLabelEditText != null) {
            i = R.id.clearIv;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
            if (appCompatImageView != null) {
                i = R.id.editTextPaddingFLayout;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                if (frameLayout != null) {
                    i = R.id.errorTv;
                    MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                    if (materialTextView != null) {
                        MotionLayout motionLayout = (MotionLayout) view;
                        i = R.id.tailingLLayout;
                        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
                        if (linearLayoutCompat != null) {
                            i = R.id.tailingTv;
                            MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                            if (materialTextView2 != null) {
                                i = R.id.textFieldLLayout;
                                LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
                                if (linearLayoutCompat2 != null) {
                                    return new MulanTextfieldLayoutBinding(motionLayout, mulanAnimatedLabelEditText, appCompatImageView, frameLayout, materialTextView, motionLayout, linearLayoutCompat, materialTextView2, linearLayoutCompat2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MulanTextfieldLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MulanTextfieldLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mulan_textfield_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public MotionLayout getRoot() {
        return this.rootView;
    }
}
