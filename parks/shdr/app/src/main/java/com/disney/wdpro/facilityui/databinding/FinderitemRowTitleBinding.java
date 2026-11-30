package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.support.widget.TextFlowLayout;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FinderitemRowTitleBinding implements ViewBinding {
    public final LinearLayout actionLayout;
    public final View dividerLine;
    public final MaterialTextView finderDetailName;
    public final MaterialTextView finderDetailSponsor;
    public final MaterialTextView photoPassTextView;
    public final MaterialTextView reserveTextView;
    private final ConstraintLayout rootView;
    public final TextFlowLayout textFlowLayout;

    private FinderitemRowTitleBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, View view, MaterialTextView materialTextView, MaterialTextView materialTextView2, MaterialTextView materialTextView3, MaterialTextView materialTextView4, TextFlowLayout textFlowLayout) {
        this.rootView = constraintLayout;
        this.actionLayout = linearLayout;
        this.dividerLine = view;
        this.finderDetailName = materialTextView;
        this.finderDetailSponsor = materialTextView2;
        this.photoPassTextView = materialTextView3;
        this.reserveTextView = materialTextView4;
        this.textFlowLayout = textFlowLayout;
    }

    public static FinderitemRowTitleBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.actionLayout;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.dividerLine))) != null) {
            i = R.id.finder_detail_name;
            MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
            if (materialTextView != null) {
                i = R.id.finder_detail_sponsor;
                MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                if (materialTextView2 != null) {
                    i = R.id.photoPassTextView;
                    MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                    if (materialTextView3 != null) {
                        i = R.id.reserveTextView;
                        MaterialTextView materialTextView4 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                        if (materialTextView4 != null) {
                            i = R.id.textFlowLayout;
                            TextFlowLayout textFlowLayout = (TextFlowLayout) ViewBindings.findChildViewById(view, i);
                            if (textFlowLayout != null) {
                                return new FinderitemRowTitleBinding((ConstraintLayout) view, linearLayout, viewFindChildViewById, materialTextView, materialTextView2, materialTextView3, materialTextView4, textFlowLayout);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FinderitemRowTitleBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FinderitemRowTitleBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.finderitem_row_title, viewGroup, false);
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
