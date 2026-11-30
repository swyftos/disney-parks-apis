package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FinderDetailShowTimeTextItemBinding implements ViewBinding {
    public final View dividingLineView;
    public final MaterialTextView nextShowTextView;
    public final LinearLayout nextShowTimeLayout;
    public final MaterialTextView nextShowTimeTextView;
    private final ConstraintLayout rootView;
    public final MaterialTextView timeTextView;
    public final View topDividingLineView;

    private FinderDetailShowTimeTextItemBinding(ConstraintLayout constraintLayout, View view, MaterialTextView materialTextView, LinearLayout linearLayout, MaterialTextView materialTextView2, MaterialTextView materialTextView3, View view2) {
        this.rootView = constraintLayout;
        this.dividingLineView = view;
        this.nextShowTextView = materialTextView;
        this.nextShowTimeLayout = linearLayout;
        this.nextShowTimeTextView = materialTextView2;
        this.timeTextView = materialTextView3;
        this.topDividingLineView = view2;
    }

    public static FinderDetailShowTimeTextItemBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.dividingLineView;
        View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById2 != null) {
            i = R.id.nextShowTextView;
            MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
            if (materialTextView != null) {
                i = R.id.nextShowTimeLayout;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout != null) {
                    i = R.id.nextShowTimeTextView;
                    MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                    if (materialTextView2 != null) {
                        i = R.id.timeTextView;
                        MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                        if (materialTextView3 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.topDividingLineView))) != null) {
                            return new FinderDetailShowTimeTextItemBinding((ConstraintLayout) view, viewFindChildViewById2, materialTextView, linearLayout, materialTextView2, materialTextView3, viewFindChildViewById);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FinderDetailShowTimeTextItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FinderDetailShowTimeTextItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.finder_detail_show_time_text_item, viewGroup, false);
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
