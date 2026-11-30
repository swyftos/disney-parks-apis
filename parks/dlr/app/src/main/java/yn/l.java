package yn;

import com.disney.wdpro.facility.model.CategoryFilters;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public interface l {
    public static final String MEET_AND_GREET_SUBTYPE = "Character Experience - Meet & Greet";
    public static final String PHOTO_PASS_SUBTYPE = "PhotoPass";
    public static final String RESTROOM_SUBTYPE = "Restroom";

    List<Facility> a(Facility.FacilityDataType... facilityDataTypeArr);

    List<Facility> b(List<String> list, boolean z);

    List<Facility> c(String str);

    com.disney.wdpro.dash.g<Facility> d(List<String> list);

    com.disney.wdpro.dash.g<Facility> e(String... strArr);

    List<Facility> f(Facility.FacilityDataType facilityDataType, String... strArr);

    Facility findWithId(String str);

    Map<String, Facility> g(List<String> list);

    com.disney.wdpro.dash.g<Facility> h(String str);

    List<Facility> i(List<String> list);

    List<FacilityFacet> j(String str);

    Map<String, List<FacilityFacet>> k(String str);

    List<Facility> l(String... strArr);

    List<Facility> m(List<String> list);

    CategoryFilters n(String str);
}
