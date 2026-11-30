package com.disney.wdpro.eservices_ui.commons.business;

import com.disney.wdpro.eservices_ui.commons.dto.RoomDetails;
import java.io.IOException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/business/RoomDetailsApiClient;", "", "fetchRoomDetails", "Lcom/disney/wdpro/eservices_ui/commons/dto/RoomDetails;", RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, "", "facilityId", RoomDetailsApiClientImpl.QUERY_PARAM_HOTEL_CODE, "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RoomDetailsApiClient {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ RoomDetails fetchRoomDetails$default(RoomDetailsApiClient roomDetailsApiClient, String str, String str2, String str3, int i, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchRoomDetails");
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        return roomDetailsApiClient.fetchRoomDetails(str, str2, str3);
    }

    @Nullable
    RoomDetails fetchRoomDetails(@NotNull String reservationNumber, @Nullable String facilityId, @Nullable String hotelCode) throws IOException;
}
