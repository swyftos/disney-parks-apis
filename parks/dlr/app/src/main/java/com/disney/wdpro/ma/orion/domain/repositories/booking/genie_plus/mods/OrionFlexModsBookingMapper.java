package com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods;

import com.disney.wdpro.ma.orion.services.ea.models.response.Booking;
import com.disney.wdpro.ma.orion.services.ea.models.response.BookingResponse;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086\u0002¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/mods/OrionFlexModsBookingMapper;", "", "<init>", "()V", "invoke", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/mods/OrionModificationBooking;", "bookingResponse", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/BookingResponse;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionFlexModsBookingMapper {
    @Inject
    public OrionFlexModsBookingMapper() {
    }

    @NotNull
    public final OrionModificationBooking invoke(@NotNull BookingResponse bookingResponse) throws IllegalArgumentException {
        String id;
        Intrinsics.checkNotNullParameter(bookingResponse, "bookingResponse");
        Booking booking = bookingResponse.getBooking();
        if (booking == null || (id = booking.getId()) == null) {
            id = "";
        }
        return new OrionModificationBooking(id);
    }
}
