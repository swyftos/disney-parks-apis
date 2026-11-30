package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.itinerary_cache.domain.interactor.dao.ItineraryResponseDao;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public abstract class ItineraryDatabase extends androidx.room.f0 {
    static final String ITINERARY_CACHE_NAME = "itinerary_cache";

    abstract DiningItemDao diningItemDao();

    abstract DlrResortItemDao dlrResortItemDao();

    abstract FastPassItemDao fastPassItemDao();

    abstract FDSItemDao fdsItemDao();

    abstract FlexEntitlementItemDao flexEntitlementItemDao();

    abstract GeniePlusItemDao geniePlusItemDao();

    abstract GuestDao guestDao();

    abstract ItineraryCacheDao itineraryCacheDao();

    abstract ItineraryFacilityItemDao itineraryFacilityItemDao();

    abstract ItineraryResponseDao itineraryResponseDao();

    abstract LineEntitlementItemDao lineEntitlementItemDao();

    abstract NDREItemDao ndreItemDao();

    abstract NonBookableItemDao nonBookableItemDao();

    abstract PersonalScheduleItemDao personalScheduleItemDao();

    abstract PremiumEntitlementItemDao premiumEntitlementItemDao();

    abstract ResortHotelBenefitItemDao resortHotelBenefitItemDao();

    abstract ResortItemDao resortItemDao();

    abstract VirtualQueueItemDao virtualQueueItemDao();
}
