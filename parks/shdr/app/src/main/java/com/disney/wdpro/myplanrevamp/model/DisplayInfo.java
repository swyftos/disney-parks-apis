package com.disney.wdpro.myplanrevamp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b'\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u009e\u0001\u0010-\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010.J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u000102HÖ\u0003J\t\u00103\u001a\u00020\bHÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0013¨\u00065"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/DisplayInfo;", "Ljava/io/Serializable;", "cardTitle", "", "cardHeaderTitle", "availableTimeCardHeaderText", "cardHeaderFontColor", "entitlementQuantity", "", "subtitle", UIProperty.backgroundImage, "productIcon", "availableGuestIcon", "description", "descriptionFontColor", "entitlementQuantityText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCardTitle", "()Ljava/lang/String;", "getCardHeaderTitle", "getAvailableTimeCardHeaderText", "getCardHeaderFontColor", "getEntitlementQuantity", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSubtitle", "getBackgroundImage", "getProductIcon", "getAvailableGuestIcon", "getDescription", "getDescriptionFontColor", "getEntitlementQuantityText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", UIProperty.action_type_copy, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/myplanrevamp/model/DisplayInfo;", "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DisplayInfo implements Serializable {
    private final String availableGuestIcon;
    private final String availableTimeCardHeaderText;
    private final String backgroundImage;
    private final String cardHeaderFontColor;
    private final String cardHeaderTitle;
    private final String cardTitle;
    private final String description;
    private final String descriptionFontColor;
    private final Integer entitlementQuantity;
    private final String entitlementQuantityText;
    private final String productIcon;
    private final String subtitle;

    public DisplayInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    public DisplayInfo(String str, String str2, String str3, String str4, Integer num, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.cardTitle = str;
        this.cardHeaderTitle = str2;
        this.availableTimeCardHeaderText = str3;
        this.cardHeaderFontColor = str4;
        this.entitlementQuantity = num;
        this.subtitle = str5;
        this.backgroundImage = str6;
        this.productIcon = str7;
        this.availableGuestIcon = str8;
        this.description = str9;
        this.descriptionFontColor = str10;
        this.entitlementQuantityText = str11;
    }

    public /* synthetic */ DisplayInfo(String str, String str2, String str3, String str4, Integer num, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? 0 : num, (i & 32) != 0 ? "" : str5, (i & 64) != 0 ? "" : str6, (i & 128) != 0 ? "" : str7, (i & 256) != 0 ? "" : str8, (i & 512) != 0 ? "" : str9, (i & 1024) != 0 ? "" : str10, (i & 2048) != 0 ? "" : str11);
    }

    public static /* synthetic */ DisplayInfo copy$default(DisplayInfo displayInfo, String str, String str2, String str3, String str4, Integer num, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i, Object obj) {
        if ((i & 1) != 0) {
            str = displayInfo.cardTitle;
        }
        if ((i & 2) != 0) {
            str2 = displayInfo.cardHeaderTitle;
        }
        if ((i & 4) != 0) {
            str3 = displayInfo.availableTimeCardHeaderText;
        }
        if ((i & 8) != 0) {
            str4 = displayInfo.cardHeaderFontColor;
        }
        if ((i & 16) != 0) {
            num = displayInfo.entitlementQuantity;
        }
        if ((i & 32) != 0) {
            str5 = displayInfo.subtitle;
        }
        if ((i & 64) != 0) {
            str6 = displayInfo.backgroundImage;
        }
        if ((i & 128) != 0) {
            str7 = displayInfo.productIcon;
        }
        if ((i & 256) != 0) {
            str8 = displayInfo.availableGuestIcon;
        }
        if ((i & 512) != 0) {
            str9 = displayInfo.description;
        }
        if ((i & 1024) != 0) {
            str10 = displayInfo.descriptionFontColor;
        }
        if ((i & 2048) != 0) {
            str11 = displayInfo.entitlementQuantityText;
        }
        String str12 = str10;
        String str13 = str11;
        String str14 = str8;
        String str15 = str9;
        String str16 = str6;
        String str17 = str7;
        Integer num2 = num;
        String str18 = str5;
        return displayInfo.copy(str, str2, str3, str4, num2, str18, str16, str17, str14, str15, str12, str13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCardTitle() {
        return this.cardTitle;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getDescriptionFontColor() {
        return this.descriptionFontColor;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getEntitlementQuantityText() {
        return this.entitlementQuantityText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCardHeaderTitle() {
        return this.cardHeaderTitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAvailableTimeCardHeaderText() {
        return this.availableTimeCardHeaderText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCardHeaderFontColor() {
        return this.cardHeaderFontColor;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getEntitlementQuantity() {
        return this.entitlementQuantity;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getProductIcon() {
        return this.productIcon;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getAvailableGuestIcon() {
        return this.availableGuestIcon;
    }

    public final DisplayInfo copy(String cardTitle, String cardHeaderTitle, String availableTimeCardHeaderText, String cardHeaderFontColor, Integer entitlementQuantity, String subtitle, String backgroundImage, String productIcon, String availableGuestIcon, String description, String descriptionFontColor, String entitlementQuantityText) {
        return new DisplayInfo(cardTitle, cardHeaderTitle, availableTimeCardHeaderText, cardHeaderFontColor, entitlementQuantity, subtitle, backgroundImage, productIcon, availableGuestIcon, description, descriptionFontColor, entitlementQuantityText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisplayInfo)) {
            return false;
        }
        DisplayInfo displayInfo = (DisplayInfo) other;
        return Intrinsics.areEqual(this.cardTitle, displayInfo.cardTitle) && Intrinsics.areEqual(this.cardHeaderTitle, displayInfo.cardHeaderTitle) && Intrinsics.areEqual(this.availableTimeCardHeaderText, displayInfo.availableTimeCardHeaderText) && Intrinsics.areEqual(this.cardHeaderFontColor, displayInfo.cardHeaderFontColor) && Intrinsics.areEqual(this.entitlementQuantity, displayInfo.entitlementQuantity) && Intrinsics.areEqual(this.subtitle, displayInfo.subtitle) && Intrinsics.areEqual(this.backgroundImage, displayInfo.backgroundImage) && Intrinsics.areEqual(this.productIcon, displayInfo.productIcon) && Intrinsics.areEqual(this.availableGuestIcon, displayInfo.availableGuestIcon) && Intrinsics.areEqual(this.description, displayInfo.description) && Intrinsics.areEqual(this.descriptionFontColor, displayInfo.descriptionFontColor) && Intrinsics.areEqual(this.entitlementQuantityText, displayInfo.entitlementQuantityText);
    }

    public final String getAvailableGuestIcon() {
        return this.availableGuestIcon;
    }

    public final String getAvailableTimeCardHeaderText() {
        return this.availableTimeCardHeaderText;
    }

    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    public final String getCardHeaderFontColor() {
        return this.cardHeaderFontColor;
    }

    public final String getCardHeaderTitle() {
        return this.cardHeaderTitle;
    }

    public final String getCardTitle() {
        return this.cardTitle;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getDescriptionFontColor() {
        return this.descriptionFontColor;
    }

    public final Integer getEntitlementQuantity() {
        return this.entitlementQuantity;
    }

    public final String getEntitlementQuantityText() {
        return this.entitlementQuantityText;
    }

    public final String getProductIcon() {
        return this.productIcon;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public int hashCode() {
        String str = this.cardTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.cardHeaderTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.availableTimeCardHeaderText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.cardHeaderFontColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.entitlementQuantity;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.subtitle;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.backgroundImage;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.productIcon;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.availableGuestIcon;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.description;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.descriptionFontColor;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.entitlementQuantityText;
        return iHashCode11 + (str11 != null ? str11.hashCode() : 0);
    }

    public String toString() {
        return "DisplayInfo(cardTitle=" + this.cardTitle + ", cardHeaderTitle=" + this.cardHeaderTitle + ", availableTimeCardHeaderText=" + this.availableTimeCardHeaderText + ", cardHeaderFontColor=" + this.cardHeaderFontColor + ", entitlementQuantity=" + this.entitlementQuantity + ", subtitle=" + this.subtitle + ", backgroundImage=" + this.backgroundImage + ", productIcon=" + this.productIcon + ", availableGuestIcon=" + this.availableGuestIcon + ", description=" + this.description + ", descriptionFontColor=" + this.descriptionFontColor + ", entitlementQuantityText=" + this.entitlementQuantityText + ")";
    }
}
