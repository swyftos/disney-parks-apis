package qt;

import au.CategoryFacilities;
import com.disney.wdpro.facility.model.CategoryListItem;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.SAYTItemResultsData;
import com.disney.wdpro.facilityui.model.finderfilter.FilterState;
import com.disney.wdpro.facilityui.model.finderfilter.FiltersQueryEvent;
import com.disney.wdpro.midichlorian.annotations.Async;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.profile_ui.manager.ResponseEvent;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public interface m {

    public static class a extends ResponseEvent<List<Facility>> {
    }

    public static class b extends ResponseEvent<zs.m> {
    }

    public static class d extends ResponseEvent<au.x> {
    }

    public static class e extends ResponseEvent<Facility> {
    }

    @UIEvent
    ws.g a(String str, Object obj);

    @Async
    Future<List<au.x>> b(Facility.FacilityDataType facilityDataType);

    @UIEvent
    a c(List<String> list);

    @Async
    void d(String str, String str2, String str3, int i);

    SAYTItemResultsData e(String str) throws IOException;

    @Async
    Future<au.v> f(String str);

    @Async
    Future<CategoryFacilities> g(CategoryListItem categoryListItem, au.q qVar);

    @Async
    Future<FilterState> h(CategoryListItem categoryListItem);

    gu.o0 i();

    @UIEvent
    e j(String str);

    @UIEvent
    @Deprecated
    c k(String... strArr);

    @UIEvent
    b l(au.x xVar);

    @UIEvent
    ws.g m(String str, Facility.FacilityDataType... facilityDataTypeArr);

    @UIEvent
    @Deprecated
    d n(String str);

    @Async
    Future<FiltersQueryEvent> o(CategoryListItem categoryListItem);

    @UIEvent
    ws.g p(String str);

    gu.i0 q(String str);

    gu.o0 r(CategoryListItem categoryListItem, au.q qVar);

    @UIEvent
    ws.g s(Facility.FacilityDataType... facilityDataTypeArr);

    gu.f t(au.q qVar, List<au.a0> list, au.w wVar);

    @UIEvent
    c u(String str);

    gu.f v(String str, List<au.a0> list);

    @Async
    Future<List<CategoryListItem>> w();

    gu.i0 x();

    @Async
    void y(List<String> list, List<String> list2, List<String> list3);

    List<au.x> z(List<Facility> list);

    public static class c extends ResponseEvent<List<au.x>> {
        private String query;
        private String searchId;

        public c() {
            this.searchId = null;
        }

        public String a() {
            return this.query;
        }

        public String b() {
            return this.searchId;
        }

        public void c(String str) {
            this.query = str;
        }

        public c(String str) {
            this.searchId = str;
        }
    }
}
