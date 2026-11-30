package com.disney.wdpro.facility.model;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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

    @Nullable
    public String getMinAppVersion() {
        return this.minAppVersion;
    }

    @Nullable
    public String getImageUrl() {
        return this.imageUrl;
    }

    @Nullable
    public String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    public String getTitle() {
        return this.title;
    }

    @Nullable
    public String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public CardCTA getCardCTA() {
        return this.cardCTA;
    }

    @Nullable
    public CardCTA getPrimaryCTA() {
        return this.primaryCTA;
    }

    @Nullable
    public CardCTA getSecondaryCTA() {
        return this.secondaryCTA;
    }
}
