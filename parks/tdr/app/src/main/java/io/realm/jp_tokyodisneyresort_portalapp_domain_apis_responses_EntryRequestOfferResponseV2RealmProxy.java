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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.EntryRequestOfferResponseV2;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferFastPass;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_EntryRequestOfferResponseV2RealmProxy extends EntryRequestOfferResponseV2 implements io.realm.internal.o, InterfaceC1601s0 {
    private static final OsObjectSchemaInfo l = ln();
    private a i;
    private J<EntryRequestOfferResponseV2> j;
    private W<RealmString> k;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;
        long k;
        long l;

        a(OsSchemaInfo osSchemaInfo) {
            super(8);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("EntryRequestOfferResponseV2");
            this.e = a("result", "result", osObjectSchemaInfoB);
            this.f = a("seatBlockName", "seatBlockName", osObjectSchemaInfoB);
            this.g = a("seats", "seats", osObjectSchemaInfoB);
            this.h = a("showSeatTypeValue", "showSeatTypeValue", osObjectSchemaInfoB);
            this.i = a("seatAmount", "seatAmount", osObjectSchemaInfoB);
            this.j = a("ticketUseSeatAmount", "ticketUseSeatAmount", osObjectSchemaInfoB);
            this.k = a("additionalSeatAmount", "additionalSeatAmount", osObjectSchemaInfoB);
            this.l = a("fastPass", "fastPass", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
            aVar2.g = aVar.g;
            aVar2.h = aVar.h;
            aVar2.i = aVar.i;
            aVar2.j = aVar.j;
            aVar2.k = aVar.k;
            aVar2.l = aVar.l;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_EntryRequestOfferResponseV2RealmProxy() {
        this.j.k();
    }

    public static EntryRequestOfferResponseV2 hn(M m, a aVar, EntryRequestOfferResponseV2 entryRequestOfferResponseV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(entryRequestOfferResponseV2);
        if (z3 != null) {
            return (EntryRequestOfferResponseV2) z3;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(EntryRequestOfferResponseV2.class), set);
        osObjectBuilder.n1(aVar.e, entryRequestOfferResponseV2.getResult());
        osObjectBuilder.n1(aVar.f, entryRequestOfferResponseV2.getSeatBlockName());
        osObjectBuilder.n1(aVar.h, entryRequestOfferResponseV2.getShowSeatTypeValue());
        osObjectBuilder.h1(aVar.i, entryRequestOfferResponseV2.getSeatAmount());
        osObjectBuilder.h1(aVar.j, entryRequestOfferResponseV2.getTicketUseSeatAmount());
        osObjectBuilder.h1(aVar.k, entryRequestOfferResponseV2.getAdditionalSeatAmount());
        jp_tokyodisneyresort_portalapp_domain_apis_responses_EntryRequestOfferResponseV2RealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_entryrequestofferresponsev2realmproxyRn = rn(m, osObjectBuilder.o1());
        map.put(entryRequestOfferResponseV2, jp_tokyodisneyresort_portalapp_domain_apis_responses_entryrequestofferresponsev2realmproxyRn);
        W<RealmString> seats = entryRequestOfferResponseV2.getSeats();
        if (seats != null) {
            W<RealmString> seats2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_entryrequestofferresponsev2realmproxyRn.getSeats();
            seats2.clear();
            int i = 0;
            while (i < seats.size()) {
                RealmString realmString = seats.get(i);
                RealmString realmString2 = (RealmString) map.get(realmString);
                if (realmString2 != null) {
                    seats2.add(realmString2);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    M m3 = m;
                    boolean z8 = z;
                    Map<Z, io.realm.internal.o> map3 = map;
                    Set<EnumC1610u> set3 = set;
                    RealmString realmStringBn = jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m3, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m.Y().h(RealmString.class), realmString, z8, map3, set3);
                    m2 = m3;
                    z2 = z8;
                    map2 = map3;
                    set2 = set3;
                    seats2.add(realmStringBn);
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        M m4 = m;
        boolean z9 = z;
        Map<Z, io.realm.internal.o> map4 = map;
        Set<EnumC1610u> set4 = set;
        EntryRequestOfferFastPass fastPass = entryRequestOfferResponseV2.getFastPass();
        if (fastPass == null) {
            jp_tokyodisneyresort_portalapp_domain_apis_responses_entryrequestofferresponsev2realmproxyRn.mm(null);
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_entryrequestofferresponsev2realmproxyRn;
        }
        EntryRequestOfferFastPass entryRequestOfferFastPass = (EntryRequestOfferFastPass) map4.get(fastPass);
        if (entryRequestOfferFastPass != null) {
            jp_tokyodisneyresort_portalapp_domain_apis_responses_entryrequestofferresponsev2realmproxyRn.mm(entryRequestOfferFastPass);
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_entryrequestofferresponsev2realmproxyRn;
        }
        jp_tokyodisneyresort_portalapp_domain_apis_responses_entryrequestofferresponsev2realmproxyRn.mm(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferFastPassRealmProxy.bn(m4, (jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferFastPassRealmProxy.a) m4.Y().h(EntryRequestOfferFastPass.class), fastPass, z9, map4, set4));
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_entryrequestofferresponsev2realmproxyRn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntryRequestOfferResponseV2 in(M m, a aVar, EntryRequestOfferResponseV2 entryRequestOfferResponseV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((entryRequestOfferResponseV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestOfferResponseV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestOfferResponseV2;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return entryRequestOfferResponseV2;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(entryRequestOfferResponseV2);
        return z2 != null ? (EntryRequestOfferResponseV2) z2 : hn(m, aVar, entryRequestOfferResponseV2, z, map, set);
    }

    public static a jn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntryRequestOfferResponseV2 kn(EntryRequestOfferResponseV2 entryRequestOfferResponseV2, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        EntryRequestOfferResponseV2 entryRequestOfferResponseV3;
        if (i > i2 || entryRequestOfferResponseV2 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(entryRequestOfferResponseV2);
        if (aVar == null) {
            entryRequestOfferResponseV3 = new EntryRequestOfferResponseV2();
            map.put(entryRequestOfferResponseV2, new io.realm.internal.o.a<>(i, entryRequestOfferResponseV3));
        } else {
            if (i >= aVar.a) {
                return (EntryRequestOfferResponseV2) aVar.b;
            }
            EntryRequestOfferResponseV2 entryRequestOfferResponseV4 = (EntryRequestOfferResponseV2) aVar.b;
            aVar.a = i;
            entryRequestOfferResponseV3 = entryRequestOfferResponseV4;
        }
        entryRequestOfferResponseV3.j3(entryRequestOfferResponseV2.getResult());
        entryRequestOfferResponseV3.C3(entryRequestOfferResponseV2.getSeatBlockName());
        if (i == i2) {
            entryRequestOfferResponseV3.v3(null);
        } else {
            W<RealmString> seats = entryRequestOfferResponseV2.getSeats();
            W<RealmString> w = new W<>();
            entryRequestOfferResponseV3.v3(w);
            int i3 = i + 1;
            int size = seats.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(seats.get(i4), i3, i2, map));
            }
        }
        entryRequestOfferResponseV3.K2(entryRequestOfferResponseV2.getShowSeatTypeValue());
        entryRequestOfferResponseV3.g3(entryRequestOfferResponseV2.getSeatAmount());
        entryRequestOfferResponseV3.u3(entryRequestOfferResponseV2.getTicketUseSeatAmount());
        entryRequestOfferResponseV3.G3(entryRequestOfferResponseV2.getAdditionalSeatAmount());
        entryRequestOfferResponseV3.mm(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferFastPassRealmProxy.dn(entryRequestOfferResponseV2.getFastPass(), i + 1, i2, map));
        return entryRequestOfferResponseV3;
    }

    private static OsObjectSchemaInfo ln() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "EntryRequestOfferResponseV2", false, 8, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "result", realmFieldType, false, false, false);
        bVar.b("", "seatBlockName", realmFieldType, false, false, false);
        bVar.a("", "seats", RealmFieldType.LIST, "RealmString");
        bVar.b("", "showSeatTypeValue", realmFieldType, false, false, false);
        RealmFieldType realmFieldType2 = RealmFieldType.INTEGER;
        bVar.b("", "seatAmount", realmFieldType2, false, false, false);
        bVar.b("", "ticketUseSeatAmount", realmFieldType2, false, false, false);
        bVar.b("", "additionalSeatAmount", realmFieldType2, false, false, false);
        bVar.a("", "fastPass", RealmFieldType.OBJECT, "EntryRequestOfferFastPass");
        return bVar.d();
    }

    public static OsObjectSchemaInfo mn() {
        return l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long nn(M m, EntryRequestOfferResponseV2 entryRequestOfferResponseV2, Map<Z, Long> map) {
        if ((entryRequestOfferResponseV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestOfferResponseV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestOfferResponseV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EntryRequestOfferResponseV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestOfferResponseV2.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(entryRequestOfferResponseV2, Long.valueOf(jCreateRow));
        String result = entryRequestOfferResponseV2.getResult();
        if (result != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, result, false);
        }
        String seatBlockName = entryRequestOfferResponseV2.getSeatBlockName();
        if (seatBlockName != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, seatBlockName, false);
        }
        W<RealmString> seats = entryRequestOfferResponseV2.getSeats();
        if (seats != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.g);
            for (RealmString realmString : seats) {
                Long lValueOf = map.get(realmString);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        String showSeatTypeValue = entryRequestOfferResponseV2.getShowSeatTypeValue();
        if (showSeatTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, showSeatTypeValue, false);
        }
        Integer seatAmount = entryRequestOfferResponseV2.getSeatAmount();
        if (seatAmount != null) {
            Table.nativeSetLong(nativePtr, aVar.i, jCreateRow, seatAmount.longValue(), false);
        }
        Integer ticketUseSeatAmount = entryRequestOfferResponseV2.getTicketUseSeatAmount();
        if (ticketUseSeatAmount != null) {
            Table.nativeSetLong(nativePtr, aVar.j, jCreateRow, ticketUseSeatAmount.longValue(), false);
        }
        Integer additionalSeatAmount = entryRequestOfferResponseV2.getAdditionalSeatAmount();
        if (additionalSeatAmount != null) {
            Table.nativeSetLong(nativePtr, aVar.k, jCreateRow, additionalSeatAmount.longValue(), false);
        }
        EntryRequestOfferFastPass fastPass = entryRequestOfferResponseV2.getFastPass();
        if (fastPass != null) {
            Long lValueOf2 = map.get(fastPass);
            if (lValueOf2 == null) {
                lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferFastPassRealmProxy.gn(m, fastPass, map));
            }
            Table.nativeSetLink(nativePtr, aVar.l, jCreateRow, lValueOf2.longValue(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void on(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(EntryRequestOfferResponseV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestOfferResponseV2.class);
        while (it.hasNext()) {
            EntryRequestOfferResponseV2 entryRequestOfferResponseV2 = (EntryRequestOfferResponseV2) it.next();
            if (!map.containsKey(entryRequestOfferResponseV2)) {
                if ((entryRequestOfferResponseV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestOfferResponseV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entryRequestOfferResponseV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(entryRequestOfferResponseV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(entryRequestOfferResponseV2, Long.valueOf(jCreateRow));
                String result = entryRequestOfferResponseV2.getResult();
                if (result != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, result, false);
                }
                String seatBlockName = entryRequestOfferResponseV2.getSeatBlockName();
                if (seatBlockName != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, seatBlockName, false);
                }
                W<RealmString> seats = entryRequestOfferResponseV2.getSeats();
                if (seats != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.g);
                    for (RealmString realmString : seats) {
                        Long lValueOf = map.get(realmString);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
                String showSeatTypeValue = entryRequestOfferResponseV2.getShowSeatTypeValue();
                if (showSeatTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, showSeatTypeValue, false);
                }
                Integer seatAmount = entryRequestOfferResponseV2.getSeatAmount();
                if (seatAmount != null) {
                    Table.nativeSetLong(nativePtr, aVar.i, jCreateRow, seatAmount.longValue(), false);
                }
                Integer ticketUseSeatAmount = entryRequestOfferResponseV2.getTicketUseSeatAmount();
                if (ticketUseSeatAmount != null) {
                    Table.nativeSetLong(nativePtr, aVar.j, jCreateRow, ticketUseSeatAmount.longValue(), false);
                }
                Integer additionalSeatAmount = entryRequestOfferResponseV2.getAdditionalSeatAmount();
                if (additionalSeatAmount != null) {
                    Table.nativeSetLong(nativePtr, aVar.k, jCreateRow, additionalSeatAmount.longValue(), false);
                }
                EntryRequestOfferFastPass fastPass = entryRequestOfferResponseV2.getFastPass();
                if (fastPass != null) {
                    Long lValueOf2 = map.get(fastPass);
                    if (lValueOf2 == null) {
                        lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferFastPassRealmProxy.gn(m, fastPass, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.l, jCreateRow, lValueOf2.longValue(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long pn(M m, EntryRequestOfferResponseV2 entryRequestOfferResponseV2, Map<Z, Long> map) {
        if ((entryRequestOfferResponseV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestOfferResponseV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestOfferResponseV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EntryRequestOfferResponseV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestOfferResponseV2.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(entryRequestOfferResponseV2, Long.valueOf(jCreateRow));
        String result = entryRequestOfferResponseV2.getResult();
        if (result != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, result, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String seatBlockName = entryRequestOfferResponseV2.getSeatBlockName();
        if (seatBlockName != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, seatBlockName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.g);
        W<RealmString> seats = entryRequestOfferResponseV2.getSeats();
        if (seats == null || seats.size() != osList.Y()) {
            osList.K();
            if (seats != null) {
                for (RealmString realmString : seats) {
                    Long lValueOf = map.get(realmString);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = seats.size();
            for (int i = 0; i < size; i++) {
                RealmString realmString2 = seats.get(i);
                Long lValueOf2 = map.get(realmString2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString2, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        String showSeatTypeValue = entryRequestOfferResponseV2.getShowSeatTypeValue();
        if (showSeatTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, showSeatTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        Integer seatAmount = entryRequestOfferResponseV2.getSeatAmount();
        if (seatAmount != null) {
            Table.nativeSetLong(nativePtr, aVar.i, jCreateRow, seatAmount.longValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        }
        Integer ticketUseSeatAmount = entryRequestOfferResponseV2.getTicketUseSeatAmount();
        if (ticketUseSeatAmount != null) {
            Table.nativeSetLong(nativePtr, aVar.j, jCreateRow, ticketUseSeatAmount.longValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
        }
        Integer additionalSeatAmount = entryRequestOfferResponseV2.getAdditionalSeatAmount();
        if (additionalSeatAmount != null) {
            Table.nativeSetLong(nativePtr, aVar.k, jCreateRow, additionalSeatAmount.longValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
        }
        EntryRequestOfferFastPass fastPass = entryRequestOfferResponseV2.getFastPass();
        if (fastPass == null) {
            Table.nativeNullifyLink(nativePtr, aVar.l, jCreateRow);
            return jCreateRow;
        }
        Long lValueOf3 = map.get(fastPass);
        if (lValueOf3 == null) {
            lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferFastPassRealmProxy.in(m, fastPass, map));
        }
        Table.nativeSetLink(nativePtr, aVar.l, jCreateRow, lValueOf3.longValue(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void qn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table table;
        long j;
        long j2;
        long j3;
        Table tableN1 = m.n1(EntryRequestOfferResponseV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestOfferResponseV2.class);
        while (it.hasNext()) {
            EntryRequestOfferResponseV2 entryRequestOfferResponseV2 = (EntryRequestOfferResponseV2) it.next();
            if (!map.containsKey(entryRequestOfferResponseV2)) {
                if ((entryRequestOfferResponseV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestOfferResponseV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entryRequestOfferResponseV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(entryRequestOfferResponseV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(entryRequestOfferResponseV2, Long.valueOf(jCreateRow));
                String result = entryRequestOfferResponseV2.getResult();
                if (result != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, result, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String seatBlockName = entryRequestOfferResponseV2.getSeatBlockName();
                if (seatBlockName != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, seatBlockName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.g);
                W<RealmString> seats = entryRequestOfferResponseV2.getSeats();
                if (seats == null || seats.size() != osList.Y()) {
                    table = tableN1;
                    j = nativePtr;
                    j2 = jCreateRow;
                    osList.K();
                    if (seats != null) {
                        for (RealmString realmString : seats) {
                            Long lValueOf = map.get(realmString);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = seats.size();
                    int i = 0;
                    while (i < size) {
                        RealmString realmString2 = seats.get(i);
                        Long lValueOf2 = map.get(realmString2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                        i++;
                        seats = seats;
                        tableN1 = tableN1;
                        nativePtr = nativePtr;
                        jCreateRow = jCreateRow;
                    }
                    table = tableN1;
                    j = nativePtr;
                    j2 = jCreateRow;
                }
                String showSeatTypeValue = entryRequestOfferResponseV2.getShowSeatTypeValue();
                if (showSeatTypeValue != null) {
                    nativePtr = j;
                    j3 = j2;
                    Table.nativeSetString(nativePtr, aVar.h, j3, showSeatTypeValue, false);
                } else {
                    nativePtr = j;
                    j3 = j2;
                    Table.nativeSetNull(nativePtr, aVar.h, j3, false);
                }
                Integer seatAmount = entryRequestOfferResponseV2.getSeatAmount();
                if (seatAmount != null) {
                    Table.nativeSetLong(nativePtr, aVar.i, j3, seatAmount.longValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, j3, false);
                }
                Integer ticketUseSeatAmount = entryRequestOfferResponseV2.getTicketUseSeatAmount();
                if (ticketUseSeatAmount != null) {
                    Table.nativeSetLong(nativePtr, aVar.j, j3, ticketUseSeatAmount.longValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, j3, false);
                }
                Integer additionalSeatAmount = entryRequestOfferResponseV2.getAdditionalSeatAmount();
                if (additionalSeatAmount != null) {
                    Table.nativeSetLong(nativePtr, aVar.k, j3, additionalSeatAmount.longValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.k, j3, false);
                }
                EntryRequestOfferFastPass fastPass = entryRequestOfferResponseV2.getFastPass();
                if (fastPass != null) {
                    Long lValueOf3 = map.get(fastPass);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferFastPassRealmProxy.in(m, fastPass, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.l, j3, lValueOf3.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.l, j3);
                }
                tableN1 = table;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_EntryRequestOfferResponseV2RealmProxy rn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(EntryRequestOfferResponseV2.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_EntryRequestOfferResponseV2RealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_entryrequestofferresponsev2realmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_EntryRequestOfferResponseV2RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_entryrequestofferresponsev2realmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.EntryRequestOfferResponseV2, io.realm.InterfaceC1601s0
    public void C3(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                this.j.f().n(this.i.f);
                return;
            } else {
                this.j.f().a(this.i.f, str);
                return;
            }
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                qVarF.b().N(this.i.f, qVarF.T(), true);
            } else {
                qVarF.b().O(this.i.f, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.EntryRequestOfferResponseV2, io.realm.InterfaceC1601s0
    public void G3(Integer num) {
        if (!this.j.g()) {
            this.j.e().i();
            if (num == null) {
                this.j.f().n(this.i.k);
                return;
            } else {
                this.j.f().j(this.i.k, num.intValue());
                return;
            }
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (num == null) {
                qVarF.b().N(this.i.k, qVarF.T(), true);
            } else {
                qVarF.b().M(this.i.k, qVarF.T(), num.intValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.EntryRequestOfferResponseV2, io.realm.InterfaceC1601s0
    /* JADX INFO: renamed from: H3 */
    public String getSeatBlockName() {
        this.j.e().i();
        return this.j.f().O(this.i.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.EntryRequestOfferResponseV2, io.realm.InterfaceC1601s0
    /* JADX INFO: renamed from: J3 */
    public Integer getSeatAmount() {
        this.j.e().i();
        if (this.j.f().k(this.i.i)) {
            return null;
        }
        return Integer.valueOf((int) this.j.f().E(this.i.i));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.EntryRequestOfferResponseV2, io.realm.InterfaceC1601s0
    public void K2(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                this.j.f().n(this.i.h);
                return;
            } else {
                this.j.f().a(this.i.h, str);
                return;
            }
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                qVarF.b().N(this.i.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.i.h, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.j != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.i = (a) dVar.c();
        J<EntryRequestOfferResponseV2> j = new J<>(this);
        this.j = j;
        j.m(dVar.e());
        this.j.n(dVar.f());
        this.j.j(dVar.b());
        this.j.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.EntryRequestOfferResponseV2, io.realm.InterfaceC1601s0
    /* JADX INFO: renamed from: Qm */
    public EntryRequestOfferFastPass getFastPass() {
        this.j.e().i();
        if (this.j.f().N(this.i.l)) {
            return null;
        }
        return (EntryRequestOfferFastPass) this.j.e().Q(EntryRequestOfferFastPass.class, this.j.f().q(this.i.l), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.EntryRequestOfferResponseV2, io.realm.InterfaceC1601s0
    /* JADX INFO: renamed from: T2 */
    public String getShowSeatTypeValue() {
        this.j.e().i();
        return this.j.f().O(this.i.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.EntryRequestOfferResponseV2, io.realm.InterfaceC1601s0
    /* JADX INFO: renamed from: T3 */
    public Integer getTicketUseSeatAmount() {
        this.j.e().i();
        if (this.j.f().k(this.i.j)) {
            return null;
        }
        return Integer.valueOf((int) this.j.f().E(this.i.j));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.EntryRequestOfferResponseV2, io.realm.InterfaceC1601s0
    /* JADX INFO: renamed from: b4 */
    public W<RealmString> getSeats() {
        this.j.e().i();
        W<RealmString> w = this.k;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.j.f().G(this.i.g), this.j.e());
        this.k = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.EntryRequestOfferResponseV2, io.realm.InterfaceC1601s0
    /* JADX INFO: renamed from: d3 */
    public String getResult() {
        this.j.e().i();
        return this.j.f().O(this.i.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.EntryRequestOfferResponseV2, io.realm.InterfaceC1601s0
    /* JADX INFO: renamed from: e4 */
    public Integer getAdditionalSeatAmount() {
        this.j.e().i();
        if (this.j.f().k(this.i.k)) {
            return null;
        }
        return Integer.valueOf((int) this.j.f().E(this.i.k));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.EntryRequestOfferResponseV2, io.realm.InterfaceC1601s0
    public void g3(Integer num) {
        if (!this.j.g()) {
            this.j.e().i();
            if (num == null) {
                this.j.f().n(this.i.i);
                return;
            } else {
                this.j.f().j(this.i.i, num.intValue());
                return;
            }
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (num == null) {
                qVarF.b().N(this.i.i, qVarF.T(), true);
            } else {
                qVarF.b().M(this.i.i, qVarF.T(), num.intValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.EntryRequestOfferResponseV2, io.realm.InterfaceC1601s0
    public void j3(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                this.j.f().n(this.i.e);
                return;
            } else {
                this.j.f().a(this.i.e, str);
                return;
            }
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                qVarF.b().N(this.i.e, qVarF.T(), true);
            } else {
                qVarF.b().O(this.i.e, qVarF.T(), str, true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.EntryRequestOfferResponseV2, io.realm.InterfaceC1601s0
    public void mm(EntryRequestOfferFastPass entryRequestOfferFastPass) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.j.e();
        if (!this.j.g()) {
            this.j.e().i();
            if (entryRequestOfferFastPass == 0) {
                this.j.f().J(this.i.l);
                return;
            } else {
                this.j.b(entryRequestOfferFastPass);
                this.j.f().i(this.i.l, ((io.realm.internal.o) entryRequestOfferFastPass).wd().f().T());
                return;
            }
        }
        if (this.j.c()) {
            if (this.j.d().contains("fastPass")) {
                abstractC1490c0 = entryRequestOfferFastPass;
                return;
            }
            if (entryRequestOfferFastPass != 0) {
                boolean zWm = AbstractC1490c0.Wm(entryRequestOfferFastPass);
                abstractC1490c0 = entryRequestOfferFastPass;
                if (!zWm) {
                    abstractC1490c0 = (EntryRequestOfferFastPass) m.Z0(entryRequestOfferFastPass, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.j.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.i.l);
            } else {
                this.j.b(abstractC1490c0);
                qVarF.b().L(this.i.l, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.EntryRequestOfferResponseV2, io.realm.InterfaceC1601s0
    public void u3(Integer num) {
        if (!this.j.g()) {
            this.j.e().i();
            if (num == null) {
                this.j.f().n(this.i.j);
                return;
            } else {
                this.j.f().j(this.i.j, num.intValue());
                return;
            }
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (num == null) {
                qVarF.b().N(this.i.j, qVarF.T(), true);
            } else {
                qVarF.b().M(this.i.j, qVarF.T(), num.intValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.EntryRequestOfferResponseV2, io.realm.InterfaceC1601s0
    public void v3(W<RealmString> w) {
        int i = 0;
        if (this.j.g()) {
            if (!this.j.c() || this.j.d().contains("seats")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.j.e();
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
        this.j.e().i();
        OsList osListG = this.j.f().G(this.i.g);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.j.b(z);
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
            this.j.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.j;
    }
}
