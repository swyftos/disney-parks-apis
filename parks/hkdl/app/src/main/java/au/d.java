package au;

import android.content.Context;
import com.disney.wdpro.facility.model.Appearance;
import com.disney.wdpro.facility.model.CTAConfigurable;
import com.disney.wdpro.facility.model.Character;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import gu.g0;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class d implements x {
    private static final long serialVersionUID = -8229129192351825149L;
    private List<Appearance> appearances;
    private Character character;
    private w characterFacilityType;
    private g0 propertyWrapper;

    public d(Character character, g0 g0Var, List<Appearance> list, w wVar) {
        this.character = (Character) com.google.common.base.p.s(character);
        this.appearances = list;
        this.propertyWrapper = g0Var;
        this.characterFacilityType = wVar;
    }

    @Override // au.x
    public CTAConfigurable E1() {
        return null;
    }

    @Override // au.x
    public w F1() {
        return this.characterFacilityType;
    }

    @Override // au.x
    public String M1(Context context) {
        return v80.m.b(this.character.getIcon(), "e142");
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

    @Override // au.x
    public String getAncestorEntertainmentVenue() {
        return getAncestorResort();
    }

    @Override // au.x
    public String getAncestorEntertainmentVenueId() {
        return "";
    }

    @Override // au.x
    public String getAncestorFacilityName() {
        return null;
    }

    @Override // au.x
    public String getAncestorLand() {
        List<Appearance> list = this.appearances;
        return (list == null || list.size() <= 0) ? "" : this.appearances.get(0).getAncestorLandName();
    }

    @Override // au.x
    public String getAncestorLandId() {
        List<Appearance> list = this.appearances;
        return (list == null || list.size() <= 0) ? "" : this.appearances.get(0).getAncestorLandId();
    }

    @Override // au.x
    public String getAncestorResort() {
        List<Appearance> list = this.appearances;
        return (list == null || list.size() <= 0) ? "" : this.appearances.get(0).getLocationName();
    }

    @Override // au.x
    public String getAncestorResortAreaId() {
        return "";
    }

    @Override // au.x
    public String getAncestorResortId() {
        return "";
    }

    @Override // au.x
    public String getAncestorThemePark() {
        g0 g0Var = this.propertyWrapper;
        return g0Var == null ? "" : g0Var.getName();
    }

    @Override // au.x
    public String getAncestorThemeParkId() {
        return this.propertyWrapper.a();
    }

    @Override // au.x
    public String getAncestorWaterPark() {
        return "";
    }

    @Override // au.x
    public String getAncestorWaterParkId() {
        return "";
    }

    @Override // au.x
    public String getDescription() {
        return this.character.getDescription();
    }

    @Override // au.x
    public List<FacilityFacet> getFacets() {
        return Collections.EMPTY_LIST;
    }

    @Override // au.x
    public String getId() {
        return this.character.getCharacterId();
    }

    @Override // au.x
    public double getLatitude() {
        List<Appearance> list = this.appearances;
        if (list == null || list.size() <= 0) {
            return Double.MIN_VALUE;
        }
        return this.appearances.get(0).getLatitude();
    }

    @Override // au.x
    public double getLongitude() {
        List<Appearance> list = this.appearances;
        if (list == null || list.size() <= 0) {
            return Double.MIN_VALUE;
        }
        return this.appearances.get(0).getLongitude();
    }

    @Override // au.x
    public String getName() {
        return this.character.getName();
    }

    @Override // au.x
    public Facility.FacilityDataType getType() {
        return this.characterFacilityType.getDatabaseType();
    }

    @Override // au.x
    public boolean hasFastPass() {
        return false;
    }

    @Override // au.x
    public String i1() {
        return this.character.getThumbnailUrl();
    }

    @Override // au.x
    public boolean m0() {
        return false;
    }

    @Override // au.x
    public String w0() {
        return this.character.getBannerUrl();
    }

    @Override // au.x
    public String x1() {
        return null;
    }
}
