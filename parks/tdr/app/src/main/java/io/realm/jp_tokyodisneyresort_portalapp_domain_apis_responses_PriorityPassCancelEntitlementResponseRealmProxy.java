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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassCancelEntitlementResponse;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassSelectionTime;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassCancelEntitlementResponseRealmProxy extends PriorityPassCancelEntitlementResponse implements io.realm.internal.o, InterfaceC1479a1 {
    private static final OsObjectSchemaInfo e = en();
    private a b;
    private J<PriorityPassCancelEntitlementResponse> c;
    private W<PriorityPassSelectionTime> d;

    static final class a extends io.realm.internal.c {
        long e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.e = a("ticketsSelectionTime", "ticketsSelectionTime", osSchemaInfo.b("PriorityPassCancelEntitlementResponse"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).e = ((a) cVar).e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassCancelEntitlementResponseRealmProxy() {
        this.c.k();
    }

    public static PriorityPassCancelEntitlementResponse an(M m, a aVar, PriorityPassCancelEntitlementResponse priorityPassCancelEntitlementResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(priorityPassCancelEntitlementResponse);
        if (z3 != null) {
            return (PriorityPassCancelEntitlementResponse) z3;
        }
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassCancelEntitlementResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_prioritypasscancelentitlementresponserealmproxyKn = kn(m, new OsObjectBuilder(m.n1(PriorityPassCancelEntitlementResponse.class), set).o1());
        map.put(priorityPassCancelEntitlementResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_prioritypasscancelentitlementresponserealmproxyKn);
        W<PriorityPassSelectionTime> ticketsSelectionTime = priorityPassCancelEntitlementResponse.getTicketsSelectionTime();
        if (ticketsSelectionTime != null) {
            W<PriorityPassSelectionTime> ticketsSelectionTime2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_prioritypasscancelentitlementresponserealmproxyKn.getTicketsSelectionTime();
            ticketsSelectionTime2.clear();
            int i = 0;
            while (i < ticketsSelectionTime.size()) {
                PriorityPassSelectionTime priorityPassSelectionTime = ticketsSelectionTime.get(i);
                PriorityPassSelectionTime priorityPassSelectionTime2 = (PriorityPassSelectionTime) map.get(priorityPassSelectionTime);
                if (priorityPassSelectionTime2 != null) {
                    ticketsSelectionTime2.add(priorityPassSelectionTime2);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    ticketsSelectionTime2.add(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.in(m2, (jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.a) m.Y().h(PriorityPassSelectionTime.class), priorityPassSelectionTime, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_prioritypasscancelentitlementresponserealmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PriorityPassCancelEntitlementResponse bn(M m, a aVar, PriorityPassCancelEntitlementResponse priorityPassCancelEntitlementResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((priorityPassCancelEntitlementResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassCancelEntitlementResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) priorityPassCancelEntitlementResponse;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return priorityPassCancelEntitlementResponse;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(priorityPassCancelEntitlementResponse);
        return z2 != null ? (PriorityPassCancelEntitlementResponse) z2 : an(m, aVar, priorityPassCancelEntitlementResponse, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PriorityPassCancelEntitlementResponse dn(PriorityPassCancelEntitlementResponse priorityPassCancelEntitlementResponse, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PriorityPassCancelEntitlementResponse priorityPassCancelEntitlementResponse2;
        if (i > i2 || priorityPassCancelEntitlementResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(priorityPassCancelEntitlementResponse);
        if (aVar == null) {
            priorityPassCancelEntitlementResponse2 = new PriorityPassCancelEntitlementResponse();
            map.put(priorityPassCancelEntitlementResponse, new io.realm.internal.o.a<>(i, priorityPassCancelEntitlementResponse2));
        } else {
            if (i >= aVar.a) {
                return (PriorityPassCancelEntitlementResponse) aVar.b;
            }
            PriorityPassCancelEntitlementResponse priorityPassCancelEntitlementResponse3 = (PriorityPassCancelEntitlementResponse) aVar.b;
            aVar.a = i;
            priorityPassCancelEntitlementResponse2 = priorityPassCancelEntitlementResponse3;
        }
        if (i == i2) {
            priorityPassCancelEntitlementResponse2.w1(null);
            return priorityPassCancelEntitlementResponse2;
        }
        W<PriorityPassSelectionTime> ticketsSelectionTime = priorityPassCancelEntitlementResponse.getTicketsSelectionTime();
        W<PriorityPassSelectionTime> w = new W<>();
        priorityPassCancelEntitlementResponse2.w1(w);
        int i3 = i + 1;
        int size = ticketsSelectionTime.size();
        for (int i4 = 0; i4 < size; i4++) {
            w.add(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.kn(ticketsSelectionTime.get(i4), i3, i2, map));
        }
        return priorityPassCancelEntitlementResponse2;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PriorityPassCancelEntitlementResponse", false, 1, 0);
        bVar.a("", "ticketsSelectionTime", RealmFieldType.LIST, "PriorityPassSelectionTime");
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, PriorityPassCancelEntitlementResponse priorityPassCancelEntitlementResponse, Map<Z, Long> map) {
        if ((priorityPassCancelEntitlementResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassCancelEntitlementResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) priorityPassCancelEntitlementResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PriorityPassCancelEntitlementResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PriorityPassCancelEntitlementResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(priorityPassCancelEntitlementResponse, Long.valueOf(jCreateRow));
        W<PriorityPassSelectionTime> ticketsSelectionTime = priorityPassCancelEntitlementResponse.getTicketsSelectionTime();
        if (ticketsSelectionTime != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
            for (PriorityPassSelectionTime priorityPassSelectionTime : ticketsSelectionTime) {
                Long lValueOf = map.get(priorityPassSelectionTime);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.nn(m, priorityPassSelectionTime, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PriorityPassCancelEntitlementResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PriorityPassCancelEntitlementResponse.class);
        while (it.hasNext()) {
            PriorityPassCancelEntitlementResponse priorityPassCancelEntitlementResponse = (PriorityPassCancelEntitlementResponse) it.next();
            if (!map.containsKey(priorityPassCancelEntitlementResponse)) {
                if ((priorityPassCancelEntitlementResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassCancelEntitlementResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) priorityPassCancelEntitlementResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(priorityPassCancelEntitlementResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(priorityPassCancelEntitlementResponse, Long.valueOf(jCreateRow));
                W<PriorityPassSelectionTime> ticketsSelectionTime = priorityPassCancelEntitlementResponse.getTicketsSelectionTime();
                if (ticketsSelectionTime != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                    for (PriorityPassSelectionTime priorityPassSelectionTime : ticketsSelectionTime) {
                        Long lValueOf = map.get(priorityPassSelectionTime);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.nn(m, priorityPassSelectionTime, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, PriorityPassCancelEntitlementResponse priorityPassCancelEntitlementResponse, Map<Z, Long> map) {
        if ((priorityPassCancelEntitlementResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassCancelEntitlementResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) priorityPassCancelEntitlementResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PriorityPassCancelEntitlementResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PriorityPassCancelEntitlementResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(priorityPassCancelEntitlementResponse, Long.valueOf(jCreateRow));
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
        W<PriorityPassSelectionTime> ticketsSelectionTime = priorityPassCancelEntitlementResponse.getTicketsSelectionTime();
        if (ticketsSelectionTime == null || ticketsSelectionTime.size() != osList.Y()) {
            osList.K();
            if (ticketsSelectionTime != null) {
                for (PriorityPassSelectionTime priorityPassSelectionTime : ticketsSelectionTime) {
                    Long lValueOf = map.get(priorityPassSelectionTime);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.pn(m, priorityPassSelectionTime, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = ticketsSelectionTime.size();
            for (int i = 0; i < size; i++) {
                PriorityPassSelectionTime priorityPassSelectionTime2 = ticketsSelectionTime.get(i);
                Long lValueOf2 = map.get(priorityPassSelectionTime2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.pn(m, priorityPassSelectionTime2, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PriorityPassCancelEntitlementResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PriorityPassCancelEntitlementResponse.class);
        while (it.hasNext()) {
            PriorityPassCancelEntitlementResponse priorityPassCancelEntitlementResponse = (PriorityPassCancelEntitlementResponse) it.next();
            if (!map.containsKey(priorityPassCancelEntitlementResponse)) {
                if ((priorityPassCancelEntitlementResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassCancelEntitlementResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) priorityPassCancelEntitlementResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(priorityPassCancelEntitlementResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(priorityPassCancelEntitlementResponse, Long.valueOf(jCreateRow));
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                W<PriorityPassSelectionTime> ticketsSelectionTime = priorityPassCancelEntitlementResponse.getTicketsSelectionTime();
                if (ticketsSelectionTime == null || ticketsSelectionTime.size() != osList.Y()) {
                    osList.K();
                    if (ticketsSelectionTime != null) {
                        for (PriorityPassSelectionTime priorityPassSelectionTime : ticketsSelectionTime) {
                            Long lValueOf = map.get(priorityPassSelectionTime);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.pn(m, priorityPassSelectionTime, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = ticketsSelectionTime.size();
                    for (int i = 0; i < size; i++) {
                        PriorityPassSelectionTime priorityPassSelectionTime2 = ticketsSelectionTime.get(i);
                        Long lValueOf2 = map.get(priorityPassSelectionTime2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.pn(m, priorityPassSelectionTime2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassCancelEntitlementResponseRealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PriorityPassCancelEntitlementResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassCancelEntitlementResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_prioritypasscancelentitlementresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassCancelEntitlementResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_prioritypasscancelentitlementresponserealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassCancelEntitlementResponse, io.realm.InterfaceC1479a1
    /* JADX INFO: renamed from: A1 */
    public W<PriorityPassSelectionTime> getTicketsSelectionTime() {
        this.c.e().i();
        W<PriorityPassSelectionTime> w = this.d;
        if (w != null) {
            return w;
        }
        W<PriorityPassSelectionTime> w2 = new W<>(PriorityPassSelectionTime.class, this.c.f().G(this.b.e), this.c.e());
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
        J<PriorityPassCancelEntitlementResponse> j = new J<>(this);
        this.c = j;
        j.m(dVar.e());
        this.c.n(dVar.f());
        this.c.j(dVar.b());
        this.c.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassCancelEntitlementResponse, io.realm.InterfaceC1479a1
    public void w1(W<PriorityPassSelectionTime> w) {
        int i = 0;
        if (this.c.g()) {
            if (!this.c.c() || this.c.d().contains("ticketsSelectionTime")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.c.e();
                W<PriorityPassSelectionTime> w2 = new W<>();
                for (PriorityPassSelectionTime priorityPassSelectionTime : w) {
                    if (priorityPassSelectionTime == null || AbstractC1490c0.Wm(priorityPassSelectionTime)) {
                        w2.add(priorityPassSelectionTime);
                    } else {
                        w2.add((PriorityPassSelectionTime) m.Z0(priorityPassSelectionTime, new EnumC1610u[0]));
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
                Z z = (PriorityPassSelectionTime) w.get(i);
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
            Z z2 = (PriorityPassSelectionTime) w.get(i);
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
