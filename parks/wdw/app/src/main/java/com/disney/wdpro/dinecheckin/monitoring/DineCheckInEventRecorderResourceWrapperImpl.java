package com.disney.wdpro.dinecheckin.monitoring;

import android.content.Context;
import android.content.res.Resources;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClientImpl;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\bO\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\f\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\u001a\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010-\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u0007H\u0016J\u0010\u00107\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u0007H\u0016J\u0012\u0010@\u001a\u00020\u00072\b\u0010A\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010B\u001a\u00020\u00072\b\u0010A\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010C\u001a\u00020\u00072\b\u0010A\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010H\u001a\u00020\u00072\b\u0010I\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010J\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010U\u001a\u00020\u00072\b\b\u0001\u0010V\u001a\u00020WH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\tR\u0014\u0010\u0010\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\tR\u0014\u0010\u0012\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\tR\u0014\u0010\u0014\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\tR\u0014\u0010\u0016\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\tR\u0014\u0010\u0018\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\tR\u0014\u0010\u001b\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\tR\u0014\u0010\u001d\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\tR\u0014\u0010\u001f\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\tR\u0014\u0010!\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\tR\u0014\u0010#\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\tR\u0014\u0010%\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\tR\u0014\u0010'\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\tR\u0014\u0010)\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\tR\u0014\u0010+\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010\tR\u0014\u0010/\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\tR\u0014\u00101\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\tR\u0014\u00103\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u0010\tR\u0014\u00105\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u0010\tR\u0014\u00108\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010\tR\u0014\u0010:\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u0010\tR\u0014\u0010<\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b=\u0010\tR\u0014\u0010>\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b?\u0010\tR\u0014\u0010D\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bE\u0010\tR\u0014\u0010F\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bG\u0010\tR\u0014\u0010K\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010\tR\u0014\u0010M\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bN\u0010\tR\u0014\u0010O\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bP\u0010\tR\u0014\u0010Q\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bR\u0010\tR\u0014\u0010S\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bT\u0010\t¨\u0006X"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/DineCheckInEventRecorderResourceWrapperImpl;", "Lcom/disney/wdpro/dinecheckin/monitoring/DineCheckInEventRecorderResourceWrapper;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "waitTimesInitializationBeginDescription", "", "getWaitTimesInitializationBeginDescription", "()Ljava/lang/String;", "waitTimesInitializationSuccessfulDescription", "getWaitTimesInitializationSuccessfulDescription", "waitTimesInitializationFetchLocationSettingsFailure", "typeId", "waitTimesInitializationFetchProfileAffiliationsFailure", "getWaitTimesInitializationFetchProfileAffiliationsFailure", "waitTimesInitializationLocationServicesDisabledFailure", "getWaitTimesInitializationLocationServicesDisabledFailure", "waitTimesInitializationLocationNotInRangeFailure", "getWaitTimesInitializationLocationNotInRangeFailure", "waitTimesChangePartySizeBeginDescription", "getWaitTimesChangePartySizeBeginDescription", "waitTimesChangeByPartySizeSuccessfulDescription", "getWaitTimesChangeByPartySizeSuccessfulDescription", "waitTimesChangeByPartySizeFailureDescription", "getWaitTimesChangeByPartySizeFailureDescription", "waitTimesInitializationFetchWaitTimesConfigurationFailure", "waitTimesInitializationCapacityErrorFailure", "getWaitTimesInitializationCapacityErrorFailure", "waitTimesInitializationFetchWalkUpReservationsFailure", "getWaitTimesInitializationFetchWalkUpReservationsFailure", "waitTimesInitializationAlreadyOnTheListFailure", "getWaitTimesInitializationAlreadyOnTheListFailure", "waitTimesInitializationConflictReservationsFailure", "getWaitTimesInitializationConflictReservationsFailure", "waitTimesInitializationFacilityNotFoundFailure", "getWaitTimesInitializationFacilityNotFoundFailure", "waitTimesContinueActionBegin", "getWaitTimesContinueActionBegin", "waitTimesContinueActionSuccessful", "getWaitTimesContinueActionSuccessful", "waitTimesContinueActionFailure", "getWaitTimesContinueActionFailure", "getStatusCheckInBeginDescription", "getGetStatusCheckInBeginDescription", "getStatusCheckInSuccessDescription", RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, "getStatusCheckInFailureDescription", "getGetStatusCheckInFailureDescription", "getStatusCheckInFailureBecauseOfTimeDescription", "getGetStatusCheckInFailureBecauseOfTimeDescription", "getStatusCheckInFailureBecauseOfFeatureDisabled", "getGetStatusCheckInFailureBecauseOfFeatureDisabled", "getReservationDetailsBeginDescription", "getGetReservationDetailsBeginDescription", "getReservationDetailsSuccessDescription", "getReservationDetailsFailureDescription", "getGetReservationDetailsFailureDescription", "startCheckInBeginDescription", "getStartCheckInBeginDescription", "startCheckInSuccessDescription", "getStartCheckInSuccessDescription", "startCheckInFailureDescription", "getStartCheckInFailureDescription", "cancelWalkUpBeginDescription", CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, "cancelWalkUpSuccessDescription", "cancelWalkUpFailureDescription", "questionnaireShowBeginDescription", "getQuestionnaireShowBeginDescription", "questionnaireSubmitBeginDescription", "getQuestionnaireSubmitBeginDescription", "questionnaireSubmitSuccessDescription", "reservationId", "questionnaireSubmitFailureDescription", "geolocationLocationPermissionEnabled", "getGeolocationLocationPermissionEnabled", "geolocationLocationPermissionDisabled", "getGeolocationLocationPermissionDisabled", "geolocationLocationPermissionDenied", "getGeolocationLocationPermissionDenied", "geolocationTooFar", "getGeolocationTooFar", "geolocationInRange", "getGeolocationInRange", "getString", CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID, "", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DineCheckInEventRecorderResourceWrapperImpl implements DineCheckInEventRecorderResourceWrapper {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @Inject
    public DineCheckInEventRecorderResourceWrapperImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    private final String getString(int id) {
        String string = this.context.getString(id);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String cancelWalkUpBeginDescription(@Nullable String confirmationNumber) {
        Resources resources = this.context.getResources();
        int i = R.string.cancel_walk_up_begin_description;
        if (confirmationNumber == null) {
            confirmationNumber = "";
        }
        String string = resources.getString(i, confirmationNumber);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String cancelWalkUpFailureDescription(@Nullable String confirmationNumber) {
        Resources resources = this.context.getResources();
        int i = R.string.cancel_walk_up_failure_description;
        if (confirmationNumber == null) {
            confirmationNumber = "";
        }
        String string = resources.getString(i, confirmationNumber);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String cancelWalkUpSuccessDescription(@Nullable String confirmationNumber) {
        Resources resources = this.context.getResources();
        int i = R.string.cancel_walk_up_success_description;
        if (confirmationNumber == null) {
            confirmationNumber = "";
        }
        String string = resources.getString(i, confirmationNumber);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String getGeolocationInRange() {
        return getString(R.string.geolocation_in_range);
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String getGeolocationLocationPermissionDenied() {
        return getString(R.string.geolocation_permission_denied);
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String getGeolocationLocationPermissionDisabled() {
        return getString(R.string.geolocation_permission_disabled);
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String getGeolocationLocationPermissionEnabled() {
        return getString(R.string.geolocation_permission_enabled);
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String getGeolocationTooFar() {
        return getString(R.string.geolocation_too_far);
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String getGetReservationDetailsBeginDescription() {
        return getString(R.string.reservation_details_get_reservation_details_begin_description);
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String getGetReservationDetailsFailureDescription() {
        return getString(R.string.reservation_details_get_reservation_details_failure_description);
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String getGetStatusCheckInBeginDescription() {
        return getString(R.string.reservation_details_get_status_check_in_begin_description);
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String getGetStatusCheckInFailureBecauseOfFeatureDisabled() {
        String string = this.context.getString(R.string.reservation_details_get_status_check_in_disabled_description);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String getGetStatusCheckInFailureBecauseOfTimeDescription() {
        String string = this.context.getString(R.string.reservation_details_get_status_check_in_out_of_time_failure_description);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String getGetStatusCheckInFailureDescription() {
        String string = this.context.getString(R.string.reservation_details_get_status_check_in_failure_description);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String getQuestionnaireShowBeginDescription() {
        return getString(R.string.questionnaire_show_begin_description);
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String getQuestionnaireSubmitBeginDescription() {
        return getString(R.string.questionnaire_submit_begin_description);
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String getReservationDetailsSuccessDescription(@NotNull String reservationNumber) {
        Intrinsics.checkNotNullParameter(reservationNumber, RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER);
        String string = this.context.getString(R.string.reservation_details_get_reservation_details_success_description, reservationNumber);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String getStartCheckInBeginDescription() {
        return getString(R.string.reservation_details_start_check_in_begin_description);
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String getStartCheckInFailureDescription() {
        return getString(R.string.reservation_details_start_check_in_failure_description);
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String getStartCheckInSuccessDescription() {
        return getString(R.string.reservation_details_start_check_in_success_description);
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String getStatusCheckInSuccessDescription(@NotNull String reservationNumber) {
        Intrinsics.checkNotNullParameter(reservationNumber, RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER);
        String string = this.context.getString(R.string.reservation_details_get_status_check_in_success_description, reservationNumber);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String getWaitTimesChangeByPartySizeFailureDescription() {
        return getString(R.string.wait_times_change_party_size_geofence_validation_failure_description);
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String getWaitTimesChangeByPartySizeSuccessfulDescription() {
        return getString(R.string.wait_times_change_party_size_geofence_validation_successful_description);
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String getWaitTimesChangePartySizeBeginDescription() {
        return getString(R.string.wait_times_change_party_size_geofence_validation_begin_description);
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String getWaitTimesContinueActionBegin() {
        return getString(R.string.wait_times_continue_action_begin_description);
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String getWaitTimesContinueActionFailure() {
        return getString(R.string.wait_times_continue_action_failure_description);
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String getWaitTimesContinueActionSuccessful() {
        return getString(R.string.wait_times_continue_action_successful_description);
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String getWaitTimesInitializationAlreadyOnTheListFailure() {
        return getString(R.string.wait_times_initialization_already_on_list_failure_description);
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String getWaitTimesInitializationBeginDescription() {
        return getString(R.string.wait_times_initialization_begin_description);
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String getWaitTimesInitializationCapacityErrorFailure() {
        return getString(R.string.wait_times_initialization_capacity_error_failure_description);
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String getWaitTimesInitializationConflictReservationsFailure() {
        return getString(R.string.wait_times_initialization_conflict_reservation_failure_description);
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String getWaitTimesInitializationFacilityNotFoundFailure() {
        return getString(R.string.wait_times_initialization_facility_not_found_failure_description);
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String getWaitTimesInitializationFetchProfileAffiliationsFailure() {
        return getString(R.string.wait_times_initialization_profile_affiliations_failure_description);
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String getWaitTimesInitializationFetchWalkUpReservationsFailure() {
        return getString(R.string.wait_times_initialization_walk_up_reservation_failure_description);
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String getWaitTimesInitializationLocationNotInRangeFailure() {
        return getString(R.string.wait_times_initialization_location_not_in_range_failure_description);
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String getWaitTimesInitializationLocationServicesDisabledFailure() {
        return getString(R.string.wait_times_initialization_location_services_disabled_failure_description);
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String getWaitTimesInitializationSuccessfulDescription() {
        return getString(R.string.wait_times_initialization_successful_description);
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String questionnaireSubmitFailureDescription(@Nullable String typeId) {
        Context context = this.context;
        int i = R.string.questionnaire_submit_failure_description;
        if (typeId == null) {
            typeId = "";
        }
        String string = context.getString(i, typeId);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String questionnaireSubmitSuccessDescription(@Nullable String reservationId) {
        Context context = this.context;
        int i = R.string.questionnaire_submit_success_description;
        if (reservationId == null) {
            reservationId = "";
        }
        String string = context.getString(i, reservationId);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String waitTimesInitializationFetchLocationSettingsFailure(@Nullable String typeId) {
        String string = this.context.getString(R.string.wait_times_initialization_location_settings_failure_description, typeId);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper
    @NotNull
    public String waitTimesInitializationFetchWaitTimesConfigurationFailure(@Nullable String typeId) {
        String string = this.context.getString(R.string.wait_times_initialization_wait_times_configuration_failure_description, typeId);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
