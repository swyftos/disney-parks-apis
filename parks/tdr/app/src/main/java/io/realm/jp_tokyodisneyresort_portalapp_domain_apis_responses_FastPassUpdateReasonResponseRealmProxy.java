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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassUpdateReasonResponse;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_FastPassUpdateReasonResponseRealmProxy extends FastPassUpdateReasonResponse implements io.realm.internal.o, InterfaceC1636z0 {
    private static final OsObjectSchemaInfo e = en();
    private a b;
    private J<FastPassUpdateReasonResponse> c;
    private W<FastPassNonStandardV3> d;

    static final class a extends io.realm.internal.c {
        long e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.e = a("nonStandard", "nonStandard", osSchemaInfo.b("FastPassUpdateReasonResponse"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).e = ((a) cVar).e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_FastPassUpdateReasonResponseRealmProxy() {
        this.c.k();
    }

    public static FastPassUpdateReasonResponse an(M m, a aVar, FastPassUpdateReasonResponse fastPassUpdateReasonResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(fastPassUpdateReasonResponse);
        if (z3 != null) {
            return (FastPassUpdateReasonResponse) z3;
        }
        jp_tokyodisneyresort_portalapp_domain_apis_responses_FastPassUpdateReasonResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_fastpassupdatereasonresponserealmproxyKn = kn(m, new OsObjectBuilder(m.n1(FastPassUpdateReasonResponse.class), set).o1());
        map.put(fastPassUpdateReasonResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_fastpassupdatereasonresponserealmproxyKn);
        W<FastPassNonStandardV3> nonStandard = fastPassUpdateReasonResponse.getNonStandard();
        if (nonStandard != null) {
            W<FastPassNonStandardV3> nonStandard2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_fastpassupdatereasonresponserealmproxyKn.getNonStandard();
            nonStandard2.clear();
            int i = 0;
            while (i < nonStandard.size()) {
                FastPassNonStandardV3 fastPassNonStandardV3 = nonStandard.get(i);
                FastPassNonStandardV3 fastPassNonStandardV4 = (FastPassNonStandardV3) map.get(fastPassNonStandardV3);
                if (fastPassNonStandardV4 != null) {
                    nonStandard2.add(fastPassNonStandardV4);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    nonStandard2.add(jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardV3RealmProxy.mn(m2, (jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardV3RealmProxy.a) m.Y().h(FastPassNonStandardV3.class), fastPassNonStandardV3, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_fastpassupdatereasonresponserealmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FastPassUpdateReasonResponse bn(M m, a aVar, FastPassUpdateReasonResponse fastPassUpdateReasonResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((fastPassUpdateReasonResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassUpdateReasonResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) fastPassUpdateReasonResponse;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return fastPassUpdateReasonResponse;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(fastPassUpdateReasonResponse);
        return z2 != null ? (FastPassUpdateReasonResponse) z2 : an(m, aVar, fastPassUpdateReasonResponse, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FastPassUpdateReasonResponse dn(FastPassUpdateReasonResponse fastPassUpdateReasonResponse, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        FastPassUpdateReasonResponse fastPassUpdateReasonResponse2;
        if (i > i2 || fastPassUpdateReasonResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(fastPassUpdateReasonResponse);
        if (aVar == null) {
            fastPassUpdateReasonResponse2 = new FastPassUpdateReasonResponse();
            map.put(fastPassUpdateReasonResponse, new io.realm.internal.o.a<>(i, fastPassUpdateReasonResponse2));
        } else {
            if (i >= aVar.a) {
                return (FastPassUpdateReasonResponse) aVar.b;
            }
            FastPassUpdateReasonResponse fastPassUpdateReasonResponse3 = (FastPassUpdateReasonResponse) aVar.b;
            aVar.a = i;
            fastPassUpdateReasonResponse2 = fastPassUpdateReasonResponse3;
        }
        if (i == i2) {
            fastPassUpdateReasonResponse2.nc(null);
            return fastPassUpdateReasonResponse2;
        }
        W<FastPassNonStandardV3> nonStandard = fastPassUpdateReasonResponse.getNonStandard();
        W<FastPassNonStandardV3> w = new W<>();
        fastPassUpdateReasonResponse2.nc(w);
        int i3 = i + 1;
        int size = nonStandard.size();
        for (int i4 = 0; i4 < size; i4++) {
            w.add(jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardV3RealmProxy.on(nonStandard.get(i4), i3, i2, map));
        }
        return fastPassUpdateReasonResponse2;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "FastPassUpdateReasonResponse", false, 1, 0);
        bVar.a("", "nonStandard", RealmFieldType.LIST, "FastPassNonStandardV3");
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, FastPassUpdateReasonResponse fastPassUpdateReasonResponse, Map<Z, Long> map) {
        if ((fastPassUpdateReasonResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassUpdateReasonResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) fastPassUpdateReasonResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FastPassUpdateReasonResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FastPassUpdateReasonResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(fastPassUpdateReasonResponse, Long.valueOf(jCreateRow));
        W<FastPassNonStandardV3> nonStandard = fastPassUpdateReasonResponse.getNonStandard();
        if (nonStandard != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
            for (FastPassNonStandardV3 fastPassNonStandardV3 : nonStandard) {
                Long lValueOf = map.get(fastPassNonStandardV3);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardV3RealmProxy.rn(m, fastPassNonStandardV3, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(FastPassUpdateReasonResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FastPassUpdateReasonResponse.class);
        while (it.hasNext()) {
            FastPassUpdateReasonResponse fastPassUpdateReasonResponse = (FastPassUpdateReasonResponse) it.next();
            if (!map.containsKey(fastPassUpdateReasonResponse)) {
                if ((fastPassUpdateReasonResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassUpdateReasonResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) fastPassUpdateReasonResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(fastPassUpdateReasonResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(fastPassUpdateReasonResponse, Long.valueOf(jCreateRow));
                W<FastPassNonStandardV3> nonStandard = fastPassUpdateReasonResponse.getNonStandard();
                if (nonStandard != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                    for (FastPassNonStandardV3 fastPassNonStandardV3 : nonStandard) {
                        Long lValueOf = map.get(fastPassNonStandardV3);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardV3RealmProxy.rn(m, fastPassNonStandardV3, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, FastPassUpdateReasonResponse fastPassUpdateReasonResponse, Map<Z, Long> map) {
        if ((fastPassUpdateReasonResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassUpdateReasonResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) fastPassUpdateReasonResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FastPassUpdateReasonResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FastPassUpdateReasonResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(fastPassUpdateReasonResponse, Long.valueOf(jCreateRow));
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
        W<FastPassNonStandardV3> nonStandard = fastPassUpdateReasonResponse.getNonStandard();
        if (nonStandard == null || nonStandard.size() != osList.Y()) {
            osList.K();
            if (nonStandard != null) {
                for (FastPassNonStandardV3 fastPassNonStandardV3 : nonStandard) {
                    Long lValueOf = map.get(fastPassNonStandardV3);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardV3RealmProxy.tn(m, fastPassNonStandardV3, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = nonStandard.size();
            for (int i = 0; i < size; i++) {
                FastPassNonStandardV3 fastPassNonStandardV4 = nonStandard.get(i);
                Long lValueOf2 = map.get(fastPassNonStandardV4);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardV3RealmProxy.tn(m, fastPassNonStandardV4, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(FastPassUpdateReasonResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FastPassUpdateReasonResponse.class);
        while (it.hasNext()) {
            FastPassUpdateReasonResponse fastPassUpdateReasonResponse = (FastPassUpdateReasonResponse) it.next();
            if (!map.containsKey(fastPassUpdateReasonResponse)) {
                if ((fastPassUpdateReasonResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassUpdateReasonResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) fastPassUpdateReasonResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(fastPassUpdateReasonResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(fastPassUpdateReasonResponse, Long.valueOf(jCreateRow));
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                W<FastPassNonStandardV3> nonStandard = fastPassUpdateReasonResponse.getNonStandard();
                if (nonStandard == null || nonStandard.size() != osList.Y()) {
                    osList.K();
                    if (nonStandard != null) {
                        for (FastPassNonStandardV3 fastPassNonStandardV3 : nonStandard) {
                            Long lValueOf = map.get(fastPassNonStandardV3);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardV3RealmProxy.tn(m, fastPassNonStandardV3, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = nonStandard.size();
                    for (int i = 0; i < size; i++) {
                        FastPassNonStandardV3 fastPassNonStandardV4 = nonStandard.get(i);
                        Long lValueOf2 = map.get(fastPassNonStandardV4);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardV3RealmProxy.tn(m, fastPassNonStandardV4, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_FastPassUpdateReasonResponseRealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(FastPassUpdateReasonResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_FastPassUpdateReasonResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_fastpassupdatereasonresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_FastPassUpdateReasonResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_fastpassupdatereasonresponserealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassUpdateReasonResponse, io.realm.InterfaceC1636z0
    /* JADX INFO: renamed from: Jl */
    public W<FastPassNonStandardV3> getNonStandard() {
        this.c.e().i();
        W<FastPassNonStandardV3> w = this.d;
        if (w != null) {
            return w;
        }
        W<FastPassNonStandardV3> w2 = new W<>(FastPassNonStandardV3.class, this.c.f().G(this.b.e), this.c.e());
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
        J<FastPassUpdateReasonResponse> j = new J<>(this);
        this.c = j;
        j.m(dVar.e());
        this.c.n(dVar.f());
        this.c.j(dVar.b());
        this.c.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassUpdateReasonResponse, io.realm.InterfaceC1636z0
    public void nc(W<FastPassNonStandardV3> w) {
        int i = 0;
        if (this.c.g()) {
            if (!this.c.c() || this.c.d().contains("nonStandard")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.c.e();
                W<FastPassNonStandardV3> w2 = new W<>();
                for (FastPassNonStandardV3 fastPassNonStandardV3 : w) {
                    if (fastPassNonStandardV3 == null || AbstractC1490c0.Wm(fastPassNonStandardV3)) {
                        w2.add(fastPassNonStandardV3);
                    } else {
                        w2.add((FastPassNonStandardV3) m.Z0(fastPassNonStandardV3, new EnumC1610u[0]));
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
                Z z = (FastPassNonStandardV3) w.get(i);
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
            Z z2 = (FastPassNonStandardV3) w.get(i);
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
