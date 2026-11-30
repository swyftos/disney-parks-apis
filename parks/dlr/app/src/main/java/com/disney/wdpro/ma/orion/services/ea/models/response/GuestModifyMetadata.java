package com.disney.wdpro.ma.orion.services.ea.models.response;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/GuestModifyMetadata;", "", "guestId", "", "entitlementId", "orderId", "orderItemId", "externalIdentifier", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningGuestExternalIdentifier;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningGuestExternalIdentifier;)V", "getGuestId", "()Ljava/lang/String;", "getEntitlementId", "getOrderId", "getOrderItemId", "getExternalIdentifier", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningGuestExternalIdentifier;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GuestModifyMetadata {

    @Nullable
    private final String entitlementId;

    @Nullable
    private final PlanningGuestExternalIdentifier externalIdentifier;

    @Nullable
    private final String guestId;

    @Nullable
    private final String orderId;

    @Nullable
    private final String orderItemId;

    public GuestModifyMetadata(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable PlanningGuestExternalIdentifier planningGuestExternalIdentifier) {
        this.guestId = str;
        this.entitlementId = str2;
        this.orderId = str3;
        this.orderItemId = str4;
        this.externalIdentifier = planningGuestExternalIdentifier;
    }

    public static /* synthetic */ GuestModifyMetadata copy$default(GuestModifyMetadata guestModifyMetadata, String str, String str2, String str3, String str4, PlanningGuestExternalIdentifier planningGuestExternalIdentifier, int i, Object obj) {
        if ((i & 1) != 0) {
            str = guestModifyMetadata.guestId;
        }
        if ((i & 2) != 0) {
            str2 = guestModifyMetadata.entitlementId;
        }
        if ((i & 4) != 0) {
            str3 = guestModifyMetadata.orderId;
        }
        if ((i & 8) != 0) {
            str4 = guestModifyMetadata.orderItemId;
        }
        if ((i & 16) != 0) {
            planningGuestExternalIdentifier = guestModifyMetadata.externalIdentifier;
        }
        PlanningGuestExternalIdentifier planningGuestExternalIdentifier2 = planningGuestExternalIdentifier;
        String str5 = str3;
        return guestModifyMetadata.copy(str, str2, str5, str4, planningGuestExternalIdentifier2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGuestId() {
        return this.guestId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEntitlementId() {
        return this.entitlementId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOrderItemId() {
        return this.orderItemId;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PlanningGuestExternalIdentifier getExternalIdentifier() {
        return this.externalIdentifier;
    }

    @NotNull
    public final GuestModifyMetadata copy(@Nullable String guestId, @Nullable String entitlementId, @Nullable String orderId, @Nullable String orderItemId, @Nullable PlanningGuestExternalIdentifier externalIdentifier) {
        return new GuestModifyMetadata(guestId, entitlementId, orderId, orderItemId, externalIdentifier);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuestModifyMetadata)) {
            return false;
        }
        GuestModifyMetadata guestModifyMetadata = (GuestModifyMetadata) other;
        return Intrinsics.areEqual(this.guestId, guestModifyMetadata.guestId) && Intrinsics.areEqual(this.entitlementId, guestModifyMetadata.entitlementId) && Intrinsics.areEqual(this.orderId, guestModifyMetadata.orderId) && Intrinsics.areEqual(this.orderItemId, guestModifyMetadata.orderItemId) && Intrinsics.areEqual(this.externalIdentifier, guestModifyMetadata.externalIdentifier);
    }

    @Nullable
    public final String getEntitlementId() {
        return this.entitlementId;
    }

    @Nullable
    public final PlanningGuestExternalIdentifier getExternalIdentifier() {
        return this.externalIdentifier;
    }

    @Nullable
    public final String getGuestId() {
        return this.guestId;
    }

    @Nullable
    public final String getOrderId() {
        return this.orderId;
    }

    @Nullable
    public final String getOrderItemId() {
        return this.orderItemId;
    }

    public int hashCode() {
        String str = this.guestId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.entitlementId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.orderId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.orderItemId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        PlanningGuestExternalIdentifier planningGuestExternalIdentifier = this.externalIdentifier;
        return iHashCode4 + (planningGuestExternalIdentifier != null ? planningGuestExternalIdentifier.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GuestModifyMetadata(guestId=" + this.guestId + ", entitlementId=" + this.entitlementId + ", orderId=" + this.orderId + ", orderItemId=" + this.orderItemId + ", externalIdentifier=" + this.externalIdentifier + ")";
    }
}
