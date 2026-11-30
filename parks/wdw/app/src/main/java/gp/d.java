package gp;

import android.content.Context;
import com.disney.wdpro.facility.model.Appearance;
import com.disney.wdpro.facility.model.CTAConfigurable;
import com.disney.wdpro.facility.model.Character;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facilityui.util.h0;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class d implements x {
    public static final String DEFAULT_HEX_ICON = "e142";
    private static final long serialVersionUID = -8229129192351825149L;
    private List<Appearance> appearances;
    private Character character;
    private w characterFacilityType;
    private h0 propertyWrapper;

    public d(Character character, h0 h0Var, List<Appearance> list, w wVar) {
        this.character = (Character) com.google.common.base.s.s(character);
        this.appearances = list;
        this.propertyWrapper = h0Var;
        this.characterFacilityType = wVar;
    }

    public List<Appearance> a() {
        return this.appearances;
    }

    public String b() {
        List<Appearance> list = this.appearances;
        return (list == null || list.isEmpty()) ? "" : this.appearances.get(0).getLocationName();
    }

    public String c() {
        List<Appearance> list = this.appearances;
        return (list == null || list.isEmpty()) ? "" : this.appearances.get(0).getLocationId();
    }

    @Override // gp.x
    public String getAncestorEntertainmentVenue() {
        return getAncestorResort();
    }

    @Override // gp.x
    public String getAncestorEntertainmentVenueId() {
        return "";
    }

    @Override // gp.x
    public String getAncestorFacilityId() {
        return null;
    }

    @Override // gp.x
    public String getAncestorFacilityName() {
        return null;
    }

    @Override // gp.x
    public String getAncestorLand() {
        List<Appearance> list = this.appearances;
        return (list == null || list.size() <= 0) ? "" : this.appearances.get(0).getAncestorLandName();
    }

    @Override // gp.x
    public String getAncestorLandId() {
        List<Appearance> list = this.appearances;
        return (list == null || list.size() <= 0) ? "" : this.appearances.get(0).getAncestorLandId();
    }

    @Override // gp.x
    public String getAncestorResort() {
        List<Appearance> list = this.appearances;
        return (list == null || list.size() <= 0) ? "" : this.appearances.get(0).getLocationName();
    }

    @Override // gp.x
    public String getAncestorResortArea() {
        return "";
    }

    @Override // gp.x
    public String getAncestorResortAreaId() {
        return "";
    }

    @Override // gp.x
    public String getAncestorResortId() {
        return "";
    }

    @Override // gp.x
    public String getAncestorThemePark() {
        h0 h0Var = this.propertyWrapper;
        return h0Var == null ? "" : h0Var.getName();
    }

    @Override // gp.x
    public String getAncestorThemeParkId() {
        return this.propertyWrapper.a();
    }

    @Override // gp.x
    public String getAncestorWaterPark() {
        return "";
    }

    @Override // gp.x
    public String getAncestorWaterParkId() {
        return "";
    }

    @Override // gp.x
    public CTAConfigurable getCTA() {
        return null;
    }

    @Override // gp.x
    public String getDescription() {
        return this.character.getDescription();
    }

    @Override // gp.x
    public List<FacilityFacet> getFacets() {
        return Collections.EMPTY_LIST;
    }

    @Override // gp.x
    /* JADX INFO: renamed from: getFacilityType */
    public w getBuildingFacilityType() {
        return this.characterFacilityType;
    }

    @Override // gp.x
    public String getFinderIcon(Context context) {
        return com.disney.wdpro.support.util.p.b(this.character.getIcon(), DEFAULT_HEX_ICON);
    }

    @Override // gp.x
    public String getId() {
        return this.character.getCharacterId();
    }

    @Override // gp.x
    public String getLargeImageUrl() {
        return this.character.getBannerUrl();
    }

    @Override // gp.x
    public double getLatitude() {
        List<Appearance> list = this.appearances;
        if (list == null || list.size() <= 0) {
            return Double.MIN_VALUE;
        }
        return this.appearances.get(0).getLatitude();
    }

    @Override // gp.x
    public double getLongitude() {
        List<Appearance> list = this.appearances;
        if (list == null || list.size() <= 0) {
            return Double.MIN_VALUE;
        }
        return this.appearances.get(0).getLongitude();
    }

    @Override // gp.x
    public String getName() {
        return this.character.getName();
    }

    @Override // gp.x
    public String getSmallImageUrl() {
        return this.character.getThumbnailUrl();
    }

    @Override // gp.x
    public Facility.FacilityDataType getType() {
        return this.characterFacilityType.getDatabaseType();
    }

    @Override // gp.x
    public boolean hasFastPass() {
        return false;
    }

    @Override // gp.x
    public boolean hasPOIs() {
        return false;
    }
}
