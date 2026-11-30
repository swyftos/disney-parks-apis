package au;

import android.content.Context;
import com.disney.wdpro.facility.model.CTAConfigurable;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.FacilityLocation;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public interface x extends Serializable {
    CTAConfigurable E1();

    w F1();

    String M1(Context context);

    default boolean N1(List<Facility.FacilityDataType> list) {
        return false;
    }

    default FacilityLocation O() {
        return null;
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

    String i1();

    default w.a l2() {
        return null;
    }

    boolean m0();

    default ArrayList<String> p1() {
        return null;
    }

    default String q0() {
        return getType() == Facility.FacilityDataType.POINT_OF_INTEREST ? x1() : getId();
    }

    String w0();

    String x1();

    default Facility.FacilityDataType y0() {
        return (!Facility.FacilityDataType.POINT_OF_INTEREST.equals(getType()) || getAncestorFacilityType() == null) ? getType() : getAncestorFacilityType();
    }
}
