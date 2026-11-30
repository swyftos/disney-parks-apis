package com.disney.wdpro.ma.detail.cms.dynamicdata;

import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B§\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010(\u001a\u00020)H\u0016J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÉ\u0001\u0010:\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010>HÖ\u0003J\t\u0010?\u001a\u00020@HÖ\u0001J\t\u0010A\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0017R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0017R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0017¨\u0006B"}, d2 = {"Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSRedemption;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "pageAnnouncementAccessibility", "", "pageIndicatorTextColor", "background", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MABackgroundCMS;", "placeholderExperienceBackground", "placeholderExperienceAssetId", "entitlementAccessibility", "productTypeLabel", "notAvailableTextColor", "notAvailableTitle", "notAvailableMessage", "loadingTextColor", "loaderStyle", "loaderMessage", "doneButtonText", "disclaimerLabel", "rhbDefaultImgId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MABackgroundCMS;Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MABackgroundCMS;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPageAnnouncementAccessibility", "()Ljava/lang/String;", "getPageIndicatorTextColor", "getBackground", "()Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MABackgroundCMS;", "getPlaceholderExperienceBackground", "getPlaceholderExperienceAssetId", "getEntitlementAccessibility", "getProductTypeLabel", "getNotAvailableTextColor", "getNotAvailableTitle", "getNotAvailableMessage", "getLoadingTextColor", "getLoaderStyle", "getLoaderMessage", "getDoneButtonText", "getDisclaimerLabel", "getRhbDefaultImgId", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "", "hashCode", "", "toString", "ma-detail-cms_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final /* data */ class MADetailCMSRedemption implements MagicAccessDocumentValidation {

    @Nullable
    private final MABackgroundCMS background;

    @Nullable
    private final String disclaimerLabel;

    @Nullable
    private final String doneButtonText;

    @Nullable
    private final String entitlementAccessibility;

    @Nullable
    private final String loaderMessage;

    @Nullable
    private final String loaderStyle;

    @Nullable
    private final String loadingTextColor;

    @Nullable
    private final String notAvailableMessage;

    @Nullable
    private final String notAvailableTextColor;

    @Nullable
    private final String notAvailableTitle;

    @Nullable
    private final String pageAnnouncementAccessibility;

    @Nullable
    private final String pageIndicatorTextColor;

    @Nullable
    private final String placeholderExperienceAssetId;

    @Nullable
    private final MABackgroundCMS placeholderExperienceBackground;

    @Nullable
    private final String productTypeLabel;

    @Nullable
    private final String rhbDefaultImgId;

    public MADetailCMSRedemption(@Nullable String str, @Nullable String str2, @Nullable MABackgroundCMS mABackgroundCMS, @Nullable MABackgroundCMS mABackgroundCMS2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14) {
        this.pageAnnouncementAccessibility = str;
        this.pageIndicatorTextColor = str2;
        this.background = mABackgroundCMS;
        this.placeholderExperienceBackground = mABackgroundCMS2;
        this.placeholderExperienceAssetId = str3;
        this.entitlementAccessibility = str4;
        this.productTypeLabel = str5;
        this.notAvailableTextColor = str6;
        this.notAvailableTitle = str7;
        this.notAvailableMessage = str8;
        this.loadingTextColor = str9;
        this.loaderStyle = str10;
        this.loaderMessage = str11;
        this.doneButtonText = str12;
        this.disclaimerLabel = str13;
        this.rhbDefaultImgId = str14;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPageAnnouncementAccessibility() {
        return this.pageAnnouncementAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getNotAvailableMessage() {
        return this.notAvailableMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getLoadingTextColor() {
        return this.loadingTextColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getLoaderStyle() {
        return this.loaderStyle;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getLoaderMessage() {
        return this.loaderMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getDoneButtonText() {
        return this.doneButtonText;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getDisclaimerLabel() {
        return this.disclaimerLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getRhbDefaultImgId() {
        return this.rhbDefaultImgId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPageIndicatorTextColor() {
        return this.pageIndicatorTextColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MABackgroundCMS getBackground() {
        return this.background;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MABackgroundCMS getPlaceholderExperienceBackground() {
        return this.placeholderExperienceBackground;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPlaceholderExperienceAssetId() {
        return this.placeholderExperienceAssetId;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getEntitlementAccessibility() {
        return this.entitlementAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getProductTypeLabel() {
        return this.productTypeLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getNotAvailableTextColor() {
        return this.notAvailableTextColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getNotAvailableTitle() {
        return this.notAvailableTitle;
    }

    @NotNull
    public final MADetailCMSRedemption copy(@Nullable String pageAnnouncementAccessibility, @Nullable String pageIndicatorTextColor, @Nullable MABackgroundCMS background, @Nullable MABackgroundCMS placeholderExperienceBackground, @Nullable String placeholderExperienceAssetId, @Nullable String entitlementAccessibility, @Nullable String productTypeLabel, @Nullable String notAvailableTextColor, @Nullable String notAvailableTitle, @Nullable String notAvailableMessage, @Nullable String loadingTextColor, @Nullable String loaderStyle, @Nullable String loaderMessage, @Nullable String doneButtonText, @Nullable String disclaimerLabel, @Nullable String rhbDefaultImgId) {
        return new MADetailCMSRedemption(pageAnnouncementAccessibility, pageIndicatorTextColor, background, placeholderExperienceBackground, placeholderExperienceAssetId, entitlementAccessibility, productTypeLabel, notAvailableTextColor, notAvailableTitle, notAvailableMessage, loadingTextColor, loaderStyle, loaderMessage, doneButtonText, disclaimerLabel, rhbDefaultImgId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MADetailCMSRedemption)) {
            return false;
        }
        MADetailCMSRedemption mADetailCMSRedemption = (MADetailCMSRedemption) other;
        return Intrinsics.areEqual(this.pageAnnouncementAccessibility, mADetailCMSRedemption.pageAnnouncementAccessibility) && Intrinsics.areEqual(this.pageIndicatorTextColor, mADetailCMSRedemption.pageIndicatorTextColor) && Intrinsics.areEqual(this.background, mADetailCMSRedemption.background) && Intrinsics.areEqual(this.placeholderExperienceBackground, mADetailCMSRedemption.placeholderExperienceBackground) && Intrinsics.areEqual(this.placeholderExperienceAssetId, mADetailCMSRedemption.placeholderExperienceAssetId) && Intrinsics.areEqual(this.entitlementAccessibility, mADetailCMSRedemption.entitlementAccessibility) && Intrinsics.areEqual(this.productTypeLabel, mADetailCMSRedemption.productTypeLabel) && Intrinsics.areEqual(this.notAvailableTextColor, mADetailCMSRedemption.notAvailableTextColor) && Intrinsics.areEqual(this.notAvailableTitle, mADetailCMSRedemption.notAvailableTitle) && Intrinsics.areEqual(this.notAvailableMessage, mADetailCMSRedemption.notAvailableMessage) && Intrinsics.areEqual(this.loadingTextColor, mADetailCMSRedemption.loadingTextColor) && Intrinsics.areEqual(this.loaderStyle, mADetailCMSRedemption.loaderStyle) && Intrinsics.areEqual(this.loaderMessage, mADetailCMSRedemption.loaderMessage) && Intrinsics.areEqual(this.doneButtonText, mADetailCMSRedemption.doneButtonText) && Intrinsics.areEqual(this.disclaimerLabel, mADetailCMSRedemption.disclaimerLabel) && Intrinsics.areEqual(this.rhbDefaultImgId, mADetailCMSRedemption.rhbDefaultImgId);
    }

    @Nullable
    public final MABackgroundCMS getBackground() {
        return this.background;
    }

    @Nullable
    public final String getDisclaimerLabel() {
        return this.disclaimerLabel;
    }

    @Nullable
    public final String getDoneButtonText() {
        return this.doneButtonText;
    }

    @Nullable
    public final String getEntitlementAccessibility() {
        return this.entitlementAccessibility;
    }

    @Nullable
    public final String getLoaderMessage() {
        return this.loaderMessage;
    }

    @Nullable
    public final String getLoaderStyle() {
        return this.loaderStyle;
    }

    @Nullable
    public final String getLoadingTextColor() {
        return this.loadingTextColor;
    }

    @Nullable
    public final String getNotAvailableMessage() {
        return this.notAvailableMessage;
    }

    @Nullable
    public final String getNotAvailableTextColor() {
        return this.notAvailableTextColor;
    }

    @Nullable
    public final String getNotAvailableTitle() {
        return this.notAvailableTitle;
    }

    @Nullable
    public final String getPageAnnouncementAccessibility() {
        return this.pageAnnouncementAccessibility;
    }

    @Nullable
    public final String getPageIndicatorTextColor() {
        return this.pageIndicatorTextColor;
    }

    @Nullable
    public final String getPlaceholderExperienceAssetId() {
        return this.placeholderExperienceAssetId;
    }

    @Nullable
    public final MABackgroundCMS getPlaceholderExperienceBackground() {
        return this.placeholderExperienceBackground;
    }

    @Nullable
    public final String getProductTypeLabel() {
        return this.productTypeLabel;
    }

    @Nullable
    public final String getRhbDefaultImgId() {
        return this.rhbDefaultImgId;
    }

    public int hashCode() {
        String str = this.pageAnnouncementAccessibility;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pageIndicatorTextColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        MABackgroundCMS mABackgroundCMS = this.background;
        int iHashCode3 = (iHashCode2 + (mABackgroundCMS == null ? 0 : mABackgroundCMS.hashCode())) * 31;
        MABackgroundCMS mABackgroundCMS2 = this.placeholderExperienceBackground;
        int iHashCode4 = (iHashCode3 + (mABackgroundCMS2 == null ? 0 : mABackgroundCMS2.hashCode())) * 31;
        String str3 = this.placeholderExperienceAssetId;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.entitlementAccessibility;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.productTypeLabel;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.notAvailableTextColor;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.notAvailableTitle;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.notAvailableMessage;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.loadingTextColor;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.loaderStyle;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.loaderMessage;
        int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.doneButtonText;
        int iHashCode14 = (iHashCode13 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.disclaimerLabel;
        int iHashCode15 = (iHashCode14 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.rhbDefaultImgId;
        return iHashCode15 + (str14 != null ? str14.hashCode() : 0);
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        String str = this.doneButtonText;
        return (str == null || str.length() == 0) ? new MagicAccessDocumentValidation.ValidationResult.Failed("doneButtonText") : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }

    @NotNull
    public String toString() {
        return "MADetailCMSRedemption(pageAnnouncementAccessibility=" + this.pageAnnouncementAccessibility + ", pageIndicatorTextColor=" + this.pageIndicatorTextColor + ", background=" + this.background + ", placeholderExperienceBackground=" + this.placeholderExperienceBackground + ", placeholderExperienceAssetId=" + this.placeholderExperienceAssetId + ", entitlementAccessibility=" + this.entitlementAccessibility + ", productTypeLabel=" + this.productTypeLabel + ", notAvailableTextColor=" + this.notAvailableTextColor + ", notAvailableTitle=" + this.notAvailableTitle + ", notAvailableMessage=" + this.notAvailableMessage + ", loadingTextColor=" + this.loadingTextColor + ", loaderStyle=" + this.loaderStyle + ", loaderMessage=" + this.loaderMessage + ", doneButtonText=" + this.doneButtonText + ", disclaimerLabel=" + this.disclaimerLabel + ", rhbDefaultImgId=" + this.rhbDefaultImgId + ")";
    }
}
