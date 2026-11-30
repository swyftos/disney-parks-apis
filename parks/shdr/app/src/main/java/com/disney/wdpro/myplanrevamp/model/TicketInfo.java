package com.disney.wdpro.myplanrevamp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u000bHÆ\u0003Ji\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006("}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/TicketInfo;", "Ljava/io/Serializable;", "ticketCategoryName", "", "ticketOwnerName", "ticketMaskedVid", "availableDateText", "cardBackgroundImage", "cardFontColor", "ticketVid", "entitlementType", "Lcom/disney/wdpro/myplanrevamp/model/EntitlementType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/myplanrevamp/model/EntitlementType;)V", "getTicketCategoryName", "()Ljava/lang/String;", "getTicketOwnerName", "getTicketMaskedVid", "getAvailableDateText", "getCardBackgroundImage", "getCardFontColor", "getTicketVid", "getEntitlementType", "()Lcom/disney/wdpro/myplanrevamp/model/EntitlementType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TicketInfo implements Serializable {
    private final String availableDateText;
    private final String cardBackgroundImage;
    private final String cardFontColor;
    private final EntitlementType entitlementType;
    private final String ticketCategoryName;
    private final String ticketMaskedVid;
    private final String ticketOwnerName;
    private final String ticketVid;

    public TicketInfo() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public TicketInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, EntitlementType entitlementType) {
        this.ticketCategoryName = str;
        this.ticketOwnerName = str2;
        this.ticketMaskedVid = str3;
        this.availableDateText = str4;
        this.cardBackgroundImage = str5;
        this.cardFontColor = str6;
        this.ticketVid = str7;
        this.entitlementType = entitlementType;
    }

    public /* synthetic */ TicketInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, EntitlementType entitlementType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? "" : str7, (i & 128) != 0 ? EntitlementType.UNKNOWN : entitlementType);
    }

    public static /* synthetic */ TicketInfo copy$default(TicketInfo ticketInfo, String str, String str2, String str3, String str4, String str5, String str6, String str7, EntitlementType entitlementType, int i, Object obj) {
        if ((i & 1) != 0) {
            str = ticketInfo.ticketCategoryName;
        }
        if ((i & 2) != 0) {
            str2 = ticketInfo.ticketOwnerName;
        }
        if ((i & 4) != 0) {
            str3 = ticketInfo.ticketMaskedVid;
        }
        if ((i & 8) != 0) {
            str4 = ticketInfo.availableDateText;
        }
        if ((i & 16) != 0) {
            str5 = ticketInfo.cardBackgroundImage;
        }
        if ((i & 32) != 0) {
            str6 = ticketInfo.cardFontColor;
        }
        if ((i & 64) != 0) {
            str7 = ticketInfo.ticketVid;
        }
        if ((i & 128) != 0) {
            entitlementType = ticketInfo.entitlementType;
        }
        String str8 = str7;
        EntitlementType entitlementType2 = entitlementType;
        String str9 = str5;
        String str10 = str6;
        return ticketInfo.copy(str, str2, str3, str4, str9, str10, str8, entitlementType2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTicketCategoryName() {
        return this.ticketCategoryName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTicketOwnerName() {
        return this.ticketOwnerName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTicketMaskedVid() {
        return this.ticketMaskedVid;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAvailableDateText() {
        return this.availableDateText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCardBackgroundImage() {
        return this.cardBackgroundImage;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCardFontColor() {
        return this.cardFontColor;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTicketVid() {
        return this.ticketVid;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final EntitlementType getEntitlementType() {
        return this.entitlementType;
    }

    public final TicketInfo copy(String ticketCategoryName, String ticketOwnerName, String ticketMaskedVid, String availableDateText, String cardBackgroundImage, String cardFontColor, String ticketVid, EntitlementType entitlementType) {
        return new TicketInfo(ticketCategoryName, ticketOwnerName, ticketMaskedVid, availableDateText, cardBackgroundImage, cardFontColor, ticketVid, entitlementType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TicketInfo)) {
            return false;
        }
        TicketInfo ticketInfo = (TicketInfo) other;
        return Intrinsics.areEqual(this.ticketCategoryName, ticketInfo.ticketCategoryName) && Intrinsics.areEqual(this.ticketOwnerName, ticketInfo.ticketOwnerName) && Intrinsics.areEqual(this.ticketMaskedVid, ticketInfo.ticketMaskedVid) && Intrinsics.areEqual(this.availableDateText, ticketInfo.availableDateText) && Intrinsics.areEqual(this.cardBackgroundImage, ticketInfo.cardBackgroundImage) && Intrinsics.areEqual(this.cardFontColor, ticketInfo.cardFontColor) && Intrinsics.areEqual(this.ticketVid, ticketInfo.ticketVid) && this.entitlementType == ticketInfo.entitlementType;
    }

    public final String getAvailableDateText() {
        return this.availableDateText;
    }

    public final String getCardBackgroundImage() {
        return this.cardBackgroundImage;
    }

    public final String getCardFontColor() {
        return this.cardFontColor;
    }

    public final EntitlementType getEntitlementType() {
        return this.entitlementType;
    }

    public final String getTicketCategoryName() {
        return this.ticketCategoryName;
    }

    public final String getTicketMaskedVid() {
        return this.ticketMaskedVid;
    }

    public final String getTicketOwnerName() {
        return this.ticketOwnerName;
    }

    public final String getTicketVid() {
        return this.ticketVid;
    }

    public int hashCode() {
        String str = this.ticketCategoryName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.ticketOwnerName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ticketMaskedVid;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.availableDateText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.cardBackgroundImage;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.cardFontColor;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.ticketVid;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        EntitlementType entitlementType = this.entitlementType;
        return iHashCode7 + (entitlementType != null ? entitlementType.hashCode() : 0);
    }

    public String toString() {
        return "TicketInfo(ticketCategoryName=" + this.ticketCategoryName + ", ticketOwnerName=" + this.ticketOwnerName + ", ticketMaskedVid=" + this.ticketMaskedVid + ", availableDateText=" + this.availableDateText + ", cardBackgroundImage=" + this.cardBackgroundImage + ", cardFontColor=" + this.cardFontColor + ", ticketVid=" + this.ticketVid + ", entitlementType=" + this.entitlementType + ")";
    }
}
