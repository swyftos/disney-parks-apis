package com.disney.wdpro.secommerce.mvp.interactors;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.secommerce.SpecialEventCommerceConfiguration;
import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import com.disney.wdpro.secommerce.api.lexvas.SpecialEventsApiClient;
import com.disney.wdpro.secommerce.api.lexvas.SpecialEventsRequestData;
import com.disney.wdpro.secommerce.api.lexvas.SpecialEventsResponseEvent;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.secommerce.couchbase.CommerceGlobal;
import com.disney.wdpro.secommerce.mvp.models.AffiliationIdsResponse;
import com.disney.wdpro.secommerce.mvp.models.AgeGroup;
import com.disney.wdpro.secommerce.mvp.models.DiscountGroup;
import com.disney.wdpro.secommerce.mvp.models.EventDateInfo;
import com.disney.wdpro.secommerce.mvp.models.PriceGrid;
import com.disney.wdpro.secommerce.mvp.models.SpecialEventTicket;
import com.disney.wdpro.secommerce.mvp.models.SpecialEventTicketMedia;
import com.disney.wdpro.secommerce.mvp.models.SpecialEventTicketPrice;
import com.disney.wdpro.secommerce.mvp.models.SpecialEventsResponse;
import com.disney.wdpro.secommerce.ui.manager.CBCommerceSpecialEventsManager;
import com.disney.wdpro.secommerce.ui.manager.GlobalResourceManager;
import com.disney.wdpro.secommerce.ui.manager.SpecialEventCommerceDataManager;
import com.disney.wdpro.secommerce.ui.model.BrickItem;
import com.disney.wdpro.secommerce.ui.model.PricePerAgeGroup;
import com.disney.wdpro.secommerce.util.DateTimeUtil;
import com.disney.wdpro.secommerce.util.TextUtils;
import com.disney.wdpro.secommerce.util.provider.SpecialEventCommerceResourceProvider;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.business.GuestRole;
import com.disney.wdpro.service.business.ItineraryServiceCallSource;
import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.business.itinerary.ItineraryApiClient;
import com.disney.wdpro.service.business.itinerary.ItineraryApiRequest;
import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.dining.ResortReservation;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.google.common.base.k;
import com.google.common.base.t;
import com.google.common.base.y;
import com.google.common.collect.g0;
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import com.google.common.collect.y0;
import com.google.gson.JsonParseException;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes27.dex */
public class SpecialEventsBaseInteractor {
    protected static final String CATEGORY_SPECIAL_EVENT = "SpecialEvent";
    private static final int MAX_RESORT_RESERVATIONS = 70;
    private static final String PRICE_GRID_TYPE = "cal";
    private static final int TIMEOUT = 2;
    protected com.disney.wdpro.commons.utils.a appVersionUtils;
    protected AuthenticationManager authenticationManager;
    protected CBCommerceSpecialEventsManager cbCommerceSpecialEventsManager;
    protected GlobalResourceManager globalResourceManager;
    protected ItineraryApiClient itineraryApiClient;
    protected Locale locale;
    protected Profile profile;
    protected ProfileManager profileManager;
    protected RemoteConfiguration remoteConfiguration;
    private List<ResortReservation> resortReservations;
    private FetchResults result;
    protected SpecialEventCommerceConfiguration specialEventCommerceConfiguration;
    protected SpecialEventCommerceDataManager specialEventCommerceDataManager;
    protected SpecialEventCommerceResourceProvider specialEventCommerceResourceProvider;
    protected SpecialEventsApiClient specialEventsApiClient;
    private String ticketStatus;
    protected x time;
    protected TimeZone timeZone;

    protected static final class FetchResults {
        private Throwable error;
        private CountDownLatch ongoingDownloads;
        private SpecialEventTicket specialEventProductTypeResponse;
        private SpecialEventsResponse specialEventsResponse;
        private boolean isContentComplete = false;
        private volatile int downloadRequestsCount = 0;

        protected FetchResults() {
        }
    }

    protected class SpecialEventsFetchTask implements Runnable {
        private boolean hasResortReservations;
        private String productType;
        private FetchResults result;

        protected SpecialEventsFetchTask(FetchResults fetchResults, String str, boolean z) {
            this.result = fetchResults;
            this.productType = str;
            this.hasResortReservations = z;
        }

        private String getGuestResortReservations() {
            SpecialEventsBaseInteractor specialEventsBaseInteractor = SpecialEventsBaseInteractor.this;
            int i = 0;
            if (!specialEventsBaseInteractor.appVersionUtils.b((String) specialEventsBaseInteractor.remoteConfiguration.getAsType("minAppVersionForSpecialEventsGuestResortReservations", String.class), false) || com.disney.wdpro.commons.utils.d.a(SpecialEventsBaseInteractor.this.resortReservations)) {
                return null;
            }
            StringBuilder sb = new StringBuilder();
            for (ResortReservation resortReservation : SpecialEventsBaseInteractor.this.resortReservations) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(resortReservation.getEndDate());
                calendar.add(5, 1);
                String str = SpecialEventsBaseInteractor.this.time.h(resortReservation.getStartDate(), "yyyy-MM-dd") + ";" + SpecialEventsBaseInteractor.this.time.h(calendar.getTime(), "yyyy-MM-dd");
                if (!sb.toString().contains(str) && i < SpecialEventsBaseInteractor.MAX_RESORT_RESERVATIONS) {
                    i++;
                    sb.append(str);
                    sb.append(",");
                }
            }
            if (sb.toString().endsWith(",")) {
                sb.deleteCharAt(sb.length() - 1);
            }
            return sb.toString();
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                SpecialEventsRequestData specialEventsRequestDataBuild = SpecialEventsRequestData.builder().storeId(SpecialEventsBaseInteractor.this.specialEventCommerceConfiguration.getThemePark().getDisneyMobileStoreId()).contextId(SpecialEventsBaseInteractor.this.specialEventCommerceConfiguration.getThemePark().getContextId()).destination(SpecialEventsBaseInteractor.this.specialEventCommerceConfiguration.getThemePark().getDisneyStoreId()).useEnv2(SpecialEventsBaseInteractor.this.specialEventCommerceConfiguration.useEnv2()).category("SpecialEvent").lowestPriceCalendar(true).marketable(true).affiliations(SpecialEventsBaseInteractor.this.getAffiliations(this.hasResortReservations)).sellableOnDate(SpecialEventsBaseInteractor.this.specialEventCommerceConfiguration.getTicketSalesSellableDate() != null ? DateTimeUtil.getFormattedCalendar(SpecialEventsBaseInteractor.this.specialEventCommerceConfiguration.getTicketSalesSellableDate(), DateTimeUtil.DATE_TIME_FORMAT, SpecialEventsBaseInteractor.this.locale) : null).includeRenewal(false).priceGridType(SpecialEventsBaseInteractor.PRICE_GRID_TYPE).productType(this.productType).guestResortReservations(getGuestResortReservations()).build();
                if (y.b(this.productType)) {
                    this.result.specialEventsResponse = (SpecialEventsResponse) SpecialEventsBaseInteractor.this.specialEventsApiClient.getSpecialEventsResponse(specialEventsRequestDataBuild);
                } else {
                    this.result.specialEventProductTypeResponse = (SpecialEventTicket) SpecialEventsBaseInteractor.this.specialEventsApiClient.getSpecialEventsResponse(specialEventsRequestDataBuild);
                }
                this.result.isContentComplete = true;
            } catch (JsonParseException e) {
                this.result.error = e;
            } catch (IOException e2) {
                this.result.error = e2;
            } catch (Exception e3) {
                this.result.error = e3;
                SpecialEventsBaseInteractor.this.handleUnexpectedError(e3);
            }
            this.result.ongoingDownloads.countDown();
        }
    }

    @Inject
    public SpecialEventsBaseInteractor(SpecialEventCommerceResourceProvider specialEventCommerceResourceProvider, SpecialEventsApiClient specialEventsApiClient, SpecialEventCommerceConfiguration specialEventCommerceConfiguration, ProfileManager profileManager, AuthenticationManager authenticationManager, x xVar, SpecialEventCommerceDataManager specialEventCommerceDataManager, ItineraryApiClient itineraryApiClient, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, GlobalResourceManager globalResourceManager, CBCommerceSpecialEventsManager cBCommerceSpecialEventsManager) {
        this.specialEventCommerceConfiguration = specialEventCommerceConfiguration;
        this.profileManager = profileManager;
        this.authenticationManager = authenticationManager;
        this.specialEventCommerceResourceProvider = specialEventCommerceResourceProvider;
        this.specialEventCommerceDataManager = specialEventCommerceDataManager;
        this.specialEventsApiClient = specialEventsApiClient;
        this.itineraryApiClient = itineraryApiClient;
        this.locale = xVar.r();
        this.timeZone = xVar.F();
        this.time = xVar;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.globalResourceManager = globalResourceManager;
        this.cbCommerceSpecialEventsManager = cBCommerceSpecialEventsManager;
    }

    public static /* synthetic */ ResortReservation c(ItineraryItem itineraryItem) {
        if (itineraryItem == null) {
            return null;
        }
        ResortItem resortItem = (ResortItem) itineraryItem;
        return new ResortReservation.Builder().startDate(resortItem.getStartDateTime()).endDate(resortItem.getEndDateTime()).resortId(resortItem.getFacilityId()).reservationId(resortItem.getReservationNumber()).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getAffiliations(boolean z) {
        return TextUtils.appendWithSeparator(this.specialEventCommerceDataManager.getUserAffiliationList(z), ",");
    }

    private SpecialEventsResponseEvent getDataEvent(FetchResults fetchResults) {
        if (!fetchResults.isContentComplete) {
            return getFailedEvent(fetchResults.error);
        }
        SpecialEventsResponseEvent specialEventsResponseEvent = new SpecialEventsResponseEvent();
        specialEventsResponseEvent.setResult(fetchResults.specialEventsResponse != null ? fetchResults.specialEventsResponse : fetchResults.specialEventProductTypeResponse);
        return specialEventsResponseEvent;
    }

    private AgeGroup getEventAgeGroup(Map<String, Map<AgeGroup, EventDateInfo>> map) {
        return !com.disney.wdpro.commons.utils.d.b(map) ? map.entrySet().iterator().next().getValue().entrySet().iterator().next().getKey() : AgeGroup.UNDEFINED_AGE_GROUP;
    }

    private SpecialEventsResponseEvent getFailedEvent(Throwable th) {
        SpecialEventsResponseEvent specialEventsResponseEvent = new SpecialEventsResponseEvent();
        specialEventsResponseEvent.setError(th);
        return specialEventsResponseEvent;
    }

    private t<ItineraryItem> getFilterResortItineraryItems() {
        return new t() { // from class: com.disney.wdpro.secommerce.mvp.interactors.f
            public final boolean apply(Object obj) {
                return this.a.lambda$getFilterResortItineraryItems$1((ItineraryItem) obj);
            }
        };
    }

    private k<ItineraryItem, ResortReservation> getFunctionItineraryItemToResortReservation() {
        return new k() { // from class: com.disney.wdpro.secommerce.mvp.interactors.d
            public final Object apply(Object obj) {
                return SpecialEventsBaseInteractor.c((ItineraryItem) obj);
            }
        };
    }

    private Map<String, Map<AgeGroup, EventDateInfo>> getLowestPriceCalendar(Map<String, Map<String, EventDateInfo>> map, List<String> list) {
        List<ResortReservation> resortReservations = this.specialEventCommerceDataManager.getResortReservations();
        HashMap mapT = t1.t();
        for (Map.Entry<String, Map<String, EventDateInfo>> entry : map.entrySet()) {
            HashMap mapT2 = t1.t();
            for (Map.Entry<String, EventDateInfo> entry2 : entry.getValue().entrySet()) {
                EventDateInfo value = entry2.getValue();
                Date formattedDate = DateTimeUtil.getFormattedDate(value.getCanUseStartDateTime(), DateTimeUtil.DATE_TIME_FORMAT, this.locale);
                boolean zAreDatesInRange = DateTimeUtil.areDatesInRange(this.specialEventCommerceConfiguration.getTicketSalesSellableDate(), this.timeZone, DateTimeUtil.getFormattedDate(value.getSellableStartDateTime(), DateTimeUtil.DATE_TIME_FORMAT, this.locale), DateTimeUtil.getFormattedDate(value.getSellableEndDateTime(), DateTimeUtil.DATE_TIME_FORMAT, this.locale));
                Date formattedDate2 = DateTimeUtil.getFormattedDate(DateTimeUtil.getFormattedDate(formattedDate, DateTimeUtil.MONTH_DAY_YEAR_FORMAT, this.locale), DateTimeUtil.MONTH_DAY_YEAR_FORMAT, this.locale);
                if (zAreDatesInRange) {
                    if (com.disney.wdpro.commons.utils.d.a(resortReservations) || !(list.contains(SpecialEventCommerceConstants.RESORT) || list.contains("RESORT_APH") || list.contains("RESORT_DVC"))) {
                        mapT2.put(AgeGroup.fromString(entry2.getKey()), entry2.getValue());
                    } else {
                        for (ResortReservation resortReservation : resortReservations) {
                            Calendar calendar = Calendar.getInstance();
                            calendar.setTime(DateTimeUtil.shiftTimeZone(resortReservation.getStartDate(), value.getCanUseStartDateTime()));
                            Calendar calendar2 = Calendar.getInstance();
                            calendar2.setTime(DateTimeUtil.shiftTimeZone(resortReservation.getEndDate(), value.getCanUseStartDateTime()));
                            calendar2.add(5, 1);
                            if (formattedDate2.equals(calendar.getTime()) || formattedDate2.after(calendar.getTime())) {
                                if (formattedDate2.equals(calendar2.getTime()) || formattedDate2.before(calendar2.getTime())) {
                                    mapT2.put(AgeGroup.fromString(entry2.getKey()), entry2.getValue());
                                }
                            }
                        }
                    }
                }
            }
            if (!com.disney.wdpro.commons.utils.d.b(mapT2)) {
                mapT.put(entry.getKey(), mapT2);
            }
        }
        return mapT;
    }

    private Map<String, List<PricePerAgeGroup>> getLowestPrices(Map<String, Map<String, SpecialEventTicketPrice>> map) {
        HashMap mapT = t1.t();
        if (map == null) {
            return null;
        }
        for (Map.Entry<String, Map<String, SpecialEventTicketPrice>> entry : map.entrySet()) {
            ArrayList arrayListI = q1.i();
            for (Map.Entry<String, SpecialEventTicketPrice> entry2 : entry.getValue().entrySet()) {
                arrayListI.add(new PricePerAgeGroup.Builder().setId(entry2.getValue().getId()).setSKU(entry2.getValue().getSku()).setName(entry2.getValue().getName()).setAgeGroup(entry2.getValue().getAgeGroup()).setPrice(entry2.getValue().getPricePerDay()).setPricing(entry2.getValue().getPricing()).setSoldOut(entry2.getValue().isSoldOut()).build());
            }
            mapT.put(entry.getKey(), arrayListI);
        }
        final List listAsList = Arrays.asList("RESORT_DVC", "RESORT_APH", SpecialEventCommerceConstants.RESORT, SpecialEventCommerceConstants.DVC, SpecialEventCommerceConstants.APH, SpecialEventCommerceConstants.STD_GST);
        TreeMap treeMap = new TreeMap(new Comparator() { // from class: com.disney.wdpro.secommerce.mvp.interactors.e
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                List list = listAsList;
                return Integer.compare(list.indexOf((String) obj), list.indexOf((String) obj2));
            }
        });
        treeMap.putAll(mapT);
        return treeMap;
    }

    private List<Runnable> getRunnables(FetchResults fetchResults, String str, boolean z) {
        ArrayList arrayListI = q1.i();
        SpecialEventsFetchTask specialEventsFetchTask = new SpecialEventsFetchTask(fetchResults, str, z);
        fetchResults.downloadRequestsCount++;
        arrayListI.add(specialEventsFetchTask);
        return arrayListI;
    }

    private List<String> getTicketAffiliations(Map<String, Map<String, SpecialEventTicketPrice>> map) {
        if (map == null) {
            return null;
        }
        ArrayList arrayListI = q1.i();
        Iterator<String> it = map.keySet().iterator();
        while (it.hasNext()) {
            arrayListI.add(it.next());
        }
        return arrayListI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleUnexpectedError(Throwable th) {
        th.getMessage();
    }

    private boolean isComingSoon(SpecialEventTicket specialEventTicket) {
        if (SpecialEventCommerceConstants.COMING_SOON.equals(this.ticketStatus)) {
            return true;
        }
        if (y.b(specialEventTicket.getSellableStartDateTime())) {
            return false;
        }
        if (!DateTimeUtil.getCurrentTimeByTimeZone(this.specialEventCommerceConfiguration.getTicketSalesSellableDate(), this.timeZone).before(DateTimeUtil.getFormattedDate(specialEventTicket.getSellableStartDateTime(), DateTimeUtil.DATE_TIME_FORMAT, this.locale))) {
            return false;
        }
        this.ticketStatus = SpecialEventCommerceConstants.COMING_SOON;
        return true;
    }

    private boolean isMarketable(SpecialEventTicket specialEventTicket, String str) {
        if (specialEventTicket != null && specialEventTicket.isMarketable() && !y.b(str)) {
            return true;
        }
        this.ticketStatus = SpecialEventCommerceConstants.NOT_MARKETABLE;
        return false;
    }

    private boolean isSellable(SpecialEventTicket specialEventTicket, Map<String, Map<AgeGroup, EventDateInfo>> map) {
        if (specialEventTicket.isSellable() && !DateTimeUtil.areDatesEmpty(specialEventTicket.getSellableStartDateTime(), specialEventTicket.getSellableEndDateTime())) {
            if (DateTimeUtil.areDatesInRange(this.specialEventCommerceConfiguration.getTicketSalesSellableDate(), this.timeZone, DateTimeUtil.getFormattedDate(specialEventTicket.getSellableStartDateTime(), DateTimeUtil.DATE_TIME_FORMAT, this.locale), DateTimeUtil.getFormattedDate(specialEventTicket.getSellableEndDateTime(), DateTimeUtil.DATE_TIME_FORMAT, this.locale))) {
                if (com.disney.wdpro.commons.utils.d.b(map)) {
                    this.ticketStatus = SpecialEventCommerceConstants.COMING_SOON;
                    return false;
                }
                this.ticketStatus = SpecialEventCommerceConstants.SELLABLE;
                return true;
            }
        }
        this.ticketStatus = SpecialEventCommerceConstants.NOT_AVAILABLE;
        return false;
    }

    private boolean isSoldOut(SpecialEventTicket specialEventTicket, Map<String, Map<AgeGroup, EventDateInfo>> map) {
        if (specialEventTicket.isSoldOut()) {
            this.ticketStatus = SpecialEventCommerceConstants.SOLD_OUT;
            return true;
        }
        if (com.disney.wdpro.commons.utils.d.b(map)) {
            return false;
        }
        Iterator<Map<AgeGroup, EventDateInfo>> it = map.values().iterator();
        while (it.hasNext()) {
            int i = 0;
            int i2 = 0;
            for (Map.Entry<AgeGroup, EventDateInfo> entry : it.next().entrySet()) {
                int i3 = entry.getKey() == AgeGroup.ALL_AGES ? 1 : 2;
                if (!entry.getValue().isSoldOut()) {
                    i++;
                }
                i2 = i3;
            }
            if (i == i2) {
                return false;
            }
        }
        this.ticketStatus = SpecialEventCommerceConstants.SOLD_OUT;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$getFilterResortItineraryItems$1(ItineraryItem itineraryItem) {
        boolean z;
        if (itineraryItem != null && ItineraryType.RESORT_ITINERARY_TYPE.getItemType().equalsIgnoreCase(itineraryItem.getType())) {
            Iterator<CommerceGlobal.ResortId> it = this.globalResourceManager.getAllowedResortsListConfig().iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                if (it.next().getOneSource().equals(((ResortItem) itineraryItem).getFacilityId().toLowerCase().replace(";entityType=resort".toLowerCase(), ""))) {
                    z = true;
                    break;
                }
            }
            Date startDateTime = itineraryItem.getStartDateTime();
            if (startDateTime != null && startDateTime.after(this.time.w()) && ((ResortItem) itineraryItem).getFacilityId() != null && z) {
                return true;
            }
        }
        return false;
    }

    public BrickItem createBrickItem(SpecialEventTicket specialEventTicket) {
        String url = null;
        if (specialEventTicket == null) {
            return null;
        }
        List<String> listI = q1.i();
        BrickItem.Builder builder = new BrickItem.Builder(specialEventTicket.getId(), specialEventTicket.getName());
        if (!com.disney.wdpro.commons.utils.d.b(specialEventTicket.getLowestPrices())) {
            listI = getTicketAffiliations(specialEventTicket.getLowestPrices());
        }
        if (specialEventTicket.getDiscountGroups() != null && specialEventTicket.getDiscountGroups().d()) {
            HashMap mapT = t1.t();
            HashMap mapT2 = t1.t();
            for (DiscountGroup discountGroup : (List) specialEventTicket.getDiscountGroups().c()) {
                if (discountGroup.getPriceGrid() != null && discountGroup.getPriceGrid().d()) {
                    for (PriceGrid priceGrid : (List) discountGroup.getPriceGrid().c()) {
                        if (priceGrid.getNames() != null) {
                            mapT.put(priceGrid.getProductInstanceId(), priceGrid.getNames());
                        }
                        if (priceGrid.getPolicyIds() != null && priceGrid.getPolicyIds().d()) {
                            mapT2.put(priceGrid.getProductInstanceId(), (List) priceGrid.getPolicyIds().c());
                        }
                    }
                }
            }
            builder.setProductInstanceNamesByIdMap(mapT);
            builder.setPolicyIdsMap(mapT2);
        }
        Map<String, Map<AgeGroup, EventDateInfo>> mapT3 = t1.t();
        if (specialEventTicket.getLowestPriceCalendarDates() != null && specialEventTicket.getLowestPriceCalendarDates().d()) {
            mapT3 = getLowestPriceCalendar((Map) specialEventTicket.getLowestPriceCalendarDates().c(), listI);
            builder.setLowestPriceCalendarMap(mapT3);
            builder.setAllAges(getEventAgeGroup(mapT3).equals(AgeGroup.ALL_AGES));
        }
        builder.setEventStartDate(specialEventTicket.getCanUseStartDateTime());
        builder.setEventEndDate(specialEventTicket.getCanUseEndDateTime());
        builder.setEventSellableStartDate(specialEventTicket.getSellableStartDateTime());
        builder.setEventSellableEndDate(specialEventTicket.getSellableEndDateTime());
        builder.setMaxNumberOfTickets(specialEventTicket.getMaxNumberOfTickets());
        SpecialEventTicketMedia specialEventTicketMedia = (specialEventTicket.getMediaCollection() == null || !specialEventTicket.getMediaCollection().d()) ? null : (SpecialEventTicketMedia) ((Map) specialEventTicket.getMediaCollection().c()).get(SpecialEventCommerceConstants.FINDER_DETAILS_NARROW_HERO);
        if (specialEventTicketMedia != null) {
            url = specialEventTicketMedia.getUrl();
            builder.setEventImage(url);
            builder.setEventImageAlt(specialEventTicketMedia.getAlt());
        }
        boolean zIsMarketable = isMarketable(specialEventTicket, url);
        builder.setMarketable(zIsMarketable);
        if (zIsMarketable) {
            if (isSoldOut(specialEventTicket, mapT3)) {
                builder.setSoldOut(true);
            } else {
                builder.setSellable(isSellable(specialEventTicket, mapT3));
                builder.setComingSoon(isComingSoon(specialEventTicket));
            }
        }
        builder.setTicketStatus(this.ticketStatus);
        if (specialEventTicket.getDescriptions().get("facilityId") != null) {
            builder.setFacilityID(specialEventTicket.getDescriptions().get("facilityId"));
        }
        builder.setParkName(specialEventTicket.getDescriptions().get(SpecialEventCommerceConstants.MOBILE_PARK_NAME_DISPLAY));
        builder.setDescription(specialEventTicket.getDescriptions().get(SpecialEventCommerceConstants.CONFIG_DESCRIPTION));
        builder.setDisclaimer(specialEventTicket.getDescriptions().get(SpecialEventCommerceConstants.DISCLAIMER));
        builder.setLearnMore(specialEventTicket.getDescriptions().get(SpecialEventCommerceConstants.MOBILE_LEARN_MORE_CONFIG_DESCRIP));
        builder.setLearnMoreLink(specialEventTicket.getDescriptions().get(SpecialEventCommerceConstants.MOBILE_LEARN_MORE_LINK_TEXT));
        builder.setListDescription(specialEventTicket.getDescriptions().get(SpecialEventCommerceConstants.LIST_DESCRIPTION));
        builder.setMobileListDescription(specialEventTicket.getDescriptions().get(SpecialEventCommerceConstants.MOBILE_LIST_DESCRIPTION));
        builder.setPolicies(new ArrayList(specialEventTicket.getPolicies().values()));
        builder.setCalendarThreshold(specialEventTicket.getCalendarThreshold());
        builder.setLowestPricesByAffiliationMap(getLowestPrices(specialEventTicket.getLowestPrices()));
        builder.setTicketAffiliations(listI);
        builder.setCategory(specialEventTicket.getCategory());
        builder.setNotAvailableLabelString(this.cbCommerceSpecialEventsManager.getBrickString(CBSpecialEventsConstants.NOT_AVAILABLE_LABEL));
        builder.setComingSoonLabelString(this.cbCommerceSpecialEventsManager.getBrickString(CBSpecialEventsConstants.COMING_SOON_LABEL));
        builder.setSoldOutLabelString(this.cbCommerceSpecialEventsManager.getBrickString(CBSpecialEventsConstants.SOLD_OUT_LABEL));
        builder.setSelectDatesLabelString(this.cbCommerceSpecialEventsManager.getBrickString(CBSpecialEventsConstants.SELECT_DATES));
        builder.setSelectDatesRangeLabelString(this.cbCommerceSpecialEventsManager.getBrickString(CBSpecialEventsConstants.SELECT_DATES_RANGE));
        builder.setLearnMoreLabelString(this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.LEARN_MORE_LABEL));
        builder.setLearnMoreAccessibilityLabelString(this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.LEARN_MORE_ACCESSIBILITY_LABEL));
        builder.setSpecialEventTitleString(this.cbCommerceSpecialEventsManager.getLandingString(CBSpecialEventsConstants.TITLE));
        builder.setAdultLabelString(this.cbCommerceSpecialEventsManager.getBrickString(CBSpecialEventsConstants.ADULT_AGE_LABEL));
        builder.setChildLabelString(this.cbCommerceSpecialEventsManager.getBrickString(CBSpecialEventsConstants.CHILD_AGE_LABEL));
        builder.setChildLabelAccessibilityString(this.cbCommerceSpecialEventsManager.getBrickString(CBSpecialEventsConstants.CHILD_AGE_LABEL_ACCESSIBILITY));
        builder.setAllAgesLabelString(this.cbCommerceSpecialEventsManager.getBrickString(CBSpecialEventsConstants.ALL_AGES_LABEL));
        builder.setPricesPlusTaxFromLabel(this.cbCommerceSpecialEventsManager.getBrickString(CBSpecialEventsConstants.PRICES_PLUS_TAX_FROM_LABEL));
        BrickItem brickItemBuild = builder.build();
        this.specialEventCommerceDataManager.setSelectedBrickItem(brickItemBuild);
        return brickItemBuild;
    }

    public List<ResortReservation> fetchResortReservations(String str) {
        DestinationCode destinationCode = DestinationCode.WDW;
        if (!destinationCode.getDestinationCode().equalsIgnoreCase(this.specialEventCommerceConfiguration.getThemePark().getDisneyThemeParkKey())) {
            destinationCode = DestinationCode.DLR;
        }
        try {
            g0<ItineraryItem> g0VarRetrieveItineraryItems = this.itineraryApiClient.retrieveItineraryItems(new ItineraryApiRequest.Builder(str, destinationCode).withGuestRoles(GuestRole.PARTICIPANT_GUEST_ROLE).withItineraryTypes(q1.l(new ItineraryType[]{ItineraryType.RESORT_ITINERARY_TYPE})).withServiceCallSource(ItineraryServiceCallSource.DINING).build());
            y0 y0VarU = g0VarRetrieveItineraryItems != null ? g0VarRetrieveItineraryItems.k(getFilterResortItineraryItems()).y(getFunctionItineraryItemToResortReservation()).u() : Collections.EMPTY_LIST;
            this.resortReservations = y0VarU;
            this.specialEventCommerceDataManager.setResortReservations(y0VarU);
            return this.resortReservations;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public SpecialEventsResponseEvent fetchSpecialEventsSynchronously(String str, AffiliationIdsResponse affiliationIdsResponse) {
        boolean z;
        try {
            this.profile = this.profileManager.getAggregatedProfile();
        } catch (Exception e) {
            e.getMessage();
        }
        this.result = new FetchResults();
        if (affiliationIdsResponse != null && !com.disney.wdpro.commons.utils.d.a(affiliationIdsResponse.getEntries())) {
            Iterator<AffiliationIdsResponse.Entry> it = affiliationIdsResponse.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                if (it.next().getId().contains(SpecialEventCommerceConstants.RESORT)) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        this.specialEventCommerceDataManager.setResortAffiliationsAllowed(z);
        boolean z2 = this.authenticationManager.isUserAuthenticated() && z && !com.disney.wdpro.commons.utils.d.a(fetchResortReservations(this.authenticationManager.getUserSwid()));
        if (!z2) {
            this.resortReservations = null;
            this.specialEventCommerceDataManager.setResortReservations(null);
        }
        List<Runnable> runnables = getRunnables(this.result, str, z2);
        this.result.ongoingDownloads = new CountDownLatch(this.result.downloadRequestsCount);
        for (int i = 0; i < this.result.downloadRequestsCount; i++) {
            CompletableFuture.runAsync(runnables.get(i));
        }
        try {
            return !this.result.ongoingDownloads.await(2L, TimeUnit.MINUTES) ? getFailedEvent(new Throwable("TimeOut!")) : getDataEvent(this.result);
        } catch (Exception e2) {
            return getFailedEvent(e2);
        }
    }

    public String getUserDefaultAffiliation() {
        return this.specialEventCommerceDataManager.getUserDefaultAffiliation();
    }

    public void setSelectedTicketDefaultAffiliation(BrickItem brickItem) {
        BigDecimal price = BigDecimal.ZERO;
        String userDefaultAffiliation = this.specialEventCommerceDataManager.getUserDefaultAffiliation();
        this.specialEventCommerceDataManager.setSelectedBrickItem(brickItem);
        Iterator<String> it = this.specialEventCommerceDataManager.getUserAffiliationList().iterator();
        while (it.hasNext()) {
            if (brickItem.getTicketAffiliations().contains(it.next().replace(Affiliations.Affiliation.AffiliationType.PASSHOLDER.getValue(), SpecialEventCommerceConstants.APH))) {
                Map<String, List<PricePerAgeGroup>> lowestPricesByAffiliationMap = brickItem.getLowestPricesByAffiliationMap();
                if (!com.disney.wdpro.commons.utils.d.b(lowestPricesByAffiliationMap)) {
                    for (Map.Entry<String, List<PricePerAgeGroup>> entry : lowestPricesByAffiliationMap.entrySet()) {
                        for (PricePerAgeGroup pricePerAgeGroup : entry.getValue()) {
                            if (!pricePerAgeGroup.getAgeGroup().equals(SpecialEventCommerceConstants.CHILD) && (price.equals(BigDecimal.ZERO) || pricePerAgeGroup.getPrice().floatValue() < price.floatValue())) {
                                price = pricePerAgeGroup.getPrice();
                                userDefaultAffiliation = entry.getKey();
                            }
                        }
                    }
                }
            }
        }
        this.specialEventCommerceDataManager.updateSelectedAffiliation(userDefaultAffiliation);
    }
}
