package com.disney.wdpro.ma.orion.services.ea.models.response;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/BookingResponse;", "", "booking", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/Booking;", "paymentUsed", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PaymentResponse;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/models/response/Booking;Lcom/disney/wdpro/ma/orion/services/ea/models/response/PaymentResponse;)V", "getBooking", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/Booking;", "getPaymentUsed", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/PaymentResponse;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BookingResponse {

    @Nullable
    private final Booking booking;

    @Nullable
    private final PaymentResponse paymentUsed;

    public BookingResponse(@Nullable Booking booking, @Nullable PaymentResponse paymentResponse) {
        this.booking = booking;
        this.paymentUsed = paymentResponse;
    }

    public static /* synthetic */ BookingResponse copy$default(BookingResponse bookingResponse, Booking booking, PaymentResponse paymentResponse, int i, Object obj) {
        if ((i & 1) != 0) {
            booking = bookingResponse.booking;
        }
        if ((i & 2) != 0) {
            paymentResponse = bookingResponse.paymentUsed;
        }
        return bookingResponse.copy(booking, paymentResponse);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Booking getBooking() {
        return this.booking;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PaymentResponse getPaymentUsed() {
        return this.paymentUsed;
    }

    @NotNull
    public final BookingResponse copy(@Nullable Booking booking, @Nullable PaymentResponse paymentUsed) {
        return new BookingResponse(booking, paymentUsed);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingResponse)) {
            return false;
        }
        BookingResponse bookingResponse = (BookingResponse) other;
        return Intrinsics.areEqual(this.booking, bookingResponse.booking) && Intrinsics.areEqual(this.paymentUsed, bookingResponse.paymentUsed);
    }

    @Nullable
    public final Booking getBooking() {
        return this.booking;
    }

    @Nullable
    public final PaymentResponse getPaymentUsed() {
        return this.paymentUsed;
    }

    public int hashCode() {
        Booking booking = this.booking;
        int iHashCode = (booking == null ? 0 : booking.hashCode()) * 31;
        PaymentResponse paymentResponse = this.paymentUsed;
        return iHashCode + (paymentResponse != null ? paymentResponse.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BookingResponse(booking=" + this.booking + ", paymentUsed=" + this.paymentUsed + ")";
    }
}
