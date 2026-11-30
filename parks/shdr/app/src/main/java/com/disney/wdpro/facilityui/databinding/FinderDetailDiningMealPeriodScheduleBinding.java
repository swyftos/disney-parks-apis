package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FinderDetailDiningMealPeriodScheduleBinding implements ViewBinding {
    public final TextView finderDetailMealPeriodName;
    public final TextView finderDetailMealPeriodPrice;
    public final TextView finderDetailMealPeriodSchedule;
    public final View finderDetailMealPeriodSeparator;
    public final TextView finderDetailMealPeriodType;
    private final LinearLayout rootView;

    private FinderDetailDiningMealPeriodScheduleBinding(LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, View view, TextView textView4) {
        this.rootView = linearLayout;
        this.finderDetailMealPeriodName = textView;
        this.finderDetailMealPeriodPrice = textView2;
        this.finderDetailMealPeriodSchedule = textView3;
        this.finderDetailMealPeriodSeparator = view;
        this.finderDetailMealPeriodType = textView4;
    }

    public static FinderDetailDiningMealPeriodScheduleBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.finder_detail_meal_period_name;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.finder_detail_meal_period_price;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                i = R.id.finder_detail_meal_period_schedule;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView3 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.finder_detail_meal_period_separator))) != null) {
                    i = R.id.finder_detail_meal_period_type;
                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView4 != null) {
                        return new FinderDetailDiningMealPeriodScheduleBinding((LinearLayout) view, textView, textView2, textView3, viewFindChildViewById, textView4);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FinderDetailDiningMealPeriodScheduleBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FinderDetailDiningMealPeriodScheduleBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.finder_detail_dining_meal_period_schedule, viewGroup, false);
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
