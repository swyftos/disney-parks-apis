package com.disney.wdpro.virtualqueue.service.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u00020\u00038F¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u00020\u00038F¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/virtualqueue/service/model/TripGuestOrderDetails;", "Ljava/io/Serializable;", "orderId", "", "orderItemId", "externalIdentifier", "Lcom/disney/wdpro/virtualqueue/service/model/TripGuestExternalIdentifier;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/virtualqueue/service/model/TripGuestExternalIdentifier;)V", "getOrderId", "()Ljava/lang/String;", "getOrderItemId", "getExternalIdentifier", "()Lcom/disney/wdpro/virtualqueue/service/model/TripGuestExternalIdentifier;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TripGuestOrderDetails implements Serializable {
    public static final int $stable = 0;

    @Nullable
    private final TripGuestExternalIdentifier externalIdentifier;

    @NotNull
    private final String orderId;

    @NotNull
    private final String orderItemId;

    public TripGuestOrderDetails() {
        this(null, null, null, 7, null);
    }

    @Nullable
    public final TripGuestExternalIdentifier getExternalIdentifier() {
        return this.externalIdentifier;
    }

    @NotNull
    public final String getOrderId() {
        String str = this.orderId;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getOrderItemId() {
        String str = this.orderItemId;
        return str == null ? "" : str;
    }

    public TripGuestOrderDetails(@NotNull String str, @NotNull String str2, @Nullable TripGuestExternalIdentifier tripGuestExternalIdentifier) {
        Intrinsics.checkNotNullParameter(str, "orderId");
        Intrinsics.checkNotNullParameter(str2, "orderItemId");
        this.orderId = str;
        this.orderItemId = str2;
        this.externalIdentifier = tripGuestExternalIdentifier;
    }

    public /* synthetic */ TripGuestOrderDetails(String str, String str2, TripGuestExternalIdentifier tripGuestExternalIdentifier, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? null : tripGuestExternalIdentifier);
    }
}
