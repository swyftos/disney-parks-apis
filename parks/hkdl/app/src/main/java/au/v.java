package au;

import android.content.Context;
import com.disney.wdpro.facility.model.CTAConfigurable;
import com.disney.wdpro.facility.model.DeepLinks;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.FacilityLocation;
import com.disney.wdpro.facility.model.FacilityParkLocationDisplay;
import com.disney.wdpro.facility.model.MonetizationSection;
import com.google.common.collect.j0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class v implements x {
    private static final long serialVersionUID = 4845917894199714466L;
    private final List<FacilityFacet> facets;
    private final Facility facility;
    private final w facilityType;
    private ArrayList<String> hideCTAs;
    private Long walkingDistanceInMinutes;

    public v(Facility facility, w wVar) {
        this(facility, facility.getFacets() != null ? facility.getFacets() : Collections.EMPTY_LIST, wVar, null);
    }

    @Override // au.x
    public CTAConfigurable E1() {
        return this.facility.getCtas();
    }

    @Override // au.x
    public w F1() {
        return this.facilityType;
    }

    @Override // au.x
    public String M1(Context context) {
        return v80.m.b(this.facility.getIcon(), "e302");
    }

    @Override // au.x
    public boolean N1(List<Facility.FacilityDataType> list) {
        w wVarF1 = F1();
        if (wVarF1 == null || list == null) {
            return false;
        }
        return list.contains(wVarF1.getDatabaseType());
    }

    @Override // au.x
    public FacilityLocation O() {
        return this.facility.getBounds();
    }

    public DeepLinks a() {
        return this.facility.getDeepLinks();
    }

    public String b() {
        return this.facility.getDetailHeroAnimationUrl();
    }

    public String c() {
        return this.facility.getDuration();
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
            if (com.google.common.base.l.a(this.facilityType, vVar.facilityType) && com.google.common.base.l.a(this.facility, vVar.facility)) {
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

    @Override // au.x
    public String getAncestorEntertainmentVenue() {
        return this.facility.getAncestorEntertainmentVenue();
    }

    @Override // au.x
    public String getAncestorEntertainmentVenueId() {
        return this.facility.getAncestorEntertainmentVenueId();
    }

    @Override // au.x
    public String getAncestorFacilityName() {
        return this.facility.getAncestorFacilityName();
    }

    @Override // au.x
    public Facility.FacilityDataType getAncestorFacilityType() {
        return this.facility.getAncestorFacilityType();
    }

    @Override // au.x
    public String getAncestorLand() {
        return this.facility.getAncestorLand();
    }

    @Override // au.x
    public String getAncestorLandId() {
        return this.facility.getAncestorLandId();
    }

    @Override // au.x
    public String getAncestorResort() {
        return this.facility.getAncestorResort();
    }

    @Override // au.x
    public String getAncestorResortAreaId() {
        return this.facility.getAncestorResortAreaId();
    }

    @Override // au.x
    public String getAncestorResortId() {
        return this.facility.getAncestorResortId();
    }

    @Override // au.x
    public String getAncestorThemePark() {
        return this.facility.getAncestorThemePark();
    }

    @Override // au.x
    public String getAncestorThemeParkId() {
        return this.facility.getAncestorThemeParkId();
    }

    @Override // au.x
    public String getAncestorWaterPark() {
        return this.facility.getAncestorWaterPark();
    }

    @Override // au.x
    public String getAncestorWaterParkId() {
        return this.facility.getAncestorWaterParkId();
    }

    @Override // au.x
    public String getDescription() {
        return this.facility.getDescription();
    }

    @Override // au.x
    public List<FacilityFacet> getFacets() {
        return this.facets;
    }

    @Override // au.x
    public String getId() {
        return this.facility.getId();
    }

    @Override // au.x
    public double getLatitude() {
        return this.facility.getLatitude();
    }

    @Override // au.x
    public double getLongitude() {
        return this.facility.getLongitude();
    }

    @Override // au.x
    public String getName() {
        return this.facility.getName();
    }

    @Override // au.x
    public Facility.FacilityDataType getType() {
        return this.facility.getType();
    }

    public String h() {
        return this.facility.getSponsorName();
    }

    @Override // au.x
    public boolean hasFastPass() {
        return this.facility.hasFastPass();
    }

    public int hashCode() {
        return com.google.common.base.l.b(new Object[]{this.facilityType, this.facility});
    }

    public String i() {
        return this.facility.getStartDate();
    }

    @Override // au.x
    public String i1() {
        return this.facility.getListImageUrl();
    }

    public Facility j() {
        return this.facility;
    }

    public void k(Long l) {
        this.walkingDistanceInMinutes = l;
    }

    @Override // au.x
    public w.a l2() {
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
                return F1().getType();
        }
    }

    @Override // au.x
    public boolean m0() {
        return this.facility.getNumberOfPOI() > 0;
    }

    @Override // au.x
    public ArrayList<String> p1() {
        return this.hideCTAs;
    }

    @Override // au.x
    public String w0() {
        return this.facility.getDetailImageUrl();
    }

    @Override // au.x
    public String x1() {
        return this.facility.getAncestorFacility();
    }

    public v(Facility facility, w wVar, ArrayList<String> arrayList) {
        this(facility, facility.getFacets() != null ? facility.getFacets() : Collections.EMPTY_LIST, wVar, arrayList);
    }

    public v(Facility facility, List<FacilityFacet> list, w wVar, ArrayList<String> arrayList) {
        this.facility = (Facility) com.google.common.base.p.s(facility);
        this.facilityType = (w) com.google.common.base.p.s(wVar);
        this.facets = j0.q((Collection) com.google.common.base.p.s(list));
        this.hideCTAs = new ArrayList<>(gu.c.formatCTAsIdentifier(arrayList));
    }

    public v(Facility facility, List<FacilityFacet> list, w wVar) {
        this.facility = (Facility) com.google.common.base.p.s(facility);
        this.facilityType = (w) com.google.common.base.p.s(wVar);
        this.facets = j0.q((Collection) com.google.common.base.p.s(list));
    }
}
