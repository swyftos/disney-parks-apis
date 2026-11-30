package com.disney.wdpro.ma.orion.services.ea.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/CreateIndividualBookingRequestBody;", "", "basketId", "", "orderId", "paymentClientId", "paymentSessionToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBasketId", "()Ljava/lang/String;", "getOrderId", "getPaymentClientId", "getPaymentSessionToken", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CreateIndividualBookingRequestBody {

    @NotNull
    private final String basketId;

    @NotNull
    private final String orderId;

    @NotNull
    private final String paymentClientId;

    @NotNull
    private final String paymentSessionToken;

    public CreateIndividualBookingRequestBody(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "basketId");
        Intrinsics.checkNotNullParameter(str2, "orderId");
        Intrinsics.checkNotNullParameter(str3, "paymentClientId");
        Intrinsics.checkNotNullParameter(str4, "paymentSessionToken");
        this.basketId = str;
        this.orderId = str2;
        this.paymentClientId = str3;
        this.paymentSessionToken = str4;
    }

    public static /* synthetic */ CreateIndividualBookingRequestBody copy$default(CreateIndividualBookingRequestBody createIndividualBookingRequestBody, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = createIndividualBookingRequestBody.basketId;
        }
        if ((i & 2) != 0) {
            str2 = createIndividualBookingRequestBody.orderId;
        }
        if ((i & 4) != 0) {
            str3 = createIndividualBookingRequestBody.paymentClientId;
        }
        if ((i & 8) != 0) {
            str4 = createIndividualBookingRequestBody.paymentSessionToken;
        }
        return createIndividualBookingRequestBody.copy(str, str2, str3, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBasketId() {
        return this.basketId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPaymentClientId() {
        return this.paymentClientId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPaymentSessionToken() {
        return this.paymentSessionToken;
    }

    @NotNull
    public final CreateIndividualBookingRequestBody copy(@NotNull String basketId, @NotNull String orderId, @NotNull String paymentClientId, @NotNull String paymentSessionToken) {
        Intrinsics.checkNotNullParameter(basketId, "basketId");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(paymentClientId, "paymentClientId");
        Intrinsics.checkNotNullParameter(paymentSessionToken, "paymentSessionToken");
        return new CreateIndividualBookingRequestBody(basketId, orderId, paymentClientId, paymentSessionToken);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateIndividualBookingRequestBody)) {
            return false;
        }
        CreateIndividualBookingRequestBody createIndividualBookingRequestBody = (CreateIndividualBookingRequestBody) other;
        return Intrinsics.areEqual(this.basketId, createIndividualBookingRequestBody.basketId) && Intrinsics.areEqual(this.orderId, createIndividualBookingRequestBody.orderId) && Intrinsics.areEqual(this.paymentClientId, createIndividualBookingRequestBody.paymentClientId) && Intrinsics.areEqual(this.paymentSessionToken, createIndividualBookingRequestBody.paymentSessionToken);
    }

    @NotNull
    public final String getBasketId() {
        return this.basketId;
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
        return (((((this.basketId.hashCode() * 31) + this.orderId.hashCode()) * 31) + this.paymentClientId.hashCode()) * 31) + this.paymentSessionToken.hashCode();
    }

    @NotNull
    public String toString() {
        return "CreateIndividualBookingRequestBody(basketId=" + this.basketId + ", orderId=" + this.orderId + ", paymentClientId=" + this.paymentClientId + ", paymentSessionToken=" + this.paymentSessionToken + ")";
    }
}
