package com.disney.wdpro.shdr_binding_lib.databinding;

import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.shdr_binding_lib.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class FragmentInputNumberBinding implements ViewBinding {
    public final EditText etInputNumber;
    public final ImageView imgClose;
    public final ImageView ivClear;
    public final View lineDivide;
    public final LinearLayout llBg;
    private final LinearLayout rootView;
    public final SurfaceView svVideo;
    public final MaterialTextView titleTv;
    public final MaterialTextView tvInputErrorTip;
    public final MaterialTextView tvInputTip;
    public final MaterialTextView tvSubmit;

    private FragmentInputNumberBinding(LinearLayout linearLayout, EditText editText, ImageView imageView, ImageView imageView2, View view, LinearLayout linearLayout2, SurfaceView surfaceView, MaterialTextView materialTextView, MaterialTextView materialTextView2, MaterialTextView materialTextView3, MaterialTextView materialTextView4) {
        this.rootView = linearLayout;
        this.etInputNumber = editText;
        this.imgClose = imageView;
        this.ivClear = imageView2;
        this.lineDivide = view;
        this.llBg = linearLayout2;
        this.svVideo = surfaceView;
        this.titleTv = materialTextView;
        this.tvInputErrorTip = materialTextView2;
        this.tvInputTip = materialTextView3;
        this.tvSubmit = materialTextView4;
    }

    public static FragmentInputNumberBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.et_input_number;
        EditText editText = (EditText) ViewBindings.findChildViewById(view, i);
        if (editText != null) {
            i = R.id.img_close;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.iv_clear;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.line_divide))) != null) {
                    i = R.id.ll_bg;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout != null) {
                        i = R.id.sv_video;
                        SurfaceView surfaceView = (SurfaceView) ViewBindings.findChildViewById(view, i);
                        if (surfaceView != null) {
                            i = R.id.title_tv;
                            MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                            if (materialTextView != null) {
                                i = R.id.tv_input_error_tip;
                                MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                if (materialTextView2 != null) {
                                    i = R.id.tv_input_tip;
                                    MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                    if (materialTextView3 != null) {
                                        i = R.id.tv_submit;
                                        MaterialTextView materialTextView4 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                        if (materialTextView4 != null) {
                                            return new FragmentInputNumberBinding((LinearLayout) view, editText, imageView, imageView2, viewFindChildViewById, linearLayout, surfaceView, materialTextView, materialTextView2, materialTextView3, materialTextView4);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentInputNumberBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentInputNumberBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_input_number, viewGroup, false);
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
