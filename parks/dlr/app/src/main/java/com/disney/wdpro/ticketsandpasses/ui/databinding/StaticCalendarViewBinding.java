package com.disney.wdpro.ticketsandpasses.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.ticketsandpasses.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class StaticCalendarViewBinding implements a {
    public final TextView buttonBlockoutCalendar;
    private final LinearLayout rootView;
    public final TextView txtStaticCalendarDescription;

    private StaticCalendarViewBinding(LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.buttonBlockoutCalendar = textView;
        this.txtStaticCalendarDescription = textView2;
    }

    public static StaticCalendarViewBinding bind(View view) {
        int i = R.id.button_blockout_calendar;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.txt_static_calendar_description;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new StaticCalendarViewBinding((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static StaticCalendarViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static StaticCalendarViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.static_calendar_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
