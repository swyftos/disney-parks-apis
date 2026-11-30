package com.disney.wdpro.dinecheckin.services.walkup;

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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0002\u0010\u000bJ\u001f\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0002\u0010\u0010J\u0018\u0010\u0011\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007H\u0016J\u001a\u0010\u0013\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/walkup/WalkUpUrlBuilderImpl;", "Lcom/disney/wdpro/dinecheckin/services/walkup/WalkUpUrlBuilder;", "environment", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/DineCheckInServiceEnvironment;", "<init>", "(Lcom/disney/wdpro/dinecheckin/services/checkin/model/DineCheckInServiceEnvironment;)V", "getWaitTimesForLocationUrl", "", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "partySize", "", "(Ljava/lang/String;Ljava/lang/Integer;)Ljava/lang/String;", "getWalkUpReservationsUrl", CheckInServiceConstantsKt.PROPERTY_SWID, "activeOnly", "", "(Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/String;", "cancelWalkUpReservationUrl", CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, "addWalkUpReservation", "conflictingReservationId", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WalkUpUrlBuilderImpl implements WalkUpUrlBuilder {
    public static final int $stable = 8;

    @NotNull
    private final DineCheckInServiceEnvironment environment;

    @Inject
    public WalkUpUrlBuilderImpl(@NotNull DineCheckInServiceEnvironment dineCheckInServiceEnvironment) {
        Intrinsics.checkNotNullParameter(dineCheckInServiceEnvironment, "environment");
        this.environment = dineCheckInServiceEnvironment;
    }

    @Override // com.disney.wdpro.dinecheckin.services.walkup.WalkUpUrlBuilder
    @NotNull
    public String addWalkUpReservation(@NotNull String facilityId, @Nullable String conflictingReservationId) {
        Intrinsics.checkNotNullParameter(facilityId, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
        k0.c cVarA = new k0.c().h(this.environment.getDineSelfCheckInServiceUrl()).a(CheckInServiceConstantsKt.PATH_V2_DESTINATIONS).a(this.environment.getDestinationCode()).a(CheckInServiceConstantsKt.PATH_RESTAURANTS).a(UrlBuilderExtensionKt.getFacilityNumber(facilityId)).a(CheckInServiceConstantsKt.PATH_WALK_UP_RESERVATIONS);
        if (conflictingReservationId != null && conflictingReservationId.length() != 0) {
            cVarA.c(CheckInServiceConstantsKt.QUERY_PARAM_CONFLICTING_RESERVATION_ID, conflictingReservationId);
        }
        String string = cVarA.g().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dinecheckin.services.walkup.WalkUpUrlBuilder
    @NotNull
    public String cancelWalkUpReservationUrl(@NotNull String facilityId, @NotNull String confirmationNumber) {
        Intrinsics.checkNotNullParameter(facilityId, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
        Intrinsics.checkNotNullParameter(confirmationNumber, CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER);
        String string = new k0.c().h(this.environment.getDineSelfCheckInServiceUrl()).a(CheckInServiceConstantsKt.PATH_V1_DESTINATIONS).a(this.environment.getDestinationCode()).a(CheckInServiceConstantsKt.PATH_RESTAURANTS).a(UrlBuilderExtensionKt.getFacilityNumber(facilityId)).a(CheckInServiceConstantsKt.PATH_WALK_UP_RESERVATIONS).a(confirmationNumber).a(CheckInServiceConstantsKt.PATH_CANCEL).g().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dinecheckin.services.walkup.WalkUpUrlBuilder
    @NotNull
    public String getWaitTimesForLocationUrl(@NotNull String facilityId, @Nullable Integer partySize) {
        Intrinsics.checkNotNullParameter(facilityId, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
        k0.c cVarA = new k0.c().h(this.environment.getDineSelfCheckInServiceUrl()).a(CheckInServiceConstantsKt.PATH_V2_DESTINATIONS).a(this.environment.getDestinationCode()).a(CheckInServiceConstantsKt.PATH_RESTAURANTS).a(UrlBuilderExtensionKt.getFacilityNumber(facilityId)).a(CheckInServiceConstantsKt.PATH_WAIT_TIMES);
        if (partySize != null) {
            cVarA.c("partySize", String.valueOf(partySize.intValue()));
        }
        String string = cVarA.g().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dinecheckin.services.walkup.WalkUpUrlBuilder
    @NotNull
    public String getWalkUpReservationsUrl(@NotNull String swid, @Nullable Boolean activeOnly) {
        Intrinsics.checkNotNullParameter(swid, CheckInServiceConstantsKt.PROPERTY_SWID);
        k0.c cVarA = new k0.c().h(this.environment.getDineSelfCheckInServiceUrl()).a(CheckInServiceConstantsKt.PATH_V1_DESTINATIONS).a(this.environment.getDestinationCode()).a(CheckInServiceConstantsKt.PATH_GUESTS).a(swid).a(CheckInServiceConstantsKt.PATH_WALK_UP_RESERVATIONS);
        if (Intrinsics.areEqual(activeOnly, Boolean.TRUE)) {
            cVarA.c(CheckInServiceConstantsKt.QUERY_PARAM_ACTIVE_ONLY, String.valueOf(activeOnly.booleanValue()));
        }
        String string = cVarA.g().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
