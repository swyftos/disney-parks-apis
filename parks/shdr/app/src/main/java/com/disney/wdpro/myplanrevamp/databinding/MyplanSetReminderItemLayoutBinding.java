package com.disney.wdpro.myplanrevamp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.support.views.RoundedCornerImageView;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyplanSetReminderItemLayoutBinding implements ViewBinding {
    public final View bottomDividerView;
    public final TextView defaultPreviewTv;
    public final LinearLayout facilityLl;
    public final View lastDividerView;
    public final RoundedCornerImageView previewIv;
    public final RecyclerView reminderRv;
    public final MaterialTextView reminderTipTv;
    private final ConstraintLayout rootView;
    public final MaterialTextView showTimeTv;
    public final MaterialTextView titleTv;

    private MyplanSetReminderItemLayoutBinding(ConstraintLayout constraintLayout, View view, TextView textView, LinearLayout linearLayout, View view2, RoundedCornerImageView roundedCornerImageView, RecyclerView recyclerView, MaterialTextView materialTextView, MaterialTextView materialTextView2, MaterialTextView materialTextView3) {
        this.rootView = constraintLayout;
        this.bottomDividerView = view;
        this.defaultPreviewTv = textView;
        this.facilityLl = linearLayout;
        this.lastDividerView = view2;
        this.previewIv = roundedCornerImageView;
        this.reminderRv = recyclerView;
        this.reminderTipTv = materialTextView;
        this.showTimeTv = materialTextView2;
        this.titleTv = materialTextView3;
    }

    public static MyplanSetReminderItemLayoutBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.bottom_divider_view;
        View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById2 != null) {
            i = R.id.default_preview_tv;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.facility_ll;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.last_divider_view))) != null) {
                    i = R.id.preview_iv;
                    RoundedCornerImageView roundedCornerImageView = (RoundedCornerImageView) ViewBindings.findChildViewById(view, i);
                    if (roundedCornerImageView != null) {
                        i = R.id.reminder_rv;
                        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                        if (recyclerView != null) {
                            i = R.id.reminder_tip_tv;
                            MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                            if (materialTextView != null) {
                                i = R.id.show_time_tv;
                                MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                if (materialTextView2 != null) {
                                    i = R.id.title_tv;
                                    MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                    if (materialTextView3 != null) {
                                        return new MyplanSetReminderItemLayoutBinding((ConstraintLayout) view, viewFindChildViewById2, textView, linearLayout, viewFindChildViewById, roundedCornerImageView, recyclerView, materialTextView, materialTextView2, materialTextView3);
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

    public static MyplanSetReminderItemLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MyplanSetReminderItemLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.myplan_set_reminder_item_layout, viewGroup, false);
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
