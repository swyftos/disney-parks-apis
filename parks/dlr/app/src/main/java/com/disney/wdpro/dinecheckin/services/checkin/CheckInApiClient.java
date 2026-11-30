package com.disney.wdpro.dinecheckin.services.checkin;

import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInStatusResponse;
import com.disney.wdpro.dinecheckin.services.checkin.model.LocationSettingsResponse;
import com.disney.wdpro.dinecheckin.services.checkin.model.SearchDiningReservationResponse;
import com.disney.wdpro.dinecheckin.services.checkin.model.SubmitCheckInRequest;
import com.disney.wdpro.dinecheckin.services.checkin.model.SubmitCheckInResponse;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H¦@¢\u0006\u0002\u0010\bJ2\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH¦@¢\u0006\u0002\u0010\u000eJ\u001e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H¦@¢\u0006\u0002\u0010\u0016ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0017À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/checkin/CheckInApiClient;", "", "getCheckInStatus", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInStatusResponse;", CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, "", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "reservationDateTime", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLocationSettings", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;", CheckInServiceConstantsKt.QUERY_PARAM_INCLUDE_WAIT_TIME_SETTINGS, "", CheckInServiceConstantsKt.QUERY_PARAM_INCLUDE_CHECK_FOR_AFFILIATION, "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "searchDiningReservation", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/SearchDiningReservationResponse;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "submitCheckIn", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/SubmitCheckInResponse;", "submitCheckInRequest", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/SubmitCheckInRequest;", "(Lcom/disney/wdpro/dinecheckin/services/checkin/model/SubmitCheckInRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CheckInApiClient {
    static /* synthetic */ Object getLocationSettings$default(CheckInApiClient checkInApiClient, String str, Boolean bool, Boolean bool2, Continuation continuation, int i, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLocationSettings");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            bool = Boolean.FALSE;
        }
        if ((i & 4) != 0) {
            bool2 = Boolean.FALSE;
        }
        return checkInApiClient.getLocationSettings(str, bool, bool2, continuation);
    }

    @Nullable
    Object getCheckInStatus(@NotNull String str, @NotNull String str2, @Nullable String str3, @NotNull Continuation<? super CheckInStatusResponse> continuation) throws IOException;

    @Nullable
    Object getLocationSettings(@Nullable String str, @Nullable Boolean bool, @Nullable Boolean bool2, @NotNull Continuation<? super LocationSettingsResponse> continuation) throws IOException;

    @Nullable
    Object searchDiningReservation(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super SearchDiningReservationResponse> continuation) throws IOException;

    @Nullable
    Object submitCheckIn(@NotNull SubmitCheckInRequest submitCheckInRequest, @NotNull Continuation<? super SubmitCheckInResponse> continuation) throws IOException;
}
