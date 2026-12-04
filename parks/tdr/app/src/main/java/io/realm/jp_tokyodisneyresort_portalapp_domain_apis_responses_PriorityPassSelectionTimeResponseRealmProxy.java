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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassSelectionTimeResponse;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassSelectionTime;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassSelectionTimeResponseRealmProxy extends PriorityPassSelectionTimeResponse implements io.realm.internal.o, InterfaceC1491c1 {
    private static final OsObjectSchemaInfo g = fn();
    private a c;
    private J<PriorityPassSelectionTimeResponse> d;
    private W<PriorityPassSelectionTime> e;
    private W<RealmString> f;

    static final class a extends io.realm.internal.c {
        long e;
        long f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PriorityPassSelectionTimeResponse");
            this.e = a("ticketsSelectionTime", "ticketsSelectionTime", osObjectSchemaInfoB);
            this.f = a("restrictedTicketNoList", "restrictedTicketNoList", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassSelectionTimeResponseRealmProxy() {
        this.d.k();
    }

    public static PriorityPassSelectionTimeResponse bn(M m, a aVar, PriorityPassSelectionTimeResponse priorityPassSelectionTimeResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(priorityPassSelectionTimeResponse);
        if (oVar != null) {
            return (PriorityPassSelectionTimeResponse) oVar;
        }
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassSelectionTimeResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_prioritypassselectiontimeresponserealmproxyLn = ln(m, new OsObjectBuilder(m.n1(PriorityPassSelectionTimeResponse.class), set).o1());
        map.put(priorityPassSelectionTimeResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_prioritypassselectiontimeresponserealmproxyLn);
        W<PriorityPassSelectionTime> ticketsSelectionTime = priorityPassSelectionTimeResponse.getTicketsSelectionTime();
        if (ticketsSelectionTime != null) {
            W<PriorityPassSelectionTime> ticketsSelectionTime2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_prioritypassselectiontimeresponserealmproxyLn.getTicketsSelectionTime();
            ticketsSelectionTime2.clear();
            for (int i = 0; i < ticketsSelectionTime.size(); i++) {
                PriorityPassSelectionTime priorityPassSelectionTime = ticketsSelectionTime.get(i);
                PriorityPassSelectionTime priorityPassSelectionTime2 = (PriorityPassSelectionTime) map.get(priorityPassSelectionTime);
                if (priorityPassSelectionTime2 != null) {
                    ticketsSelectionTime2.add(priorityPassSelectionTime2);
                } else {
                    ticketsSelectionTime2.add(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.in(m, (jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.a) m.Y().h(PriorityPassSelectionTime.class), priorityPassSelectionTime, z, map, set));
                }
            }
        }
        W<RealmString> restrictedTicketNoList = priorityPassSelectionTimeResponse.getRestrictedTicketNoList();
        if (restrictedTicketNoList != null) {
            W<RealmString> restrictedTicketNoList2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_prioritypassselectiontimeresponserealmproxyLn.getRestrictedTicketNoList();
            restrictedTicketNoList2.clear();
            for (int i2 = 0; i2 < restrictedTicketNoList.size(); i2++) {
                RealmString realmString = restrictedTicketNoList.get(i2);
                RealmString realmString2 = (RealmString) map.get(realmString);
                if (realmString2 != null) {
                    restrictedTicketNoList2.add(realmString2);
                } else {
                    restrictedTicketNoList2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m.Y().h(RealmString.class), realmString, z, map, set));
                }
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_prioritypassselectiontimeresponserealmproxyLn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PriorityPassSelectionTimeResponse cn(M m, a aVar, PriorityPassSelectionTimeResponse priorityPassSelectionTimeResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((priorityPassSelectionTimeResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassSelectionTimeResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) priorityPassSelectionTimeResponse;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return priorityPassSelectionTimeResponse;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(priorityPassSelectionTimeResponse);
        return z2 != null ? (PriorityPassSelectionTimeResponse) z2 : bn(m, aVar, priorityPassSelectionTimeResponse, z, map, set);
    }

    public static a dn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PriorityPassSelectionTimeResponse en(PriorityPassSelectionTimeResponse priorityPassSelectionTimeResponse, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PriorityPassSelectionTimeResponse priorityPassSelectionTimeResponse2;
        if (i > i2 || priorityPassSelectionTimeResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(priorityPassSelectionTimeResponse);
        if (aVar == null) {
            priorityPassSelectionTimeResponse2 = new PriorityPassSelectionTimeResponse();
            map.put(priorityPassSelectionTimeResponse, new io.realm.internal.o.a<>(i, priorityPassSelectionTimeResponse2));
        } else {
            if (i >= aVar.a) {
                return (PriorityPassSelectionTimeResponse) aVar.b;
            }
            PriorityPassSelectionTimeResponse priorityPassSelectionTimeResponse3 = (PriorityPassSelectionTimeResponse) aVar.b;
            aVar.a = i;
            priorityPassSelectionTimeResponse2 = priorityPassSelectionTimeResponse3;
        }
        if (i == i2) {
            priorityPassSelectionTimeResponse2.w1(null);
        } else {
            W<PriorityPassSelectionTime> ticketsSelectionTime = priorityPassSelectionTimeResponse.getTicketsSelectionTime();
            W<PriorityPassSelectionTime> w = new W<>();
            priorityPassSelectionTimeResponse2.w1(w);
            int i3 = i + 1;
            int size = ticketsSelectionTime.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.kn(ticketsSelectionTime.get(i4), i3, i2, map));
            }
        }
        if (i == i2) {
            priorityPassSelectionTimeResponse2.Pd(null);
            return priorityPassSelectionTimeResponse2;
        }
        W<RealmString> restrictedTicketNoList = priorityPassSelectionTimeResponse.getRestrictedTicketNoList();
        W<RealmString> w2 = new W<>();
        priorityPassSelectionTimeResponse2.Pd(w2);
        int i9 = i + 1;
        int size2 = restrictedTicketNoList.size();
        for (int i10 = 0; i10 < size2; i10++) {
            w2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(restrictedTicketNoList.get(i10), i9, i2, map));
        }
        return priorityPassSelectionTimeResponse2;
    }

    private static OsObjectSchemaInfo fn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PriorityPassSelectionTimeResponse", false, 2, 0);
        RealmFieldType realmFieldType = RealmFieldType.LIST;
        bVar.a("", "ticketsSelectionTime", realmFieldType, "PriorityPassSelectionTime");
        bVar.a("", "restrictedTicketNoList", realmFieldType, "RealmString");
        return bVar.d();
    }

    public static OsObjectSchemaInfo gn() {
        return g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, PriorityPassSelectionTimeResponse priorityPassSelectionTimeResponse, Map<Z, Long> map) {
        if ((priorityPassSelectionTimeResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassSelectionTimeResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) priorityPassSelectionTimeResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PriorityPassSelectionTimeResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PriorityPassSelectionTimeResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(priorityPassSelectionTimeResponse, Long.valueOf(jCreateRow));
        W<PriorityPassSelectionTime> ticketsSelectionTime = priorityPassSelectionTimeResponse.getTicketsSelectionTime();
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
        W<RealmString> restrictedTicketNoList = priorityPassSelectionTimeResponse.getRestrictedTicketNoList();
        if (restrictedTicketNoList != null) {
            OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.f);
            for (RealmString realmString : restrictedTicketNoList) {
                Long lValueOf2 = map.get(realmString);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString, map));
                }
                osList2.k(lValueOf2.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PriorityPassSelectionTimeResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PriorityPassSelectionTimeResponse.class);
        while (it.hasNext()) {
            PriorityPassSelectionTimeResponse priorityPassSelectionTimeResponse = (PriorityPassSelectionTimeResponse) it.next();
            if (!map.containsKey(priorityPassSelectionTimeResponse)) {
                if ((priorityPassSelectionTimeResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassSelectionTimeResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) priorityPassSelectionTimeResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(priorityPassSelectionTimeResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(priorityPassSelectionTimeResponse, Long.valueOf(jCreateRow));
                W<PriorityPassSelectionTime> ticketsSelectionTime = priorityPassSelectionTimeResponse.getTicketsSelectionTime();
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
                W<RealmString> restrictedTicketNoList = priorityPassSelectionTimeResponse.getRestrictedTicketNoList();
                if (restrictedTicketNoList != null) {
                    OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.f);
                    for (RealmString realmString : restrictedTicketNoList) {
                        Long lValueOf2 = map.get(realmString);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString, map));
                        }
                        osList2.k(lValueOf2.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, PriorityPassSelectionTimeResponse priorityPassSelectionTimeResponse, Map<Z, Long> map) {
        if ((priorityPassSelectionTimeResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassSelectionTimeResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) priorityPassSelectionTimeResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PriorityPassSelectionTimeResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PriorityPassSelectionTimeResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(priorityPassSelectionTimeResponse, Long.valueOf(jCreateRow));
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
        W<PriorityPassSelectionTime> ticketsSelectionTime = priorityPassSelectionTimeResponse.getTicketsSelectionTime();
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
        OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.f);
        W<RealmString> restrictedTicketNoList = priorityPassSelectionTimeResponse.getRestrictedTicketNoList();
        if (restrictedTicketNoList == null || restrictedTicketNoList.size() != osList2.Y()) {
            osList2.K();
            if (restrictedTicketNoList != null) {
                for (RealmString realmString : restrictedTicketNoList) {
                    Long lValueOf3 = map.get(realmString);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString, map));
                    }
                    osList2.k(lValueOf3.longValue());
                }
            }
        } else {
            int size2 = restrictedTicketNoList.size();
            for (int i2 = 0; i2 < size2; i2++) {
                RealmString realmString2 = restrictedTicketNoList.get(i2);
                Long lValueOf4 = map.get(realmString2);
                if (lValueOf4 == null) {
                    lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString2, map));
                }
                osList2.V(i2, lValueOf4.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PriorityPassSelectionTimeResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PriorityPassSelectionTimeResponse.class);
        while (it.hasNext()) {
            PriorityPassSelectionTimeResponse priorityPassSelectionTimeResponse = (PriorityPassSelectionTimeResponse) it.next();
            if (!map.containsKey(priorityPassSelectionTimeResponse)) {
                if ((priorityPassSelectionTimeResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassSelectionTimeResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) priorityPassSelectionTimeResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(priorityPassSelectionTimeResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(priorityPassSelectionTimeResponse, Long.valueOf(jCreateRow));
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                W<PriorityPassSelectionTime> ticketsSelectionTime = priorityPassSelectionTimeResponse.getTicketsSelectionTime();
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
                OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.f);
                W<RealmString> restrictedTicketNoList = priorityPassSelectionTimeResponse.getRestrictedTicketNoList();
                if (restrictedTicketNoList == null || restrictedTicketNoList.size() != osList2.Y()) {
                    osList2.K();
                    if (restrictedTicketNoList != null) {
                        for (RealmString realmString : restrictedTicketNoList) {
                            Long lValueOf3 = map.get(realmString);
                            if (lValueOf3 == null) {
                                lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString, map));
                            }
                            osList2.k(lValueOf3.longValue());
                        }
                    }
                } else {
                    int size2 = restrictedTicketNoList.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        RealmString realmString2 = restrictedTicketNoList.get(i2);
                        Long lValueOf4 = map.get(realmString2);
                        if (lValueOf4 == null) {
                            lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString2, map));
                        }
                        osList2.V(i2, lValueOf4.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassSelectionTimeResponseRealmProxy ln(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PriorityPassSelectionTimeResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassSelectionTimeResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_prioritypassselectiontimeresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassSelectionTimeResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_prioritypassselectiontimeresponserealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassSelectionTimeResponse, io.realm.InterfaceC1491c1
    /* JADX INFO: renamed from: A1 */
    public W<PriorityPassSelectionTime> getTicketsSelectionTime() {
        this.d.e().i();
        W<PriorityPassSelectionTime> w = this.e;
        if (w != null) {
            return w;
        }
        W<PriorityPassSelectionTime> w2 = new W<>(PriorityPassSelectionTime.class, this.d.f().G(this.c.e), this.d.e());
        this.e = w2;
        return w2;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.d != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.c = (a) dVar.c();
        J<PriorityPassSelectionTimeResponse> j = new J<>(this);
        this.d = j;
        j.m(dVar.e());
        this.d.n(dVar.f());
        this.d.j(dVar.b());
        this.d.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassSelectionTimeResponse, io.realm.InterfaceC1491c1
    public void Pd(W<RealmString> w) {
        int i = 0;
        if (this.d.g()) {
            if (!this.d.c() || this.d.d().contains("restrictedTicketNoList")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.d.e();
                W<RealmString> w2 = new W<>();
                for (RealmString realmString : w) {
                    if (realmString == null || AbstractC1490c0.Wm(realmString)) {
                        w2.add(realmString);
                    } else {
                        w2.add((RealmString) m.Z0(realmString, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.d.e().i();
        OsList osListG = this.d.f().G(this.c.f);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.d.b(z);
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
            Z z2 = (RealmString) w.get(i);
            this.d.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassSelectionTimeResponse, io.realm.InterfaceC1491c1
    /* JADX INFO: renamed from: t8 */
    public W<RealmString> getRestrictedTicketNoList() {
        this.d.e().i();
        W<RealmString> w = this.f;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.d.f().G(this.c.f), this.d.e());
        this.f = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassSelectionTimeResponse, io.realm.InterfaceC1491c1
    public void w1(W<PriorityPassSelectionTime> w) {
        int i = 0;
        if (this.d.g()) {
            if (!this.d.c() || this.d.d().contains("ticketsSelectionTime")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.d.e();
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
        this.d.e().i();
        OsList osListG = this.d.f().G(this.c.e);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (PriorityPassSelectionTime) w.get(i);
                this.d.b(z);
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
            this.d.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.d;
    }
}
