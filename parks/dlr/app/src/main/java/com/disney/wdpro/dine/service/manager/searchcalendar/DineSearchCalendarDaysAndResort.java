package com.disney.wdpro.dine.service.manager.searchcalendar;

import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.j;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.commons.utils.d;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.model.DineCalendarDaysResponse;
import com.disney.wdpro.dine.model.DineSearchCalendarPresenter;
import com.disney.wdpro.dine.service.manager.DineSearchCalendarManager;
import com.disney.wdpro.dine.service.manager.searchcalendar.DineSearchCalendarDaysAndResort;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.business.GuestRole;
import com.disney.wdpro.service.business.ItineraryServiceCallSource;
import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.business.itinerary.ItineraryApiClient;
import com.disney.wdpro.service.business.itinerary.ItineraryApiRequest;
import com.disney.wdpro.service.model.dining.ResortReservation;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.service.model.resort_dlr.DlrResortItem;
import com.google.common.base.k;
import com.google.common.base.t;
import com.google.common.collect.e0;
import com.google.common.collect.g2;
import com.google.common.collect.n1;
import com.google.common.collect.s;
import java.io.IOException;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Singleton
public class DineSearchCalendarDaysAndResort implements DineSearchCalendarManager {
    private static final String AVAILABILITY_SERVICE = "availability-service";
    private static final String CALENDAR_DAYS = "calendar-days";
    private static final long DAY_IN_MILLIS = x.d(1);
    private static final String DESTINATIONS = "destinations";
    private static final String FACILITY_ID = "facilityId";
    private static final String SWID = "swid";
    private final a appVersionUtils;
    private final f authenticationManager;
    private final int calendarDays;
    private final j commonsEnvironment;
    private final SearchConfig config;
    private final DestinationCode destinationCode;
    private final ItineraryApiClient itineraryApiClient;
    private final y oAuthApiClient;
    private final RemoteConfiguration remoteConfiguration;
    private final x time;

    public static class SearchConfig {
        private final int additionalDays;
        private final int days;

        public SearchConfig(RemoteConfiguration remoteConfiguration) {
            int iIntValue = remoteConfiguration.getAsType("dineBookMaxNumberDays", Integer.class) != null ? ((Integer) remoteConfiguration.getAsType("dineBookMaxNumberDays", Integer.class)).intValue() : 0;
            int iIntValue2 = remoteConfiguration.getAsType("dineBookMaxNumberExtendedDays", Integer.class) != null ? ((Integer) remoteConfiguration.getAsType("dineBookMaxNumberExtendedDays", Integer.class)).intValue() : 0;
            this.days = iIntValue == 0 ? 60 : iIntValue;
            this.additionalDays = iIntValue2;
        }
    }

    @Inject
    public DineSearchCalendarDaysAndResort(ItineraryApiClient itineraryApiClient, y yVar, j jVar, RemoteConfiguration remoteConfiguration, a aVar, x xVar, SearchConfig searchConfig, DestinationCode destinationCode, f fVar) {
        this.itineraryApiClient = itineraryApiClient;
        this.oAuthApiClient = yVar;
        this.commonsEnvironment = jVar;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.time = xVar;
        this.config = searchConfig;
        this.calendarDays = searchConfig.days;
        this.destinationCode = destinationCode;
        this.authenticationManager = fVar;
    }

    public static /* synthetic */ ResortReservation b(ItineraryItem itineraryItem) {
        if (itineraryItem == null) {
            return null;
        }
        if (itineraryItem instanceof ResortItem) {
            ResortItem resortItem = (ResortItem) itineraryItem;
            return new ResortReservation.Builder().startDate(resortItem.getStartDateTime()).endDate(resortItem.getEndDateTime()).resortId(resortItem.getFacilityId()).reservationId(resortItem.getReservationNumber()).build();
        }
        if (!(itineraryItem instanceof DlrResortItem)) {
            return null;
        }
        DlrResortItem dlrResortItem = (DlrResortItem) itineraryItem;
        return new ResortReservation.Builder().startDate(dlrResortItem.getStartDateTime()).endDate(dlrResortItem.getEndDateTime()).resortId(dlrResortItem.getFacilityId()).reservationId(dlrResortItem.getReservationNumber()).build();
    }

    private long calculateDaysOver180(ResortReservation resortReservation, int i) {
        Calendar calendarI = this.time.i();
        Calendar calendarI2 = this.time.i();
        calendarI2.add(6, i);
        Calendar calendarI3 = this.time.i();
        calendarI3.setTime(resortReservation.getStartDate());
        Calendar calendarI4 = this.time.i();
        calendarI4.setTime(resortReservation.getEndDate());
        resetTo12AM(calendarI);
        resetTo12AM(calendarI2);
        resetTo12AM(calendarI3);
        resetTo12AM(calendarI4);
        g2 g2VarC = g2.c(calendarI, calendarI2);
        if (!g2VarC.e(calendarI3) || g2VarC.e(calendarI4)) {
            return 0L;
        }
        return getDayDifference(calendarI2, calendarI4);
    }

    private int getAddedDaysForCalendar(List<ResortReservation> list, final int i) {
        if (d.a(list)) {
            return 0;
        }
        int iIntValue = ((Integer) Collections.max(s.f(list, new k() { // from class: um.a
            public final Object apply(Object obj) {
                return this.a.lambda$getAddedDaysForCalendar$2(i, (ResortReservation) obj);
            }
        }))).intValue();
        return iIntValue > this.config.additionalDays ? this.config.additionalDays : iIntValue;
    }

    private long getDayDifference(Calendar calendar, Calendar calendar2) {
        return Math.abs(truncateDate(calendar2) - truncateDate(calendar)) / DAY_IN_MILLIS;
    }

    private t<ItineraryItem> getFilterResortItineraryItems() {
        return new t() { // from class: um.c
            public final boolean apply(Object obj) {
                return this.a.lambda$getFilterResortItineraryItems$0((ItineraryItem) obj);
            }
        };
    }

    private k<ItineraryItem, ResortReservation> getFunctionItineraryItemToResortReservation() {
        return new k() { // from class: um.b
            public final Object apply(Object obj) {
                return DineSearchCalendarDaysAndResort.b((ItineraryItem) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$getAddedDaysForCalendar$2(int i, ResortReservation resortReservation) {
        return Integer.valueOf((int) calculateDaysOver180(resortReservation, i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$getFilterResortItineraryItems$0(ItineraryItem itineraryItem) {
        Date startDateTime;
        return itineraryItem != null && ItineraryType.RESORT_ITINERARY_TYPE.getItemType().equalsIgnoreCase(itineraryItem.getType()) && (startDateTime = itineraryItem.getStartDateTime()) != null && startDateTime.after(this.time.w());
    }

    private void resetTo12AM(Calendar calendar) {
        calendar.set(10, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
    }

    private long truncateDate(Calendar calendar) {
        long timeInMillis = calendar.getTimeInMillis();
        return timeInMillis - (timeInMillis % DAY_IN_MILLIS);
    }

    public int fetchCalendarDays(String str, String str2) throws IOException {
        f0 f0VarI;
        l.d dVarG = this.oAuthApiClient.c(this.commonsEnvironment.getServiceBaseUrl(), DineCalendarDaysResponse.class).e().g(AVAILABILITY_SERVICE).g(DESTINATIONS).g(this.destinationCode.getOneSourceId().split(AnalyticsContextData.SEMICOLON_SYMBOL)[0]).g(CALENDAR_DAYS);
        if (!com.google.common.base.y.b(str2)) {
            dVarG.u("facilityId", str2.split(AnalyticsContextData.SEMICOLON_SYMBOL)[0]);
        }
        if (!com.google.common.base.y.b(str)) {
            dVarG.u(SWID, str);
        }
        dVarG.m().c();
        IOException iOException = null;
        try {
            f0VarI = dVarG.i();
        } catch (IOException e) {
            iOException = e;
            f0VarI = null;
        }
        if (iOException != null) {
            throw iOException;
        }
        DineCalendarDaysResponse dineCalendarDaysResponse = (DineCalendarDaysResponse) f0VarI.c();
        if (dineCalendarDaysResponse != null) {
            return dineCalendarDaysResponse.getSearchDate().getMaxDateNumber().intValue();
        }
        throw new IOException(String.format("HTTP response has status %s but body is empty", Integer.valueOf(f0VarI.d())));
    }

    public List<ResortReservation> fetchResortReservations(String str) throws IOException {
        e0 e0VarRetrieveItineraryItems = this.itineraryApiClient.retrieveItineraryItems(new ItineraryApiRequest.Builder(str, this.destinationCode).withGuestRoles(new GuestRole[]{GuestRole.PARTICIPANT_GUEST_ROLE}).withItineraryTypes(n1.l(new ItineraryType[]{ItineraryType.RESORT_ITINERARY_TYPE})).withServiceCallSource(ItineraryServiceCallSource.DINING).build());
        return e0VarRetrieveItineraryItems != null ? e0VarRetrieveItineraryItems.k(getFilterResortItineraryItems()).y(getFunctionItineraryItemToResortReservation()).t() : Collections.EMPTY_LIST;
    }

    @Override // com.disney.wdpro.dine.service.manager.DineSearchCalendarManager
    public int retrieveDefaultCalendarDaysToDisplay() {
        return this.calendarDays;
    }

    @Override // com.disney.wdpro.dine.service.manager.DineSearchCalendarManager
    public DineSearchCalendarPresenter retrieveSearchCalendarInfo(String str, String str2) {
        int i;
        int addedDaysForCalendar;
        DineSearchCalendarPresenter dineSearchCalendarPresenter = new DineSearchCalendarPresenter();
        int iFetchCalendarDays = this.calendarDays;
        List<ResortReservation> listFetchResortReservations = null;
        if (this.authenticationManager.isUserAuthenticated()) {
            try {
                listFetchResortReservations = fetchResortReservations(str);
            } catch (Exception e) {
                e.getMessage();
            }
            dineSearchCalendarPresenter.setResortReservations(listFetchResortReservations);
        }
        if (this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForDineEarlyBookingWindow", String.class), false) && !com.google.common.base.y.b(str2)) {
            try {
                iFetchCalendarDays = fetchCalendarDays(str, str2);
            } catch (IOException e2) {
                e2.getMessage();
            }
        } else if (this.authenticationManager.isUserAuthenticated()) {
            if (this.destinationCode == DestinationCode.WDW) {
                i = this.calendarDays;
                addedDaysForCalendar = getAddedDaysForCalendar(listFetchResortReservations, i);
            } else {
                i = this.calendarDays;
                addedDaysForCalendar = this.config.additionalDays;
            }
            iFetchCalendarDays = i + addedDaysForCalendar;
        }
        dineSearchCalendarPresenter.setCalendarDays(iFetchCalendarDays);
        return dineSearchCalendarPresenter;
    }
}
