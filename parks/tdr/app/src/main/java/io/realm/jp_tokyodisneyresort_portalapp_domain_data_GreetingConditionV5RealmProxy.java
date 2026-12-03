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
import jp.tokyodisneyresort.portalapp.domain.data.CameramanConditionV2;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingV5;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy extends GreetingConditionV5 implements io.realm.internal.o, InterfaceC1583o2 {
    private static final OsObjectSchemaInfo m = nn();
    private a j;
    private J<GreetingConditionV5> k;
    private W<GreetingOperatingV5> l;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;
        long k;
        long l;
        long m;

        a(OsSchemaInfo osSchemaInfo) {
            super(9);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("GreetingConditionV5");
            this.e = a("id", "id", osObjectSchemaInfoB);
            this.f = a("facilityCode", "facilityCode", osObjectSchemaInfoB);
            this.g = a("facilityStatusValue", "facilityStatusValue", osObjectSchemaInfoB);
            this.h = a("facilityStatusMessage", "facilityStatusMessage", osObjectSchemaInfoB);
            this.i = a("standbyTime", "standbyTime", osObjectSchemaInfoB);
            this.j = a("standbyTimeDisplayTypeValue", "standbyTimeDisplayTypeValue", osObjectSchemaInfoB);
            this.k = a("entryRequestConditionStatusValue", "entryRequestConditionStatusValue", osObjectSchemaInfoB);
            this.l = a("operatings", "operatings", osObjectSchemaInfoB);
            this.m = a("cameraman", "cameraman", osObjectSchemaInfoB);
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
            aVar2.m = aVar.m;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy() {
        this.k.k();
    }

    public static GreetingConditionV5 jn(M m2, a aVar, GreetingConditionV5 greetingConditionV5, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m3;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(greetingConditionV5);
        if (z3 != null) {
            return (GreetingConditionV5) z3;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m2.n1(GreetingConditionV5.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(greetingConditionV5.getId()));
        osObjectBuilder.n1(aVar.f, greetingConditionV5.getFacilityCode());
        osObjectBuilder.n1(aVar.g, greetingConditionV5.getFacilityStatusValue());
        osObjectBuilder.n1(aVar.h, greetingConditionV5.getFacilityStatusMessage());
        osObjectBuilder.h1(aVar.i, greetingConditionV5.getStandbyTime());
        osObjectBuilder.n1(aVar.j, greetingConditionV5.getStandbyTimeDisplayTypeValue());
        osObjectBuilder.n1(aVar.k, greetingConditionV5.getEntryRequestConditionStatusValue());
        jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy jp_tokyodisneyresort_portalapp_domain_data_greetingconditionv5realmproxyTn = tn(m2, osObjectBuilder.o1());
        map.put(greetingConditionV5, jp_tokyodisneyresort_portalapp_domain_data_greetingconditionv5realmproxyTn);
        W<GreetingOperatingV5> operatings = greetingConditionV5.getOperatings();
        if (operatings != null) {
            W<GreetingOperatingV5> operatings2 = jp_tokyodisneyresort_portalapp_domain_data_greetingconditionv5realmproxyTn.getOperatings();
            operatings2.clear();
            int i = 0;
            while (i < operatings.size()) {
                GreetingOperatingV5 greetingOperatingV5 = operatings.get(i);
                GreetingOperatingV5 greetingOperatingV6 = (GreetingOperatingV5) map.get(greetingOperatingV5);
                if (greetingOperatingV6 != null) {
                    operatings2.add(greetingOperatingV6);
                    m3 = m2;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    M m4 = m2;
                    boolean z8 = z;
                    Map<Z, io.realm.internal.o> map3 = map;
                    Set<EnumC1610u> set3 = set;
                    GreetingOperatingV5 greetingOperatingV5In = jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingV5RealmProxy.in(m4, (jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingV5RealmProxy.a) m2.Y().h(GreetingOperatingV5.class), greetingOperatingV5, z8, map3, set3);
                    m3 = m4;
                    z2 = z8;
                    map2 = map3;
                    set2 = set3;
                    operatings2.add(greetingOperatingV5In);
                }
                i++;
                m2 = m3;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        M m9 = m2;
        boolean z9 = z;
        Map<Z, io.realm.internal.o> map4 = map;
        Set<EnumC1610u> set4 = set;
        CameramanConditionV2 cameraman = greetingConditionV5.getCameraman();
        if (cameraman == null) {
            jp_tokyodisneyresort_portalapp_domain_data_greetingconditionv5realmproxyTn.H2(null);
            return jp_tokyodisneyresort_portalapp_domain_data_greetingconditionv5realmproxyTn;
        }
        CameramanConditionV2 cameramanConditionV2 = (CameramanConditionV2) map4.get(cameraman);
        if (cameramanConditionV2 != null) {
            jp_tokyodisneyresort_portalapp_domain_data_greetingconditionv5realmproxyTn.H2(cameramanConditionV2);
            return jp_tokyodisneyresort_portalapp_domain_data_greetingconditionv5realmproxyTn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_greetingconditionv5realmproxyTn.H2(jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.fn(m9, (jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.a) m9.Y().h(CameramanConditionV2.class), cameraman, z9, map4, set4));
        return jp_tokyodisneyresort_portalapp_domain_data_greetingconditionv5realmproxyTn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static GreetingConditionV5 kn(M m2, a aVar, GreetingConditionV5 greetingConditionV5, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((greetingConditionV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(greetingConditionV5)) {
            io.realm.internal.o oVar = (io.realm.internal.o) greetingConditionV5;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m2.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m2.getPath())) {
                    return greetingConditionV5;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(greetingConditionV5);
        if (oVar2 != null) {
            return (GreetingConditionV5) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy jp_tokyodisneyresort_portalapp_domain_data_greetingconditionv5realmproxy = null;
        if (z) {
            Table tableN1 = m2.n1(GreetingConditionV5.class);
            long jG = tableN1.g(aVar.e, greetingConditionV5.getId());
            if (jG == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m2, tableN1.v(jG), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_greetingconditionv5realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy();
                    map.put(greetingConditionV5, jp_tokyodisneyresort_portalapp_domain_data_greetingconditionv5realmproxy);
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
        return z2 ? un(m2, aVar, jp_tokyodisneyresort_portalapp_domain_data_greetingconditionv5realmproxy, greetingConditionV5, map, set) : jn(m2, aVar, greetingConditionV5, z, map, set);
    }

    public static a ln(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static GreetingConditionV5 mn(GreetingConditionV5 greetingConditionV5, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        GreetingConditionV5 greetingConditionV6;
        if (i > i2 || greetingConditionV5 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(greetingConditionV5);
        if (aVar == null) {
            greetingConditionV6 = new GreetingConditionV5();
            map.put(greetingConditionV5, new io.realm.internal.o.a<>(i, greetingConditionV6));
        } else {
            if (i >= aVar.a) {
                return (GreetingConditionV5) aVar.b;
            }
            GreetingConditionV5 greetingConditionV7 = (GreetingConditionV5) aVar.b;
            aVar.a = i;
            greetingConditionV6 = greetingConditionV7;
        }
        greetingConditionV6.d(greetingConditionV5.getId());
        greetingConditionV6.g(greetingConditionV5.getFacilityCode());
        greetingConditionV6.j1(greetingConditionV5.getFacilityStatusValue());
        greetingConditionV6.n1(greetingConditionV5.getFacilityStatusMessage());
        greetingConditionV6.G2(greetingConditionV5.getStandbyTime());
        greetingConditionV6.N1(greetingConditionV5.getStandbyTimeDisplayTypeValue());
        greetingConditionV6.V5(greetingConditionV5.getEntryRequestConditionStatusValue());
        if (i == i2) {
            greetingConditionV6.m1(null);
        } else {
            W<GreetingOperatingV5> operatings = greetingConditionV5.getOperatings();
            W<GreetingOperatingV5> w = new W<>();
            greetingConditionV6.m1(w);
            int i3 = i + 1;
            int size = operatings.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingV5RealmProxy.kn(operatings.get(i4), i3, i2, map));
            }
        }
        greetingConditionV6.H2(jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.hn(greetingConditionV5.getCameraman(), i + 1, i2, map));
        return greetingConditionV6;
    }

    private static OsObjectSchemaInfo nn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "GreetingConditionV5", false, 9, 0);
        RealmFieldType realmFieldType = RealmFieldType.INTEGER;
        bVar.b("", "id", realmFieldType, true, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.STRING;
        bVar.b("", "facilityCode", realmFieldType2, false, false, true);
        bVar.b("", "facilityStatusValue", realmFieldType2, false, false, false);
        bVar.b("", "facilityStatusMessage", realmFieldType2, false, false, false);
        bVar.b("", "standbyTime", realmFieldType, false, false, false);
        bVar.b("", "standbyTimeDisplayTypeValue", realmFieldType2, false, false, true);
        bVar.b("", "entryRequestConditionStatusValue", realmFieldType2, false, false, false);
        bVar.a("", "operatings", RealmFieldType.LIST, "GreetingOperatingV5");
        bVar.a("", "cameraman", RealmFieldType.OBJECT, "CameramanConditionV2");
        return bVar.d();
    }

    public static OsObjectSchemaInfo on() {
        return m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long pn(M m2, GreetingConditionV5 greetingConditionV5, Map<Z, Long> map) {
        if ((greetingConditionV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(greetingConditionV5)) {
            io.realm.internal.o oVar = (io.realm.internal.o) greetingConditionV5;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m2.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m2.n1(GreetingConditionV5.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m2.Y().h(GreetingConditionV5.class);
        long j = aVar.e;
        Long lValueOf = Long.valueOf(greetingConditionV5.getId());
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, greetingConditionV5.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(greetingConditionV5.getId()));
        } else {
            Table.Q(lValueOf);
        }
        map.put(greetingConditionV5, Long.valueOf(jNativeFindFirstInt));
        String facilityCode = greetingConditionV5.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, facilityCode, false);
        }
        String facilityStatusValue = greetingConditionV5.getFacilityStatusValue();
        if (facilityStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, facilityStatusValue, false);
        }
        String facilityStatusMessage = greetingConditionV5.getFacilityStatusMessage();
        if (facilityStatusMessage != null) {
            Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, facilityStatusMessage, false);
        }
        Integer standbyTime = greetingConditionV5.getStandbyTime();
        if (standbyTime != null) {
            Table.nativeSetLong(nativePtr, aVar.i, jNativeFindFirstInt, standbyTime.longValue(), false);
        }
        String standbyTimeDisplayTypeValue = greetingConditionV5.getStandbyTimeDisplayTypeValue();
        if (standbyTimeDisplayTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.j, jNativeFindFirstInt, standbyTimeDisplayTypeValue, false);
        }
        String entryRequestConditionStatusValue = greetingConditionV5.getEntryRequestConditionStatusValue();
        if (entryRequestConditionStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.k, jNativeFindFirstInt, entryRequestConditionStatusValue, false);
        }
        W<GreetingOperatingV5> operatings = greetingConditionV5.getOperatings();
        if (operatings != null) {
            OsList osList = new OsList(tableN1.v(jNativeFindFirstInt), aVar.l);
            for (GreetingOperatingV5 greetingOperatingV5 : operatings) {
                Long lValueOf2 = map.get(greetingOperatingV5);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingV5RealmProxy.nn(m2, greetingOperatingV5, map));
                }
                osList.k(lValueOf2.longValue());
            }
        }
        CameramanConditionV2 cameraman = greetingConditionV5.getCameraman();
        if (cameraman != null) {
            Long lValueOf3 = map.get(cameraman);
            if (lValueOf3 == null) {
                lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.kn(m2, cameraman, map));
            }
            Table.nativeSetLink(nativePtr, aVar.m, jNativeFindFirstInt, lValueOf3.longValue(), false);
        }
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void qn(M m2, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m2.n1(GreetingConditionV5.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m2.Y().h(GreetingConditionV5.class);
        long j = aVar.e;
        while (it.hasNext()) {
            GreetingConditionV5 greetingConditionV5 = (GreetingConditionV5) it.next();
            if (!map.containsKey(greetingConditionV5)) {
                if ((greetingConditionV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(greetingConditionV5)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) greetingConditionV5;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m2.getPath())) {
                        map.put(greetingConditionV5, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                Long lValueOf = Long.valueOf(greetingConditionV5.getId());
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, greetingConditionV5.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(greetingConditionV5.getId()));
                } else {
                    Table.Q(lValueOf);
                }
                map.put(greetingConditionV5, Long.valueOf(jNativeFindFirstInt));
                String facilityCode = greetingConditionV5.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, facilityCode, false);
                }
                String facilityStatusValue = greetingConditionV5.getFacilityStatusValue();
                if (facilityStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, facilityStatusValue, false);
                }
                String facilityStatusMessage = greetingConditionV5.getFacilityStatusMessage();
                if (facilityStatusMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, facilityStatusMessage, false);
                }
                Integer standbyTime = greetingConditionV5.getStandbyTime();
                if (standbyTime != null) {
                    Table.nativeSetLong(nativePtr, aVar.i, jNativeFindFirstInt, standbyTime.longValue(), false);
                }
                String standbyTimeDisplayTypeValue = greetingConditionV5.getStandbyTimeDisplayTypeValue();
                if (standbyTimeDisplayTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jNativeFindFirstInt, standbyTimeDisplayTypeValue, false);
                }
                String entryRequestConditionStatusValue = greetingConditionV5.getEntryRequestConditionStatusValue();
                if (entryRequestConditionStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.k, jNativeFindFirstInt, entryRequestConditionStatusValue, false);
                }
                W<GreetingOperatingV5> operatings = greetingConditionV5.getOperatings();
                if (operatings != null) {
                    OsList osList = new OsList(tableN1.v(jNativeFindFirstInt), aVar.l);
                    for (GreetingOperatingV5 greetingOperatingV5 : operatings) {
                        Long lValueOf2 = map.get(greetingOperatingV5);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingV5RealmProxy.nn(m2, greetingOperatingV5, map));
                        }
                        osList.k(lValueOf2.longValue());
                    }
                }
                CameramanConditionV2 cameraman = greetingConditionV5.getCameraman();
                if (cameraman != null) {
                    Long lValueOf3 = map.get(cameraman);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.kn(m2, cameraman, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.m, jNativeFindFirstInt, lValueOf3.longValue(), false);
                }
                j = j2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long rn(M m2, GreetingConditionV5 greetingConditionV5, Map<Z, Long> map) {
        if ((greetingConditionV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(greetingConditionV5)) {
            io.realm.internal.o oVar = (io.realm.internal.o) greetingConditionV5;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m2.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m2.n1(GreetingConditionV5.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m2.Y().h(GreetingConditionV5.class);
        long j = aVar.e;
        greetingConditionV5.getId();
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, greetingConditionV5.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(greetingConditionV5.getId()));
        }
        map.put(greetingConditionV5, Long.valueOf(jNativeFindFirstInt));
        String facilityCode = greetingConditionV5.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, facilityCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
        }
        String facilityStatusValue = greetingConditionV5.getFacilityStatusValue();
        if (facilityStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, facilityStatusValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
        }
        String facilityStatusMessage = greetingConditionV5.getFacilityStatusMessage();
        if (facilityStatusMessage != null) {
            Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, facilityStatusMessage, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jNativeFindFirstInt, false);
        }
        Integer standbyTime = greetingConditionV5.getStandbyTime();
        if (standbyTime != null) {
            Table.nativeSetLong(nativePtr, aVar.i, jNativeFindFirstInt, standbyTime.longValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
        }
        String standbyTimeDisplayTypeValue = greetingConditionV5.getStandbyTimeDisplayTypeValue();
        if (standbyTimeDisplayTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.j, jNativeFindFirstInt, standbyTimeDisplayTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.j, jNativeFindFirstInt, false);
        }
        String entryRequestConditionStatusValue = greetingConditionV5.getEntryRequestConditionStatusValue();
        if (entryRequestConditionStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.k, jNativeFindFirstInt, entryRequestConditionStatusValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.k, jNativeFindFirstInt, false);
        }
        OsList osList = new OsList(tableN1.v(jNativeFindFirstInt), aVar.l);
        W<GreetingOperatingV5> operatings = greetingConditionV5.getOperatings();
        if (operatings == null || operatings.size() != osList.Y()) {
            osList.K();
            if (operatings != null) {
                for (GreetingOperatingV5 greetingOperatingV5 : operatings) {
                    Long lValueOf = map.get(greetingOperatingV5);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingV5RealmProxy.pn(m2, greetingOperatingV5, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = operatings.size();
            for (int i = 0; i < size; i++) {
                GreetingOperatingV5 greetingOperatingV6 = operatings.get(i);
                Long lValueOf2 = map.get(greetingOperatingV6);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingV5RealmProxy.pn(m2, greetingOperatingV6, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        CameramanConditionV2 cameraman = greetingConditionV5.getCameraman();
        if (cameraman == null) {
            Table.nativeNullifyLink(nativePtr, aVar.m, jNativeFindFirstInt);
            return jNativeFindFirstInt;
        }
        Long lValueOf3 = map.get(cameraman);
        if (lValueOf3 == null) {
            lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.mn(m2, cameraman, map));
        }
        Table.nativeSetLink(nativePtr, aVar.m, jNativeFindFirstInt, lValueOf3.longValue(), false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void sn(M m2, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table table;
        long j;
        long j2;
        Table tableN1 = m2.n1(GreetingConditionV5.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m2.Y().h(GreetingConditionV5.class);
        long j3 = aVar.e;
        while (it.hasNext()) {
            GreetingConditionV5 greetingConditionV5 = (GreetingConditionV5) it.next();
            if (!map.containsKey(greetingConditionV5)) {
                if ((greetingConditionV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(greetingConditionV5)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) greetingConditionV5;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m2.getPath())) {
                        map.put(greetingConditionV5, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                greetingConditionV5.getId();
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j3, greetingConditionV5.getId());
                long j4 = j3;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j4, Long.valueOf(greetingConditionV5.getId()));
                }
                map.put(greetingConditionV5, Long.valueOf(jNativeFindFirstInt));
                String facilityCode = greetingConditionV5.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, facilityCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
                }
                String facilityStatusValue = greetingConditionV5.getFacilityStatusValue();
                if (facilityStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, facilityStatusValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
                }
                String facilityStatusMessage = greetingConditionV5.getFacilityStatusMessage();
                if (facilityStatusMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, facilityStatusMessage, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jNativeFindFirstInt, false);
                }
                Integer standbyTime = greetingConditionV5.getStandbyTime();
                if (standbyTime != null) {
                    Table.nativeSetLong(nativePtr, aVar.i, jNativeFindFirstInt, standbyTime.longValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
                }
                String standbyTimeDisplayTypeValue = greetingConditionV5.getStandbyTimeDisplayTypeValue();
                if (standbyTimeDisplayTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jNativeFindFirstInt, standbyTimeDisplayTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, jNativeFindFirstInt, false);
                }
                String entryRequestConditionStatusValue = greetingConditionV5.getEntryRequestConditionStatusValue();
                if (entryRequestConditionStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.k, jNativeFindFirstInt, entryRequestConditionStatusValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.k, jNativeFindFirstInt, false);
                }
                OsList osList = new OsList(tableN1.v(jNativeFindFirstInt), aVar.l);
                W<GreetingOperatingV5> operatings = greetingConditionV5.getOperatings();
                if (operatings == null || operatings.size() != osList.Y()) {
                    table = tableN1;
                    j = nativePtr;
                    j2 = jNativeFindFirstInt;
                    osList.K();
                    if (operatings != null) {
                        for (GreetingOperatingV5 greetingOperatingV5 : operatings) {
                            Long lValueOf = map.get(greetingOperatingV5);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingV5RealmProxy.pn(m2, greetingOperatingV5, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = operatings.size();
                    int i = 0;
                    while (i < size) {
                        GreetingOperatingV5 greetingOperatingV6 = operatings.get(i);
                        Long lValueOf2 = map.get(greetingOperatingV6);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingV5RealmProxy.pn(m2, greetingOperatingV6, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                        i++;
                        operatings = operatings;
                        tableN1 = tableN1;
                        nativePtr = nativePtr;
                        jNativeFindFirstInt = jNativeFindFirstInt;
                    }
                    table = tableN1;
                    j = nativePtr;
                    j2 = jNativeFindFirstInt;
                }
                CameramanConditionV2 cameraman = greetingConditionV5.getCameraman();
                if (cameraman != null) {
                    Long lValueOf3 = map.get(cameraman);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.mn(m2, cameraman, map));
                    }
                    long j9 = aVar.m;
                    long jLongValue = lValueOf3.longValue();
                    nativePtr = j;
                    Table.nativeSetLink(nativePtr, j9, j2, jLongValue, false);
                } else {
                    nativePtr = j;
                    Table.nativeNullifyLink(nativePtr, aVar.m, j2);
                }
                j3 = j4;
                tableN1 = table;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy tn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(GreetingConditionV5.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy jp_tokyodisneyresort_portalapp_domain_data_greetingconditionv5realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_greetingconditionv5realmproxy;
    }

    static GreetingConditionV5 un(M m2, a aVar, GreetingConditionV5 greetingConditionV5, GreetingConditionV5 greetingConditionV6, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m2.n1(GreetingConditionV5.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(greetingConditionV6.getId()));
        osObjectBuilder.n1(aVar.f, greetingConditionV6.getFacilityCode());
        osObjectBuilder.n1(aVar.g, greetingConditionV6.getFacilityStatusValue());
        osObjectBuilder.n1(aVar.h, greetingConditionV6.getFacilityStatusMessage());
        osObjectBuilder.h1(aVar.i, greetingConditionV6.getStandbyTime());
        osObjectBuilder.n1(aVar.j, greetingConditionV6.getStandbyTimeDisplayTypeValue());
        osObjectBuilder.n1(aVar.k, greetingConditionV6.getEntryRequestConditionStatusValue());
        W<GreetingOperatingV5> operatings = greetingConditionV6.getOperatings();
        if (operatings != null) {
            W w = new W();
            for (int i = 0; i < operatings.size(); i++) {
                GreetingOperatingV5 greetingOperatingV5 = operatings.get(i);
                GreetingOperatingV5 greetingOperatingV6 = (GreetingOperatingV5) map.get(greetingOperatingV5);
                if (greetingOperatingV6 != null) {
                    w.add(greetingOperatingV6);
                } else {
                    w.add(jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingV5RealmProxy.in(m2, (jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingV5RealmProxy.a) m2.Y().h(GreetingOperatingV5.class), greetingOperatingV5, true, map, set));
                }
            }
            osObjectBuilder.m1(aVar.l, w);
        } else {
            osObjectBuilder.m1(aVar.l, new W());
        }
        CameramanConditionV2 cameraman = greetingConditionV6.getCameraman();
        if (cameraman == null) {
            osObjectBuilder.k1(aVar.m);
        } else {
            CameramanConditionV2 cameramanConditionV2 = (CameramanConditionV2) map.get(cameraman);
            if (cameramanConditionV2 != null) {
                osObjectBuilder.l1(aVar.m, cameramanConditionV2);
            } else {
                osObjectBuilder.l1(aVar.m, jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.fn(m2, (jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.a) m2.Y().h(CameramanConditionV2.class), cameraman, true, map, set));
            }
        }
        osObjectBuilder.p1();
        return greetingConditionV5;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingConditionV5, io.realm.InterfaceC1583o2
    /* JADX INFO: renamed from: F2 */
    public CameramanConditionV2 getCameraman() {
        this.k.e().i();
        if (this.k.f().N(this.j.m)) {
            return null;
        }
        return (CameramanConditionV2) this.k.e().Q(CameramanConditionV2.class, this.k.f().q(this.j.m), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingConditionV5, io.realm.InterfaceC1583o2
    public void G2(Integer num) {
        if (!this.k.g()) {
            this.k.e().i();
            if (num == null) {
                this.k.f().n(this.j.i);
                return;
            } else {
                this.k.f().j(this.j.i, num.intValue());
                return;
            }
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (num == null) {
                qVarF.b().N(this.j.i, qVarF.T(), true);
            } else {
                qVarF.b().M(this.j.i, qVarF.T(), num.intValue(), true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingConditionV5, io.realm.InterfaceC1583o2
    public void H2(CameramanConditionV2 cameramanConditionV2) {
        AbstractC1490c0 abstractC1490c0;
        M m2 = (M) this.k.e();
        if (!this.k.g()) {
            this.k.e().i();
            if (cameramanConditionV2 == 0) {
                this.k.f().J(this.j.m);
                return;
            } else {
                this.k.b(cameramanConditionV2);
                this.k.f().i(this.j.m, ((io.realm.internal.o) cameramanConditionV2).wd().f().T());
                return;
            }
        }
        if (this.k.c()) {
            if (this.k.d().contains("cameraman")) {
                abstractC1490c0 = cameramanConditionV2;
                return;
            }
            if (cameramanConditionV2 != 0) {
                boolean zWm = AbstractC1490c0.Wm(cameramanConditionV2);
                abstractC1490c0 = cameramanConditionV2;
                if (!zWm) {
                    abstractC1490c0 = (CameramanConditionV2) m2.Z0(cameramanConditionV2, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.k.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.j.m);
            } else {
                this.k.b(abstractC1490c0);
                qVarF.b().L(this.j.m, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.k != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.j = (a) dVar.c();
        J<GreetingConditionV5> j = new J<>(this);
        this.k = j;
        j.m(dVar.e());
        this.k.n(dVar.f());
        this.k.j(dVar.b());
        this.k.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingConditionV5, io.realm.InterfaceC1583o2
    /* JADX INFO: renamed from: L2 */
    public Integer getStandbyTime() {
        this.k.e().i();
        if (this.k.f().k(this.j.i)) {
            return null;
        }
        return Integer.valueOf((int) this.k.f().E(this.j.i));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingConditionV5, io.realm.InterfaceC1583o2
    public void N1(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'standbyTimeDisplayTypeValue' to null.");
            }
            this.k.f().a(this.j.j, str);
            return;
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'standbyTimeDisplayTypeValue' to null.");
            }
            qVarF.b().O(this.j.j, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingConditionV5, io.realm.InterfaceC1583o2
    public void V5(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                this.k.f().n(this.j.k);
                return;
            } else {
                this.k.f().a(this.j.k, str);
                return;
            }
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                qVarF.b().N(this.j.k, qVarF.T(), true);
            } else {
                qVarF.b().O(this.j.k, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingConditionV5, io.realm.InterfaceC1583o2
    /* JADX INFO: renamed from: Z0 */
    public String getFacilityStatusMessage() {
        this.k.e().i();
        return this.k.f().O(this.j.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingConditionV5, io.realm.InterfaceC1583o2
    /* JADX INFO: renamed from: Z1 */
    public String getStandbyTimeDisplayTypeValue() {
        this.k.e().i();
        return this.k.f().O(this.j.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingConditionV5, io.realm.InterfaceC1583o2
    /* JADX INFO: renamed from: a */
    public long getId() {
        this.k.e().i();
        return this.k.f().E(this.j.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingConditionV5, io.realm.InterfaceC1583o2
    /* JADX INFO: renamed from: a1 */
    public String getFacilityStatusValue() {
        this.k.e().i();
        return this.k.f().O(this.j.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingConditionV5, io.realm.InterfaceC1583o2
    public void d(long j) {
        if (this.k.g()) {
            return;
        }
        this.k.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingConditionV5, io.realm.InterfaceC1583o2
    /* JADX INFO: renamed from: f */
    public String getFacilityCode() {
        this.k.e().i();
        return this.k.f().O(this.j.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingConditionV5, io.realm.InterfaceC1583o2
    public void g(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            this.k.f().a(this.j.f, str);
            return;
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            qVarF.b().O(this.j.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingConditionV5, io.realm.InterfaceC1583o2
    public void j1(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                this.k.f().n(this.j.g);
                return;
            } else {
                this.k.f().a(this.j.g, str);
                return;
            }
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                qVarF.b().N(this.j.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.j.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingConditionV5, io.realm.InterfaceC1583o2
    /* JADX INFO: renamed from: k1 */
    public W<GreetingOperatingV5> getOperatings() {
        this.k.e().i();
        W<GreetingOperatingV5> w = this.l;
        if (w != null) {
            return w;
        }
        W<GreetingOperatingV5> w2 = new W<>(GreetingOperatingV5.class, this.k.f().G(this.j.l), this.k.e());
        this.l = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingConditionV5, io.realm.InterfaceC1583o2
    public void m1(W<GreetingOperatingV5> w) {
        int i = 0;
        if (this.k.g()) {
            if (!this.k.c() || this.k.d().contains("operatings")) {
                return;
            }
            if (w != null && !w.w()) {
                M m2 = (M) this.k.e();
                W<GreetingOperatingV5> w2 = new W<>();
                for (GreetingOperatingV5 greetingOperatingV5 : w) {
                    if (greetingOperatingV5 == null || AbstractC1490c0.Wm(greetingOperatingV5)) {
                        w2.add(greetingOperatingV5);
                    } else {
                        w2.add((GreetingOperatingV5) m2.Z0(greetingOperatingV5, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.k.e().i();
        OsList osListG = this.k.f().G(this.j.l);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (GreetingOperatingV5) w.get(i);
                this.k.b(z);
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
            Z z2 = (GreetingOperatingV5) w.get(i);
            this.k.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingConditionV5, io.realm.InterfaceC1583o2
    public void n1(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                this.k.f().n(this.j.h);
                return;
            } else {
                this.k.f().a(this.j.h, str);
                return;
            }
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                qVarF.b().N(this.j.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.j.h, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.k;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingConditionV5, io.realm.InterfaceC1583o2
    /* JADX INFO: renamed from: x5 */
    public String getEntryRequestConditionStatusValue() {
        this.k.e().i();
        return this.k.f().O(this.j.k);
    }
}
