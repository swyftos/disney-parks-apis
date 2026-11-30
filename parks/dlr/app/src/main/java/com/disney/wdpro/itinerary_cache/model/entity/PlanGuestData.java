package com.disney.wdpro.itinerary_cache.model.entity;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.google.android.gms.vision.barcode.Barcode;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001By\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u0080\u0001\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0005HÖ\u0001J\t\u0010\"\u001a\u00020\bHÖ\u0001R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u0012\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/model/entity/PlanGuestData;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "isRedeemable", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "redemptionsAllowed", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "redemptionsRemaining", "entitlementId", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "orderId", "itemId", "mepSerialNumber", "bookingId", "modifiable", "cancellable", "<init>", "(ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "Ljava/lang/Integer;", "component1", "component2", "()Ljava/lang/Integer;", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)Lcom/disney/wdpro/itinerary_cache/model/entity/PlanGuestData;", "equals", "other", "hashCode", "toString", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanGuestData {

    @JvmField
    @Nullable
    public final String bookingId;

    @JvmField
    public final boolean cancellable;

    @JvmField
    @Nullable
    public final String entitlementId;

    @JvmField
    public final boolean isRedeemable;

    @JvmField
    @Nullable
    public final String itemId;

    @JvmField
    @Nullable
    public final String mepSerialNumber;

    @JvmField
    public final boolean modifiable;

    @JvmField
    @Nullable
    public final String orderId;

    @JvmField
    @Nullable
    public final Integer redemptionsAllowed;

    @JvmField
    @Nullable
    public final Integer redemptionsRemaining;

    public PlanGuestData() {
        this(false, null, null, null, null, null, null, null, false, false, 1023, null);
    }

    public static /* synthetic */ PlanGuestData copy$default(PlanGuestData planGuestData, boolean z, Integer num, Integer num2, String str, String str2, String str3, String str4, String str5, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = planGuestData.isRedeemable;
        }
        if ((i & 2) != 0) {
            num = planGuestData.redemptionsAllowed;
        }
        if ((i & 4) != 0) {
            num2 = planGuestData.redemptionsRemaining;
        }
        if ((i & 8) != 0) {
            str = planGuestData.entitlementId;
        }
        if ((i & 16) != 0) {
            str2 = planGuestData.orderId;
        }
        if ((i & 32) != 0) {
            str3 = planGuestData.itemId;
        }
        if ((i & 64) != 0) {
            str4 = planGuestData.mepSerialNumber;
        }
        if ((i & Barcode.ITF) != 0) {
            str5 = planGuestData.bookingId;
        }
        if ((i & Barcode.QR_CODE) != 0) {
            z2 = planGuestData.modifiable;
        }
        if ((i & Barcode.UPC_A) != 0) {
            z3 = planGuestData.cancellable;
        }
        boolean z4 = z2;
        boolean z5 = z3;
        String str6 = str4;
        String str7 = str5;
        String str8 = str2;
        String str9 = str3;
        return planGuestData.copy(z, num, num2, str, str8, str9, str6, str7, z4, z5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsRedeemable() {
        return this.isRedeemable;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getCancellable() {
        return this.cancellable;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getRedemptionsAllowed() {
        return this.redemptionsAllowed;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getRedemptionsRemaining() {
        return this.redemptionsRemaining;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEntitlementId() {
        return this.entitlementId;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMepSerialNumber() {
        return this.mepSerialNumber;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getBookingId() {
        return this.bookingId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getModifiable() {
        return this.modifiable;
    }

    @NotNull
    public final PlanGuestData copy(boolean isRedeemable, @Nullable Integer redemptionsAllowed, @Nullable Integer redemptionsRemaining, @Nullable String entitlementId, @Nullable String orderId, @Nullable String itemId, @Nullable String mepSerialNumber, @Nullable String bookingId, boolean modifiable, boolean cancellable) {
        return new PlanGuestData(isRedeemable, redemptionsAllowed, redemptionsRemaining, entitlementId, orderId, itemId, mepSerialNumber, bookingId, modifiable, cancellable);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanGuestData)) {
            return false;
        }
        PlanGuestData planGuestData = (PlanGuestData) other;
        return this.isRedeemable == planGuestData.isRedeemable && Intrinsics.areEqual(this.redemptionsAllowed, planGuestData.redemptionsAllowed) && Intrinsics.areEqual(this.redemptionsRemaining, planGuestData.redemptionsRemaining) && Intrinsics.areEqual(this.entitlementId, planGuestData.entitlementId) && Intrinsics.areEqual(this.orderId, planGuestData.orderId) && Intrinsics.areEqual(this.itemId, planGuestData.itemId) && Intrinsics.areEqual(this.mepSerialNumber, planGuestData.mepSerialNumber) && Intrinsics.areEqual(this.bookingId, planGuestData.bookingId) && this.modifiable == planGuestData.modifiable && this.cancellable == planGuestData.cancellable;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isRedeemable) * 31;
        Integer num = this.redemptionsAllowed;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.redemptionsRemaining;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.entitlementId;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.orderId;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.itemId;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.mepSerialNumber;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.bookingId;
        return ((((iHashCode7 + (str5 != null ? str5.hashCode() : 0)) * 31) + Boolean.hashCode(this.modifiable)) * 31) + Boolean.hashCode(this.cancellable);
    }

    @NotNull
    public String toString() {
        return "PlanGuestData(isRedeemable=" + this.isRedeemable + ", redemptionsAllowed=" + this.redemptionsAllowed + ", redemptionsRemaining=" + this.redemptionsRemaining + ", entitlementId=" + this.entitlementId + ", orderId=" + this.orderId + ", itemId=" + this.itemId + ", mepSerialNumber=" + this.mepSerialNumber + ", bookingId=" + this.bookingId + ", modifiable=" + this.modifiable + ", cancellable=" + this.cancellable + ")";
    }

    public PlanGuestData(boolean z, @Nullable Integer num, @Nullable Integer num2, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, boolean z2, boolean z3) {
        this.isRedeemable = z;
        this.redemptionsAllowed = num;
        this.redemptionsRemaining = num2;
        this.entitlementId = str;
        this.orderId = str2;
        this.itemId = str3;
        this.mepSerialNumber = str4;
        this.bookingId = str5;
        this.modifiable = z2;
        this.cancellable = z3;
    }

    public /* synthetic */ PlanGuestData(boolean z, Integer num, Integer num2, String str, String str2, String str3, String str4, String str5, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? 0 : num, (i & 4) != 0 ? 0 : num2, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : str4, (i & Barcode.ITF) != 0 ? null : str5, (i & Barcode.QR_CODE) != 0 ? false : z2, (i & Barcode.UPC_A) != 0 ? false : z3);
    }
}
