package com.disney.commerce.hkdlcommercelib.domain.entity;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/entity/AvailabilityStatus;", C4Constants.LogDomain.DEFAULT, "availableForDisplay", C4Constants.LogDomain.DEFAULT, "availableForSale", "availableForFulfill", "<init>", "(ZZZ)V", "getAvailableForDisplay", "()Z", "getAvailableForSale", "getAvailableForFulfill", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class AvailabilityStatus {
    public static final int $stable = 0;
    private final boolean availableForDisplay;
    private final boolean availableForFulfill;
    private final boolean availableForSale;

    public AvailabilityStatus(boolean z, boolean z2, boolean z3) {
        this.availableForDisplay = z;
        this.availableForSale = z2;
        this.availableForFulfill = z3;
    }

    public static /* synthetic */ AvailabilityStatus copy$default(AvailabilityStatus availabilityStatus, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = availabilityStatus.availableForDisplay;
        }
        if ((i & 2) != 0) {
            z2 = availabilityStatus.availableForSale;
        }
        if ((i & 4) != 0) {
            z3 = availabilityStatus.availableForFulfill;
        }
        return availabilityStatus.copy(z, z2, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getAvailableForDisplay() {
        return this.availableForDisplay;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getAvailableForSale() {
        return this.availableForSale;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getAvailableForFulfill() {
        return this.availableForFulfill;
    }

    public final AvailabilityStatus copy(boolean availableForDisplay, boolean availableForSale, boolean availableForFulfill) {
        return new AvailabilityStatus(availableForDisplay, availableForSale, availableForFulfill);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AvailabilityStatus)) {
            return false;
        }
        AvailabilityStatus availabilityStatus = (AvailabilityStatus) other;
        return this.availableForDisplay == availabilityStatus.availableForDisplay && this.availableForSale == availabilityStatus.availableForSale && this.availableForFulfill == availabilityStatus.availableForFulfill;
    }

    public final boolean getAvailableForDisplay() {
        return this.availableForDisplay;
    }

    public final boolean getAvailableForFulfill() {
        return this.availableForFulfill;
    }

    public final boolean getAvailableForSale() {
        return this.availableForSale;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.availableForDisplay) * 31) + Boolean.hashCode(this.availableForSale)) * 31) + Boolean.hashCode(this.availableForFulfill);
    }

    public String toString() {
        return "AvailabilityStatus(availableForDisplay=" + this.availableForDisplay + ", availableForSale=" + this.availableForSale + ", availableForFulfill=" + this.availableForFulfill + ")";
    }
}
