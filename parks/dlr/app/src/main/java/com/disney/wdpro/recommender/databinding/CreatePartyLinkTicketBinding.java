package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.recommender.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class CreatePartyLinkTicketBinding implements a {
    public final TextView btnCreatePartyLinkTicket;
    public final CardView createPartyLinkTicketCardView;
    public final LinearLayout createPartyLinkTicketContainer;
    public final View createPartyLinkTicketLine;
    private final ConstraintLayout rootView;
    public final TextView txtCreatePartyLinkTicket;

    private CreatePartyLinkTicketBinding(ConstraintLayout constraintLayout, TextView textView, CardView cardView, LinearLayout linearLayout, View view, TextView textView2) {
        this.rootView = constraintLayout;
        this.btnCreatePartyLinkTicket = textView;
        this.createPartyLinkTicketCardView = cardView;
        this.createPartyLinkTicketContainer = linearLayout;
        this.createPartyLinkTicketLine = view;
        this.txtCreatePartyLinkTicket = textView2;
    }

    public static CreatePartyLinkTicketBinding bind(View view) {
        CardView cardViewA;
        View viewA;
        int i = R.id.btn_create_party_link_ticket;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null && (cardViewA = b.a(view, (i = R.id.create_party_link_ticket_card_view))) != null) {
            i = R.id.create_party_link_ticket_container;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null && (viewA = b.a(view, (i = R.id.create_party_link_ticket_line))) != null) {
                i = R.id.txt_create_party_link_ticket;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new CreatePartyLinkTicketBinding((ConstraintLayout) view, textView, cardViewA, linearLayout, viewA, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CreatePartyLinkTicketBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CreatePartyLinkTicketBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.create_party_link_ticket, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
