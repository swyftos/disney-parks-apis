package gp;

import android.content.Context;
import com.disney.wdpro.facility.model.CTAConfigurable;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.FacilityLocation;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface x extends Serializable {
    default FacilityLocation facilityBounds() {
        return null;
    }

    String getAncestorEntertainmentVenue();

    String getAncestorEntertainmentVenueId();

    String getAncestorFacilityId();

    String getAncestorFacilityName();

    default Facility.FacilityDataType getAncestorFacilityType() {
        return null;
    }

    String getAncestorLand();

    default String getAncestorLandId() {
        return null;
    }

    String getAncestorResort();

    String getAncestorResortArea();

    String getAncestorResortAreaId();

    String getAncestorResortId();

    String getAncestorThemePark();

    String getAncestorThemeParkId();

    String getAncestorWaterPark();

    String getAncestorWaterParkId();

    default Facility.FacilityDataType getBaseFacilityDataType() {
        return (!Facility.FacilityDataType.POINT_OF_INTEREST.equals(getType()) || getAncestorFacilityType() == null) ? getType() : getAncestorFacilityType();
    }

    default String getBaseFacilityId() {
        return getType() == Facility.FacilityDataType.POINT_OF_INTEREST ? getAncestorFacilityId() : getId();
    }

    CTAConfigurable getCTA();

    String getDescription();

    List<FacilityFacet> getFacets();

    w getFacilityType();

    String getFinderIcon(Context context);

    String getId();

    String getLargeImageUrl();

    double getLatitude();

    double getLongitude();

    String getName();

    String getSmallImageUrl();

    default w.a getSubType() {
        return null;
    }

    Facility.FacilityDataType getType();

    default boolean hasCoordinates() {
        return (getLatitude() == 0.0d || getLongitude() == 0.0d) ? false : true;
    }

    boolean hasFastPass();

    boolean hasPOIs();

    default ArrayList<String> hideCTAs() {
        return null;
    }

    default boolean isFacilityTypeContains(List<Facility.FacilityDataType> list) {
        return false;
    }
}
