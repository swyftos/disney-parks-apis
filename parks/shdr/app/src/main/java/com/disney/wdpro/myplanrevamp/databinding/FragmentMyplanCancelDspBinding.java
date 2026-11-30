package com.disney.wdpro.myplanrevamp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.myplanrevamp.widget.DisneyTitleBarView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FragmentMyplanCancelDspBinding implements ViewBinding {
    public final MaterialButton cancelDspBtn;
    public final Guideline guideline2;
    public final Guideline guideline3;
    public final RecyclerView recyclerView;
    private final LinearLayout rootView;
    public final MaterialTextView subTitleTv;
    public final DisneyTitleBarView titleBar;
    public final View view2;

    private FragmentMyplanCancelDspBinding(LinearLayout linearLayout, MaterialButton materialButton, Guideline guideline, Guideline guideline2, RecyclerView recyclerView, MaterialTextView materialTextView, DisneyTitleBarView disneyTitleBarView, View view) {
        this.rootView = linearLayout;
        this.cancelDspBtn = materialButton;
        this.guideline2 = guideline;
        this.guideline3 = guideline2;
        this.recyclerView = recyclerView;
        this.subTitleTv = materialTextView;
        this.titleBar = disneyTitleBarView;
        this.view2 = view;
    }

    public static FragmentMyplanCancelDspBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.cancel_dsp_btn;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(view, i);
        if (materialButton != null) {
            i = R.id.guideline2;
            Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
            if (guideline != null) {
                i = R.id.guideline3;
                Guideline guideline2 = (Guideline) ViewBindings.findChildViewById(view, i);
                if (guideline2 != null) {
                    i = R.id.recyclerView;
                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                    if (recyclerView != null) {
                        i = R.id.subTitleTv;
                        MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                        if (materialTextView != null) {
                            i = R.id.title_bar;
                            DisneyTitleBarView disneyTitleBarView = (DisneyTitleBarView) ViewBindings.findChildViewById(view, i);
                            if (disneyTitleBarView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.view2))) != null) {
                                return new FragmentMyplanCancelDspBinding((LinearLayout) view, materialButton, guideline, guideline2, recyclerView, materialTextView, disneyTitleBarView, viewFindChildViewById);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentMyplanCancelDspBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentMyplanCancelDspBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_myplan_cancel_dsp, viewGroup, false);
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
