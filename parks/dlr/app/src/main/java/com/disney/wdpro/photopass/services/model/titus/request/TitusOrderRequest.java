package com.disney.wdpro.photopass.services.model.titus.request;

import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/titus/request/TitusOrderRequest;", "", "orderId", "", "totalAmount", "", "chargeAmount", "currency", "<init>", "(Ljava/lang/String;FFLjava/lang/String;)V", "getOrderId", "()Ljava/lang/String;", "getTotalAmount", "()F", "getChargeAmount", "getCurrency", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class TitusOrderRequest {
    private final float chargeAmount;

    @NotNull
    private final String currency;

    @NotNull
    private final String orderId;
    private final float totalAmount;

    public TitusOrderRequest(@NotNull String str, float f, float f2, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "orderId");
        Intrinsics.checkNotNullParameter(str2, "currency");
        this.orderId = str;
        this.totalAmount = f;
        this.chargeAmount = f2;
        this.currency = str2;
    }

    public static /* synthetic */ TitusOrderRequest copy$default(TitusOrderRequest titusOrderRequest, String str, float f, float f2, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = titusOrderRequest.orderId;
        }
        if ((i & 2) != 0) {
            f = titusOrderRequest.totalAmount;
        }
        if ((i & 4) != 0) {
            f2 = titusOrderRequest.chargeAmount;
        }
        if ((i & 8) != 0) {
            str2 = titusOrderRequest.currency;
        }
        return titusOrderRequest.copy(str, f, f2, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getTotalAmount() {
        return this.totalAmount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getChargeAmount() {
        return this.chargeAmount;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    @NotNull
    public final TitusOrderRequest copy(@NotNull String orderId, float totalAmount, float chargeAmount, @NotNull String currency) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(currency, "currency");
        return new TitusOrderRequest(orderId, totalAmount, chargeAmount, currency);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TitusOrderRequest)) {
            return false;
        }
        TitusOrderRequest titusOrderRequest = (TitusOrderRequest) other;
        return Intrinsics.areEqual(this.orderId, titusOrderRequest.orderId) && Float.compare(this.totalAmount, titusOrderRequest.totalAmount) == 0 && Float.compare(this.chargeAmount, titusOrderRequest.chargeAmount) == 0 && Intrinsics.areEqual(this.currency, titusOrderRequest.currency);
    }

    public final float getChargeAmount() {
        return this.chargeAmount;
    }

    @NotNull
    public final String getCurrency() {
        return this.currency;
    }

    @NotNull
    public final String getOrderId() {
        return this.orderId;
    }

    public final float getTotalAmount() {
        return this.totalAmount;
    }

    public int hashCode() {
        return (((((this.orderId.hashCode() * 31) + Float.hashCode(this.totalAmount)) * 31) + Float.hashCode(this.chargeAmount)) * 31) + this.currency.hashCode();
    }

    @NotNull
    public String toString() {
        return "TitusOrderRequest(orderId=" + this.orderId + ", totalAmount=" + this.totalAmount + ", chargeAmount=" + this.chargeAmount + ", currency=" + this.currency + ")";
    }
}
