package com.disney.wdpro.facilityui.manager;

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
import ro.CategoryFacilities;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public interface n {

    public static class a extends ResponseEvent<List<Facility>> {
    }

    public static class b extends ResponseEvent<com.disney.wdpro.facilityui.fragments.detail.p> {
    }

    public static class d extends ResponseEvent<ro.x> {
    }

    public static class e extends ResponseEvent<Facility> {
    }

    @Async
    void A(List<String> list, List<String> list2, List<String> list3);

    List<ro.x> B(List<Facility> list);

    @UIEvent
    com.disney.wdpro.facilityui.event.g a(String str, Object obj);

    @Async
    Future<List<ro.x>> b(Facility.FacilityDataType facilityDataType);

    @Async
    Future<CategoryFacilities> c(CategoryListItem categoryListItem, ro.q qVar);

    @UIEvent
    a d(List<String> list);

    @Async
    void e(String str, String str2, String str3, int i);

    SAYTItemResultsData f(String str) throws IOException;

    @Async
    Future<ro.v> g(String str);

    @Async
    Future<FilterState> h(CategoryListItem categoryListItem);

    com.disney.wdpro.facilityui.util.m0 i();

    @UIEvent
    e j(String str);

    @UIEvent
    @Deprecated
    c k(String... strArr);

    com.disney.wdpro.facilityui.util.f l(ro.q qVar, List<ro.a0> list, ro.w wVar);

    @UIEvent
    com.disney.wdpro.facilityui.event.g m(String str, Facility.FacilityDataType... facilityDataTypeArr);

    @UIEvent
    @Deprecated
    d n(String str);

    @Async
    Future<FiltersQueryEvent> o(CategoryListItem categoryListItem);

    @UIEvent
    c p(List<Facility.FacilityDataType> list, String... strArr);

    com.disney.wdpro.facilityui.util.m0 q(CategoryListItem categoryListItem, ro.q qVar);

    @UIEvent
    com.disney.wdpro.facilityui.event.g r(String str);

    com.disney.wdpro.facilityui.util.g0 s(String str);

    @UIEvent
    com.disney.wdpro.facilityui.event.g t(Facility.FacilityDataType... facilityDataTypeArr);

    @Async
    Future<List<Facility>> u(Facility.FacilityDataType facilityDataType, String str);

    @UIEvent
    c v(String str);

    com.disney.wdpro.facilityui.util.f w(String str, List<ro.a0> list);

    @UIEvent
    b x(ro.x xVar);

    @Async
    Future<List<CategoryListItem>> y();

    com.disney.wdpro.facilityui.util.g0 z();

    public static class c extends ResponseEvent<List<ro.x>> {
        private ro.w facilityType;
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
