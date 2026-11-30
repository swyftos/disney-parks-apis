package com.disney.wdpro.ticketcommerce.ui.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;

/* JADX INFO: loaded from: classes28.dex */
public class DisplayAlertTitleItem implements g {
    private String text;

    public DisplayAlertTitleItem(String str) {
        this.text = str;
    }

    public String getText() {
        return this.text;
    }

    public int getViewType() {
        return RecyclerViewConstants.PARTY_MIX_MAXIMUM_ALERT_ITEM;
    }
}
