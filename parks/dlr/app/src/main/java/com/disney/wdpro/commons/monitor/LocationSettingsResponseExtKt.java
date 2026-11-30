package com.disney.wdpro.commons.monitor;

import com.disney.wdpro.dinecheckin.services.checkin.model.LocationOverrides;
import com.disney.wdpro.dinecheckin.services.checkin.model.LocationSettingsResponse;
import com.disney.wdpro.dinecheckin.services.checkin.model.WalkUpSettings;
import com.disney.wdpro.fnb.commons.geolocation.model.Coordinates;
import com.disney.wdpro.fnb.commons.util.y;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\t\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;", "Lro/x;", "finderItem", "Lcom/disney/wdpro/fnb/commons/geolocation/model/Coordinates;", "getWalkUpCoordinates", "(Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;Lro/x;)Lcom/disney/wdpro/fnb/commons/geolocation/model/Coordinates;", "", "facilityOneSourceId", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/WalkUpSettings;", "getEffectiveWalkUpSettings", "(Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;Ljava/lang/String;)Lcom/disney/wdpro/dinecheckin/services/checkin/model/WalkUpSettings;", "dinecheckin_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class LocationSettingsResponseExtKt {
    @NotNull
    public static final WalkUpSettings getEffectiveWalkUpSettings(@NotNull LocationSettingsResponse locationSettingsResponse, @NotNull String str) {
        Integer waitTimeLongInMinutes;
        Integer waitTimeNowInMinutes;
        Integer distanceInMetersWalkUpFlowLong;
        Integer distanceInMetersWalkUpFlowNow;
        Integer distanceInMetersWalkUpFlow;
        Intrinsics.checkNotNullParameter(locationSettingsResponse, "<this>");
        Intrinsics.checkNotNullParameter(str, "facilityOneSourceId");
        Map<String, LocationOverrides> locationOverrides = locationSettingsResponse.getLocationOverrides();
        LocationOverrides locationOverrides2 = locationOverrides != null ? locationOverrides.get(str) : null;
        int distanceInMeters = (locationOverrides2 == null || (distanceInMetersWalkUpFlow = locationOverrides2.getDistanceInMetersWalkUpFlow()) == null) ? locationSettingsResponse.getWalkupSettings().getDistanceInMeters() : distanceInMetersWalkUpFlow.intValue();
        return new WalkUpSettings(locationSettingsResponse.getWalkupSettings().getWaitTimeMaxPeriodInMinutes(), locationSettingsResponse.getWalkupSettings().getWalkupEnabled(), distanceInMeters, locationSettingsResponse.getWalkupSettings().getContent(), locationSettingsResponse.getWalkupSettings().getEnablePartyNotification(), locationSettingsResponse.getWalkupSettings().getSuppressWaitTimes(), locationSettingsResponse.getWalkupSettings().getQuestionnaireSettings(), locationSettingsResponse.getWalkupSettings().getCoordinates(), (locationOverrides2 == null || (distanceInMetersWalkUpFlowNow = locationOverrides2.getDistanceInMetersWalkUpFlowNow()) == null) ? distanceInMeters : distanceInMetersWalkUpFlowNow.intValue(), (locationOverrides2 == null || (distanceInMetersWalkUpFlowLong = locationOverrides2.getDistanceInMetersWalkUpFlowLong()) == null) ? distanceInMeters : distanceInMetersWalkUpFlowLong.intValue(), (locationOverrides2 == null || (waitTimeNowInMinutes = locationOverrides2.getWaitTimeNowInMinutes()) == null) ? locationSettingsResponse.getWalkupSettings().getWaitTimeNowInMinutes() : waitTimeNowInMinutes.intValue(), (locationOverrides2 == null || (waitTimeLongInMinutes = locationOverrides2.getWaitTimeLongInMinutes()) == null) ? locationSettingsResponse.getWalkupSettings().getWaitTimeLongInMinutes() : waitTimeLongInMinutes.intValue());
    }

    @Nullable
    public static final Coordinates getWalkUpCoordinates(@Nullable LocationSettingsResponse locationSettingsResponse, @Nullable x xVar) {
        if (xVar == null || locationSettingsResponse == null) {
            return null;
        }
        Coordinates walkUpLocationOverrides = locationSettingsResponse.getWalkUpLocationOverrides(y.e(xVar.getId()));
        return walkUpLocationOverrides == null ? FinderExtKt.getLocationCoordinates(xVar) : walkUpLocationOverrides;
    }
}
