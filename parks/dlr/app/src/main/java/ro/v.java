package ro;

import android.content.Context;
import com.disney.wdpro.facility.model.CTAConfigurable;
import com.disney.wdpro.facility.model.DeepLinks;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.FacilityLocation;
import com.disney.wdpro.facility.model.FacilityParkLocationDisplay;
import com.disney.wdpro.facility.model.MonetizationSection;
import com.google.common.collect.v0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class v implements x {
    public static final String DEFAULT_HEX_ICON = "e302";
    private static final long serialVersionUID = 4845917894199714466L;
    private final List<FacilityFacet> facets;
    private final Facility facility;
    private final w facilityType;
    private ArrayList<String> hideCTAs;
    private Integer numberOfLandsInRelatedFacilities;
    private Integer numberOfParksInRelatedFacilities;
    private Integer relatedFacilities;
    private Long walkingDistanceInMinutes;

    public v(Facility facility, w wVar) {
        this(facility, facility.getFacets() != null ? facility.getFacets() : Collections.EMPTY_LIST, wVar, null);
    }

    @Override // ro.x
    public String E1(Context context) {
        return com.disney.wdpro.support.util.o.b(this.facility.getIcon(), DEFAULT_HEX_ICON);
    }

    @Override // ro.x
    public boolean H1(List<Facility.FacilityDataType> list) {
        w wVarV1 = v1();
        if (wVarV1 == null || list == null) {
            return false;
        }
        return list.contains(wVarV1.getDatabaseType());
    }

    @Override // ro.x
    public boolean P() {
        return this.facility.getNumberOfPOI() > 0;
    }

    @Override // ro.x
    public String S0() {
        return this.facility.getListImageUrl();
    }

    @Override // ro.x
    public String Y() {
        return this.facility.getDetailImageUrl();
    }

    public DeepLinks a() {
        return this.facility.getDeepLinks();
    }

    public String b() {
        return this.facility.getDetailHeroAnimationUrl();
    }

    @Override // ro.x
    public w.a b2() {
        if (this.facility.getSubType() == null) {
            return null;
        }
        String subType = this.facility.getSubType();
        subType.getClass();
        switch (subType) {
            case "Character Experience - Meet & Greet":
                return w.a.MEET_AND_GREET;
            case "Restroom":
                return w.a.RESTROOMS;
            case "PhotoPass":
                return w.a.PHOTO_PASS;
            default:
                return v1().getType();
        }
    }

    public String c() {
        return this.facility.getDuration();
    }

    @Override // ro.x
    public ArrayList<String> c1() {
        return this.hideCTAs;
    }

    public String d() {
        return this.facility.getEndDate();
    }

    public String e(int i) {
        FacilityParkLocationDisplay locations = this.facility.getLocations();
        if (locations == null) {
            return null;
        }
        if (i == 0) {
            return locations.getMap();
        }
        if (i == 1) {
            return locations.getList();
        }
        if (i == 2) {
            return locations.getDetailsFromMap();
        }
        if (i != 3) {
            return null;
        }
        return locations.getDetailsFromList();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            v vVar = (v) obj;
            if (com.google.common.base.o.a(this.facilityType, vVar.facilityType) && com.google.common.base.o.a(this.facility, vVar.facility)) {
                return true;
            }
        }
        return false;
    }

    public MonetizationSection f() {
        return this.facility.getMonetizationSection();
    }

    public String g() {
        return this.facility.getNdreLink();
    }

    @Override // ro.x
    public String getAncestorEntertainmentVenue() {
        return this.facility.getAncestorEntertainmentVenue();
    }

    @Override // ro.x
    public String getAncestorEntertainmentVenueId() {
        return this.facility.getAncestorEntertainmentVenueId();
    }

    @Override // ro.x
    public String getAncestorFacilityName() {
        return this.facility.getAncestorFacilityName();
    }

    @Override // ro.x
    public Facility.FacilityDataType getAncestorFacilityType() {
        return this.facility.getAncestorFacilityType();
    }

    @Override // ro.x
    public String getAncestorLand() {
        return this.facility.getAncestorLand();
    }

    @Override // ro.x
    public String getAncestorLandId() {
        return this.facility.getAncestorLandId();
    }

    @Override // ro.x
    public String getAncestorResort() {
        return this.facility.getAncestorResort();
    }

    @Override // ro.x
    public String getAncestorResortArea() {
        return this.facility.getAncestorResortArea();
    }

    @Override // ro.x
    public String getAncestorResortAreaId() {
        return this.facility.getAncestorResortAreaId();
    }

    @Override // ro.x
    public String getAncestorResortId() {
        return this.facility.getAncestorResortId();
    }

    @Override // ro.x
    public String getAncestorThemePark() {
        return this.facility.getAncestorThemePark();
    }

    @Override // ro.x
    public String getAncestorThemeParkId() {
        return this.facility.getAncestorThemeParkId();
    }

    @Override // ro.x
    public String getAncestorWaterPark() {
        return this.facility.getAncestorWaterPark();
    }

    @Override // ro.x
    public String getAncestorWaterParkId() {
        return this.facility.getAncestorWaterParkId();
    }

    @Override // ro.x
    public String getDescription() {
        return this.facility.getDescription();
    }

    @Override // ro.x
    public List<FacilityFacet> getFacets() {
        return this.facets;
    }

    @Override // ro.x
    public String getId() {
        return this.facility.getId();
    }

    @Override // ro.x
    public double getLatitude() {
        return this.facility.getLatitude();
    }

    @Override // ro.x
    public double getLongitude() {
        return this.facility.getLongitude();
    }

    @Override // ro.x
    public String getName() {
        return this.facility.getName();
    }

    @Override // ro.x
    public Facility.FacilityDataType getType() {
        return this.facility.getType();
    }

    public String h() {
        return this.facility.getPhone();
    }

    @Override // ro.x
    public boolean hasFastPass() {
        return this.facility.hasFastPass();
    }

    public int hashCode() {
        return com.google.common.base.o.b(new Object[]{this.facilityType, this.facility});
    }

    public String i() {
        return this.facility.getSponsorName();
    }

    public String j() {
        return this.facility.getStartDate();
    }

    public Facility k() {
        return this.facility;
    }

    public void l(Long l) {
        this.walkingDistanceInMinutes = l;
    }

    @Override // ro.x
    public String n1() {
        return this.facility.getAncestorFacility();
    }

    @Override // ro.x
    public CTAConfigurable t1() {
        return this.facility.getCtas();
    }

    @Override // ro.x
    public FacilityLocation u() {
        return this.facility.getBounds();
    }

    @Override // ro.x
    public w v1() {
        return this.facilityType;
    }

    public v(Facility facility, w wVar, ArrayList<String> arrayList) {
        this(facility, facility.getFacets() != null ? facility.getFacets() : Collections.EMPTY_LIST, wVar, arrayList);
    }

    public v(Facility facility, List<FacilityFacet> list, w wVar, ArrayList<String> arrayList) {
        this.facility = (Facility) com.google.common.base.s.s(facility);
        this.facilityType = (w) com.google.common.base.s.s(wVar);
        this.facets = v0.r((Collection) com.google.common.base.s.s(list));
        this.hideCTAs = new ArrayList<>(com.disney.wdpro.facilityui.util.c.formatCTAsIdentifier(arrayList));
    }

    public v(Facility facility, List<FacilityFacet> list, w wVar) {
        this.facility = (Facility) com.google.common.base.s.s(facility);
        this.facilityType = (w) com.google.common.base.s.s(wVar);
        this.facets = v0.r((Collection) com.google.common.base.s.s(list));
    }
}
