package com.disney.wdpro.myplanrevamp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.myplanrevamp.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class CellMyplanNoItemLayoutBinding implements ViewBinding {
    public final LinearLayout closeParkHourLl;
    public final TextView closeParkHourTv;
    public final TextView closeParkTv;
    public final View dividerView;
    public final ConstraintLayout emptyPlanCl;
    public final Button neutralBtn;
    public final MaterialTextView noItemHintTv;
    public final ImageView noItemIv;
    public final LinearLayout noItemLl;
    public final Button positiveBtn;
    private final ConstraintLayout rootView;

    private CellMyplanNoItemLayoutBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, TextView textView, TextView textView2, View view, ConstraintLayout constraintLayout2, Button button, MaterialTextView materialTextView, ImageView imageView, LinearLayout linearLayout2, Button button2) {
        this.rootView = constraintLayout;
        this.closeParkHourLl = linearLayout;
        this.closeParkHourTv = textView;
        this.closeParkTv = textView2;
        this.dividerView = view;
        this.emptyPlanCl = constraintLayout2;
        this.neutralBtn = button;
        this.noItemHintTv = materialTextView;
        this.noItemIv = imageView;
        this.noItemLl = linearLayout2;
        this.positiveBtn = button2;
    }

    public static CellMyplanNoItemLayoutBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.close_park_hour_ll;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.close_park_hour_tv;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.close_park_tv;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.divider_view))) != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i = R.id.neutral_btn;
                    Button button = (Button) ViewBindings.findChildViewById(view, i);
                    if (button != null) {
                        i = R.id.no_item_hint_tv;
                        MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                        if (materialTextView != null) {
                            i = R.id.no_item_iv;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView != null) {
                                i = R.id.no_item_ll;
                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                if (linearLayout2 != null) {
                                    i = R.id.positive_btn;
                                    Button button2 = (Button) ViewBindings.findChildViewById(view, i);
                                    if (button2 != null) {
                                        return new CellMyplanNoItemLayoutBinding(constraintLayout, linearLayout, textView, textView2, viewFindChildViewById, constraintLayout, button, materialTextView, imageView, linearLayout2, button2);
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

    public static CellMyplanNoItemLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CellMyplanNoItemLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.cell_myplan_no_item_layout, viewGroup, false);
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
