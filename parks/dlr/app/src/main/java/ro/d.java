package ro;

import android.content.Context;
import com.disney.wdpro.facility.model.Appearance;
import com.disney.wdpro.facility.model.CTAConfigurable;
import com.disney.wdpro.facility.model.Character;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facilityui.util.e0;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class d implements x {
    public static final String DEFAULT_HEX_ICON = "e142";
    private static final long serialVersionUID = -8229129192351825149L;
    private List<Appearance> appearances;
    private Character character;
    private w characterFacilityType;
    private e0 propertyWrapper;

    public d(Character character, e0 e0Var, List<Appearance> list, w wVar) {
        this.character = (Character) com.google.common.base.s.s(character);
        this.appearances = list;
        this.propertyWrapper = e0Var;
        this.characterFacilityType = wVar;
    }

    @Override // ro.x
    public String E1(Context context) {
        return com.disney.wdpro.support.util.o.b(this.character.getIcon(), DEFAULT_HEX_ICON);
    }

    @Override // ro.x
    public boolean P() {
        return false;
    }

    @Override // ro.x
    public String S0() {
        return this.character.getThumbnailUrl();
    }

    @Override // ro.x
    public String Y() {
        return this.character.getBannerUrl();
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

    @Override // ro.x
    public String getAncestorEntertainmentVenue() {
        return getAncestorResort();
    }

    @Override // ro.x
    public String getAncestorEntertainmentVenueId() {
        return "";
    }

    @Override // ro.x
    public String getAncestorFacilityName() {
        return null;
    }

    @Override // ro.x
    public String getAncestorLand() {
        List<Appearance> list = this.appearances;
        return (list == null || list.size() <= 0) ? "" : this.appearances.get(0).getAncestorLandName();
    }

    @Override // ro.x
    public String getAncestorLandId() {
        List<Appearance> list = this.appearances;
        return (list == null || list.size() <= 0) ? "" : this.appearances.get(0).getAncestorLandId();
    }

    @Override // ro.x
    public String getAncestorResort() {
        List<Appearance> list = this.appearances;
        return (list == null || list.size() <= 0) ? "" : this.appearances.get(0).getLocationName();
    }

    @Override // ro.x
    public String getAncestorResortArea() {
        return "";
    }

    @Override // ro.x
    public String getAncestorResortAreaId() {
        return "";
    }

    @Override // ro.x
    public String getAncestorResortId() {
        return "";
    }

    @Override // ro.x
    public String getAncestorThemePark() {
        e0 e0Var = this.propertyWrapper;
        return e0Var == null ? "" : e0Var.getName();
    }

    @Override // ro.x
    public String getAncestorThemeParkId() {
        return this.propertyWrapper.a();
    }

    @Override // ro.x
    public String getAncestorWaterPark() {
        return "";
    }

    @Override // ro.x
    public String getAncestorWaterParkId() {
        return "";
    }

    @Override // ro.x
    public String getDescription() {
        return this.character.getDescription();
    }

    @Override // ro.x
    public List<FacilityFacet> getFacets() {
        return Collections.EMPTY_LIST;
    }

    @Override // ro.x
    public String getId() {
        return this.character.getCharacterId();
    }

    @Override // ro.x
    public double getLatitude() {
        List<Appearance> list = this.appearances;
        if (list == null || list.size() <= 0) {
            return Double.MIN_VALUE;
        }
        return this.appearances.get(0).getLatitude();
    }

    @Override // ro.x
    public double getLongitude() {
        List<Appearance> list = this.appearances;
        if (list == null || list.size() <= 0) {
            return Double.MIN_VALUE;
        }
        return this.appearances.get(0).getLongitude();
    }

    @Override // ro.x
    public String getName() {
        return this.character.getName();
    }

    @Override // ro.x
    public Facility.FacilityDataType getType() {
        return this.characterFacilityType.getDatabaseType();
    }

    @Override // ro.x
    public boolean hasFastPass() {
        return false;
    }

    @Override // ro.x
    public String n1() {
        return null;
    }

    @Override // ro.x
    public CTAConfigurable t1() {
        return null;
    }

    @Override // ro.x
    public w v1() {
        return this.characterFacilityType;
    }
}
