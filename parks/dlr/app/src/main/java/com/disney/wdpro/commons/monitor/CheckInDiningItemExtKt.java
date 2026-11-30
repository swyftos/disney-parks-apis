package com.disney.wdpro.commons.monitor;

import com.disney.wdpro.dinecheckin.DineCheckInConfiguration;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInSettings;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInStatusResponse;
import com.disney.wdpro.dinecheckin.services.checkin.model.LocationSettingsResponse;
import com.disney.wdpro.service.model.dining.DiningItem;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u001aE\u0010\u000e\u001a\u00020\r*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000f\u001a#\u0010\u0012\u001a\u00020\r*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013\"\u0014\u0010\u0014\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015\"\u0014\u0010\u0016\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/service/model/dining/DiningItem;", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInStatusResponse;", "checkInStatus", "Lro/x;", "finderItem", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/disney/wdpro/dinecheckin/DineCheckInConfiguration;", "dineCheckInConfiguration", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;", "locationSettingsResponse", "", "isEligibleForCheckIn", "(Lcom/disney/wdpro/service/model/dining/DiningItem;Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInStatusResponse;Lro/x;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/commons/monitor/l;Lcom/disney/wdpro/dinecheckin/DineCheckInConfiguration;Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;)Z", "", "windowTimeBeforeInMinutes", "isWithinCheckInWindow", "(Lcom/disney/wdpro/service/model/dining/DiningItem;Lcom/disney/wdpro/commons/x;Ljava/lang/Integer;)Z", "TIME_RANGE_CHECK_IN_ELIGIBLE", "I", "TIME_RANGE_CHECK_IN_NO_ELIGIBLE", "dinecheckin_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CheckInDiningItemExtKt {
    public static final int TIME_RANGE_CHECK_IN_ELIGIBLE = 15;
    private static final int TIME_RANGE_CHECK_IN_NO_ELIGIBLE = 120;

    public static final boolean isEligibleForCheckIn(@NotNull DiningItem diningItem, @NotNull CheckInStatusResponse checkInStatusResponse, @Nullable x xVar, @NotNull com.disney.wdpro.commons.x xVar2, @NotNull l lVar, @NotNull DineCheckInConfiguration dineCheckInConfiguration, @Nullable LocationSettingsResponse locationSettingsResponse) {
        Intrinsics.checkNotNullParameter(diningItem, "<this>");
        Intrinsics.checkNotNullParameter(checkInStatusResponse, "checkInStatus");
        Intrinsics.checkNotNullParameter(xVar2, "time");
        Intrinsics.checkNotNullParameter(lVar, "locationMonitor");
        Intrinsics.checkNotNullParameter(dineCheckInConfiguration, "dineCheckInConfiguration");
        CheckInSettings checkinSettings = locationSettingsResponse != null ? locationSettingsResponse.getCheckinSettings() : null;
        int distanceInMeters = checkInStatusResponse.getCheckinDetails().getDistanceInMeters();
        Date startDateTime = diningItem.getStartDateTime();
        Intrinsics.checkNotNullExpressionValue(startDateTime, "getStartDateTime(...)");
        return TimeExtKt.isWithinMinutes(xVar2, startDateTime, checkinSettings != null ? checkinSettings.getWindowTimeBeforeInMinutes() : 15) && checkinSettings != null && GeneralExtKt.isWithinAllowedDistance(checkinSettings, xVar, l.getLastLocation(lVar, dineCheckInConfiguration, true), distanceInMeters);
    }

    public static final boolean isWithinCheckInWindow(@NotNull DiningItem diningItem, @NotNull com.disney.wdpro.commons.x xVar, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(diningItem, "<this>");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Date startDateTime = diningItem.getStartDateTime();
        Intrinsics.checkNotNullExpressionValue(startDateTime, "getStartDateTime(...)");
        return TimeExtKt.isWithinMinutes(xVar, startDateTime, num != null ? num.intValue() : TIME_RANGE_CHECK_IN_NO_ELIGIBLE);
    }
}
