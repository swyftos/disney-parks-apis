package com.disney.wdpro.dinecheckin.monitoring;

import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\bN\bf\u0018\u00002\u00020\u0001J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010\u0016\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010'\u001a\u00020\u00032\b\u0010(\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010)\u001a\u00020\u00032\b\u0010(\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010*\u001a\u00020\u00032\b\u0010(\u001a\u0004\u0018\u00010\u0003H&J\u0010\u0010-\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u0003H&J\u0010\u00107\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u0003H&J\u0012\u0010D\u001a\u00020\u00032\b\u0010E\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010F\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0003H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\n\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005R\u0012\u0010\f\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0005R\u0012\u0010\u000e\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0005R\u0012\u0010\u0010\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0005R\u0012\u0010\u0012\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0005R\u0012\u0010\u0014\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0005R\u0012\u0010\u0017\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0005R\u0012\u0010\u0019\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0005R\u0012\u0010\u001b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0005R\u0012\u0010\u001d\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0005R\u0012\u0010\u001f\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u0005R\u0012\u0010!\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u0005R\u0012\u0010#\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u0005R\u0012\u0010%\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\u0005R\u0012\u0010+\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b,\u0010\u0005R\u0012\u0010/\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u0005R\u0012\u00101\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\u0005R\u0012\u00103\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b4\u0010\u0005R\u0012\u00105\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b6\u0010\u0005R\u0012\u00108\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b9\u0010\u0005R\u0012\u0010:\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b;\u0010\u0005R\u0012\u0010<\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b=\u0010\u0005R\u0012\u0010>\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b?\u0010\u0005R\u0012\u0010@\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bA\u0010\u0005R\u0012\u0010B\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bC\u0010\u0005R\u0012\u0010G\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bH\u0010\u0005R\u0012\u0010I\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010\u0005R\u0012\u0010K\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bL\u0010\u0005R\u0012\u0010M\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bN\u0010\u0005R\u0012\u0010O\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bP\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006QÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/DineCheckInEventRecorderResourceWrapper;", "", "waitTimesInitializationBeginDescription", "", "getWaitTimesInitializationBeginDescription", "()Ljava/lang/String;", "waitTimesInitializationSuccessfulDescription", "getWaitTimesInitializationSuccessfulDescription", "waitTimesInitializationFetchLocationSettingsFailure", "typeId", "waitTimesInitializationFetchProfileAffiliationsFailure", "getWaitTimesInitializationFetchProfileAffiliationsFailure", "waitTimesInitializationLocationServicesDisabledFailure", "getWaitTimesInitializationLocationServicesDisabledFailure", "waitTimesInitializationLocationNotInRangeFailure", "getWaitTimesInitializationLocationNotInRangeFailure", "waitTimesChangePartySizeBeginDescription", "getWaitTimesChangePartySizeBeginDescription", "waitTimesChangeByPartySizeSuccessfulDescription", "getWaitTimesChangeByPartySizeSuccessfulDescription", "waitTimesChangeByPartySizeFailureDescription", "getWaitTimesChangeByPartySizeFailureDescription", "waitTimesInitializationFetchWaitTimesConfigurationFailure", "waitTimesInitializationCapacityErrorFailure", "getWaitTimesInitializationCapacityErrorFailure", "waitTimesInitializationFetchWalkUpReservationsFailure", "getWaitTimesInitializationFetchWalkUpReservationsFailure", "waitTimesInitializationAlreadyOnTheListFailure", "getWaitTimesInitializationAlreadyOnTheListFailure", "waitTimesInitializationConflictReservationsFailure", "getWaitTimesInitializationConflictReservationsFailure", "waitTimesInitializationFacilityNotFoundFailure", "getWaitTimesInitializationFacilityNotFoundFailure", "waitTimesContinueActionBegin", "getWaitTimesContinueActionBegin", "waitTimesContinueActionSuccessful", "getWaitTimesContinueActionSuccessful", "waitTimesContinueActionFailure", "getWaitTimesContinueActionFailure", "cancelWalkUpBeginDescription", CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, "cancelWalkUpSuccessDescription", "cancelWalkUpFailureDescription", "getStatusCheckInBeginDescription", "getGetStatusCheckInBeginDescription", "getStatusCheckInSuccessDescription", "reservationNumber", "getStatusCheckInFailureDescription", "getGetStatusCheckInFailureDescription", "getStatusCheckInFailureBecauseOfTimeDescription", "getGetStatusCheckInFailureBecauseOfTimeDescription", "getStatusCheckInFailureBecauseOfFeatureDisabled", "getGetStatusCheckInFailureBecauseOfFeatureDisabled", "getReservationDetailsBeginDescription", "getGetReservationDetailsBeginDescription", "getReservationDetailsSuccessDescription", "getReservationDetailsFailureDescription", "getGetReservationDetailsFailureDescription", "startCheckInBeginDescription", "getStartCheckInBeginDescription", "startCheckInSuccessDescription", "getStartCheckInSuccessDescription", "startCheckInFailureDescription", "getStartCheckInFailureDescription", "questionnaireShowBeginDescription", "getQuestionnaireShowBeginDescription", "questionnaireSubmitBeginDescription", "getQuestionnaireSubmitBeginDescription", "questionnaireSubmitSuccessDescription", CheckInServiceConstantsKt.BODY_RESERVATION_ID, "questionnaireSubmitFailureDescription", "geolocationLocationPermissionEnabled", "getGeolocationLocationPermissionEnabled", "geolocationLocationPermissionDisabled", "getGeolocationLocationPermissionDisabled", "geolocationLocationPermissionDenied", "getGeolocationLocationPermissionDenied", "geolocationTooFar", "getGeolocationTooFar", "geolocationInRange", "getGeolocationInRange", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DineCheckInEventRecorderResourceWrapper {
    @NotNull
    String cancelWalkUpBeginDescription(@Nullable String confirmationNumber);

    @NotNull
    String cancelWalkUpFailureDescription(@Nullable String confirmationNumber);

    @NotNull
    String cancelWalkUpSuccessDescription(@Nullable String confirmationNumber);

    @NotNull
    String getGeolocationInRange();

    @NotNull
    String getGeolocationLocationPermissionDenied();

    @NotNull
    String getGeolocationLocationPermissionDisabled();

    @NotNull
    String getGeolocationLocationPermissionEnabled();

    @NotNull
    String getGeolocationTooFar();

    @NotNull
    String getGetReservationDetailsBeginDescription();

    @NotNull
    String getGetReservationDetailsFailureDescription();

    @NotNull
    String getGetStatusCheckInBeginDescription();

    @NotNull
    String getGetStatusCheckInFailureBecauseOfFeatureDisabled();

    @NotNull
    String getGetStatusCheckInFailureBecauseOfTimeDescription();

    @NotNull
    String getGetStatusCheckInFailureDescription();

    @NotNull
    String getQuestionnaireShowBeginDescription();

    @NotNull
    String getQuestionnaireSubmitBeginDescription();

    @NotNull
    String getReservationDetailsSuccessDescription(@NotNull String reservationNumber);

    @NotNull
    String getStartCheckInBeginDescription();

    @NotNull
    String getStartCheckInFailureDescription();

    @NotNull
    String getStartCheckInSuccessDescription();

    @NotNull
    String getStatusCheckInSuccessDescription(@NotNull String reservationNumber);

    @NotNull
    String getWaitTimesChangeByPartySizeFailureDescription();

    @NotNull
    String getWaitTimesChangeByPartySizeSuccessfulDescription();

    @NotNull
    String getWaitTimesChangePartySizeBeginDescription();

    @NotNull
    String getWaitTimesContinueActionBegin();

    @NotNull
    String getWaitTimesContinueActionFailure();

    @NotNull
    String getWaitTimesContinueActionSuccessful();

    @NotNull
    String getWaitTimesInitializationAlreadyOnTheListFailure();

    @NotNull
    String getWaitTimesInitializationBeginDescription();

    @NotNull
    String getWaitTimesInitializationCapacityErrorFailure();

    @NotNull
    String getWaitTimesInitializationConflictReservationsFailure();

    @NotNull
    String getWaitTimesInitializationFacilityNotFoundFailure();

    @NotNull
    String getWaitTimesInitializationFetchProfileAffiliationsFailure();

    @NotNull
    String getWaitTimesInitializationFetchWalkUpReservationsFailure();

    @NotNull
    String getWaitTimesInitializationLocationNotInRangeFailure();

    @NotNull
    String getWaitTimesInitializationLocationServicesDisabledFailure();

    @NotNull
    String getWaitTimesInitializationSuccessfulDescription();

    @NotNull
    String questionnaireSubmitFailureDescription(@Nullable String typeId);

    @NotNull
    String questionnaireSubmitSuccessDescription(@Nullable String reservationId);

    @NotNull
    String waitTimesInitializationFetchLocationSettingsFailure(@Nullable String typeId);

    @NotNull
    String waitTimesInitializationFetchWaitTimesConfigurationFailure(@Nullable String typeId);
}
