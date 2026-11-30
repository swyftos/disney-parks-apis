package com.disney.wdpro.ma.orion.cms.dynamicdata.configuration;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b4\b\u0086\b\u0018\u00002\u00020\u0001B«\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0019\u0010\u001aJ\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00107\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010#J\u0010\u00108\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010&J\u0010\u00109\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010&J\u0010\u0010:\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010&J\u0019\u0010;\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u000fHÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u0010\u0010>\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010&J\u0010\u0010?\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010@\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010A\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u001eJÐ\u0001\u0010B\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0018\b\u0002\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010CJ\u0013\u0010D\u001a\u00020\u000b2\b\u0010E\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010F\u001a\u00020\tHÖ\u0001J\t\u0010G\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b \u0010\u001eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010'\u001a\u0004\b%\u0010&R\u001a\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010'\u001a\u0004\b(\u0010&R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010'\u001a\u0004\b)\u0010&R!\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010'\u001a\u0004\b\u0015\u0010&R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010$\u001a\u0004\b0\u0010#R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010$\u001a\u0004\b1\u0010#R\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b2\u0010\u001e¨\u0006H"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/configuration/OrionRawCmsConfiguration;", "", "maxPartySelection", "", "loaderMessageThresholdInSeconds", "", "tipBoardRefreshIntervalInSeconds", "paymentContactUsPhoneNumber", "oneClickExpiryWarningAtRemainingSeconds", "", "enableGeniePlusStaticBanner", "", "enablePreArrivalPlanning", "enablePremier", "lightningLaneNavigation", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/configuration/LightningLaneNavigationRawData;", "premierRedemptionScreen", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/configuration/PremierRedemptionScreenRawData;", "tipBoardBannerBackground", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/configuration/TipBoardBannerBackgroundRawData;", "isBRCBrandingDisplayed", "geniePlusBasketItemsLimit", "oneClickGeniePlusExpiryWarningAtRemainingSeconds", "oneClickGeniePlusExpiry", "<init>", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Map;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/configuration/PremierRedemptionScreenRawData;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/configuration/TipBoardBannerBackgroundRawData;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;)V", "getMaxPartySelection", "()Ljava/lang/String;", "getLoaderMessageThresholdInSeconds", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getTipBoardRefreshIntervalInSeconds", "getPaymentContactUsPhoneNumber", "getOneClickExpiryWarningAtRemainingSeconds", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getEnableGeniePlusStaticBanner", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getEnablePreArrivalPlanning", "getEnablePremier", "getLightningLaneNavigation", "()Ljava/util/Map;", "getPremierRedemptionScreen", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/configuration/PremierRedemptionScreenRawData;", "getTipBoardBannerBackground", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/configuration/TipBoardBannerBackgroundRawData;", "getGeniePlusBasketItemsLimit", "getOneClickGeniePlusExpiryWarningAtRemainingSeconds", "getOneClickGeniePlusExpiry", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Map;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/configuration/PremierRedemptionScreenRawData;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/configuration/TipBoardBannerBackgroundRawData;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/configuration/OrionRawCmsConfiguration;", "equals", "other", "hashCode", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionRawCmsConfiguration {

    @Nullable
    private final Boolean enableGeniePlusStaticBanner;

    @SerializedName("enablePrearrivalPlanning")
    @Nullable
    private final Boolean enablePreArrivalPlanning;

    @Nullable
    private final Boolean enablePremier;

    @Nullable
    private final Integer geniePlusBasketItemsLimit;

    @Nullable
    private final Boolean isBRCBrandingDisplayed;

    @Nullable
    private final Map<String, LightningLaneNavigationRawData> lightningLaneNavigation;

    @Nullable
    private final Long loaderMessageThresholdInSeconds;

    @Nullable
    private final String maxPartySelection;

    @Nullable
    private final Integer oneClickExpiryWarningAtRemainingSeconds;

    @Nullable
    private final Long oneClickGeniePlusExpiry;

    @Nullable
    private final Integer oneClickGeniePlusExpiryWarningAtRemainingSeconds;

    @Nullable
    private final String paymentContactUsPhoneNumber;

    @Nullable
    private final PremierRedemptionScreenRawData premierRedemptionScreen;

    @SerializedName("tipboardBannerBackground")
    @Nullable
    private final TipBoardBannerBackgroundRawData tipBoardBannerBackground;

    @Nullable
    private final Long tipBoardRefreshIntervalInSeconds;

    public OrionRawCmsConfiguration(@Nullable String str, @Nullable Long l, @Nullable Long l2, @Nullable String str2, @Nullable Integer num, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Map<String, LightningLaneNavigationRawData> map, @Nullable PremierRedemptionScreenRawData premierRedemptionScreenRawData, @Nullable TipBoardBannerBackgroundRawData tipBoardBannerBackgroundRawData, @Nullable Boolean bool4, @Nullable Integer num2, @Nullable Integer num3, @Nullable Long l3) {
        this.maxPartySelection = str;
        this.loaderMessageThresholdInSeconds = l;
        this.tipBoardRefreshIntervalInSeconds = l2;
        this.paymentContactUsPhoneNumber = str2;
        this.oneClickExpiryWarningAtRemainingSeconds = num;
        this.enableGeniePlusStaticBanner = bool;
        this.enablePreArrivalPlanning = bool2;
        this.enablePremier = bool3;
        this.lightningLaneNavigation = map;
        this.premierRedemptionScreen = premierRedemptionScreenRawData;
        this.tipBoardBannerBackground = tipBoardBannerBackgroundRawData;
        this.isBRCBrandingDisplayed = bool4;
        this.geniePlusBasketItemsLimit = num2;
        this.oneClickGeniePlusExpiryWarningAtRemainingSeconds = num3;
        this.oneClickGeniePlusExpiry = l3;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMaxPartySelection() {
        return this.maxPartySelection;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final PremierRedemptionScreenRawData getPremierRedemptionScreen() {
        return this.premierRedemptionScreen;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final TipBoardBannerBackgroundRawData getTipBoardBannerBackground() {
        return this.tipBoardBannerBackground;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Boolean getIsBRCBrandingDisplayed() {
        return this.isBRCBrandingDisplayed;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Integer getGeniePlusBasketItemsLimit() {
        return this.geniePlusBasketItemsLimit;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Integer getOneClickGeniePlusExpiryWarningAtRemainingSeconds() {
        return this.oneClickGeniePlusExpiryWarningAtRemainingSeconds;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Long getOneClickGeniePlusExpiry() {
        return this.oneClickGeniePlusExpiry;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getLoaderMessageThresholdInSeconds() {
        return this.loaderMessageThresholdInSeconds;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getTipBoardRefreshIntervalInSeconds() {
        return this.tipBoardRefreshIntervalInSeconds;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPaymentContactUsPhoneNumber() {
        return this.paymentContactUsPhoneNumber;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getOneClickExpiryWarningAtRemainingSeconds() {
        return this.oneClickExpiryWarningAtRemainingSeconds;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getEnableGeniePlusStaticBanner() {
        return this.enableGeniePlusStaticBanner;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getEnablePreArrivalPlanning() {
        return this.enablePreArrivalPlanning;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getEnablePremier() {
        return this.enablePremier;
    }

    @Nullable
    public final Map<String, LightningLaneNavigationRawData> component9() {
        return this.lightningLaneNavigation;
    }

    @NotNull
    public final OrionRawCmsConfiguration copy(@Nullable String maxPartySelection, @Nullable Long loaderMessageThresholdInSeconds, @Nullable Long tipBoardRefreshIntervalInSeconds, @Nullable String paymentContactUsPhoneNumber, @Nullable Integer oneClickExpiryWarningAtRemainingSeconds, @Nullable Boolean enableGeniePlusStaticBanner, @Nullable Boolean enablePreArrivalPlanning, @Nullable Boolean enablePremier, @Nullable Map<String, LightningLaneNavigationRawData> lightningLaneNavigation, @Nullable PremierRedemptionScreenRawData premierRedemptionScreen, @Nullable TipBoardBannerBackgroundRawData tipBoardBannerBackground, @Nullable Boolean isBRCBrandingDisplayed, @Nullable Integer geniePlusBasketItemsLimit, @Nullable Integer oneClickGeniePlusExpiryWarningAtRemainingSeconds, @Nullable Long oneClickGeniePlusExpiry) {
        return new OrionRawCmsConfiguration(maxPartySelection, loaderMessageThresholdInSeconds, tipBoardRefreshIntervalInSeconds, paymentContactUsPhoneNumber, oneClickExpiryWarningAtRemainingSeconds, enableGeniePlusStaticBanner, enablePreArrivalPlanning, enablePremier, lightningLaneNavigation, premierRedemptionScreen, tipBoardBannerBackground, isBRCBrandingDisplayed, geniePlusBasketItemsLimit, oneClickGeniePlusExpiryWarningAtRemainingSeconds, oneClickGeniePlusExpiry);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionRawCmsConfiguration)) {
            return false;
        }
        OrionRawCmsConfiguration orionRawCmsConfiguration = (OrionRawCmsConfiguration) other;
        return Intrinsics.areEqual(this.maxPartySelection, orionRawCmsConfiguration.maxPartySelection) && Intrinsics.areEqual(this.loaderMessageThresholdInSeconds, orionRawCmsConfiguration.loaderMessageThresholdInSeconds) && Intrinsics.areEqual(this.tipBoardRefreshIntervalInSeconds, orionRawCmsConfiguration.tipBoardRefreshIntervalInSeconds) && Intrinsics.areEqual(this.paymentContactUsPhoneNumber, orionRawCmsConfiguration.paymentContactUsPhoneNumber) && Intrinsics.areEqual(this.oneClickExpiryWarningAtRemainingSeconds, orionRawCmsConfiguration.oneClickExpiryWarningAtRemainingSeconds) && Intrinsics.areEqual(this.enableGeniePlusStaticBanner, orionRawCmsConfiguration.enableGeniePlusStaticBanner) && Intrinsics.areEqual(this.enablePreArrivalPlanning, orionRawCmsConfiguration.enablePreArrivalPlanning) && Intrinsics.areEqual(this.enablePremier, orionRawCmsConfiguration.enablePremier) && Intrinsics.areEqual(this.lightningLaneNavigation, orionRawCmsConfiguration.lightningLaneNavigation) && Intrinsics.areEqual(this.premierRedemptionScreen, orionRawCmsConfiguration.premierRedemptionScreen) && Intrinsics.areEqual(this.tipBoardBannerBackground, orionRawCmsConfiguration.tipBoardBannerBackground) && Intrinsics.areEqual(this.isBRCBrandingDisplayed, orionRawCmsConfiguration.isBRCBrandingDisplayed) && Intrinsics.areEqual(this.geniePlusBasketItemsLimit, orionRawCmsConfiguration.geniePlusBasketItemsLimit) && Intrinsics.areEqual(this.oneClickGeniePlusExpiryWarningAtRemainingSeconds, orionRawCmsConfiguration.oneClickGeniePlusExpiryWarningAtRemainingSeconds) && Intrinsics.areEqual(this.oneClickGeniePlusExpiry, orionRawCmsConfiguration.oneClickGeniePlusExpiry);
    }

    @Nullable
    public final Boolean getEnableGeniePlusStaticBanner() {
        return this.enableGeniePlusStaticBanner;
    }

    @Nullable
    public final Boolean getEnablePreArrivalPlanning() {
        return this.enablePreArrivalPlanning;
    }

    @Nullable
    public final Boolean getEnablePremier() {
        return this.enablePremier;
    }

    @Nullable
    public final Integer getGeniePlusBasketItemsLimit() {
        return this.geniePlusBasketItemsLimit;
    }

    @Nullable
    public final Map<String, LightningLaneNavigationRawData> getLightningLaneNavigation() {
        return this.lightningLaneNavigation;
    }

    @Nullable
    public final Long getLoaderMessageThresholdInSeconds() {
        return this.loaderMessageThresholdInSeconds;
    }

    @Nullable
    public final String getMaxPartySelection() {
        return this.maxPartySelection;
    }

    @Nullable
    public final Integer getOneClickExpiryWarningAtRemainingSeconds() {
        return this.oneClickExpiryWarningAtRemainingSeconds;
    }

    @Nullable
    public final Long getOneClickGeniePlusExpiry() {
        return this.oneClickGeniePlusExpiry;
    }

    @Nullable
    public final Integer getOneClickGeniePlusExpiryWarningAtRemainingSeconds() {
        return this.oneClickGeniePlusExpiryWarningAtRemainingSeconds;
    }

    @Nullable
    public final String getPaymentContactUsPhoneNumber() {
        return this.paymentContactUsPhoneNumber;
    }

    @Nullable
    public final PremierRedemptionScreenRawData getPremierRedemptionScreen() {
        return this.premierRedemptionScreen;
    }

    @Nullable
    public final TipBoardBannerBackgroundRawData getTipBoardBannerBackground() {
        return this.tipBoardBannerBackground;
    }

    @Nullable
    public final Long getTipBoardRefreshIntervalInSeconds() {
        return this.tipBoardRefreshIntervalInSeconds;
    }

    public int hashCode() {
        String str = this.maxPartySelection;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.loaderMessageThresholdInSeconds;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.tipBoardRefreshIntervalInSeconds;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str2 = this.paymentContactUsPhoneNumber;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.oneClickExpiryWarningAtRemainingSeconds;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.enableGeniePlusStaticBanner;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.enablePreArrivalPlanning;
        int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.enablePremier;
        int iHashCode8 = (iHashCode7 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Map<String, LightningLaneNavigationRawData> map = this.lightningLaneNavigation;
        int iHashCode9 = (iHashCode8 + (map == null ? 0 : map.hashCode())) * 31;
        PremierRedemptionScreenRawData premierRedemptionScreenRawData = this.premierRedemptionScreen;
        int iHashCode10 = (iHashCode9 + (premierRedemptionScreenRawData == null ? 0 : premierRedemptionScreenRawData.hashCode())) * 31;
        TipBoardBannerBackgroundRawData tipBoardBannerBackgroundRawData = this.tipBoardBannerBackground;
        int iHashCode11 = (iHashCode10 + (tipBoardBannerBackgroundRawData == null ? 0 : tipBoardBannerBackgroundRawData.hashCode())) * 31;
        Boolean bool4 = this.isBRCBrandingDisplayed;
        int iHashCode12 = (iHashCode11 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Integer num2 = this.geniePlusBasketItemsLimit;
        int iHashCode13 = (iHashCode12 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.oneClickGeniePlusExpiryWarningAtRemainingSeconds;
        int iHashCode14 = (iHashCode13 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Long l3 = this.oneClickGeniePlusExpiry;
        return iHashCode14 + (l3 != null ? l3.hashCode() : 0);
    }

    @Nullable
    public final Boolean isBRCBrandingDisplayed() {
        return this.isBRCBrandingDisplayed;
    }

    @NotNull
    public String toString() {
        return "OrionRawCmsConfiguration(maxPartySelection=" + this.maxPartySelection + ", loaderMessageThresholdInSeconds=" + this.loaderMessageThresholdInSeconds + ", tipBoardRefreshIntervalInSeconds=" + this.tipBoardRefreshIntervalInSeconds + ", paymentContactUsPhoneNumber=" + this.paymentContactUsPhoneNumber + ", oneClickExpiryWarningAtRemainingSeconds=" + this.oneClickExpiryWarningAtRemainingSeconds + ", enableGeniePlusStaticBanner=" + this.enableGeniePlusStaticBanner + ", enablePreArrivalPlanning=" + this.enablePreArrivalPlanning + ", enablePremier=" + this.enablePremier + ", lightningLaneNavigation=" + this.lightningLaneNavigation + ", premierRedemptionScreen=" + this.premierRedemptionScreen + ", tipBoardBannerBackground=" + this.tipBoardBannerBackground + ", isBRCBrandingDisplayed=" + this.isBRCBrandingDisplayed + ", geniePlusBasketItemsLimit=" + this.geniePlusBasketItemsLimit + ", oneClickGeniePlusExpiryWarningAtRemainingSeconds=" + this.oneClickGeniePlusExpiryWarningAtRemainingSeconds + ", oneClickGeniePlusExpiry=" + this.oneClickGeniePlusExpiry + ")";
    }
}
