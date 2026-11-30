package js;

import com.disney.wdpro.facility.model.CategoryFilters;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public interface m {
    List<Facility> a(Facility.FacilityDataType... facilityDataTypeArr);

    List<Facility> b(List<String> list, boolean z);

    List<Facility> c(String str);

    dp.g<Facility> d(List<String> list);

    dp.g<Facility> e(String... strArr);

    List<Facility> f(Facility.FacilityDataType facilityDataType, String... strArr);

    Facility findWithId(String str);

    dp.g<Facility> g(String str);

    List<Facility> h(List<String> list);

    List<FacilityFacet> i(String str);

    Map<String, List<FacilityFacet>> j(String str);

    List<Facility> k(String... strArr);

    List<Facility> l(List<String> list);

    CategoryFilters m(String str);
}
