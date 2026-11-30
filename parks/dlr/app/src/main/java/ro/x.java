package ro;

import android.content.Context;
import com.disney.wdpro.facility.model.CTAConfigurable;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.FacilityLocation;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public interface x extends Serializable {
    String E1(Context context);

    default boolean H1(List<Facility.FacilityDataType> list) {
        return false;
    }

    boolean P();

    default String Q() {
        return getType() == Facility.FacilityDataType.POINT_OF_INTEREST ? n1() : getId();
    }

    String S0();

    String Y();

    default w.a b2() {
        return null;
    }

    default ArrayList<String> c1() {
        return null;
    }

    default Facility.FacilityDataType d0() {
        return (!Facility.FacilityDataType.POINT_OF_INTEREST.equals(getType()) || getAncestorFacilityType() == null) ? getType() : getAncestorFacilityType();
    }

    String getAncestorEntertainmentVenue();

    String getAncestorEntertainmentVenueId();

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

    String getDescription();

    List<FacilityFacet> getFacets();

    String getId();

    double getLatitude();

    double getLongitude();

    String getName();

    Facility.FacilityDataType getType();

    default boolean hasCoordinates() {
        return (getLatitude() == 0.0d || getLongitude() == 0.0d) ? false : true;
    }

    boolean hasFastPass();

    String n1();

    CTAConfigurable t1();

    default FacilityLocation u() {
        return null;
    }

    w v1();
}
