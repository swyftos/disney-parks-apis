package com.disney.wdpro.ticketcommerce.util.mocks;

import com.disney.wdpro.ticketcommerce.ui.model.HeaderTitleAndDescriptionItem;

/* JADX INFO: loaded from: classes28.dex */
public final class MockHeaderTitleAndDescriptionItem {
    private MockHeaderTitleAndDescriptionItem() {
    }

    public static HeaderTitleAndDescriptionItem mockHeaderTitleAndDescriptionItem() {
        HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem = new HeaderTitleAndDescriptionItem();
        headerTitleAndDescriptionItem.setTitle("Valid Ticket Dates");
        headerTitleAndDescriptionItem.setDescription("Your tickets are valid for admission to one theme park each day on any 4 days from June 22, 2017 through June 28, 2017. Tickets do not have to be used on consecutive days.");
        return headerTitleAndDescriptionItem;
    }
}
