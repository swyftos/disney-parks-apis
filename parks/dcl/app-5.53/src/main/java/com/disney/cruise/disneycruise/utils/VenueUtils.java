package com.disney.cruise.disneycruise.utils;

import com.disney.cruise.disneycruise.model.VenueOperatingHours;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.util.DateUtils;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class VenueUtils {
    public static boolean isVacationPlanningDeskVenue(String venueId) {
        return RemoteConfig.getInstance().getFutureCruisePlanningDeskVenueId().equals(venueId);
    }

    public static boolean isConnectAtSeaVenue(String venueId) {
        return RemoteConfig.getInstance().getConnectAtSeaVenueId().equals(venueId);
    }

    public static boolean isVenueWithinOperatingHours(List<VenueOperatingHours> venueOperatingHoursList) {
        if (venueOperatingHoursList == null) {
            return false;
        }
        Iterator<VenueOperatingHours> it = venueOperatingHoursList.iterator();
        while (it.hasNext()) {
            if (it.next().isInOperatingHours()) {
                return true;
            }
        }
        return false;
    }

    public static boolean isVenueClosedRestOfDay(List<VenueOperatingHours> venueOperatingHoursList) {
        if (venueOperatingHoursList == null || venueOperatingHoursList.isEmpty()) {
            return true;
        }
        VenueOperatingHours venueOperatingHours = venueOperatingHoursList.get(venueOperatingHoursList.size() - 1);
        return System.currentTimeMillis() >= DateUtils.parseLocalDateTime(venueOperatingHours.getDate(), venueOperatingHours.getEndTime()).getTime();
    }
}
