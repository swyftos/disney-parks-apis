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
public final class FragmentTicketsAndPassesEmptyBinding implements a {
    public final TextView imgGrayTickets;
    private final LinearLayout rootView;
    public final TextView txtTicketsAndPassesNotFound;

    private FragmentTicketsAndPassesEmptyBinding(LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.imgGrayTickets = textView;
        this.txtTicketsAndPassesNotFound = textView2;
    }

    public static FragmentTicketsAndPassesEmptyBinding bind(View view) {
        int i = R.id.img_gray_tickets;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.txt_tickets_and_passes_not_found;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new FragmentTicketsAndPassesEmptyBinding((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentTicketsAndPassesEmptyBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentTicketsAndPassesEmptyBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_tickets_and_passes_empty, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
