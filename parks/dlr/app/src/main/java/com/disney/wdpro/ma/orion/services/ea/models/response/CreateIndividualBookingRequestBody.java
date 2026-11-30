package com.disney.wdpro.ma.orion.services.ea.models.response;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/CreateIndividualBookingRequestBody;", "", "basketId", "", "orderId", "paymentClientId", "paymentSessionToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBasketId", "()Ljava/lang/String;", "getOrderId", "getPaymentClientId", "getPaymentSessionToken", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CreateIndividualBookingRequestBody {

    @Nullable
    private final String basketId;

    @Nullable
    private final String orderId;

    @Nullable
    private final String paymentClientId;

    @Nullable
    private final String paymentSessionToken;

    public CreateIndividualBookingRequestBody(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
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

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBasketId() {
        return this.basketId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPaymentClientId() {
        return this.paymentClientId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPaymentSessionToken() {
        return this.paymentSessionToken;
    }

    @NotNull
    public final CreateIndividualBookingRequestBody copy(@Nullable String basketId, @Nullable String orderId, @Nullable String paymentClientId, @Nullable String paymentSessionToken) {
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

    @Nullable
    public final String getBasketId() {
        return this.basketId;
    }

    @Nullable
    public final String getOrderId() {
        return this.orderId;
    }

    @Nullable
    public final String getPaymentClientId() {
        return this.paymentClientId;
    }

    @Nullable
    public final String getPaymentSessionToken() {
        return this.paymentSessionToken;
    }

    public int hashCode() {
        String str = this.basketId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.orderId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.paymentClientId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.paymentSessionToken;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CreateIndividualBookingRequestBody(basketId=" + this.basketId + ", orderId=" + this.orderId + ", paymentClientId=" + this.paymentClientId + ", paymentSessionToken=" + this.paymentSessionToken + ")";
    }
}
