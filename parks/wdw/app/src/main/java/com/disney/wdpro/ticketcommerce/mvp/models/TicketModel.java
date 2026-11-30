package com.disney.wdpro.ticketcommerce.mvp.models;

import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class TicketModel {
    private List<AffiliationProductRelationship> affiliationProductRelationshipList;
    private boolean contentMissing;

    public TicketModel(boolean z, List<AffiliationProductRelationship> list) {
        this.contentMissing = z;
        this.affiliationProductRelationshipList = list;
    }

    public List<AffiliationProductRelationship> getAffiliationProductRelationshipList() {
        return this.affiliationProductRelationshipList;
    }

    public boolean isContentMissing() {
        return this.contentMissing;
    }
}
