package com.disney.wdpro.ticketcommerce.ui.adapters;

import androidx.collection.m1;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.ui.delegates.PartyMemberDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.model.PartyMemberItem;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class SelectedPartyAdapter extends BaseCommerceRecyclerViewAdapter {
    public SelectedPartyAdapter(TicketCommerceConfiguration ticketCommerceConfiguration) {
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters = new m1();
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters = new m1();
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.HUB_PARTY_MEMBER_ITEM, new PartyMemberDelegateAdapter(ticketCommerceConfiguration));
        initAccessibilityDelegates();
    }

    private void initAccessibilityDelegates() {
    }

    public void addChangeTicketsForPartyList(List<PartyMemberItem> list) {
        ((com.disney.wdpro.commons.adapter.e) this).items.addAll(list);
        notifyDataSetChanged();
    }

    public void removeAll() {
        ((com.disney.wdpro.commons.adapter.e) this).items.clear();
    }
}
