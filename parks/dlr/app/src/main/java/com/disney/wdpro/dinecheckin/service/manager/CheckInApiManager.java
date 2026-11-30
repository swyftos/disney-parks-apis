package com.disney.wdpro.dinecheckin.service.manager;

import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInStatusResponse;
import com.disney.wdpro.dinecheckin.services.checkin.model.LocationSettingsResponse;
import com.disney.wdpro.dinecheckin.services.checkin.model.SearchDiningReservationResponse;
import com.disney.wdpro.dinecheckin.services.checkin.model.SubmitCheckInRequest;
import com.disney.wdpro.dinecheckin.services.checkin.model.SubmitCheckInResponse;
import com.disney.wdpro.service.model.dining.DiningItem;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ\u001a\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005H¦@¢\u0006\u0002\u0010\fJ\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H¦@¢\u0006\u0002\u0010\u0014ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0015À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/service/manager/CheckInApiManager;", "", "getCheckInStatus", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInStatusResponse;", CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, "", "diningItem", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "(Ljava/lang/String;Lcom/disney/wdpro/service/model/dining/DiningItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLocationSettings", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getReservationDetails", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/SearchDiningReservationResponse;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "submitCheckIn", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/SubmitCheckInResponse;", "request", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/SubmitCheckInRequest;", "(Lcom/disney/wdpro/dinecheckin/services/checkin/model/SubmitCheckInRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CheckInApiManager {
    static /* synthetic */ Object getLocationSettings$default(CheckInApiManager checkInApiManager, String str, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLocationSettings");
        }
        if ((i & 1) != 0) {
            str = "";
        }
        return checkInApiManager.getLocationSettings(str, continuation);
    }

    @Nullable
    Object getCheckInStatus(@NotNull String str, @NotNull DiningItem diningItem, @NotNull Continuation<? super CheckInStatusResponse> continuation);

    @Nullable
    Object getLocationSettings(@Nullable String str, @NotNull Continuation<? super LocationSettingsResponse> continuation);

    @Nullable
    Object getReservationDetails(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super SearchDiningReservationResponse> continuation);

    @Nullable
    Object submitCheckIn(@NotNull SubmitCheckInRequest submitCheckInRequest, @NotNull Continuation<? super SubmitCheckInResponse> continuation);
}
