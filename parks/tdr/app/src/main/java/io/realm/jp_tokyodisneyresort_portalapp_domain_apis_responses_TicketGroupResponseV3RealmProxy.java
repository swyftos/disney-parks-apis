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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.TicketGroupResponseV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_TicketGroupResponseV3RealmProxy extends TicketGroupResponseV3 implements io.realm.internal.o, InterfaceC1588p1 {
    private static final OsObjectSchemaInfo e = en();
    private a b;
    private J<TicketGroupResponseV3> c;
    private W<TicketGroupV3> d;

    static final class a extends io.realm.internal.c {
        long e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.e = a("groups", "groups", osSchemaInfo.b("TicketGroupResponseV3"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).e = ((a) cVar).e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_TicketGroupResponseV3RealmProxy() {
        this.c.k();
    }

    public static TicketGroupResponseV3 an(M m, a aVar, TicketGroupResponseV3 ticketGroupResponseV3, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(ticketGroupResponseV3);
        if (z3 != null) {
            return (TicketGroupResponseV3) z3;
        }
        jp_tokyodisneyresort_portalapp_domain_apis_responses_TicketGroupResponseV3RealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_ticketgroupresponsev3realmproxyKn = kn(m, new OsObjectBuilder(m.n1(TicketGroupResponseV3.class), set).o1());
        map.put(ticketGroupResponseV3, jp_tokyodisneyresort_portalapp_domain_apis_responses_ticketgroupresponsev3realmproxyKn);
        W<TicketGroupV3> groups = ticketGroupResponseV3.getGroups();
        if (groups != null) {
            W<TicketGroupV3> groups2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_ticketgroupresponsev3realmproxyKn.getGroups();
            groups2.clear();
            int i = 0;
            while (i < groups.size()) {
                TicketGroupV3 ticketGroupV3 = groups.get(i);
                TicketGroupV3 ticketGroupV4 = (TicketGroupV3) map.get(ticketGroupV3);
                if (ticketGroupV4 != null) {
                    groups2.add(ticketGroupV4);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    groups2.add(jp_tokyodisneyresort_portalapp_domain_data_TicketGroupV3RealmProxy.en(m2, (jp_tokyodisneyresort_portalapp_domain_data_TicketGroupV3RealmProxy.a) m.Y().h(TicketGroupV3.class), ticketGroupV3, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_ticketgroupresponsev3realmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static TicketGroupResponseV3 bn(M m, a aVar, TicketGroupResponseV3 ticketGroupResponseV3, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((ticketGroupResponseV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketGroupResponseV3)) {
            io.realm.internal.o oVar = (io.realm.internal.o) ticketGroupResponseV3;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return ticketGroupResponseV3;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(ticketGroupResponseV3);
        return z2 != null ? (TicketGroupResponseV3) z2 : an(m, aVar, ticketGroupResponseV3, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static TicketGroupResponseV3 dn(TicketGroupResponseV3 ticketGroupResponseV3, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        TicketGroupResponseV3 ticketGroupResponseV4;
        if (i > i2 || ticketGroupResponseV3 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(ticketGroupResponseV3);
        if (aVar == null) {
            ticketGroupResponseV4 = new TicketGroupResponseV3();
            map.put(ticketGroupResponseV3, new io.realm.internal.o.a<>(i, ticketGroupResponseV4));
        } else {
            if (i >= aVar.a) {
                return (TicketGroupResponseV3) aVar.b;
            }
            TicketGroupResponseV3 ticketGroupResponseV5 = (TicketGroupResponseV3) aVar.b;
            aVar.a = i;
            ticketGroupResponseV4 = ticketGroupResponseV5;
        }
        if (i == i2) {
            ticketGroupResponseV4.K3(null);
            return ticketGroupResponseV4;
        }
        W<TicketGroupV3> groups = ticketGroupResponseV3.getGroups();
        W<TicketGroupV3> w = new W<>();
        ticketGroupResponseV4.K3(w);
        int i3 = i + 1;
        int size = groups.size();
        for (int i4 = 0; i4 < size; i4++) {
            w.add(jp_tokyodisneyresort_portalapp_domain_data_TicketGroupV3RealmProxy.gn(groups.get(i4), i3, i2, map));
        }
        return ticketGroupResponseV4;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "TicketGroupResponseV3", false, 1, 0);
        bVar.a("", "groups", RealmFieldType.LIST, "TicketGroupV3");
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, TicketGroupResponseV3 ticketGroupResponseV3, Map<Z, Long> map) {
        if ((ticketGroupResponseV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketGroupResponseV3)) {
            io.realm.internal.o oVar = (io.realm.internal.o) ticketGroupResponseV3;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(TicketGroupResponseV3.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(TicketGroupResponseV3.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(ticketGroupResponseV3, Long.valueOf(jCreateRow));
        W<TicketGroupV3> groups = ticketGroupResponseV3.getGroups();
        if (groups != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
            for (TicketGroupV3 ticketGroupV3 : groups) {
                Long lValueOf = map.get(ticketGroupV3);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TicketGroupV3RealmProxy.jn(m, ticketGroupV3, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(TicketGroupResponseV3.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(TicketGroupResponseV3.class);
        while (it.hasNext()) {
            TicketGroupResponseV3 ticketGroupResponseV3 = (TicketGroupResponseV3) it.next();
            if (!map.containsKey(ticketGroupResponseV3)) {
                if ((ticketGroupResponseV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketGroupResponseV3)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) ticketGroupResponseV3;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(ticketGroupResponseV3, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(ticketGroupResponseV3, Long.valueOf(jCreateRow));
                W<TicketGroupV3> groups = ticketGroupResponseV3.getGroups();
                if (groups != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                    for (TicketGroupV3 ticketGroupV3 : groups) {
                        Long lValueOf = map.get(ticketGroupV3);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TicketGroupV3RealmProxy.jn(m, ticketGroupV3, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, TicketGroupResponseV3 ticketGroupResponseV3, Map<Z, Long> map) {
        if ((ticketGroupResponseV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketGroupResponseV3)) {
            io.realm.internal.o oVar = (io.realm.internal.o) ticketGroupResponseV3;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(TicketGroupResponseV3.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(TicketGroupResponseV3.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(ticketGroupResponseV3, Long.valueOf(jCreateRow));
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
        W<TicketGroupV3> groups = ticketGroupResponseV3.getGroups();
        if (groups == null || groups.size() != osList.Y()) {
            osList.K();
            if (groups != null) {
                for (TicketGroupV3 ticketGroupV3 : groups) {
                    Long lValueOf = map.get(ticketGroupV3);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TicketGroupV3RealmProxy.ln(m, ticketGroupV3, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = groups.size();
            for (int i = 0; i < size; i++) {
                TicketGroupV3 ticketGroupV4 = groups.get(i);
                Long lValueOf2 = map.get(ticketGroupV4);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TicketGroupV3RealmProxy.ln(m, ticketGroupV4, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(TicketGroupResponseV3.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(TicketGroupResponseV3.class);
        while (it.hasNext()) {
            TicketGroupResponseV3 ticketGroupResponseV3 = (TicketGroupResponseV3) it.next();
            if (!map.containsKey(ticketGroupResponseV3)) {
                if ((ticketGroupResponseV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketGroupResponseV3)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) ticketGroupResponseV3;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(ticketGroupResponseV3, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(ticketGroupResponseV3, Long.valueOf(jCreateRow));
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                W<TicketGroupV3> groups = ticketGroupResponseV3.getGroups();
                if (groups == null || groups.size() != osList.Y()) {
                    osList.K();
                    if (groups != null) {
                        for (TicketGroupV3 ticketGroupV3 : groups) {
                            Long lValueOf = map.get(ticketGroupV3);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TicketGroupV3RealmProxy.ln(m, ticketGroupV3, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = groups.size();
                    for (int i = 0; i < size; i++) {
                        TicketGroupV3 ticketGroupV4 = groups.get(i);
                        Long lValueOf2 = map.get(ticketGroupV4);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TicketGroupV3RealmProxy.ln(m, ticketGroupV4, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_TicketGroupResponseV3RealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(TicketGroupResponseV3.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_TicketGroupResponseV3RealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_ticketgroupresponsev3realmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_TicketGroupResponseV3RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_ticketgroupresponsev3realmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.TicketGroupResponseV3, io.realm.InterfaceC1588p1
    public void K3(W<TicketGroupV3> w) {
        int i = 0;
        if (this.c.g()) {
            if (!this.c.c() || this.c.d().contains("groups")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.c.e();
                W<TicketGroupV3> w2 = new W<>();
                for (TicketGroupV3 ticketGroupV3 : w) {
                    if (ticketGroupV3 == null || AbstractC1490c0.Wm(ticketGroupV3)) {
                        w2.add(ticketGroupV3);
                    } else {
                        w2.add((TicketGroupV3) m.Z0(ticketGroupV3, new EnumC1610u[0]));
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
                Z z = (TicketGroupV3) w.get(i);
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
            Z z2 = (TicketGroupV3) w.get(i);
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
        J<TicketGroupResponseV3> j = new J<>(this);
        this.c = j;
        j.m(dVar.e());
        this.c.n(dVar.f());
        this.c.j(dVar.b());
        this.c.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.TicketGroupResponseV3, io.realm.InterfaceC1588p1
    /* JADX INFO: renamed from: d4 */
    public W<TicketGroupV3> getGroups() {
        this.c.e().i();
        W<TicketGroupV3> w = this.d;
        if (w != null) {
            return w;
        }
        W<TicketGroupV3> w2 = new W<>(TicketGroupV3.class, this.c.f().G(this.b.e), this.c.e());
        this.d = w2;
        return w2;
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.c;
    }
}
