package com.disney.wdpro.facilityui.manager;

import com.disney.wdpro.facility.model.CategoryListItem;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.SAYTItemResultsData;
import com.disney.wdpro.facilityui.model.finderfilter.FilterState;
import com.disney.wdpro.facilityui.model.finderfilter.FiltersQueryEvent;
import com.disney.wdpro.midichlorian.annotations.Async;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.profile_ui.manager.ResponseEvent;
import gp.CategoryFacilities;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes3.dex */
public interface p {

    public static class a extends ResponseEvent<List<Facility>> {
    }

    public static class b extends ResponseEvent<com.disney.wdpro.facilityui.fragments.detail.p> {
    }

    public static class d extends ResponseEvent<gp.x> {
    }

    public static class e extends ResponseEvent<Facility> {
    }

    com.disney.wdpro.facilityui.util.j0 A();

    @Async
    void B(List<String> list, List<String> list2, List<String> list3);

    List<gp.x> C(List<Facility> list);

    @UIEvent
    e b(String str);

    com.disney.wdpro.facilityui.util.p0 c(CategoryListItem categoryListItem, gp.q qVar);

    @UIEvent
    com.disney.wdpro.facilityui.event.g d(String str, Object obj);

    @Async
    Future<List<gp.x>> e(Facility.FacilityDataType facilityDataType);

    @UIEvent
    a f(List<String> list);

    @Async
    void g(String str, String str2, String str3, int i);

    SAYTItemResultsData h(String str) throws IOException;

    com.disney.wdpro.facilityui.util.f i(gp.q qVar, List<gp.b0> list, gp.w wVar);

    @Async
    Future<gp.v> j(String str);

    @Async
    Future<FilterState> k(CategoryListItem categoryListItem);

    com.disney.wdpro.facilityui.util.p0 l();

    @UIEvent
    b m(gp.x xVar);

    @UIEvent
    @Deprecated
    c n(String... strArr);

    @UIEvent
    com.disney.wdpro.facilityui.event.g o(String str, Facility.FacilityDataType... facilityDataTypeArr);

    @UIEvent
    @Deprecated
    d p(String str);

    @Async
    Future<FiltersQueryEvent> q(CategoryListItem categoryListItem);

    @UIEvent
    c r(List<Facility.FacilityDataType> list, String... strArr);

    @Async
    Future<CategoryFacilities> s(CategoryListItem categoryListItem, gp.q qVar);

    @UIEvent
    com.disney.wdpro.facilityui.event.g t(String str);

    com.disney.wdpro.facilityui.util.j0 u(String str);

    @UIEvent
    com.disney.wdpro.facilityui.event.g v(Facility.FacilityDataType... facilityDataTypeArr);

    @Async
    Future<List<Facility>> w(Facility.FacilityDataType facilityDataType, String str);

    @UIEvent
    c x(String str);

    com.disney.wdpro.facilityui.util.f y(String str, List<gp.b0> list);

    @Async
    Future<List<CategoryListItem>> z();

    public static class c extends ResponseEvent<List<gp.x>> {
        private gp.w facilityType;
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
