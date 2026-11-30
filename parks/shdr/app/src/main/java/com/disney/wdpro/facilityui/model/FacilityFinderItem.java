package com.disney.wdpro.facilityui.model;

import android.text.TextUtils;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.RelatedMediasInfo;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.facilityui.util.DistancesUtils;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FacilityFinderItem implements FinderItem {
    private static final String ID_SEPARTOR = ":";
    private static final int POI_ID_WITH_ANCESTOR_LENGTH = 2;
    private static final long serialVersionUID = 4845917894199714466L;
    private Facility facility;
    private final FacilityType facilityType;
    private boolean isLoading;
    private List<Facility> relatedFacilities;
    private List<RelatedMediasInfo> relatedMediasInfo;
    private SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper;

    public FacilityFinderItem(Facility facility, FacilityType facilityType) {
        this.facility = (Facility) Preconditions.checkNotNull(facility);
        this.facilityType = (FacilityType) Preconditions.checkNotNull(facilityType);
    }

    public FacilityFinderItem(Facility facility, FacilityType facilityType, SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper) {
        this.facility = (Facility) Preconditions.checkNotNull(facility);
        this.facilityType = (FacilityType) Preconditions.checkNotNull(facilityType);
        this.schedulesAndWaitTimesWrapper = (SchedulesAndWaitTimesWrapper) Preconditions.checkNotNull(schedulesAndWaitTimesWrapper);
    }

    public FacilityFinderItem(Facility facility, FacilityType facilityType, SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper, List<Facility> list) {
        this.facility = (Facility) Preconditions.checkNotNull(facility);
        this.facilityType = (FacilityType) Preconditions.checkNotNull(facilityType);
        this.schedulesAndWaitTimesWrapper = (SchedulesAndWaitTimesWrapper) Preconditions.checkNotNull(schedulesAndWaitTimesWrapper);
        this.relatedFacilities = list;
    }

    public FacilityFinderItem(Facility facility, FacilityType facilityType, List<RelatedMediasInfo> list) {
        this.facility = (Facility) Preconditions.checkNotNull(facility);
        this.facilityType = (FacilityType) Preconditions.checkNotNull(facilityType);
        this.relatedMediasInfo = (List) Preconditions.checkNotNull(list);
    }

    public FacilityFinderItem(Facility facility, FacilityType facilityType, List<Facility> list, Boolean bool) {
        if (bool.booleanValue()) {
            this.facility = null;
            this.facilityType = null;
        } else {
            this.facility = (Facility) Preconditions.checkNotNull(facility);
            this.facilityType = (FacilityType) Preconditions.checkNotNull(facilityType);
            this.relatedFacilities = list;
        }
    }

    public FacilityFinderItem(Facility facility, List<Facility> list, FacilityType facilityType) {
        this.facility = (Facility) Preconditions.checkNotNull(facility);
        this.relatedFacilities = list;
        this.facilityType = (FacilityType) Preconditions.checkNotNull(facilityType);
    }

    private String getChildId() {
        String[] strArrSplit = getId().split(ID_SEPARTOR);
        return (strArrSplit == null || strArrSplit.length != 2) ? getId() : strArrSplit[0];
    }

    private List<RelatedMediasInfo> getRelatedMediasInfo() {
        return this.relatedMediasInfo;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            FacilityFinderItem facilityFinderItem = (FacilityFinderItem) obj;
            if (Objects.equal(this.facilityType, facilityFinderItem.facilityType) && Objects.equal(this.facility, facilityFinderItem.facility)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public String getAlternativeId() {
        return (Facility.FacilityDataType.POINT_OF_INTEREST == this.facility.getType() && this.facilityType.isGuestService()) ? getChildId() : getId();
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public String getAncestorDestination() {
        return this.facility.getAncestorDestination();
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public String getAncestorDestinationId() {
        return this.facility.getAncestorDestinationId();
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public String getAncestorEntertainmentVenue() {
        return this.facility.getAncestorEntertainmentVenue();
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public String getAncestorEntertainmentVenueId() {
        return this.facility.getAncestorEntertainmentVenueId();
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public String getAncestorFacilityId() {
        return this.facility.getAncestorFacility();
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public String getAncestorFacilityName() {
        return this.facility.getAncestorFacilityName();
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public String getAncestorLand() {
        return this.facility.getAncestorLand();
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public String getAncestorLandId() {
        return this.facility.getAncestorLandId();
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public String getAncestorResort() {
        return this.facility.getAncestorResort();
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public String getAncestorResortArea() {
        return this.facility.getAncestorResortArea();
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public String getAncestorResortAreaId() {
        return this.facility.getAncestorResortAreaId();
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public String getAncestorResortId() {
        return this.facility.getAncestorResortId();
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public String getAncestorThemePark() {
        return this.facility.getAncestorThemePark();
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public String getAncestorThemeParkId() {
        return this.facility.getAncestorThemeParkId();
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public String getAncestorWaterPark() {
        return this.facility.getAncestorWaterPark();
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public String getAncestorWaterParkId() {
        return this.facility.getAncestorWaterParkId();
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public String getDescription() {
        return this.facility.getDescription();
    }

    public String getDigitalRedemptionImageUrl() {
        return this.facility.getDigitalRedemptionImageUrl();
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public String getDisplayIn() {
        return this.facility.getDisplayIn();
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public String getDistance() {
        return this.facility.getDistance() == null ? "2147483647" : this.facility.getDistance();
    }

    public String getDuration() {
        return this.facility.getDuration();
    }

    public String getEndDate() {
        return this.facility.getEndDate();
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public Facility getFacility() {
        return this.facility;
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public String getFacilityCloseAction() {
        return this.facility.getFacilityCloseAction();
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public FacilityType getFacilityType() {
        return this.facilityType;
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public String getFeaturedDishesUrl() {
        return this.facility.getFeaturedDishesUrl();
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public String getId() {
        return this.facility.getId();
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public String getLargeImageUrl() {
        return this.facility.getDetailImageUrl();
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public double getLatitude() {
        return this.facility.getLatitude();
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public Double getLineDistance() {
        if (!TextUtils.isEmpty(this.facility.getDistance())) {
            return Double.valueOf(this.facility.getDistance());
        }
        if (this.facility.getLatitude() == TangramUtils.DEFAULT_ZERO_MARGIN || this.facility.getLongitude() == TangramUtils.DEFAULT_ZERO_MARGIN) {
            return Double.valueOf(Double.MAX_VALUE);
        }
        List<Facility> list = this.relatedFacilities;
        if (list == null || list.isEmpty()) {
            DistancesUtils distancesUtils = DistancesUtils.INSTANCE;
            return Double.valueOf(distancesUtils.DistanceOfTwoPoints(distancesUtils.getUSER_LAT(), distancesUtils.getUSER_LNG(), this.facility.getLatitude(), this.facility.getLongitude()));
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.relatedFacilities.size(); i++) {
            DistancesUtils distancesUtils2 = DistancesUtils.INSTANCE;
            arrayList.add(Double.valueOf(distancesUtils2.DistanceOfTwoPoints(distancesUtils2.getUSER_LAT(), distancesUtils2.getUSER_LNG(), this.relatedFacilities.get(i).getLatitude(), this.relatedFacilities.get(i).getLongitude())));
        }
        return (Double) Collections.min(arrayList);
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public double getLongitude() {
        return this.facility.getLongitude();
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public String getMapDisableIcon() {
        return this.facility.getDisableMapIcon();
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public String getMapIcon() {
        return this.facility.getMapIcon();
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public String getMultiLocationLabel() {
        return this.facility.getMultiLocationLabel();
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public String getName() {
        return this.facility.getName();
    }

    public String getPhoneNumber() {
        return this.facility.getPhone();
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public String getPoiImageUrl() {
        return this.facility.getPoiImageUrl();
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public String getPoiSquareImageUrl() {
        return this.facility.getPoiSquareImageUrl();
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public List<Facility> getRelatedFacilities() {
        return this.relatedFacilities;
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public String getSmallImageUrl() {
        return this.facility.getListImageUrl();
    }

    public String getSponsor() {
        return this.facility.getSponsorName();
    }

    public String getStartDate() {
        return this.facility.getStartDate();
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public String getSubType() {
        return this.facility.getSubType();
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public String getTopBanners() {
        return null;
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public Facility.FacilityDataType getType() {
        return this.facility.getType();
    }

    public Facility getUnwrappedFacility() {
        return this.facility;
    }

    public String getUrl() {
        return this.facility.getUrl();
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public int getWaitTimeOrder() {
        SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper = this.schedulesAndWaitTimesWrapper;
        if (schedulesAndWaitTimesWrapper == null) {
            return 0;
        }
        WaitTimeInfo waitTimeForFacility = schedulesAndWaitTimesWrapper.getWaitTimesEvent().getWaitTimeForFacility(this.facility.getId());
        if (waitTimeForFacility == null || waitTimeForFacility.getWaitTime() == null || !waitTimeForFacility.isOperating() || !waitTimeForFacility.getWaitTime().isPresent() || waitTimeForFacility.getWaitTime().get().intValue() < 0) {
            return 1000;
        }
        return waitTimeForFacility.getWaitTime().get().intValue();
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public boolean hasFastPass() {
        return this.facility.hasFastPass();
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public boolean hasFastPassPlus() {
        return this.facility.hasFastPassPlus();
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public boolean hasHideOperationHours() {
        return this.facility.hasHideOperationHours();
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public boolean hasMultilocation() {
        return this.facility.hasMultiLocation();
    }

    public int hashCode() {
        return Objects.hashCode(this.facilityType, this.facility);
    }

    @Override // com.disney.wdpro.facilityui.model.LoadingListener
    public boolean isLoading() {
        return this.isLoading;
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItem
    public void setDistance(Double d) {
        this.facility.setDistance(d.toString());
    }

    @Override // com.disney.wdpro.facilityui.model.LoadingListener
    public void setLoading(boolean z) {
        this.isLoading = z;
    }
}
