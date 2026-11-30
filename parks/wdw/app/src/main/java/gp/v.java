package gp;

import android.content.Context;
import com.disney.wdpro.facility.model.CTAConfigurable;
import com.disney.wdpro.facility.model.DeepLinks;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.FacilityLocation;
import com.disney.wdpro.facility.model.FacilityParkLocationDisplay;
import com.disney.wdpro.facility.model.MonetizationSection;
import com.google.common.collect.y0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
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
            if (com.google.common.base.o.a(this.facilityType, vVar.facilityType) && com.google.common.base.o.a(this.facility, vVar.facility)) {
                return true;
            }
        }
        return false;
    }

    public MonetizationSection f() {
        return this.facility.getMonetizationSection();
    }

    @Override // gp.x
    public FacilityLocation facilityBounds() {
        return this.facility.getBounds();
    }

    public String g() {
        return this.facility.getNdreLink();
    }

    @Override // gp.x
    public String getAncestorEntertainmentVenue() {
        return this.facility.getAncestorEntertainmentVenue();
    }

    @Override // gp.x
    public String getAncestorEntertainmentVenueId() {
        return this.facility.getAncestorEntertainmentVenueId();
    }

    @Override // gp.x
    public String getAncestorFacilityId() {
        return this.facility.getAncestorFacility();
    }

    @Override // gp.x
    public String getAncestorFacilityName() {
        return this.facility.getAncestorFacilityName();
    }

    @Override // gp.x
    public Facility.FacilityDataType getAncestorFacilityType() {
        return this.facility.getAncestorFacilityType();
    }

    @Override // gp.x
    public String getAncestorLand() {
        return this.facility.getAncestorLand();
    }

    @Override // gp.x
    public String getAncestorLandId() {
        return this.facility.getAncestorLandId();
    }

    @Override // gp.x
    public String getAncestorResort() {
        return this.facility.getAncestorResort();
    }

    @Override // gp.x
    public String getAncestorResortArea() {
        return this.facility.getAncestorResortArea();
    }

    @Override // gp.x
    public String getAncestorResortAreaId() {
        return this.facility.getAncestorResortAreaId();
    }

    @Override // gp.x
    public String getAncestorResortId() {
        return this.facility.getAncestorResortId();
    }

    @Override // gp.x
    public String getAncestorThemePark() {
        return this.facility.getAncestorThemePark();
    }

    @Override // gp.x
    public String getAncestorThemeParkId() {
        return this.facility.getAncestorThemeParkId();
    }

    @Override // gp.x
    public String getAncestorWaterPark() {
        return this.facility.getAncestorWaterPark();
    }

    @Override // gp.x
    public String getAncestorWaterParkId() {
        return this.facility.getAncestorWaterParkId();
    }

    @Override // gp.x
    public CTAConfigurable getCTA() {
        return this.facility.getCtas();
    }

    @Override // gp.x
    public String getDescription() {
        return this.facility.getDescription();
    }

    @Override // gp.x
    public List<FacilityFacet> getFacets() {
        return this.facets;
    }

    @Override // gp.x
    /* JADX INFO: renamed from: getFacilityType */
    public w getBuildingFacilityType() {
        return this.facilityType;
    }

    @Override // gp.x
    public String getFinderIcon(Context context) {
        return com.disney.wdpro.support.util.p.b(this.facility.getIcon(), DEFAULT_HEX_ICON);
    }

    @Override // gp.x
    public String getId() {
        return this.facility.getId();
    }

    @Override // gp.x
    public String getLargeImageUrl() {
        return this.facility.getDetailImageUrl();
    }

    @Override // gp.x
    public double getLatitude() {
        return this.facility.getLatitude();
    }

    @Override // gp.x
    public double getLongitude() {
        return this.facility.getLongitude();
    }

    @Override // gp.x
    public String getName() {
        return this.facility.getName();
    }

    @Override // gp.x
    public String getSmallImageUrl() {
        return this.facility.getListImageUrl();
    }

    @Override // gp.x
    public w.a getSubType() {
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
                return getBuildingFacilityType().getType();
        }
    }

    @Override // gp.x
    public Facility.FacilityDataType getType() {
        return this.facility.getType();
    }

    public String h() {
        return this.facility.getPhone();
    }

    @Override // gp.x
    public boolean hasFastPass() {
        return this.facility.hasFastPass();
    }

    @Override // gp.x
    public boolean hasPOIs() {
        return this.facility.getNumberOfPOI() > 0;
    }

    public int hashCode() {
        return com.google.common.base.o.b(new Object[]{this.facilityType, this.facility});
    }

    @Override // gp.x
    public ArrayList<String> hideCTAs() {
        return this.hideCTAs;
    }

    public String i() {
        return this.facility.getSponsorName();
    }

    @Override // gp.x
    public boolean isFacilityTypeContains(List<Facility.FacilityDataType> list) {
        w facilityType = getBuildingFacilityType();
        if (facilityType == null || list == null) {
            return false;
        }
        return list.contains(facilityType.getDatabaseType());
    }

    public String j() {
        return this.facility.getStartDate();
    }

    public Facility k() {
        return this.facility;
    }

    public Long l() {
        return this.walkingDistanceInMinutes;
    }

    public void m(Long l) {
        this.walkingDistanceInMinutes = l;
    }

    public v(Facility facility, w wVar, ArrayList<String> arrayList) {
        this(facility, facility.getFacets() != null ? facility.getFacets() : Collections.EMPTY_LIST, wVar, arrayList);
    }

    public v(Facility facility, List<FacilityFacet> list, w wVar, ArrayList<String> arrayList) {
        this.facility = (Facility) com.google.common.base.s.s(facility);
        this.facilityType = (w) com.google.common.base.s.s(wVar);
        this.facets = y0.s((Collection) com.google.common.base.s.s(list));
        this.hideCTAs = new ArrayList<>(com.disney.wdpro.facilityui.util.c.formatCTAsIdentifier(arrayList));
    }

    public v(Facility facility, List<FacilityFacet> list, w wVar) {
        this.facility = (Facility) com.google.common.base.s.s(facility);
        this.facilityType = (w) com.google.common.base.s.s(wVar);
        this.facets = y0.s((Collection) com.google.common.base.s.s(list));
    }
}
