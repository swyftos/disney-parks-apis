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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionCancelEntitlementResponse;
import jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionSelectionTime;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionCancelEntitlementResponseRealmProxy extends SbpAttractionCancelEntitlementResponse implements io.realm.internal.o, InterfaceC1521h1 {
    private static final OsObjectSchemaInfo e = en();
    private a b;
    private J<SbpAttractionCancelEntitlementResponse> c;
    private W<SbpAttractionSelectionTime> d;

    static final class a extends io.realm.internal.c {
        long e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.e = a("ticketsSelectionTime", "ticketsSelectionTime", osSchemaInfo.b("SbpAttractionCancelEntitlementResponse"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).e = ((a) cVar).e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionCancelEntitlementResponseRealmProxy() {
        this.c.k();
    }

    public static SbpAttractionCancelEntitlementResponse an(M m, a aVar, SbpAttractionCancelEntitlementResponse sbpAttractionCancelEntitlementResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(sbpAttractionCancelEntitlementResponse);
        if (z3 != null) {
            return (SbpAttractionCancelEntitlementResponse) z3;
        }
        jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionCancelEntitlementResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_sbpattractioncancelentitlementresponserealmproxyKn = kn(m, new OsObjectBuilder(m.n1(SbpAttractionCancelEntitlementResponse.class), set).o1());
        map.put(sbpAttractionCancelEntitlementResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_sbpattractioncancelentitlementresponserealmproxyKn);
        W<SbpAttractionSelectionTime> ticketsSelectionTime = sbpAttractionCancelEntitlementResponse.getTicketsSelectionTime();
        if (ticketsSelectionTime != null) {
            W<SbpAttractionSelectionTime> ticketsSelectionTime2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_sbpattractioncancelentitlementresponserealmproxyKn.getTicketsSelectionTime();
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
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_sbpattractioncancelentitlementresponserealmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SbpAttractionCancelEntitlementResponse bn(M m, a aVar, SbpAttractionCancelEntitlementResponse sbpAttractionCancelEntitlementResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((sbpAttractionCancelEntitlementResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(sbpAttractionCancelEntitlementResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) sbpAttractionCancelEntitlementResponse;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return sbpAttractionCancelEntitlementResponse;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(sbpAttractionCancelEntitlementResponse);
        return z2 != null ? (SbpAttractionCancelEntitlementResponse) z2 : an(m, aVar, sbpAttractionCancelEntitlementResponse, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SbpAttractionCancelEntitlementResponse dn(SbpAttractionCancelEntitlementResponse sbpAttractionCancelEntitlementResponse, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        SbpAttractionCancelEntitlementResponse sbpAttractionCancelEntitlementResponse2;
        if (i > i2 || sbpAttractionCancelEntitlementResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(sbpAttractionCancelEntitlementResponse);
        if (aVar == null) {
            sbpAttractionCancelEntitlementResponse2 = new SbpAttractionCancelEntitlementResponse();
            map.put(sbpAttractionCancelEntitlementResponse, new io.realm.internal.o.a<>(i, sbpAttractionCancelEntitlementResponse2));
        } else {
            if (i >= aVar.a) {
                return (SbpAttractionCancelEntitlementResponse) aVar.b;
            }
            SbpAttractionCancelEntitlementResponse sbpAttractionCancelEntitlementResponse3 = (SbpAttractionCancelEntitlementResponse) aVar.b;
            aVar.a = i;
            sbpAttractionCancelEntitlementResponse2 = sbpAttractionCancelEntitlementResponse3;
        }
        if (i == i2) {
            sbpAttractionCancelEntitlementResponse2.w1(null);
            return sbpAttractionCancelEntitlementResponse2;
        }
        W<SbpAttractionSelectionTime> ticketsSelectionTime = sbpAttractionCancelEntitlementResponse.getTicketsSelectionTime();
        W<SbpAttractionSelectionTime> w = new W<>();
        sbpAttractionCancelEntitlementResponse2.w1(w);
        int i3 = i + 1;
        int size = ticketsSelectionTime.size();
        for (int i4 = 0; i4 < size; i4++) {
            w.add(jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionSelectionTimeRealmProxy.mn(ticketsSelectionTime.get(i4), i3, i2, map));
        }
        return sbpAttractionCancelEntitlementResponse2;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "SbpAttractionCancelEntitlementResponse", false, 1, 0);
        bVar.a("", "ticketsSelectionTime", RealmFieldType.LIST, "SbpAttractionSelectionTime");
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, SbpAttractionCancelEntitlementResponse sbpAttractionCancelEntitlementResponse, Map<Z, Long> map) {
        if ((sbpAttractionCancelEntitlementResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(sbpAttractionCancelEntitlementResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) sbpAttractionCancelEntitlementResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(SbpAttractionCancelEntitlementResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SbpAttractionCancelEntitlementResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(sbpAttractionCancelEntitlementResponse, Long.valueOf(jCreateRow));
        W<SbpAttractionSelectionTime> ticketsSelectionTime = sbpAttractionCancelEntitlementResponse.getTicketsSelectionTime();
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
        Table tableN1 = m.n1(SbpAttractionCancelEntitlementResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SbpAttractionCancelEntitlementResponse.class);
        while (it.hasNext()) {
            SbpAttractionCancelEntitlementResponse sbpAttractionCancelEntitlementResponse = (SbpAttractionCancelEntitlementResponse) it.next();
            if (!map.containsKey(sbpAttractionCancelEntitlementResponse)) {
                if ((sbpAttractionCancelEntitlementResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(sbpAttractionCancelEntitlementResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) sbpAttractionCancelEntitlementResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(sbpAttractionCancelEntitlementResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(sbpAttractionCancelEntitlementResponse, Long.valueOf(jCreateRow));
                W<SbpAttractionSelectionTime> ticketsSelectionTime = sbpAttractionCancelEntitlementResponse.getTicketsSelectionTime();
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
    public static long in(M m, SbpAttractionCancelEntitlementResponse sbpAttractionCancelEntitlementResponse, Map<Z, Long> map) {
        if ((sbpAttractionCancelEntitlementResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(sbpAttractionCancelEntitlementResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) sbpAttractionCancelEntitlementResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(SbpAttractionCancelEntitlementResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SbpAttractionCancelEntitlementResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(sbpAttractionCancelEntitlementResponse, Long.valueOf(jCreateRow));
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
        W<SbpAttractionSelectionTime> ticketsSelectionTime = sbpAttractionCancelEntitlementResponse.getTicketsSelectionTime();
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
        Table tableN1 = m.n1(SbpAttractionCancelEntitlementResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SbpAttractionCancelEntitlementResponse.class);
        while (it.hasNext()) {
            SbpAttractionCancelEntitlementResponse sbpAttractionCancelEntitlementResponse = (SbpAttractionCancelEntitlementResponse) it.next();
            if (!map.containsKey(sbpAttractionCancelEntitlementResponse)) {
                if ((sbpAttractionCancelEntitlementResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(sbpAttractionCancelEntitlementResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) sbpAttractionCancelEntitlementResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(sbpAttractionCancelEntitlementResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(sbpAttractionCancelEntitlementResponse, Long.valueOf(jCreateRow));
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                W<SbpAttractionSelectionTime> ticketsSelectionTime = sbpAttractionCancelEntitlementResponse.getTicketsSelectionTime();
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

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionCancelEntitlementResponseRealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(SbpAttractionCancelEntitlementResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionCancelEntitlementResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_sbpattractioncancelentitlementresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionCancelEntitlementResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_sbpattractioncancelentitlementresponserealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionCancelEntitlementResponse, io.realm.InterfaceC1521h1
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
        J<SbpAttractionCancelEntitlementResponse> j = new J<>(this);
        this.c = j;
        j.m(dVar.e());
        this.c.n(dVar.f());
        this.c.j(dVar.b());
        this.c.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionCancelEntitlementResponse, io.realm.InterfaceC1521h1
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
