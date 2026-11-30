package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.views.TodayPlanTagView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class CellFinderMapCardBinding implements ViewBinding {
    public final LinearLayout couponTag;
    public final LinearLayout dpaTag;
    public final TodayPlanTagView planTagView;
    private final LinearLayout rootView;
    public final LinearLayout showTimeLayout;
    public final TextView txtLocation;
    public final TextView txtStatus;
    public final TextView txtTitle;

    private CellFinderMapCardBinding(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, TodayPlanTagView todayPlanTagView, LinearLayout linearLayout4, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = linearLayout;
        this.couponTag = linearLayout2;
        this.dpaTag = linearLayout3;
        this.planTagView = todayPlanTagView;
        this.showTimeLayout = linearLayout4;
        this.txtLocation = textView;
        this.txtStatus = textView2;
        this.txtTitle = textView3;
    }

    public static CellFinderMapCardBinding bind(View view) {
        int i = R.id.coupon_tag;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.dpa_tag;
            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout2 != null) {
                i = R.id.plan_tag_view;
                TodayPlanTagView todayPlanTagView = (TodayPlanTagView) ViewBindings.findChildViewById(view, i);
                if (todayPlanTagView != null) {
                    i = R.id.show_time_layout;
                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout3 != null) {
                        i = R.id.txt_location;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.txt_status;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null) {
                                i = R.id.txt_title;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView3 != null) {
                                    return new CellFinderMapCardBinding((LinearLayout) view, linearLayout, linearLayout2, todayPlanTagView, linearLayout3, textView, textView2, textView3);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CellFinderMapCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CellFinderMapCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.cell_finder_map_card, viewGroup, false);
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
