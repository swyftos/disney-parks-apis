package com.disney.wdpro.dinecheckin.services.walkup;

import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInFlowEntryPoint;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.SubmitCheckInRequest;
import com.disney.wdpro.dinecheckin.services.walkup.model.AddWalkUpResponse;
import com.disney.wdpro.dinecheckin.services.walkup.model.CancelWalkUpReservationResponse;
import com.disney.wdpro.dinecheckin.services.walkup.model.WaitTimesResponse;
import com.disney.wdpro.dinecheckin.services.walkup.model.WalkUpReservationsResponse;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H¦@¢\u0006\u0002\u0010\bJ \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\rH¦@¢\u0006\u0002\u0010\u000eJ0\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u0014H¦@¢\u0006\u0002\u0010\u0015J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H¦@¢\u0006\u0002\u0010\u001aø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/walkup/WalkUpApiClient;", "", "getWaitTimes", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/WaitTimesResponse;", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "", "partySize", "", "(Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWalkUpReservations", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/WalkUpReservationsResponse;", CheckInServiceConstantsKt.PROPERTY_SWID, "activeOnly", "", "(Ljava/lang/String;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelWalkUpReservation", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/CancelWalkUpReservationResponse;", CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, "requesterId", "checkInFlowEntryPoint", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInFlowEntryPoint;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInFlowEntryPoint;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addWalkUpReservation", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/AddWalkUpResponse;", "request", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/SubmitCheckInRequest;", "(Lcom/disney/wdpro/dinecheckin/services/checkin/model/SubmitCheckInRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface WalkUpApiClient {
    static /* synthetic */ Object cancelWalkUpReservation$default(WalkUpApiClient walkUpApiClient, String str, String str2, String str3, CheckInFlowEntryPoint checkInFlowEntryPoint, Continuation continuation, int i, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancelWalkUpReservation");
        }
        if ((i & 8) != 0) {
            checkInFlowEntryPoint = CheckInFlowEntryPoint.MOBILE_APP;
        }
        return walkUpApiClient.cancelWalkUpReservation(str, str2, str3, checkInFlowEntryPoint, continuation);
    }

    @Nullable
    Object addWalkUpReservation(@NotNull SubmitCheckInRequest submitCheckInRequest, @NotNull Continuation<? super AddWalkUpResponse> continuation) throws IOException;

    @Nullable
    Object cancelWalkUpReservation(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull CheckInFlowEntryPoint checkInFlowEntryPoint, @NotNull Continuation<? super CancelWalkUpReservationResponse> continuation) throws IOException;

    @Nullable
    Object getWaitTimes(@NotNull String str, @Nullable Integer num, @NotNull Continuation<? super WaitTimesResponse> continuation) throws IOException;

    @Nullable
    Object getWalkUpReservations(@NotNull String str, @Nullable Boolean bool, @NotNull Continuation<? super WalkUpReservationsResponse> continuation) throws IOException;
}
