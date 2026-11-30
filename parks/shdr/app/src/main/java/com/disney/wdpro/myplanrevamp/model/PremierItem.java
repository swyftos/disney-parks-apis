package com.disney.wdpro.myplanrevamp.model;

import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.myplanrevamp.constants.MyPlanConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010,\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010-\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u009e\u0001\u00105\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001¢\u0006\u0002\u00106J\u0013\u00107\u001a\u00020\u00062\b\u00108\u001a\u0004\u0018\u000109HÖ\u0003J\t\u0010:\u001a\u00020;HÖ\u0001J\t\u0010<\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001c\u0010\u0018R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001d\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0015R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010'\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006="}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/PremierItem;", "Ljava/io/Serializable;", "cardId", "", "itemType", "checkIn", "", "canCheckIn", "rightAreaVisible", "facilityId", "entitlementType", "Lcom/disney/wdpro/myplanrevamp/model/EntitlementType;", FacialPassConstants.KEY_CONFIRMATION_ID, "redirectType", "hybridRedirectLink", "qRCodeIconVisible", "displayInfo", "Lcom/disney/wdpro/myplanrevamp/model/DisplayInfo;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lcom/disney/wdpro/myplanrevamp/model/EntitlementType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/myplanrevamp/model/DisplayInfo;)V", "getCardId", "()Ljava/lang/String;", "getItemType", "getCheckIn", "()Ljava/lang/Boolean;", "setCheckIn", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getCanCheckIn", "getRightAreaVisible", "getFacilityId", "getEntitlementType", "()Lcom/disney/wdpro/myplanrevamp/model/EntitlementType;", "getConfirmationNumber", "getRedirectType", "getHybridRedirectLink", "getQRCodeIconVisible", "getDisplayInfo", "()Lcom/disney/wdpro/myplanrevamp/model/DisplayInfo;", "isPurchaseItem", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", UIProperty.action_type_copy, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lcom/disney/wdpro/myplanrevamp/model/EntitlementType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/myplanrevamp/model/DisplayInfo;)Lcom/disney/wdpro/myplanrevamp/model/PremierItem;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PremierItem implements Serializable {
    private final Boolean canCheckIn;
    private final String cardId;
    private Boolean checkIn;
    private final String confirmationNumber;
    private final DisplayInfo displayInfo;
    private final EntitlementType entitlementType;
    private final String facilityId;
    private final String hybridRedirectLink;
    private final String itemType;
    private final String qRCodeIconVisible;
    private final String redirectType;
    private final Boolean rightAreaVisible;

    public PremierItem() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    public PremierItem(String str, String str2, Boolean bool, Boolean bool2, Boolean bool3, String str3, EntitlementType entitlementType, String str4, String str5, String str6, String str7, DisplayInfo displayInfo) {
        this.cardId = str;
        this.itemType = str2;
        this.checkIn = bool;
        this.canCheckIn = bool2;
        this.rightAreaVisible = bool3;
        this.facilityId = str3;
        this.entitlementType = entitlementType;
        this.confirmationNumber = str4;
        this.redirectType = str5;
        this.hybridRedirectLink = str6;
        this.qRCodeIconVisible = str7;
        this.displayInfo = displayInfo;
    }

    public /* synthetic */ PremierItem(String str, String str2, Boolean bool, Boolean bool2, Boolean bool3, String str3, EntitlementType entitlementType, String str4, String str5, String str6, String str7, DisplayInfo displayInfo, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? Boolean.FALSE : bool2, (i & 16) != 0 ? Boolean.FALSE : bool3, (i & 32) != 0 ? "" : str3, (i & 64) != 0 ? EntitlementType.UNKNOWN : entitlementType, (i & 128) != 0 ? "" : str4, (i & 256) != 0 ? "" : str5, (i & 512) != 0 ? "" : str6, (i & 1024) == 0 ? str7 : "", (i & 2048) != 0 ? null : displayInfo);
    }

    public static /* synthetic */ PremierItem copy$default(PremierItem premierItem, String str, String str2, Boolean bool, Boolean bool2, Boolean bool3, String str3, EntitlementType entitlementType, String str4, String str5, String str6, String str7, DisplayInfo displayInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            str = premierItem.cardId;
        }
        if ((i & 2) != 0) {
            str2 = premierItem.itemType;
        }
        if ((i & 4) != 0) {
            bool = premierItem.checkIn;
        }
        if ((i & 8) != 0) {
            bool2 = premierItem.canCheckIn;
        }
        if ((i & 16) != 0) {
            bool3 = premierItem.rightAreaVisible;
        }
        if ((i & 32) != 0) {
            str3 = premierItem.facilityId;
        }
        if ((i & 64) != 0) {
            entitlementType = premierItem.entitlementType;
        }
        if ((i & 128) != 0) {
            str4 = premierItem.confirmationNumber;
        }
        if ((i & 256) != 0) {
            str5 = premierItem.redirectType;
        }
        if ((i & 512) != 0) {
            str6 = premierItem.hybridRedirectLink;
        }
        if ((i & 1024) != 0) {
            str7 = premierItem.qRCodeIconVisible;
        }
        if ((i & 2048) != 0) {
            displayInfo = premierItem.displayInfo;
        }
        String str8 = str7;
        DisplayInfo displayInfo2 = displayInfo;
        String str9 = str5;
        String str10 = str6;
        EntitlementType entitlementType2 = entitlementType;
        String str11 = str4;
        Boolean bool4 = bool3;
        String str12 = str3;
        return premierItem.copy(str, str2, bool, bool2, bool4, str12, entitlementType2, str11, str9, str10, str8, displayInfo2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCardId() {
        return this.cardId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getHybridRedirectLink() {
        return this.hybridRedirectLink;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getQRCodeIconVisible() {
        return this.qRCodeIconVisible;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final DisplayInfo getDisplayInfo() {
        return this.displayInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getItemType() {
        return this.itemType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getCheckIn() {
        return this.checkIn;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getCanCheckIn() {
        return this.canCheckIn;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getRightAreaVisible() {
        return this.rightAreaVisible;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final EntitlementType getEntitlementType() {
        return this.entitlementType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getRedirectType() {
        return this.redirectType;
    }

    public final PremierItem copy(String cardId, String itemType, Boolean checkIn, Boolean canCheckIn, Boolean rightAreaVisible, String facilityId, EntitlementType entitlementType, String confirmationNumber, String redirectType, String hybridRedirectLink, String qRCodeIconVisible, DisplayInfo displayInfo) {
        return new PremierItem(cardId, itemType, checkIn, canCheckIn, rightAreaVisible, facilityId, entitlementType, confirmationNumber, redirectType, hybridRedirectLink, qRCodeIconVisible, displayInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierItem)) {
            return false;
        }
        PremierItem premierItem = (PremierItem) other;
        return Intrinsics.areEqual(this.cardId, premierItem.cardId) && Intrinsics.areEqual(this.itemType, premierItem.itemType) && Intrinsics.areEqual(this.checkIn, premierItem.checkIn) && Intrinsics.areEqual(this.canCheckIn, premierItem.canCheckIn) && Intrinsics.areEqual(this.rightAreaVisible, premierItem.rightAreaVisible) && Intrinsics.areEqual(this.facilityId, premierItem.facilityId) && this.entitlementType == premierItem.entitlementType && Intrinsics.areEqual(this.confirmationNumber, premierItem.confirmationNumber) && Intrinsics.areEqual(this.redirectType, premierItem.redirectType) && Intrinsics.areEqual(this.hybridRedirectLink, premierItem.hybridRedirectLink) && Intrinsics.areEqual(this.qRCodeIconVisible, premierItem.qRCodeIconVisible) && Intrinsics.areEqual(this.displayInfo, premierItem.displayInfo);
    }

    public final Boolean getCanCheckIn() {
        return this.canCheckIn;
    }

    public final String getCardId() {
        return this.cardId;
    }

    public final Boolean getCheckIn() {
        return this.checkIn;
    }

    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    public final DisplayInfo getDisplayInfo() {
        return this.displayInfo;
    }

    public final EntitlementType getEntitlementType() {
        return this.entitlementType;
    }

    public final String getFacilityId() {
        return this.facilityId;
    }

    public final String getHybridRedirectLink() {
        return this.hybridRedirectLink;
    }

    public final String getItemType() {
        return this.itemType;
    }

    public final String getQRCodeIconVisible() {
        return this.qRCodeIconVisible;
    }

    public final String getRedirectType() {
        return this.redirectType;
    }

    public final Boolean getRightAreaVisible() {
        return this.rightAreaVisible;
    }

    public int hashCode() {
        String str = this.cardId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.itemType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.checkIn;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.canCheckIn;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.rightAreaVisible;
        int iHashCode5 = (iHashCode4 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str3 = this.facilityId;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        EntitlementType entitlementType = this.entitlementType;
        int iHashCode7 = (iHashCode6 + (entitlementType == null ? 0 : entitlementType.hashCode())) * 31;
        String str4 = this.confirmationNumber;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.redirectType;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.hybridRedirectLink;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.qRCodeIconVisible;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        DisplayInfo displayInfo = this.displayInfo;
        return iHashCode11 + (displayInfo != null ? displayInfo.hashCode() : 0);
    }

    public final boolean isPurchaseItem() {
        return Intrinsics.areEqual(this.itemType, MyPlanConstants.PURCHASE_ITEM_KEY);
    }

    public final void setCheckIn(Boolean bool) {
        this.checkIn = bool;
    }

    public String toString() {
        return "PremierItem(cardId=" + this.cardId + ", itemType=" + this.itemType + ", checkIn=" + this.checkIn + ", canCheckIn=" + this.canCheckIn + ", rightAreaVisible=" + this.rightAreaVisible + ", facilityId=" + this.facilityId + ", entitlementType=" + this.entitlementType + ", confirmationNumber=" + this.confirmationNumber + ", redirectType=" + this.redirectType + ", hybridRedirectLink=" + this.hybridRedirectLink + ", qRCodeIconVisible=" + this.qRCodeIconVisible + ", displayInfo=" + this.displayInfo + ")";
    }
}
