package com.disney.wdpro.ticketcommerce.ui.delegates;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.ui.model.PartyMemberItem;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class PartyMemberDelegateAdapter implements com.disney.wdpro.commons.adapter.c<PartyMemberHolder, PartyMemberItem> {
    private TicketCommerceConfiguration ticketCommerceConfiguration;

    public class PartyMemberHolder extends RecyclerView.g0 {
        private TextView firstNameView;
        private TextView lastNameView;
        private ImageView partyMemberImageView;

        public PartyMemberHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_party_member, viewGroup, false));
            this.partyMemberImageView = (ImageView) ((RecyclerView.g0) this).itemView.findViewById(R.id.party_member_image_view);
            this.firstNameView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.party_member_first_name);
            this.lastNameView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.party_member_last_name);
        }
    }

    public PartyMemberDelegateAdapter(TicketCommerceConfiguration ticketCommerceConfiguration) {
        this.ticketCommerceConfiguration = ticketCommerceConfiguration;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public PartyMemberHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new PartyMemberHolder(viewGroup);
    }

    public void onBindViewHolder(PartyMemberHolder partyMemberHolder, PartyMemberItem partyMemberItem) {
        Context context = ((RecyclerView.g0) partyMemberHolder).itemView.getContext();
        partyMemberHolder.firstNameView.setText(partyMemberItem.getFirstName());
        partyMemberHolder.lastNameView.setText(partyMemberItem.isLoggedInUser() ? context.getString(R.string.ticket_sales_selection_logged_guest_name, partyMemberItem.getLastName()) : partyMemberItem.getLastName());
        if (this.ticketCommerceConfiguration.getThemePark() == DisneyThemePark.WDW) {
            com.disney.wdpro.support.util.f.a(partyMemberHolder.partyMemberImageView, partyMemberItem.getAvatarUrl(), R.drawable.default_avatar);
        } else {
            partyMemberHolder.partyMemberImageView.setBackgroundResource(R.drawable.icon_ticket_dark);
        }
    }
}
