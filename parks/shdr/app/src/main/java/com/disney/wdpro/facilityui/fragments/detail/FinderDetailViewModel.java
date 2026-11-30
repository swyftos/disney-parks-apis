package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import android.location.Location;
import android.text.TextUtils;
import com.disney.shdr.geo_location.GeoLocationUtil;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.disney.wdpro.commons.monitor.LocationMonitor;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.disney.wdpro.facility.i18n.DisneyLocale;
import com.disney.wdpro.facility.model.FacilityDiscount;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.ReserveEntriesModel;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.adapters.FinderAdapterUtils;
import com.disney.wdpro.facilityui.business.FacilityLocationRule;
import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.fragments.detail.analytics.FinderDetailTrackingParam;
import com.disney.wdpro.facilityui.fragments.detail.constant.FacilityDisplayInType;
import com.disney.wdpro.facilityui.manager.FacetCategoryConfig;
import com.disney.wdpro.facilityui.manager.FacilityTypeContainer;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.model.AccessibilityCategory;
import com.disney.wdpro.facilityui.model.DSPBookingTimeSlotInfo;
import com.disney.wdpro.facilityui.model.FacetCategory;
import com.disney.wdpro.facilityui.model.FacilityFinderItem;
import com.disney.wdpro.facilityui.model.FindInHereEntity;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.model.Inventory;
import com.disney.wdpro.facilityui.model.MultiLocationEntity;
import com.disney.wdpro.facilityui.model.NearbyFacility;
import com.disney.wdpro.facilityui.model.NearbyInfo;
import com.disney.wdpro.facilityui.model.PremierAccessInfo;
import com.disney.wdpro.facilityui.model.SchedulesAndWaitTimesWrapper;
import com.disney.wdpro.facilityui.model.StandbyPassInfo;
import com.disney.wdpro.facilityui.util.DistancesUtils;
import com.disney.wdpro.facilityui.util.FindInHereOrderSort;
import com.disney.wdpro.facilityui.util.FinderDistanceUtil;
import com.disney.wdpro.facilityui.util.FinderItemUtils;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.facilityui.util.PromotionValidationUtils;
import com.disney.wdpro.facilityui.util.PropertyUtil;
import com.disney.wdpro.facilityui.util.SchedulesFilter;
import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.ImportantInfo;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.base.Predicates;
import com.google.common.base.Strings;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FinderDetailViewModel implements RecyclerViewType {
    private static final String NO_DATE_ENTERTAINMENT_DURATION = "00:00:00:0";
    private static final String NO_FASTPASS_FOR_DISTRIBUTION = "FASTPASS is Not Available";
    private static final String NO_TIME_ENTERTAINMENT_DURATION = "0";
    private final ACPUtils acpUtils;
    private final Context context;
    private final FacetCategoryConfig facetCategoryConfig;
    private final FacilityLocationRule facilityLocationRule;
    private final FacilityStatusRule facilityStatusRule;
    private final FacilityTypeContainer facilityTypeContainer;
    private FinderDetailModel finderDetailModel;
    public boolean isLoadingImage;
    private final Boolean isOppFlow;
    private final DisneyLocale locale;
    private final SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper;
    private final SchedulesFilter schedulesFilter;
    private final Time time;

    public FinderDetailViewModel(FinderDetailModel finderDetailModel, Time time, SchedulesFilter schedulesFilter, FacilityTypeContainer facilityTypeContainer, FacetCategoryConfig facetCategoryConfig, FacilityLocationRule facilityLocationRule, Boolean bool, ACPUtils aCPUtils, DisneyLocale disneyLocale, Context context, FacilityStatusRule facilityStatusRule, SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper) {
        this.finderDetailModel = finderDetailModel;
        this.time = time;
        this.schedulesFilter = schedulesFilter;
        this.facilityTypeContainer = facilityTypeContainer;
        this.facetCategoryConfig = facetCategoryConfig;
        this.facilityLocationRule = facilityLocationRule;
        this.isOppFlow = bool;
        this.acpUtils = aCPUtils;
        this.locale = disneyLocale;
        this.context = context;
        this.facilityStatusRule = facilityStatusRule;
        this.schedulesAndWaitTimesWrapper = schedulesAndWaitTimesWrapper;
    }

    private String formatFastPassTimes(String str) {
        return Time.formatDate(str, this.time.getServiceDateFormatter(), this.time.getShortTimeFormatter());
    }

    private Double getDistance(FinderItem finderItem, LocationMonitor locationMonitor) {
        double user_lat;
        double user_lng;
        DistancesUtils distancesUtils = DistancesUtils.INSTANCE;
        if (distancesUtils.getUSER_LAT() == TangramUtils.DEFAULT_ZERO_MARGIN) {
            user_lat = getLocation(locationMonitor) == null ? 31.154034d : getLocation(locationMonitor).getLatitude();
        } else {
            user_lat = distancesUtils.getUSER_LAT();
        }
        if (distancesUtils.getUSER_LNG() == TangramUtils.DEFAULT_ZERO_MARGIN) {
            user_lng = getLocation(locationMonitor) == null ? 121.665245d : getLocation(locationMonitor).getLongitude();
        } else {
            user_lng = distancesUtils.getUSER_LNG();
        }
        return Double.valueOf(distancesUtils.DistanceOfTwoPoints(user_lat, user_lng, finderItem.getFacility().getLatitude(), finderItem.getFacility().getLongitude()));
    }

    private Location getLocation(LocationMonitor locationMonitor) {
        Location lastKnownLocation = locationMonitor.getLastKnownLocation(true);
        if (lastKnownLocation != null) {
            return lastKnownLocation;
        }
        locationMonitor.scheduleSingleLocationUpdate(true);
        return locationMonitor.getLastKnownLocation(true);
    }

    private String getTimeToFastPass(String str) {
        try {
            return String.valueOf(this.time.getMinuteOfDay(this.time.trimToHourAndMinute(this.time.getShortTimeFormatter().parse(str)).getTime()) - this.time.getMinuteOfDay(Time.getNow().getTime()));
        } catch (ParseException unused) {
            return null;
        }
    }

    private boolean isFacilityFacet(FacetCategory.FacetCategoryTypes facetCategoryTypes) {
        String facetValueByType = getFacetValueByType(facetCategoryTypes);
        List<FacilityFacet> facetList = getFinderDetailModel().getFacetList();
        if (!facetList.isEmpty() && !Strings.isNullOrEmpty(facetValueByType)) {
            Iterator<FacilityFacet> it = facetList.iterator();
            while (it.hasNext()) {
                if (facetValueByType.equals(it.next().getFacetId())) {
                    return true;
                }
            }
        }
        return false;
    }

    public List<NearbyFacility> buildFinderInHereList(FacilityUIManager facilityUIManager, LocationMonitor locationMonitor, GeoLocationUtil geoLocationUtil) {
        ArrayList arrayList = new ArrayList();
        for (String str : facilityUIManager.findInHereFacility(getFinderItem().getAlternativeId())) {
            NearbyFacility nearbyFacility = new NearbyFacility();
            nearbyFacility.setFacilityId(str);
            FinderItem finderItem = facilityUIManager.getFinderItem(str);
            if (finderItem != null) {
                nearbyFacility.setDistance(getDistance(finderItem, locationMonitor));
                nearbyFacility.setDisplayInType(getFacilityDisplayInType());
                arrayList.add(nearbyFacility);
            }
        }
        if (FinderDistanceUtil.isLocationPermissionGranted(this.context) && geoLocationUtil.isInParkBounds(this.context)) {
            Collections.sort(arrayList, new FindInHereOrderSort());
        }
        return arrayList;
    }

    public List<FinderItem> buildHotFoodFacilityList(FacilityUIManager facilityUIManager, String str) {
        if (TextUtils.isEmpty(str)) {
            return new ArrayList();
        }
        List<FinderItem> finderItemsFacilityTypeByFacilityIds = facilityUIManager.getFinderItemsFacilityTypeByFacilityIds(str);
        ArrayList arrayList = new ArrayList();
        if (!CollectionsUtils.isNullOrEmpty(finderItemsFacilityTypeByFacilityIds)) {
            for (FinderItem finderItem : finderItemsFacilityTypeByFacilityIds) {
                if (!finderItem.getAlternativeId().equals(getFinderItem().getAlternativeId())) {
                    arrayList.add(finderItem);
                }
            }
        }
        return arrayList;
    }

    public List<AccessibilityCategory> getAccessibilityCategories() {
        return this.facetCategoryConfig.filterAccessibilityCategoryItems(this.finderDetailModel.getFacetList());
    }

    public String getCategoryKey() {
        return this.finderDetailModel.getCategoryKey();
    }

    public DSPBookingTimeSlotInfo getDSPBookingTimeSLotInfo() {
        return this.finderDetailModel.getDSPBookingTimeSLotInfo();
    }

    public List<FacilityFacet> getFacetByCategory(FacetCategory.FacetCategoryTypes facetCategoryTypes) {
        return FacilityFacet.filterByCategory(this.finderDetailModel.getFacetList(), this.facetCategoryConfig.getFacetValueByType(facetCategoryTypes));
    }

    public String getFacetDisplayStringByType(FacetCategory.FacetCategoryTypes facetCategoryTypes) {
        return this.facetCategoryConfig.getFacetDisplayStringByType(facetCategoryTypes);
    }

    public String getFacetValueByType(FacetCategory.FacetCategoryTypes facetCategoryTypes) {
        return this.facetCategoryConfig.getFacetValueByType(facetCategoryTypes);
    }

    public List<FacilityFacet> getFacetsListForGroup(FacetCategory.FacetCategoryTypes facetCategoryTypes) {
        List<FacetCategory.FacetCategoryTypes> facetsForGroup = this.facetCategoryConfig.getFacetsForGroup(facetCategoryTypes);
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        Iterator<FacetCategory.FacetCategoryTypes> it = facetsForGroup.iterator();
        while (it.hasNext()) {
            arrayListNewArrayList.addAll(getFacetByCategory(it.next()));
        }
        return arrayListNewArrayList;
    }

    public List<FacilityDiscount> getFacilityDiscounts() {
        return this.finderDetailModel.getFacilityDiscounts();
    }

    public FacilityDisplayInType getFacilityDisplayInType() {
        return this.finderDetailModel.getFacilityDisplayInType();
    }

    public int getFacilityIcon() {
        FinderItem finderItem = this.finderDetailModel.getFinderItem();
        int specialIconByAncestorId = this.facilityTypeContainer.getSpecialIconByAncestorId(finderItem.getId());
        if (specialIconByAncestorId > 0) {
            return specialIconByAncestorId;
        }
        int finderIconByAncestorId = this.facilityTypeContainer.getFinderIconByAncestorId(finderItem.getId());
        return (!finderItem.getFacilityType().isGuestService() || finderIconByAncestorId == -1) ? finderItem.getFacilityType().getFinderIcon() : finderIconByAncestorId;
    }

    public FindInHereEntity getFindInHereEntity() {
        return this.finderDetailModel.getFindInHereEntity();
    }

    public FinderDetailModel getFinderDetailModel() {
        return this.finderDetailModel;
    }

    public FinderDetailTrackingParam getFinderDetailTrackingParam() {
        return this.finderDetailModel.getFinderDetailTrackingParam();
    }

    public FinderItem getFinderItem() {
        return this.finderDetailModel.getFinderItem();
    }

    public String getHeaderTitle() {
        return this.finderDetailModel.getHeaderText();
    }

    public String getLocationString() {
        return FinderItemUtils.INSTANCE.getLocationDescription(this.context, this.finderDetailModel.getPoiFinderItem() != null ? this.finderDetailModel.getPoiFinderItem() : this.finderDetailModel.getFinderItem(), this.facilityLocationRule);
    }

    public MultiLocationEntity getMultiLocationEntity() {
        return this.finderDetailModel.getMultiLocationEntity();
    }

    public Inventory getNextAvailableInventory() {
        return this.finderDetailModel.getNextAvailableInventory();
    }

    public int getPhysicalConsiderationsDescription() {
        List<FacilityFacet> listFilterByCategory = FacilityFacet.filterByCategory(this.finderDetailModel.getFacetList(), getFacetValueByType(FacetCategory.FacetCategoryTypes.ACCESSIBILITY_PHYSICAL_CON));
        if (listFilterByCategory.isEmpty()) {
            return -1;
        }
        if (!FacilityFacet.filterById(listFilterByCategory, getFacetValueByType(FacetCategory.FacetCategoryTypes.HEALTH_CONCERNS)).isEmpty()) {
            return R.string.physical_considerations_health_advisory;
        }
        if (FacilityFacet.filterById(listFilterByCategory, getFacetValueByType(FacetCategory.FacetCategoryTypes.EXPECTANT_MOTHERS)).isEmpty()) {
            return -1;
        }
        return R.string.physical_considerations_expecting_mother;
    }

    public FinderItem getPoiFinderItem() {
        return this.finderDetailModel.getPoiFinderItem();
    }

    public PremierAccessInfo getPremierAccessInfo() {
        if (this.finderDetailModel.getPromotion() == null || this.finderDetailModel.getPromotion().getDisneyPremierAccess() == null) {
            return null;
        }
        return this.finderDetailModel.getPromotion().getDisneyPremierAccess();
    }

    public String getPricePerCapita() {
        List<FacilityFacet> facetByCategory = getFacetByCategory(FacetCategory.FacetCategoryTypes.PRICE_RANGE);
        if (CollectionsUtils.isNullOrEmpty(facetByCategory)) {
            return null;
        }
        return facetByCategory.size() > 1 ? Joiner.on(" - ").join(Iterables.transform(facetByCategory, new Function<FacilityFacet, String>() { // from class: com.disney.wdpro.facilityui.fragments.detail.FinderDetailViewModel.1
            @Override // com.google.common.base.Function
            public String apply(FacilityFacet facilityFacet) {
                return facilityFacet.getUrlFriendlyId();
            }
        })) : facetByCategory.get(0).getValue();
    }

    public List<FinderItem> getRelatedFacilities() {
        return this.finderDetailModel.getRelatedFacilities();
    }

    public List<ReserveEntriesModel> getReserveEntries() {
        return this.finderDetailModel.getReserveEntries();
    }

    public List<Schedule> getScheduleTypeForToday(Schedule.ScheduleType... scheduleTypeArr) {
        return this.schedulesFilter.filterByDayAndType(this.time.getNowTrimed(), this.finderDetailModel.getScheduleList(), scheduleTypeArr);
    }

    public List<Schedule> getSchedulesForToday() {
        return this.schedulesFilter.filterByDay(this.time.getNowTrimed(), this.finderDetailModel.getScheduleList());
    }

    public StandbyPassInfo getStandbyPassInfo() {
        if (this.finderDetailModel.getPromotion() == null || this.finderDetailModel.getPromotion().getComplimentaryPass() == null) {
            return null;
        }
        return this.finderDetailModel.getPromotion().getComplimentaryPass();
    }

    public Map<String, String> getTrackableAttributes() {
        HashMap map = new HashMap();
        FinderItem finderItem = this.finderDetailModel.getFinderItem();
        map.put(AnalyticsConstants.PAGE_DETAIL_NAME, finderItem.getName());
        map.put("entity.type", finderItem.getFacilityType().name());
        map.put(AnalyticsConstants.ONE_SOURCE_ID, finderItem.getId().split(Constants.SEMICOLON_STRING)[0]);
        if (this.finderDetailModel.getWaitTimesEvent() != null) {
            WaitTimeInfo waitTimeForFacility = this.finderDetailModel.getWaitTimesEvent().getWaitTimeForFacility(finderItem.getId());
            if (this.finderDetailModel.isParkOpen() && waitTimeForFacility != null && waitTimeForFacility.isFastPassAvailable()) {
                List<Schedule> scheduleTypeForToday = getScheduleTypeForToday(Schedule.ScheduleType.REFURBISHMENT);
                if (waitTimeForFacility.isClosed() || waitTimeForFacility.isDown() || !scheduleTypeForToday.isEmpty() || waitTimeForFacility.getFastPassStart().isEmpty() || waitTimeForFacility.getFastPassStart().contains(NO_FASTPASS_FOR_DISTRIBUTION)) {
                    map.put("fpreturn.time", "None Available");
                    map.put("fpreturn.window", "None");
                } else {
                    String fastPassTimes = formatFastPassTimes(waitTimeForFacility.getFastPassStart());
                    String timeToFastPass = getTimeToFastPass(fastPassTimes);
                    if (!TextUtils.isEmpty(timeToFastPass)) {
                        map.put("fpreturn.time", fastPassTimes);
                        map.put("fpreturn.window", timeToFastPass);
                    }
                }
            }
        }
        String str = (String) Iterables.find(Lists.newArrayList(finderItem.getAncestorThemePark(), finderItem.getAncestorResort(), finderItem.getAncestorEntertainmentVenue()), Predicates.notNull(), null);
        if (str != null && (finderItem instanceof FacilityFinderItem)) {
            String ancestorLand = finderItem.getAncestorLand();
            if (!TextUtils.isEmpty(ancestorLand)) {
                str = str + ":" + ancestorLand;
            }
        }
        map.put("location", str);
        map.put(AnalyticsConstants.DETAIL_REFURB, getScheduleTypeForToday(Schedule.ScheduleType.REFURBISHMENT).isEmpty() ? "0" : "1");
        return map;
    }

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    public int getViewType() {
        return 0;
    }

    public boolean isBestSellers() {
        return this.finderDetailModel.getFinderDetailTrackingParam().isBestSellers();
    }

    public boolean isBookable() {
        return !isPrepaid() && isFacilityFacet(FacetCategory.FacetCategoryTypes.RESERVATIONS_ACCEPTED);
    }

    public boolean isFacilityStatusSection() {
        return !TextUtils.isEmpty(this.facilityStatusRule.getDetailStatus(this.finderDetailModel.getFinderItem(), this.schedulesAndWaitTimesWrapper.getWaitTimesEvent(), new SchedulesEvent(this.finderDetailModel.getFinderItem().getAlternativeId(), this.finderDetailModel.getScheduleList())));
    }

    public boolean isGeneralWaitTimeSection() {
        return !TextUtils.isEmpty(this.facilityStatusRule.getDetailStatus(this.finderDetailModel.getFinderItem(), this.schedulesAndWaitTimesWrapper.getWaitTimesEvent(), new SchedulesEvent(this.finderDetailModel.getFinderItem().getAlternativeId(), this.finderDetailModel.getScheduleList()))) || (!FinderUtils.INSTANCE.isExitFacilityId(this.acpUtils, getFinderItem().getId()) && this.facilityStatusRule.waitTimeDisplayable(getFinderItem(), this.schedulesAndWaitTimesWrapper.getWaitTimesEvent(), this.schedulesAndWaitTimesWrapper.getSchedulesEvent()));
    }

    public boolean isMobileOrderAvailable() {
        return isFacilityFacet(FacetCategory.FacetCategoryTypes.MOBILE_ORDER);
    }

    public boolean isMultiLocationFacility() {
        return this.finderDetailModel.getPoiFinderItem() == null && FinderItemUtils.INSTANCE.isMultiLocationFacility(this.finderDetailModel.getFinderItem());
    }

    public boolean isOppFlow() {
        return this.isOppFlow.booleanValue();
    }

    public boolean isParkOpen() {
        return this.finderDetailModel.isParkOpen();
    }

    public boolean isPrepaid() {
        return this.finderDetailModel.isPrepaid();
    }

    public boolean isShowActivityEntryComponent() {
        return !CollectionsUtils.isNullOrEmpty(this.finderDetailModel.getReserveEntries());
    }

    public boolean isShowCouponSection() {
        return (this.finderDetailModel.getCouponInfo() == null || this.finderDetailModel.getCouponInfo().getToggleOn() == null || !this.finderDetailModel.getCouponInfo().getToggleOn().booleanValue() || this.finderDetailModel.getCouponInfo().getFoodBeverageProduct() == null || this.finderDetailModel.getCouponInfo().getFoodBeverageProduct().size() <= 0) ? false : true;
    }

    public boolean isShowDSPTimeSlot() {
        FinderItem finderItem = this.finderDetailModel.getFinderItem();
        boolean z = (getStandbyPassInfo() == null || getStandbyPassInfo().getToggleOn() == null || !getStandbyPassInfo().getToggleOn().booleanValue() || TextUtils.isEmpty(PropertyUtil.getDSPTimeSlot(finderItem.getId(), this.context)) || PropertyUtil.getDSPHiddenType(finderItem, this.context) == 0) ? false : true;
        this.finderDetailModel.setIsShowDSPInfo(z);
        return z;
    }

    public boolean isShowDescriptionSection() {
        return shouldShowAgeSection() || shouldShowScheduleSection() || shouldShowEventsDateSection() || shouldShowEntertainmentTypeSection();
    }

    public boolean isShowFindItHereSection(FacilityUIManager facilityUIManager, LocationMonitor locationMonitor, GeoLocationUtil geoLocationUtil) {
        FindInHereEntity findInHereEntity = this.finderDetailModel.getFindInHereEntity();
        return (findInHereEntity == null || findInHereEntity.getToggleOn() == null || !findInHereEntity.getToggleOn().booleanValue() || CollectionsUtils.isNullOrEmpty(buildFinderInHereList(facilityUIManager, locationMonitor, geoLocationUtil))) ? false : true;
    }

    public boolean isShowHotFoodSection() {
        return (this.finderDetailModel.getDishInfo() == null || this.finderDetailModel.getDishInfo().getToggleOn() == null || !this.finderDetailModel.getDishInfo().getToggleOn().booleanValue() || this.finderDetailModel.getDishInfo().getMenu() == null || this.finderDetailModel.getDishInfo().getMenu().size() <= 0) ? false : true;
    }

    public boolean isShowHotMerchandiseSection() {
        return (this.finderDetailModel.getMerchandiseInfo() == null || this.finderDetailModel.getMerchandiseInfo().getToggleOn() == null || !this.finderDetailModel.getMerchandiseInfo().getToggleOn().booleanValue() || this.finderDetailModel.getMerchandiseInfo().getItem() == null || this.finderDetailModel.getMerchandiseInfo().getItem().size() <= 0) ? false : true;
    }

    public boolean isShowImportantInfo() {
        boolean z;
        String alternativeId = this.finderDetailModel.getFinderItem().getAlternativeId();
        List<ImportantInfo> importantInfo = this.acpUtils.getImportantInfo();
        if (CollectionsUtils.isNullOrEmpty(importantInfo)) {
            z = false;
        } else {
            for (ImportantInfo importantInfo2 : importantInfo) {
                if (importantInfo2 != null) {
                    List<String> facilities = importantInfo2.getFacilities();
                    if (!CollectionsUtils.isNullOrEmpty(facilities) && facilities.contains(alternativeId) && importantInfo2.getVisible()) {
                        if (importantInfo2.getTitle() != null) {
                            this.finderDetailModel.setImportantInfoTitle(importantInfo2.getTitle());
                        }
                        if (importantInfo2.getText() != null) {
                            this.finderDetailModel.setImportantInfoContent(importantInfo2.getText());
                        }
                        z = true;
                    }
                }
            }
            z = false;
        }
        this.finderDetailModel.setIsShowImportantInfo(z);
        return z;
    }

    public boolean isShowNearbySection() {
        NearbyInfo nearbyInfo = this.finderDetailModel.getNearbyInfo();
        return (isMultiLocationFacility() || nearbyInfo == null || nearbyInfo.getToggleOn() == null || !nearbyInfo.getToggleOn().booleanValue() || CollectionsUtils.isNullOrEmpty(nearbyInfo.getFacilities()) || CollectionsUtils.isNullOrEmpty(FinderUtils.INSTANCE.filterNearbyFacilitiesWithRemoteConfig(this.context, nearbyInfo.getFacilities()))) ? false : true;
    }

    public boolean isShowPopularFoodSection(FacilityUIManager facilityUIManager) {
        return !CollectionsUtils.isNullOrEmpty(buildHotFoodFacilityList(facilityUIManager, getCategoryKey()));
    }

    public boolean isShowPopularSectionImportantInfo() {
        return !Strings.isNullOrEmpty(this.finderDetailModel.getFinderItem().getDescription());
    }

    public boolean isShowPromotion() {
        return (this.finderDetailModel.getPromotion() == null || this.finderDetailModel.getPromotion().getDisneyPremierAccess() == null || this.finderDetailModel.getPromotion().getDisneyPremierAccess().getToggleOn() == null || !this.finderDetailModel.getPromotion().getDisneyPremierAccess().getToggleOn().booleanValue() || !PromotionValidationUtils.isValid(this.finderDetailModel.getPromotion())) ? false : true;
    }

    public boolean isShowTimeSection(FacilityUIManager facilityUIManager) {
        List<Schedule> scheduleTypeForToday = getScheduleTypeForToday(Schedule.ScheduleType.OPERATING, Schedule.ScheduleType.PERFORMANCE_TIME, Schedule.ScheduleType.SPECIAL_TICKETING_EVENT);
        return (CollectionsUtils.isNullOrEmpty(scheduleTypeForToday) || CollectionsUtils.isNullOrEmpty(FinderAdapterUtils.buildShowTimeList(this.context, this.time, scheduleTypeForToday, facilityUIManager.findFacetsByFacilityId(getFinderItem().getAlternativeId())))) ? false : true;
    }

    public boolean isWaitTimeSection() {
        return TextUtils.isEmpty(this.facilityStatusRule.getDetailStatus(this.finderDetailModel.getFinderItem(), this.schedulesAndWaitTimesWrapper.getWaitTimesEvent(), new SchedulesEvent(this.finderDetailModel.getFinderItem().getAlternativeId(), this.finderDetailModel.getScheduleList()))) && this.facilityStatusRule.waitTimeDisplayable(getFinderItem(), this.schedulesAndWaitTimesWrapper.getWaitTimesEvent(), this.schedulesAndWaitTimesWrapper.getSchedulesEvent());
    }

    public void setFinderDetailModel(FinderDetailModel finderDetailModel) {
        this.finderDetailModel = finderDetailModel;
    }

    public boolean shouldShowAccessibilityAndInformation() {
        return (getAccessibilityCategories().isEmpty() && getFacetByCategory(FacetCategory.FacetCategoryTypes.INTERESTS).isEmpty() && this.finderDetailModel.getFacilityPolicies().isEmpty() && getPhysicalConsiderationsDescription() == -1) ? false : true;
    }

    public boolean shouldShowActivityTypeSection() {
        return !getFacetByCategory(FacetCategory.FacetCategoryTypes.ACTIVITY_TYPE).isEmpty();
    }

    public boolean shouldShowAgeSection() {
        return !getFacetByCategory(FacetCategory.FacetCategoryTypes.AGE).isEmpty();
    }

    public boolean shouldShowBusinessHoursAndPricePerSection() {
        return shouldShowScheduleSection() || !TextUtils.isEmpty(getPricePerCapita());
    }

    public boolean shouldShowCuisineSection() {
        return !getFacetByCategory(FacetCategory.FacetCategoryTypes.CUISINE).isEmpty();
    }

    public boolean shouldShowDetailsInfoSection() {
        List<Schedule> scheduleTypeForToday = getScheduleTypeForToday(Schedule.ScheduleType.OPERATING, Schedule.ScheduleType.SPECIAL_TICKETING_EVENT);
        FinderDetailModel finderDetailModel = this.finderDetailModel;
        return (scheduleTypeForToday.isEmpty() || ((finderDetailModel == null || finderDetailModel.getFinderItem() == null) ? false : this.finderDetailModel.getFinderItem().hasHideOperationHours())) ? false : true;
    }

    public boolean shouldShowDiningExpSection() {
        return !getFacetsListForGroup(FacetCategory.FacetCategoryTypes.DINING_EXP).isEmpty();
    }

    public boolean shouldShowEntertainmentDurationSection() {
        FacilityFinderItem facilityFinderItem = (FacilityFinderItem) getFinderItem();
        return (Strings.isNullOrEmpty(facilityFinderItem.getDuration()) || NO_DATE_ENTERTAINMENT_DURATION.equals(facilityFinderItem.getDuration()) || "0".equals(facilityFinderItem.getDuration())) ? false : true;
    }

    public boolean shouldShowEntertainmentTypeSection() {
        return !getFacetByCategory(FacetCategory.FacetCategoryTypes.ENTERTAINMENT_TYPE).isEmpty();
    }

    public boolean shouldShowEventsDateSection() {
        FacilityFinderItem facilityFinderItem = (FacilityFinderItem) this.finderDetailModel.getFinderItem();
        return (facilityFinderItem.getStartDate() == null || facilityFinderItem.getEndDate() == null) ? false : true;
    }

    public boolean shouldShowHeightSection() {
        return !getFacetByCategory(FacetCategory.FacetCategoryTypes.HEIGHT).isEmpty();
    }

    public boolean shouldShowMerchandiseSection() {
        return !getFacetByCategory(FacetCategory.FacetCategoryTypes.MERCHANDISE).isEmpty();
    }

    public boolean shouldShowPerformanceSection() {
        return !getScheduleTypeForToday(Schedule.ScheduleType.OPERATING, Schedule.ScheduleType.PERFORMANCE_TIME, Schedule.ScheduleType.SPECIAL_TICKETING_EVENT).isEmpty();
    }

    public boolean shouldShowScheduleSection() {
        return (getScheduleTypeForToday(Schedule.ScheduleType.OPERATING, Schedule.ScheduleType.SPECIAL_TICKETING_EVENT).isEmpty() && TextUtils.isEmpty(this.facilityStatusRule.getDetailStatus(this.finderDetailModel.getFinderItem(), this.schedulesAndWaitTimesWrapper.getWaitTimesEvent(), new SchedulesEvent(this.finderDetailModel.getFinderItem().getAlternativeId(), this.finderDetailModel.getScheduleList())))) ? false : true;
    }

    public boolean shouldShowThrillLevelSection() {
        return !getFacetByCategory(FacetCategory.FacetCategoryTypes.THRILL_LEVEL).isEmpty();
    }

    public boolean shouldShowTourPriceSection() {
        return !getFacetByCategory(FacetCategory.FacetCategoryTypes.PRICE).isEmpty();
    }

    public boolean shouldShowTourTimesSection() {
        return !getScheduleTypeForToday(Schedule.ScheduleType.OPERATING).isEmpty();
    }
}
