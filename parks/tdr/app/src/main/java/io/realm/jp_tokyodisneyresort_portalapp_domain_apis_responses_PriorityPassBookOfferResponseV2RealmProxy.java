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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassBookOfferResponseV2;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassSelectionTime;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassBookOfferResponseV2RealmProxy extends PriorityPassBookOfferResponseV2 implements io.realm.internal.o, Z0 {
    private static final OsObjectSchemaInfo f = fn();
    private a c;
    private J<PriorityPassBookOfferResponseV2> d;
    private W<PriorityPassSelectionTime> e;

    static final class a extends io.realm.internal.c {
        long e;
        long f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PriorityPassBookOfferResponseV2");
            this.e = a("standard", "standard", osObjectSchemaInfoB);
            this.f = a("ticketsSelectionTime", "ticketsSelectionTime", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassBookOfferResponseV2RealmProxy() {
        this.d.k();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005a  */
    /* JADX WARN: Code duplicated, block: B:19:0x0068  */
    /* JADX WARN: Code duplicated, block: B:21:0x0077  */
    /* JADX WARN: Code duplicated, block: B:22:0x007b  */
    public static PriorityPassBookOfferResponseV2 bn(M m, a aVar, PriorityPassBookOfferResponseV2 priorityPassBookOfferResponseV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Set<EnumC1610u> set2;
        Map map2;
        W<PriorityPassSelectionTime> ticketsSelectionTime;
        W<PriorityPassSelectionTime> ticketsSelectionTime2;
        int i;
        PriorityPassSelectionTime priorityPassSelectionTime;
        PriorityPassSelectionTime priorityPassSelectionTime2;
        io.realm.internal.o oVar = map.get(priorityPassBookOfferResponseV2);
        if (oVar != null) {
            return (PriorityPassBookOfferResponseV2) oVar;
        }
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassBookOfferResponseV2RealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_prioritypassbookofferresponsev2realmproxyLn = ln(m, new OsObjectBuilder(m.n1(PriorityPassBookOfferResponseV2.class), set).o1());
        map.put(priorityPassBookOfferResponseV2, jp_tokyodisneyresort_portalapp_domain_apis_responses_prioritypassbookofferresponsev2realmproxyLn);
        FastPassStandardV2 standard = priorityPassBookOfferResponseV2.getStandard();
        if (standard != null) {
            FastPassStandardV2 fastPassStandardV2 = (FastPassStandardV2) map.get(standard);
            if (fastPassStandardV2 != null) {
                jp_tokyodisneyresort_portalapp_domain_apis_responses_prioritypassbookofferresponsev2realmproxyLn.p3(fastPassStandardV2);
            } else {
                m2 = m;
                z2 = z;
                Map map3 = map;
                set2 = set;
                jp_tokyodisneyresort_portalapp_domain_apis_responses_prioritypassbookofferresponsev2realmproxyLn.p3(jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy.hn(m2, (jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy.a) m.Y().h(FastPassStandardV2.class), standard, z2, map3, set2));
                map2 = map3;
            }
            ticketsSelectionTime = priorityPassBookOfferResponseV2.getTicketsSelectionTime();
            if (ticketsSelectionTime != null) {
                ticketsSelectionTime2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_prioritypassbookofferresponsev2realmproxyLn.getTicketsSelectionTime();
                ticketsSelectionTime2.clear();
                for (i = 0; i < ticketsSelectionTime.size(); i++) {
                    priorityPassSelectionTime = ticketsSelectionTime.get(i);
                    priorityPassSelectionTime2 = (PriorityPassSelectionTime) map2.get(priorityPassSelectionTime);
                    if (priorityPassSelectionTime2 != null) {
                        ticketsSelectionTime2.add(priorityPassSelectionTime2);
                    } else {
                        ticketsSelectionTime2.add(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.in(m2, (jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.a) m2.Y().h(PriorityPassSelectionTime.class), priorityPassSelectionTime, z2, map2, set2));
                    }
                }
            }
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_prioritypassbookofferresponsev2realmproxyLn;
        }
        jp_tokyodisneyresort_portalapp_domain_apis_responses_prioritypassbookofferresponsev2realmproxyLn.p3(null);
        m2 = m;
        z2 = z;
        map2 = map;
        set2 = set;
        ticketsSelectionTime = priorityPassBookOfferResponseV2.getTicketsSelectionTime();
        if (ticketsSelectionTime != null) {
            ticketsSelectionTime2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_prioritypassbookofferresponsev2realmproxyLn.getTicketsSelectionTime();
            ticketsSelectionTime2.clear();
            while (i < ticketsSelectionTime.size()) {
                priorityPassSelectionTime = ticketsSelectionTime.get(i);
                priorityPassSelectionTime2 = (PriorityPassSelectionTime) map2.get(priorityPassSelectionTime);
                if (priorityPassSelectionTime2 != null) {
                    ticketsSelectionTime2.add(priorityPassSelectionTime2);
                } else {
                    ticketsSelectionTime2.add(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.in(m2, (jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.a) m2.Y().h(PriorityPassSelectionTime.class), priorityPassSelectionTime, z2, map2, set2));
                }
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_prioritypassbookofferresponsev2realmproxyLn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PriorityPassBookOfferResponseV2 cn(M m, a aVar, PriorityPassBookOfferResponseV2 priorityPassBookOfferResponseV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((priorityPassBookOfferResponseV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassBookOfferResponseV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) priorityPassBookOfferResponseV2;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return priorityPassBookOfferResponseV2;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(priorityPassBookOfferResponseV2);
        return z2 != null ? (PriorityPassBookOfferResponseV2) z2 : bn(m, aVar, priorityPassBookOfferResponseV2, z, map, set);
    }

    public static a dn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PriorityPassBookOfferResponseV2 en(PriorityPassBookOfferResponseV2 priorityPassBookOfferResponseV2, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PriorityPassBookOfferResponseV2 priorityPassBookOfferResponseV3;
        if (i > i2 || priorityPassBookOfferResponseV2 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(priorityPassBookOfferResponseV2);
        if (aVar == null) {
            priorityPassBookOfferResponseV3 = new PriorityPassBookOfferResponseV2();
            map.put(priorityPassBookOfferResponseV2, new io.realm.internal.o.a<>(i, priorityPassBookOfferResponseV3));
        } else {
            if (i >= aVar.a) {
                return (PriorityPassBookOfferResponseV2) aVar.b;
            }
            PriorityPassBookOfferResponseV2 priorityPassBookOfferResponseV4 = (PriorityPassBookOfferResponseV2) aVar.b;
            aVar.a = i;
            priorityPassBookOfferResponseV3 = priorityPassBookOfferResponseV4;
        }
        int i3 = i + 1;
        priorityPassBookOfferResponseV3.p3(jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy.jn(priorityPassBookOfferResponseV2.getStandard(), i3, i2, map));
        if (i == i2) {
            priorityPassBookOfferResponseV3.w1(null);
            return priorityPassBookOfferResponseV3;
        }
        W<PriorityPassSelectionTime> ticketsSelectionTime = priorityPassBookOfferResponseV2.getTicketsSelectionTime();
        W<PriorityPassSelectionTime> w = new W<>();
        priorityPassBookOfferResponseV3.w1(w);
        int size = ticketsSelectionTime.size();
        for (int i4 = 0; i4 < size; i4++) {
            w.add(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.kn(ticketsSelectionTime.get(i4), i3, i2, map));
        }
        return priorityPassBookOfferResponseV3;
    }

    private static OsObjectSchemaInfo fn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PriorityPassBookOfferResponseV2", false, 2, 0);
        bVar.a("", "standard", RealmFieldType.OBJECT, "FastPassStandardV2");
        bVar.a("", "ticketsSelectionTime", RealmFieldType.LIST, "PriorityPassSelectionTime");
        return bVar.d();
    }

    public static OsObjectSchemaInfo gn() {
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, PriorityPassBookOfferResponseV2 priorityPassBookOfferResponseV2, Map<Z, Long> map) {
        if ((priorityPassBookOfferResponseV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassBookOfferResponseV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) priorityPassBookOfferResponseV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PriorityPassBookOfferResponseV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PriorityPassBookOfferResponseV2.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(priorityPassBookOfferResponseV2, Long.valueOf(jCreateRow));
        FastPassStandardV2 standard = priorityPassBookOfferResponseV2.getStandard();
        if (standard != null) {
            Long lValueOf = map.get(standard);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy.mn(m, standard, map));
            }
            Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
        }
        W<PriorityPassSelectionTime> ticketsSelectionTime = priorityPassBookOfferResponseV2.getTicketsSelectionTime();
        if (ticketsSelectionTime != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.f);
            for (PriorityPassSelectionTime priorityPassSelectionTime : ticketsSelectionTime) {
                Long lValueOf2 = map.get(priorityPassSelectionTime);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.nn(m, priorityPassSelectionTime, map));
                }
                osList.k(lValueOf2.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PriorityPassBookOfferResponseV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PriorityPassBookOfferResponseV2.class);
        while (it.hasNext()) {
            PriorityPassBookOfferResponseV2 priorityPassBookOfferResponseV2 = (PriorityPassBookOfferResponseV2) it.next();
            if (!map.containsKey(priorityPassBookOfferResponseV2)) {
                if ((priorityPassBookOfferResponseV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassBookOfferResponseV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) priorityPassBookOfferResponseV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(priorityPassBookOfferResponseV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(priorityPassBookOfferResponseV2, Long.valueOf(jCreateRow));
                FastPassStandardV2 standard = priorityPassBookOfferResponseV2.getStandard();
                if (standard != null) {
                    Long lValueOf = map.get(standard);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy.mn(m, standard, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
                }
                W<PriorityPassSelectionTime> ticketsSelectionTime = priorityPassBookOfferResponseV2.getTicketsSelectionTime();
                if (ticketsSelectionTime != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.f);
                    for (PriorityPassSelectionTime priorityPassSelectionTime : ticketsSelectionTime) {
                        Long lValueOf2 = map.get(priorityPassSelectionTime);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.nn(m, priorityPassSelectionTime, map));
                        }
                        osList.k(lValueOf2.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, PriorityPassBookOfferResponseV2 priorityPassBookOfferResponseV2, Map<Z, Long> map) {
        if ((priorityPassBookOfferResponseV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassBookOfferResponseV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) priorityPassBookOfferResponseV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PriorityPassBookOfferResponseV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PriorityPassBookOfferResponseV2.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(priorityPassBookOfferResponseV2, Long.valueOf(jCreateRow));
        FastPassStandardV2 standard = priorityPassBookOfferResponseV2.getStandard();
        if (standard != null) {
            Long lValueOf = map.get(standard);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy.on(m, standard, map));
            }
            Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
        } else {
            Table.nativeNullifyLink(nativePtr, aVar.e, jCreateRow);
        }
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.f);
        W<PriorityPassSelectionTime> ticketsSelectionTime = priorityPassBookOfferResponseV2.getTicketsSelectionTime();
        if (ticketsSelectionTime == null || ticketsSelectionTime.size() != osList.Y()) {
            osList.K();
            if (ticketsSelectionTime != null) {
                for (PriorityPassSelectionTime priorityPassSelectionTime : ticketsSelectionTime) {
                    Long lValueOf2 = map.get(priorityPassSelectionTime);
                    if (lValueOf2 == null) {
                        lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.pn(m, priorityPassSelectionTime, map));
                    }
                    osList.k(lValueOf2.longValue());
                }
            }
        } else {
            int size = ticketsSelectionTime.size();
            for (int i = 0; i < size; i++) {
                PriorityPassSelectionTime priorityPassSelectionTime2 = ticketsSelectionTime.get(i);
                Long lValueOf3 = map.get(priorityPassSelectionTime2);
                if (lValueOf3 == null) {
                    lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.pn(m, priorityPassSelectionTime2, map));
                }
                osList.V(i, lValueOf3.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PriorityPassBookOfferResponseV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PriorityPassBookOfferResponseV2.class);
        while (it.hasNext()) {
            PriorityPassBookOfferResponseV2 priorityPassBookOfferResponseV2 = (PriorityPassBookOfferResponseV2) it.next();
            if (!map.containsKey(priorityPassBookOfferResponseV2)) {
                if ((priorityPassBookOfferResponseV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassBookOfferResponseV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) priorityPassBookOfferResponseV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(priorityPassBookOfferResponseV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(priorityPassBookOfferResponseV2, Long.valueOf(jCreateRow));
                FastPassStandardV2 standard = priorityPassBookOfferResponseV2.getStandard();
                if (standard != null) {
                    Long lValueOf = map.get(standard);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy.on(m, standard, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.e, jCreateRow);
                }
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.f);
                W<PriorityPassSelectionTime> ticketsSelectionTime = priorityPassBookOfferResponseV2.getTicketsSelectionTime();
                if (ticketsSelectionTime == null || ticketsSelectionTime.size() != osList.Y()) {
                    osList.K();
                    if (ticketsSelectionTime != null) {
                        for (PriorityPassSelectionTime priorityPassSelectionTime : ticketsSelectionTime) {
                            Long lValueOf2 = map.get(priorityPassSelectionTime);
                            if (lValueOf2 == null) {
                                lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.pn(m, priorityPassSelectionTime, map));
                            }
                            osList.k(lValueOf2.longValue());
                        }
                    }
                } else {
                    int size = ticketsSelectionTime.size();
                    for (int i = 0; i < size; i++) {
                        PriorityPassSelectionTime priorityPassSelectionTime2 = ticketsSelectionTime.get(i);
                        Long lValueOf3 = map.get(priorityPassSelectionTime2);
                        if (lValueOf3 == null) {
                            lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.pn(m, priorityPassSelectionTime2, map));
                        }
                        osList.V(i, lValueOf3.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassBookOfferResponseV2RealmProxy ln(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PriorityPassBookOfferResponseV2.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassBookOfferResponseV2RealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_prioritypassbookofferresponsev2realmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassBookOfferResponseV2RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_prioritypassbookofferresponsev2realmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassBookOfferResponseV2, io.realm.Z0
    /* JADX INFO: renamed from: A1 */
    public W<PriorityPassSelectionTime> getTicketsSelectionTime() {
        this.d.e().i();
        W<PriorityPassSelectionTime> w = this.e;
        if (w != null) {
            return w;
        }
        W<PriorityPassSelectionTime> w2 = new W<>(PriorityPassSelectionTime.class, this.d.f().G(this.c.f), this.d.e());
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
        J<PriorityPassBookOfferResponseV2> j = new J<>(this);
        this.d = j;
        j.m(dVar.e());
        this.d.n(dVar.f());
        this.d.j(dVar.b());
        this.d.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassBookOfferResponseV2, io.realm.Z0
    /* JADX INFO: renamed from: U3 */
    public FastPassStandardV2 getStandard() {
        this.d.e().i();
        if (this.d.f().N(this.c.e)) {
            return null;
        }
        return (FastPassStandardV2) this.d.e().Q(FastPassStandardV2.class, this.d.f().q(this.c.e), false, Collections.EMPTY_LIST);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassBookOfferResponseV2, io.realm.Z0
    public void p3(FastPassStandardV2 fastPassStandardV2) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.d.e();
        if (!this.d.g()) {
            this.d.e().i();
            if (fastPassStandardV2 == 0) {
                this.d.f().J(this.c.e);
                return;
            } else {
                this.d.b(fastPassStandardV2);
                this.d.f().i(this.c.e, ((io.realm.internal.o) fastPassStandardV2).wd().f().T());
                return;
            }
        }
        if (this.d.c()) {
            if (this.d.d().contains("standard")) {
                abstractC1490c0 = fastPassStandardV2;
                return;
            }
            if (fastPassStandardV2 != 0) {
                boolean zWm = AbstractC1490c0.Wm(fastPassStandardV2);
                abstractC1490c0 = fastPassStandardV2;
                if (!zWm) {
                    abstractC1490c0 = (FastPassStandardV2) m.Z0(fastPassStandardV2, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.d.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.c.e);
            } else {
                this.d.b(abstractC1490c0);
                qVarF.b().L(this.c.e, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassBookOfferResponseV2, io.realm.Z0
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
        OsList osListG = this.d.f().G(this.c.f);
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
