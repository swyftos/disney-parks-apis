package com.disney.wdpro.ticketcommerce.ui.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;

/* JADX INFO: loaded from: classes28.dex */
public class AffiliationsCTAItem implements g {
    private String affiliationCTADetail;
    private int affiliationCTAIcon;
    private String affiliationCTAResidence;

    public String getAffiliationCTADetail() {
        return this.affiliationCTADetail;
    }

    public int getAffiliationCTAIcon() {
        return this.affiliationCTAIcon;
    }

    public String getAffiliationCTAResidence() {
        return this.affiliationCTAResidence;
    }

    public int getViewType() {
        return RecyclerViewConstants.AFFILIATIONS_CTA_ITEM;
    }

    public void setAffiliationCTADetail(String str) {
        this.affiliationCTADetail = str;
    }

    public void setAffiliationCTAIcon(int i) {
        this.affiliationCTAIcon = i;
    }

    public void setAffiliationCTAResidence(String str) {
        this.affiliationCTAResidence = str;
    }
}
