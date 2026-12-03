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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionSelectionTimeResponse;
import jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionSelectionTime;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionSelectionTimeResponseRealmProxy extends SbpAttractionSelectionTimeResponse implements io.realm.internal.o, InterfaceC1552j1 {
    private static final OsObjectSchemaInfo e = en();
    private a b;
    private J<SbpAttractionSelectionTimeResponse> c;
    private W<SbpAttractionSelectionTime> d;

    static final class a extends io.realm.internal.c {
        long e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.e = a("ticketsSelectionTime", "ticketsSelectionTime", osSchemaInfo.b("SbpAttractionSelectionTimeResponse"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).e = ((a) cVar).e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionSelectionTimeResponseRealmProxy() {
        this.c.k();
    }

    public static SbpAttractionSelectionTimeResponse an(M m, a aVar, SbpAttractionSelectionTimeResponse sbpAttractionSelectionTimeResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(sbpAttractionSelectionTimeResponse);
        if (z3 != null) {
            return (SbpAttractionSelectionTimeResponse) z3;
        }
        jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionSelectionTimeResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_sbpattractionselectiontimeresponserealmproxyKn = kn(m, new OsObjectBuilder(m.n1(SbpAttractionSelectionTimeResponse.class), set).o1());
        map.put(sbpAttractionSelectionTimeResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_sbpattractionselectiontimeresponserealmproxyKn);
        W<SbpAttractionSelectionTime> ticketsSelectionTime = sbpAttractionSelectionTimeResponse.getTicketsSelectionTime();
        if (ticketsSelectionTime != null) {
            W<SbpAttractionSelectionTime> ticketsSelectionTime2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_sbpattractionselectiontimeresponserealmproxyKn.getTicketsSelectionTime();
            ticketsSelectionTime2.clear();
            int i = 0;
            while (i < ticketsSelectionTime.size()) {
                SbpAttractionSelectionTime sbpAttractionSelectionTime = ticketsSelectionTime.get(i);
                SbpAttractionSelectionTime sbpAttractionSelectionTime2 = (SbpAttractionSelectionTime) map.get(sbpAttractionSelectionTime);
                if (sbpAttractionSelectionTime2 != null) {
                    ticketsSelectionTime2.add(sbpAttractionSelectionTime2);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    ticketsSelectionTime2.add(jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionSelectionTimeRealmProxy.kn(m2, (jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionSelectionTimeRealmProxy.a) m.Y().h(SbpAttractionSelectionTime.class), sbpAttractionSelectionTime, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_sbpattractionselectiontimeresponserealmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SbpAttractionSelectionTimeResponse bn(M m, a aVar, SbpAttractionSelectionTimeResponse sbpAttractionSelectionTimeResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((sbpAttractionSelectionTimeResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(sbpAttractionSelectionTimeResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) sbpAttractionSelectionTimeResponse;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return sbpAttractionSelectionTimeResponse;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(sbpAttractionSelectionTimeResponse);
        return z2 != null ? (SbpAttractionSelectionTimeResponse) z2 : an(m, aVar, sbpAttractionSelectionTimeResponse, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SbpAttractionSelectionTimeResponse dn(SbpAttractionSelectionTimeResponse sbpAttractionSelectionTimeResponse, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        SbpAttractionSelectionTimeResponse sbpAttractionSelectionTimeResponse2;
        if (i > i2 || sbpAttractionSelectionTimeResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(sbpAttractionSelectionTimeResponse);
        if (aVar == null) {
            sbpAttractionSelectionTimeResponse2 = new SbpAttractionSelectionTimeResponse();
            map.put(sbpAttractionSelectionTimeResponse, new io.realm.internal.o.a<>(i, sbpAttractionSelectionTimeResponse2));
        } else {
            if (i >= aVar.a) {
                return (SbpAttractionSelectionTimeResponse) aVar.b;
            }
            SbpAttractionSelectionTimeResponse sbpAttractionSelectionTimeResponse3 = (SbpAttractionSelectionTimeResponse) aVar.b;
            aVar.a = i;
            sbpAttractionSelectionTimeResponse2 = sbpAttractionSelectionTimeResponse3;
        }
        if (i == i2) {
            sbpAttractionSelectionTimeResponse2.w1(null);
            return sbpAttractionSelectionTimeResponse2;
        }
        W<SbpAttractionSelectionTime> ticketsSelectionTime = sbpAttractionSelectionTimeResponse.getTicketsSelectionTime();
        W<SbpAttractionSelectionTime> w = new W<>();
        sbpAttractionSelectionTimeResponse2.w1(w);
        int i3 = i + 1;
        int size = ticketsSelectionTime.size();
        for (int i4 = 0; i4 < size; i4++) {
            w.add(jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionSelectionTimeRealmProxy.mn(ticketsSelectionTime.get(i4), i3, i2, map));
        }
        return sbpAttractionSelectionTimeResponse2;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "SbpAttractionSelectionTimeResponse", false, 1, 0);
        bVar.a("", "ticketsSelectionTime", RealmFieldType.LIST, "SbpAttractionSelectionTime");
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, SbpAttractionSelectionTimeResponse sbpAttractionSelectionTimeResponse, Map<Z, Long> map) {
        if ((sbpAttractionSelectionTimeResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(sbpAttractionSelectionTimeResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) sbpAttractionSelectionTimeResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(SbpAttractionSelectionTimeResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SbpAttractionSelectionTimeResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(sbpAttractionSelectionTimeResponse, Long.valueOf(jCreateRow));
        W<SbpAttractionSelectionTime> ticketsSelectionTime = sbpAttractionSelectionTimeResponse.getTicketsSelectionTime();
        if (ticketsSelectionTime != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
            for (SbpAttractionSelectionTime sbpAttractionSelectionTime : ticketsSelectionTime) {
                Long lValueOf = map.get(sbpAttractionSelectionTime);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionSelectionTimeRealmProxy.pn(m, sbpAttractionSelectionTime, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(SbpAttractionSelectionTimeResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SbpAttractionSelectionTimeResponse.class);
        while (it.hasNext()) {
            SbpAttractionSelectionTimeResponse sbpAttractionSelectionTimeResponse = (SbpAttractionSelectionTimeResponse) it.next();
            if (!map.containsKey(sbpAttractionSelectionTimeResponse)) {
                if ((sbpAttractionSelectionTimeResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(sbpAttractionSelectionTimeResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) sbpAttractionSelectionTimeResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(sbpAttractionSelectionTimeResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(sbpAttractionSelectionTimeResponse, Long.valueOf(jCreateRow));
                W<SbpAttractionSelectionTime> ticketsSelectionTime = sbpAttractionSelectionTimeResponse.getTicketsSelectionTime();
                if (ticketsSelectionTime != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                    for (SbpAttractionSelectionTime sbpAttractionSelectionTime : ticketsSelectionTime) {
                        Long lValueOf = map.get(sbpAttractionSelectionTime);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionSelectionTimeRealmProxy.pn(m, sbpAttractionSelectionTime, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, SbpAttractionSelectionTimeResponse sbpAttractionSelectionTimeResponse, Map<Z, Long> map) {
        if ((sbpAttractionSelectionTimeResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(sbpAttractionSelectionTimeResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) sbpAttractionSelectionTimeResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(SbpAttractionSelectionTimeResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SbpAttractionSelectionTimeResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(sbpAttractionSelectionTimeResponse, Long.valueOf(jCreateRow));
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
        W<SbpAttractionSelectionTime> ticketsSelectionTime = sbpAttractionSelectionTimeResponse.getTicketsSelectionTime();
        if (ticketsSelectionTime == null || ticketsSelectionTime.size() != osList.Y()) {
            osList.K();
            if (ticketsSelectionTime != null) {
                for (SbpAttractionSelectionTime sbpAttractionSelectionTime : ticketsSelectionTime) {
                    Long lValueOf = map.get(sbpAttractionSelectionTime);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionSelectionTimeRealmProxy.rn(m, sbpAttractionSelectionTime, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = ticketsSelectionTime.size();
            for (int i = 0; i < size; i++) {
                SbpAttractionSelectionTime sbpAttractionSelectionTime2 = ticketsSelectionTime.get(i);
                Long lValueOf2 = map.get(sbpAttractionSelectionTime2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionSelectionTimeRealmProxy.rn(m, sbpAttractionSelectionTime2, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(SbpAttractionSelectionTimeResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SbpAttractionSelectionTimeResponse.class);
        while (it.hasNext()) {
            SbpAttractionSelectionTimeResponse sbpAttractionSelectionTimeResponse = (SbpAttractionSelectionTimeResponse) it.next();
            if (!map.containsKey(sbpAttractionSelectionTimeResponse)) {
                if ((sbpAttractionSelectionTimeResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(sbpAttractionSelectionTimeResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) sbpAttractionSelectionTimeResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(sbpAttractionSelectionTimeResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(sbpAttractionSelectionTimeResponse, Long.valueOf(jCreateRow));
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                W<SbpAttractionSelectionTime> ticketsSelectionTime = sbpAttractionSelectionTimeResponse.getTicketsSelectionTime();
                if (ticketsSelectionTime == null || ticketsSelectionTime.size() != osList.Y()) {
                    osList.K();
                    if (ticketsSelectionTime != null) {
                        for (SbpAttractionSelectionTime sbpAttractionSelectionTime : ticketsSelectionTime) {
                            Long lValueOf = map.get(sbpAttractionSelectionTime);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionSelectionTimeRealmProxy.rn(m, sbpAttractionSelectionTime, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = ticketsSelectionTime.size();
                    for (int i = 0; i < size; i++) {
                        SbpAttractionSelectionTime sbpAttractionSelectionTime2 = ticketsSelectionTime.get(i);
                        Long lValueOf2 = map.get(sbpAttractionSelectionTime2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionSelectionTimeRealmProxy.rn(m, sbpAttractionSelectionTime2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionSelectionTimeResponseRealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(SbpAttractionSelectionTimeResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionSelectionTimeResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_sbpattractionselectiontimeresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionSelectionTimeResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_sbpattractionselectiontimeresponserealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionSelectionTimeResponse, io.realm.InterfaceC1552j1
    /* JADX INFO: renamed from: A1 */
    public W<SbpAttractionSelectionTime> getTicketsSelectionTime() {
        this.c.e().i();
        W<SbpAttractionSelectionTime> w = this.d;
        if (w != null) {
            return w;
        }
        W<SbpAttractionSelectionTime> w2 = new W<>(SbpAttractionSelectionTime.class, this.c.f().G(this.b.e), this.c.e());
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
        J<SbpAttractionSelectionTimeResponse> j = new J<>(this);
        this.c = j;
        j.m(dVar.e());
        this.c.n(dVar.f());
        this.c.j(dVar.b());
        this.c.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionSelectionTimeResponse, io.realm.InterfaceC1552j1
    public void w1(W<SbpAttractionSelectionTime> w) {
        int i = 0;
        if (this.c.g()) {
            if (!this.c.c() || this.c.d().contains("ticketsSelectionTime")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.c.e();
                W<SbpAttractionSelectionTime> w2 = new W<>();
                for (SbpAttractionSelectionTime sbpAttractionSelectionTime : w) {
                    if (sbpAttractionSelectionTime == null || AbstractC1490c0.Wm(sbpAttractionSelectionTime)) {
                        w2.add(sbpAttractionSelectionTime);
                    } else {
                        w2.add((SbpAttractionSelectionTime) m.Z0(sbpAttractionSelectionTime, new EnumC1610u[0]));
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
                Z z = (SbpAttractionSelectionTime) w.get(i);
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
            Z z2 = (SbpAttractionSelectionTime) w.get(i);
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
