package com.disney.wdpro.facility.model;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class FeaturedHappeningItem {
    public static final String CARD_CTA = "cardcta";
    public static final String PRIMARY_CTA = "primarycta";
    public static final String SECONDARY_CTA = "secondarycta";
    private CardCTA cardCTA;
    private String facilityId;
    private String imageUrl;
    private String minAppVersion;
    private CardCTA primaryCTA;
    private CardCTA secondaryCTA;
    private String subtitle;
    private String title;

    public FeaturedHappeningItem(String str, String str2, String str3, String str4, CardCTA cardCTA, CardCTA cardCTA2, CardCTA cardCTA3, String str5) {
        this.minAppVersion = str;
        this.facilityId = str2;
        this.title = str3;
        this.subtitle = str4;
        this.cardCTA = cardCTA;
        this.primaryCTA = cardCTA2;
        this.secondaryCTA = cardCTA3;
        this.imageUrl = str5;
    }

    public CardCTA getCardCTA() {
        return this.cardCTA;
    }

    public String getFacilityId() {
        return this.facilityId;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public String getMinAppVersion() {
        return this.minAppVersion;
    }

    public CardCTA getPrimaryCTA() {
        return this.primaryCTA;
    }

    public CardCTA getSecondaryCTA() {
        return this.secondaryCTA;
    }

    public String getSubtitle() {
        return this.subtitle;
    }

    public String getTitle() {
        return this.title;
    }
}
