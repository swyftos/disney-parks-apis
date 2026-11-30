package com.disney.wdpro.ma.orion.services.ea.client.ordersv2;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/client/ordersv2/DeleteOrderItemV2Payload;", "", "pathParameters", "Lcom/disney/wdpro/ma/orion/services/ea/client/ordersv2/DeleteOrderItemV2Payload$PathParameters;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/client/ordersv2/DeleteOrderItemV2Payload$PathParameters;)V", "getPathParameters", "()Lcom/disney/wdpro/ma/orion/services/ea/client/ordersv2/DeleteOrderItemV2Payload$PathParameters;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "PathParameters", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DeleteOrderItemV2Payload {

    @NotNull
    private final PathParameters pathParameters;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/client/ordersv2/DeleteOrderItemV2Payload$PathParameters;", "", "orderId", "", "orderItemId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getOrderId", "()Ljava/lang/String;", "getOrderItemId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PathParameters {

        @NotNull
        private final String orderId;

        @NotNull
        private final String orderItemId;

        public PathParameters(@NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, "orderId");
            Intrinsics.checkNotNullParameter(str2, "orderItemId");
            this.orderId = str;
            this.orderItemId = str2;
        }

        public static /* synthetic */ PathParameters copy$default(PathParameters pathParameters, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = pathParameters.orderId;
            }
            if ((i & 2) != 0) {
                str2 = pathParameters.orderItemId;
            }
            return pathParameters.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOrderId() {
            return this.orderId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getOrderItemId() {
            return this.orderItemId;
        }

        @NotNull
        public final PathParameters copy(@NotNull String orderId, @NotNull String orderItemId) {
            Intrinsics.checkNotNullParameter(orderId, "orderId");
            Intrinsics.checkNotNullParameter(orderItemId, "orderItemId");
            return new PathParameters(orderId, orderItemId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PathParameters)) {
                return false;
            }
            PathParameters pathParameters = (PathParameters) other;
            return Intrinsics.areEqual(this.orderId, pathParameters.orderId) && Intrinsics.areEqual(this.orderItemId, pathParameters.orderItemId);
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
            return (this.orderId.hashCode() * 31) + this.orderItemId.hashCode();
        }

        @NotNull
        public String toString() {
            return "PathParameters(orderId=" + this.orderId + ", orderItemId=" + this.orderItemId + ")";
        }
    }

    public DeleteOrderItemV2Payload(@NotNull PathParameters pathParameters) {
        Intrinsics.checkNotNullParameter(pathParameters, "pathParameters");
        this.pathParameters = pathParameters;
    }

    public static /* synthetic */ DeleteOrderItemV2Payload copy$default(DeleteOrderItemV2Payload deleteOrderItemV2Payload, PathParameters pathParameters, int i, Object obj) {
        if ((i & 1) != 0) {
            pathParameters = deleteOrderItemV2Payload.pathParameters;
        }
        return deleteOrderItemV2Payload.copy(pathParameters);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PathParameters getPathParameters() {
        return this.pathParameters;
    }

    @NotNull
    public final DeleteOrderItemV2Payload copy(@NotNull PathParameters pathParameters) {
        Intrinsics.checkNotNullParameter(pathParameters, "pathParameters");
        return new DeleteOrderItemV2Payload(pathParameters);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DeleteOrderItemV2Payload) && Intrinsics.areEqual(this.pathParameters, ((DeleteOrderItemV2Payload) other).pathParameters);
    }

    @NotNull
    public final PathParameters getPathParameters() {
        return this.pathParameters;
    }

    public int hashCode() {
        return this.pathParameters.hashCode();
    }

    @NotNull
    public String toString() {
        return "DeleteOrderItemV2Payload(pathParameters=" + this.pathParameters + ")";
    }
}
