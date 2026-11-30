package com.disney.wdpro.dinecheckin.services.checkin;

import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.ext.UrlBuilderExtensionKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.DineCheckInServiceEnvironment;
import com.disney.wdpro.httpclient.k0;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0016J+\u0010\u000b\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u001a\u0010\u0011\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/checkin/CheckInUrlBuilderImpl;", "Lcom/disney/wdpro/dinecheckin/services/checkin/CheckInUrlBuilder;", "environment", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/DineCheckInServiceEnvironment;", "<init>", "(Lcom/disney/wdpro/dinecheckin/services/checkin/model/DineCheckInServiceEnvironment;)V", "getCheckInStatusUrl", "", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, "reservationStartDateTime", "getLocationSettingsUrl", CheckInServiceConstantsKt.QUERY_PARAM_INCLUDE_WAIT_TIME_SETTINGS, "", CheckInServiceConstantsKt.QUERY_PARAM_INCLUDE_CHECK_FOR_AFFILIATION, "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)Ljava/lang/String;", "getSearchDiningReservationUrl", "submitCheckInReservationUrl", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CheckInUrlBuilderImpl implements CheckInUrlBuilder {
    public static final int $stable = 8;

    @NotNull
    private final DineCheckInServiceEnvironment environment;

    @Inject
    public CheckInUrlBuilderImpl(@NotNull DineCheckInServiceEnvironment dineCheckInServiceEnvironment) {
        Intrinsics.checkNotNullParameter(dineCheckInServiceEnvironment, "environment");
        this.environment = dineCheckInServiceEnvironment;
    }

    @Override // com.disney.wdpro.dinecheckin.services.checkin.CheckInUrlBuilder
    @NotNull
    public String getCheckInStatusUrl(@NotNull String facilityId, @NotNull String confirmationNumber, @Nullable String reservationStartDateTime) {
        Intrinsics.checkNotNullParameter(facilityId, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
        Intrinsics.checkNotNullParameter(confirmationNumber, CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER);
        k0.c cVarA = new k0.c().h(this.environment.getDineSelfCheckInServiceUrl()).a(CheckInServiceConstantsKt.PATH_V1_DESTINATIONS).a(this.environment.getDestinationCode()).a(CheckInServiceConstantsKt.PATH_RESTAURANTS).a(UrlBuilderExtensionKt.getFacilityNumber(facilityId)).a(CheckInServiceConstantsKt.PATH_RESERVATIONS).a(confirmationNumber);
        if (reservationStartDateTime != null && reservationStartDateTime.length() != 0) {
            cVarA.c(CheckInServiceConstantsKt.QUERY_PARAM_RESERVATION_DATE_TIME, reservationStartDateTime);
        }
        String string = cVarA.g().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dinecheckin.services.checkin.CheckInUrlBuilder
    @NotNull
    public String getLocationSettingsUrl(@Nullable String facilityId, @Nullable Boolean includeWaitTimesSettings, @Nullable Boolean checkForAffiliation) {
        k0.c cVarA = new k0.c().h(this.environment.getDineSelfCheckInServiceUrl()).a(CheckInServiceConstantsKt.PATH_V1).a(CheckInServiceConstantsKt.PATH_SETTINGS);
        if (facilityId != null && facilityId.length() != 0) {
            cVarA.b(UrlBuilderExtensionKt.getFacilityNumber(facilityId));
        }
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(includeWaitTimesSettings, bool)) {
            cVarA.c(CheckInServiceConstantsKt.QUERY_PARAM_INCLUDE_WAIT_TIME_SETTINGS, String.valueOf(includeWaitTimesSettings.booleanValue()));
        }
        if (Intrinsics.areEqual(checkForAffiliation, bool)) {
            cVarA.c(CheckInServiceConstantsKt.QUERY_PARAM_INCLUDE_CHECK_FOR_AFFILIATION, String.valueOf(checkForAffiliation.booleanValue()));
        }
        String string = cVarA.g().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dinecheckin.services.checkin.CheckInUrlBuilder
    @NotNull
    public String getSearchDiningReservationUrl(@NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
        String string = new k0.c().h(this.environment.getDineSelfCheckInServiceUrl()).a(CheckInServiceConstantsKt.PATH_V1_DESTINATIONS).a(this.environment.getDestinationCode()).a(CheckInServiceConstantsKt.PATH_RESTAURANTS).a(UrlBuilderExtensionKt.getFacilityNumber(facilityId)).a(CheckInServiceConstantsKt.PATH_RESERVATIONS).g().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dinecheckin.services.checkin.CheckInUrlBuilder
    @NotNull
    public String submitCheckInReservationUrl(@NotNull String facilityId, @Nullable String confirmationNumber) {
        Intrinsics.checkNotNullParameter(facilityId, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
        String string = new k0.c().h(this.environment.getDineSelfCheckInServiceUrl()).a(CheckInServiceConstantsKt.PATH_v3_DESTINATIONS).a(this.environment.getDestinationCode()).a(CheckInServiceConstantsKt.PATH_RESTAURANTS).a(UrlBuilderExtensionKt.getFacilityNumber(facilityId)).a(CheckInServiceConstantsKt.PATH_RESERVATIONS).a(confirmationNumber).a(CheckInServiceConstantsKt.PATH_CHECK_IN).g().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
