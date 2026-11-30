package com.disney.wdpro.apcommerce.ui.model;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class AffiliationButtonItem extends ButtonItem {
    private String affiliationId;
    private String affiliationText;

    public AffiliationButtonItem(int i, String str, String str2, String str3) {
        super(i, str);
        this.affiliationText = str2;
        this.affiliationId = str3;
    }

    public String getAffiliationId() {
        return this.affiliationId;
    }

    public String getAffiliationText() {
        return this.affiliationText;
    }
}
