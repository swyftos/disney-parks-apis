package com.disney.wdpro.ma.detail.domain.repositories.content;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MAGradientDrawableSpec;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001GB\u008d\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\r\u0012\u0006\u0010\u0015\u001a\u00020\r\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0017\u001a\u00020\r¢\u0006\u0004\b\u0018\u0010\u0019J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0007HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\rHÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\t\u00108\u001a\u00020\rHÆ\u0003J\t\u00109\u001a\u00020\rHÆ\u0003J\t\u0010:\u001a\u00020\u0005HÆ\u0003J\t\u0010;\u001a\u00020\u0013HÆ\u0003J\t\u0010<\u001a\u00020\rHÆ\u0003J\t\u0010=\u001a\u00020\rHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010?\u001a\u00020\rHÆ\u0003J¯\u0001\u0010@\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\r2\b\b\u0002\u0010\u0015\u001a\u00020\r2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0017\u001a\u00020\rHÆ\u0001J\u0013\u0010A\u001a\u00020B2\b\u0010C\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010D\u001a\u00020EHÖ\u0001J\t\u0010F\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b'\u0010%R\u0011\u0010\u0010\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b(\u0010%R\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001dR\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0014\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b,\u0010%R\u0011\u0010\u0015\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b-\u0010%R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001bR\u0011\u0010\u0017\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b/\u0010%¨\u0006H"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/repositories/content/MARedemptionData;", "", "pageAnnouncementAccessibility", "", "pageIndicatorTextColor", "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "background", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MAGradientDrawableSpec;", "ticketBackgroundColor", "placeholderBackground", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;", "entitlementAccessibility", "productTypeLabel", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "notAvailableTextColor", "notAvailableTitle", "notAvailableMessage", "loadingTextColor", "loaderStyle", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/MARedemptionData$MALoadingStyle;", "loaderMessage", "doneButtonText", "rhbDefaultImg", "disclaimerText", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MAGradientDrawableSpec;Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;Lcom/disney/wdpro/ma/detail/domain/repositories/content/MARedemptionData$MALoadingStyle;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getPageAnnouncementAccessibility", "()Ljava/lang/String;", "getPageIndicatorTextColor", "()Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "getBackground", "()Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MAGradientDrawableSpec;", "getTicketBackgroundColor", "getPlaceholderBackground", "()Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;", "getEntitlementAccessibility", "getProductTypeLabel", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getNotAvailableTextColor", "getNotAvailableTitle", "getNotAvailableMessage", "getLoadingTextColor", "getLoaderStyle", "()Lcom/disney/wdpro/ma/detail/domain/repositories/content/MARedemptionData$MALoadingStyle;", "getLoaderMessage", "getDoneButtonText", "getRhbDefaultImg", "getDisclaimerText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "hashCode", "", "toString", "MALoadingStyle", "ma-detail-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MARedemptionData {
    private final MAGradientDrawableSpec background;
    private final TextWithAccessibility disclaimerText;
    private final TextWithAccessibility doneButtonText;
    private final String entitlementAccessibility;
    private final TextWithAccessibility loaderMessage;
    private final MALoadingStyle loaderStyle;
    private final MAColorType loadingTextColor;
    private final TextWithAccessibility notAvailableMessage;
    private final MAColorType notAvailableTextColor;
    private final TextWithAccessibility notAvailableTitle;
    private final String pageAnnouncementAccessibility;
    private final MAColorType pageIndicatorTextColor;
    private final MADrawableSpec placeholderBackground;
    private final TextWithAccessibility productTypeLabel;
    private final String rhbDefaultImg;
    private final MAColorType ticketBackgroundColor;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/repositories/content/MARedemptionData$MALoadingStyle;", "", "<init>", "(Ljava/lang/String;I)V", "CLASSIC", "GENIE", "ma-detail-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum MALoadingStyle {
        CLASSIC,
        GENIE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MALoadingStyle> getEntries() {
            return $ENTRIES;
        }
    }

    public MARedemptionData(String str, MAColorType mAColorType, MAGradientDrawableSpec mAGradientDrawableSpec, MAColorType mAColorType2, MADrawableSpec mADrawableSpec, String str2, TextWithAccessibility textWithAccessibility, MAColorType mAColorType3, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, MAColorType mAColorType4, MALoadingStyle mALoadingStyle, TextWithAccessibility textWithAccessibility4, TextWithAccessibility textWithAccessibility5, String str3, TextWithAccessibility textWithAccessibility6) {
        Intrinsics.checkNotNullParameter(str, "pageAnnouncementAccessibility");
        Intrinsics.checkNotNullParameter(mAColorType, "pageIndicatorTextColor");
        Intrinsics.checkNotNullParameter(mAGradientDrawableSpec, "background");
        Intrinsics.checkNotNullParameter(str2, "entitlementAccessibility");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "productTypeLabel");
        Intrinsics.checkNotNullParameter(mAColorType3, "notAvailableTextColor");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "notAvailableTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "notAvailableMessage");
        Intrinsics.checkNotNullParameter(mAColorType4, "loadingTextColor");
        Intrinsics.checkNotNullParameter(mALoadingStyle, "loaderStyle");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "loaderMessage");
        Intrinsics.checkNotNullParameter(textWithAccessibility5, "doneButtonText");
        Intrinsics.checkNotNullParameter(textWithAccessibility6, "disclaimerText");
        this.pageAnnouncementAccessibility = str;
        this.pageIndicatorTextColor = mAColorType;
        this.background = mAGradientDrawableSpec;
        this.ticketBackgroundColor = mAColorType2;
        this.placeholderBackground = mADrawableSpec;
        this.entitlementAccessibility = str2;
        this.productTypeLabel = textWithAccessibility;
        this.notAvailableTextColor = mAColorType3;
        this.notAvailableTitle = textWithAccessibility2;
        this.notAvailableMessage = textWithAccessibility3;
        this.loadingTextColor = mAColorType4;
        this.loaderStyle = mALoadingStyle;
        this.loaderMessage = textWithAccessibility4;
        this.doneButtonText = textWithAccessibility5;
        this.rhbDefaultImg = str3;
        this.disclaimerText = textWithAccessibility6;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPageAnnouncementAccessibility() {
        return this.pageAnnouncementAccessibility;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final TextWithAccessibility getNotAvailableMessage() {
        return this.notAvailableMessage;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final MAColorType getLoadingTextColor() {
        return this.loadingTextColor;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final MALoadingStyle getLoaderStyle() {
        return this.loaderStyle;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final TextWithAccessibility getLoaderMessage() {
        return this.loaderMessage;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final TextWithAccessibility getDoneButtonText() {
        return this.doneButtonText;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getRhbDefaultImg() {
        return this.rhbDefaultImg;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final TextWithAccessibility getDisclaimerText() {
        return this.disclaimerText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MAColorType getPageIndicatorTextColor() {
        return this.pageIndicatorTextColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MAGradientDrawableSpec getBackground() {
        return this.background;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MAColorType getTicketBackgroundColor() {
        return this.ticketBackgroundColor;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MADrawableSpec getPlaceholderBackground() {
        return this.placeholderBackground;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getEntitlementAccessibility() {
        return this.entitlementAccessibility;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TextWithAccessibility getProductTypeLabel() {
        return this.productTypeLabel;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final MAColorType getNotAvailableTextColor() {
        return this.notAvailableTextColor;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final TextWithAccessibility getNotAvailableTitle() {
        return this.notAvailableTitle;
    }

    public final MARedemptionData copy(String pageAnnouncementAccessibility, MAColorType pageIndicatorTextColor, MAGradientDrawableSpec background, MAColorType ticketBackgroundColor, MADrawableSpec placeholderBackground, String entitlementAccessibility, TextWithAccessibility productTypeLabel, MAColorType notAvailableTextColor, TextWithAccessibility notAvailableTitle, TextWithAccessibility notAvailableMessage, MAColorType loadingTextColor, MALoadingStyle loaderStyle, TextWithAccessibility loaderMessage, TextWithAccessibility doneButtonText, String rhbDefaultImg, TextWithAccessibility disclaimerText) {
        Intrinsics.checkNotNullParameter(pageAnnouncementAccessibility, "pageAnnouncementAccessibility");
        Intrinsics.checkNotNullParameter(pageIndicatorTextColor, "pageIndicatorTextColor");
        Intrinsics.checkNotNullParameter(background, "background");
        Intrinsics.checkNotNullParameter(entitlementAccessibility, "entitlementAccessibility");
        Intrinsics.checkNotNullParameter(productTypeLabel, "productTypeLabel");
        Intrinsics.checkNotNullParameter(notAvailableTextColor, "notAvailableTextColor");
        Intrinsics.checkNotNullParameter(notAvailableTitle, "notAvailableTitle");
        Intrinsics.checkNotNullParameter(notAvailableMessage, "notAvailableMessage");
        Intrinsics.checkNotNullParameter(loadingTextColor, "loadingTextColor");
        Intrinsics.checkNotNullParameter(loaderStyle, "loaderStyle");
        Intrinsics.checkNotNullParameter(loaderMessage, "loaderMessage");
        Intrinsics.checkNotNullParameter(doneButtonText, "doneButtonText");
        Intrinsics.checkNotNullParameter(disclaimerText, "disclaimerText");
        return new MARedemptionData(pageAnnouncementAccessibility, pageIndicatorTextColor, background, ticketBackgroundColor, placeholderBackground, entitlementAccessibility, productTypeLabel, notAvailableTextColor, notAvailableTitle, notAvailableMessage, loadingTextColor, loaderStyle, loaderMessage, doneButtonText, rhbDefaultImg, disclaimerText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MARedemptionData)) {
            return false;
        }
        MARedemptionData mARedemptionData = (MARedemptionData) other;
        return Intrinsics.areEqual(this.pageAnnouncementAccessibility, mARedemptionData.pageAnnouncementAccessibility) && Intrinsics.areEqual(this.pageIndicatorTextColor, mARedemptionData.pageIndicatorTextColor) && Intrinsics.areEqual(this.background, mARedemptionData.background) && Intrinsics.areEqual(this.ticketBackgroundColor, mARedemptionData.ticketBackgroundColor) && Intrinsics.areEqual(this.placeholderBackground, mARedemptionData.placeholderBackground) && Intrinsics.areEqual(this.entitlementAccessibility, mARedemptionData.entitlementAccessibility) && Intrinsics.areEqual(this.productTypeLabel, mARedemptionData.productTypeLabel) && Intrinsics.areEqual(this.notAvailableTextColor, mARedemptionData.notAvailableTextColor) && Intrinsics.areEqual(this.notAvailableTitle, mARedemptionData.notAvailableTitle) && Intrinsics.areEqual(this.notAvailableMessage, mARedemptionData.notAvailableMessage) && Intrinsics.areEqual(this.loadingTextColor, mARedemptionData.loadingTextColor) && this.loaderStyle == mARedemptionData.loaderStyle && Intrinsics.areEqual(this.loaderMessage, mARedemptionData.loaderMessage) && Intrinsics.areEqual(this.doneButtonText, mARedemptionData.doneButtonText) && Intrinsics.areEqual(this.rhbDefaultImg, mARedemptionData.rhbDefaultImg) && Intrinsics.areEqual(this.disclaimerText, mARedemptionData.disclaimerText);
    }

    public final MAGradientDrawableSpec getBackground() {
        return this.background;
    }

    public final TextWithAccessibility getDisclaimerText() {
        return this.disclaimerText;
    }

    public final TextWithAccessibility getDoneButtonText() {
        return this.doneButtonText;
    }

    public final String getEntitlementAccessibility() {
        return this.entitlementAccessibility;
    }

    public final TextWithAccessibility getLoaderMessage() {
        return this.loaderMessage;
    }

    public final MALoadingStyle getLoaderStyle() {
        return this.loaderStyle;
    }

    public final MAColorType getLoadingTextColor() {
        return this.loadingTextColor;
    }

    public final TextWithAccessibility getNotAvailableMessage() {
        return this.notAvailableMessage;
    }

    public final MAColorType getNotAvailableTextColor() {
        return this.notAvailableTextColor;
    }

    public final TextWithAccessibility getNotAvailableTitle() {
        return this.notAvailableTitle;
    }

    public final String getPageAnnouncementAccessibility() {
        return this.pageAnnouncementAccessibility;
    }

    public final MAColorType getPageIndicatorTextColor() {
        return this.pageIndicatorTextColor;
    }

    public final MADrawableSpec getPlaceholderBackground() {
        return this.placeholderBackground;
    }

    public final TextWithAccessibility getProductTypeLabel() {
        return this.productTypeLabel;
    }

    public final String getRhbDefaultImg() {
        return this.rhbDefaultImg;
    }

    public final MAColorType getTicketBackgroundColor() {
        return this.ticketBackgroundColor;
    }

    public int hashCode() {
        int iHashCode = ((((this.pageAnnouncementAccessibility.hashCode() * 31) + this.pageIndicatorTextColor.hashCode()) * 31) + this.background.hashCode()) * 31;
        MAColorType mAColorType = this.ticketBackgroundColor;
        int iHashCode2 = (iHashCode + (mAColorType == null ? 0 : mAColorType.hashCode())) * 31;
        MADrawableSpec mADrawableSpec = this.placeholderBackground;
        int iHashCode3 = (((((((((((((((((((iHashCode2 + (mADrawableSpec == null ? 0 : mADrawableSpec.hashCode())) * 31) + this.entitlementAccessibility.hashCode()) * 31) + this.productTypeLabel.hashCode()) * 31) + this.notAvailableTextColor.hashCode()) * 31) + this.notAvailableTitle.hashCode()) * 31) + this.notAvailableMessage.hashCode()) * 31) + this.loadingTextColor.hashCode()) * 31) + this.loaderStyle.hashCode()) * 31) + this.loaderMessage.hashCode()) * 31) + this.doneButtonText.hashCode()) * 31;
        String str = this.rhbDefaultImg;
        return ((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31) + this.disclaimerText.hashCode();
    }

    public String toString() {
        return "MARedemptionData(pageAnnouncementAccessibility=" + this.pageAnnouncementAccessibility + ", pageIndicatorTextColor=" + this.pageIndicatorTextColor + ", background=" + this.background + ", ticketBackgroundColor=" + this.ticketBackgroundColor + ", placeholderBackground=" + this.placeholderBackground + ", entitlementAccessibility=" + this.entitlementAccessibility + ", productTypeLabel=" + this.productTypeLabel + ", notAvailableTextColor=" + this.notAvailableTextColor + ", notAvailableTitle=" + this.notAvailableTitle + ", notAvailableMessage=" + this.notAvailableMessage + ", loadingTextColor=" + this.loadingTextColor + ", loaderStyle=" + this.loaderStyle + ", loaderMessage=" + this.loaderMessage + ", doneButtonText=" + this.doneButtonText + ", rhbDefaultImg=" + this.rhbDefaultImg + ", disclaimerText=" + this.disclaimerText + ")";
    }
}
