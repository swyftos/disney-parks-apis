package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.support.widget.CircleImageView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class TodayItemEventBinding implements ViewBinding {
    private final RelativeLayout rootView;
    public final RelativeLayout todayCommonCell;
    public final TextView todayEventTitle;
    public final TextView todayHours;
    public final CircleImageView todayImage;
    public final View todayItemSeparator;
    public final TextView todayPark;

    private TodayItemEventBinding(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, TextView textView, TextView textView2, CircleImageView circleImageView, View view, TextView textView3) {
        this.rootView = relativeLayout;
        this.todayCommonCell = relativeLayout2;
        this.todayEventTitle = textView;
        this.todayHours = textView2;
        this.todayImage = circleImageView;
        this.todayItemSeparator = view;
        this.todayPark = textView3;
    }

    public static TodayItemEventBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.today_common_cell;
        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
        if (relativeLayout != null) {
            i = R.id.today_event_title;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.today_hours;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.today_image;
                    CircleImageView circleImageView = (CircleImageView) ViewBindings.findChildViewById(view, i);
                    if (circleImageView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.today_item_separator))) != null) {
                        i = R.id.today_park;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView3 != null) {
                            return new TodayItemEventBinding((RelativeLayout) view, relativeLayout, textView, textView2, circleImageView, viewFindChildViewById, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static TodayItemEventBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static TodayItemEventBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.today_item_event, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
