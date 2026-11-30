package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.dine.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class LayoutDineRestaurantDetailsMealPeriodScheduleBinding implements a {
    public final TextView dineDetailMealPeriodExperience;
    public final TextView dineDetailMealPeriodPrice;
    public final TextView dineDetailMealPeriodSchedule;
    public final View dineDetailMealPeriodSeparator;
    public final TextView dineDetailMealPeriodType;
    private final LinearLayout rootView;

    private LayoutDineRestaurantDetailsMealPeriodScheduleBinding(LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, View view, TextView textView4) {
        this.rootView = linearLayout;
        this.dineDetailMealPeriodExperience = textView;
        this.dineDetailMealPeriodPrice = textView2;
        this.dineDetailMealPeriodSchedule = textView3;
        this.dineDetailMealPeriodSeparator = view;
        this.dineDetailMealPeriodType = textView4;
    }

    public static LayoutDineRestaurantDetailsMealPeriodScheduleBinding bind(View view) {
        View viewA;
        int i = R.id.dine_detail_meal_period_experience;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.dine_detail_meal_period_price;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.dine_detail_meal_period_schedule;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null && (viewA = b.a(view, (i = R.id.dine_detail_meal_period_separator))) != null) {
                    i = R.id.dine_detail_meal_period_type;
                    TextView textView4 = (TextView) b.a(view, i);
                    if (textView4 != null) {
                        return new LayoutDineRestaurantDetailsMealPeriodScheduleBinding((LinearLayout) view, textView, textView2, textView3, viewA, textView4);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static LayoutDineRestaurantDetailsMealPeriodScheduleBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutDineRestaurantDetailsMealPeriodScheduleBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_dine_restaurant_details_meal_period_schedule, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
