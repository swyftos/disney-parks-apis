package io.realm;

import io.realm.internal.OsList;
import io.realm.internal.OsObject;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Table;
import io.realm.internal.objectstore.OsObjectBuilder;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_TicketGroupV3RealmProxy extends TicketGroupV3 implements io.realm.internal.o, p4 {
    private static final OsObjectSchemaInfo f = hn();
    private a c;
    private J<TicketGroupV3> d;
    private W<TicketGroupTicketV3> e;

    static final class a extends io.realm.internal.c {
        long e;
        long f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("TicketGroupV3");
            this.e = a("date", "date", osObjectSchemaInfoB);
            this.f = a("tickets", "tickets", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_TicketGroupV3RealmProxy() {
        this.d.k();
    }

    public static TicketGroupV3 dn(M m, a aVar, TicketGroupV3 ticketGroupV3, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(ticketGroupV3);
        if (z3 != null) {
            return (TicketGroupV3) z3;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(TicketGroupV3.class), set);
        osObjectBuilder.d1(aVar.e, ticketGroupV3.getDate());
        jp_tokyodisneyresort_portalapp_domain_data_TicketGroupV3RealmProxy jp_tokyodisneyresort_portalapp_domain_data_ticketgroupv3realmproxyNn = nn(m, osObjectBuilder.o1());
        map.put(ticketGroupV3, jp_tokyodisneyresort_portalapp_domain_data_ticketgroupv3realmproxyNn);
        W<TicketGroupTicketV3> tickets = ticketGroupV3.getTickets();
        if (tickets != null) {
            W<TicketGroupTicketV3> tickets2 = jp_tokyodisneyresort_portalapp_domain_data_ticketgroupv3realmproxyNn.getTickets();
            tickets2.clear();
            int i = 0;
            while (i < tickets.size()) {
                TicketGroupTicketV3 ticketGroupTicketV3 = tickets.get(i);
                TicketGroupTicketV3 ticketGroupTicketV4 = (TicketGroupTicketV3) map.get(ticketGroupTicketV3);
                if (ticketGroupTicketV4 != null) {
                    tickets2.add(ticketGroupTicketV4);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    tickets2.add(jp_tokyodisneyresort_portalapp_domain_data_TicketGroupTicketV3RealmProxy.fn(m2, (jp_tokyodisneyresort_portalapp_domain_data_TicketGroupTicketV3RealmProxy.a) m.Y().h(TicketGroupTicketV3.class), ticketGroupTicketV3, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_data_ticketgroupv3realmproxyNn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static TicketGroupV3 en(M m, a aVar, TicketGroupV3 ticketGroupV3, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((ticketGroupV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketGroupV3)) {
            io.realm.internal.o oVar = (io.realm.internal.o) ticketGroupV3;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return ticketGroupV3;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(ticketGroupV3);
        return z2 != null ? (TicketGroupV3) z2 : dn(m, aVar, ticketGroupV3, z, map, set);
    }

    public static a fn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static TicketGroupV3 gn(TicketGroupV3 ticketGroupV3, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        TicketGroupV3 ticketGroupV4;
        if (i > i2 || ticketGroupV3 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(ticketGroupV3);
        if (aVar == null) {
            ticketGroupV4 = new TicketGroupV3();
            map.put(ticketGroupV3, new io.realm.internal.o.a<>(i, ticketGroupV4));
        } else {
            if (i >= aVar.a) {
                return (TicketGroupV3) aVar.b;
            }
            TicketGroupV3 ticketGroupV5 = (TicketGroupV3) aVar.b;
            aVar.a = i;
            ticketGroupV4 = ticketGroupV5;
        }
        ticketGroupV4.d2(ticketGroupV3.getDate());
        if (i == i2) {
            ticketGroupV4.S5(null);
            return ticketGroupV4;
        }
        W<TicketGroupTicketV3> tickets = ticketGroupV3.getTickets();
        W<TicketGroupTicketV3> w = new W<>();
        ticketGroupV4.S5(w);
        int i3 = i + 1;
        int size = tickets.size();
        for (int i4 = 0; i4 < size; i4++) {
            w.add(jp_tokyodisneyresort_portalapp_domain_data_TicketGroupTicketV3RealmProxy.hn(tickets.get(i4), i3, i2, map));
        }
        return ticketGroupV4;
    }

    private static OsObjectSchemaInfo hn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "TicketGroupV3", false, 2, 0);
        bVar.b("", "date", RealmFieldType.DATE, false, false, true);
        bVar.a("", "tickets", RealmFieldType.LIST, "TicketGroupTicketV3");
        return bVar.d();
    }

    public static OsObjectSchemaInfo in() {
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, TicketGroupV3 ticketGroupV3, Map<Z, Long> map) {
        if ((ticketGroupV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketGroupV3)) {
            io.realm.internal.o oVar = (io.realm.internal.o) ticketGroupV3;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(TicketGroupV3.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(TicketGroupV3.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(ticketGroupV3, Long.valueOf(jCreateRow));
        Date date = ticketGroupV3.getDate();
        if (date != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, date.getTime(), false);
        }
        W<TicketGroupTicketV3> tickets = ticketGroupV3.getTickets();
        if (tickets != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.f);
            for (TicketGroupTicketV3 ticketGroupTicketV3 : tickets) {
                Long lValueOf = map.get(ticketGroupTicketV3);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TicketGroupTicketV3RealmProxy.kn(m, ticketGroupTicketV3, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(TicketGroupV3.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(TicketGroupV3.class);
        while (it.hasNext()) {
            TicketGroupV3 ticketGroupV3 = (TicketGroupV3) it.next();
            if (!map.containsKey(ticketGroupV3)) {
                if ((ticketGroupV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketGroupV3)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) ticketGroupV3;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(ticketGroupV3, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(ticketGroupV3, Long.valueOf(jCreateRow));
                Date date = ticketGroupV3.getDate();
                if (date != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, date.getTime(), false);
                }
                W<TicketGroupTicketV3> tickets = ticketGroupV3.getTickets();
                if (tickets != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.f);
                    for (TicketGroupTicketV3 ticketGroupTicketV3 : tickets) {
                        Long lValueOf = map.get(ticketGroupTicketV3);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TicketGroupTicketV3RealmProxy.kn(m, ticketGroupTicketV3, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long ln(M m, TicketGroupV3 ticketGroupV3, Map<Z, Long> map) {
        if ((ticketGroupV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketGroupV3)) {
            io.realm.internal.o oVar = (io.realm.internal.o) ticketGroupV3;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(TicketGroupV3.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(TicketGroupV3.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(ticketGroupV3, Long.valueOf(jCreateRow));
        Date date = ticketGroupV3.getDate();
        if (date != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, date.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.f);
        W<TicketGroupTicketV3> tickets = ticketGroupV3.getTickets();
        if (tickets == null || tickets.size() != osList.Y()) {
            osList.K();
            if (tickets != null) {
                for (TicketGroupTicketV3 ticketGroupTicketV3 : tickets) {
                    Long lValueOf = map.get(ticketGroupTicketV3);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TicketGroupTicketV3RealmProxy.mn(m, ticketGroupTicketV3, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = tickets.size();
            for (int i = 0; i < size; i++) {
                TicketGroupTicketV3 ticketGroupTicketV4 = tickets.get(i);
                Long lValueOf2 = map.get(ticketGroupTicketV4);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TicketGroupTicketV3RealmProxy.mn(m, ticketGroupTicketV4, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void mn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(TicketGroupV3.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(TicketGroupV3.class);
        while (it.hasNext()) {
            TicketGroupV3 ticketGroupV3 = (TicketGroupV3) it.next();
            if (!map.containsKey(ticketGroupV3)) {
                if ((ticketGroupV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketGroupV3)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) ticketGroupV3;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(ticketGroupV3, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(ticketGroupV3, Long.valueOf(jCreateRow));
                Date date = ticketGroupV3.getDate();
                if (date != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, date.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.f);
                W<TicketGroupTicketV3> tickets = ticketGroupV3.getTickets();
                if (tickets == null || tickets.size() != osList.Y()) {
                    osList.K();
                    if (tickets != null) {
                        for (TicketGroupTicketV3 ticketGroupTicketV3 : tickets) {
                            Long lValueOf = map.get(ticketGroupTicketV3);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TicketGroupTicketV3RealmProxy.mn(m, ticketGroupTicketV3, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = tickets.size();
                    for (int i = 0; i < size; i++) {
                        TicketGroupTicketV3 ticketGroupTicketV4 = tickets.get(i);
                        Long lValueOf2 = map.get(ticketGroupTicketV4);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TicketGroupTicketV3RealmProxy.mn(m, ticketGroupTicketV4, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_TicketGroupV3RealmProxy nn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(TicketGroupV3.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_TicketGroupV3RealmProxy jp_tokyodisneyresort_portalapp_domain_data_ticketgroupv3realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_TicketGroupV3RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_ticketgroupv3realmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.d != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.c = (a) dVar.c();
        J<TicketGroupV3> j = new J<>(this);
        this.d = j;
        j.m(dVar.e());
        this.d.n(dVar.f());
        this.d.j(dVar.b());
        this.d.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3, io.realm.p4
    /* JADX INFO: renamed from: R1 */
    public Date getDate() {
        this.d.e().i();
        return this.d.f().H(this.c.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3, io.realm.p4
    public void S5(W<TicketGroupTicketV3> w) {
        int i = 0;
        if (this.d.g()) {
            if (!this.d.c() || this.d.d().contains("tickets")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.d.e();
                W<TicketGroupTicketV3> w2 = new W<>();
                for (TicketGroupTicketV3 ticketGroupTicketV3 : w) {
                    if (ticketGroupTicketV3 == null || AbstractC1490c0.Wm(ticketGroupTicketV3)) {
                        w2.add(ticketGroupTicketV3);
                    } else {
                        w2.add((TicketGroupTicketV3) m.Z0(ticketGroupTicketV3, new EnumC1610u[0]));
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
                Z z = (TicketGroupTicketV3) w.get(i);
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
            Z z2 = (TicketGroupTicketV3) w.get(i);
            this.d.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3, io.realm.p4
    public void d2(Date date) {
        if (!this.d.g()) {
            this.d.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'date' to null.");
            }
            this.d.f().t(this.c.e, date);
            return;
        }
        if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'date' to null.");
            }
            qVarF.b().J(this.c.e, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3, io.realm.p4
    /* JADX INFO: renamed from: m6 */
    public W<TicketGroupTicketV3> getTickets() {
        this.d.e().i();
        W<TicketGroupTicketV3> w = this.e;
        if (w != null) {
            return w;
        }
        W<TicketGroupTicketV3> w2 = new W<>(TicketGroupTicketV3.class, this.d.f().G(this.c.f), this.d.e());
        this.e = w2;
        return w2;
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.d;
    }
}
