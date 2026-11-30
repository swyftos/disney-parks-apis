package com.disney.wdpro.sag.data.service.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/sag/data/service/model/CancelOrderRequest;", "", "orderId", "", "appSessionId", "appClientId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getOrderId", "()Ljava/lang/String;", "getAppSessionId", "getAppClientId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class CancelOrderRequest {
    public static final int $stable = 0;

    @NotNull
    private final String appClientId;

    @NotNull
    private final String appSessionId;

    @NotNull
    private final String orderId;

    public CancelOrderRequest(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "orderId");
        Intrinsics.checkNotNullParameter(str2, "appSessionId");
        Intrinsics.checkNotNullParameter(str3, "appClientId");
        this.orderId = str;
        this.appSessionId = str2;
        this.appClientId = str3;
    }

    public static /* synthetic */ CancelOrderRequest copy$default(CancelOrderRequest cancelOrderRequest, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cancelOrderRequest.orderId;
        }
        if ((i & 2) != 0) {
            str2 = cancelOrderRequest.appSessionId;
        }
        if ((i & 4) != 0) {
            str3 = cancelOrderRequest.appClientId;
        }
        return cancelOrderRequest.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAppSessionId() {
        return this.appSessionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAppClientId() {
        return this.appClientId;
    }

    @NotNull
    public final CancelOrderRequest copy(@NotNull String orderId, @NotNull String appSessionId, @NotNull String appClientId) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(appSessionId, "appSessionId");
        Intrinsics.checkNotNullParameter(appClientId, "appClientId");
        return new CancelOrderRequest(orderId, appSessionId, appClientId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CancelOrderRequest)) {
            return false;
        }
        CancelOrderRequest cancelOrderRequest = (CancelOrderRequest) other;
        return Intrinsics.areEqual(this.orderId, cancelOrderRequest.orderId) && Intrinsics.areEqual(this.appSessionId, cancelOrderRequest.appSessionId) && Intrinsics.areEqual(this.appClientId, cancelOrderRequest.appClientId);
    }

    @NotNull
    public final String getAppClientId() {
        return this.appClientId;
    }

    @NotNull
    public final String getAppSessionId() {
        return this.appSessionId;
    }

    @NotNull
    public final String getOrderId() {
        return this.orderId;
    }

    public int hashCode() {
        return (((this.orderId.hashCode() * 31) + this.appSessionId.hashCode()) * 31) + this.appClientId.hashCode();
    }

    @NotNull
    public String toString() {
        return "CancelOrderRequest(orderId=" + this.orderId + ", appSessionId=" + this.appSessionId + ", appClientId=" + this.appClientId + ")";
    }
}
