package com.disney.wdpro.ticketcommerce.ui.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;

/* JADX INFO: loaded from: classes28.dex */
public class ImportantDetailsTitleItem implements g {
    private boolean isEnabled;
    private String text;

    public ImportantDetailsTitleItem(String str, boolean z) {
        this.text = str;
        this.isEnabled = z;
    }

    public String getText() {
        return this.text;
    }

    public int getViewType() {
        return RecyclerViewConstants.IMPORTANT_TICKET_DETAILS;
    }

    public boolean isEnabled() {
        return this.isEnabled;
    }

    public void setEnabled(boolean z) {
        this.isEnabled = z;
    }

    public void setText(String str) {
        this.text = str;
    }
}
