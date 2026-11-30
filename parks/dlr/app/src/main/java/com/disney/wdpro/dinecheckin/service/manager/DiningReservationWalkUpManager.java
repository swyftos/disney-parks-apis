package com.disney.wdpro.dinecheckin.service.manager;

import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInFlowEntryPoint;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.LocationSettingsResponse;
import com.disney.wdpro.dinecheckin.services.checkin.model.SubmitCheckInRequest;
import com.disney.wdpro.dinecheckin.services.walkup.model.AddWalkUpResponse;
import com.disney.wdpro.dinecheckin.services.walkup.model.CancelWalkUpReservationResponse;
import com.disney.wdpro.dinecheckin.services.walkup.model.WaitTimesResponse;
import com.disney.wdpro.dinecheckin.services.walkup.model.WalkUpReservationsResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H¦@¢\u0006\u0002\u0010\bJ \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\rH¦@¢\u0006\u0002\u0010\u000eJ.\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0014H¦@¢\u0006\u0002\u0010\u0015J$\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0018\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u0019J\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010\u001eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001fÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/service/manager/DiningReservationWalkUpManager;", "", "getWaitTimeForLocation", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/WaitTimesResponse;", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "", "partySize", "", "(Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWalkUpReservations", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/WalkUpReservationsResponse;", CheckInServiceConstantsKt.PROPERTY_SWID, "activeOnly", "", "(Ljava/lang/String;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelWalkUpReservation", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/CancelWalkUpReservationResponse;", CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, "requesterId", "checkInFlowEntryPoint", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInFlowEntryPoint;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInFlowEntryPoint;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLocationSettings", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;", CheckInServiceConstantsKt.QUERY_PARAM_INCLUDE_CHECK_FOR_AFFILIATION, "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addWalkUp", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/AddWalkUpResponse;", "request", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/SubmitCheckInRequest;", "(Lcom/disney/wdpro/dinecheckin/services/checkin/model/SubmitCheckInRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DiningReservationWalkUpManager {
    static /* synthetic */ Object getLocationSettings$default(DiningReservationWalkUpManager diningReservationWalkUpManager, String str, boolean z, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLocationSettings");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return diningReservationWalkUpManager.getLocationSettings(str, z, continuation);
    }

    static /* synthetic */ Object getWaitTimeForLocation$default(DiningReservationWalkUpManager diningReservationWalkUpManager, String str, Integer num, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getWaitTimeForLocation");
        }
        if ((i & 2) != 0) {
            num = null;
        }
        return diningReservationWalkUpManager.getWaitTimeForLocation(str, num, continuation);
    }

    @Nullable
    Object addWalkUp(@NotNull SubmitCheckInRequest submitCheckInRequest, @NotNull Continuation<? super AddWalkUpResponse> continuation);

    @Nullable
    Object cancelWalkUpReservation(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull CheckInFlowEntryPoint checkInFlowEntryPoint, @NotNull Continuation<? super CancelWalkUpReservationResponse> continuation);

    @Nullable
    Object getLocationSettings(@Nullable String str, boolean z, @NotNull Continuation<? super LocationSettingsResponse> continuation);

    @Nullable
    Object getWaitTimeForLocation(@NotNull String str, @Nullable Integer num, @NotNull Continuation<? super WaitTimesResponse> continuation);

    @Nullable
    Object getWalkUpReservations(@NotNull String str, @Nullable Boolean bool, @NotNull Continuation<? super WalkUpReservationsResponse> continuation);
}
