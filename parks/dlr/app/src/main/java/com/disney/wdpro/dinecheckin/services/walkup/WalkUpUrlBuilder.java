package com.disney.wdpro.dinecheckin.services.walkup;

import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0002\u0010\fJ\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003H&J\u001a\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/walkup/WalkUpUrlBuilder;", "", "getWaitTimesForLocationUrl", "", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "partySize", "", "(Ljava/lang/String;Ljava/lang/Integer;)Ljava/lang/String;", "getWalkUpReservationsUrl", CheckInServiceConstantsKt.PROPERTY_SWID, "activeOnly", "", "(Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/String;", "cancelWalkUpReservationUrl", CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, "addWalkUpReservation", "conflictingReservationId", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface WalkUpUrlBuilder {
    @NotNull
    String addWalkUpReservation(@NotNull String facilityId, @Nullable String conflictingReservationId);

    @NotNull
    String cancelWalkUpReservationUrl(@NotNull String facilityId, @NotNull String confirmationNumber);

    @NotNull
    String getWaitTimesForLocationUrl(@NotNull String facilityId, @Nullable Integer partySize);

    @NotNull
    String getWalkUpReservationsUrl(@NotNull String swid, @Nullable Boolean activeOnly);
}
