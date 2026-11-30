package com.disney.wdpro.shdr_binding_lib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.shdr_binding_lib.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class FragmentScanBinding implements ViewBinding {
    public final ImageButton backBtn;
    public final MaterialTextView bottomTipsText;
    public final FrameLayout btnContainer;
    public final Guideline gTopHorizontal;
    public final Guideline gTopHorizontal2;
    private final FrameLayout rootView;
    public final FrameLayout scannerContainer;
    public final MaterialTextView topTipsCountText;
    public final MaterialTextView topTipsText;

    private FragmentScanBinding(FrameLayout frameLayout, ImageButton imageButton, MaterialTextView materialTextView, FrameLayout frameLayout2, Guideline guideline, Guideline guideline2, FrameLayout frameLayout3, MaterialTextView materialTextView2, MaterialTextView materialTextView3) {
        this.rootView = frameLayout;
        this.backBtn = imageButton;
        this.bottomTipsText = materialTextView;
        this.btnContainer = frameLayout2;
        this.gTopHorizontal = guideline;
        this.gTopHorizontal2 = guideline2;
        this.scannerContainer = frameLayout3;
        this.topTipsCountText = materialTextView2;
        this.topTipsText = materialTextView3;
    }

    public static FragmentScanBinding bind(View view) {
        int i = R.id.back_btn;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.bottomTipsText;
            MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
            if (materialTextView != null) {
                i = R.id.btn_container;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                if (frameLayout != null) {
                    i = R.id.g_top_horizontal;
                    Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
                    if (guideline != null) {
                        i = R.id.g_top_horizontal_2;
                        Guideline guideline2 = (Guideline) ViewBindings.findChildViewById(view, i);
                        if (guideline2 != null) {
                            i = R.id.scanner_container;
                            FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                            if (frameLayout2 != null) {
                                i = R.id.topTipsCountText;
                                MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                if (materialTextView2 != null) {
                                    i = R.id.topTipsText;
                                    MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                    if (materialTextView3 != null) {
                                        return new FragmentScanBinding((FrameLayout) view, imageButton, materialTextView, frameLayout, guideline, guideline2, frameLayout2, materialTextView2, materialTextView3);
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

    public static FragmentScanBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentScanBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_scan, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
