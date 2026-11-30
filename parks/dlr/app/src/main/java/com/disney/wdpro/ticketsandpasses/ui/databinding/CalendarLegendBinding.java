package com.disney.wdpro.ticketsandpasses.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.ticketsandpasses.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class CalendarLegendBinding implements a {
    public final TextView legendHeaderTextView;
    public final FrameLayout legendIcon;
    public final TextView legendNameTextView;
    private final RelativeLayout rootView;

    private CalendarLegendBinding(RelativeLayout relativeLayout, TextView textView, FrameLayout frameLayout, TextView textView2) {
        this.rootView = relativeLayout;
        this.legendHeaderTextView = textView;
        this.legendIcon = frameLayout;
        this.legendNameTextView = textView2;
    }

    public static CalendarLegendBinding bind(View view) {
        int i = R.id.legend_header_text_view;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.legend_icon;
            FrameLayout frameLayout = (FrameLayout) b.a(view, i);
            if (frameLayout != null) {
                i = R.id.legend_name_text_view;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new CalendarLegendBinding((RelativeLayout) view, textView, frameLayout, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CalendarLegendBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CalendarLegendBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.calendar_legend, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
