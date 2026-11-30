package com.disney.wdpro.facilityui.manager;

import android.content.Context;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.config.model.RemoteConfig;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.facility.business.DSPScheduleApiClient;
import com.disney.wdpro.facility.business.MenuApiClient;
import com.disney.wdpro.facility.business.WaitTimesApiClient;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facility.dao.ScheduleDAO;
import com.disney.wdpro.facility.dto.FacilityCategoryDTO;
import com.disney.wdpro.facility.model.DSPSchedule;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.FacilityFacetGroup;
import com.disney.wdpro.facility.model.FacilityPolicy;
import com.disney.wdpro.facility.model.RelatedMediasInfo;
import com.disney.wdpro.facility.model.RelatedTickets;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.adapters.FinderAdapterUtils;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.event.WaitTimesEvent;
import com.disney.wdpro.facilityui.fragments.FacilityConfig;
import com.disney.wdpro.facilityui.fragments.detail.BaseHotListDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FinderDetailModel;
import com.disney.wdpro.facilityui.model.FacetCategory;
import com.disney.wdpro.facilityui.model.FacilityFilter;
import com.disney.wdpro.facilityui.model.FacilityFinderItem;
import com.disney.wdpro.facilityui.model.FacilityType;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.model.FinderItemSorter;
import com.disney.wdpro.facilityui.model.Property;
import com.disney.wdpro.facilityui.model.SchedulesAndWaitTimesWrapper;
import com.disney.wdpro.facilityui.model.SearchFacilityInfo;
import com.disney.wdpro.facilityui.model.SearchFinderItem;
import com.disney.wdpro.facilityui.model.finderfilter.FacilityFinderFacetItem;
import com.disney.wdpro.facilityui.model.finderfilter.FinderFacetItem;
import com.disney.wdpro.facilityui.model.finderfilter.FinderFilterCategoryWrapper;
import com.disney.wdpro.facilityui.model.finderfilter.LocationFilterItem;
import com.disney.wdpro.facilityui.model.finderfilter.LocationFinderFacetItem;
import com.disney.wdpro.facilityui.model.finderfilter.LocationsFilter;
import com.disney.wdpro.facilityui.util.DistanceSort;
import com.disney.wdpro.facilityui.util.DistancesUtils;
import com.disney.wdpro.facilityui.util.FacilityConstantsKt;
import com.disney.wdpro.facilityui.util.FinderItemUtils;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.facilityui.util.LocationFilterItemWrapper;
import com.disney.wdpro.facilityui.util.PropertyUtil;
import com.disney.wdpro.media_player_lib.banner.bean.BannerDataBean;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.acp.ACPAPIClient;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.google.common.base.Ascii;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ComparisonChain;
import com.google.common.collect.FluentIterable;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import com.google.common.collect.LinkedListMultimap;
import com.google.common.collect.Lists;
import com.google.common.collect.Multimap;
import com.google.common.collect.Ordering;
import com.google.common.util.concurrent.Futures;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.regex.Pattern;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FacilityUIManagerImpl implements FacilityUIManager {
    private static final String BENEFIT_TYPE = "BenefitType";
    private static final String Coupon = "coupon";
    private static final String DisneyStandByPass = "dsp";
    private static final String FastPass = "dpa";
    private static final String LOCATION = "location";
    private static List<String> currentIds = Collections.EMPTY_LIST;
    private final ACPAPIClient acpapiClient;
    private Context context;
    private final DSPScheduleApiClient dspScheduleApiClient;
    private FacetCategoryConfig facetCategoryConfig;
    private FacilityConfig facilityConfig;
    private final FacilityDAO facilityDAO;
    private FacilityTypeContainer facilityTypeContainer;
    private Multimap<FacilityType, FacetCategory.FacetCategoryTypes> facilityTypeFilters;
    private final FinderItemSorter finderItemSorter;
    private Map<String, WaitTimeInfo> lastWaitTimeresult;
    private final MenuApiClient menuApiClient;
    private final List<Property> properties;
    private final ScheduleDAO scheduleDAO;
    private SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper;
    private final Time time;
    private final WaitTimesApiClient waitTimesApiClient;

    @Inject
    public FacilityUIManagerImpl(Context context, Time time, FacilityDAO facilityDAO, ScheduleDAO scheduleDAO, WaitTimesApiClient waitTimesApiClient, MenuApiClient menuApiClient, List<Property> list, FacilityTypeContainer facilityTypeContainer, FinderItemSorter finderItemSorter, Multimap<FacilityType, FacetCategory.FacetCategoryTypes> multimap, SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper, FacilityConfig facilityConfig, FacetCategoryConfig facetCategoryConfig, DSPScheduleApiClient dSPScheduleApiClient, ACPAPIClient aCPAPIClient) {
        this.context = context;
        this.time = time;
        this.facilityDAO = facilityDAO;
        this.scheduleDAO = scheduleDAO;
        this.waitTimesApiClient = waitTimesApiClient;
        this.dspScheduleApiClient = dSPScheduleApiClient;
        this.menuApiClient = menuApiClient;
        this.properties = list;
        this.facilityTypeContainer = facilityTypeContainer;
        this.finderItemSorter = finderItemSorter;
        this.facilityTypeFilters = multimap;
        this.schedulesAndWaitTimesWrapper = schedulesAndWaitTimesWrapper;
        this.facilityConfig = facilityConfig;
        this.facetCategoryConfig = facetCategoryConfig;
        this.acpapiClient = aCPAPIClient;
    }

    private FinderDetailModel buildFinderDetailModel(FinderItem finderItem) {
        List listFindFacilityDiscountsByFacilityIdAndType;
        List<FacilityPolicy> listFindFacilityPoliciesByFacilityId;
        String str = this.time.getServiceDateFormatter().format(Time.getNow());
        FacilityType.FacilityTypes type = finderItem.getFacilityType().getType();
        String alternativeId = finderItem.getAlternativeId();
        boolean z = !this.scheduleDAO.findByFacilityIdAndDate(alternativeId, str, Time.getNow().getTime()).isEmpty();
        List<FinderItem> payload = lookupRelatedFacilitiesSync(finderItem.getId()).getPayload();
        List<Schedule> listFindByFacilityIdAndDate = this.scheduleDAO.findByFacilityIdAndDate(alternativeId, str);
        List<FacilityFacet> payload2 = lookupFacets(alternativeId).getPayload();
        List<FacilityFacet> payload3 = lookupDetailFacets(alternativeId).getPayload();
        List<FacilityPolicy> list = Collections.EMPTY_LIST;
        if (type == FacilityType.FacilityTypes.ATTRACTIONS || type == FacilityType.FacilityTypes.DINING || type == FacilityType.FacilityTypes.TOURS || type == FacilityType.FacilityTypes.ENTERTAINMENT || type == FacilityType.FacilityTypes.EVENTS || type == FacilityType.FacilityTypes.SHOPPING) {
            listFindFacilityDiscountsByFacilityIdAndType = this.facilityDAO.findFacilityDiscountsByFacilityIdAndType(alternativeId, this.facetCategoryConfig.getFacetValueByType(FacetCategory.FacetCategoryTypes.ANNUAL_PASS));
            listFindFacilityPoliciesByFacilityId = this.facilityDAO.findFacilityPoliciesByFacilityId(alternativeId);
        } else {
            listFindFacilityPoliciesByFacilityId = list;
            listFindFacilityDiscountsByFacilityIdAndType = listFindFacilityPoliciesByFacilityId;
        }
        return new FinderDetailModel(finderItem, payload, listFindByFacilityIdAndDate, false, payload2, payload3, PropertyUtil.getThemeParks(this.properties), listFindFacilityPoliciesByFacilityId, listFindFacilityDiscountsByFacilityIdAndType, z);
    }

    private void createLocationFilterOption(List<LocationFilterItem> list, LinkedListMultimap<FinderFilterCategoryWrapper, FinderFacetItem> linkedListMultimap) {
        for (LocationFilterItem locationFilterItem : list) {
            Facility facilityFindWithId = this.facilityDAO.findWithId(locationFilterItem.getFacilityId());
            if (facilityFindWithId != null) {
                linkedListMultimap.put(new FinderFilterCategoryWrapper(FacetCategory.FacetCategoryTypes.LOCATION, this.context.getString(R.string.location)), new LocationFinderFacetItem(new LocationFilterItemWrapper(locationFilterItem, facilityFindWithId.getName(), facilityFindWithId.getId())));
            }
        }
    }

    private FinderFilterCategoryWrapper createWrapperCategory(FacetCategory.FacetCategoryTypes facetCategoryTypes, FacilityFacetGroup facilityFacetGroup) {
        return new FinderFilterCategoryWrapper(facetCategoryTypes, facilityFacetGroup.getLegend());
    }

    private List<FinderItem> filterFinderItems(Iterable<FinderItem> iterable, FacilityFilter facilityFilter) {
        if (iterable == null) {
            return Collections.EMPTY_LIST;
        }
        return facilityFilter == null ? ImmutableList.copyOf(iterable) : ImmutableList.copyOf(facilityFilter.filter(iterable, this.facilityDAO));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private FacetCategory.FacetCategoryTypes getLocalFacetCategory(String str) {
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case -2137015831:
                if (str.equals("otherDining")) {
                    b = 0;
                }
                break;
            case -1482998339:
                if (str.equals(MyFavoriteFragment.MY_FAVORITE_FRAGMENT_ENTITY_TYPE)) {
                    b = 1;
                }
                break;
            case -1475740300:
                if (str.equals("priceRange")) {
                    b = 2;
                }
                break;
            case -1237897132:
                if (str.equals("grabGo")) {
                    b = 3;
                }
                break;
            case -1221029593:
                if (str.equals(UIProperty.height)) {
                    b = 4;
                }
                break;
            case -847913209:
                if (str.equals("tableService")) {
                    b = 5;
                }
                break;
            case 96511:
                if (str.equals("age")) {
                    b = 6;
                }
                break;
            case 68130756:
                if (str.equals("experienceType")) {
                    b = 7;
                }
                break;
            case 102738920:
                if (str.equals("lands")) {
                    b = 8;
                }
                break;
            case 502611593:
                if (str.equals("interests")) {
                    b = 9;
                }
                break;
            case 536683137:
                if (str.equals("facilities")) {
                    b = 10;
                }
                break;
            case 573756355:
                if (str.equals("merchandise")) {
                    b = Ascii.VT;
                }
                break;
            case 860243866:
                if (str.equals("thrillFactor")) {
                    b = Ascii.FF;
                }
                break;
            case 1059070984:
                if (str.equals("quickService")) {
                    b = Ascii.CR;
                }
                break;
            case 1117862993:
                if (str.equals(BENEFIT_TYPE)) {
                    b = Ascii.SO;
                }
                break;
            case 1118661956:
                if (str.equals("cuisine")) {
                    b = Ascii.SI;
                }
                break;
            case 1628821225:
                if (str.equals("activityType")) {
                    b = Ascii.DLE;
                }
                break;
            case 1956282082:
                if (str.equals("entertainmentType")) {
                    b = 17;
                }
                break;
            case 2014762949:
                if (str.equals("mobilityDisabilities")) {
                    b = Ascii.DC2;
                }
                break;
        }
        switch (b) {
            case 0:
                return FacetCategory.FacetCategoryTypes.OTHER_DINING;
            case 1:
                return FacetCategory.FacetCategoryTypes.ENTITY_TYPE;
            case 2:
                return FacetCategory.FacetCategoryTypes.PRICE_RANGE;
            case 3:
                return FacetCategory.FacetCategoryTypes.GRAB;
            case 4:
                return FacetCategory.FacetCategoryTypes.HEIGHT;
            case 5:
                return FacetCategory.FacetCategoryTypes.TABLE_SERVICE;
            case 6:
                return FacetCategory.FacetCategoryTypes.AGE;
            case 7:
                return FacetCategory.FacetCategoryTypes.EXPERIENCE_TYPE;
            case 8:
                return FacetCategory.FacetCategoryTypes.LANDS;
            case 9:
                return FacetCategory.FacetCategoryTypes.INTERESTS;
            case 10:
                return FacetCategory.FacetCategoryTypes.DINING_FACILITY;
            case 11:
                return FacetCategory.FacetCategoryTypes.MERCHANDISE;
            case 12:
                return FacetCategory.FacetCategoryTypes.THRILL_LEVEL;
            case 13:
                return FacetCategory.FacetCategoryTypes.QUICK;
            case 14:
                return FacetCategory.FacetCategoryTypes.BENEFIT;
            case 15:
                return FacetCategory.FacetCategoryTypes.CUISINE;
            case 16:
                return FacetCategory.FacetCategoryTypes.ACTIVITY_TYPE;
            case 17:
                return FacetCategory.FacetCategoryTypes.ENTERTAINMENT_TYPE;
            case 18:
                return FacetCategory.FacetCategoryTypes.ACCESSIBILITY_MOBILITIES;
            default:
                return null;
        }
    }

    private Ordering<FinderItem> getWaitTimeSorter(final SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper) {
        return new Ordering<FinderItem>() { // from class: com.disney.wdpro.facilityui.manager.FacilityUIManagerImpl.4
            private Pattern pattern;
            private String sortingRegex;

            {
                String string = FacilityUIManagerImpl.this.context.getString(R.string.finder_list_sorter_english_regex);
                this.sortingRegex = string;
                this.pattern = Pattern.compile(string, 2);
            }

            private String getCompareValue(String str, FinderItem finderItem) {
                String ancestorEntertainmentVenue = "";
                if (finderItem.getAncestorFacilityName() != null) {
                    if ((finderItem.getAncestorFacilityName() + finderItem.getAncestorThemePark()) != null) {
                        if ((finderItem.getAncestorThemePark() + finderItem.getAncestorEntertainmentVenue()) != null) {
                            ancestorEntertainmentVenue = finderItem.getAncestorEntertainmentVenue();
                        }
                    }
                }
                return (String) FinderAdapterUtils.either(str, ancestorEntertainmentVenue);
            }

            @Override // com.google.common.collect.Ordering, java.util.Comparator
            public int compare(FinderItem finderItem, FinderItem finderItem2) {
                WaitTimeInfo waitTimeForFacility = schedulesAndWaitTimesWrapper.getWaitTimesEvent().getWaitTimeForFacility(finderItem.getId());
                WaitTimeInfo waitTimeForFacility2 = schedulesAndWaitTimesWrapper.getWaitTimesEvent().getWaitTimeForFacility(finderItem2.getId());
                boolean z = false;
                boolean z2 = waitTimeForFacility != null && waitTimeForFacility.getWaitTime() != null && waitTimeForFacility.getWaitTime().isPresent() && waitTimeForFacility.getWaitTime().get().intValue() >= 0;
                if (waitTimeForFacility2 != null && waitTimeForFacility2.getWaitTime() != null && waitTimeForFacility2.getWaitTime().isPresent() && waitTimeForFacility2.getWaitTime().get().intValue() >= 0) {
                    z = true;
                }
                return ComparisonChain.start().compare(Boolean.valueOf(FacilityUIManagerImpl.this.isFacilityTemporaryClosed(schedulesAndWaitTimesWrapper, finderItem)), Boolean.valueOf(FacilityUIManagerImpl.this.isFacilityTemporaryClosed(schedulesAndWaitTimesWrapper, finderItem2)), Ordering.natural()).compare(z2 ? waitTimeForFacility.getWaitTime().get() : null, z ? waitTimeForFacility2.getWaitTime().get() : null, Ordering.natural().nullsLast()).compare(getCompareValue(this.pattern.matcher(finderItem.getName()).replaceAll("").toLowerCase().trim(), finderItem), getCompareValue(this.pattern.matcher(finderItem2.getName()).replaceAll("").toLowerCase().trim(), finderItem2), Ordering.natural()).result();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isFacilityTemporaryClosed(SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper, FinderItem finderItem) {
        Schedule.ScheduleType facilityScheduleType = schedulesAndWaitTimesWrapper.getSchedulesEvent().getFacilityScheduleType(finderItem.getId());
        WaitTimeInfo waitTimeForFacility = schedulesAndWaitTimesWrapper.getWaitTimesEvent().getWaitTimeForFacility(finderItem.getId());
        if (schedulesAndWaitTimesWrapper.getWaitTimesEvent().isWaitTimesSuccess() && waitTimeForFacility != null && waitTimeForFacility.isDown()) {
            return facilityScheduleType == Schedule.ScheduleType.OPERATING || facilityScheduleType == Schedule.ScheduleType.EXTRA_MAGIC_HOUR_AND_MAGIC_MORNING || facilityScheduleType == Schedule.ScheduleType.EXTRA_MAGIC_HOURS;
        }
        return false;
    }

    private List<FinderItem> transformFacilities(List<Facility> list) {
        if (list == null) {
            return null;
        }
        return FluentIterable.from(list).transform(new Function<Facility, FinderItem>() { // from class: com.disney.wdpro.facilityui.manager.FacilityUIManagerImpl.5
            @Override // com.google.common.base.Function
            public FinderItem apply(Facility facility) {
                if (facility == null) {
                    return null;
                }
                FacilityType facilityTypeLookupByFacility = FacilityUIManagerImpl.this.facilityTypeContainer.lookupByFacility(facility);
                List<Facility> listFindRelatedFacilities = FacilityUIManagerImpl.this.facilityDAO.findRelatedFacilities(facility.getId());
                if (facilityTypeLookupByFacility != null) {
                    return new FacilityFinderItem(facility, listFindRelatedFacilities, facilityTypeLookupByFacility);
                }
                return null;
            }
        }).filter(Predicates.notNull()).toList();
    }

    private List<FinderItem> transformListFacilities(List<Facility> list) {
        if (list == null) {
            return null;
        }
        return FluentIterable.from(list).transform(new Function<Facility, FinderItem>() { // from class: com.disney.wdpro.facilityui.manager.FacilityUIManagerImpl.6
            @Override // com.google.common.base.Function
            public FinderItem apply(Facility facility) {
                return FacilityUIManagerImpl.this.transformListFacility(facility);
            }
        }).filter(Predicates.notNull()).toList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public FacilityFinderItem transformListFacility(Facility facility) {
        if (facility == null) {
            return null;
        }
        FacilityType facilityTypeLookupByFacility = this.facilityTypeContainer.lookupByFacility(facility);
        List<Facility> listFindRelatedFacilities = this.facilityDAO.findRelatedFacilities(facility.getId());
        if (facility.getType() == Facility.FacilityDataType.GUEST_SERVICES || facility.getType() == Facility.FacilityDataType.ENTERTAINMENT || facility.getType() == Facility.FacilityDataType.EVENTS || facility.getType() == Facility.FacilityDataType.RECREATION || facility.getType() == Facility.FacilityDataType.TOURS) {
            if (facilityTypeLookupByFacility != null) {
                return new FacilityFinderItem(facility, facilityTypeLookupByFacility, this.schedulesAndWaitTimesWrapper, listFindRelatedFacilities);
            }
            return null;
        }
        if (facilityTypeLookupByFacility != null) {
            return new FacilityFinderItem(facility, facilityTypeLookupByFacility, this.schedulesAndWaitTimesWrapper, listFindRelatedFacilities);
        }
        return null;
    }

    public Predicate<FinderItem> excludeFacilitiesPredicate(final List<String> list) {
        return new Predicate<FinderItem>() { // from class: com.disney.wdpro.facilityui.manager.FacilityUIManagerImpl.7
            @Override // com.google.common.base.Predicate
            public boolean apply(FinderItem finderItem) {
                return FluentIterable.from(list).filter(FacilityUIManagerImpl.this.sameFacilityPredicate(finderItem)).isEmpty();
            }
        };
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public FacilityUIManager.FacilityInformationEvent fetchFacilityInformation(FinderItem finderItem) {
        FacilityUIManager.FacilityInformationEvent facilityInformationEvent = new FacilityUIManager.FacilityInformationEvent();
        facilityInformationEvent.setResult(buildFinderDetailModel(finderItem));
        facilityInformationEvent.reserveEntriesModelList = this.facilityDAO.findReserveEntries(finderItem.getId());
        return facilityInformationEvent;
    }

    public List<FinderItem> filterFacilitiesWithRemoteConfig(List<FinderItem> list) {
        RemoteConfig remoteConfig = (RemoteConfig) SharedPreferenceUtility.getObject(this.context, RemoteConfig.class.getSimpleName(), null, RemoteConfig.class);
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        if (remoteConfig == null || remoteConfig.getValues() == null) {
            return list;
        }
        if (remoteConfig.getValues().getHiddenInFinderFacilities() != null) {
            arrayListNewArrayList.addAll(remoteConfig.getValues().getHiddenInFinderFacilities());
        }
        return FluentIterable.from(list).filter(excludeFacilitiesPredicate(arrayListNewArrayList)).toList();
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public List<FacilityCategoryDTO> findAllHomePageFacilityCategories() {
        return this.facilityDAO.findAllHomePageFacilityCategories();
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public List<Schedule> findByFacilityIdAndDate(String str, String str2) {
        return this.scheduleDAO.findByFacilityIdAndDate(str, str2);
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public List<FacilityFacet> findFacetsByFacilityId(String str) {
        return this.facilityDAO.findFacetsByFacilityId(str);
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public List<String> findInHereFacility(String str) {
        return this.facilityDAO.findRelatedFindInHereIds(str);
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public List<String> findRelatedCoupons(String str) {
        return this.facilityDAO.findRelatedCoupons(str);
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public List<RelatedTickets> findRelatedTickets(String str) {
        return this.facilityDAO.findRelatedTickets(str);
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public Future<List<FacilityCategoryDTO>> getCategories() {
        return Futures.immediateFuture(this.facilityDAO.findAllFinderFacilityCategories());
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public String getDummyTypeByFacility(FinderItem finderItem) {
        try {
            String id = (!FinderItemUtils.INSTANCE.isPOIType(finderItem.getType()) || TextUtils.isEmpty(finderItem.getAncestorFacilityId())) ? finderItem.getId() : finderItem.getAncestorFacilityId();
            List<String> listFindFacilityKey = this.facilityDAO.findFacilityKey(id);
            for (String str : listFindFacilityKey) {
                if (this.facilityDAO.findAllFacilityIdsByKey(str).contains(id)) {
                    return str;
                }
            }
            return !CollectionsUtils.isNullOrEmpty(listFindFacilityKey) ? listFindFacilityKey.get(0) : finderItem.getType().getType();
        } catch (Exception e) {
            ExceptionHandler.normal(e).handleException();
            return finderItem.getType().getType();
        }
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public String getDummyTypeByFacilityId(String str) {
        String str2 = null;
        try {
            List<FacilityCategoryDTO> list = getCategories().get();
            for (int i = 0; i < list.size(); i++) {
                String key = list.get(i).getKey();
                for (CharSequence charSequence : this.facilityDAO.findAllFacilityIdsByKey(key)) {
                    if (str.equals(charSequence) || str.contains(charSequence)) {
                        str2 = key;
                        break;
                    }
                }
            }
            return str2;
        } catch (InterruptedException | ExecutionException e) {
            ExceptionHandler.normal(e).handleException();
            return str2;
        }
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public List<FinderItem> getFacilitiesForList(List<FinderItem> list, boolean z) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        if (!z || this.schedulesAndWaitTimesWrapper.getWaitTimesEvent() == null || this.schedulesAndWaitTimesWrapper.getSchedulesEvent() == null) {
            return this.finderItemSorter.sort(arrayList);
        }
        Collections.sort(arrayList, getWaitTimeSorter(this.schedulesAndWaitTimesWrapper));
        return arrayList;
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public FacilityType getFacilityType(Facility facility) {
        return this.facilityTypeContainer.lookupByDatabaseType(facility.getType());
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public FacilityUIManager.FavoriteFacilityQueryEvent getFavoriteFacilityIdsWithFilter(List<String> list, FacilityFilter facilityFilter) {
        currentIds = list;
        Preconditions.checkNotNull(list);
        FacilityUIManager.FavoriteFacilityQueryEvent favoriteFacilityQueryEvent = new FacilityUIManager.FavoriteFacilityQueryEvent();
        favoriteFacilityQueryEvent.setResult(filterFinderItems(transformListFacilities(this.facilityDAO.findWithFacilityIds(list)), facilityFilter));
        return favoriteFacilityQueryEvent;
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public FinderItem getFinderItem(String str) {
        Facility facilityFindWithId = this.facilityDAO.findWithId(str);
        FacilityType facilityTypeLookupByFacility = this.facilityTypeContainer.lookupByFacility(facilityFindWithId);
        if (facilityFindWithId != null) {
            return new FacilityFinderItem(facilityFindWithId, this.facilityDAO.findRelatedFacilities(facilityFindWithId.getId()), facilityTypeLookupByFacility);
        }
        return null;
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public FacilityUIManager.FindFacilityByIdEvent getFinderItemByFacilityId(String str) {
        FacilityUIManager.FindFacilityByIdEvent findFacilityByIdEvent = new FacilityUIManager.FindFacilityByIdEvent();
        Facility facilityFindWithId = this.facilityDAO.findWithId(str);
        FacilityFinderItem facilityFinderItem = facilityFindWithId == null ? null : new FacilityFinderItem(facilityFindWithId, this.facilityTypeContainer.lookupByFacility(facilityFindWithId), this.facilityDAO.findRelatedMedias(str));
        if (facilityFinderItem != null) {
            findFacilityByIdEvent.setResult(facilityFinderItem);
            return findFacilityByIdEvent;
        }
        findFacilityByIdEvent.setException(new Exception());
        return findFacilityByIdEvent;
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public FacilityUIManager.FacilityQueryEvent getFinderItemsByFacilityIdsWithFilter(String str, FacilityFilter facilityFilter) {
        List<String> listFindAllFacilityIdsByKey = this.facilityDAO.findAllFacilityIdsByKey(str);
        currentIds = listFindAllFacilityIdsByKey;
        Preconditions.checkNotNull(listFindAllFacilityIdsByKey);
        FacilityUIManager.FacilityQueryEvent facilityQueryEvent = new FacilityUIManager.FacilityQueryEvent();
        facilityQueryEvent.setResult(filterFinderItems(transformListFacilities(this.facilityDAO.findWithFacilityIds(listFindAllFacilityIdsByKey)), facilityFilter));
        return facilityQueryEvent;
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public List<FinderItem> getFinderItemsByIds(List<String> list) {
        return transformFacilities(this.facilityDAO.findWithFacilityIds(list));
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public List<FinderItem> getFinderItemsFacilityTypeByFacilityIds(String str) {
        List<String> listFindAllFacilityIdsByKey = this.facilityDAO.findAllFacilityIdsByKey(str);
        Preconditions.checkNotNull(listFindAllFacilityIdsByKey);
        return transformFacilities(this.facilityDAO.findWithFacilityIds(listFindAllFacilityIdsByKey));
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public FacilityUIManager.FacilityTypeQueryEvent getFinderItemsTypeByFacilityIds(List<String> list) {
        Preconditions.checkNotNull(list);
        FacilityUIManager.FacilityTypeQueryEvent facilityTypeQueryEvent = new FacilityUIManager.FacilityTypeQueryEvent();
        facilityTypeQueryEvent.setResult(transformFacilities(this.facilityDAO.findWithFacilityIds(list)));
        return facilityTypeQueryEvent;
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public FacilityUIManager.SearchFacilityQueryEvent getSearchFacilityIdsWithFilter(boolean z, List<SearchFacilityInfo> list) {
        FacilityUIManager.SearchFacilityQueryEvent searchFacilityQueryEvent = new FacilityUIManager.SearchFacilityQueryEvent();
        if (!CollectionsUtils.isNullOrEmpty(list)) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                SearchFacilityInfo searchFacilityInfo = list.get(i);
                if (FinderUtils.INSTANCE.isFacilityCategory(searchFacilityInfo)) {
                    FacilityFinderItem facilityFinderItemTransformListFacility = transformListFacility(this.facilityDAO.findWithId(searchFacilityInfo.getInfoId()));
                    if (facilityFinderItemTransformListFacility != null) {
                        arrayList.add(new SearchFinderItem(facilityFinderItemTransformListFacility, searchFacilityInfo));
                    }
                } else {
                    arrayList.add(new SearchFinderItem(null, searchFacilityInfo));
                }
            }
            searchFacilityQueryEvent.isSearchBackFillList = z;
            searchFacilityQueryEvent.searchFacilityList = arrayList;
        }
        return searchFacilityQueryEvent;
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public FacilityUIManager.TodayPlanFacilityQueryEvent getTodayPlanFacilityIdsWithFilter(List<String> list, FacilityFilter facilityFilter) {
        currentIds = list;
        Preconditions.checkNotNull(list);
        FacilityUIManager.TodayPlanFacilityQueryEvent todayPlanFacilityQueryEvent = new FacilityUIManager.TodayPlanFacilityQueryEvent();
        todayPlanFacilityQueryEvent.setResult(filterFinderItems(transformListFacilities(this.facilityDAO.findWithFacilityIds(list)), facilityFilter));
        return todayPlanFacilityQueryEvent;
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public FacilityUIManager.DetailFacetQueryEvent lookupDetailFacets(String str) {
        FacilityUIManager.DetailFacetQueryEvent detailFacetQueryEvent = new FacilityUIManager.DetailFacetQueryEvent();
        detailFacetQueryEvent.setResult(this.facilityDAO.findDetailFacetsByFacilityId(str));
        return detailFacetQueryEvent;
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public FacilityUIManager.GroupedDetailFacetQueryEvent lookupDetailGroupedFacets() {
        FacilityUIManager.GroupedDetailFacetQueryEvent groupedDetailFacetQueryEvent = new FacilityUIManager.GroupedDetailFacetQueryEvent();
        groupedDetailFacetQueryEvent.setResult(this.facilityDAO.findDetailFacets());
        return groupedDetailFacetQueryEvent;
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public FacilityUIManager.FacilityFacetQueryEvent lookupFacets(String str) {
        FacilityUIManager.FacilityFacetQueryEvent facilityFacetQueryEvent = new FacilityUIManager.FacilityFacetQueryEvent();
        facilityFacetQueryEvent.setResult(this.facilityDAO.findFacetsByFacilityId(str));
        return facilityFacetQueryEvent;
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public FacilityUIManager.FacilityQueryEvent lookupFacilities(Facility.FacilityDataType facilityDataType, FacilityFilter facilityFilter) {
        FacilityUIManager.FacilityQueryEvent facilityQueryEvent = new FacilityUIManager.FacilityQueryEvent();
        facilityQueryEvent.setResult(this.finderItemSorter.sort(filterFinderItems(transformFacilities(this.facilityDAO.findWithTypeOrVirtualWithParentType(facilityDataType)), facilityFilter)));
        return facilityQueryEvent;
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public FacilityUIManager.FilterFacetsQueryEvent lookupFilterFacets(String str, List<LocationFilterItem> list) {
        FacilityUIManager.FilterFacetsQueryEvent filterFacetsQueryEvent = new FacilityUIManager.FilterFacetsQueryEvent();
        LinkedListMultimap<FinderFilterCategoryWrapper, FinderFacetItem> linkedListMultimapCreate = LinkedListMultimap.create();
        for (Map.Entry<String, FacilityFacetGroup> entry : this.facilityDAO.findAllFacetsPerCategoryByDummyType(str).entrySet()) {
            FacilityFacetGroup value = entry.getValue();
            if (value != null && !entry.getKey().equals("location")) {
                for (FacilityFacet facilityFacet : value.getFacetList()) {
                    if (getLocalFacetCategory(value.getFacetCategory()) != null) {
                        FinderFilterCategoryWrapper finderFilterCategoryWrapper = new FinderFilterCategoryWrapper(getLocalFacetCategory(value.getFacetCategory()), value.getLegend());
                        FacilityFinderFacetItem facilityFinderFacetItem = new FacilityFinderFacetItem(facilityFacet);
                        if (value.getFacetCategory().equals(BENEFIT_TYPE)) {
                            if (facilityFinderFacetItem.getId().equals(FastPass)) {
                                int i = 0;
                                while (true) {
                                    if (i < currentIds.size()) {
                                        if (!PropertyUtil.isDPAFacility(PropertyUtil.totalTickets, currentIds.get(i))) {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (facilityFinderFacetItem.getId().equals(Coupon)) {
                                int i2 = 0;
                                while (true) {
                                    if (i2 < currentIds.size()) {
                                        if (!PropertyUtil.isCouponFacility(PropertyUtil.totalCoupons, currentIds.get(i2))) {
                                            i2++;
                                        }
                                    }
                                }
                            }
                            if (facilityFinderFacetItem.getId().equals(DisneyStandByPass)) {
                                for (int i3 = 0; i3 < currentIds.size(); i3++) {
                                    if (TextUtils.isEmpty(PropertyUtil.getDSPTimeSlot(currentIds.get(i3), this.context))) {
                                    }
                                }
                            }
                        }
                        linkedListMultimapCreate.put(finderFilterCategoryWrapper, facilityFinderFacetItem);
                        break;
                    }
                }
            } else if (value != null && entry.getKey().equals("location")) {
                ArrayList arrayListNewArrayList = Lists.newArrayList();
                Iterator<FacilityFacet> it = value.getFacetList().iterator();
                while (it.hasNext()) {
                    arrayListNewArrayList.add(new LocationsFilter(it.next().getUrlFriendlyId(), false));
                }
                createLocationFilterOption(arrayListNewArrayList, linkedListMultimapCreate);
            }
        }
        filterFacetsQueryEvent.setResult(linkedListMultimapCreate);
        return filterFacetsQueryEvent;
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public FacilityUIManager.GroupedFacilityCouponQueryEvent lookupGroupedCoupons() {
        FacilityUIManager.GroupedFacilityCouponQueryEvent groupedFacilityCouponQueryEvent = new FacilityUIManager.GroupedFacilityCouponQueryEvent();
        groupedFacilityCouponQueryEvent.setResult(this.facilityDAO.findAllRelatedCoupons());
        return groupedFacilityCouponQueryEvent;
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public FacilityUIManager.GroupedFacilityFacetQueryEvent lookupGroupedFacets() {
        FacilityUIManager.GroupedFacilityFacetQueryEvent groupedFacilityFacetQueryEvent = new FacilityUIManager.GroupedFacilityFacetQueryEvent();
        groupedFacilityFacetQueryEvent.setResult(this.facilityDAO.findAllFacets());
        return groupedFacilityFacetQueryEvent;
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public FacilityUIManager.GroupedFacilityTicketQueryEvent lookupGroupedTickets() {
        FacilityUIManager.GroupedFacilityTicketQueryEvent groupedFacilityTicketQueryEvent = new FacilityUIManager.GroupedFacilityTicketQueryEvent();
        groupedFacilityTicketQueryEvent.setResult(this.facilityDAO.findAllRelatedTickets());
        return groupedFacilityTicketQueryEvent;
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public FacilityUIManager.GuestServicePOIQueryEvent lookupGuestServicePOIsExcept(List<FacilityType.FacilityTypes> list, FacilityFilter facilityFilter) {
        final List listTransform = Lists.transform(list, new Function<FacilityType.FacilityTypes, String>() { // from class: com.disney.wdpro.facilityui.manager.FacilityUIManagerImpl.1
            @Override // com.google.common.base.Function
            public String apply(FacilityType.FacilityTypes facilityTypes) {
                return FacilityUIManagerImpl.this.facilityTypeContainer.getFacilityTypeByType(facilityTypes).getAncestorId();
            }
        });
        FacilityUIManager.GuestServicePOIQueryEvent guestServicePOIQueryEvent = new FacilityUIManager.GuestServicePOIQueryEvent();
        List<Facility> listFindWithFacilityIds = this.facilityDAO.findWithFacilityIds(this.facilityDAO.findAllFacilityIdsByKey(FacilityConstantsKt.GUEST_SERVICE));
        ArrayListMultimap<String, Facility> arrayListMultimapFindPointsOfInterestGroupedByGuestServices = this.facilityDAO.findPointsOfInterestGroupedByGuestServices();
        final ArrayListMultimap arrayListMultimapCreate = ArrayListMultimap.create();
        for (String str : arrayListMultimapFindPointsOfInterestGroupedByGuestServices.keySet()) {
            List<FinderItem> listFilterFinderItems = filterFinderItems(transformFacilities(arrayListMultimapFindPointsOfInterestGroupedByGuestServices.get((Object) str)), facilityFilter);
            if (!listFilterFinderItems.isEmpty()) {
                arrayListMultimapCreate.putAll(str, listFilterFinderItems);
            }
        }
        ArrayList arrayListNewArrayList = Lists.newArrayList(Iterables.transform(Iterables.filter(listFindWithFacilityIds, new Predicate<Facility>() { // from class: com.disney.wdpro.facilityui.manager.FacilityUIManagerImpl.2
            @Override // com.google.common.base.Predicate
            public boolean apply(Facility facility) {
                return (facility == null || listTransform.contains(facility.getId()) || !arrayListMultimapCreate.containsKey(facility.getId()) || arrayListMultimapCreate.get((Object) facility.getId()).isEmpty() || facility.getLongitude() == TangramUtils.DEFAULT_ZERO_MARGIN || facility.getLatitude() == TangramUtils.DEFAULT_ZERO_MARGIN) ? false : true;
            }
        }), new Function<Facility, String>() { // from class: com.disney.wdpro.facilityui.manager.FacilityUIManagerImpl.3
            @Override // com.google.common.base.Function
            public String apply(Facility facility) {
                return facility == null ? "" : facility.getId();
            }
        }));
        Set<String> setKeySet = arrayListMultimapCreate.keySet();
        ArrayList arrayListNewArrayList2 = Lists.newArrayList();
        for (String str2 : setKeySet) {
            if (!TextUtils.isEmpty(str2) && !arrayListNewArrayList.contains(str2)) {
                arrayListNewArrayList2.add(str2);
            }
        }
        Iterator it = arrayListNewArrayList2.iterator();
        while (it.hasNext()) {
            arrayListMultimapCreate.removeAll(it.next());
        }
        guestServicePOIQueryEvent.ancestorFacilities = transformFacilities(listFindWithFacilityIds);
        guestServicePOIQueryEvent.setResult(arrayListMultimapCreate);
        return guestServicePOIQueryEvent;
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public FacilityUIManager.GroupedListFacetQueryEvent lookupListGroupedFacets() {
        FacilityUIManager.GroupedListFacetQueryEvent groupedListFacetQueryEvent = new FacilityUIManager.GroupedListFacetQueryEvent();
        groupedListFacetQueryEvent.setResult(this.facilityDAO.findListFacets());
        return groupedListFacetQueryEvent;
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public FacilityUIManager.ReturnDiningMenuEvent lookupMenusForFacility(String str, String str2, MenuApiClient.MealType mealType) {
        FacilityUIManager.ReturnDiningMenuEvent returnDiningMenuEvent = new FacilityUIManager.ReturnDiningMenuEvent();
        try {
            returnDiningMenuEvent.setResult(this.menuApiClient.fetchMenusForFacility(str, null, null));
            return returnDiningMenuEvent;
        } catch (IOException e) {
            returnDiningMenuEvent.setException(e);
            return returnDiningMenuEvent;
        }
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public FacilityUIManager.FacilityQueryEvent lookupNearBy() {
        Double dValueOf;
        FacilityUIManager.FacilityQueryEvent facilityQueryEvent = new FacilityUIManager.FacilityQueryEvent();
        List<FacilityCategoryDTO> listFindAllFinderFacilityCategories = this.facilityDAO.findAllFinderFacilityCategories();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < listFindAllFinderFacilityCategories.size(); i++) {
            arrayList.addAll(this.facilityDAO.findAllFacilityIdsByKey(listFindAllFinderFacilityCategories.get(i).getKey()));
        }
        List<FinderItem> listTransformListFacilities = transformListFacilities(this.facilityDAO.findWithFacilityIds(removeDuplicateFacilityId(arrayList)));
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < listTransformListFacilities.size(); i2++) {
            if (listTransformListFacilities.get(i2).getLatitude() != TangramUtils.DEFAULT_ZERO_MARGIN && listTransformListFacilities.get(i2).getLongitude() != TangramUtils.DEFAULT_ZERO_MARGIN) {
                List<Facility> relatedFacilities = listTransformListFacilities.get(i2).getRelatedFacilities();
                if (relatedFacilities == null || relatedFacilities.isEmpty()) {
                    DistancesUtils distancesUtils = DistancesUtils.INSTANCE;
                    dValueOf = Double.valueOf(distancesUtils.DistanceOfTwoPoints(distancesUtils.getUSER_LAT(), distancesUtils.getUSER_LNG(), listTransformListFacilities.get(i2).getLatitude(), listTransformListFacilities.get(i2).getLongitude()));
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    for (int i3 = 0; i3 < relatedFacilities.size(); i3++) {
                        DistancesUtils distancesUtils2 = DistancesUtils.INSTANCE;
                        arrayList3.add(Double.valueOf(distancesUtils2.DistanceOfTwoPoints(distancesUtils2.getUSER_LAT(), distancesUtils2.getUSER_LNG(), relatedFacilities.get(i3).getLatitude(), relatedFacilities.get(i3).getLongitude())));
                    }
                    dValueOf = (Double) Collections.min(arrayList3);
                }
                listTransformListFacilities.get(i2).setDistance(dValueOf);
            }
        }
        List<FinderItem> listSort = new DistanceSort().sort(FinderUtils.INSTANCE.filterOutAllHiddenFacility(this.context, listTransformListFacilities, this.schedulesAndWaitTimesWrapper.getSchedulesEvent()));
        for (int i4 = 0; i4 < 30; i4++) {
            arrayList2.add(listSort.get(i4));
        }
        facilityQueryEvent.setResult(arrayList2);
        return facilityQueryEvent;
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public FacilityUIManager.FacilityQueryEvent lookupPhotoPasses(FacilityFilter facilityFilter) {
        FacilityUIManager.FacilityQueryEvent facilityQueryEvent = new FacilityUIManager.FacilityQueryEvent();
        facilityQueryEvent.setResult(this.finderItemSorter.sort(filterFinderItems(transformFacilities(this.facilityDAO.findPhotoPasses()), facilityFilter)));
        return facilityQueryEvent;
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public List<FinderItem> lookupPhotoPassesFacilityType(FacilityFilter facilityFilter) {
        return transformFacilities(this.facilityDAO.findPhotoPasses());
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public FacilityUIManager.RelatedFacilitiesQueryEvent lookupRelatedFacilitiesSync(String str) {
        Facility facilityFindWithId = this.facilityDAO.findWithId(str);
        List<Facility> listFindRelatedFacilities = this.facilityDAO.findRelatedFacilities(str);
        List<RelatedMediasInfo> listFindRelatedMedias = this.facilityDAO.findRelatedMedias(str);
        FacilityUIManager.RelatedFacilitiesQueryEvent relatedFacilitiesQueryEvent = new FacilityUIManager.RelatedFacilitiesQueryEvent();
        relatedFacilitiesQueryEvent.ancestorFacility = new FacilityFinderItem(facilityFindWithId, this.facilityTypeContainer.lookupByFacility(facilityFindWithId), listFindRelatedMedias);
        relatedFacilitiesQueryEvent.setResult(transformFacilities(listFindRelatedFacilities));
        return relatedFacilitiesQueryEvent;
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public List<FinderItem> lookupRelatedFinderItem(String str) {
        return transformFacilities(this.facilityDAO.findRelatedFacilities(str));
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public FacilityUIManager.FacilityQueryEvent lookupRestrooms(FacilityFilter facilityFilter) {
        FacilityUIManager.FacilityQueryEvent facilityQueryEvent = new FacilityUIManager.FacilityQueryEvent();
        facilityQueryEvent.setResult(this.finderItemSorter.sort(filterFinderItems(transformFacilities(this.facilityDAO.findRestrooms()), facilityFilter)));
        return facilityQueryEvent;
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public List<FinderItem> lookupRestroomsFacilityType(FacilityFilter facilityFilter) {
        return transformFacilities(this.facilityDAO.findRestrooms());
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public SchedulesEvent lookupSchedules() {
        List<Schedule> listFindByScheduleDate = this.scheduleDAO.findByScheduleDate(this.time.getServiceDateFormatter().format(new Date()));
        ArrayListMultimap arrayListMultimapCreate = ArrayListMultimap.create();
        if (listFindByScheduleDate != null) {
            for (Schedule schedule : listFindByScheduleDate) {
                arrayListMultimapCreate.put(schedule.getFacilityId(), schedule);
            }
        }
        SchedulesEvent schedulesEvent = new SchedulesEvent(arrayListMultimapCreate);
        this.schedulesAndWaitTimesWrapper.setSchedulesEvent(schedulesEvent);
        return schedulesEvent;
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public WaitTimesEvent lookupWaitTimes() {
        Map<String, WaitTimeInfo> mapRetrieveWaitTimesForDestination;
        try {
            mapRetrieveWaitTimesForDestination = this.waitTimesApiClient.retrieveWaitTimesForDestination(this.facilityConfig.getDestination());
        } catch (IOException unused) {
            mapRetrieveWaitTimesForDestination = null;
        }
        WaitTimesEvent waitTimesEvent = new WaitTimesEvent(mapRetrieveWaitTimesForDestination);
        if (mapRetrieveWaitTimesForDestination != null) {
            this.lastWaitTimeresult = mapRetrieveWaitTimesForDestination;
        } else {
            Map<String, WaitTimeInfo> map = this.lastWaitTimeresult;
            if (map != null) {
                Set<Map.Entry<String, WaitTimeInfo>> setEntrySet = map.entrySet();
                ArrayMap<String, String> arrayMap = new ArrayMap<>();
                for (Map.Entry<String, WaitTimeInfo> entry : setEntrySet) {
                    arrayMap.put(entry.getKey(), entry.getValue().getDisplayableWaitTime());
                }
                waitTimesEvent.setLastwaitTimeMap(arrayMap);
            }
        }
        this.schedulesAndWaitTimesWrapper.setWaitTimesEvent(waitTimesEvent);
        try {
            this.acpapiClient.retrieveACPForWaitTime();
        } catch (Exception e) {
            ExceptionHandler.normal(e).handleException();
        }
        try {
            SharedPreferenceUtility.putObject(this.context, DSPSchedule.class.getSimpleName(), this.dspScheduleApiClient.retrieveDSPScheduleForParkID(), DSPSchedule.class);
        } catch (IOException e2) {
            ExceptionHandler.io(e2).handleException();
        }
        return waitTimesEvent;
    }

    public List<String> removeDuplicateFacilityId(List<String> list) {
        TreeSet treeSet = new TreeSet(list);
        list.clear();
        list.addAll(treeSet);
        return list;
    }

    public Predicate<String> sameFacilityPredicate(final FinderItem finderItem) {
        return new Predicate<String>() { // from class: com.disney.wdpro.facilityui.manager.FacilityUIManagerImpl.8
            @Override // com.google.common.base.Predicate
            public boolean apply(String str) {
                return finderItem.getId().contains(str);
            }
        };
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityUIManager
    public FacilityUIManager.FinderDetailHotListItemClickEvent sendFinderDetailHotListItemClickEvent(List<BannerDataBean> list, BaseHotListDelegateAdapter.HotListTag hotListTag, int i) {
        return new FacilityUIManager.FinderDetailHotListItemClickEvent(hotListTag, list, i);
    }
}
