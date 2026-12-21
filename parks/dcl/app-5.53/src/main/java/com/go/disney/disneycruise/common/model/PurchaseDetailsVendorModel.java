package com.go.disney.disneycruise.common.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PurchaseDetailsVendorState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b+\b\u0087\b\u0018\u00002\u00020\u0001BÏ\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u000b¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0019\"\u0004\b\"\u0010#R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010 \u001a\u0004\b$\u0010\u0019\"\u0004\b%\u0010#R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010 \u001a\u0004\b&\u0010\u0019\"\u0004\b'\u0010#R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010 \u001a\u0004\b(\u0010\u0019\"\u0004\b)\u0010#R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010 \u001a\u0004\b*\u0010\u0019\"\u0004\b+\u0010#R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010 \u001a\u0004\b,\u0010\u0019\"\u0004\b-\u0010#R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010 \u001a\u0004\b.\u0010\u0019\"\u0004\b/\u0010#R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010 \u001a\u0004\b0\u0010\u0019\"\u0004\b1\u0010#R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010 \u001a\u0004\b7\u0010\u0019\"\u0004\b8\u0010#R$\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010 \u001a\u0004\b9\u0010\u0019\"\u0004\b:\u0010#R$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010 \u001a\u0004\b;\u0010\u0019\"\u0004\b<\u0010#R$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010 \u001a\u0004\b=\u0010\u0019\"\u0004\b>\u0010#R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010?\u001a\u0004\b@\u0010AR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010?\u001a\u0004\bB\u0010AR\u0017\u0010\u0014\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010C\u001a\u0004\bD\u0010ER\u0017\u0010\u0015\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0015\u0010C\u001a\u0004\bF\u0010E¨\u0006G"}, d2 = {"Lcom/go/disney/disneycruise/common/model/PurchaseDetailsVendorModel;", "Lcom/go/disney/disneycruise/common/model/PurchaseDetailsVendorState;", "", "venueName", "totalPrice", "productId", "purchaseTime", "purchaseDate", "checkNumber", "crewMemberName", "crewMemberId", "", "splitViewForAccessibility", "guestInfoContentDescription", "castMemberNameContentDescription", "castMemberIdContentDescription", "totalPriceContentDescription", "", "marginTop", "marginBottom", "hideVenueTotalLayout", "hidePurchaseCrewLayout", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;ZZ)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getVenueName", "setVenueName", "(Ljava/lang/String;)V", "getTotalPrice", "setTotalPrice", "getProductId", "setProductId", "getPurchaseTime", "setPurchaseTime", "getPurchaseDate", "setPurchaseDate", "getCheckNumber", "setCheckNumber", "getCrewMemberName", "setCrewMemberName", "getCrewMemberId", "setCrewMemberId", "Ljava/lang/Boolean;", "getSplitViewForAccessibility", "()Ljava/lang/Boolean;", "setSplitViewForAccessibility", "(Ljava/lang/Boolean;)V", "getGuestInfoContentDescription", "setGuestInfoContentDescription", "getCastMemberNameContentDescription", "setCastMemberNameContentDescription", "getCastMemberIdContentDescription", "setCastMemberIdContentDescription", "getTotalPriceContentDescription", "setTotalPriceContentDescription", "Ljava/lang/Integer;", "getMarginTop", "()Ljava/lang/Integer;", "getMarginBottom", "Z", "getHideVenueTotalLayout", "()Z", "getHidePurchaseCrewLayout", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class PurchaseDetailsVendorModel extends PurchaseDetailsVendorState {
    private String castMemberIdContentDescription;
    private String castMemberNameContentDescription;
    private String checkNumber;
    private String crewMemberId;
    private String crewMemberName;
    private String guestInfoContentDescription;
    private final boolean hidePurchaseCrewLayout;
    private final boolean hideVenueTotalLayout;
    private final Integer marginBottom;
    private final Integer marginTop;
    private String productId;
    private String purchaseDate;
    private String purchaseTime;
    private Boolean splitViewForAccessibility;
    private String totalPrice;
    private String totalPriceContentDescription;
    private String venueName;

    public PurchaseDetailsVendorModel() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 131071, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PurchaseDetailsVendorModel)) {
            return false;
        }
        PurchaseDetailsVendorModel purchaseDetailsVendorModel = (PurchaseDetailsVendorModel) other;
        return Intrinsics.areEqual(this.venueName, purchaseDetailsVendorModel.venueName) && Intrinsics.areEqual(this.totalPrice, purchaseDetailsVendorModel.totalPrice) && Intrinsics.areEqual(this.productId, purchaseDetailsVendorModel.productId) && Intrinsics.areEqual(this.purchaseTime, purchaseDetailsVendorModel.purchaseTime) && Intrinsics.areEqual(this.purchaseDate, purchaseDetailsVendorModel.purchaseDate) && Intrinsics.areEqual(this.checkNumber, purchaseDetailsVendorModel.checkNumber) && Intrinsics.areEqual(this.crewMemberName, purchaseDetailsVendorModel.crewMemberName) && Intrinsics.areEqual(this.crewMemberId, purchaseDetailsVendorModel.crewMemberId) && Intrinsics.areEqual(this.splitViewForAccessibility, purchaseDetailsVendorModel.splitViewForAccessibility) && Intrinsics.areEqual(this.guestInfoContentDescription, purchaseDetailsVendorModel.guestInfoContentDescription) && Intrinsics.areEqual(this.castMemberNameContentDescription, purchaseDetailsVendorModel.castMemberNameContentDescription) && Intrinsics.areEqual(this.castMemberIdContentDescription, purchaseDetailsVendorModel.castMemberIdContentDescription) && Intrinsics.areEqual(this.totalPriceContentDescription, purchaseDetailsVendorModel.totalPriceContentDescription) && Intrinsics.areEqual(this.marginTop, purchaseDetailsVendorModel.marginTop) && Intrinsics.areEqual(this.marginBottom, purchaseDetailsVendorModel.marginBottom) && this.hideVenueTotalLayout == purchaseDetailsVendorModel.hideVenueTotalLayout && this.hidePurchaseCrewLayout == purchaseDetailsVendorModel.hidePurchaseCrewLayout;
    }

    public int hashCode() {
        String str = this.venueName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.totalPrice;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.productId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.purchaseTime;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.purchaseDate;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.checkNumber;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.crewMemberName;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.crewMemberId;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Boolean bool = this.splitViewForAccessibility;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str9 = this.guestInfoContentDescription;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.castMemberNameContentDescription;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.castMemberIdContentDescription;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.totalPriceContentDescription;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        Integer num = this.marginTop;
        int iHashCode14 = (iHashCode13 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.marginBottom;
        return ((((iHashCode14 + (num2 != null ? num2.hashCode() : 0)) * 31) + Boolean.hashCode(this.hideVenueTotalLayout)) * 31) + Boolean.hashCode(this.hidePurchaseCrewLayout);
    }

    public String toString() {
        return "PurchaseDetailsVendorModel(venueName=" + this.venueName + ", totalPrice=" + this.totalPrice + ", productId=" + this.productId + ", purchaseTime=" + this.purchaseTime + ", purchaseDate=" + this.purchaseDate + ", checkNumber=" + this.checkNumber + ", crewMemberName=" + this.crewMemberName + ", crewMemberId=" + this.crewMemberId + ", splitViewForAccessibility=" + this.splitViewForAccessibility + ", guestInfoContentDescription=" + this.guestInfoContentDescription + ", castMemberNameContentDescription=" + this.castMemberNameContentDescription + ", castMemberIdContentDescription=" + this.castMemberIdContentDescription + ", totalPriceContentDescription=" + this.totalPriceContentDescription + ", marginTop=" + this.marginTop + ", marginBottom=" + this.marginBottom + ", hideVenueTotalLayout=" + this.hideVenueTotalLayout + ", hidePurchaseCrewLayout=" + this.hidePurchaseCrewLayout + ')';
    }

    public /* synthetic */ PurchaseDetailsVendorModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Boolean bool, String str9, String str10, String str11, String str12, Integer num, Integer num2, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? null : str8, (i & 256) != 0 ? null : bool, (i & 512) != 0 ? null : str9, (i & 1024) != 0 ? null : str10, (i & 2048) != 0 ? null : str11, (i & 4096) != 0 ? null : str12, (i & 8192) != 0 ? null : num, (i & 16384) != 0 ? null : num2, (i & 32768) != 0 ? false : z, (i & 65536) != 0 ? false : z2);
    }

    public final String getVenueName() {
        return this.venueName;
    }

    public final String getTotalPrice() {
        return this.totalPrice;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getPurchaseTime() {
        return this.purchaseTime;
    }

    public final String getPurchaseDate() {
        return this.purchaseDate;
    }

    public final String getCheckNumber() {
        return this.checkNumber;
    }

    public final String getCrewMemberName() {
        return this.crewMemberName;
    }

    public final String getCrewMemberId() {
        return this.crewMemberId;
    }

    public final Boolean getSplitViewForAccessibility() {
        return this.splitViewForAccessibility;
    }

    public final String getGuestInfoContentDescription() {
        return this.guestInfoContentDescription;
    }

    public final String getCastMemberNameContentDescription() {
        return this.castMemberNameContentDescription;
    }

    public final String getCastMemberIdContentDescription() {
        return this.castMemberIdContentDescription;
    }

    public final String getTotalPriceContentDescription() {
        return this.totalPriceContentDescription;
    }

    public final Integer getMarginTop() {
        return this.marginTop;
    }

    public final Integer getMarginBottom() {
        return this.marginBottom;
    }

    public final boolean getHideVenueTotalLayout() {
        return this.hideVenueTotalLayout;
    }

    public final boolean getHidePurchaseCrewLayout() {
        return this.hidePurchaseCrewLayout;
    }

    public PurchaseDetailsVendorModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Boolean bool, String str9, String str10, String str11, String str12, Integer num, Integer num2, boolean z, boolean z2) {
        super(null);
        this.venueName = str;
        this.totalPrice = str2;
        this.productId = str3;
        this.purchaseTime = str4;
        this.purchaseDate = str5;
        this.checkNumber = str6;
        this.crewMemberName = str7;
        this.crewMemberId = str8;
        this.splitViewForAccessibility = bool;
        this.guestInfoContentDescription = str9;
        this.castMemberNameContentDescription = str10;
        this.castMemberIdContentDescription = str11;
        this.totalPriceContentDescription = str12;
        this.marginTop = num;
        this.marginBottom = num2;
        this.hideVenueTotalLayout = z;
        this.hidePurchaseCrewLayout = z2;
    }
}
