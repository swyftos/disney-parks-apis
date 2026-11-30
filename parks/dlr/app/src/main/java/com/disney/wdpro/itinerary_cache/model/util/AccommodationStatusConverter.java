package com.disney.wdpro.itinerary_cache.model.util;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.service.model.resort_dlr.AccommodationStatus;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public class AccommodationStatusConverter extends BaseItineraryCacheConverter {
    public static String ItineraryItemStatusToString(AccommodationStatus accommodationStatus) {
        return accommodationStatus == null ? ItineraryCacheAnalyticsUtils.EMPTY_FIELD : accommodationStatus.getStatus();
    }

    public static AccommodationStatus stringToItineraryItemStatus(String str) {
        return AccommodationStatus.findStatus(str);
    }
}
