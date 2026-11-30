package com.disney.wdpro.ma.orion.services.ea.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PaymentDetails;", "", "paymentClientId", "", "paymentSessionToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPaymentClientId", "()Ljava/lang/String;", "getPaymentSessionToken", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PaymentDetails {

    @NotNull
    private final String paymentClientId;

    @NotNull
    private final String paymentSessionToken;

    public PaymentDetails(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "paymentClientId");
        Intrinsics.checkNotNullParameter(str2, "paymentSessionToken");
        this.paymentClientId = str;
        this.paymentSessionToken = str2;
    }

    public static /* synthetic */ PaymentDetails copy$default(PaymentDetails paymentDetails, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = paymentDetails.paymentClientId;
        }
        if ((i & 2) != 0) {
            str2 = paymentDetails.paymentSessionToken;
        }
        return paymentDetails.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPaymentClientId() {
        return this.paymentClientId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPaymentSessionToken() {
        return this.paymentSessionToken;
    }

    @NotNull
    public final PaymentDetails copy(@NotNull String paymentClientId, @NotNull String paymentSessionToken) {
        Intrinsics.checkNotNullParameter(paymentClientId, "paymentClientId");
        Intrinsics.checkNotNullParameter(paymentSessionToken, "paymentSessionToken");
        return new PaymentDetails(paymentClientId, paymentSessionToken);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentDetails)) {
            return false;
        }
        PaymentDetails paymentDetails = (PaymentDetails) other;
        return Intrinsics.areEqual(this.paymentClientId, paymentDetails.paymentClientId) && Intrinsics.areEqual(this.paymentSessionToken, paymentDetails.paymentSessionToken);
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
        return (this.paymentClientId.hashCode() * 31) + this.paymentSessionToken.hashCode();
    }

    @NotNull
    public String toString() {
        return "PaymentDetails(paymentClientId=" + this.paymentClientId + ", paymentSessionToken=" + this.paymentSessionToken + ")";
    }
}
