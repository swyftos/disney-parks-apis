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
import jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionOperatingV5;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7;
import jp.tokyodisneyresort.portalapp.domain.data.CameramanConditionV2;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy extends AttractionConditionV7 implements io.realm.internal.o, InterfaceC1617v1 {
    private static final OsObjectSchemaInfo q = tn();
    private a n;
    private J<AttractionConditionV7> o;
    private W<AttractionConditionOperatingV5> p;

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
        long n;
        long o;
        long p;
        long q;

        a(OsSchemaInfo osSchemaInfo) {
            super(13);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("AttractionConditionV7");
            this.e = a("id", "id", osObjectSchemaInfoB);
            this.f = a("facilityCode", "facilityCode", osObjectSchemaInfoB);
            this.g = a("facilityStatusValue", "facilityStatusValue", osObjectSchemaInfoB);
            this.h = a("facilityStatusMessage", "facilityStatusMessage", osObjectSchemaInfoB);
            this.i = a("standbyTime", "standbyTime", osObjectSchemaInfoB);
            this.j = a("standbyTimeDisplayTypeValue", "standbyTimeDisplayTypeValue", osObjectSchemaInfoB);
            this.k = a("isSunset", "isSunset", osObjectSchemaInfoB);
            this.l = a("standbyPassStatusValue", "standbyPassStatusValue", osObjectSchemaInfoB);
            this.m = a("priorityPassStatusValue", "priorityPassStatusValue", osObjectSchemaInfoB);
            this.n = a("entryRequestConditionStatusValue", "entryRequestConditionStatusValue", osObjectSchemaInfoB);
            this.o = a("premierAccessStatusValue", "premierAccessStatusValue", osObjectSchemaInfoB);
            this.p = a("operatings", "operatings", osObjectSchemaInfoB);
            this.q = a("cameraman", "cameraman", osObjectSchemaInfoB);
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
            aVar2.n = aVar.n;
            aVar2.o = aVar.o;
            aVar2.p = aVar.p;
            aVar2.q = aVar.q;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy() {
        this.o.k();
    }

    static AttractionConditionV7 An(M m, a aVar, AttractionConditionV7 attractionConditionV7, AttractionConditionV7 attractionConditionV8, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(AttractionConditionV7.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(attractionConditionV8.getId()));
        osObjectBuilder.n1(aVar.f, attractionConditionV8.getFacilityCode());
        osObjectBuilder.n1(aVar.g, attractionConditionV8.getFacilityStatusValue());
        osObjectBuilder.n1(aVar.h, attractionConditionV8.getFacilityStatusMessage());
        osObjectBuilder.h1(aVar.i, attractionConditionV8.getStandbyTime());
        osObjectBuilder.n1(aVar.j, attractionConditionV8.getStandbyTimeDisplayTypeValue());
        osObjectBuilder.b1(aVar.k, attractionConditionV8.getIsSunset());
        osObjectBuilder.n1(aVar.l, attractionConditionV8.getStandbyPassStatusValue());
        osObjectBuilder.n1(aVar.m, attractionConditionV8.getPriorityPassStatusValue());
        osObjectBuilder.n1(aVar.n, attractionConditionV8.getEntryRequestConditionStatusValue());
        osObjectBuilder.n1(aVar.o, attractionConditionV8.getPremierAccessStatusValue());
        W<AttractionConditionOperatingV5> operatings = attractionConditionV8.getOperatings();
        if (operatings != null) {
            W w = new W();
            for (int i = 0; i < operatings.size(); i++) {
                AttractionConditionOperatingV5 attractionConditionOperatingV5 = operatings.get(i);
                AttractionConditionOperatingV5 attractionConditionOperatingV6 = (AttractionConditionOperatingV5) map.get(attractionConditionOperatingV5);
                if (attractionConditionOperatingV6 != null) {
                    w.add(attractionConditionOperatingV6);
                } else {
                    w.add(jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionOperatingV5RealmProxy.in(m, (jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionOperatingV5RealmProxy.a) m.Y().h(AttractionConditionOperatingV5.class), attractionConditionOperatingV5, true, map, set));
                }
            }
            osObjectBuilder.m1(aVar.p, w);
        } else {
            osObjectBuilder.m1(aVar.p, new W());
        }
        CameramanConditionV2 cameraman = attractionConditionV8.getCameraman();
        if (cameraman == null) {
            osObjectBuilder.k1(aVar.q);
        } else {
            CameramanConditionV2 cameramanConditionV2 = (CameramanConditionV2) map.get(cameraman);
            if (cameramanConditionV2 != null) {
                osObjectBuilder.l1(aVar.q, cameramanConditionV2);
            } else {
                osObjectBuilder.l1(aVar.q, jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.fn(m, (jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.a) m.Y().h(CameramanConditionV2.class), cameraman, true, map, set));
            }
        }
        osObjectBuilder.p1();
        return attractionConditionV7;
    }

    public static AttractionConditionV7 pn(M m, a aVar, AttractionConditionV7 attractionConditionV7, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(attractionConditionV7);
        if (z3 != null) {
            return (AttractionConditionV7) z3;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(AttractionConditionV7.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(attractionConditionV7.getId()));
        osObjectBuilder.n1(aVar.f, attractionConditionV7.getFacilityCode());
        osObjectBuilder.n1(aVar.g, attractionConditionV7.getFacilityStatusValue());
        osObjectBuilder.n1(aVar.h, attractionConditionV7.getFacilityStatusMessage());
        osObjectBuilder.h1(aVar.i, attractionConditionV7.getStandbyTime());
        osObjectBuilder.n1(aVar.j, attractionConditionV7.getStandbyTimeDisplayTypeValue());
        osObjectBuilder.b1(aVar.k, attractionConditionV7.getIsSunset());
        osObjectBuilder.n1(aVar.l, attractionConditionV7.getStandbyPassStatusValue());
        osObjectBuilder.n1(aVar.m, attractionConditionV7.getPriorityPassStatusValue());
        osObjectBuilder.n1(aVar.n, attractionConditionV7.getEntryRequestConditionStatusValue());
        osObjectBuilder.n1(aVar.o, attractionConditionV7.getPremierAccessStatusValue());
        jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy jp_tokyodisneyresort_portalapp_domain_data_attractionconditionv7realmproxyZn = zn(m, osObjectBuilder.o1());
        map.put(attractionConditionV7, jp_tokyodisneyresort_portalapp_domain_data_attractionconditionv7realmproxyZn);
        W<AttractionConditionOperatingV5> operatings = attractionConditionV7.getOperatings();
        if (operatings != null) {
            W<AttractionConditionOperatingV5> operatings2 = jp_tokyodisneyresort_portalapp_domain_data_attractionconditionv7realmproxyZn.getOperatings();
            operatings2.clear();
            int i = 0;
            while (i < operatings.size()) {
                AttractionConditionOperatingV5 attractionConditionOperatingV5 = operatings.get(i);
                AttractionConditionOperatingV5 attractionConditionOperatingV6 = (AttractionConditionOperatingV5) map.get(attractionConditionOperatingV5);
                if (attractionConditionOperatingV6 != null) {
                    operatings2.add(attractionConditionOperatingV6);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    M m3 = m;
                    boolean z8 = z;
                    Map<Z, io.realm.internal.o> map3 = map;
                    Set<EnumC1610u> set3 = set;
                    AttractionConditionOperatingV5 attractionConditionOperatingV5In = jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionOperatingV5RealmProxy.in(m3, (jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionOperatingV5RealmProxy.a) m.Y().h(AttractionConditionOperatingV5.class), attractionConditionOperatingV5, z8, map3, set3);
                    m2 = m3;
                    z2 = z8;
                    map2 = map3;
                    set2 = set3;
                    operatings2.add(attractionConditionOperatingV5In);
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
        CameramanConditionV2 cameraman = attractionConditionV7.getCameraman();
        if (cameraman == null) {
            jp_tokyodisneyresort_portalapp_domain_data_attractionconditionv7realmproxyZn.H2(null);
            return jp_tokyodisneyresort_portalapp_domain_data_attractionconditionv7realmproxyZn;
        }
        CameramanConditionV2 cameramanConditionV2 = (CameramanConditionV2) map4.get(cameraman);
        if (cameramanConditionV2 != null) {
            jp_tokyodisneyresort_portalapp_domain_data_attractionconditionv7realmproxyZn.H2(cameramanConditionV2);
            return jp_tokyodisneyresort_portalapp_domain_data_attractionconditionv7realmproxyZn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_attractionconditionv7realmproxyZn.H2(jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.fn(m4, (jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.a) m4.Y().h(CameramanConditionV2.class), cameraman, z9, map4, set4));
        return jp_tokyodisneyresort_portalapp_domain_data_attractionconditionv7realmproxyZn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AttractionConditionV7 qn(M m, a aVar, AttractionConditionV7 attractionConditionV7, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((attractionConditionV7 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(attractionConditionV7)) {
            io.realm.internal.o oVar = (io.realm.internal.o) attractionConditionV7;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return attractionConditionV7;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(attractionConditionV7);
        if (oVar2 != null) {
            return (AttractionConditionV7) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy jp_tokyodisneyresort_portalapp_domain_data_attractionconditionv7realmproxy = null;
        if (z) {
            Table tableN1 = m.n1(AttractionConditionV7.class);
            long jG = tableN1.g(aVar.e, attractionConditionV7.getId());
            if (jG == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jG), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_attractionconditionv7realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy();
                    map.put(attractionConditionV7, jp_tokyodisneyresort_portalapp_domain_data_attractionconditionv7realmproxy);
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
        return z2 ? An(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_attractionconditionv7realmproxy, attractionConditionV7, map, set) : pn(m, aVar, attractionConditionV7, z, map, set);
    }

    public static a rn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AttractionConditionV7 sn(AttractionConditionV7 attractionConditionV7, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        AttractionConditionV7 attractionConditionV8;
        if (i > i2 || attractionConditionV7 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(attractionConditionV7);
        if (aVar == null) {
            attractionConditionV8 = new AttractionConditionV7();
            map.put(attractionConditionV7, new io.realm.internal.o.a<>(i, attractionConditionV8));
        } else {
            if (i >= aVar.a) {
                return (AttractionConditionV7) aVar.b;
            }
            AttractionConditionV7 attractionConditionV9 = (AttractionConditionV7) aVar.b;
            aVar.a = i;
            attractionConditionV8 = attractionConditionV9;
        }
        attractionConditionV8.d(attractionConditionV7.getId());
        attractionConditionV8.g(attractionConditionV7.getFacilityCode());
        attractionConditionV8.j1(attractionConditionV7.getFacilityStatusValue());
        attractionConditionV8.n1(attractionConditionV7.getFacilityStatusMessage());
        attractionConditionV8.G2(attractionConditionV7.getStandbyTime());
        attractionConditionV8.N1(attractionConditionV7.getStandbyTimeDisplayTypeValue());
        attractionConditionV8.f6(attractionConditionV7.getIsSunset());
        attractionConditionV8.Q3(attractionConditionV7.getStandbyPassStatusValue());
        attractionConditionV8.Fm(attractionConditionV7.getPriorityPassStatusValue());
        attractionConditionV8.V5(attractionConditionV7.getEntryRequestConditionStatusValue());
        attractionConditionV8.T5(attractionConditionV7.getPremierAccessStatusValue());
        if (i == i2) {
            attractionConditionV8.m1(null);
        } else {
            W<AttractionConditionOperatingV5> operatings = attractionConditionV7.getOperatings();
            W<AttractionConditionOperatingV5> w = new W<>();
            attractionConditionV8.m1(w);
            int i3 = i + 1;
            int size = operatings.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionOperatingV5RealmProxy.kn(operatings.get(i4), i3, i2, map));
            }
        }
        attractionConditionV8.H2(jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.hn(attractionConditionV7.getCameraman(), i + 1, i2, map));
        return attractionConditionV8;
    }

    private static OsObjectSchemaInfo tn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "AttractionConditionV7", false, 13, 0);
        RealmFieldType realmFieldType = RealmFieldType.INTEGER;
        bVar.b("", "id", realmFieldType, true, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.STRING;
        bVar.b("", "facilityCode", realmFieldType2, false, false, true);
        bVar.b("", "facilityStatusValue", realmFieldType2, false, false, false);
        bVar.b("", "facilityStatusMessage", realmFieldType2, false, false, false);
        bVar.b("", "standbyTime", realmFieldType, false, false, false);
        bVar.b("", "standbyTimeDisplayTypeValue", realmFieldType2, false, false, true);
        bVar.b("", "isSunset", RealmFieldType.BOOLEAN, false, false, false);
        bVar.b("", "standbyPassStatusValue", realmFieldType2, false, false, false);
        bVar.b("", "priorityPassStatusValue", realmFieldType2, false, false, false);
        bVar.b("", "entryRequestConditionStatusValue", realmFieldType2, false, false, false);
        bVar.b("", "premierAccessStatusValue", realmFieldType2, false, false, false);
        bVar.a("", "operatings", RealmFieldType.LIST, "AttractionConditionOperatingV5");
        bVar.a("", "cameraman", RealmFieldType.OBJECT, "CameramanConditionV2");
        return bVar.d();
    }

    public static OsObjectSchemaInfo un() {
        return q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long vn(M m, AttractionConditionV7 attractionConditionV7, Map<Z, Long> map) {
        if ((attractionConditionV7 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(attractionConditionV7)) {
            io.realm.internal.o oVar = (io.realm.internal.o) attractionConditionV7;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(AttractionConditionV7.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(AttractionConditionV7.class);
        long j = aVar.e;
        Long lValueOf = Long.valueOf(attractionConditionV7.getId());
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, attractionConditionV7.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(attractionConditionV7.getId()));
        } else {
            Table.Q(lValueOf);
        }
        map.put(attractionConditionV7, Long.valueOf(jNativeFindFirstInt));
        String facilityCode = attractionConditionV7.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, facilityCode, false);
        }
        String facilityStatusValue = attractionConditionV7.getFacilityStatusValue();
        if (facilityStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, facilityStatusValue, false);
        }
        String facilityStatusMessage = attractionConditionV7.getFacilityStatusMessage();
        if (facilityStatusMessage != null) {
            Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, facilityStatusMessage, false);
        }
        Integer standbyTime = attractionConditionV7.getStandbyTime();
        if (standbyTime != null) {
            Table.nativeSetLong(nativePtr, aVar.i, jNativeFindFirstInt, standbyTime.longValue(), false);
        }
        String standbyTimeDisplayTypeValue = attractionConditionV7.getStandbyTimeDisplayTypeValue();
        if (standbyTimeDisplayTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.j, jNativeFindFirstInt, standbyTimeDisplayTypeValue, false);
        }
        Boolean isSunset = attractionConditionV7.getIsSunset();
        if (isSunset != null) {
            Table.nativeSetBoolean(nativePtr, aVar.k, jNativeFindFirstInt, isSunset.booleanValue(), false);
        }
        String standbyPassStatusValue = attractionConditionV7.getStandbyPassStatusValue();
        if (standbyPassStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.l, jNativeFindFirstInt, standbyPassStatusValue, false);
        }
        String priorityPassStatusValue = attractionConditionV7.getPriorityPassStatusValue();
        if (priorityPassStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.m, jNativeFindFirstInt, priorityPassStatusValue, false);
        }
        String entryRequestConditionStatusValue = attractionConditionV7.getEntryRequestConditionStatusValue();
        if (entryRequestConditionStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.n, jNativeFindFirstInt, entryRequestConditionStatusValue, false);
        }
        String premierAccessStatusValue = attractionConditionV7.getPremierAccessStatusValue();
        if (premierAccessStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.o, jNativeFindFirstInt, premierAccessStatusValue, false);
        }
        W<AttractionConditionOperatingV5> operatings = attractionConditionV7.getOperatings();
        if (operatings != null) {
            OsList osList = new OsList(tableN1.v(jNativeFindFirstInt), aVar.p);
            for (AttractionConditionOperatingV5 attractionConditionOperatingV5 : operatings) {
                Long lValueOf2 = map.get(attractionConditionOperatingV5);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionOperatingV5RealmProxy.nn(m, attractionConditionOperatingV5, map));
                }
                osList.k(lValueOf2.longValue());
            }
        }
        CameramanConditionV2 cameraman = attractionConditionV7.getCameraman();
        if (cameraman != null) {
            Long lValueOf3 = map.get(cameraman);
            if (lValueOf3 == null) {
                lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.kn(m, cameraman, map));
            }
            Table.nativeSetLink(nativePtr, aVar.q, jNativeFindFirstInt, lValueOf3.longValue(), false);
        }
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void wn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(AttractionConditionV7.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(AttractionConditionV7.class);
        long j = aVar.e;
        while (it.hasNext()) {
            AttractionConditionV7 attractionConditionV7 = (AttractionConditionV7) it.next();
            if (!map.containsKey(attractionConditionV7)) {
                if ((attractionConditionV7 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(attractionConditionV7)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) attractionConditionV7;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(attractionConditionV7, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                Long lValueOf = Long.valueOf(attractionConditionV7.getId());
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, attractionConditionV7.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(attractionConditionV7.getId()));
                } else {
                    Table.Q(lValueOf);
                }
                map.put(attractionConditionV7, Long.valueOf(jNativeFindFirstInt));
                String facilityCode = attractionConditionV7.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, facilityCode, false);
                }
                String facilityStatusValue = attractionConditionV7.getFacilityStatusValue();
                if (facilityStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, facilityStatusValue, false);
                }
                String facilityStatusMessage = attractionConditionV7.getFacilityStatusMessage();
                if (facilityStatusMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, facilityStatusMessage, false);
                }
                Integer standbyTime = attractionConditionV7.getStandbyTime();
                if (standbyTime != null) {
                    Table.nativeSetLong(nativePtr, aVar.i, jNativeFindFirstInt, standbyTime.longValue(), false);
                }
                String standbyTimeDisplayTypeValue = attractionConditionV7.getStandbyTimeDisplayTypeValue();
                if (standbyTimeDisplayTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jNativeFindFirstInt, standbyTimeDisplayTypeValue, false);
                }
                Boolean isSunset = attractionConditionV7.getIsSunset();
                if (isSunset != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.k, jNativeFindFirstInt, isSunset.booleanValue(), false);
                }
                String standbyPassStatusValue = attractionConditionV7.getStandbyPassStatusValue();
                if (standbyPassStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jNativeFindFirstInt, standbyPassStatusValue, false);
                }
                String priorityPassStatusValue = attractionConditionV7.getPriorityPassStatusValue();
                if (priorityPassStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.m, jNativeFindFirstInt, priorityPassStatusValue, false);
                }
                String entryRequestConditionStatusValue = attractionConditionV7.getEntryRequestConditionStatusValue();
                if (entryRequestConditionStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.n, jNativeFindFirstInt, entryRequestConditionStatusValue, false);
                }
                String premierAccessStatusValue = attractionConditionV7.getPremierAccessStatusValue();
                if (premierAccessStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.o, jNativeFindFirstInt, premierAccessStatusValue, false);
                }
                W<AttractionConditionOperatingV5> operatings = attractionConditionV7.getOperatings();
                if (operatings != null) {
                    OsList osList = new OsList(tableN1.v(jNativeFindFirstInt), aVar.p);
                    for (AttractionConditionOperatingV5 attractionConditionOperatingV5 : operatings) {
                        Long lValueOf2 = map.get(attractionConditionOperatingV5);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionOperatingV5RealmProxy.nn(m, attractionConditionOperatingV5, map));
                        }
                        osList.k(lValueOf2.longValue());
                    }
                }
                CameramanConditionV2 cameraman = attractionConditionV7.getCameraman();
                if (cameraman != null) {
                    Long lValueOf3 = map.get(cameraman);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.kn(m, cameraman, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.q, jNativeFindFirstInt, lValueOf3.longValue(), false);
                }
                j = j2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long xn(M m, AttractionConditionV7 attractionConditionV7, Map<Z, Long> map) {
        if ((attractionConditionV7 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(attractionConditionV7)) {
            io.realm.internal.o oVar = (io.realm.internal.o) attractionConditionV7;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(AttractionConditionV7.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(AttractionConditionV7.class);
        long j = aVar.e;
        attractionConditionV7.getId();
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, attractionConditionV7.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(attractionConditionV7.getId()));
        }
        map.put(attractionConditionV7, Long.valueOf(jNativeFindFirstInt));
        String facilityCode = attractionConditionV7.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, facilityCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
        }
        String facilityStatusValue = attractionConditionV7.getFacilityStatusValue();
        if (facilityStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, facilityStatusValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
        }
        String facilityStatusMessage = attractionConditionV7.getFacilityStatusMessage();
        if (facilityStatusMessage != null) {
            Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, facilityStatusMessage, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jNativeFindFirstInt, false);
        }
        Integer standbyTime = attractionConditionV7.getStandbyTime();
        if (standbyTime != null) {
            Table.nativeSetLong(nativePtr, aVar.i, jNativeFindFirstInt, standbyTime.longValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
        }
        String standbyTimeDisplayTypeValue = attractionConditionV7.getStandbyTimeDisplayTypeValue();
        if (standbyTimeDisplayTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.j, jNativeFindFirstInt, standbyTimeDisplayTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.j, jNativeFindFirstInt, false);
        }
        Boolean isSunset = attractionConditionV7.getIsSunset();
        if (isSunset != null) {
            Table.nativeSetBoolean(nativePtr, aVar.k, jNativeFindFirstInt, isSunset.booleanValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.k, jNativeFindFirstInt, false);
        }
        String standbyPassStatusValue = attractionConditionV7.getStandbyPassStatusValue();
        if (standbyPassStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.l, jNativeFindFirstInt, standbyPassStatusValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.l, jNativeFindFirstInt, false);
        }
        String priorityPassStatusValue = attractionConditionV7.getPriorityPassStatusValue();
        if (priorityPassStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.m, jNativeFindFirstInt, priorityPassStatusValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.m, jNativeFindFirstInt, false);
        }
        String entryRequestConditionStatusValue = attractionConditionV7.getEntryRequestConditionStatusValue();
        if (entryRequestConditionStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.n, jNativeFindFirstInt, entryRequestConditionStatusValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.n, jNativeFindFirstInt, false);
        }
        String premierAccessStatusValue = attractionConditionV7.getPremierAccessStatusValue();
        if (premierAccessStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.o, jNativeFindFirstInt, premierAccessStatusValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.o, jNativeFindFirstInt, false);
        }
        OsList osList = new OsList(tableN1.v(jNativeFindFirstInt), aVar.p);
        W<AttractionConditionOperatingV5> operatings = attractionConditionV7.getOperatings();
        if (operatings == null || operatings.size() != osList.Y()) {
            osList.K();
            if (operatings != null) {
                for (AttractionConditionOperatingV5 attractionConditionOperatingV5 : operatings) {
                    Long lValueOf = map.get(attractionConditionOperatingV5);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionOperatingV5RealmProxy.pn(m, attractionConditionOperatingV5, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = operatings.size();
            for (int i = 0; i < size; i++) {
                AttractionConditionOperatingV5 attractionConditionOperatingV6 = operatings.get(i);
                Long lValueOf2 = map.get(attractionConditionOperatingV6);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionOperatingV5RealmProxy.pn(m, attractionConditionOperatingV6, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        CameramanConditionV2 cameraman = attractionConditionV7.getCameraman();
        if (cameraman == null) {
            Table.nativeNullifyLink(nativePtr, aVar.q, jNativeFindFirstInt);
            return jNativeFindFirstInt;
        }
        Long lValueOf3 = map.get(cameraman);
        if (lValueOf3 == null) {
            lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.mn(m, cameraman, map));
        }
        Table.nativeSetLink(nativePtr, aVar.q, jNativeFindFirstInt, lValueOf3.longValue(), false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void yn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table table;
        long j;
        long j2;
        Table tableN1 = m.n1(AttractionConditionV7.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(AttractionConditionV7.class);
        long j3 = aVar.e;
        while (it.hasNext()) {
            AttractionConditionV7 attractionConditionV7 = (AttractionConditionV7) it.next();
            if (!map.containsKey(attractionConditionV7)) {
                if ((attractionConditionV7 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(attractionConditionV7)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) attractionConditionV7;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(attractionConditionV7, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                attractionConditionV7.getId();
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j3, attractionConditionV7.getId());
                long j4 = j3;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j4, Long.valueOf(attractionConditionV7.getId()));
                }
                map.put(attractionConditionV7, Long.valueOf(jNativeFindFirstInt));
                String facilityCode = attractionConditionV7.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, facilityCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
                }
                String facilityStatusValue = attractionConditionV7.getFacilityStatusValue();
                if (facilityStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, facilityStatusValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
                }
                String facilityStatusMessage = attractionConditionV7.getFacilityStatusMessage();
                if (facilityStatusMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, facilityStatusMessage, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jNativeFindFirstInt, false);
                }
                Integer standbyTime = attractionConditionV7.getStandbyTime();
                if (standbyTime != null) {
                    Table.nativeSetLong(nativePtr, aVar.i, jNativeFindFirstInt, standbyTime.longValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
                }
                String standbyTimeDisplayTypeValue = attractionConditionV7.getStandbyTimeDisplayTypeValue();
                if (standbyTimeDisplayTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jNativeFindFirstInt, standbyTimeDisplayTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, jNativeFindFirstInt, false);
                }
                Boolean isSunset = attractionConditionV7.getIsSunset();
                if (isSunset != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.k, jNativeFindFirstInt, isSunset.booleanValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.k, jNativeFindFirstInt, false);
                }
                String standbyPassStatusValue = attractionConditionV7.getStandbyPassStatusValue();
                if (standbyPassStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jNativeFindFirstInt, standbyPassStatusValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.l, jNativeFindFirstInt, false);
                }
                String priorityPassStatusValue = attractionConditionV7.getPriorityPassStatusValue();
                if (priorityPassStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.m, jNativeFindFirstInt, priorityPassStatusValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.m, jNativeFindFirstInt, false);
                }
                String entryRequestConditionStatusValue = attractionConditionV7.getEntryRequestConditionStatusValue();
                if (entryRequestConditionStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.n, jNativeFindFirstInt, entryRequestConditionStatusValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.n, jNativeFindFirstInt, false);
                }
                String premierAccessStatusValue = attractionConditionV7.getPremierAccessStatusValue();
                if (premierAccessStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.o, jNativeFindFirstInt, premierAccessStatusValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.o, jNativeFindFirstInt, false);
                }
                OsList osList = new OsList(tableN1.v(jNativeFindFirstInt), aVar.p);
                W<AttractionConditionOperatingV5> operatings = attractionConditionV7.getOperatings();
                if (operatings == null || operatings.size() != osList.Y()) {
                    table = tableN1;
                    j = nativePtr;
                    j2 = jNativeFindFirstInt;
                    osList.K();
                    if (operatings != null) {
                        for (AttractionConditionOperatingV5 attractionConditionOperatingV5 : operatings) {
                            Long lValueOf = map.get(attractionConditionOperatingV5);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionOperatingV5RealmProxy.pn(m, attractionConditionOperatingV5, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = operatings.size();
                    int i = 0;
                    while (i < size) {
                        AttractionConditionOperatingV5 attractionConditionOperatingV6 = operatings.get(i);
                        Long lValueOf2 = map.get(attractionConditionOperatingV6);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionOperatingV5RealmProxy.pn(m, attractionConditionOperatingV6, map));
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
                CameramanConditionV2 cameraman = attractionConditionV7.getCameraman();
                if (cameraman != null) {
                    Long lValueOf3 = map.get(cameraman);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.mn(m, cameraman, map));
                    }
                    long j9 = aVar.q;
                    long jLongValue = lValueOf3.longValue();
                    nativePtr = j;
                    Table.nativeSetLink(nativePtr, j9, j2, jLongValue, false);
                } else {
                    nativePtr = j;
                    Table.nativeNullifyLink(nativePtr, aVar.q, j2);
                }
                j3 = j4;
                tableN1 = table;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy zn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(AttractionConditionV7.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy jp_tokyodisneyresort_portalapp_domain_data_attractionconditionv7realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_attractionconditionv7realmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7, io.realm.InterfaceC1617v1
    /* JADX INFO: renamed from: E3 */
    public String getStandbyPassStatusValue() {
        this.o.e().i();
        return this.o.f().O(this.n.l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7, io.realm.InterfaceC1617v1
    /* JADX INFO: renamed from: F2 */
    public CameramanConditionV2 getCameraman() {
        this.o.e().i();
        if (this.o.f().N(this.n.q)) {
            return null;
        }
        return (CameramanConditionV2) this.o.e().Q(CameramanConditionV2.class, this.o.f().q(this.n.q), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7, io.realm.InterfaceC1617v1
    public void Fm(String str) {
        if (!this.o.g()) {
            this.o.e().i();
            if (str == null) {
                this.o.f().n(this.n.m);
                return;
            } else {
                this.o.f().a(this.n.m, str);
                return;
            }
        }
        if (this.o.c()) {
            io.realm.internal.q qVarF = this.o.f();
            if (str == null) {
                qVarF.b().N(this.n.m, qVarF.T(), true);
            } else {
                qVarF.b().O(this.n.m, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7, io.realm.InterfaceC1617v1
    public void G2(Integer num) {
        if (!this.o.g()) {
            this.o.e().i();
            if (num == null) {
                this.o.f().n(this.n.i);
                return;
            } else {
                this.o.f().j(this.n.i, num.intValue());
                return;
            }
        }
        if (this.o.c()) {
            io.realm.internal.q qVarF = this.o.f();
            if (num == null) {
                qVarF.b().N(this.n.i, qVarF.T(), true);
            } else {
                qVarF.b().M(this.n.i, qVarF.T(), num.intValue(), true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7, io.realm.InterfaceC1617v1
    public void H2(CameramanConditionV2 cameramanConditionV2) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.o.e();
        if (!this.o.g()) {
            this.o.e().i();
            if (cameramanConditionV2 == 0) {
                this.o.f().J(this.n.q);
                return;
            } else {
                this.o.b(cameramanConditionV2);
                this.o.f().i(this.n.q, ((io.realm.internal.o) cameramanConditionV2).wd().f().T());
                return;
            }
        }
        if (this.o.c()) {
            if (this.o.d().contains("cameraman")) {
                abstractC1490c0 = cameramanConditionV2;
                return;
            }
            if (cameramanConditionV2 != 0) {
                boolean zWm = AbstractC1490c0.Wm(cameramanConditionV2);
                abstractC1490c0 = cameramanConditionV2;
                if (!zWm) {
                    abstractC1490c0 = (CameramanConditionV2) m.Z0(cameramanConditionV2, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.o.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.n.q);
            } else {
                this.o.b(abstractC1490c0);
                qVarF.b().L(this.n.q, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7, io.realm.InterfaceC1617v1
    /* JADX INFO: renamed from: Ii */
    public String getPriorityPassStatusValue() {
        this.o.e().i();
        return this.o.f().O(this.n.m);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.o != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.n = (a) dVar.c();
        J<AttractionConditionV7> j = new J<>(this);
        this.o = j;
        j.m(dVar.e());
        this.o.n(dVar.f());
        this.o.j(dVar.b());
        this.o.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7, io.realm.InterfaceC1617v1
    /* JADX INFO: renamed from: L2 */
    public Integer getStandbyTime() {
        this.o.e().i();
        if (this.o.f().k(this.n.i)) {
            return null;
        }
        return Integer.valueOf((int) this.o.f().E(this.n.i));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7, io.realm.InterfaceC1617v1
    public void N1(String str) {
        if (!this.o.g()) {
            this.o.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'standbyTimeDisplayTypeValue' to null.");
            }
            this.o.f().a(this.n.j, str);
            return;
        }
        if (this.o.c()) {
            io.realm.internal.q qVarF = this.o.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'standbyTimeDisplayTypeValue' to null.");
            }
            qVarF.b().O(this.n.j, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7, io.realm.InterfaceC1617v1
    public void Q3(String str) {
        if (!this.o.g()) {
            this.o.e().i();
            if (str == null) {
                this.o.f().n(this.n.l);
                return;
            } else {
                this.o.f().a(this.n.l, str);
                return;
            }
        }
        if (this.o.c()) {
            io.realm.internal.q qVarF = this.o.f();
            if (str == null) {
                qVarF.b().N(this.n.l, qVarF.T(), true);
            } else {
                qVarF.b().O(this.n.l, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7, io.realm.InterfaceC1617v1
    public void T5(String str) {
        if (!this.o.g()) {
            this.o.e().i();
            if (str == null) {
                this.o.f().n(this.n.o);
                return;
            } else {
                this.o.f().a(this.n.o, str);
                return;
            }
        }
        if (this.o.c()) {
            io.realm.internal.q qVarF = this.o.f();
            if (str == null) {
                qVarF.b().N(this.n.o, qVarF.T(), true);
            } else {
                qVarF.b().O(this.n.o, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7, io.realm.InterfaceC1617v1
    public void V5(String str) {
        if (!this.o.g()) {
            this.o.e().i();
            if (str == null) {
                this.o.f().n(this.n.n);
                return;
            } else {
                this.o.f().a(this.n.n, str);
                return;
            }
        }
        if (this.o.c()) {
            io.realm.internal.q qVarF = this.o.f();
            if (str == null) {
                qVarF.b().N(this.n.n, qVarF.T(), true);
            } else {
                qVarF.b().O(this.n.n, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7, io.realm.InterfaceC1617v1
    /* JADX INFO: renamed from: Z0 */
    public String getFacilityStatusMessage() {
        this.o.e().i();
        return this.o.f().O(this.n.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7, io.realm.InterfaceC1617v1
    /* JADX INFO: renamed from: Z1 */
    public String getStandbyTimeDisplayTypeValue() {
        this.o.e().i();
        return this.o.f().O(this.n.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7, io.realm.InterfaceC1617v1
    /* JADX INFO: renamed from: a */
    public long getId() {
        this.o.e().i();
        return this.o.f().E(this.n.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7, io.realm.InterfaceC1617v1
    /* JADX INFO: renamed from: a1 */
    public String getFacilityStatusValue() {
        this.o.e().i();
        return this.o.f().O(this.n.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7, io.realm.InterfaceC1617v1
    /* JADX INFO: renamed from: c0 */
    public Boolean getIsSunset() {
        this.o.e().i();
        if (this.o.f().k(this.n.k)) {
            return null;
        }
        return Boolean.valueOf(this.o.f().D(this.n.k));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7, io.realm.InterfaceC1617v1
    public void d(long j) {
        if (this.o.g()) {
            return;
        }
        this.o.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7, io.realm.InterfaceC1617v1
    /* JADX INFO: renamed from: f */
    public String getFacilityCode() {
        this.o.e().i();
        return this.o.f().O(this.n.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7, io.realm.InterfaceC1617v1
    public void f6(Boolean bool) {
        if (!this.o.g()) {
            this.o.e().i();
            if (bool == null) {
                this.o.f().n(this.n.k);
                return;
            } else {
                this.o.f().x(this.n.k, bool.booleanValue());
                return;
            }
        }
        if (this.o.c()) {
            io.realm.internal.q qVarF = this.o.f();
            if (bool == null) {
                qVarF.b().N(this.n.k, qVarF.T(), true);
            } else {
                qVarF.b().I(this.n.k, qVarF.T(), bool.booleanValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7, io.realm.InterfaceC1617v1
    public void g(String str) {
        if (!this.o.g()) {
            this.o.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            this.o.f().a(this.n.f, str);
            return;
        }
        if (this.o.c()) {
            io.realm.internal.q qVarF = this.o.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            qVarF.b().O(this.n.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7, io.realm.InterfaceC1617v1
    public void j1(String str) {
        if (!this.o.g()) {
            this.o.e().i();
            if (str == null) {
                this.o.f().n(this.n.g);
                return;
            } else {
                this.o.f().a(this.n.g, str);
                return;
            }
        }
        if (this.o.c()) {
            io.realm.internal.q qVarF = this.o.f();
            if (str == null) {
                qVarF.b().N(this.n.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.n.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7, io.realm.InterfaceC1617v1
    /* JADX INFO: renamed from: k1 */
    public W<AttractionConditionOperatingV5> getOperatings() {
        this.o.e().i();
        W<AttractionConditionOperatingV5> w = this.p;
        if (w != null) {
            return w;
        }
        W<AttractionConditionOperatingV5> w2 = new W<>(AttractionConditionOperatingV5.class, this.o.f().G(this.n.p), this.o.e());
        this.p = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7, io.realm.InterfaceC1617v1
    public void m1(W<AttractionConditionOperatingV5> w) {
        int i = 0;
        if (this.o.g()) {
            if (!this.o.c() || this.o.d().contains("operatings")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.o.e();
                W<AttractionConditionOperatingV5> w2 = new W<>();
                for (AttractionConditionOperatingV5 attractionConditionOperatingV5 : w) {
                    if (attractionConditionOperatingV5 == null || AbstractC1490c0.Wm(attractionConditionOperatingV5)) {
                        w2.add(attractionConditionOperatingV5);
                    } else {
                        w2.add((AttractionConditionOperatingV5) m.Z0(attractionConditionOperatingV5, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.o.e().i();
        OsList osListG = this.o.f().G(this.n.p);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (AttractionConditionOperatingV5) w.get(i);
                this.o.b(z);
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
            Z z2 = (AttractionConditionOperatingV5) w.get(i);
            this.o.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7, io.realm.InterfaceC1617v1
    public void n1(String str) {
        if (!this.o.g()) {
            this.o.e().i();
            if (str == null) {
                this.o.f().n(this.n.h);
                return;
            } else {
                this.o.f().a(this.n.h, str);
                return;
            }
        }
        if (this.o.c()) {
            io.realm.internal.q qVarF = this.o.f();
            if (str == null) {
                qVarF.b().N(this.n.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.n.h, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7, io.realm.InterfaceC1617v1
    /* JADX INFO: renamed from: p4 */
    public String getPremierAccessStatusValue() {
        this.o.e().i();
        return this.o.f().O(this.n.o);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.o;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7, io.realm.InterfaceC1617v1
    /* JADX INFO: renamed from: x5 */
    public String getEntryRequestConditionStatusValue() {
        this.o.e().i();
        return this.o.f().O(this.n.n);
    }
}
