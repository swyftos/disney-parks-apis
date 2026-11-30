package com.disney.wdpro.ma.orion.services.ea.models.response;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOrderDetailsResponse;", "", "orderId", "", "orderItemId", "externalIdentifier", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningGuestExternalIdentifier;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningGuestExternalIdentifier;)V", "getOrderId", "()Ljava/lang/String;", "getOrderItemId", "getExternalIdentifier", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningGuestExternalIdentifier;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningOrderDetailsResponse {

    @Nullable
    private final PlanningGuestExternalIdentifier externalIdentifier;

    @Nullable
    private final String orderId;

    @Nullable
    private final String orderItemId;

    public PlanningOrderDetailsResponse(@Nullable String str, @Nullable String str2, @Nullable PlanningGuestExternalIdentifier planningGuestExternalIdentifier) {
        this.orderId = str;
        this.orderItemId = str2;
        this.externalIdentifier = planningGuestExternalIdentifier;
    }

    public static /* synthetic */ PlanningOrderDetailsResponse copy$default(PlanningOrderDetailsResponse planningOrderDetailsResponse, String str, String str2, PlanningGuestExternalIdentifier planningGuestExternalIdentifier, int i, Object obj) {
        if ((i & 1) != 0) {
            str = planningOrderDetailsResponse.orderId;
        }
        if ((i & 2) != 0) {
            str2 = planningOrderDetailsResponse.orderItemId;
        }
        if ((i & 4) != 0) {
            planningGuestExternalIdentifier = planningOrderDetailsResponse.externalIdentifier;
        }
        return planningOrderDetailsResponse.copy(str, str2, planningGuestExternalIdentifier);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOrderItemId() {
        return this.orderItemId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PlanningGuestExternalIdentifier getExternalIdentifier() {
        return this.externalIdentifier;
    }

    @NotNull
    public final PlanningOrderDetailsResponse copy(@Nullable String orderId, @Nullable String orderItemId, @Nullable PlanningGuestExternalIdentifier externalIdentifier) {
        return new PlanningOrderDetailsResponse(orderId, orderItemId, externalIdentifier);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningOrderDetailsResponse)) {
            return false;
        }
        PlanningOrderDetailsResponse planningOrderDetailsResponse = (PlanningOrderDetailsResponse) other;
        return Intrinsics.areEqual(this.orderId, planningOrderDetailsResponse.orderId) && Intrinsics.areEqual(this.orderItemId, planningOrderDetailsResponse.orderItemId) && Intrinsics.areEqual(this.externalIdentifier, planningOrderDetailsResponse.externalIdentifier);
    }

    @Nullable
    public final PlanningGuestExternalIdentifier getExternalIdentifier() {
        return this.externalIdentifier;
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
        String str = this.orderId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.orderItemId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        PlanningGuestExternalIdentifier planningGuestExternalIdentifier = this.externalIdentifier;
        return iHashCode2 + (planningGuestExternalIdentifier != null ? planningGuestExternalIdentifier.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningOrderDetailsResponse(orderId=" + this.orderId + ", orderItemId=" + this.orderItemId + ", externalIdentifier=" + this.externalIdentifier + ")";
    }
}
