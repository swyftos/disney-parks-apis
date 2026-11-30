package com.disney.wdpro.ticketsandpasses.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.ticketsandpasses.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class FragmentTicketsAndPassesReassignEntitlementBinding implements a {
    public final FrameLayout assignTicketFragment;
    private final LinearLayout rootView;
    public final TextView txtReassignTicketCopy;

    private FragmentTicketsAndPassesReassignEntitlementBinding(LinearLayout linearLayout, FrameLayout frameLayout, TextView textView) {
        this.rootView = linearLayout;
        this.assignTicketFragment = frameLayout;
        this.txtReassignTicketCopy = textView;
    }

    public static FragmentTicketsAndPassesReassignEntitlementBinding bind(View view) {
        int i = R.id.assign_ticket_fragment;
        FrameLayout frameLayout = (FrameLayout) b.a(view, i);
        if (frameLayout != null) {
            i = R.id.txt_reassign_ticket_copy;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new FragmentTicketsAndPassesReassignEntitlementBinding((LinearLayout) view, frameLayout, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentTicketsAndPassesReassignEntitlementBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentTicketsAndPassesReassignEntitlementBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_tickets_and_passes_reassign_entitlement, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
