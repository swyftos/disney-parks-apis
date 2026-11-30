package com.disney.wdpro.sag.data.service.model;

import com.disney.wdpro.recommender.ui.itinerary.ItinerarySummaryParkAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010HÆ\u0003J«\u0001\u00100\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010HÆ\u0001J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u000205HÖ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u00067"}, d2 = {"Lcom/disney/wdpro/sag/data/service/model/DvicBannerContent;", "", "deepLinkUrl", "", "imageSrc", "imageAlt", "iconCode", "promoText", "disclaimerText", "linkText", "analytics", "fontName", "fontSize", "fontColor", "backgroundColor", "bannerElements", "", "Lcom/disney/wdpro/sag/data/service/model/BannerElement;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getDeepLinkUrl", "()Ljava/lang/String;", "getImageSrc", "getImageAlt", "getIconCode", "getPromoText", "getDisclaimerText", "getLinkText", "getAnalytics", "getFontName", "getFontSize", "getFontColor", "getBackgroundColor", "getBannerElements", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class DvicBannerContent {
    public static final int $stable = 8;

    @Nullable
    private final String analytics;

    @Nullable
    private final String backgroundColor;

    @Nullable
    private final List<BannerElement> bannerElements;

    @Nullable
    private final String deepLinkUrl;

    @Nullable
    private final String disclaimerText;

    @Nullable
    private final String fontColor;

    @Nullable
    private final String fontName;

    @Nullable
    private final String fontSize;

    @Nullable
    private final String iconCode;

    @Nullable
    private final String imageAlt;

    @Nullable
    private final String imageSrc;

    @Nullable
    private final String linkText;

    @Nullable
    private final String promoText;

    public DvicBannerContent(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable List<BannerElement> list) {
        this.deepLinkUrl = str;
        this.imageSrc = str2;
        this.imageAlt = str3;
        this.iconCode = str4;
        this.promoText = str5;
        this.disclaimerText = str6;
        this.linkText = str7;
        this.analytics = str8;
        this.fontName = str9;
        this.fontSize = str10;
        this.fontColor = str11;
        this.backgroundColor = str12;
        this.bannerElements = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DvicBannerContent copy$default(DvicBannerContent dvicBannerContent, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dvicBannerContent.deepLinkUrl;
        }
        return dvicBannerContent.copy(str, (i & 2) != 0 ? dvicBannerContent.imageSrc : str2, (i & 4) != 0 ? dvicBannerContent.imageAlt : str3, (i & 8) != 0 ? dvicBannerContent.iconCode : str4, (i & 16) != 0 ? dvicBannerContent.promoText : str5, (i & 32) != 0 ? dvicBannerContent.disclaimerText : str6, (i & 64) != 0 ? dvicBannerContent.linkText : str7, (i & 128) != 0 ? dvicBannerContent.analytics : str8, (i & 256) != 0 ? dvicBannerContent.fontName : str9, (i & 512) != 0 ? dvicBannerContent.fontSize : str10, (i & ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? dvicBannerContent.fontColor : str11, (i & 2048) != 0 ? dvicBannerContent.backgroundColor : str12, (i & 4096) != 0 ? dvicBannerContent.bannerElements : list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeepLinkUrl() {
        return this.deepLinkUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getFontSize() {
        return this.fontSize;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getFontColor() {
        return this.fontColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @Nullable
    public final List<BannerElement> component13() {
        return this.bannerElements;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImageSrc() {
        return this.imageSrc;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImageAlt() {
        return this.imageAlt;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIconCode() {
        return this.iconCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPromoText() {
        return this.promoText;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDisclaimerText() {
        return this.disclaimerText;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLinkText() {
        return this.linkText;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAnalytics() {
        return this.analytics;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getFontName() {
        return this.fontName;
    }

    @NotNull
    public final DvicBannerContent copy(@Nullable String deepLinkUrl, @Nullable String imageSrc, @Nullable String imageAlt, @Nullable String iconCode, @Nullable String promoText, @Nullable String disclaimerText, @Nullable String linkText, @Nullable String analytics, @Nullable String fontName, @Nullable String fontSize, @Nullable String fontColor, @Nullable String backgroundColor, @Nullable List<BannerElement> bannerElements) {
        return new DvicBannerContent(deepLinkUrl, imageSrc, imageAlt, iconCode, promoText, disclaimerText, linkText, analytics, fontName, fontSize, fontColor, backgroundColor, bannerElements);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DvicBannerContent)) {
            return false;
        }
        DvicBannerContent dvicBannerContent = (DvicBannerContent) other;
        return Intrinsics.areEqual(this.deepLinkUrl, dvicBannerContent.deepLinkUrl) && Intrinsics.areEqual(this.imageSrc, dvicBannerContent.imageSrc) && Intrinsics.areEqual(this.imageAlt, dvicBannerContent.imageAlt) && Intrinsics.areEqual(this.iconCode, dvicBannerContent.iconCode) && Intrinsics.areEqual(this.promoText, dvicBannerContent.promoText) && Intrinsics.areEqual(this.disclaimerText, dvicBannerContent.disclaimerText) && Intrinsics.areEqual(this.linkText, dvicBannerContent.linkText) && Intrinsics.areEqual(this.analytics, dvicBannerContent.analytics) && Intrinsics.areEqual(this.fontName, dvicBannerContent.fontName) && Intrinsics.areEqual(this.fontSize, dvicBannerContent.fontSize) && Intrinsics.areEqual(this.fontColor, dvicBannerContent.fontColor) && Intrinsics.areEqual(this.backgroundColor, dvicBannerContent.backgroundColor) && Intrinsics.areEqual(this.bannerElements, dvicBannerContent.bannerElements);
    }

    @Nullable
    public final String getAnalytics() {
        return this.analytics;
    }

    @Nullable
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @Nullable
    public final List<BannerElement> getBannerElements() {
        return this.bannerElements;
    }

    @Nullable
    public final String getDeepLinkUrl() {
        return this.deepLinkUrl;
    }

    @Nullable
    public final String getDisclaimerText() {
        return this.disclaimerText;
    }

    @Nullable
    public final String getFontColor() {
        return this.fontColor;
    }

    @Nullable
    public final String getFontName() {
        return this.fontName;
    }

    @Nullable
    public final String getFontSize() {
        return this.fontSize;
    }

    @Nullable
    public final String getIconCode() {
        return this.iconCode;
    }

    @Nullable
    public final String getImageAlt() {
        return this.imageAlt;
    }

    @Nullable
    public final String getImageSrc() {
        return this.imageSrc;
    }

    @Nullable
    public final String getLinkText() {
        return this.linkText;
    }

    @Nullable
    public final String getPromoText() {
        return this.promoText;
    }

    public int hashCode() {
        String str = this.deepLinkUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.imageSrc;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.imageAlt;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.iconCode;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.promoText;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.disclaimerText;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.linkText;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.analytics;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.fontName;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.fontSize;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.fontColor;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.backgroundColor;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        List<BannerElement> list = this.bannerElements;
        return iHashCode12 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DvicBannerContent(deepLinkUrl=" + this.deepLinkUrl + ", imageSrc=" + this.imageSrc + ", imageAlt=" + this.imageAlt + ", iconCode=" + this.iconCode + ", promoText=" + this.promoText + ", disclaimerText=" + this.disclaimerText + ", linkText=" + this.linkText + ", analytics=" + this.analytics + ", fontName=" + this.fontName + ", fontSize=" + this.fontSize + ", fontColor=" + this.fontColor + ", backgroundColor=" + this.backgroundColor + ", bannerElements=" + this.bannerElements + ")";
    }
}
