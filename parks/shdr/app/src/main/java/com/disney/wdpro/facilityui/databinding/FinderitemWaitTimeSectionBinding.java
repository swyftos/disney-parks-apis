package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.views.WaitTimeView;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FinderitemWaitTimeSectionBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final ConstraintLayout statusLayout;
    public final MaterialTextView statusText;
    public final MaterialTextView titleText;
    public final MaterialTextView titleWaitTimeText;
    public final ConstraintLayout waitTimeLayout;
    public final WaitTimeView waitTimeTextView;

    private FinderitemWaitTimeSectionBinding(LinearLayout linearLayout, ConstraintLayout constraintLayout, MaterialTextView materialTextView, MaterialTextView materialTextView2, MaterialTextView materialTextView3, ConstraintLayout constraintLayout2, WaitTimeView waitTimeView) {
        this.rootView = linearLayout;
        this.statusLayout = constraintLayout;
        this.statusText = materialTextView;
        this.titleText = materialTextView2;
        this.titleWaitTimeText = materialTextView3;
        this.waitTimeLayout = constraintLayout2;
        this.waitTimeTextView = waitTimeView;
    }

    public static FinderitemWaitTimeSectionBinding bind(View view) {
        int i = R.id.statusLayout;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
        if (constraintLayout != null) {
            i = R.id.statusText;
            MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
            if (materialTextView != null) {
                i = R.id.titleText;
                MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                if (materialTextView2 != null) {
                    i = R.id.titleWaitTimeText;
                    MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                    if (materialTextView3 != null) {
                        i = R.id.waitTimeLayout;
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                        if (constraintLayout2 != null) {
                            i = R.id.waitTimeTextView;
                            WaitTimeView waitTimeView = (WaitTimeView) ViewBindings.findChildViewById(view, i);
                            if (waitTimeView != null) {
                                return new FinderitemWaitTimeSectionBinding((LinearLayout) view, constraintLayout, materialTextView, materialTextView2, materialTextView3, constraintLayout2, waitTimeView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FinderitemWaitTimeSectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FinderitemWaitTimeSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.finderitem_wait_time_section, viewGroup, false);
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
