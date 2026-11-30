package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.support.views.HyperionButton;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiSeatingAreaCategoryItemBinding implements a {
    public final HyperionButton btnSeatingAreaCategorySelect;
    public final LinearLayout groupSeatingAreaCategory;
    private final ConstraintLayout rootView;
    public final TextView tvSeatingAreaCategoryInfo;
    public final TextView tvSeatingAreaCategoryTitle;
    public final TextView tvSeatingAreaCategoryUnavailable;

    private DineUiSeatingAreaCategoryItemBinding(ConstraintLayout constraintLayout, HyperionButton hyperionButton, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = constraintLayout;
        this.btnSeatingAreaCategorySelect = hyperionButton;
        this.groupSeatingAreaCategory = linearLayout;
        this.tvSeatingAreaCategoryInfo = textView;
        this.tvSeatingAreaCategoryTitle = textView2;
        this.tvSeatingAreaCategoryUnavailable = textView3;
    }

    public static DineUiSeatingAreaCategoryItemBinding bind(View view) {
        int i = R.id.btn_seating_area_category_select;
        HyperionButton hyperionButtonA = b.a(view, i);
        if (hyperionButtonA != null) {
            i = R.id.group_seating_area_category;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null) {
                i = R.id.tv_seating_area_category_info;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    i = R.id.tv_seating_area_category_title;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        i = R.id.tv_seating_area_category_unavailable;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null) {
                            return new DineUiSeatingAreaCategoryItemBinding((ConstraintLayout) view, hyperionButtonA, linearLayout, textView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiSeatingAreaCategoryItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiSeatingAreaCategoryItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_seating_area_category_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
