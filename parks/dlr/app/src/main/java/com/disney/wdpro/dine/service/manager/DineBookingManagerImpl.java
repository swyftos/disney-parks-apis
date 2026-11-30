package com.disney.wdpro.dine.service.manager;

import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.di.DineBookingModule;
import com.disney.wdpro.dine.model.DineAvailabilityPresenter;
import com.disney.wdpro.dine.model.DineBookingSearchResult;
import com.disney.wdpro.dine.model.DineConflictReservationItem;
import com.disney.wdpro.dine.model.DineReservationItemPresenter;
import com.disney.wdpro.dine.model.DineSearchCalendarPresenter;
import com.disney.wdpro.dine.model.DineTime;
import com.disney.wdpro.dine.model.DiningAvailabilitySearchCriteria;
import com.disney.wdpro.dine.model.TimeIntervalDineTime;
import com.disney.wdpro.dine.model.TimeSliderItem;
import com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaDetailsModel;
import com.disney.wdpro.dine.mvvm.common.model.DateRangeUtil;
import com.disney.wdpro.dine.mvvm.common.model.TimeExtensionsUtil;
import com.disney.wdpro.dine.util.Constants;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.dine.util.DineUtils;
import com.disney.wdpro.dine.util.FacilityFacetHelper;
import com.disney.wdpro.dine.util.TimeFormatUtility;
import com.disney.wdpro.facility.model.ClosedRestaurantEntry;
import com.disney.wdpro.facility.model.MealPeriod;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.business.ItineraryServiceCallSource;
import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.business.dining.DineOfferConflicts;
import com.disney.wdpro.service.business.dining.DiningApiClient;
import com.disney.wdpro.service.business.itinerary.ItineraryApiClient;
import com.disney.wdpro.service.business.itinerary.ItineraryApiRequest;
import com.disney.wdpro.service.dto.LinkDTO;
import com.disney.wdpro.service.model.dining.DineOffer;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.service.model.dining.DiningItemsOrder;
import com.disney.wdpro.service.model.dining.DiningOrder;
import com.disney.wdpro.service.model.dining.DiningReservationDetails;
import com.disney.wdpro.service.model.dining.ResortReservation;
import com.disney.wdpro.service.model.dining.SubmitOrderModel;
import com.disney.wdpro.service.model.dining.explorer.ExplorerDiningAvailability;
import com.disney.wdpro.service.model.dining.explorer.ExplorerDiningAvailableTime;
import com.disney.wdpro.service.model.dining.explorer.ExplorerDiningAvailableTimeWrapper;
import com.disney.wdpro.service.model.dining.explorer.ExplorerDiningOffer;
import com.disney.wdpro.service.model.dining.explorer.ExplorerDiningProduct;
import com.disney.wdpro.service.model.dining.explorer.ExplorerFacetValue;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.disney.wdpro.service.model.resort.Accommodation;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.service.util.URLUtils;
import com.google.common.base.s;
import com.google.common.base.t;
import com.google.common.base.y;
import com.google.common.collect.e0;
import com.google.common.collect.n1;
import com.google.common.collect.q1;
import com.google.common.collect.v0;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Future;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import yn.z;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Singleton
public class DineBookingManagerImpl implements DineBookingManager {
    private final com.disney.wdpro.commons.utils.a appVersionUtils;
    private final com.disney.wdpro.httpclient.authentication.f authenticationManager;
    private final yn.d closedRestaurantsRepository;
    private final FacilityFacetHelper dineFacilityFacetHelper;
    private final Set<String> mCancelledReservationConfirmationNumbers;
    private final DestinationCode mDestinationCode;
    private final DineSearchCalendarManager mDineSearchCalendarManager;
    private final DiningApiClient mDiningApiClient;
    private final yn.l mFacilityRepository;
    private final ItineraryApiClient mItineraryApiClient;
    private final z mMealPeriodRepository;
    private final ProfileManager profileManager;
    private final RemoteConfiguration remoteConfiguration;
    private final com.disney.wdpro.facilityui.manager.n syncFacilityManager;
    private final x time;

    @Inject
    public DineBookingManagerImpl(yn.l lVar, ItineraryApiClient itineraryApiClient, DineSearchCalendarManager dineSearchCalendarManager, DiningApiClient diningApiClient, DestinationCode destinationCode, x xVar, z zVar, @Named(DineBookingModule.SYNCHRONOUS_FACILITY_MANAGER_INJECT_PARAM) com.disney.wdpro.facilityui.manager.n nVar, yn.d dVar, FacilityFacetHelper facilityFacetHelper, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, ProfileManager profileManager, com.disney.wdpro.httpclient.authentication.f fVar) {
        s.t(diningApiClient, "DiningApiClient is required.");
        s.t(fVar, "AuthenticationManager is required.");
        s.t(destinationCode, "DestinationCode is required.");
        this.mDiningApiClient = diningApiClient;
        this.mDestinationCode = destinationCode;
        this.mFacilityRepository = lVar;
        this.mItineraryApiClient = itineraryApiClient;
        this.mDineSearchCalendarManager = dineSearchCalendarManager;
        this.mCancelledReservationConfirmationNumbers = new HashSet();
        this.mMealPeriodRepository = zVar;
        this.time = xVar;
        this.syncFacilityManager = nVar;
        this.closedRestaurantsRepository = dVar;
        this.dineFacilityFacetHelper = facilityFacetHelper;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.profileManager = profileManager;
        this.authenticationManager = fVar;
    }

    public static /* synthetic */ boolean a(Accommodation accommodation) {
        return (accommodation == null || accommodation.getPackageEntitlement() == null || com.disney.wdpro.commons.utils.d.a(accommodation.getPackageEntitlement().getDiningPlans())) ? false : true;
    }

    public static /* synthetic */ int b(DineTime dineTime, DineTime dineTime2) {
        if (dineTime == null && dineTime2 == null) {
            return 0;
        }
        if (dineTime == null) {
            return 1;
        }
        if (dineTime2 == null) {
            return -1;
        }
        return dineTime.getCalendarTime().compareTo(dineTime2.getCalendarTime());
    }

    public static /* synthetic */ boolean c(String str, ExplorerDiningAvailableTimeWrapper explorerDiningAvailableTimeWrapper) {
        return explorerDiningAvailableTimeWrapper != null && str.equals(explorerDiningAvailableTimeWrapper.getFacilityId());
    }

    private List<Date> createOpenDates(Map<String, Date> map, int i, SimpleDateFormat simpleDateFormat) {
        Calendar calendarI = this.time.i();
        Calendar calendarI2 = this.time.i();
        calendarI2.add(5, i);
        ArrayList arrayList = new ArrayList();
        do {
            if (map.get(simpleDateFormat.format(calendarI.getTime())) == null) {
                arrayList.add(calendarI.getTime());
            }
            calendarI.add(5, 1);
        } while (!calendarI.after(calendarI2));
        return arrayList;
    }

    private List<n70.e> createsOnlyOpenDates(int i) {
        Calendar calendarI = this.time.i();
        Calendar calendarI2 = this.time.i();
        calendarI2.add(5, i);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new n70.e(calendarI, calendarI2));
        return arrayList;
    }

    public static /* synthetic */ boolean e(DineBookingSearchResult dineBookingSearchResult) {
        return (dineBookingSearchResult == null || dineBookingSearchResult.getFinderItem() == null) ? false : true;
    }

    private List<ro.x> filterFinderItems(Iterable<ro.x> iterable, ro.q qVar) {
        if (iterable == null) {
            return Collections.EMPTY_LIST;
        }
        return qVar == null ? v0.q(iterable) : v0.q(qVar.h(iterable, this.mFacilityRepository));
    }

    public static /* synthetic */ boolean g(DineOfferConflicts.DineConflictItems dineConflictItems) {
        return (dineConflictItems == null || dineConflictItems.getConflictItem() == null) ? false : true;
    }

    private DineConflictReservationItem getConflictingReservationItem(String str, String str2, String str3) throws IOException {
        DineConflictReservationItem dineConflictReservationItem = new DineConflictReservationItem();
        DineOfferConflicts conflictReservations = this.mDiningApiClient.getConflictReservations(this.authenticationManager.getUserSwid(), str3 + ";type=xid", str, str2, this.mDestinationCode);
        dineConflictReservationItem.setConflict(conflictReservations.isConflict());
        List<DineOfferConflicts.DineConflictItems> conflictItems = conflictReservations.getConflictItems();
        if (!e0.p(conflictItems).k(new t() { // from class: com.disney.wdpro.dine.service.manager.e
            public final boolean apply(Object obj) {
                return DineBookingManagerImpl.g((DineOfferConflicts.DineConflictItems) obj);
            }
        }).y(new com.google.common.base.k() { // from class: com.disney.wdpro.dine.service.manager.f
            public final Object apply(Object obj) {
                return ((DineOfferConflicts.DineConflictItems) obj).getConflictItem().getFacilityId();
            }
        }).v().a().isEmpty()) {
            for (DineOfferConflicts.DineConflictItems dineConflictItems : conflictItems) {
                DineReservationItemPresenter dineReservationItemPresenter = new DineReservationItemPresenter();
                DiningItem conflictItem = dineConflictItems.getConflictItem();
                dineReservationItemPresenter.setDiningItem(conflictItem);
                dineReservationItemPresenter.setFinderItem(getFinderItemById(conflictItem.getFacilityId()));
                dineReservationItemPresenter.setCancelEligible(dineConflictItems.isCancelEligible());
                dineReservationItemPresenter.setModifyEligible(dineConflictItems.isModifyEligible());
                dineConflictReservationItem.getDiningReservationsWithFacilities().add(dineReservationItemPresenter);
            }
        }
        return dineConflictReservationItem;
    }

    private Map<DineTime, String> getExplorerAvailableTimes(List<ExplorerDiningOffer> list, boolean z) {
        if (com.disney.wdpro.commons.utils.d.a(list)) {
            return Collections.EMPTY_MAP;
        }
        TreeMap treeMap = new TreeMap(new Comparator() { // from class: com.disney.wdpro.dine.service.manager.g
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return DineBookingManagerImpl.i((DineTime) obj, (DineTime) obj2);
            }
        });
        for (ExplorerDiningOffer explorerDiningOffer : list) {
            if (z) {
                try {
                    if (explorerDiningOffer.getFacets() == null) {
                        break;
                    }
                    if (explorerDiningOffer.getFacets().getFacetMap() == null) {
                        break;
                    }
                    if (com.disney.wdpro.commons.utils.d.a((Collection) explorerDiningOffer.getFacets().getFacetMap().get(DineConstants.MOBILITY_DISABILITY_FACET))) {
                        break;
                    }
                    if (e0.p((List) explorerDiningOffer.getFacets().getFacetMap().get(DineConstants.MOBILITY_DISABILITY_FACET)).k(new t() { // from class: com.disney.wdpro.dine.service.manager.h
                        public final boolean apply(Object obj) {
                            return DineBookingManagerImpl.h((ExplorerFacetValue) obj);
                        }
                    }).isEmpty()) {
                        break;
                    }
                } catch (ParseException unused) {
                    explorerDiningOffer.getTime();
                }
            }
            TimeIntervalDineTime timeIntervalDineTime = new TimeIntervalDineTime(this.time, explorerDiningOffer.getTime(), TimeFormatUtility.getShortTwentyFourHoursTimeFormatter(this.time));
            if (treeMap.get(timeIntervalDineTime) == null) {
                treeMap.put(timeIntervalDineTime, explorerDiningOffer.getUrl());
            }
        }
        return treeMap;
    }

    private Map<DineTime, String> getExplorerAvailableTimesPerProduct(ExplorerDiningProduct explorerDiningProduct, boolean z) {
        if (explorerDiningProduct == null) {
            return Collections.EMPTY_MAP;
        }
        TreeMap treeMap = new TreeMap(new Comparator() { // from class: com.disney.wdpro.dine.service.manager.i
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return DineBookingManagerImpl.b((DineTime) obj, (DineTime) obj2);
            }
        });
        if (explorerDiningProduct.getOffers().d()) {
            treeMap.putAll(getExplorerAvailableTimes((List) explorerDiningProduct.getOffers().c(), z));
        }
        return treeMap;
    }

    private List<DineBookingSearchResult> getExplorerDiningAvailableTimeMapper(Collection<ExplorerDiningAvailableTimeWrapper> collection, boolean z, boolean z2) {
        Map facetMap;
        ArrayList arrayListI = n1.i();
        if (!com.disney.wdpro.commons.utils.d.a(collection)) {
            for (ExplorerDiningAvailableTimeWrapper explorerDiningAvailableTimeWrapper : collection) {
                if (!com.disney.wdpro.commons.utils.d.a(explorerDiningAvailableTimeWrapper.getAvailableTimes())) {
                    for (ExplorerDiningAvailableTime explorerDiningAvailableTime : explorerDiningAvailableTimeWrapper.getAvailableTimes()) {
                        DineBookingSearchResult dineBookingSearchResult = new DineBookingSearchResult();
                        dineBookingSearchResult.setFinderItem(getFinderItemById(explorerDiningAvailableTimeWrapper.getFacilityId()));
                        if (explorerDiningAvailableTime.getUnavailableReason().d()) {
                            dineBookingSearchResult.setUnavailableReason((String) explorerDiningAvailableTime.getUnavailableReason().c());
                        }
                        com.google.common.base.p pVarA = com.google.common.base.p.a();
                        List<ExplorerDiningProduct> products = explorerDiningAvailableTime.getProducts();
                        if (!com.disney.wdpro.commons.utils.d.a(products)) {
                            pVarA = ((ExplorerDiningProduct) products.get(0)).getOffers();
                            HashMap mapT = q1.t();
                            for (ExplorerDiningProduct explorerDiningProduct : products) {
                                Map<DineTime, String> explorerAvailableTimesPerProduct = getExplorerAvailableTimesPerProduct(explorerDiningProduct, z2);
                                if (!com.disney.wdpro.commons.utils.d.b(explorerAvailableTimesPerProduct)) {
                                    mapT.put(explorerDiningProduct, explorerAvailableTimesPerProduct);
                                }
                            }
                            dineBookingSearchResult.setAvailableTimes(mapT);
                        }
                        if (z && (explorerDiningAvailableTime.getId().d() || explorerDiningAvailableTimeWrapper.getFacilityId().toLowerCase().contains(DineConstants.DINNER_SHOW_ENTITY_TYPE.toLowerCase()))) {
                            dineBookingSearchResult.setShowViewAvailableOptionsCTA(true);
                            arrayListI.add(dineBookingSearchResult);
                            break;
                        }
                        if (explorerDiningAvailableTime.getId().d()) {
                            dineBookingSearchResult.setChildFinderItem(getFinderItemById((String) explorerDiningAvailableTime.getId().c()));
                            if (pVarA.d() && !com.disney.wdpro.commons.utils.d.a((Collection) pVarA.c()) && ((ExplorerDiningOffer) ((List) pVarA.c()).get(0)).getFacets() != null && (facetMap = ((ExplorerDiningOffer) ((List) pVarA.c()).get(0)).getFacets().getFacetMap()) != null && !com.disney.wdpro.commons.utils.d.a((Collection) facetMap.get("priceRange"))) {
                                dineBookingSearchResult.setAdultPrice(((ExplorerFacetValue) ((List) facetMap.get("priceRange")).get(0)).getValue().replaceAll(Constants.REGEX_DINE_PRICE_RANGE_SYMBOL, "").trim());
                            }
                        }
                        arrayListI.add(dineBookingSearchResult);
                    }
                }
            }
        }
        return arrayListI;
    }

    private MealPeriod getFacilityMealPeriod(String str, String str2, Calendar calendar) {
        s.s(str);
        s.s(calendar);
        List listB = this.mMealPeriodRepository.b(str, calendar);
        if (!com.disney.wdpro.commons.utils.d.a(listB)) {
            return (MealPeriod) listB.get(0);
        }
        List listC = this.mMealPeriodRepository.c(str, calendar);
        if (com.disney.wdpro.commons.utils.d.a(listB)) {
            return getMealPeriodForDate(str, str2, calendar);
        }
        com.google.common.base.p<MealPeriod> pVarFindMealPeriodForCalendar = DineUtils.findMealPeriodForCalendar(str2, this.time, listC, calendar);
        return pVarFindMealPeriodForCalendar.d() ? (MealPeriod) pVarFindMealPeriodForCalendar.c() : getMealPeriodForDate(str, str2, calendar);
    }

    private ro.x getFinderItemById(String str) {
        com.disney.wdpro.facilityui.manager.n.d dVarN = this.syncFacilityManager.n(str);
        ro.x xVar = (ro.x) dVarN.getPayload();
        if (!dVarN.isSuccess() || xVar == null) {
            return null;
        }
        return xVar;
    }

    private MealPeriod getMealPeriodForDate(String str, String str2, Calendar calendar) {
        return (MealPeriod) DineUtils.findMealPeriodForCalendar(str2, this.time, this.mMealPeriodRepository.a(str), calendar).h();
    }

    private List<TimeSliderItem> getReservationTimesAvailable(String str, Calendar calendar) {
        ArrayList arrayListI = n1.i();
        List<MealPeriod> listC = this.mMealPeriodRepository.c(str, calendar);
        if (!com.disney.wdpro.commons.utils.d.a(listC)) {
            try {
                for (MealPeriod mealPeriod : listC) {
                    if (mealPeriod != null && isValidMealPeriod(mealPeriod) && isValidExperience(str, mealPeriod)) {
                        String[] strArrSplit = mealPeriod.getEndTime().split(":");
                        Calendar calendarI = this.time.i();
                        calendarI.set(11, Integer.valueOf(strArrSplit[0]).intValue());
                        calendarI.set(12, Integer.valueOf(strArrSplit[1]).intValue());
                        calendarI.set(13, Integer.valueOf(strArrSplit[2]).intValue());
                        String[] strArrSplit2 = mealPeriod.getStartTime().split(":");
                        Calendar calendarI2 = this.time.i();
                        calendarI2.set(11, Integer.valueOf(strArrSplit2[0]).intValue());
                        calendarI2.set(12, Integer.valueOf(strArrSplit2[1]).intValue());
                        calendarI2.set(13, Integer.valueOf(strArrSplit2[2]).intValue());
                        boolean zL = this.time.L(calendar.getTimeInMillis());
                        do {
                            TimeIntervalDineTime timeIntervalDineTime = new TimeIntervalDineTime((Calendar) calendarI2.clone());
                            calendarI2.add(12, 30);
                            if (!zL || timeIntervalDineTime.isValidAtTime(this.time.i())) {
                                TimeSliderItem timeSliderItem = new TimeSliderItem(timeIntervalDineTime);
                                if (!arrayListI.contains(timeSliderItem)) {
                                    arrayListI.add(timeSliderItem);
                                }
                            }
                        } while (calendarI2.before(calendarI));
                        TimeIntervalDineTime timeIntervalDineTime2 = new TimeIntervalDineTime(calendarI);
                        if (!zL || timeIntervalDineTime2.isValidAtTime(this.time.i())) {
                            TimeSliderItem timeSliderItem2 = new TimeSliderItem(timeIntervalDineTime2);
                            if (!arrayListI.contains(timeSliderItem2)) {
                                arrayListI.add(timeSliderItem2);
                            }
                        }
                    }
                }
                Collections.sort(arrayListI);
            } catch (Exception unused) {
            }
        }
        return com.disney.wdpro.commons.utils.d.a(arrayListI) ? n1.j(TimeExtensionsUtil.getDefaultAvailableTimes(this.time)) : arrayListI;
    }

    public static /* synthetic */ boolean h(ExplorerFacetValue explorerFacetValue) {
        return explorerFacetValue != null && explorerFacetValue.getUrlFriendlyId().equals(DineConstants.WHEELCHAIR_ACCESS_URL_FRIENDLY_ID);
    }

    public static /* synthetic */ int i(DineTime dineTime, DineTime dineTime2) {
        if (dineTime == null && dineTime2 == null) {
            return 0;
        }
        if (dineTime == null) {
            return 1;
        }
        if (dineTime2 == null) {
            return -1;
        }
        return dineTime.getCalendarTime().compareTo(dineTime2.getCalendarTime());
    }

    private boolean isValidExperience(String str, MealPeriod mealPeriod) {
        if (mealPeriod.getExperience().contains(DineFacilityManagerImpl.DINING_EVENT_EXPERIENCE)) {
            return str.contains(DineConstants.DINING_EVENT_ENTITY_TYPE);
        }
        return true;
    }

    private boolean isValidMealPeriod(MealPeriod mealPeriod) {
        String mealType = mealPeriod.getMealType();
        mealType.getClass();
        switch (mealType) {
            case "Special":
            case "Lunch":
            case "Breakfast":
            case "Brunch":
            case "Dinner":
                return true;
            default:
                return false;
        }
    }

    private DineSearchCalendarPresenter retrieveSearchCalendarPresenter(String str, String str2) {
        DineSearchCalendarPresenter dineSearchCalendarPresenterRetrieveSearchCalendarInfo = this.mDineSearchCalendarManager.retrieveSearchCalendarInfo(str, str2);
        if (dineSearchCalendarPresenterRetrieveSearchCalendarInfo != null) {
            return dineSearchCalendarPresenterRetrieveSearchCalendarInfo;
        }
        throw new IllegalStateException("Error in DineBookingManagerImpl#retrieveSearchCalendarPresenter()");
    }

    private List<DineBookingSearchResult> transformToSearchResult(ExplorerDiningAvailability explorerDiningAvailability, final String str, boolean z, boolean z2) {
        if (explorerDiningAvailability == null || com.disney.wdpro.commons.utils.d.a(explorerDiningAvailability.getDiningAvailableTimeList())) {
            return Collections.EMPTY_LIST;
        }
        Collection<ExplorerDiningAvailableTimeWrapper> diningAvailableTimeList = explorerDiningAvailability.getDiningAvailableTimeList();
        if (!y.b(str)) {
            diningAvailableTimeList = com.google.common.collect.s.b(diningAvailableTimeList, new t() { // from class: com.disney.wdpro.dine.service.manager.a
                public final boolean apply(Object obj) {
                    return DineBookingManagerImpl.c(str, (ExplorerDiningAvailableTimeWrapper) obj);
                }
            });
        }
        return e0.p(getExplorerDiningAvailableTimeMapper(diningAvailableTimeList, z, z2)).k(new t() { // from class: com.disney.wdpro.dine.service.manager.b
            public final boolean apply(Object obj) {
                return DineBookingManagerImpl.e((DineBookingSearchResult) obj);
            }
        }).x(new Comparator() { // from class: com.disney.wdpro.dine.service.manager.c
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((DineBookingSearchResult) obj).getFinderItem().getName().compareTo(((DineBookingSearchResult) obj2).getFinderItem().getName());
            }
        });
    }

    @Override // com.disney.wdpro.dine.service.manager.DineBookingManager
    public DineBookingManager.FetchReservationDetailsCancelEvent cancelReservationSync(String str) {
        s.s(str);
        DineBookingManager.FetchReservationDetailsCancelEvent fetchReservationDetailsCancelEvent = new DineBookingManager.FetchReservationDetailsCancelEvent();
        try {
            boolean zCancelDiningReservation = this.mDiningApiClient.cancelDiningReservation(str, this.mDestinationCode, (String) this.remoteConfiguration.getAsType("reservationServiceUrl", String.class));
            fetchReservationDetailsCancelEvent.setResult(zCancelDiningReservation);
            if (!zCancelDiningReservation) {
                return fetchReservationDetailsCancelEvent;
            }
            synchronized (this.mCancelledReservationConfirmationNumbers) {
                this.mCancelledReservationConfirmationNumbers.add(str);
            }
            return fetchReservationDetailsCancelEvent;
        } catch (IOException e) {
            fetchReservationDetailsCancelEvent.setException(e);
            return fetchReservationDetailsCancelEvent;
        }
    }

    @Override // com.disney.wdpro.dine.service.manager.DineBookingManager
    public DineBookingManager.CreateDiningOrderEvent createDiningOrder(String str, String str2, String str3, String str4) {
        DineBookingManager.CreateDiningOrderEvent createDiningOrderEvent = new DineBookingManager.CreateDiningOrderEvent();
        try {
            String str5 = "".equals(str3) ? null : str3;
            createDiningOrderEvent.setResult(this.mDiningApiClient.createDineOrder(str, this.mDestinationCode.getOneSourceId().split(AnalyticsContextData.SEMICOLON_SYMBOL)[0], this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForDineCancellation", String.class), false) ? null : str2, str5, this.mDestinationCode, str4));
            return createDiningOrderEvent;
        } catch (Exception e) {
            createDiningOrderEvent.setException(e);
            return createDiningOrderEvent;
        }
    }

    @Override // com.disney.wdpro.dine.service.manager.DineBookingManager
    public DineBookingManager.CreateDiningOrderEvent createDiningOrderSync(String str, String str2, String str3, String str4) {
        return createDiningOrder(str, str2, str3, str4);
    }

    @Override // com.disney.wdpro.dine.service.manager.DineBookingManager
    public DineBookingManager.FetchReservationDetailsCancelEvent fetchDiningReservationDetailsAndCancel(DiningItem diningItem) {
        String confirmationNumber = diningItem.getConfirmationNumber();
        s.s(confirmationNumber);
        DineBookingManager.FetchReservationDetailsCancelEvent fetchReservationDetailsCancelEvent = new DineBookingManager.FetchReservationDetailsCancelEvent();
        try {
            DiningReservationDetails diningReservationDetails = this.mDiningApiClient.getDiningReservationDetails(confirmationNumber, this.mDestinationCode, (String) this.remoteConfiguration.getAsType("reservationServiceUrl", String.class));
            if (diningReservationDetails == null) {
                fetchReservationDetailsCancelEvent.setResult(false);
                return fetchReservationDetailsCancelEvent;
            }
            boolean z = true;
            if (diningReservationDetails.isCancellationAvailable()) {
                boolean zCancelDiningReservation = this.mDiningApiClient.cancelDiningReservation(diningItem.getConfirmationNumber(), this.mDestinationCode, (String) this.remoteConfiguration.getAsType("reservationServiceUrl", String.class));
                fetchReservationDetailsCancelEvent.setCancelable(true);
                z = zCancelDiningReservation;
            } else {
                fetchReservationDetailsCancelEvent.setCancelable(false);
            }
            fetchReservationDetailsCancelEvent.setReservationDetails(diningReservationDetails);
            fetchReservationDetailsCancelEvent.setResult(z);
            if (!z) {
                return fetchReservationDetailsCancelEvent;
            }
            synchronized (this.mCancelledReservationConfirmationNumbers) {
                this.mCancelledReservationConfirmationNumbers.add(confirmationNumber);
            }
            return fetchReservationDetailsCancelEvent;
        } catch (IOException e) {
            fetchReservationDetailsCancelEvent.setException(e);
            return fetchReservationDetailsCancelEvent;
        }
    }

    @Override // com.disney.wdpro.dine.service.manager.DineBookingManager
    public Future<SeatingAreaDetailsModel> fetchSeatingAreaDetails(String str) {
        try {
            DineOffer dineOfferFetchDineOffer = this.mDiningApiClient.fetchDineOffer(str);
            if (dineOfferFetchDineOffer.getLinks().get("dinnerShow") == null) {
                return null;
            }
            return com.google.common.util.concurrent.i.e(new SeatingAreaDetailsModel(this.mDiningApiClient.fetchDinnerShow(((LinkDTO) dineOfferFetchDineOffer.getLinks().get("dinnerShow")).getHref()), dineOfferFetchDineOffer.getOfferName()));
        } catch (Exception e) {
            return com.google.common.util.concurrent.i.d(e);
        }
    }

    @Override // com.disney.wdpro.dine.service.manager.DineBookingManager
    public DineBookingManager.DiningSearchFilterEvent filterDiningSearchResults(List<DineBookingSearchResult> list, ro.q qVar) {
        DineBookingManager.DiningSearchFilterEvent diningSearchFilterEvent = new DineBookingManager.DiningSearchFilterEvent();
        if (!com.disney.wdpro.commons.utils.d.a(list)) {
            List<ro.x> listFilterFinderItems = filterFinderItems(n1.o(list, new com.google.common.base.k<DineBookingSearchResult, ro.x>() { // from class: com.disney.wdpro.dine.service.manager.DineBookingManagerImpl.1
                public ro.x apply(DineBookingSearchResult dineBookingSearchResult) {
                    return dineBookingSearchResult.getFinderItem();
                }
            }), qVar);
            if (com.disney.wdpro.commons.utils.d.a(listFilterFinderItems)) {
                diningSearchFilterEvent.setResult(new ArrayList());
                return diningSearchFilterEvent;
            }
            final List listO = n1.o(listFilterFinderItems, new com.google.common.base.k<ro.x, String>() { // from class: com.disney.wdpro.dine.service.manager.DineBookingManagerImpl.2
                public String apply(ro.x xVar) {
                    return xVar.getId();
                }
            });
            diningSearchFilterEvent.setResult(new ArrayList(com.google.common.collect.s.b(list, new t<DineBookingSearchResult>() { // from class: com.disney.wdpro.dine.service.manager.DineBookingManagerImpl.3
                public boolean apply(DineBookingSearchResult dineBookingSearchResult) {
                    return (dineBookingSearchResult == null || dineBookingSearchResult.getFinderItem() == null || !listO.contains(dineBookingSearchResult.getFinderItem().getId())) ? false : true;
                }
            })));
        }
        return diningSearchFilterEvent;
    }

    @Override // com.disney.wdpro.dine.service.manager.DineBookingManager
    public Future<String> getAuthToken() {
        try {
            com.disney.wdpro.httpclient.authentication.f fVar = this.authenticationManager;
            return com.google.common.util.concurrent.i.e(fVar.i("com.disney.android.guest", fVar.getUserSwid(), false));
        } catch (Exception e) {
            e.getMessage();
            return com.google.common.util.concurrent.i.d(e);
        }
    }

    @Override // com.disney.wdpro.dine.service.manager.DineBookingManager
    public DineBookingManager.ConflictReservationItemsEvent getConflictReservationItems(String str, String str2) {
        s.s(str);
        s.s(str2);
        DineBookingManager.ConflictReservationItemsEvent conflictReservationItemsEvent = new DineBookingManager.ConflictReservationItemsEvent();
        try {
            conflictReservationItemsEvent.setResult(getConflictingReservationItem(str, str2, this.profileManager.getAggregatedProfile().getXid()));
            return conflictReservationItemsEvent;
        } catch (IOException e) {
            conflictReservationItemsEvent.setException(e);
            return conflictReservationItemsEvent;
        } catch (Exception e2) {
            conflictReservationItemsEvent.setException(e2);
            return conflictReservationItemsEvent;
        }
    }

    @Override // com.disney.wdpro.dine.service.manager.DineBookingManager
    public DineBookingManager.ConflictReservationItemsEvent getConflictReservationItemsSync(String str, String str2) {
        return getConflictReservationItems(str, str2);
    }

    @Override // com.disney.wdpro.dine.service.manager.DineBookingManager
    public Future<DineAvailabilityStatus> getDineAvailabilityAsync(DiningItem diningItem, Date date, int i, List<ResortReservation> list) throws IOException {
        try {
            String str = diningItem.getFacilityId().split(AnalyticsContextData.SEMICOLON_SYMBOL)[0];
            return com.google.common.util.concurrent.i.e(new DineAvailabilityStatus.Success(new DineAvailabilityPresenter(this.mDiningApiClient.getDineAvailabilityOffer(this.authenticationManager.getUserSwid(), diningItem.getConfirmationNumber(), str, date, i, this.mDestinationCode, list, (String) null), this.time)));
        } catch (j0 e) {
            if (e.getError() != null) {
                for (i0.a aVar : e.getError().getErrors()) {
                    if (!y.b(aVar.getSystemErrorCode()) && aVar.getSystemErrorCode().equals(DineConstants.DINE_AVAILABILITY_ERROR_TIME_HAS_PASSED)) {
                        return com.google.common.util.concurrent.i.e(DineAvailabilityStatus.TimeHasPassed.INSTANCE);
                    }
                }
            }
            return com.google.common.util.concurrent.i.d(e);
        }
    }

    @Override // com.disney.wdpro.dine.service.manager.DineBookingManager
    public DineBookingManager.FetchReservationDetailsCancelEvent getDiningReservationDetailsAndCancelSync(DiningItem diningItem) {
        return fetchDiningReservationDetailsAndCancel(diningItem);
    }

    @Override // com.disney.wdpro.dine.service.manager.DineBookingManager
    public DineBookingManager.DineGeneralReservationConflictEvent getGeneralReservationConflicts(String str, String str2, String str3, Calendar calendar, Calendar calendar2) {
        s.s(str);
        s.s(calendar);
        s.s(calendar2);
        DineBookingManager.DineGeneralReservationConflictEvent dineGeneralReservationConflictEvent = new DineBookingManager.DineGeneralReservationConflictEvent();
        try {
            DineConflictReservationItem conflictingReservationItem = getConflictingReservationItem(this.time.y().format(calendar2.getTime()), this.time.z().format(calendar2.getTime()), this.profileManager.getAggregatedProfile().getXid());
            MealPeriod facilityMealPeriod = getFacilityMealPeriod(str, str2, calendar);
            MealPeriod facilityMealPeriod2 = getFacilityMealPeriod(str, str3, calendar2);
            dineGeneralReservationConflictEvent.setConflictReservationItem(conflictingReservationItem);
            dineGeneralReservationConflictEvent.setOriginalMealPeriod(facilityMealPeriod);
            dineGeneralReservationConflictEvent.setNewMealPeriod(facilityMealPeriod2);
            if (conflictingReservationItem == null) {
                dineGeneralReservationConflictEvent.setResult(false);
                return dineGeneralReservationConflictEvent;
            }
            dineGeneralReservationConflictEvent.setResult(true);
            return dineGeneralReservationConflictEvent;
        } catch (Exception e) {
            dineGeneralReservationConflictEvent.setException(e);
            return dineGeneralReservationConflictEvent;
        }
    }

    @Override // com.disney.wdpro.dine.service.manager.DineBookingManager
    public DineBookingManager.DineGeneralReservationConflictEvent getGeneralReservationConflictsSync(String str, String str2, String str3, Calendar calendar, Calendar calendar2) {
        return getGeneralReservationConflicts(str, str2, str3, calendar, calendar2);
    }

    @Override // com.disney.wdpro.dine.service.manager.DineBookingManager
    public DineBookingManager.DiningReservationDetailsEvent getReservationDetailsSync(String str) {
        DineBookingManager.DiningReservationDetailsEvent diningReservationDetailsEvent = new DineBookingManager.DiningReservationDetailsEvent();
        try {
            diningReservationDetailsEvent.setResult(this.mDiningApiClient.getDiningReservationDetails(str, this.mDestinationCode, (String) this.remoteConfiguration.getAsType("reservationServiceUrl", String.class)));
            return diningReservationDetailsEvent;
        } catch (IOException e) {
            diningReservationDetailsEvent.setException(e);
            return diningReservationDetailsEvent;
        }
    }

    @Override // com.disney.wdpro.dine.service.manager.DineBookingManager
    public Future<List<TimeSliderItem>> getReservationTimesAvailableByDate(String str, Calendar calendar) {
        s.s(str);
        s.s(calendar);
        return com.google.common.util.concurrent.i.e(getReservationTimesAvailable(str, calendar));
    }

    SearchRestaurantDates getRestaurantDates(String str, int i) {
        Date date;
        if (str == null) {
            return null;
        }
        List<ClosedRestaurantEntry> listA = this.closedRestaurantsRepository.a(str);
        if (com.disney.wdpro.commons.utils.d.a(listA)) {
            return new SearchRestaurantDates(createsOnlyOpenDates(i), new ArrayList());
        }
        SimpleDateFormat simpleDateFormatCreateFormatterForServiceDateWithSlash = TimeExtensionsUtil.createFormatterForServiceDateWithSlash(this.time);
        HashMap map = new HashMap();
        for (ClosedRestaurantEntry closedRestaurantEntry : listA) {
            if (closedRestaurantEntry != null && (date = closedRestaurantEntry.getDate()) != null) {
                map.put(simpleDateFormatCreateFormatterForServiceDateWithSlash.format(date), date);
            }
        }
        if (com.disney.wdpro.commons.utils.d.b(map)) {
            return null;
        }
        List<n70.e> dateRange = DateRangeUtil.toDateRange(map.values(), this.time);
        if (com.disney.wdpro.commons.utils.d.a(dateRange)) {
            return null;
        }
        return new SearchRestaurantDates(DateRangeUtil.toDateRange(createOpenDates(map, i, simpleDateFormatCreateFormatterForServiceDateWithSlash), this.time), dateRange);
    }

    @Override // com.disney.wdpro.dine.service.manager.DineBookingManager
    public Future<Boolean> hasDiningPlan(Calendar calendar) {
        try {
            return com.google.common.util.concurrent.i.e(Boolean.valueOf(this.mItineraryApiClient.retrieveItineraryItems(new ItineraryApiRequest.Builder(this.authenticationManager.getUserSwid(), this.mDestinationCode).withItineraryTypes(n1.l(new ItineraryType[]{ItineraryType.RESORT_ITINERARY_TYPE})).withServiceCallSource(ItineraryServiceCallSource.DINING).withStartAndEndDate(calendar.getTime(), calendar.getTime()).build()).z(new com.google.common.base.k<ItineraryItem, List<Accommodation>>() { // from class: com.disney.wdpro.dine.service.manager.DineBookingManagerImpl.4
                public List<Accommodation> apply(ItineraryItem itineraryItem) {
                    return itineraryItem instanceof ResortItem ? ((ResortItem) itineraryItem).getAccommodations() : n1.i();
                }
            }).o(new t() { // from class: com.disney.wdpro.dine.service.manager.d
                public final boolean apply(Object obj) {
                    return DineBookingManagerImpl.a((Accommodation) obj);
                }
            }).d()));
        } catch (Exception e) {
            e.getMessage();
            return com.google.common.util.concurrent.i.d(e);
        }
    }

    /* JADX INFO: renamed from: noCache, reason: merged with bridge method [inline-methods] */
    public DineBookingManager m463noCache() {
        return null;
    }

    /* JADX INFO: renamed from: preload, reason: merged with bridge method [inline-methods] */
    public DineBookingManager m464preload() {
        return null;
    }

    @Override // com.disney.wdpro.dine.service.manager.DineBookingManager
    public Future<SearchCalendarInfo> retrieveSearchCalendarInfoAsync(String str) {
        DineSearchCalendarPresenter dineSearchCalendarPresenterRetrieveSearchCalendarPresenter = this.authenticationManager.isUserAuthenticated() ? retrieveSearchCalendarPresenter(this.authenticationManager.getUserSwid(), str) : retrieveSearchCalendarPresenter(null, str);
        int calendarDays = dineSearchCalendarPresenterRetrieveSearchCalendarPresenter.getCalendarDays();
        if (calendarDays == 0) {
            calendarDays = 60;
        }
        return com.google.common.util.concurrent.i.e(new SearchCalendarInfo(dineSearchCalendarPresenterRetrieveSearchCalendarPresenter, getRestaurantDates(str, calendarDays)));
    }

    @Override // com.disney.wdpro.dine.service.manager.DineBookingManager
    public DineBookingManager.DineBookingSearchResultsEvent searchForExplorerDiningReservationsAvailability(DiningAvailabilitySearchCriteria diningAvailabilitySearchCriteria) {
        s.s(diningAvailabilitySearchCriteria);
        DineBookingManager.DineBookingSearchResultsEvent dineBookingSearchResultsEvent = new DineBookingManager.DineBookingSearchResultsEvent();
        String oneSourceId = this.mDestinationCode.getOneSourceId();
        try {
            if (!y.b(diningAvailabilitySearchCriteria.getFacilityId())) {
                oneSourceId = diningAvailabilitySearchCriteria.getFacilityId();
            }
            com.google.common.base.p availability = this.mDiningApiClient.fetchExplorerDiningAvailabilities(oneSourceId, diningAvailabilitySearchCriteria.getDate(), diningAvailabilitySearchCriteria.getTime(), diningAvailabilitySearchCriteria.getTimeType(), diningAvailabilitySearchCriteria.getPartySize(), (String) null, diningAvailabilitySearchCriteria.getExcludeEntityTypes(), diningAvailabilitySearchCriteria.isIncludePrepaid(), diningAvailabilitySearchCriteria.isGroupOffersByProduct(), diningAvailabilitySearchCriteria.getExtendedWindowReservations()).getAvailability();
            if (availability.d()) {
                dineBookingSearchResultsEvent.setResult(transformToSearchResult((ExplorerDiningAvailability) availability.c(), diningAvailabilitySearchCriteria.getFacilityId(), diningAvailabilitySearchCriteria.isShowViewAvailableOptionsCTA(), diningAvailabilitySearchCriteria.isWheelchairRequested()));
                return dineBookingSearchResultsEvent;
            }
            dineBookingSearchResultsEvent.setResult(new ArrayList());
            return dineBookingSearchResultsEvent;
        } catch (Exception e) {
            dineBookingSearchResultsEvent.setException(e);
            return dineBookingSearchResultsEvent;
        }
    }

    @Override // com.disney.wdpro.dine.service.manager.DineBookingManager
    public DineBookingManager.SubmitDineOrderEvent submitDineOrder(SubmitDineOrderModel submitDineOrderModel) {
        DineBookingManager.SubmitDineOrderEvent submitDineOrderEvent = new DineBookingManager.SubmitDineOrderEvent();
        try {
            submitDineOrderEvent.setResult(this.mDiningApiClient.submitDiningOrder(new SubmitOrderModel.Builder().setOrder(submitDineOrderModel.getDiningOrder()).setParticipants(submitDineOrderModel.getParticipants()).setPrimaryGuest(submitDineOrderModel.getGuest()).setReference(submitDineOrderModel.getPaymentReference()).setAddOns(submitDineOrderModel.getSelectedAddOns()).build()));
            submitDineOrderEvent.setSubmitDineOrderModel(submitDineOrderModel);
            return submitDineOrderEvent;
        } catch (Exception e) {
            submitDineOrderEvent.setException(e);
            return submitDineOrderEvent;
        }
    }

    @Override // com.disney.wdpro.dine.service.manager.DineBookingManager
    public DineBookingManager.SubmitDineOrderEvent submitDineOrderAPP(SubmitDineOrderModel submitDineOrderModel, ProcessedCards processedCards) {
        DineBookingManager.SubmitDineOrderEvent submitDineOrderEvent = new DineBookingManager.SubmitDineOrderEvent();
        try {
            submitDineOrderEvent.setResult(this.mDiningApiClient.submitDiningOrderAPP(new SubmitOrderModel.Builder().setOrder(submitDineOrderModel.getDiningOrder()).setPrimaryGuest(submitDineOrderModel.getGuest()).setAddOns(submitDineOrderModel.getSelectedAddOns()).setParticipants(submitDineOrderModel.getParticipants()).setIsPrepaymentRequired(submitDineOrderModel.getIsPrepaymentRequired().booleanValue()).build()));
            submitDineOrderEvent.setSubmitDineOrderModel(submitDineOrderModel);
            submitDineOrderEvent.setProcessedCards(processedCards);
            return submitDineOrderEvent;
        } catch (Exception e) {
            submitDineOrderEvent.setException(e);
            return submitDineOrderEvent;
        }
    }

    @Override // com.disney.wdpro.dine.service.manager.DineBookingManager
    public Future<DiningItemsOrder> submitParticipants(SubmitParticipantsModel submitParticipantsModel) {
        try {
            return com.google.common.util.concurrent.i.e(this.mDiningApiClient.submitParticipants(new SubmitOrderModel.Builder().setOrder(submitParticipantsModel.getDiningOrder()).setParticipants(submitParticipantsModel.getParticipants()).setPrimaryGuest(submitParticipantsModel.getGuest()).build()));
        } catch (Exception e) {
            return com.google.common.util.concurrent.i.d(e);
        }
    }

    @Override // com.disney.wdpro.dine.service.manager.DineBookingManager
    public DineBookingManager.UpdateDiningOrderAndBookEvent updateDiningOrderAndBook(Guest guest, List<Guest> list, DiningOrder diningOrder) {
        s.s(diningOrder);
        s.s(guest);
        s.s(list);
        DineBookingManager.UpdateDiningOrderAndBookEvent updateDiningOrderAndBookEvent = new DineBookingManager.UpdateDiningOrderAndBookEvent();
        try {
            if (!this.mDiningApiClient.updateDiningOrder(guest, list, URLUtils.getUrlFromMap(diningOrder.getItem().getLinks(), DineConstants.PARTICIPANTS))) {
                updateDiningOrderAndBookEvent.setResult(false);
                return updateDiningOrderAndBookEvent;
            }
            updateDiningOrderAndBookEvent.setResult(this.mDiningApiClient.bookDiningOrder(diningOrder, guest));
            updateDiningOrderAndBookEvent.setGuestOwner(guest);
            updateDiningOrderAndBookEvent.setParticipants(list);
            return updateDiningOrderAndBookEvent;
        } catch (IOException e) {
            updateDiningOrderAndBookEvent.setException(e);
            return updateDiningOrderAndBookEvent;
        } catch (Exception e2) {
            updateDiningOrderAndBookEvent.setException(e2);
            return updateDiningOrderAndBookEvent;
        }
    }

    @Override // com.disney.wdpro.dine.service.manager.DineBookingManager
    public DineBookingManager.UpdateDiningOrderAndBookEvent updateDiningOrderAndBookAPP(Guest guest, List<Guest> list, DiningOrder diningOrder, boolean z) {
        s.s(diningOrder);
        s.s(guest);
        s.s(list);
        DineBookingManager.UpdateDiningOrderAndBookEvent updateDiningOrderAndBookEvent = new DineBookingManager.UpdateDiningOrderAndBookEvent();
        try {
            if (!(z ? true : this.mDiningApiClient.updateDiningOrder(guest, list, URLUtils.getUrlFromMap(diningOrder.getItem().getLinks(), DineConstants.PARTICIPANTS)))) {
                updateDiningOrderAndBookEvent.setResult(false);
                return updateDiningOrderAndBookEvent;
            }
            updateDiningOrderAndBookEvent.setResult(this.mDiningApiClient.bookDiningOrderAPP(diningOrder, guest));
            updateDiningOrderAndBookEvent.setGuestOwner(guest);
            updateDiningOrderAndBookEvent.setParticipants(list);
            if (diningOrder.getPaymentSession() != null && diningOrder.getPaymentSession().getSessionToken() != null && diningOrder.getPaymentSession().getSessionToken().getTokenValue() != null) {
                updateDiningOrderAndBookEvent.setPaymentSessionToken(diningOrder.getPaymentSession().getSessionToken().getTokenValue());
                return updateDiningOrderAndBookEvent;
            }
            return updateDiningOrderAndBookEvent;
        } catch (IOException e) {
            updateDiningOrderAndBookEvent.setException(e);
        } catch (Exception e2) {
            updateDiningOrderAndBookEvent.setException(e2);
        }
    }

    @Override // com.disney.wdpro.dine.service.manager.DineBookingManager
    public Future<DineBookingManager.UpdateDiningOrderAndBookEvent> updateDiningOrderAndBookAsync(Guest guest, List<Guest> list, DiningOrder diningOrder) {
        return com.google.common.util.concurrent.i.e(updateDiningOrderAndBook(guest, list, diningOrder));
    }

    @Override // com.disney.wdpro.dine.service.manager.DineBookingManager
    public Future<DineBookingManager.UpdateDiningOrderAndBookEvent> updateDiningOrderAndBookAsyncAPP(Guest guest, List<Guest> list, DiningOrder diningOrder, boolean z) {
        return com.google.common.util.concurrent.i.e(updateDiningOrderAndBookAPP(guest, list, diningOrder, z));
    }

    @Override // com.disney.wdpro.dine.service.manager.DineBookingManager
    public Future<Boolean> updatePartyGuestsAsync(String str, List<Guest> list) {
        try {
            return com.google.common.util.concurrent.i.e(Boolean.valueOf(this.mDiningApiClient.updatePartyGuests(str, list, this.mDestinationCode, (String) this.remoteConfiguration.getAsType("reservationServiceUrl", String.class))));
        } catch (IOException e) {
            return com.google.common.util.concurrent.i.d(e);
        }
    }
}
