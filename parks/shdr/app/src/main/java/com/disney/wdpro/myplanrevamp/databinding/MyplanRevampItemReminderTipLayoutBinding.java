package com.disney.wdpro.myplanrevamp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.myplanrevamp.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyplanRevampItemReminderTipLayoutBinding implements ViewBinding {
    public final View bottomView;
    public final MaterialTextView reminderSubTipTv;
    public final ConstraintLayout reminderTipLayout;
    public final MaterialTextView reminderTipTv;
    private final ConstraintLayout rootView;
    public final View topView;

    private MyplanRevampItemReminderTipLayoutBinding(ConstraintLayout constraintLayout, View view, MaterialTextView materialTextView, ConstraintLayout constraintLayout2, MaterialTextView materialTextView2, View view2) {
        this.rootView = constraintLayout;
        this.bottomView = view;
        this.reminderSubTipTv = materialTextView;
        this.reminderTipLayout = constraintLayout2;
        this.reminderTipTv = materialTextView2;
        this.topView = view2;
    }

    public static MyplanRevampItemReminderTipLayoutBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.bottom_view;
        View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById2 != null) {
            i = R.id.reminder_sub_tip_tv;
            MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
            if (materialTextView != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i = R.id.reminder_tip_tv;
                MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                if (materialTextView2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.top_view))) != null) {
                    return new MyplanRevampItemReminderTipLayoutBinding(constraintLayout, viewFindChildViewById2, materialTextView, constraintLayout, materialTextView2, viewFindChildViewById);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MyplanRevampItemReminderTipLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MyplanRevampItemReminderTipLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.myplan_revamp_item_reminder_tip_layout, viewGroup, false);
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
