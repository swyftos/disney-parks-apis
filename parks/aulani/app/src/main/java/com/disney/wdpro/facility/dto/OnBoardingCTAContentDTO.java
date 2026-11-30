package com.disney.wdpro.facility.dto;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class OnBoardingCTAContentDTO {
    private String analyticsLinkId;
    private String ctaType;
    private String icon;
    private String stateID;
    private String title;
    private String titleAccessibility;
    private String url;

    public String getStateID() {
        return this.stateID;
    }

    public String getAnalyticsLinkId() {
        return this.analyticsLinkId;
    }

    public String getUrl() {
        return this.url;
    }

    public String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    public String getTitle() {
        return this.title;
    }

    public String getIcon() {
        return this.icon;
    }

    public String getCtaType() {
        return this.ctaType;
    }
}
