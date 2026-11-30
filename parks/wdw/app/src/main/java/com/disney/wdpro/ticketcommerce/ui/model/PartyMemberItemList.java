package com.disney.wdpro.ticketcommerce.ui.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class PartyMemberItemList implements g {
    private String changePartyTitle;
    private List<PartyMemberItem> partyMemberItems;
    private int viewType = RecyclerViewConstants.HUB_PARTY_MEMBER_ITEM_LIST;

    public PartyMemberItemList(List<PartyMemberItem> list, String str) {
        this.partyMemberItems = list;
        this.changePartyTitle = str;
    }

    public String getChangePartyTitle() {
        return this.changePartyTitle;
    }

    public List<PartyMemberItem> getPartyMemberItems() {
        return this.partyMemberItems;
    }

    public int getViewType() {
        return this.viewType;
    }
}
