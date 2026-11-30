package com.disney.wdpro.dine.service.manager;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.host.DineItineraryCacheManager;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.business.GuestRole;
import com.disney.wdpro.service.business.ItineraryServiceCallSource;
import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.business.itinerary.ItineraryApiClient;
import com.disney.wdpro.service.business.itinerary.ItineraryApiRequest;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.google.common.base.s;
import com.google.common.base.t;
import com.google.common.base.u;
import com.google.common.base.y;
import com.google.common.collect.e0;
import com.google.common.collect.v0;
import java.io.IOException;
import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.Future;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class DineReservationOrchestrationManagerImpl implements DineReservationOrchestrationManager {
    private static final String DINING_RESERVATION_SUFFIX = ";type=DINING";
    private final com.disney.wdpro.httpclient.authentication.f authenticationManager;
    private final DestinationCode destinationCode;
    private final DineItineraryCacheManager dineItineraryCacheManager;
    private final ItineraryApiClient itineraryApiClient;
    private final x time;

    @Inject
    public DineReservationOrchestrationManagerImpl(DineItineraryCacheManager dineItineraryCacheManager, ItineraryApiClient itineraryApiClient, DestinationCode destinationCode, com.disney.wdpro.httpclient.authentication.f fVar, x xVar) {
        this.dineItineraryCacheManager = dineItineraryCacheManager;
        this.itineraryApiClient = itineraryApiClient;
        this.destinationCode = destinationCode;
        this.authenticationManager = fVar;
        this.time = xVar;
    }

    public static /* synthetic */ DiningItem a(ItineraryItem itineraryItem) {
        if (itineraryItem instanceof DiningItem) {
            return (DiningItem) itineraryItem;
        }
        return null;
    }

    public static /* synthetic */ boolean b(String str, ItineraryItem itineraryItem) {
        if (itineraryItem == null || y.b(itineraryItem.getId())) {
            return false;
        }
        return ((DiningItem) itineraryItem).getFacilityId().equals(str);
    }

    public static /* synthetic */ boolean d(String str, ItineraryItem itineraryItem) {
        if (itineraryItem == null || y.b(itineraryItem.getId())) {
            return false;
        }
        return itineraryItem.getId().equals(str);
    }

    private t<ItineraryItem> filterDiningItemsForToday() {
        return new t() { // from class: com.disney.wdpro.dine.service.manager.o
            public final boolean apply(Object obj) {
                return this.a.lambda$filterDiningItemsForToday$1((ItineraryItem) obj);
            }
        };
    }

    private t<ItineraryItem> filterEligibleReservations() {
        return new t() { // from class: com.disney.wdpro.dine.service.manager.p
            public final boolean apply(Object obj) {
                return this.a.lambda$filterEligibleReservations$3((ItineraryItem) obj);
            }
        };
    }

    private DiningItem getDiningItem(ItineraryApiRequest itineraryApiRequest, String str) {
        try {
            e0 e0VarRetrieveItineraryItems = this.itineraryApiClient.retrieveItineraryItems(itineraryApiRequest);
            if (e0VarRetrieveItineraryItems == null) {
                return null;
            }
            com.google.common.base.p pVarM = e0VarRetrieveItineraryItems.k(getFilterDiningReservationWithId(str)).y(getFunctionItineraryItemToDiningItem()).k(u.j()).m();
            if (pVarM.d()) {
                return (DiningItem) pVarM.c();
            }
            return null;
        } catch (IOException unused) {
            return null;
        }
    }

    private long getExtendedReservationStartTimeInMillis(Date date) {
        Calendar calendarI = this.time.i();
        calendarI.setTime(date);
        calendarI.add(12, 60);
        return calendarI.getTimeInMillis();
    }

    private t<ItineraryItem> getFilterDiningReservationWithFacilityId(final String str) {
        return new t() { // from class: com.disney.wdpro.dine.service.manager.m
            public final boolean apply(Object obj) {
                return DineReservationOrchestrationManagerImpl.b(str, (ItineraryItem) obj);
            }
        };
    }

    private t<ItineraryItem> getFilterDiningReservationWithId(final String str) {
        return new t() { // from class: com.disney.wdpro.dine.service.manager.n
            public final boolean apply(Object obj) {
                return DineReservationOrchestrationManagerImpl.d(str, (ItineraryItem) obj);
            }
        };
    }

    private com.google.common.base.k<ItineraryItem, DiningItem> getFunctionItineraryItemToDiningItem() {
        return new com.google.common.base.k() { // from class: com.disney.wdpro.dine.service.manager.q
            public final Object apply(Object obj) {
                return DineReservationOrchestrationManagerImpl.a((ItineraryItem) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$filterDiningItemsForToday$1(ItineraryItem itineraryItem) {
        if (itineraryItem == null || y.b(itineraryItem.getId())) {
            return false;
        }
        return this.time.L(itineraryItem.getStartDateTime().getTime());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$filterEligibleReservations$3(ItineraryItem itineraryItem) {
        return (itineraryItem == null || itineraryItem.getStartDateTime() == null || this.time.w().getTime() > getExtendedReservationStartTimeInMillis(itineraryItem.getStartDateTime())) ? false : true;
    }

    private String processItineraryId(String str) {
        if (y.b(str)) {
            return "";
        }
        if (str.contains(";type=DINING")) {
            return str;
        }
        return str + ";type=DINING";
    }

    DiningItem getClosestDiningItem(ItineraryApiRequest itineraryApiRequest, String str) {
        try {
            e0 e0VarRetrieveItineraryItems = this.itineraryApiClient.retrieveItineraryItems(itineraryApiRequest);
            if (e0VarRetrieveItineraryItems != null) {
                v0 v0VarT = e0VarRetrieveItineraryItems.y(getFunctionItineraryItemToDiningItem()).k(getFilterDiningReservationWithFacilityId(str)).k(filterDiningItemsForToday()).k(filterEligibleReservations()).t();
                if (v0VarT.isEmpty()) {
                    return null;
                }
                return (DiningItem) v0VarT.get(0);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override // com.disney.wdpro.dine.service.manager.DineReservationOrchestrationManager
    public Future<DiningItem> retrieveNextReservationForFacility(String str) {
        String userSwid = this.authenticationManager.getUserSwid();
        s.t(userSwid, "Profile SWID is required.");
        return com.google.common.util.concurrent.i.e(getClosestDiningItem(new ItineraryApiRequest.Builder(userSwid, this.destinationCode).withItineraryTypes(v0.z(ItineraryType.DINING_ITINERARY_TYPE)).withGuestRoles(new GuestRole[]{GuestRole.PARTICIPANT_GUEST_ROLE}).withServiceCallSource(ItineraryServiceCallSource.DINING).build(), str));
    }

    @Override // com.disney.wdpro.dine.service.manager.DineReservationOrchestrationManager
    public Future<DiningItem> retrieveReservationDiningItem(String str) {
        DiningItem diningItem;
        String strProcessItineraryId = processItineraryId(str);
        ItineraryItem itineraryItemRetrieveItineraryItem = this.dineItineraryCacheManager.retrieveItineraryItem(strProcessItineraryId);
        if (itineraryItemRetrieveItineraryItem instanceof DiningItem) {
            diningItem = (DiningItem) itineraryItemRetrieveItineraryItem;
        } else {
            String userSwid = this.authenticationManager.getUserSwid();
            s.t(userSwid, "Profile SWID is required.");
            diningItem = getDiningItem(new ItineraryApiRequest.Builder(userSwid, this.destinationCode).withItineraryTypes(v0.z(ItineraryType.DINING_ITINERARY_TYPE)).withGuestRoles(new GuestRole[]{GuestRole.PARTICIPANT_GUEST_ROLE}).withServiceCallSource(ItineraryServiceCallSource.DINING).build(), strProcessItineraryId);
        }
        if (diningItem != null) {
            return com.google.common.util.concurrent.i.e(diningItem);
        }
        throw new IllegalStateException("Error in DineReservationOrchestrationManager#retrieveReservationDiningItem()");
    }
}
