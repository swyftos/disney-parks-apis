package com.disney.wdpro.ma.orion.services.ea.models.response;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningEntitlementGuest;", "", "entitlementId", "", "guestId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getEntitlementId", "()Ljava/lang/String;", "getGuestId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningEntitlementGuest {

    @Nullable
    private final String entitlementId;

    @Nullable
    private final String guestId;

    public PlanningEntitlementGuest(@Nullable String str, @Nullable String str2) {
        this.entitlementId = str;
        this.guestId = str2;
    }

    public static /* synthetic */ PlanningEntitlementGuest copy$default(PlanningEntitlementGuest planningEntitlementGuest, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = planningEntitlementGuest.entitlementId;
        }
        if ((i & 2) != 0) {
            str2 = planningEntitlementGuest.guestId;
        }
        return planningEntitlementGuest.copy(str, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEntitlementId() {
        return this.entitlementId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGuestId() {
        return this.guestId;
    }

    @NotNull
    public final PlanningEntitlementGuest copy(@Nullable String entitlementId, @Nullable String guestId) {
        return new PlanningEntitlementGuest(entitlementId, guestId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningEntitlementGuest)) {
            return false;
        }
        PlanningEntitlementGuest planningEntitlementGuest = (PlanningEntitlementGuest) other;
        return Intrinsics.areEqual(this.entitlementId, planningEntitlementGuest.entitlementId) && Intrinsics.areEqual(this.guestId, planningEntitlementGuest.guestId);
    }

    @Nullable
    public final String getEntitlementId() {
        return this.entitlementId;
    }

    @Nullable
    public final String getGuestId() {
        return this.guestId;
    }

    public int hashCode() {
        String str = this.entitlementId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.guestId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningEntitlementGuest(entitlementId=" + this.entitlementId + ", guestId=" + this.guestId + ")";
    }
}
