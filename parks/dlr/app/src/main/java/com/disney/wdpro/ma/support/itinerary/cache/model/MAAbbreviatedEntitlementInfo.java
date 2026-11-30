package com.disney.wdpro.ma.support.itinerary.cache.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/support/itinerary/cache/model/MAAbbreviatedEntitlementInfo;", "", "loggedInGuestId", "", "ownerId", "modifiable", "", "cancelable", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "getLoggedInGuestId", "()Ljava/lang/String;", "getOwnerId", "getModifiable", "()Z", "getCancelable", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "ma-itinerary_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAAbbreviatedEntitlementInfo {
    private final boolean cancelable;

    @Nullable
    private final String loggedInGuestId;
    private final boolean modifiable;

    @Nullable
    private final String ownerId;

    public MAAbbreviatedEntitlementInfo(@Nullable String str, @Nullable String str2, boolean z, boolean z2) {
        this.loggedInGuestId = str;
        this.ownerId = str2;
        this.modifiable = z;
        this.cancelable = z2;
    }

    public static /* synthetic */ MAAbbreviatedEntitlementInfo copy$default(MAAbbreviatedEntitlementInfo mAAbbreviatedEntitlementInfo, String str, String str2, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mAAbbreviatedEntitlementInfo.loggedInGuestId;
        }
        if ((i & 2) != 0) {
            str2 = mAAbbreviatedEntitlementInfo.ownerId;
        }
        if ((i & 4) != 0) {
            z = mAAbbreviatedEntitlementInfo.modifiable;
        }
        if ((i & 8) != 0) {
            z2 = mAAbbreviatedEntitlementInfo.cancelable;
        }
        return mAAbbreviatedEntitlementInfo.copy(str, str2, z, z2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLoggedInGuestId() {
        return this.loggedInGuestId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOwnerId() {
        return this.ownerId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getModifiable() {
        return this.modifiable;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getCancelable() {
        return this.cancelable;
    }

    @NotNull
    public final MAAbbreviatedEntitlementInfo copy(@Nullable String loggedInGuestId, @Nullable String ownerId, boolean modifiable, boolean cancelable) {
        return new MAAbbreviatedEntitlementInfo(loggedInGuestId, ownerId, modifiable, cancelable);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAAbbreviatedEntitlementInfo)) {
            return false;
        }
        MAAbbreviatedEntitlementInfo mAAbbreviatedEntitlementInfo = (MAAbbreviatedEntitlementInfo) other;
        return Intrinsics.areEqual(this.loggedInGuestId, mAAbbreviatedEntitlementInfo.loggedInGuestId) && Intrinsics.areEqual(this.ownerId, mAAbbreviatedEntitlementInfo.ownerId) && this.modifiable == mAAbbreviatedEntitlementInfo.modifiable && this.cancelable == mAAbbreviatedEntitlementInfo.cancelable;
    }

    public final boolean getCancelable() {
        return this.cancelable;
    }

    @Nullable
    public final String getLoggedInGuestId() {
        return this.loggedInGuestId;
    }

    public final boolean getModifiable() {
        return this.modifiable;
    }

    @Nullable
    public final String getOwnerId() {
        return this.ownerId;
    }

    public int hashCode() {
        String str = this.loggedInGuestId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.ownerId;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.modifiable)) * 31) + Boolean.hashCode(this.cancelable);
    }

    @NotNull
    public String toString() {
        return "MAAbbreviatedEntitlementInfo(loggedInGuestId=" + this.loggedInGuestId + ", ownerId=" + this.ownerId + ", modifiable=" + this.modifiable + ", cancelable=" + this.cancelable + ")";
    }
}
