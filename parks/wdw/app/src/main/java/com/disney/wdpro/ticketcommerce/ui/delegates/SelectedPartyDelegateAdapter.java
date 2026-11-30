package com.disney.wdpro.ticketcommerce.ui.delegates;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.ui.adapters.SelectedPartyAdapter;
import com.disney.wdpro.ticketcommerce.ui.model.PartyMemberItem;
import com.disney.wdpro.ticketcommerce.ui.model.PartyMemberItemList;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class SelectedPartyDelegateAdapter implements com.disney.wdpro.commons.adapter.c<SelectedPartyViewHolder, PartyMemberItemList>, com.disney.wdpro.commons.adapter.a<SelectedPartyViewHolder, PartyMemberItemList> {
    private TicketCommerceConfiguration ticketCommerceConfiguration;

    public class SelectedPartyViewHolder extends RecyclerView.g0 {
        private SelectedPartyAdapter adapter;
        private TextView changeTicketsForPartyTitle;
        private LinearLayoutManager linearLayoutManager;
        private RecyclerView recyclerView;
        private LinearLayout selectedPartyLayout;

        public SelectedPartyViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.selected_party_layout, viewGroup, false));
            this.selectedPartyLayout = (LinearLayout) ((RecyclerView.g0) this).itemView.findViewById(R.id.selected_party_layout);
            this.adapter = new SelectedPartyAdapter(SelectedPartyDelegateAdapter.this.ticketCommerceConfiguration);
            this.changeTicketsForPartyTitle = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.change_tickets_for_party_title);
            this.recyclerView = ((RecyclerView.g0) this).itemView.findViewById(R.id.recyclerView);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(((RecyclerView.g0) this).itemView.getContext(), 0, false);
            this.linearLayoutManager = linearLayoutManager;
            this.recyclerView.setLayoutManager(linearLayoutManager);
            this.recyclerView.setAdapter(this.adapter);
        }
    }

    public SelectedPartyDelegateAdapter(TicketCommerceConfiguration ticketCommerceConfiguration) {
        this.ticketCommerceConfiguration = ticketCommerceConfiguration;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public void onBindViewHolderAccessibility(SelectedPartyViewHolder selectedPartyViewHolder, PartyMemberItemList partyMemberItemList) {
        Resources resources = ((RecyclerView.g0) selectedPartyViewHolder).itemView.getResources();
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(((RecyclerView.g0) selectedPartyViewHolder).itemView.getContext());
        dVar.f(selectedPartyViewHolder.changeTicketsForPartyTitle.getText().toString() + resources.getQuantityString(R.plurals.accessibility_party_select_guests, partyMemberItemList.getPartyMemberItems().size()));
        int i = 0;
        while (i < partyMemberItemList.getPartyMemberItems().size()) {
            PartyMemberItem partyMemberItem = partyMemberItemList.getPartyMemberItems().get(i);
            i++;
            String string = resources.getString(R.string.accessibility_party_select, Integer.valueOf(i), Integer.valueOf(partyMemberItemList.getPartyMemberItems().size()));
            dVar.f(partyMemberItem.getFirstName());
            dVar.m(partyMemberItem.getLastName());
            dVar.m(string);
        }
        selectedPartyViewHolder.selectedPartyLayout.setContentDescription(dVar.toString());
    }

    public SelectedPartyViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new SelectedPartyViewHolder(viewGroup);
    }

    public void onBindViewHolder(SelectedPartyViewHolder selectedPartyViewHolder, PartyMemberItemList partyMemberItemList) {
        selectedPartyViewHolder.adapter.removeAll();
        selectedPartyViewHolder.adapter.addChangeTicketsForPartyList(partyMemberItemList.getPartyMemberItems());
        selectedPartyViewHolder.changeTicketsForPartyTitle.setText(partyMemberItemList.getChangePartyTitle().replace("[count]", String.valueOf(partyMemberItemList.getPartyMemberItems().size())));
    }
}
