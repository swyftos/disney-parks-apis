package io.realm;

import io.realm.internal.OsList;
import io.realm.internal.OsObject;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Table;
import io.realm.internal.objectstore.OsObjectBuilder;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.RecommendFoodsResponse;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_RecommendFoodsResponseRealmProxy extends RecommendFoodsResponse implements io.realm.internal.o, InterfaceC1497d1 {
    private static final OsObjectSchemaInfo e = en();
    private a b;
    private J<RecommendFoodsResponse> c;
    private W<RecommendFoodsInfo> d;

    static final class a extends io.realm.internal.c {
        long e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.e = a("foodsList", "foodsList", osSchemaInfo.b("RecommendFoodsResponse"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).e = ((a) cVar).e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_RecommendFoodsResponseRealmProxy() {
        this.c.k();
    }

    public static RecommendFoodsResponse an(M m, a aVar, RecommendFoodsResponse recommendFoodsResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(recommendFoodsResponse);
        if (z3 != null) {
            return (RecommendFoodsResponse) z3;
        }
        jp_tokyodisneyresort_portalapp_domain_apis_responses_RecommendFoodsResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_recommendfoodsresponserealmproxyKn = kn(m, new OsObjectBuilder(m.n1(RecommendFoodsResponse.class), set).o1());
        map.put(recommendFoodsResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_recommendfoodsresponserealmproxyKn);
        W<RecommendFoodsInfo> foodsList = recommendFoodsResponse.getFoodsList();
        if (foodsList != null) {
            W<RecommendFoodsInfo> foodsList2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_recommendfoodsresponserealmproxyKn.getFoodsList();
            foodsList2.clear();
            int i = 0;
            while (i < foodsList.size()) {
                RecommendFoodsInfo recommendFoodsInfo = foodsList.get(i);
                RecommendFoodsInfo recommendFoodsInfo2 = (RecommendFoodsInfo) map.get(recommendFoodsInfo);
                if (recommendFoodsInfo2 != null) {
                    foodsList2.add(recommendFoodsInfo2);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    foodsList2.add(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsInfoRealmProxy.in(m2, (jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsInfoRealmProxy.a) m.Y().h(RecommendFoodsInfo.class), recommendFoodsInfo, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_recommendfoodsresponserealmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RecommendFoodsResponse bn(M m, a aVar, RecommendFoodsResponse recommendFoodsResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((recommendFoodsResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(recommendFoodsResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) recommendFoodsResponse;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return recommendFoodsResponse;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(recommendFoodsResponse);
        return z2 != null ? (RecommendFoodsResponse) z2 : an(m, aVar, recommendFoodsResponse, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RecommendFoodsResponse dn(RecommendFoodsResponse recommendFoodsResponse, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        RecommendFoodsResponse recommendFoodsResponse2;
        if (i > i2 || recommendFoodsResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(recommendFoodsResponse);
        if (aVar == null) {
            recommendFoodsResponse2 = new RecommendFoodsResponse();
            map.put(recommendFoodsResponse, new io.realm.internal.o.a<>(i, recommendFoodsResponse2));
        } else {
            if (i >= aVar.a) {
                return (RecommendFoodsResponse) aVar.b;
            }
            RecommendFoodsResponse recommendFoodsResponse3 = (RecommendFoodsResponse) aVar.b;
            aVar.a = i;
            recommendFoodsResponse2 = recommendFoodsResponse3;
        }
        if (i == i2) {
            recommendFoodsResponse2.D9(null);
            return recommendFoodsResponse2;
        }
        W<RecommendFoodsInfo> foodsList = recommendFoodsResponse.getFoodsList();
        W<RecommendFoodsInfo> w = new W<>();
        recommendFoodsResponse2.D9(w);
        int i3 = i + 1;
        int size = foodsList.size();
        for (int i4 = 0; i4 < size; i4++) {
            w.add(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsInfoRealmProxy.kn(foodsList.get(i4), i3, i2, map));
        }
        return recommendFoodsResponse2;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "RecommendFoodsResponse", false, 1, 0);
        bVar.a("", "foodsList", RealmFieldType.LIST, "RecommendFoodsInfo");
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, RecommendFoodsResponse recommendFoodsResponse, Map<Z, Long> map) {
        if ((recommendFoodsResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(recommendFoodsResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) recommendFoodsResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(RecommendFoodsResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RecommendFoodsResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(recommendFoodsResponse, Long.valueOf(jCreateRow));
        W<RecommendFoodsInfo> foodsList = recommendFoodsResponse.getFoodsList();
        if (foodsList != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
            for (RecommendFoodsInfo recommendFoodsInfo : foodsList) {
                Long lValueOf = map.get(recommendFoodsInfo);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsInfoRealmProxy.nn(m, recommendFoodsInfo, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(RecommendFoodsResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RecommendFoodsResponse.class);
        while (it.hasNext()) {
            RecommendFoodsResponse recommendFoodsResponse = (RecommendFoodsResponse) it.next();
            if (!map.containsKey(recommendFoodsResponse)) {
                if ((recommendFoodsResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(recommendFoodsResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) recommendFoodsResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(recommendFoodsResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(recommendFoodsResponse, Long.valueOf(jCreateRow));
                W<RecommendFoodsInfo> foodsList = recommendFoodsResponse.getFoodsList();
                if (foodsList != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                    for (RecommendFoodsInfo recommendFoodsInfo : foodsList) {
                        Long lValueOf = map.get(recommendFoodsInfo);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsInfoRealmProxy.nn(m, recommendFoodsInfo, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, RecommendFoodsResponse recommendFoodsResponse, Map<Z, Long> map) {
        if ((recommendFoodsResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(recommendFoodsResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) recommendFoodsResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(RecommendFoodsResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RecommendFoodsResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(recommendFoodsResponse, Long.valueOf(jCreateRow));
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
        W<RecommendFoodsInfo> foodsList = recommendFoodsResponse.getFoodsList();
        if (foodsList == null || foodsList.size() != osList.Y()) {
            osList.K();
            if (foodsList != null) {
                for (RecommendFoodsInfo recommendFoodsInfo : foodsList) {
                    Long lValueOf = map.get(recommendFoodsInfo);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsInfoRealmProxy.pn(m, recommendFoodsInfo, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = foodsList.size();
            for (int i = 0; i < size; i++) {
                RecommendFoodsInfo recommendFoodsInfo2 = foodsList.get(i);
                Long lValueOf2 = map.get(recommendFoodsInfo2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsInfoRealmProxy.pn(m, recommendFoodsInfo2, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(RecommendFoodsResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RecommendFoodsResponse.class);
        while (it.hasNext()) {
            RecommendFoodsResponse recommendFoodsResponse = (RecommendFoodsResponse) it.next();
            if (!map.containsKey(recommendFoodsResponse)) {
                if ((recommendFoodsResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(recommendFoodsResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) recommendFoodsResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(recommendFoodsResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(recommendFoodsResponse, Long.valueOf(jCreateRow));
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                W<RecommendFoodsInfo> foodsList = recommendFoodsResponse.getFoodsList();
                if (foodsList == null || foodsList.size() != osList.Y()) {
                    osList.K();
                    if (foodsList != null) {
                        for (RecommendFoodsInfo recommendFoodsInfo : foodsList) {
                            Long lValueOf = map.get(recommendFoodsInfo);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsInfoRealmProxy.pn(m, recommendFoodsInfo, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = foodsList.size();
                    for (int i = 0; i < size; i++) {
                        RecommendFoodsInfo recommendFoodsInfo2 = foodsList.get(i);
                        Long lValueOf2 = map.get(recommendFoodsInfo2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsInfoRealmProxy.pn(m, recommendFoodsInfo2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_RecommendFoodsResponseRealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(RecommendFoodsResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_RecommendFoodsResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_recommendfoodsresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_RecommendFoodsResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_recommendfoodsresponserealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.RecommendFoodsResponse, io.realm.InterfaceC1497d1
    public void D9(W<RecommendFoodsInfo> w) {
        int i = 0;
        if (this.c.g()) {
            if (!this.c.c() || this.c.d().contains("foodsList")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.c.e();
                W<RecommendFoodsInfo> w2 = new W<>();
                for (RecommendFoodsInfo recommendFoodsInfo : w) {
                    if (recommendFoodsInfo == null || AbstractC1490c0.Wm(recommendFoodsInfo)) {
                        w2.add(recommendFoodsInfo);
                    } else {
                        w2.add((RecommendFoodsInfo) m.Z0(recommendFoodsInfo, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.c.e().i();
        OsList osListG = this.c.f().G(this.b.e);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RecommendFoodsInfo) w.get(i);
                this.c.b(z);
                osListG.V(i, ((io.realm.internal.o) z).wd().f().T());
                i++;
            }
            return;
        }
        osListG.K();
        if (w == null) {
            return;
        }
        int size2 = w.size();
        while (i < size2) {
            Z z2 = (RecommendFoodsInfo) w.get(i);
            this.c.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.c != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.b = (a) dVar.c();
        J<RecommendFoodsResponse> j = new J<>(this);
        this.c = j;
        j.m(dVar.e());
        this.c.n(dVar.f());
        this.c.j(dVar.b());
        this.c.l(dVar.d());
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.c;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.RecommendFoodsResponse, io.realm.InterfaceC1497d1
    /* JADX INFO: renamed from: wk */
    public W<RecommendFoodsInfo> getFoodsList() {
        this.c.e().i();
        W<RecommendFoodsInfo> w = this.d;
        if (w != null) {
            return w;
        }
        W<RecommendFoodsInfo> w2 = new W<>(RecommendFoodsInfo.class, this.c.f().G(this.b.e), this.c.e());
        this.d = w2;
        return w2;
    }
}
