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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ParkConditionResponseV3;
import jp.tokyodisneyresort.portalapp.domain.data.ParkScheduleV2;
import jp.tokyodisneyresort.portalapp.domain.data.TicketSaleCondition;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_ParkConditionResponseV3RealmProxy extends ParkConditionResponseV3 implements io.realm.internal.o, I0 {
    private static final OsObjectSchemaInfo h = gn();
    private a d;
    private J<ParkConditionResponseV3> e;
    private W<ParkScheduleV2> f;
    private W<TicketSaleCondition> g;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("ParkConditionResponseV3");
            this.e = a("schedules", "schedules", osObjectSchemaInfoB);
            this.f = a("outsideParkOpenFlg", "outsideParkOpenFlg", osObjectSchemaInfoB);
            this.g = a("ticketSales", "ticketSales", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
            aVar2.g = aVar.g;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_ParkConditionResponseV3RealmProxy() {
        this.e.k();
    }

    public static ParkConditionResponseV3 cn(M m, a aVar, ParkConditionResponseV3 parkConditionResponseV3, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(parkConditionResponseV3);
        if (oVar != null) {
            return (ParkConditionResponseV3) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(ParkConditionResponseV3.class), set);
        osObjectBuilder.b1(aVar.f, Boolean.valueOf(parkConditionResponseV3.getOutsideParkOpenFlg()));
        jp_tokyodisneyresort_portalapp_domain_apis_responses_ParkConditionResponseV3RealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_parkconditionresponsev3realmproxyMn = mn(m, osObjectBuilder.o1());
        map.put(parkConditionResponseV3, jp_tokyodisneyresort_portalapp_domain_apis_responses_parkconditionresponsev3realmproxyMn);
        W<ParkScheduleV2> schedules = parkConditionResponseV3.getSchedules();
        if (schedules != null) {
            W<ParkScheduleV2> schedules2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_parkconditionresponsev3realmproxyMn.getSchedules();
            schedules2.clear();
            for (int i = 0; i < schedules.size(); i++) {
                ParkScheduleV2 parkScheduleV2 = schedules.get(i);
                ParkScheduleV2 parkScheduleV3 = (ParkScheduleV2) map.get(parkScheduleV2);
                if (parkScheduleV3 != null) {
                    schedules2.add(parkScheduleV3);
                } else {
                    schedules2.add(jp_tokyodisneyresort_portalapp_domain_data_ParkScheduleV2RealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_data_ParkScheduleV2RealmProxy.a) m.Y().h(ParkScheduleV2.class), parkScheduleV2, z, map, set));
                }
            }
        }
        W<TicketSaleCondition> ticketSales = parkConditionResponseV3.getTicketSales();
        if (ticketSales != null) {
            W<TicketSaleCondition> ticketSales2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_parkconditionresponsev3realmproxyMn.getTicketSales();
            ticketSales2.clear();
            for (int i2 = 0; i2 < ticketSales.size(); i2++) {
                TicketSaleCondition ticketSaleCondition = ticketSales.get(i2);
                TicketSaleCondition ticketSaleCondition2 = (TicketSaleCondition) map.get(ticketSaleCondition);
                if (ticketSaleCondition2 != null) {
                    ticketSales2.add(ticketSaleCondition2);
                } else {
                    ticketSales2.add(jp_tokyodisneyresort_portalapp_domain_data_TicketSaleConditionRealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_data_TicketSaleConditionRealmProxy.a) m.Y().h(TicketSaleCondition.class), ticketSaleCondition, z, map, set));
                }
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_parkconditionresponsev3realmproxyMn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ParkConditionResponseV3 dn(M m, a aVar, ParkConditionResponseV3 parkConditionResponseV3, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((parkConditionResponseV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(parkConditionResponseV3)) {
            io.realm.internal.o oVar = (io.realm.internal.o) parkConditionResponseV3;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return parkConditionResponseV3;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(parkConditionResponseV3);
        return z2 != null ? (ParkConditionResponseV3) z2 : cn(m, aVar, parkConditionResponseV3, z, map, set);
    }

    public static a en(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ParkConditionResponseV3 fn(ParkConditionResponseV3 parkConditionResponseV3, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        ParkConditionResponseV3 parkConditionResponseV4;
        if (i > i2 || parkConditionResponseV3 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(parkConditionResponseV3);
        if (aVar == null) {
            parkConditionResponseV4 = new ParkConditionResponseV3();
            map.put(parkConditionResponseV3, new io.realm.internal.o.a<>(i, parkConditionResponseV4));
        } else {
            if (i >= aVar.a) {
                return (ParkConditionResponseV3) aVar.b;
            }
            ParkConditionResponseV3 parkConditionResponseV5 = (ParkConditionResponseV3) aVar.b;
            aVar.a = i;
            parkConditionResponseV4 = parkConditionResponseV5;
        }
        if (i == i2) {
            parkConditionResponseV4.Za(null);
        } else {
            W<ParkScheduleV2> schedules = parkConditionResponseV3.getSchedules();
            W<ParkScheduleV2> w = new W<>();
            parkConditionResponseV4.Za(w);
            int i3 = i + 1;
            int size = schedules.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_data_ParkScheduleV2RealmProxy.gn(schedules.get(i4), i3, i2, map));
            }
        }
        parkConditionResponseV4.rc(parkConditionResponseV3.getOutsideParkOpenFlg());
        if (i == i2) {
            parkConditionResponseV4.wh(null);
            return parkConditionResponseV4;
        }
        W<TicketSaleCondition> ticketSales = parkConditionResponseV3.getTicketSales();
        W<TicketSaleCondition> w2 = new W<>();
        parkConditionResponseV4.wh(w2);
        int i9 = i + 1;
        int size2 = ticketSales.size();
        for (int i10 = 0; i10 < size2; i10++) {
            w2.add(jp_tokyodisneyresort_portalapp_domain_data_TicketSaleConditionRealmProxy.en(ticketSales.get(i10), i9, i2, map));
        }
        return parkConditionResponseV4;
    }

    private static OsObjectSchemaInfo gn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "ParkConditionResponseV3", false, 3, 0);
        RealmFieldType realmFieldType = RealmFieldType.LIST;
        bVar.a("", "schedules", realmFieldType, "ParkScheduleV2");
        bVar.b("", "outsideParkOpenFlg", RealmFieldType.BOOLEAN, false, false, true);
        bVar.a("", "ticketSales", realmFieldType, "TicketSaleCondition");
        return bVar.d();
    }

    public static OsObjectSchemaInfo hn() {
        return h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, ParkConditionResponseV3 parkConditionResponseV3, Map<Z, Long> map) {
        if ((parkConditionResponseV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(parkConditionResponseV3)) {
            io.realm.internal.o oVar = (io.realm.internal.o) parkConditionResponseV3;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(ParkConditionResponseV3.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ParkConditionResponseV3.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(parkConditionResponseV3, Long.valueOf(jCreateRow));
        W<ParkScheduleV2> schedules = parkConditionResponseV3.getSchedules();
        if (schedules != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
            for (ParkScheduleV2 parkScheduleV2 : schedules) {
                Long lValueOf = map.get(parkScheduleV2);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ParkScheduleV2RealmProxy.jn(m, parkScheduleV2, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, parkConditionResponseV3.getOutsideParkOpenFlg(), false);
        W<TicketSaleCondition> ticketSales = parkConditionResponseV3.getTicketSales();
        if (ticketSales != null) {
            OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.g);
            for (TicketSaleCondition ticketSaleCondition : ticketSales) {
                Long lValueOf2 = map.get(ticketSaleCondition);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TicketSaleConditionRealmProxy.hn(m, ticketSaleCondition, map));
                }
                osList2.k(lValueOf2.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(ParkConditionResponseV3.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ParkConditionResponseV3.class);
        while (it.hasNext()) {
            ParkConditionResponseV3 parkConditionResponseV3 = (ParkConditionResponseV3) it.next();
            if (!map.containsKey(parkConditionResponseV3)) {
                if ((parkConditionResponseV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(parkConditionResponseV3)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) parkConditionResponseV3;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(parkConditionResponseV3, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(parkConditionResponseV3, Long.valueOf(jCreateRow));
                W<ParkScheduleV2> schedules = parkConditionResponseV3.getSchedules();
                if (schedules != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                    for (ParkScheduleV2 parkScheduleV2 : schedules) {
                        Long lValueOf = map.get(parkScheduleV2);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ParkScheduleV2RealmProxy.jn(m, parkScheduleV2, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
                Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, parkConditionResponseV3.getOutsideParkOpenFlg(), false);
                W<TicketSaleCondition> ticketSales = parkConditionResponseV3.getTicketSales();
                if (ticketSales != null) {
                    OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.g);
                    for (TicketSaleCondition ticketSaleCondition : ticketSales) {
                        Long lValueOf2 = map.get(ticketSaleCondition);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TicketSaleConditionRealmProxy.hn(m, ticketSaleCondition, map));
                        }
                        osList2.k(lValueOf2.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long kn(M m, ParkConditionResponseV3 parkConditionResponseV3, Map<Z, Long> map) {
        long j;
        if ((parkConditionResponseV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(parkConditionResponseV3)) {
            io.realm.internal.o oVar = (io.realm.internal.o) parkConditionResponseV3;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(ParkConditionResponseV3.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ParkConditionResponseV3.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(parkConditionResponseV3, Long.valueOf(jCreateRow));
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
        W<ParkScheduleV2> schedules = parkConditionResponseV3.getSchedules();
        if (schedules == null || schedules.size() != osList.Y()) {
            j = nativePtr;
            osList.K();
            if (schedules != null) {
                for (ParkScheduleV2 parkScheduleV2 : schedules) {
                    Long lValueOf = map.get(parkScheduleV2);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ParkScheduleV2RealmProxy.ln(m, parkScheduleV2, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = schedules.size();
            int i = 0;
            while (i < size) {
                ParkScheduleV2 parkScheduleV3 = schedules.get(i);
                Long lValueOf2 = map.get(parkScheduleV3);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ParkScheduleV2RealmProxy.ln(m, parkScheduleV3, map));
                }
                osList.V(i, lValueOf2.longValue());
                i++;
                nativePtr = nativePtr;
            }
            j = nativePtr;
        }
        Table.nativeSetBoolean(j, aVar.f, jCreateRow, parkConditionResponseV3.getOutsideParkOpenFlg(), false);
        OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.g);
        W<TicketSaleCondition> ticketSales = parkConditionResponseV3.getTicketSales();
        if (ticketSales == null || ticketSales.size() != osList2.Y()) {
            osList2.K();
            if (ticketSales != null) {
                for (TicketSaleCondition ticketSaleCondition : ticketSales) {
                    Long lValueOf3 = map.get(ticketSaleCondition);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TicketSaleConditionRealmProxy.jn(m, ticketSaleCondition, map));
                    }
                    osList2.k(lValueOf3.longValue());
                }
            }
        } else {
            int size2 = ticketSales.size();
            for (int i2 = 0; i2 < size2; i2++) {
                TicketSaleCondition ticketSaleCondition2 = ticketSales.get(i2);
                Long lValueOf4 = map.get(ticketSaleCondition2);
                if (lValueOf4 == null) {
                    lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TicketSaleConditionRealmProxy.jn(m, ticketSaleCondition2, map));
                }
                osList2.V(i2, lValueOf4.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ln(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        long j;
        Table tableN1 = m.n1(ParkConditionResponseV3.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ParkConditionResponseV3.class);
        while (it.hasNext()) {
            ParkConditionResponseV3 parkConditionResponseV3 = (ParkConditionResponseV3) it.next();
            if (!map.containsKey(parkConditionResponseV3)) {
                if ((parkConditionResponseV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(parkConditionResponseV3)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) parkConditionResponseV3;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(parkConditionResponseV3, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(parkConditionResponseV3, Long.valueOf(jCreateRow));
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                W<ParkScheduleV2> schedules = parkConditionResponseV3.getSchedules();
                if (schedules == null || schedules.size() != osList.Y()) {
                    j = nativePtr;
                    osList.K();
                    if (schedules != null) {
                        for (ParkScheduleV2 parkScheduleV2 : schedules) {
                            Long lValueOf = map.get(parkScheduleV2);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ParkScheduleV2RealmProxy.ln(m, parkScheduleV2, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = schedules.size();
                    int i = 0;
                    while (i < size) {
                        ParkScheduleV2 parkScheduleV3 = schedules.get(i);
                        Long lValueOf2 = map.get(parkScheduleV3);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ParkScheduleV2RealmProxy.ln(m, parkScheduleV3, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                        i++;
                        nativePtr = nativePtr;
                    }
                    j = nativePtr;
                }
                Table.nativeSetBoolean(j, aVar.f, jCreateRow, parkConditionResponseV3.getOutsideParkOpenFlg(), false);
                OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.g);
                W<TicketSaleCondition> ticketSales = parkConditionResponseV3.getTicketSales();
                if (ticketSales == null || ticketSales.size() != osList2.Y()) {
                    osList2.K();
                    if (ticketSales != null) {
                        for (TicketSaleCondition ticketSaleCondition : ticketSales) {
                            Long lValueOf3 = map.get(ticketSaleCondition);
                            if (lValueOf3 == null) {
                                lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TicketSaleConditionRealmProxy.jn(m, ticketSaleCondition, map));
                            }
                            osList2.k(lValueOf3.longValue());
                        }
                    }
                } else {
                    int size2 = ticketSales.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        TicketSaleCondition ticketSaleCondition2 = ticketSales.get(i2);
                        Long lValueOf4 = map.get(ticketSaleCondition2);
                        if (lValueOf4 == null) {
                            lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TicketSaleConditionRealmProxy.jn(m, ticketSaleCondition2, map));
                        }
                        osList2.V(i2, lValueOf4.longValue());
                    }
                }
                nativePtr = j;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_ParkConditionResponseV3RealmProxy mn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(ParkConditionResponseV3.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_ParkConditionResponseV3RealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_parkconditionresponsev3realmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_ParkConditionResponseV3RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_parkconditionresponsev3realmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.e != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.d = (a) dVar.c();
        J<ParkConditionResponseV3> j = new J<>(this);
        this.e = j;
        j.m(dVar.e());
        this.e.n(dVar.f());
        this.e.j(dVar.b());
        this.e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ParkConditionResponseV3, io.realm.I0
    /* JADX INFO: renamed from: Lj */
    public W<ParkScheduleV2> getSchedules() {
        this.e.e().i();
        W<ParkScheduleV2> w = this.f;
        if (w != null) {
            return w;
        }
        W<ParkScheduleV2> w2 = new W<>(ParkScheduleV2.class, this.e.f().G(this.d.e), this.e.e());
        this.f = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ParkConditionResponseV3, io.realm.I0
    /* JADX INFO: renamed from: Tf */
    public boolean getOutsideParkOpenFlg() {
        this.e.e().i();
        return this.e.f().D(this.d.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ParkConditionResponseV3, io.realm.I0
    public void Za(W<ParkScheduleV2> w) {
        int i = 0;
        if (this.e.g()) {
            if (!this.e.c() || this.e.d().contains("schedules")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.e.e();
                W<ParkScheduleV2> w2 = new W<>();
                for (ParkScheduleV2 parkScheduleV2 : w) {
                    if (parkScheduleV2 == null || AbstractC1490c0.Wm(parkScheduleV2)) {
                        w2.add(parkScheduleV2);
                    } else {
                        w2.add((ParkScheduleV2) m.Z0(parkScheduleV2, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.e.e().i();
        OsList osListG = this.e.f().G(this.d.e);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (ParkScheduleV2) w.get(i);
                this.e.b(z);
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
            Z z2 = (ParkScheduleV2) w.get(i);
            this.e.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ParkConditionResponseV3, io.realm.I0
    /* JADX INFO: renamed from: le */
    public W<TicketSaleCondition> getTicketSales() {
        this.e.e().i();
        W<TicketSaleCondition> w = this.g;
        if (w != null) {
            return w;
        }
        W<TicketSaleCondition> w2 = new W<>(TicketSaleCondition.class, this.e.f().G(this.d.g), this.e.e());
        this.g = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ParkConditionResponseV3, io.realm.I0
    public void rc(boolean z) {
        if (!this.e.g()) {
            this.e.e().i();
            this.e.f().x(this.d.f, z);
        } else if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            qVarF.b().I(this.d.f, qVarF.T(), z, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.e;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ParkConditionResponseV3, io.realm.I0
    public void wh(W<TicketSaleCondition> w) {
        int i = 0;
        if (this.e.g()) {
            if (!this.e.c() || this.e.d().contains("ticketSales")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.e.e();
                W<TicketSaleCondition> w2 = new W<>();
                for (TicketSaleCondition ticketSaleCondition : w) {
                    if (ticketSaleCondition == null || AbstractC1490c0.Wm(ticketSaleCondition)) {
                        w2.add(ticketSaleCondition);
                    } else {
                        w2.add((TicketSaleCondition) m.Z0(ticketSaleCondition, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.e.e().i();
        OsList osListG = this.e.f().G(this.d.g);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (TicketSaleCondition) w.get(i);
                this.e.b(z);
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
            Z z2 = (TicketSaleCondition) w.get(i);
            this.e.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }
}
