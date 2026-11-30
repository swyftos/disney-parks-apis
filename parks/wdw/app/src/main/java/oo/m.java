package oo;

import com.disney.wdpro.facility.model.Address;
import com.disney.wdpro.facility.model.CategoryFilters;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public interface m {
    public static final String MEET_AND_GREET_SUBTYPE = "Character Experience - Meet & Greet";
    public static final String PHOTO_PASS_SUBTYPE = "PhotoPass";
    public static final String RESTROOM_SUBTYPE = "Restroom";

    List<Facility> a(Facility.FacilityDataType... facilityDataTypeArr);

    List<Facility> c(List<String> list, boolean z);

    List<Facility> d(String str);

    com.disney.wdpro.dash.g<Facility> e(List<String> list);

    com.disney.wdpro.dash.g<Facility> f(String... strArr);

    Facility findWithId(String str);

    List<Facility> g(Facility.FacilityDataType facilityDataType, String... strArr);

    Map<String, Facility> h(List<String> list);

    com.disney.wdpro.dash.g<Facility> i(String str);

    List<Facility> j(List<String> list);

    List<FacilityFacet> k(String str);

    Map<String, List<FacilityFacet>> l(String str);

    List<Facility> m(String... strArr);

    List<Facility> n(List<String> list);

    Address o(String str);

    CategoryFilters p(String str);
}
