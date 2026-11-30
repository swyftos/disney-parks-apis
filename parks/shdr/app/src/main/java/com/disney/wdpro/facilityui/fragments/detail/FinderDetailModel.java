package com.disney.wdpro.facilityui.fragments.detail;

import com.disney.wdpro.facility.model.FacilityDiscount;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.FacilityPolicy;
import com.disney.wdpro.facility.model.ReserveEntriesModel;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.event.WaitTimesEvent;
import com.disney.wdpro.facilityui.fragments.detail.analytics.FinderDetailTrackingParam;
import com.disney.wdpro.facilityui.fragments.detail.constant.FacilityDisplayInType;
import com.disney.wdpro.facilityui.model.DSPBookingTimeSlotInfo;
import com.disney.wdpro.facilityui.model.DishInfo;
import com.disney.wdpro.facilityui.model.EcouponInfo;
import com.disney.wdpro.facilityui.model.FacilityType;
import com.disney.wdpro.facilityui.model.FindInHereEntity;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.model.Inventory;
import com.disney.wdpro.facilityui.model.MerchandiseInfo;
import com.disney.wdpro.facilityui.model.MultiLocationEntity;
import com.disney.wdpro.facilityui.model.NearbyInfo;
import com.disney.wdpro.facilityui.model.Promotion;
import com.disney.wdpro.facilityui.model.Property;
import com.google.common.collect.Lists;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FinderDetailModel implements Serializable {
    private String categoryKey;
    private final ArrayList<FacilityFacet> detailFacetList;
    private DishInfo dishInfo;
    private DSPBookingTimeSlotInfo dspBookingTimeSLotInfo;
    private EcouponInfo ecouponInfo;
    private final ArrayList<FacilityFacet> facetList;
    private List<String> facilityDetailsTags;
    private final ArrayList<FacilityDiscount> facilityDiscounts;
    private FacilityDisplayInType facilityDisplayInType;
    private final ArrayList<FacilityPolicy> facilityPolicies;
    private FindInHereEntity findInHereEntity;
    private FinderDetailTrackingParam finderDetailTrackingParam;
    private final FinderItem finderItem;
    private String headerText;
    private String importantInfoContent;
    private String importantInfoTitle;
    private final boolean isParkOpen;
    private final boolean isPrepaid;
    private boolean isShowDSPInfo;
    private boolean isShowImportantInfo;
    private MerchandiseInfo merchandiseInfo;
    private MultiLocationEntity multiLocationEntity;
    private NearbyInfo nearbyInfo;
    private Inventory nextAvailableInventory;
    private FinderItem poiFinderItem;
    private Promotion promotion;
    private final ArrayList<FinderItem> relatedFacilities;
    private List<ReserveEntriesModel> reserveEntries;
    private final ArrayList<Schedule> scheduleList;
    private final ArrayList<Property> themeParks;
    private WaitTimesEvent waitTimesEvent;

    public FinderDetailModel(FinderItem finderItem, List<FinderItem> list, List<Schedule> list2, boolean z, List<FacilityFacet> list3, List<FacilityFacet> list4, List<Property> list5, List<FacilityPolicy> list6, List<FacilityDiscount> list7, boolean z2) {
        this.finderItem = finderItem;
        this.isParkOpen = z2;
        this.facilityPolicies = Lists.newArrayList(list6);
        this.facilityDiscounts = Lists.newArrayList(list7);
        this.relatedFacilities = Lists.newArrayList(list);
        this.scheduleList = Lists.newArrayList(list2);
        this.isPrepaid = z;
        this.facetList = Lists.newArrayList(list3);
        this.detailFacetList = Lists.newArrayList(list4);
        this.themeParks = Lists.newArrayList(list5);
    }

    public String getCategoryKey() {
        return this.categoryKey;
    }

    public EcouponInfo getCouponInfo() {
        return this.ecouponInfo;
    }

    public DSPBookingTimeSlotInfo getDSPBookingTimeSLotInfo() {
        return this.dspBookingTimeSLotInfo;
    }

    public List<FacilityFacet> getDetailFacetList() {
        return this.detailFacetList;
    }

    public DishInfo getDishInfo() {
        return this.dishInfo;
    }

    public List<FacilityFacet> getFacetList() {
        return this.facetList;
    }

    public List<String> getFacilityDetailsTags() {
        return this.facilityDetailsTags;
    }

    public List<FacilityDiscount> getFacilityDiscounts() {
        return this.facilityDiscounts;
    }

    public FacilityDisplayInType getFacilityDisplayInType() {
        return this.facilityDisplayInType;
    }

    public List<FacilityPolicy> getFacilityPolicies() {
        return this.facilityPolicies;
    }

    public FacilityType getFacilityType() {
        return this.finderItem.getFacilityType();
    }

    public FindInHereEntity getFindInHereEntity() {
        return this.findInHereEntity;
    }

    public FinderDetailTrackingParam getFinderDetailTrackingParam() {
        return this.finderDetailTrackingParam;
    }

    public FinderItem getFinderItem() {
        return this.finderItem;
    }

    public String getHeaderText() {
        return this.headerText;
    }

    public String getImportantInfoTitle() {
        return this.importantInfoTitle;
    }

    public MerchandiseInfo getMerchandiseInfo() {
        return this.merchandiseInfo;
    }

    public MultiLocationEntity getMultiLocationEntity() {
        return this.multiLocationEntity;
    }

    public NearbyInfo getNearbyInfo() {
        return this.nearbyInfo;
    }

    public Inventory getNextAvailableInventory() {
        return this.nextAvailableInventory;
    }

    public FinderItem getPoiFinderItem() {
        return this.poiFinderItem;
    }

    public Promotion getPromotion() {
        return this.promotion;
    }

    public List<FinderItem> getRelatedFacilities() {
        return this.relatedFacilities;
    }

    public List<ReserveEntriesModel> getReserveEntries() {
        return this.reserveEntries;
    }

    public ArrayList<Schedule> getScheduleList() {
        return this.scheduleList;
    }

    public List<Property> getThemeParks() {
        return this.themeParks;
    }

    public WaitTimesEvent getWaitTimesEvent() {
        return this.waitTimesEvent;
    }

    public String getimportantInfoContent() {
        return this.importantInfoContent;
    }

    public boolean isParkOpen() {
        return this.isParkOpen;
    }

    public boolean isPrepaid() {
        return this.isPrepaid;
    }

    public boolean isShowDSPInfo() {
        return this.isShowDSPInfo;
    }

    public boolean isShowImportantInfo() {
        return this.isShowImportantInfo;
    }

    public void setCategoryKey(String str) {
        this.categoryKey = str;
    }

    public void setCouponInfo(EcouponInfo ecouponInfo) {
        this.ecouponInfo = ecouponInfo;
    }

    public void setDSPBookingTimeSLotInfo(DSPBookingTimeSlotInfo dSPBookingTimeSlotInfo) {
        this.dspBookingTimeSLotInfo = dSPBookingTimeSlotInfo;
    }

    public void setDishInfo(DishInfo dishInfo) {
        this.dishInfo = dishInfo;
    }

    public void setFacilityDetailsTags(List<String> list) {
        this.facilityDetailsTags = list;
    }

    public void setFacilityDisplayInType(FacilityDisplayInType facilityDisplayInType) {
        this.facilityDisplayInType = facilityDisplayInType;
    }

    public void setFindInHereEntity(FindInHereEntity findInHereEntity) {
        this.findInHereEntity = findInHereEntity;
    }

    public void setFinderDetailTrackingParam(FinderDetailTrackingParam finderDetailTrackingParam) {
        this.finderDetailTrackingParam = finderDetailTrackingParam;
    }

    public void setHeaderText(String str) {
        this.headerText = str;
    }

    public void setImportantInfoContent(String str) {
        this.importantInfoContent = str;
    }

    public void setImportantInfoTitle(String str) {
        this.importantInfoTitle = str;
    }

    public void setIsShowDSPInfo(boolean z) {
        this.isShowDSPInfo = z;
    }

    public void setIsShowImportantInfo(boolean z) {
        this.isShowImportantInfo = z;
    }

    public void setMerchandiseInfo(MerchandiseInfo merchandiseInfo) {
        this.merchandiseInfo = merchandiseInfo;
    }

    public void setMultiLocationEntity(MultiLocationEntity multiLocationEntity) {
        this.multiLocationEntity = multiLocationEntity;
    }

    public void setNearbyInfo(NearbyInfo nearbyInfo) {
        this.nearbyInfo = nearbyInfo;
    }

    public void setNextAvailableInventory(Inventory inventory) {
        this.nextAvailableInventory = inventory;
    }

    public void setPoiFinderItem(FinderItem finderItem) {
        this.poiFinderItem = finderItem;
    }

    public void setPromotion(Promotion promotion) {
        this.promotion = promotion;
    }

    public void setReserveEntries(List<ReserveEntriesModel> list) {
        this.reserveEntries = list;
    }

    public void setWaitTimesEvent(WaitTimesEvent waitTimesEvent) {
        this.waitTimesEvent = waitTimesEvent;
    }
}
