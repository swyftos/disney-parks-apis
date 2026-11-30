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
public final class IncludeTicketCountViewBinding implements a {
    private final LinearLayout rootView;
    public final TextView ticketsAndPassesTicketCount;

    private IncludeTicketCountViewBinding(LinearLayout linearLayout, TextView textView) {
        this.rootView = linearLayout;
        this.ticketsAndPassesTicketCount = textView;
    }

    public static IncludeTicketCountViewBinding bind(View view) {
        int i = R.id.tickets_and_passes_ticket_count;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            return new IncludeTicketCountViewBinding((LinearLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static IncludeTicketCountViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static IncludeTicketCountViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.include_ticket_count_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
