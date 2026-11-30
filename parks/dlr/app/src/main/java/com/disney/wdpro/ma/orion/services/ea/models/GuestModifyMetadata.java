package com.disney.wdpro.ma.orion.services.ea.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/GuestModifyMetadata;", "", "guestId", "", "entitlementId", "orderId", "orderItemId", "externalIdentifier", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningGuestExternalIdentifier;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningGuestExternalIdentifier;)V", "getGuestId", "()Ljava/lang/String;", "getEntitlementId", "getOrderId", "getOrderItemId", "getExternalIdentifier", "()Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningGuestExternalIdentifier;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GuestModifyMetadata {

    @NotNull
    private final String entitlementId;

    @NotNull
    private final PlanningGuestExternalIdentifier externalIdentifier;

    @NotNull
    private final String guestId;

    @NotNull
    private final String orderId;

    @NotNull
    private final String orderItemId;

    public GuestModifyMetadata(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull PlanningGuestExternalIdentifier planningGuestExternalIdentifier) {
        Intrinsics.checkNotNullParameter(str, "guestId");
        Intrinsics.checkNotNullParameter(str2, "entitlementId");
        Intrinsics.checkNotNullParameter(str3, "orderId");
        Intrinsics.checkNotNullParameter(str4, "orderItemId");
        Intrinsics.checkNotNullParameter(planningGuestExternalIdentifier, "externalIdentifier");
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

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGuestId() {
        return this.guestId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEntitlementId() {
        return this.entitlementId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOrderItemId() {
        return this.orderItemId;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PlanningGuestExternalIdentifier getExternalIdentifier() {
        return this.externalIdentifier;
    }

    @NotNull
    public final GuestModifyMetadata copy(@NotNull String guestId, @NotNull String entitlementId, @NotNull String orderId, @NotNull String orderItemId, @NotNull PlanningGuestExternalIdentifier externalIdentifier) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(entitlementId, "entitlementId");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(orderItemId, "orderItemId");
        Intrinsics.checkNotNullParameter(externalIdentifier, "externalIdentifier");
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

    @NotNull
    public final String getEntitlementId() {
        return this.entitlementId;
    }

    @NotNull
    public final PlanningGuestExternalIdentifier getExternalIdentifier() {
        return this.externalIdentifier;
    }

    @NotNull
    public final String getGuestId() {
        return this.guestId;
    }

    @NotNull
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    public final String getOrderItemId() {
        return this.orderItemId;
    }

    public int hashCode() {
        return (((((((this.guestId.hashCode() * 31) + this.entitlementId.hashCode()) * 31) + this.orderId.hashCode()) * 31) + this.orderItemId.hashCode()) * 31) + this.externalIdentifier.hashCode();
    }

    @NotNull
    public String toString() {
        return "GuestModifyMetadata(guestId=" + this.guestId + ", entitlementId=" + this.entitlementId + ", orderId=" + this.orderId + ", orderItemId=" + this.orderItemId + ", externalIdentifier=" + this.externalIdentifier + ")";
    }
}
