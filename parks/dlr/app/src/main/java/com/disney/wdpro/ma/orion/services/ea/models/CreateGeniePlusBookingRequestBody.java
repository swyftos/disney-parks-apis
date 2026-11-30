package com.disney.wdpro.ma.orion.services.ea.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/CreateGeniePlusBookingRequestBody;", "", "orderId", "", "paymentClientId", "paymentSessionToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getOrderId", "()Ljava/lang/String;", "getPaymentClientId", "getPaymentSessionToken", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CreateGeniePlusBookingRequestBody {

    @NotNull
    private final String orderId;

    @NotNull
    private final String paymentClientId;

    @NotNull
    private final String paymentSessionToken;

    public CreateGeniePlusBookingRequestBody(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "orderId");
        Intrinsics.checkNotNullParameter(str2, "paymentClientId");
        Intrinsics.checkNotNullParameter(str3, "paymentSessionToken");
        this.orderId = str;
        this.paymentClientId = str2;
        this.paymentSessionToken = str3;
    }

    public static /* synthetic */ CreateGeniePlusBookingRequestBody copy$default(CreateGeniePlusBookingRequestBody createGeniePlusBookingRequestBody, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = createGeniePlusBookingRequestBody.orderId;
        }
        if ((i & 2) != 0) {
            str2 = createGeniePlusBookingRequestBody.paymentClientId;
        }
        if ((i & 4) != 0) {
            str3 = createGeniePlusBookingRequestBody.paymentSessionToken;
        }
        return createGeniePlusBookingRequestBody.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPaymentClientId() {
        return this.paymentClientId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPaymentSessionToken() {
        return this.paymentSessionToken;
    }

    @NotNull
    public final CreateGeniePlusBookingRequestBody copy(@NotNull String orderId, @NotNull String paymentClientId, @NotNull String paymentSessionToken) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(paymentClientId, "paymentClientId");
        Intrinsics.checkNotNullParameter(paymentSessionToken, "paymentSessionToken");
        return new CreateGeniePlusBookingRequestBody(orderId, paymentClientId, paymentSessionToken);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateGeniePlusBookingRequestBody)) {
            return false;
        }
        CreateGeniePlusBookingRequestBody createGeniePlusBookingRequestBody = (CreateGeniePlusBookingRequestBody) other;
        return Intrinsics.areEqual(this.orderId, createGeniePlusBookingRequestBody.orderId) && Intrinsics.areEqual(this.paymentClientId, createGeniePlusBookingRequestBody.paymentClientId) && Intrinsics.areEqual(this.paymentSessionToken, createGeniePlusBookingRequestBody.paymentSessionToken);
    }

    @NotNull
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    public final String getPaymentClientId() {
        return this.paymentClientId;
    }

    @NotNull
    public final String getPaymentSessionToken() {
        return this.paymentSessionToken;
    }

    public int hashCode() {
        return (((this.orderId.hashCode() * 31) + this.paymentClientId.hashCode()) * 31) + this.paymentSessionToken.hashCode();
    }

    @NotNull
    public String toString() {
        return "CreateGeniePlusBookingRequestBody(orderId=" + this.orderId + ", paymentClientId=" + this.paymentClientId + ", paymentSessionToken=" + this.paymentSessionToken + ")";
    }
}
