package com.disney.wdpro.myplanrevamp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.myplanrevamp.R;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyplanSetReminderLayoutBinding implements ViewBinding {
    public final LinearLayout bottomLlView;
    public final ImageView closeIv;
    public final ConstraintLayout headerLl;
    public final View optionDivider;
    public final RecyclerView recyclerView;
    public final TextView reminderTitleTv;
    private final ConstraintLayout rootView;
    public final MaterialButton setReminderBtn;
    public final View shadowView;
    public final Guideline topGuideline;

    private MyplanSetReminderLayoutBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, ImageView imageView, ConstraintLayout constraintLayout2, View view, RecyclerView recyclerView, TextView textView, MaterialButton materialButton, View view2, Guideline guideline) {
        this.rootView = constraintLayout;
        this.bottomLlView = linearLayout;
        this.closeIv = imageView;
        this.headerLl = constraintLayout2;
        this.optionDivider = view;
        this.recyclerView = recyclerView;
        this.reminderTitleTv = textView;
        this.setReminderBtn = materialButton;
        this.shadowView = view2;
        this.topGuideline = guideline;
    }

    public static MyplanSetReminderLayoutBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R.id.bottom_ll_view;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.close_iv;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.header_ll;
                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                if (constraintLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.optionDivider))) != null) {
                    i = R.id.recycler_view;
                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                    if (recyclerView != null) {
                        i = R.id.reminder_title_tv;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.set_reminder_btn;
                            MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(view, i);
                            if (materialButton != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.shadow_view))) != null) {
                                i = R.id.top_guideline;
                                Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
                                if (guideline != null) {
                                    return new MyplanSetReminderLayoutBinding((ConstraintLayout) view, linearLayout, imageView, constraintLayout, viewFindChildViewById, recyclerView, textView, materialButton, viewFindChildViewById2, guideline);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MyplanSetReminderLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MyplanSetReminderLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.myplan_set_reminder_layout, viewGroup, false);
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
