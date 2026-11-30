package com.disney.wdpro.myplanrevamp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u008d\u0001\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u00061"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/UpsellInfo;", "Ljava/io/Serializable;", "image", "", "fontTheme", "title", "description", "priceLabel", "priceCurrency", "price", "buttonName", "buttonStyle", "buttonIcon", "ctaLink", "Lcom/disney/wdpro/myplanrevamp/model/CtaLink;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/myplanrevamp/model/CtaLink;)V", "getImage", "()Ljava/lang/String;", "getFontTheme", "getTitle", "getDescription", "getPriceLabel", "getPriceCurrency", "getPrice", "getButtonName", "getButtonStyle", "getButtonIcon", "getCtaLink", "()Lcom/disney/wdpro/myplanrevamp/model/CtaLink;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UpsellInfo implements Serializable {
    private final String buttonIcon;
    private final String buttonName;
    private final String buttonStyle;
    private final CtaLink ctaLink;
    private final String description;
    private final String fontTheme;
    private final String image;
    private final String price;
    private final String priceCurrency;
    private final String priceLabel;
    private final String title;

    public UpsellInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    public UpsellInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, CtaLink ctaLink) {
        this.image = str;
        this.fontTheme = str2;
        this.title = str3;
        this.description = str4;
        this.priceLabel = str5;
        this.priceCurrency = str6;
        this.price = str7;
        this.buttonName = str8;
        this.buttonStyle = str9;
        this.buttonIcon = str10;
        this.ctaLink = ctaLink;
    }

    public /* synthetic */ UpsellInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, CtaLink ctaLink, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? "" : str7, (i & 128) != 0 ? "" : str8, (i & 256) != 0 ? "" : str9, (i & 512) != 0 ? "" : str10, (i & 1024) != 0 ? null : ctaLink);
    }

    public static /* synthetic */ UpsellInfo copy$default(UpsellInfo upsellInfo, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, CtaLink ctaLink, int i, Object obj) {
        if ((i & 1) != 0) {
            str = upsellInfo.image;
        }
        if ((i & 2) != 0) {
            str2 = upsellInfo.fontTheme;
        }
        if ((i & 4) != 0) {
            str3 = upsellInfo.title;
        }
        if ((i & 8) != 0) {
            str4 = upsellInfo.description;
        }
        if ((i & 16) != 0) {
            str5 = upsellInfo.priceLabel;
        }
        if ((i & 32) != 0) {
            str6 = upsellInfo.priceCurrency;
        }
        if ((i & 64) != 0) {
            str7 = upsellInfo.price;
        }
        if ((i & 128) != 0) {
            str8 = upsellInfo.buttonName;
        }
        if ((i & 256) != 0) {
            str9 = upsellInfo.buttonStyle;
        }
        if ((i & 512) != 0) {
            str10 = upsellInfo.buttonIcon;
        }
        if ((i & 1024) != 0) {
            ctaLink = upsellInfo.ctaLink;
        }
        String str11 = str10;
        CtaLink ctaLink2 = ctaLink;
        String str12 = str8;
        String str13 = str9;
        String str14 = str6;
        String str15 = str7;
        String str16 = str5;
        String str17 = str3;
        return upsellInfo.copy(str, str2, str17, str4, str16, str14, str15, str12, str13, str11, ctaLink2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getButtonIcon() {
        return this.buttonIcon;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final CtaLink getCtaLink() {
        return this.ctaLink;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFontTheme() {
        return this.fontTheme;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPriceLabel() {
        return this.priceLabel;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPriceCurrency() {
        return this.priceCurrency;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPrice() {
        return this.price;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getButtonName() {
        return this.buttonName;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getButtonStyle() {
        return this.buttonStyle;
    }

    public final UpsellInfo copy(String image, String fontTheme, String title, String description, String priceLabel, String priceCurrency, String price, String buttonName, String buttonStyle, String buttonIcon, CtaLink ctaLink) {
        return new UpsellInfo(image, fontTheme, title, description, priceLabel, priceCurrency, price, buttonName, buttonStyle, buttonIcon, ctaLink);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpsellInfo)) {
            return false;
        }
        UpsellInfo upsellInfo = (UpsellInfo) other;
        return Intrinsics.areEqual(this.image, upsellInfo.image) && Intrinsics.areEqual(this.fontTheme, upsellInfo.fontTheme) && Intrinsics.areEqual(this.title, upsellInfo.title) && Intrinsics.areEqual(this.description, upsellInfo.description) && Intrinsics.areEqual(this.priceLabel, upsellInfo.priceLabel) && Intrinsics.areEqual(this.priceCurrency, upsellInfo.priceCurrency) && Intrinsics.areEqual(this.price, upsellInfo.price) && Intrinsics.areEqual(this.buttonName, upsellInfo.buttonName) && Intrinsics.areEqual(this.buttonStyle, upsellInfo.buttonStyle) && Intrinsics.areEqual(this.buttonIcon, upsellInfo.buttonIcon) && Intrinsics.areEqual(this.ctaLink, upsellInfo.ctaLink);
    }

    public final String getButtonIcon() {
        return this.buttonIcon;
    }

    public final String getButtonName() {
        return this.buttonName;
    }

    public final String getButtonStyle() {
        return this.buttonStyle;
    }

    public final CtaLink getCtaLink() {
        return this.ctaLink;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getFontTheme() {
        return this.fontTheme;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getPrice() {
        return this.price;
    }

    public final String getPriceCurrency() {
        return this.priceCurrency;
    }

    public final String getPriceLabel() {
        return this.priceLabel;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.image;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.fontTheme;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.title;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.description;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.priceLabel;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.priceCurrency;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.price;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.buttonName;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.buttonStyle;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.buttonIcon;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        CtaLink ctaLink = this.ctaLink;
        return iHashCode10 + (ctaLink != null ? ctaLink.hashCode() : 0);
    }

    public String toString() {
        return "UpsellInfo(image=" + this.image + ", fontTheme=" + this.fontTheme + ", title=" + this.title + ", description=" + this.description + ", priceLabel=" + this.priceLabel + ", priceCurrency=" + this.priceCurrency + ", price=" + this.price + ", buttonName=" + this.buttonName + ", buttonStyle=" + this.buttonStyle + ", buttonIcon=" + this.buttonIcon + ", ctaLink=" + this.ctaLink + ")";
    }
}
