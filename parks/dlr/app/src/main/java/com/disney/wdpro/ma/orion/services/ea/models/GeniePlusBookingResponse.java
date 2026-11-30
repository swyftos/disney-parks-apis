package com.disney.wdpro.ma.orion.services.ea.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/GeniePlusBookingResponse;", "", "booking", "Lcom/disney/wdpro/ma/orion/services/ea/models/GeniePlusBooking;", "paymentUsed", "Lcom/disney/wdpro/ma/orion/services/ea/models/PaymentResponse;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/models/GeniePlusBooking;Lcom/disney/wdpro/ma/orion/services/ea/models/PaymentResponse;)V", "getBooking", "()Lcom/disney/wdpro/ma/orion/services/ea/models/GeniePlusBooking;", "getPaymentUsed", "()Lcom/disney/wdpro/ma/orion/services/ea/models/PaymentResponse;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GeniePlusBookingResponse {

    @NotNull
    private final GeniePlusBooking booking;

    @NotNull
    private final PaymentResponse paymentUsed;

    public GeniePlusBookingResponse(@NotNull GeniePlusBooking geniePlusBooking, @NotNull PaymentResponse paymentResponse) {
        Intrinsics.checkNotNullParameter(geniePlusBooking, "booking");
        Intrinsics.checkNotNullParameter(paymentResponse, "paymentUsed");
        this.booking = geniePlusBooking;
        this.paymentUsed = paymentResponse;
    }

    public static /* synthetic */ GeniePlusBookingResponse copy$default(GeniePlusBookingResponse geniePlusBookingResponse, GeniePlusBooking geniePlusBooking, PaymentResponse paymentResponse, int i, Object obj) {
        if ((i & 1) != 0) {
            geniePlusBooking = geniePlusBookingResponse.booking;
        }
        if ((i & 2) != 0) {
            paymentResponse = geniePlusBookingResponse.paymentUsed;
        }
        return geniePlusBookingResponse.copy(geniePlusBooking, paymentResponse);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GeniePlusBooking getBooking() {
        return this.booking;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PaymentResponse getPaymentUsed() {
        return this.paymentUsed;
    }

    @NotNull
    public final GeniePlusBookingResponse copy(@NotNull GeniePlusBooking booking, @NotNull PaymentResponse paymentUsed) {
        Intrinsics.checkNotNullParameter(booking, "booking");
        Intrinsics.checkNotNullParameter(paymentUsed, "paymentUsed");
        return new GeniePlusBookingResponse(booking, paymentUsed);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeniePlusBookingResponse)) {
            return false;
        }
        GeniePlusBookingResponse geniePlusBookingResponse = (GeniePlusBookingResponse) other;
        return Intrinsics.areEqual(this.booking, geniePlusBookingResponse.booking) && Intrinsics.areEqual(this.paymentUsed, geniePlusBookingResponse.paymentUsed);
    }

    @NotNull
    public final GeniePlusBooking getBooking() {
        return this.booking;
    }

    @NotNull
    public final PaymentResponse getPaymentUsed() {
        return this.paymentUsed;
    }

    public int hashCode() {
        return (this.booking.hashCode() * 31) + this.paymentUsed.hashCode();
    }

    @NotNull
    public String toString() {
        return "GeniePlusBookingResponse(booking=" + this.booking + ", paymentUsed=" + this.paymentUsed + ")";
    }
}
