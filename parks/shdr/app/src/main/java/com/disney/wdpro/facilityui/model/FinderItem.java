package com.disney.wdpro.facilityui.model;

import com.disney.wdpro.facility.model.Facility;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface FinderItem extends LoadingListener, Serializable {
    String getAlternativeId();

    String getAncestorDestination();

    String getAncestorDestinationId();

    String getAncestorEntertainmentVenue();

    String getAncestorEntertainmentVenueId();

    String getAncestorFacilityId();

    String getAncestorFacilityName();

    String getAncestorLand();

    String getAncestorLandId();

    String getAncestorResort();

    String getAncestorResortArea();

    String getAncestorResortAreaId();

    String getAncestorResortId();

    String getAncestorThemePark();

    String getAncestorThemeParkId();

    String getAncestorWaterPark();

    String getAncestorWaterParkId();

    String getDescription();

    String getDisplayIn();

    String getDistance();

    Facility getFacility();

    String getFacilityCloseAction();

    FacilityType getFacilityType();

    String getFeaturedDishesUrl();

    String getId();

    String getLargeImageUrl();

    double getLatitude();

    Double getLineDistance();

    double getLongitude();

    String getMapDisableIcon();

    String getMapIcon();

    String getMultiLocationLabel();

    String getName();

    String getPoiImageUrl();

    String getPoiSquareImageUrl();

    List<Facility> getRelatedFacilities();

    String getSmallImageUrl();

    String getSubType();

    String getTopBanners();

    Facility.FacilityDataType getType();

    int getWaitTimeOrder();

    boolean hasFastPass();

    boolean hasFastPassPlus();

    boolean hasHideOperationHours();

    boolean hasMultilocation();

    void setDistance(Double d);
}
