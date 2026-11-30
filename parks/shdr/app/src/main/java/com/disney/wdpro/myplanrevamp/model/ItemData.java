package com.disney.wdpro.myplanrevamp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.myplanrevamp.constants.MyPlanConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b-\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B}\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00106\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010$J\t\u00107\u001a\u00020\u000eHÆ\u0003J\u0084\u0001\u00108\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001¢\u0006\u0002\u00109J\u0013\u0010:\u001a\u00020\f2\b\u0010;\u001a\u0004\u0018\u00010<HÖ\u0003J\t\u0010=\u001a\u00020\u000eHÖ\u0001J\t\u0010>\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b\u001c\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0012\"\u0004\b\"\u0010\u0014R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0011\u0010,\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006?"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/ItemData;", "Ljava/io/Serializable;", "cardHeaderTitle", "", "availableTimeCardHeaderText", "cardBackgroundImage", "cardHeaderFontColor", "facilityId", "facilityName", "facilityImage", "itemType", "checkIn", "", "itemOrder", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;I)V", "getCardHeaderTitle", "()Ljava/lang/String;", "setCardHeaderTitle", "(Ljava/lang/String;)V", "getAvailableTimeCardHeaderText", "setAvailableTimeCardHeaderText", "getCardBackgroundImage", "setCardBackgroundImage", "getCardHeaderFontColor", "setCardHeaderFontColor", "getFacilityId", "setFacilityId", "getFacilityName", "setFacilityName", "getFacilityImage", "setFacilityImage", "getItemType", "setItemType", "getCheckIn", "()Ljava/lang/Boolean;", "setCheckIn", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getItemOrder", "()I", "setItemOrder", "(I)V", "isPurchaseItem", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", UIProperty.action_type_copy, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;I)Lcom/disney/wdpro/myplanrevamp/model/ItemData;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ItemData implements Serializable {
    private String availableTimeCardHeaderText;
    private String cardBackgroundImage;
    private String cardHeaderFontColor;
    private String cardHeaderTitle;
    private Boolean checkIn;
    private String facilityId;
    private String facilityImage;
    private String facilityName;
    private int itemOrder;
    private String itemType;

    public ItemData() {
        this(null, null, null, null, null, null, null, null, null, 0, 1023, null);
    }

    public ItemData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Boolean bool, int i) {
        this.cardHeaderTitle = str;
        this.availableTimeCardHeaderText = str2;
        this.cardBackgroundImage = str3;
        this.cardHeaderFontColor = str4;
        this.facilityId = str5;
        this.facilityName = str6;
        this.facilityImage = str7;
        this.itemType = str8;
        this.checkIn = bool;
        this.itemOrder = i;
    }

    public /* synthetic */ ItemData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Boolean bool, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? "" : str6, (i2 & 64) != 0 ? "" : str7, (i2 & 128) != 0 ? "" : str8, (i2 & 256) != 0 ? Boolean.FALSE : bool, (i2 & 512) != 0 ? 0 : i);
    }

    public static /* synthetic */ ItemData copy$default(ItemData itemData, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Boolean bool, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = itemData.cardHeaderTitle;
        }
        if ((i2 & 2) != 0) {
            str2 = itemData.availableTimeCardHeaderText;
        }
        if ((i2 & 4) != 0) {
            str3 = itemData.cardBackgroundImage;
        }
        if ((i2 & 8) != 0) {
            str4 = itemData.cardHeaderFontColor;
        }
        if ((i2 & 16) != 0) {
            str5 = itemData.facilityId;
        }
        if ((i2 & 32) != 0) {
            str6 = itemData.facilityName;
        }
        if ((i2 & 64) != 0) {
            str7 = itemData.facilityImage;
        }
        if ((i2 & 128) != 0) {
            str8 = itemData.itemType;
        }
        if ((i2 & 256) != 0) {
            bool = itemData.checkIn;
        }
        if ((i2 & 512) != 0) {
            i = itemData.itemOrder;
        }
        Boolean bool2 = bool;
        int i3 = i;
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        return itemData.copy(str, str2, str3, str4, str11, str12, str9, str10, bool2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCardHeaderTitle() {
        return this.cardHeaderTitle;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getItemOrder() {
        return this.itemOrder;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAvailableTimeCardHeaderText() {
        return this.availableTimeCardHeaderText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCardBackgroundImage() {
        return this.cardBackgroundImage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCardHeaderFontColor() {
        return this.cardHeaderFontColor;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFacilityName() {
        return this.facilityName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getFacilityImage() {
        return this.facilityImage;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getItemType() {
        return this.itemType;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getCheckIn() {
        return this.checkIn;
    }

    public final ItemData copy(String cardHeaderTitle, String availableTimeCardHeaderText, String cardBackgroundImage, String cardHeaderFontColor, String facilityId, String facilityName, String facilityImage, String itemType, Boolean checkIn, int itemOrder) {
        return new ItemData(cardHeaderTitle, availableTimeCardHeaderText, cardBackgroundImage, cardHeaderFontColor, facilityId, facilityName, facilityImage, itemType, checkIn, itemOrder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItemData)) {
            return false;
        }
        ItemData itemData = (ItemData) other;
        return Intrinsics.areEqual(this.cardHeaderTitle, itemData.cardHeaderTitle) && Intrinsics.areEqual(this.availableTimeCardHeaderText, itemData.availableTimeCardHeaderText) && Intrinsics.areEqual(this.cardBackgroundImage, itemData.cardBackgroundImage) && Intrinsics.areEqual(this.cardHeaderFontColor, itemData.cardHeaderFontColor) && Intrinsics.areEqual(this.facilityId, itemData.facilityId) && Intrinsics.areEqual(this.facilityName, itemData.facilityName) && Intrinsics.areEqual(this.facilityImage, itemData.facilityImage) && Intrinsics.areEqual(this.itemType, itemData.itemType) && Intrinsics.areEqual(this.checkIn, itemData.checkIn) && this.itemOrder == itemData.itemOrder;
    }

    public final String getAvailableTimeCardHeaderText() {
        return this.availableTimeCardHeaderText;
    }

    public final String getCardBackgroundImage() {
        return this.cardBackgroundImage;
    }

    public final String getCardHeaderFontColor() {
        return this.cardHeaderFontColor;
    }

    public final String getCardHeaderTitle() {
        return this.cardHeaderTitle;
    }

    public final Boolean getCheckIn() {
        return this.checkIn;
    }

    public final String getFacilityId() {
        return this.facilityId;
    }

    public final String getFacilityImage() {
        return this.facilityImage;
    }

    public final String getFacilityName() {
        return this.facilityName;
    }

    public final int getItemOrder() {
        return this.itemOrder;
    }

    public final String getItemType() {
        return this.itemType;
    }

    public int hashCode() {
        String str = this.cardHeaderTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.availableTimeCardHeaderText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.cardBackgroundImage;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.cardHeaderFontColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.facilityId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.facilityName;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.facilityImage;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.itemType;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Boolean bool = this.checkIn;
        return ((iHashCode8 + (bool != null ? bool.hashCode() : 0)) * 31) + Integer.hashCode(this.itemOrder);
    }

    public final boolean isPurchaseItem() {
        return Intrinsics.areEqual(this.itemType, MyPlanConstants.PURCHASE_ITEM_KEY);
    }

    public final void setAvailableTimeCardHeaderText(String str) {
        this.availableTimeCardHeaderText = str;
    }

    public final void setCardBackgroundImage(String str) {
        this.cardBackgroundImage = str;
    }

    public final void setCardHeaderFontColor(String str) {
        this.cardHeaderFontColor = str;
    }

    public final void setCardHeaderTitle(String str) {
        this.cardHeaderTitle = str;
    }

    public final void setCheckIn(Boolean bool) {
        this.checkIn = bool;
    }

    public final void setFacilityId(String str) {
        this.facilityId = str;
    }

    public final void setFacilityImage(String str) {
        this.facilityImage = str;
    }

    public final void setFacilityName(String str) {
        this.facilityName = str;
    }

    public final void setItemOrder(int i) {
        this.itemOrder = i;
    }

    public final void setItemType(String str) {
        this.itemType = str;
    }

    public String toString() {
        return "ItemData(cardHeaderTitle=" + this.cardHeaderTitle + ", availableTimeCardHeaderText=" + this.availableTimeCardHeaderText + ", cardBackgroundImage=" + this.cardBackgroundImage + ", cardHeaderFontColor=" + this.cardHeaderFontColor + ", facilityId=" + this.facilityId + ", facilityName=" + this.facilityName + ", facilityImage=" + this.facilityImage + ", itemType=" + this.itemType + ", checkIn=" + this.checkIn + ", itemOrder=" + this.itemOrder + ")";
    }
}
