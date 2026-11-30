package com.disney.wdpro.eservices_ui.commons.utils.adapters;

import com.disney.wdpro.service.model.resort.Accommodation;
import com.disney.wdpro.service.model.resort.Room;
import com.disney.wdpro.service.model.resort_dlr.AccommodationStatus;
import com.disney.wdpro.service.model.resort_dlr.DlrAccommodation;
import com.disney.wdpro.service.model.resort_dlr.DlrRoom;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0003¨\u0006\u0004"}, d2 = {"toDisneyAccommodation", "Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyAccommodation;", "Lcom/disney/wdpro/service/model/resort/Accommodation;", "Lcom/disney/wdpro/service/model/resort_dlr/DlrAccommodation;", "resort-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class DisneyAccommodationKt {
    @NotNull
    public static final DisneyAccommodation toDisneyAccommodation(@NotNull Accommodation accommodation) {
        Intrinsics.checkNotNullParameter(accommodation, "<this>");
        String id = accommodation.getId();
        String facilityId = accommodation.getFacilityId();
        Date arrivalDateTime = accommodation.getArrivalDateTime();
        Date departureDateTime = accommodation.getDepartureDateTime();
        String status = accommodation.getStatus();
        Room room = accommodation.getRoom();
        return new DisneyAccommodation(id, facilityId, arrivalDateTime, departureDateTime, status, room != null ? DisneyRoomKt.toDisneyRoom(room) : null, accommodation.getPartyMix(), accommodation.getGuests(), null, 256, null);
    }

    @NotNull
    public static final DisneyAccommodation toDisneyAccommodation(@NotNull DlrAccommodation dlrAccommodation) {
        Intrinsics.checkNotNullParameter(dlrAccommodation, "<this>");
        String id = dlrAccommodation.getId();
        String facilityId = dlrAccommodation.getFacilityId();
        Date arrivalDateTime = dlrAccommodation.getArrivalDateTime();
        Date departureDateTime = dlrAccommodation.getDepartureDateTime();
        AccommodationStatus status = dlrAccommodation.getStatus();
        String status2 = status != null ? status.getStatus() : null;
        DlrRoom room = dlrAccommodation.getRoom();
        return new DisneyAccommodation(id, facilityId, arrivalDateTime, departureDateTime, status2, room != null ? DisneyRoomKt.toDisneyRoom(room) : null, null, null, dlrAccommodation.getCode(), 192, null);
    }
}
