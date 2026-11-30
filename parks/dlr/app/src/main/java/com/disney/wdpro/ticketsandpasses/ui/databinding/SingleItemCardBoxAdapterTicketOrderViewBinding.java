package com.disney.wdpro.ticketsandpasses.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.disney.wdpro.ticketsandpasses.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class SingleItemCardBoxAdapterTicketOrderViewBinding implements a {
    public final CardView cardView;
    public final TextView confirmationNumber;
    public final LinearLayout layoutTicketHeader;
    public final TextView ownerName;
    public final TextView partyMix;
    private final LinearLayout rootView;
    public final TextView separator;
    public final TextView ticketDate;
    public final TextView ticketOrderReminder;

    private SingleItemCardBoxAdapterTicketOrderViewBinding(LinearLayout linearLayout, CardView cardView, TextView textView, LinearLayout linearLayout2, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        this.rootView = linearLayout;
        this.cardView = cardView;
        this.confirmationNumber = textView;
        this.layoutTicketHeader = linearLayout2;
        this.ownerName = textView2;
        this.partyMix = textView3;
        this.separator = textView4;
        this.ticketDate = textView5;
        this.ticketOrderReminder = textView6;
    }

    public static SingleItemCardBoxAdapterTicketOrderViewBinding bind(View view) {
        int i = R.id.card_view;
        CardView cardViewA = b.a(view, i);
        if (cardViewA != null) {
            i = R.id.confirmation_number;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.layout_ticket_header;
                LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                if (linearLayout != null) {
                    i = R.id.owner_name;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        i = R.id.party_mix;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null) {
                            i = R.id.separator;
                            TextView textView4 = (TextView) b.a(view, i);
                            if (textView4 != null) {
                                i = R.id.ticket_date;
                                TextView textView5 = (TextView) b.a(view, i);
                                if (textView5 != null) {
                                    i = R.id.ticket_order_reminder;
                                    TextView textView6 = (TextView) b.a(view, i);
                                    if (textView6 != null) {
                                        return new SingleItemCardBoxAdapterTicketOrderViewBinding((LinearLayout) view, cardViewA, textView, linearLayout, textView2, textView3, textView4, textView5, textView6);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static SingleItemCardBoxAdapterTicketOrderViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SingleItemCardBoxAdapterTicketOrderViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.single_item_card_box_adapter_ticket_order_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
