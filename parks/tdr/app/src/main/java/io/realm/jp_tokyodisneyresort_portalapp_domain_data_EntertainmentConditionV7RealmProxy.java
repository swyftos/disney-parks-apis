package io.realm;

import io.realm.exceptions.RealmException;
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
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentConditionV7;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingV7;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy extends EntertainmentConditionV7 implements io.realm.internal.o, G1 {
    private static final OsObjectSchemaInfo j = jn();
    private a g;
    private J<EntertainmentConditionV7> h;
    private W<EntertainmentOperatingV7> i;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;

        a(OsSchemaInfo osSchemaInfo) {
            super(6);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("EntertainmentConditionV7");
            this.e = a("id", "id", osObjectSchemaInfoB);
            this.f = a("facilityCode", "facilityCode", osObjectSchemaInfoB);
            this.g = a("facilityStatusValue", "facilityStatusValue", osObjectSchemaInfoB);
            this.h = a("facilityStatusMessage", "facilityStatusMessage", osObjectSchemaInfoB);
            this.i = a("premierAccessStatusValue", "premierAccessStatusValue", osObjectSchemaInfoB);
            this.j = a("operatings", "operatings", osObjectSchemaInfoB);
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
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy() {
        this.h.k();
    }

    public static EntertainmentConditionV7 fn(M m, a aVar, EntertainmentConditionV7 entertainmentConditionV7, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(entertainmentConditionV7);
        if (z3 != null) {
            return (EntertainmentConditionV7) z3;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(EntertainmentConditionV7.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(entertainmentConditionV7.getId()));
        osObjectBuilder.n1(aVar.f, entertainmentConditionV7.getFacilityCode());
        osObjectBuilder.n1(aVar.g, entertainmentConditionV7.getFacilityStatusValue());
        osObjectBuilder.n1(aVar.h, entertainmentConditionV7.getFacilityStatusMessage());
        osObjectBuilder.n1(aVar.i, entertainmentConditionV7.getPremierAccessStatusValue());
        jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy jp_tokyodisneyresort_portalapp_domain_data_entertainmentconditionv7realmproxyPn = pn(m, osObjectBuilder.o1());
        map.put(entertainmentConditionV7, jp_tokyodisneyresort_portalapp_domain_data_entertainmentconditionv7realmproxyPn);
        W<EntertainmentOperatingV7> operatings = entertainmentConditionV7.getOperatings();
        if (operatings != null) {
            W<EntertainmentOperatingV7> operatings2 = jp_tokyodisneyresort_portalapp_domain_data_entertainmentconditionv7realmproxyPn.getOperatings();
            operatings2.clear();
            int i = 0;
            while (i < operatings.size()) {
                EntertainmentOperatingV7 entertainmentOperatingV7 = operatings.get(i);
                EntertainmentOperatingV7 entertainmentOperatingV8 = (EntertainmentOperatingV7) map.get(entertainmentOperatingV7);
                if (entertainmentOperatingV8 != null) {
                    operatings2.add(entertainmentOperatingV8);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    operatings2.add(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingV7RealmProxy.ln(m2, (jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingV7RealmProxy.a) m.Y().h(EntertainmentOperatingV7.class), entertainmentOperatingV7, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_data_entertainmentconditionv7realmproxyPn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntertainmentConditionV7 gn(M m, a aVar, EntertainmentConditionV7 entertainmentConditionV7, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((entertainmentConditionV7 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entertainmentConditionV7)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entertainmentConditionV7;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return entertainmentConditionV7;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(entertainmentConditionV7);
        if (oVar2 != null) {
            return (EntertainmentConditionV7) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy jp_tokyodisneyresort_portalapp_domain_data_entertainmentconditionv7realmproxy = null;
        if (z) {
            Table tableN1 = m.n1(EntertainmentConditionV7.class);
            long jG = tableN1.g(aVar.e, entertainmentConditionV7.getId());
            if (jG == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jG), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_entertainmentconditionv7realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy();
                    map.put(entertainmentConditionV7, jp_tokyodisneyresort_portalapp_domain_data_entertainmentconditionv7realmproxy);
                    dVar.a();
                    z2 = z;
                } catch (Throwable th) {
                    dVar.a();
                    throw th;
                }
            }
        } else {
            z2 = z;
        }
        return z2 ? qn(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_entertainmentconditionv7realmproxy, entertainmentConditionV7, map, set) : fn(m, aVar, entertainmentConditionV7, z, map, set);
    }

    public static a hn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntertainmentConditionV7 in(EntertainmentConditionV7 entertainmentConditionV7, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        EntertainmentConditionV7 entertainmentConditionV8;
        if (i > i2 || entertainmentConditionV7 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(entertainmentConditionV7);
        if (aVar == null) {
            entertainmentConditionV8 = new EntertainmentConditionV7();
            map.put(entertainmentConditionV7, new io.realm.internal.o.a<>(i, entertainmentConditionV8));
        } else {
            if (i >= aVar.a) {
                return (EntertainmentConditionV7) aVar.b;
            }
            EntertainmentConditionV7 entertainmentConditionV9 = (EntertainmentConditionV7) aVar.b;
            aVar.a = i;
            entertainmentConditionV8 = entertainmentConditionV9;
        }
        entertainmentConditionV8.d(entertainmentConditionV7.getId());
        entertainmentConditionV8.g(entertainmentConditionV7.getFacilityCode());
        entertainmentConditionV8.j1(entertainmentConditionV7.getFacilityStatusValue());
        entertainmentConditionV8.n1(entertainmentConditionV7.getFacilityStatusMessage());
        entertainmentConditionV8.T5(entertainmentConditionV7.getPremierAccessStatusValue());
        if (i == i2) {
            entertainmentConditionV8.m1(null);
            return entertainmentConditionV8;
        }
        W<EntertainmentOperatingV7> operatings = entertainmentConditionV7.getOperatings();
        W<EntertainmentOperatingV7> w = new W<>();
        entertainmentConditionV8.m1(w);
        int i3 = i + 1;
        int size = operatings.size();
        for (int i4 = 0; i4 < size; i4++) {
            w.add(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingV7RealmProxy.nn(operatings.get(i4), i3, i2, map));
        }
        return entertainmentConditionV8;
    }

    private static OsObjectSchemaInfo jn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "EntertainmentConditionV7", false, 6, 0);
        bVar.b("", "id", RealmFieldType.INTEGER, true, false, true);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "facilityCode", realmFieldType, false, false, true);
        bVar.b("", "facilityStatusValue", realmFieldType, false, false, false);
        bVar.b("", "facilityStatusMessage", realmFieldType, false, false, false);
        bVar.b("", "premierAccessStatusValue", realmFieldType, false, false, false);
        bVar.a("", "operatings", RealmFieldType.LIST, "EntertainmentOperatingV7");
        return bVar.d();
    }

    public static OsObjectSchemaInfo kn() {
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long ln(M m, EntertainmentConditionV7 entertainmentConditionV7, Map<Z, Long> map) {
        if ((entertainmentConditionV7 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entertainmentConditionV7)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entertainmentConditionV7;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EntertainmentConditionV7.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntertainmentConditionV7.class);
        long j2 = aVar.e;
        Long lValueOf = Long.valueOf(entertainmentConditionV7.getId());
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j2, entertainmentConditionV7.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(entertainmentConditionV7.getId()));
        } else {
            Table.Q(lValueOf);
        }
        map.put(entertainmentConditionV7, Long.valueOf(jNativeFindFirstInt));
        String facilityCode = entertainmentConditionV7.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, facilityCode, false);
        }
        String facilityStatusValue = entertainmentConditionV7.getFacilityStatusValue();
        if (facilityStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, facilityStatusValue, false);
        }
        String facilityStatusMessage = entertainmentConditionV7.getFacilityStatusMessage();
        if (facilityStatusMessage != null) {
            Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, facilityStatusMessage, false);
        }
        String premierAccessStatusValue = entertainmentConditionV7.getPremierAccessStatusValue();
        if (premierAccessStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, premierAccessStatusValue, false);
        }
        W<EntertainmentOperatingV7> operatings = entertainmentConditionV7.getOperatings();
        if (operatings != null) {
            OsList osList = new OsList(tableN1.v(jNativeFindFirstInt), aVar.j);
            for (EntertainmentOperatingV7 entertainmentOperatingV7 : operatings) {
                Long lValueOf2 = map.get(entertainmentOperatingV7);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingV7RealmProxy.qn(m, entertainmentOperatingV7, map));
                }
                osList.k(lValueOf2.longValue());
            }
        }
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void mn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(EntertainmentConditionV7.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntertainmentConditionV7.class);
        long j2 = aVar.e;
        while (it.hasNext()) {
            EntertainmentConditionV7 entertainmentConditionV7 = (EntertainmentConditionV7) it.next();
            if (!map.containsKey(entertainmentConditionV7)) {
                if ((entertainmentConditionV7 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entertainmentConditionV7)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entertainmentConditionV7;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(entertainmentConditionV7, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                Long lValueOf = Long.valueOf(entertainmentConditionV7.getId());
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j2, entertainmentConditionV7.getId());
                long j3 = j2;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j3, Long.valueOf(entertainmentConditionV7.getId()));
                } else {
                    Table.Q(lValueOf);
                }
                map.put(entertainmentConditionV7, Long.valueOf(jNativeFindFirstInt));
                String facilityCode = entertainmentConditionV7.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, facilityCode, false);
                }
                String facilityStatusValue = entertainmentConditionV7.getFacilityStatusValue();
                if (facilityStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, facilityStatusValue, false);
                }
                String facilityStatusMessage = entertainmentConditionV7.getFacilityStatusMessage();
                if (facilityStatusMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, facilityStatusMessage, false);
                }
                String premierAccessStatusValue = entertainmentConditionV7.getPremierAccessStatusValue();
                if (premierAccessStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, premierAccessStatusValue, false);
                }
                W<EntertainmentOperatingV7> operatings = entertainmentConditionV7.getOperatings();
                if (operatings != null) {
                    OsList osList = new OsList(tableN1.v(jNativeFindFirstInt), aVar.j);
                    for (EntertainmentOperatingV7 entertainmentOperatingV7 : operatings) {
                        Long lValueOf2 = map.get(entertainmentOperatingV7);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingV7RealmProxy.qn(m, entertainmentOperatingV7, map));
                        }
                        osList.k(lValueOf2.longValue());
                    }
                }
                j2 = j3;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long nn(M m, EntertainmentConditionV7 entertainmentConditionV7, Map<Z, Long> map) {
        if ((entertainmentConditionV7 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entertainmentConditionV7)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entertainmentConditionV7;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EntertainmentConditionV7.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntertainmentConditionV7.class);
        long j2 = aVar.e;
        entertainmentConditionV7.getId();
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j2, entertainmentConditionV7.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(entertainmentConditionV7.getId()));
        }
        map.put(entertainmentConditionV7, Long.valueOf(jNativeFindFirstInt));
        String facilityCode = entertainmentConditionV7.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, facilityCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
        }
        String facilityStatusValue = entertainmentConditionV7.getFacilityStatusValue();
        if (facilityStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, facilityStatusValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
        }
        String facilityStatusMessage = entertainmentConditionV7.getFacilityStatusMessage();
        if (facilityStatusMessage != null) {
            Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, facilityStatusMessage, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jNativeFindFirstInt, false);
        }
        String premierAccessStatusValue = entertainmentConditionV7.getPremierAccessStatusValue();
        if (premierAccessStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, premierAccessStatusValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
        }
        OsList osList = new OsList(tableN1.v(jNativeFindFirstInt), aVar.j);
        W<EntertainmentOperatingV7> operatings = entertainmentConditionV7.getOperatings();
        if (operatings == null || operatings.size() != osList.Y()) {
            osList.K();
            if (operatings != null) {
                for (EntertainmentOperatingV7 entertainmentOperatingV7 : operatings) {
                    Long lValueOf = map.get(entertainmentOperatingV7);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingV7RealmProxy.sn(m, entertainmentOperatingV7, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = operatings.size();
            for (int i = 0; i < size; i++) {
                EntertainmentOperatingV7 entertainmentOperatingV8 = operatings.get(i);
                Long lValueOf2 = map.get(entertainmentOperatingV8);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingV7RealmProxy.sn(m, entertainmentOperatingV8, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void on(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        a aVar;
        Table table;
        long j2;
        Table tableN1 = m.n1(EntertainmentConditionV7.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar2 = (a) m.Y().h(EntertainmentConditionV7.class);
        long j3 = aVar2.e;
        while (it.hasNext()) {
            EntertainmentConditionV7 entertainmentConditionV7 = (EntertainmentConditionV7) it.next();
            if (!map.containsKey(entertainmentConditionV7)) {
                if ((entertainmentConditionV7 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entertainmentConditionV7)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entertainmentConditionV7;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(entertainmentConditionV7, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                entertainmentConditionV7.getId();
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j3, entertainmentConditionV7.getId());
                long j4 = j3;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j4, Long.valueOf(entertainmentConditionV7.getId()));
                }
                map.put(entertainmentConditionV7, Long.valueOf(jNativeFindFirstInt));
                String facilityCode = entertainmentConditionV7.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar2.f, jNativeFindFirstInt, facilityCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar2.f, jNativeFindFirstInt, false);
                }
                String facilityStatusValue = entertainmentConditionV7.getFacilityStatusValue();
                if (facilityStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar2.g, jNativeFindFirstInt, facilityStatusValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar2.g, jNativeFindFirstInt, false);
                }
                String facilityStatusMessage = entertainmentConditionV7.getFacilityStatusMessage();
                if (facilityStatusMessage != null) {
                    Table.nativeSetString(nativePtr, aVar2.h, jNativeFindFirstInt, facilityStatusMessage, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar2.h, jNativeFindFirstInt, false);
                }
                String premierAccessStatusValue = entertainmentConditionV7.getPremierAccessStatusValue();
                if (premierAccessStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar2.i, jNativeFindFirstInt, premierAccessStatusValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar2.i, jNativeFindFirstInt, false);
                }
                OsList osList = new OsList(tableN1.v(jNativeFindFirstInt), aVar2.j);
                W<EntertainmentOperatingV7> operatings = entertainmentConditionV7.getOperatings();
                if (operatings == null || operatings.size() != osList.Y()) {
                    aVar = aVar2;
                    table = tableN1;
                    j2 = nativePtr;
                    osList.K();
                    if (operatings != null) {
                        for (EntertainmentOperatingV7 entertainmentOperatingV7 : operatings) {
                            Long lValueOf = map.get(entertainmentOperatingV7);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingV7RealmProxy.sn(m, entertainmentOperatingV7, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = operatings.size();
                    int i = 0;
                    while (i < size) {
                        EntertainmentOperatingV7 entertainmentOperatingV8 = operatings.get(i);
                        Long lValueOf2 = map.get(entertainmentOperatingV8);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingV7RealmProxy.sn(m, entertainmentOperatingV8, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                        i++;
                        tableN1 = tableN1;
                        aVar2 = aVar2;
                        nativePtr = nativePtr;
                    }
                    aVar = aVar2;
                    table = tableN1;
                    j2 = nativePtr;
                }
                tableN1 = table;
                aVar2 = aVar;
                j3 = j4;
                nativePtr = j2;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy pn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(EntertainmentConditionV7.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy jp_tokyodisneyresort_portalapp_domain_data_entertainmentconditionv7realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_entertainmentconditionv7realmproxy;
    }

    static EntertainmentConditionV7 qn(M m, a aVar, EntertainmentConditionV7 entertainmentConditionV7, EntertainmentConditionV7 entertainmentConditionV8, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(EntertainmentConditionV7.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(entertainmentConditionV8.getId()));
        osObjectBuilder.n1(aVar.f, entertainmentConditionV8.getFacilityCode());
        osObjectBuilder.n1(aVar.g, entertainmentConditionV8.getFacilityStatusValue());
        osObjectBuilder.n1(aVar.h, entertainmentConditionV8.getFacilityStatusMessage());
        osObjectBuilder.n1(aVar.i, entertainmentConditionV8.getPremierAccessStatusValue());
        W<EntertainmentOperatingV7> operatings = entertainmentConditionV8.getOperatings();
        if (operatings != null) {
            W w = new W();
            int i = 0;
            while (i < operatings.size()) {
                EntertainmentOperatingV7 entertainmentOperatingV7 = operatings.get(i);
                EntertainmentOperatingV7 entertainmentOperatingV8 = (EntertainmentOperatingV7) map.get(entertainmentOperatingV7);
                if (entertainmentOperatingV8 != null) {
                    w.add(entertainmentOperatingV8);
                    m2 = m;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    map2 = map;
                    set2 = set;
                    w.add(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingV7RealmProxy.ln(m2, (jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingV7RealmProxy.a) m.Y().h(EntertainmentOperatingV7.class), entertainmentOperatingV7, true, map2, set2));
                }
                i++;
                m = m2;
                map = map2;
                set = set2;
            }
            osObjectBuilder.m1(aVar.j, w);
        } else {
            osObjectBuilder.m1(aVar.j, new W());
        }
        osObjectBuilder.p1();
        return entertainmentConditionV7;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.h != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.g = (a) dVar.c();
        J<EntertainmentConditionV7> j2 = new J<>(this);
        this.h = j2;
        j2.m(dVar.e());
        this.h.n(dVar.f());
        this.h.j(dVar.b());
        this.h.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentConditionV7, io.realm.G1
    public void T5(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                this.h.f().n(this.g.i);
                return;
            } else {
                this.h.f().a(this.g.i, str);
                return;
            }
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                qVarF.b().N(this.g.i, qVarF.T(), true);
            } else {
                qVarF.b().O(this.g.i, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentConditionV7, io.realm.G1
    /* JADX INFO: renamed from: Z0 */
    public String getFacilityStatusMessage() {
        this.h.e().i();
        return this.h.f().O(this.g.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentConditionV7, io.realm.G1
    /* JADX INFO: renamed from: a */
    public long getId() {
        this.h.e().i();
        return this.h.f().E(this.g.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentConditionV7, io.realm.G1
    /* JADX INFO: renamed from: a1 */
    public String getFacilityStatusValue() {
        this.h.e().i();
        return this.h.f().O(this.g.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentConditionV7, io.realm.G1
    public void d(long j2) {
        if (this.h.g()) {
            return;
        }
        this.h.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentConditionV7, io.realm.G1
    /* JADX INFO: renamed from: f */
    public String getFacilityCode() {
        this.h.e().i();
        return this.h.f().O(this.g.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentConditionV7, io.realm.G1
    public void g(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            this.h.f().a(this.g.f, str);
            return;
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            qVarF.b().O(this.g.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentConditionV7, io.realm.G1
    public void j1(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                this.h.f().n(this.g.g);
                return;
            } else {
                this.h.f().a(this.g.g, str);
                return;
            }
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                qVarF.b().N(this.g.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.g.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentConditionV7, io.realm.G1
    /* JADX INFO: renamed from: k1 */
    public W<EntertainmentOperatingV7> getOperatings() {
        this.h.e().i();
        W<EntertainmentOperatingV7> w = this.i;
        if (w != null) {
            return w;
        }
        W<EntertainmentOperatingV7> w2 = new W<>(EntertainmentOperatingV7.class, this.h.f().G(this.g.j), this.h.e());
        this.i = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentConditionV7, io.realm.G1
    public void m1(W<EntertainmentOperatingV7> w) {
        int i = 0;
        if (this.h.g()) {
            if (!this.h.c() || this.h.d().contains("operatings")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.h.e();
                W<EntertainmentOperatingV7> w2 = new W<>();
                for (EntertainmentOperatingV7 entertainmentOperatingV7 : w) {
                    if (entertainmentOperatingV7 == null || AbstractC1490c0.Wm(entertainmentOperatingV7)) {
                        w2.add(entertainmentOperatingV7);
                    } else {
                        w2.add((EntertainmentOperatingV7) m.Z0(entertainmentOperatingV7, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.h.e().i();
        OsList osListG = this.h.f().G(this.g.j);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (EntertainmentOperatingV7) w.get(i);
                this.h.b(z);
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
            Z z2 = (EntertainmentOperatingV7) w.get(i);
            this.h.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentConditionV7, io.realm.G1
    public void n1(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                this.h.f().n(this.g.h);
                return;
            } else {
                this.h.f().a(this.g.h, str);
                return;
            }
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                qVarF.b().N(this.g.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.g.h, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentConditionV7, io.realm.G1
    /* JADX INFO: renamed from: p4 */
    public String getPremierAccessStatusValue() {
        this.h.e().i();
        return this.h.f().O(this.g.i);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.h;
    }
}
