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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.SpotlightResponse;
import jp.tokyodisneyresort.portalapp.domain.data.Spotlight;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_SpotlightResponseRealmProxy extends SpotlightResponse implements io.realm.internal.o, InterfaceC1558k1 {
    private static final OsObjectSchemaInfo e = en();
    private a b;
    private J<SpotlightResponse> c;
    private W<Spotlight> d;

    static final class a extends io.realm.internal.c {
        long e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.e = a("spotlightList", "spotlightList", osSchemaInfo.b("SpotlightResponse"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).e = ((a) cVar).e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_SpotlightResponseRealmProxy() {
        this.c.k();
    }

    public static SpotlightResponse an(M m, a aVar, SpotlightResponse spotlightResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(spotlightResponse);
        if (z3 != null) {
            return (SpotlightResponse) z3;
        }
        jp_tokyodisneyresort_portalapp_domain_apis_responses_SpotlightResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_spotlightresponserealmproxyKn = kn(m, new OsObjectBuilder(m.n1(SpotlightResponse.class), set).o1());
        map.put(spotlightResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_spotlightresponserealmproxyKn);
        W<Spotlight> spotlightList = spotlightResponse.getSpotlightList();
        if (spotlightList != null) {
            W<Spotlight> spotlightList2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_spotlightresponserealmproxyKn.getSpotlightList();
            spotlightList2.clear();
            int i = 0;
            while (i < spotlightList.size()) {
                Spotlight spotlight = spotlightList.get(i);
                Spotlight spotlight2 = (Spotlight) map.get(spotlight);
                if (spotlight2 != null) {
                    spotlightList2.add(spotlight2);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    spotlightList2.add(jp_tokyodisneyresort_portalapp_domain_data_SpotlightRealmProxy.gn(m2, (jp_tokyodisneyresort_portalapp_domain_data_SpotlightRealmProxy.a) m.Y().h(Spotlight.class), spotlight, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_spotlightresponserealmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SpotlightResponse bn(M m, a aVar, SpotlightResponse spotlightResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((spotlightResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(spotlightResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) spotlightResponse;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return spotlightResponse;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(spotlightResponse);
        return z2 != null ? (SpotlightResponse) z2 : an(m, aVar, spotlightResponse, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SpotlightResponse dn(SpotlightResponse spotlightResponse, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        SpotlightResponse spotlightResponse2;
        if (i > i2 || spotlightResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(spotlightResponse);
        if (aVar == null) {
            spotlightResponse2 = new SpotlightResponse();
            map.put(spotlightResponse, new io.realm.internal.o.a<>(i, spotlightResponse2));
        } else {
            if (i >= aVar.a) {
                return (SpotlightResponse) aVar.b;
            }
            SpotlightResponse spotlightResponse3 = (SpotlightResponse) aVar.b;
            aVar.a = i;
            spotlightResponse2 = spotlightResponse3;
        }
        if (i == i2) {
            spotlightResponse2.jm(null);
            return spotlightResponse2;
        }
        W<Spotlight> spotlightList = spotlightResponse.getSpotlightList();
        W<Spotlight> w = new W<>();
        spotlightResponse2.jm(w);
        int i3 = i + 1;
        int size = spotlightList.size();
        for (int i4 = 0; i4 < size; i4++) {
            w.add(jp_tokyodisneyresort_portalapp_domain_data_SpotlightRealmProxy.in(spotlightList.get(i4), i3, i2, map));
        }
        return spotlightResponse2;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "SpotlightResponse", false, 1, 0);
        bVar.a("", "spotlightList", RealmFieldType.LIST, "Spotlight");
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, SpotlightResponse spotlightResponse, Map<Z, Long> map) {
        if ((spotlightResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(spotlightResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) spotlightResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(SpotlightResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SpotlightResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(spotlightResponse, Long.valueOf(jCreateRow));
        W<Spotlight> spotlightList = spotlightResponse.getSpotlightList();
        if (spotlightList != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
            for (Spotlight spotlight : spotlightList) {
                Long lValueOf = map.get(spotlight);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SpotlightRealmProxy.ln(m, spotlight, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(SpotlightResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SpotlightResponse.class);
        while (it.hasNext()) {
            SpotlightResponse spotlightResponse = (SpotlightResponse) it.next();
            if (!map.containsKey(spotlightResponse)) {
                if ((spotlightResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(spotlightResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) spotlightResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(spotlightResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(spotlightResponse, Long.valueOf(jCreateRow));
                W<Spotlight> spotlightList = spotlightResponse.getSpotlightList();
                if (spotlightList != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                    for (Spotlight spotlight : spotlightList) {
                        Long lValueOf = map.get(spotlight);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SpotlightRealmProxy.ln(m, spotlight, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, SpotlightResponse spotlightResponse, Map<Z, Long> map) {
        if ((spotlightResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(spotlightResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) spotlightResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(SpotlightResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SpotlightResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(spotlightResponse, Long.valueOf(jCreateRow));
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
        W<Spotlight> spotlightList = spotlightResponse.getSpotlightList();
        if (spotlightList == null || spotlightList.size() != osList.Y()) {
            osList.K();
            if (spotlightList != null) {
                for (Spotlight spotlight : spotlightList) {
                    Long lValueOf = map.get(spotlight);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SpotlightRealmProxy.nn(m, spotlight, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = spotlightList.size();
            for (int i = 0; i < size; i++) {
                Spotlight spotlight2 = spotlightList.get(i);
                Long lValueOf2 = map.get(spotlight2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SpotlightRealmProxy.nn(m, spotlight2, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(SpotlightResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SpotlightResponse.class);
        while (it.hasNext()) {
            SpotlightResponse spotlightResponse = (SpotlightResponse) it.next();
            if (!map.containsKey(spotlightResponse)) {
                if ((spotlightResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(spotlightResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) spotlightResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(spotlightResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(spotlightResponse, Long.valueOf(jCreateRow));
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                W<Spotlight> spotlightList = spotlightResponse.getSpotlightList();
                if (spotlightList == null || spotlightList.size() != osList.Y()) {
                    osList.K();
                    if (spotlightList != null) {
                        for (Spotlight spotlight : spotlightList) {
                            Long lValueOf = map.get(spotlight);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SpotlightRealmProxy.nn(m, spotlight, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = spotlightList.size();
                    for (int i = 0; i < size; i++) {
                        Spotlight spotlight2 = spotlightList.get(i);
                        Long lValueOf2 = map.get(spotlight2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SpotlightRealmProxy.nn(m, spotlight2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_SpotlightResponseRealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(SpotlightResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_SpotlightResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_spotlightresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_SpotlightResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_spotlightresponserealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.SpotlightResponse, io.realm.InterfaceC1558k1
    /* JADX INFO: renamed from: Bj */
    public W<Spotlight> getSpotlightList() {
        this.c.e().i();
        W<Spotlight> w = this.d;
        if (w != null) {
            return w;
        }
        W<Spotlight> w2 = new W<>(Spotlight.class, this.c.f().G(this.b.e), this.c.e());
        this.d = w2;
        return w2;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.c != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.b = (a) dVar.c();
        J<SpotlightResponse> j = new J<>(this);
        this.c = j;
        j.m(dVar.e());
        this.c.n(dVar.f());
        this.c.j(dVar.b());
        this.c.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.SpotlightResponse, io.realm.InterfaceC1558k1
    public void jm(W<Spotlight> w) {
        int i = 0;
        if (this.c.g()) {
            if (!this.c.c() || this.c.d().contains("spotlightList")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.c.e();
                W<Spotlight> w2 = new W<>();
                for (Spotlight spotlight : w) {
                    if (spotlight == null || AbstractC1490c0.Wm(spotlight)) {
                        w2.add(spotlight);
                    } else {
                        w2.add((Spotlight) m.Z0(spotlight, new EnumC1610u[0]));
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
                Z z = (Spotlight) w.get(i);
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
            Z z2 = (Spotlight) w.get(i);
            this.c.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.c;
    }
}
