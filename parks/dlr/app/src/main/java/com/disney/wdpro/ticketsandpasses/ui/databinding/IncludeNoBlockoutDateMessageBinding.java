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
public final class IncludeNoBlockoutDateMessageBinding implements a {
    private final LinearLayout rootView;
    public final TextView ticketsAndPassesRubikCalendarImg;
    public final TextView txtRubikNoBlockOutDates;

    private IncludeNoBlockoutDateMessageBinding(LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.ticketsAndPassesRubikCalendarImg = textView;
        this.txtRubikNoBlockOutDates = textView2;
    }

    public static IncludeNoBlockoutDateMessageBinding bind(View view) {
        int i = R.id.tickets_and_passes_rubik_calendar_img;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.txt_rubik_no_block_out_dates;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new IncludeNoBlockoutDateMessageBinding((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static IncludeNoBlockoutDateMessageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static IncludeNoBlockoutDateMessageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.include_no_blockout_date_message, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
