package com.disney.hkdlfulfillment.data.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.squareup.moshi.d;
import com.squareup.moshi.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@e(generateAdapter = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0003\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/disney/hkdlfulfillment/data/model/RedemptionOrder;", C4Constants.LogDomain.DEFAULT, "redemptionStatus", C4Constants.LogDomain.DEFAULT, "pickUpCounterCode", C4Constants.LogDomain.DEFAULT, "pickUpNumber", "validTillDatetime", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRedemptionStatus", "()I", "getPickUpCounterCode", "()Ljava/lang/String;", "getPickUpNumber", "getValidTillDatetime", "component1", "component2", "component3", "component4", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class RedemptionOrder {
    public static final int $stable = 0;
    private final String pickUpCounterCode;
    private final String pickUpNumber;
    private final int redemptionStatus;
    private final String validTillDatetime;

    public RedemptionOrder(@d(name = "redemptionStatus") int i, @d(name = "pickUpCounterCode") String str, @d(name = "pickUpNumber") String str2, @d(name = "validTillDatetime") String str3) {
        Intrinsics.checkNotNullParameter(str3, "validTillDatetime");
        this.redemptionStatus = i;
        this.pickUpCounterCode = str;
        this.pickUpNumber = str2;
        this.validTillDatetime = str3;
    }

    public static /* synthetic */ RedemptionOrder copy$default(RedemptionOrder redemptionOrder, int i, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = redemptionOrder.redemptionStatus;
        }
        if ((i2 & 2) != 0) {
            str = redemptionOrder.pickUpCounterCode;
        }
        if ((i2 & 4) != 0) {
            str2 = redemptionOrder.pickUpNumber;
        }
        if ((i2 & 8) != 0) {
            str3 = redemptionOrder.validTillDatetime;
        }
        return redemptionOrder.copy(i, str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRedemptionStatus() {
        return this.redemptionStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPickUpCounterCode() {
        return this.pickUpCounterCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPickUpNumber() {
        return this.pickUpNumber;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getValidTillDatetime() {
        return this.validTillDatetime;
    }

    public final RedemptionOrder copy(@d(name = "redemptionStatus") int redemptionStatus, @d(name = "pickUpCounterCode") String pickUpCounterCode, @d(name = "pickUpNumber") String pickUpNumber, @d(name = "validTillDatetime") String validTillDatetime) {
        Intrinsics.checkNotNullParameter(validTillDatetime, "validTillDatetime");
        return new RedemptionOrder(redemptionStatus, pickUpCounterCode, pickUpNumber, validTillDatetime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RedemptionOrder)) {
            return false;
        }
        RedemptionOrder redemptionOrder = (RedemptionOrder) other;
        return this.redemptionStatus == redemptionOrder.redemptionStatus && Intrinsics.areEqual(this.pickUpCounterCode, redemptionOrder.pickUpCounterCode) && Intrinsics.areEqual(this.pickUpNumber, redemptionOrder.pickUpNumber) && Intrinsics.areEqual(this.validTillDatetime, redemptionOrder.validTillDatetime);
    }

    public final String getPickUpCounterCode() {
        return this.pickUpCounterCode;
    }

    public final String getPickUpNumber() {
        return this.pickUpNumber;
    }

    public final int getRedemptionStatus() {
        return this.redemptionStatus;
    }

    public final String getValidTillDatetime() {
        return this.validTillDatetime;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.redemptionStatus) * 31;
        String str = this.pickUpCounterCode;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.pickUpNumber;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.validTillDatetime.hashCode();
    }

    public String toString() {
        return "RedemptionOrder(redemptionStatus=" + this.redemptionStatus + ", pickUpCounterCode=" + this.pickUpCounterCode + ", pickUpNumber=" + this.pickUpNumber + ", validTillDatetime=" + this.validTillDatetime + ")";
    }

    public /* synthetic */ RedemptionOrder(int i, String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2, str3);
    }
}
