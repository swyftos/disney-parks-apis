package com.disney.wdpro.ma.orion.domain.repositories.entitlement.mapper;

import com.disney.wdpro.ma.orion.domain.repositories.entitlement.OrionCreateBookingModel;
import com.disney.wdpro.ma.orion.services.ea.models.response.Booking;
import com.disney.wdpro.ma.orion.services.ea.models.response.BookingResponse;
import java.time.LocalDateTime;
import java.time.LocalTime;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086\u0002¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/entitlement/mapper/OrionEntitlementBookingMapper;", "", "<init>", "()V", "invoke", "Lcom/disney/wdpro/ma/orion/domain/repositories/entitlement/OrionCreateBookingModel;", "response", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/BookingResponse;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionEntitlementBookingMapper {
    @Inject
    public OrionEntitlementBookingMapper() {
    }

    @NotNull
    public final OrionCreateBookingModel invoke(@NotNull BookingResponse response) {
        String id;
        LocalDateTime endDateTime;
        LocalDateTime startDateTime;
        Intrinsics.checkNotNullParameter(response, "response");
        Booking booking = response.getBooking();
        LocalTime localTime = null;
        LocalTime localTime2 = (booking == null || (startDateTime = booking.getStartDateTime()) == null) ? null : startDateTime.toLocalTime();
        if (localTime2 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Booking booking2 = response.getBooking();
        if (booking2 != null && (endDateTime = booking2.getEndDateTime()) != null) {
            localTime = endDateTime.toLocalTime();
        }
        if (localTime == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Booking booking3 = response.getBooking();
        if (booking3 == null || (id = booking3.getId()) == null) {
            id = "";
        }
        return new OrionCreateBookingModel(localTime2, localTime, id);
    }
}
