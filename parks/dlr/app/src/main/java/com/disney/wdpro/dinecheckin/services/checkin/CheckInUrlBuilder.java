package com.disney.wdpro.dinecheckin.services.checkin;

import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H&J1\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH&¢\u0006\u0002\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u001a\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/checkin/CheckInUrlBuilder;", "", "getCheckInStatusUrl", "", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, "reservationStartDateTime", "getLocationSettingsUrl", CheckInServiceConstantsKt.QUERY_PARAM_INCLUDE_WAIT_TIME_SETTINGS, "", CheckInServiceConstantsKt.QUERY_PARAM_INCLUDE_CHECK_FOR_AFFILIATION, "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)Ljava/lang/String;", "getSearchDiningReservationUrl", "submitCheckInReservationUrl", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CheckInUrlBuilder {
    static /* synthetic */ String getLocationSettingsUrl$default(CheckInUrlBuilder checkInUrlBuilder, String str, Boolean bool, Boolean bool2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLocationSettingsUrl");
        }
        if ((i & 1) != 0) {
            str = "";
        }
        if ((i & 2) != 0) {
            bool = Boolean.FALSE;
        }
        if ((i & 4) != 0) {
            bool2 = Boolean.FALSE;
        }
        return checkInUrlBuilder.getLocationSettingsUrl(str, bool, bool2);
    }

    @NotNull
    String getCheckInStatusUrl(@NotNull String facilityId, @NotNull String confirmationNumber, @Nullable String reservationStartDateTime);

    @NotNull
    String getLocationSettingsUrl(@Nullable String facilityId, @Nullable Boolean includeWaitTimesSettings, @Nullable Boolean checkForAffiliation);

    @NotNull
    String getSearchDiningReservationUrl(@NotNull String facilityId);

    @NotNull
    String submitCheckInReservationUrl(@NotNull String facilityId, @Nullable String confirmationNumber);
}
