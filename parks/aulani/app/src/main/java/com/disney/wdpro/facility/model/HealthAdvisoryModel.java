package com.disney.wdpro.facility.model;

import java.io.Serializable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class HealthAdvisoryModel implements Serializable {
    private CTA confirmCTA;
    private String confirmedId;
    private String headerTitle;
    private Boolean hideActionsIfReviewed;
    private String htmlContent;
    private CTA unConfirmCTA;
    private String unconfirmedId;

    public HealthAdvisoryModel(String str, String str2, CTA cta, CTA cta2, Boolean bool, String str3, String str4) {
        this.htmlContent = str;
        this.headerTitle = str2;
        this.confirmCTA = cta;
        this.unConfirmCTA = cta2;
        this.confirmedId = str3;
        this.unconfirmedId = str4;
        this.hideActionsIfReviewed = bool;
    }

    public String getHtmlContent() {
        return this.htmlContent;
    }

    public String getHeaderTitle() {
        return this.headerTitle;
    }

    public CTA getConfirmCTA() {
        return this.confirmCTA;
    }

    public CTA getUnConfirmCTA() {
        return this.unConfirmCTA;
    }

    public String getConfirmedId() {
        return this.confirmedId;
    }

    public String getUnconfirmedId() {
        return this.unconfirmedId;
    }

    public Boolean getHideActionsIfReviewed() {
        return this.hideActionsIfReviewed;
    }
}
