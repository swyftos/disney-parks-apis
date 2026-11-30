package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.dine.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiSeatingAreaChartItemBinding implements a {
    public final AppCompatImageView imgChart;
    public final AppCompatImageView imgWheelChair;
    private final ConstraintLayout rootView;
    public final TextView tvDescription;

    private DineUiSeatingAreaChartItemBinding(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, TextView textView) {
        this.rootView = constraintLayout;
        this.imgChart = appCompatImageView;
        this.imgWheelChair = appCompatImageView2;
        this.tvDescription = textView;
    }

    public static DineUiSeatingAreaChartItemBinding bind(View view) {
        AppCompatImageView appCompatImageViewA;
        int i = R.id.img_chart;
        AppCompatImageView appCompatImageViewA2 = b.a(view, i);
        if (appCompatImageViewA2 != null && (appCompatImageViewA = b.a(view, (i = R.id.img_wheel_chair))) != null) {
            i = R.id.tv_description;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new DineUiSeatingAreaChartItemBinding((ConstraintLayout) view, appCompatImageViewA2, appCompatImageViewA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiSeatingAreaChartItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiSeatingAreaChartItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_seating_area_chart_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
