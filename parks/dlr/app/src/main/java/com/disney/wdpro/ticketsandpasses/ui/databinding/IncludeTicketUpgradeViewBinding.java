package com.disney.wdpro.ticketsandpasses.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.ticketsandpasses.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class IncludeTicketUpgradeViewBinding implements a {
    public final TextView eligibleRestrictedText;
    public final TextView linkOfferDetails;
    private final LinearLayout rootView;
    public final Button ticketUpgradeButton;
    public final TextView ticketUpgradeDescription;
    public final TextView ticketUpgradeIcon;
    public final LinearLayout ticketUpgradeTextLayout;
    public final TextView ticketUpgradeTitle;

    private IncludeTicketUpgradeViewBinding(LinearLayout linearLayout, TextView textView, TextView textView2, Button button, TextView textView3, TextView textView4, LinearLayout linearLayout2, TextView textView5) {
        this.rootView = linearLayout;
        this.eligibleRestrictedText = textView;
        this.linkOfferDetails = textView2;
        this.ticketUpgradeButton = button;
        this.ticketUpgradeDescription = textView3;
        this.ticketUpgradeIcon = textView4;
        this.ticketUpgradeTextLayout = linearLayout2;
        this.ticketUpgradeTitle = textView5;
    }

    public static IncludeTicketUpgradeViewBinding bind(View view) {
        int i = R.id.eligible_restricted_text;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.link_offer_details;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.ticket_upgrade_button;
                Button button = (Button) b.a(view, i);
                if (button != null) {
                    i = R.id.ticket_upgrade_description;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        i = R.id.ticket_upgrade_icon;
                        TextView textView4 = (TextView) b.a(view, i);
                        if (textView4 != null) {
                            i = R.id.ticket_upgrade_text_layout;
                            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                            if (linearLayout != null) {
                                i = R.id.ticket_upgrade_title;
                                TextView textView5 = (TextView) b.a(view, i);
                                if (textView5 != null) {
                                    return new IncludeTicketUpgradeViewBinding((LinearLayout) view, textView, textView2, button, textView3, textView4, linearLayout, textView5);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static IncludeTicketUpgradeViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static IncludeTicketUpgradeViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.include_ticket_upgrade_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
