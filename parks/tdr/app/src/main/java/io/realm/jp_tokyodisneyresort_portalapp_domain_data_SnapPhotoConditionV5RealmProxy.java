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
import jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoOperatingV5;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy extends SnapPhotoConditionV5 implements io.realm.internal.o, W3 {
    private static final OsObjectSchemaInfo l = ln();
    private a i;
    private J<SnapPhotoConditionV5> j;
    private W<SnapPhotoOperatingV5> k;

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
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("SnapPhotoConditionV5");
            this.e = a("id", "id", osObjectSchemaInfoB);
            this.f = a("facilityCode", "facilityCode", osObjectSchemaInfoB);
            this.g = a("facilityStatusValue", "facilityStatusValue", osObjectSchemaInfoB);
            this.h = a("facilityStatusMessage", "facilityStatusMessage", osObjectSchemaInfoB);
            this.i = a("standbyTime", "standbyTime", osObjectSchemaInfoB);
            this.j = a("standbyTimeDisplayTypeValue", "standbyTimeDisplayTypeValue", osObjectSchemaInfoB);
            this.k = a("operatings", "operatings", osObjectSchemaInfoB);
            this.l = a("cameraman", "cameraman", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy() {
        this.j.k();
    }

    public static SnapPhotoConditionV5 hn(M m, a aVar, SnapPhotoConditionV5 snapPhotoConditionV5, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(snapPhotoConditionV5);
        if (z3 != null) {
            return (SnapPhotoConditionV5) z3;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(SnapPhotoConditionV5.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(snapPhotoConditionV5.getId()));
        osObjectBuilder.n1(aVar.f, snapPhotoConditionV5.getFacilityCode());
        osObjectBuilder.n1(aVar.g, snapPhotoConditionV5.getFacilityStatusValue());
        osObjectBuilder.n1(aVar.h, snapPhotoConditionV5.getFacilityStatusMessage());
        osObjectBuilder.h1(aVar.i, snapPhotoConditionV5.getStandbyTime());
        osObjectBuilder.n1(aVar.j, snapPhotoConditionV5.getStandbyTimeDisplayTypeValue());
        jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy jp_tokyodisneyresort_portalapp_domain_data_snapphotoconditionv5realmproxyRn = rn(m, osObjectBuilder.o1());
        map.put(snapPhotoConditionV5, jp_tokyodisneyresort_portalapp_domain_data_snapphotoconditionv5realmproxyRn);
        W<SnapPhotoOperatingV5> operatings = snapPhotoConditionV5.getOperatings();
        if (operatings != null) {
            W<SnapPhotoOperatingV5> operatings2 = jp_tokyodisneyresort_portalapp_domain_data_snapphotoconditionv5realmproxyRn.getOperatings();
            operatings2.clear();
            int i = 0;
            while (i < operatings.size()) {
                SnapPhotoOperatingV5 snapPhotoOperatingV5 = operatings.get(i);
                SnapPhotoOperatingV5 snapPhotoOperatingV6 = (SnapPhotoOperatingV5) map.get(snapPhotoOperatingV5);
                if (snapPhotoOperatingV6 != null) {
                    operatings2.add(snapPhotoOperatingV6);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    M m3 = m;
                    boolean z8 = z;
                    Map<Z, io.realm.internal.o> map3 = map;
                    Set<EnumC1610u> set3 = set;
                    SnapPhotoOperatingV5 snapPhotoOperatingV5Gn = jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoOperatingV5RealmProxy.gn(m3, (jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoOperatingV5RealmProxy.a) m.Y().h(SnapPhotoOperatingV5.class), snapPhotoOperatingV5, z8, map3, set3);
                    m2 = m3;
                    z2 = z8;
                    map2 = map3;
                    set2 = set3;
                    operatings2.add(snapPhotoOperatingV5Gn);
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
        CameramanConditionV2 cameraman = snapPhotoConditionV5.getCameraman();
        if (cameraman == null) {
            jp_tokyodisneyresort_portalapp_domain_data_snapphotoconditionv5realmproxyRn.H2(null);
            return jp_tokyodisneyresort_portalapp_domain_data_snapphotoconditionv5realmproxyRn;
        }
        CameramanConditionV2 cameramanConditionV2 = (CameramanConditionV2) map4.get(cameraman);
        if (cameramanConditionV2 != null) {
            jp_tokyodisneyresort_portalapp_domain_data_snapphotoconditionv5realmproxyRn.H2(cameramanConditionV2);
            return jp_tokyodisneyresort_portalapp_domain_data_snapphotoconditionv5realmproxyRn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_snapphotoconditionv5realmproxyRn.H2(jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.fn(m4, (jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.a) m4.Y().h(CameramanConditionV2.class), cameraman, z9, map4, set4));
        return jp_tokyodisneyresort_portalapp_domain_data_snapphotoconditionv5realmproxyRn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SnapPhotoConditionV5 in(M m, a aVar, SnapPhotoConditionV5 snapPhotoConditionV5, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((snapPhotoConditionV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(snapPhotoConditionV5)) {
            io.realm.internal.o oVar = (io.realm.internal.o) snapPhotoConditionV5;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return snapPhotoConditionV5;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(snapPhotoConditionV5);
        if (oVar2 != null) {
            return (SnapPhotoConditionV5) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy jp_tokyodisneyresort_portalapp_domain_data_snapphotoconditionv5realmproxy = null;
        if (z) {
            Table tableN1 = m.n1(SnapPhotoConditionV5.class);
            long jG = tableN1.g(aVar.e, snapPhotoConditionV5.getId());
            if (jG == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jG), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_snapphotoconditionv5realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy();
                    map.put(snapPhotoConditionV5, jp_tokyodisneyresort_portalapp_domain_data_snapphotoconditionv5realmproxy);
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
        return z2 ? sn(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_snapphotoconditionv5realmproxy, snapPhotoConditionV5, map, set) : hn(m, aVar, snapPhotoConditionV5, z, map, set);
    }

    public static a jn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SnapPhotoConditionV5 kn(SnapPhotoConditionV5 snapPhotoConditionV5, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        SnapPhotoConditionV5 snapPhotoConditionV6;
        if (i > i2 || snapPhotoConditionV5 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(snapPhotoConditionV5);
        if (aVar == null) {
            snapPhotoConditionV6 = new SnapPhotoConditionV5();
            map.put(snapPhotoConditionV5, new io.realm.internal.o.a<>(i, snapPhotoConditionV6));
        } else {
            if (i >= aVar.a) {
                return (SnapPhotoConditionV5) aVar.b;
            }
            SnapPhotoConditionV5 snapPhotoConditionV7 = (SnapPhotoConditionV5) aVar.b;
            aVar.a = i;
            snapPhotoConditionV6 = snapPhotoConditionV7;
        }
        snapPhotoConditionV6.d(snapPhotoConditionV5.getId());
        snapPhotoConditionV6.g(snapPhotoConditionV5.getFacilityCode());
        snapPhotoConditionV6.j1(snapPhotoConditionV5.getFacilityStatusValue());
        snapPhotoConditionV6.n1(snapPhotoConditionV5.getFacilityStatusMessage());
        snapPhotoConditionV6.G2(snapPhotoConditionV5.getStandbyTime());
        snapPhotoConditionV6.N1(snapPhotoConditionV5.getStandbyTimeDisplayTypeValue());
        if (i == i2) {
            snapPhotoConditionV6.m1(null);
        } else {
            W<SnapPhotoOperatingV5> operatings = snapPhotoConditionV5.getOperatings();
            W<SnapPhotoOperatingV5> w = new W<>();
            snapPhotoConditionV6.m1(w);
            int i3 = i + 1;
            int size = operatings.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoOperatingV5RealmProxy.in(operatings.get(i4), i3, i2, map));
            }
        }
        snapPhotoConditionV6.H2(jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.hn(snapPhotoConditionV5.getCameraman(), i + 1, i2, map));
        return snapPhotoConditionV6;
    }

    private static OsObjectSchemaInfo ln() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "SnapPhotoConditionV5", false, 8, 0);
        RealmFieldType realmFieldType = RealmFieldType.INTEGER;
        bVar.b("", "id", realmFieldType, true, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.STRING;
        bVar.b("", "facilityCode", realmFieldType2, false, false, true);
        bVar.b("", "facilityStatusValue", realmFieldType2, false, false, false);
        bVar.b("", "facilityStatusMessage", realmFieldType2, false, false, false);
        bVar.b("", "standbyTime", realmFieldType, false, false, false);
        bVar.b("", "standbyTimeDisplayTypeValue", realmFieldType2, false, false, true);
        bVar.a("", "operatings", RealmFieldType.LIST, "SnapPhotoOperatingV5");
        bVar.a("", "cameraman", RealmFieldType.OBJECT, "CameramanConditionV2");
        return bVar.d();
    }

    public static OsObjectSchemaInfo mn() {
        return l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long nn(M m, SnapPhotoConditionV5 snapPhotoConditionV5, Map<Z, Long> map) {
        if ((snapPhotoConditionV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(snapPhotoConditionV5)) {
            io.realm.internal.o oVar = (io.realm.internal.o) snapPhotoConditionV5;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(SnapPhotoConditionV5.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SnapPhotoConditionV5.class);
        long j = aVar.e;
        Long lValueOf = Long.valueOf(snapPhotoConditionV5.getId());
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, snapPhotoConditionV5.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(snapPhotoConditionV5.getId()));
        } else {
            Table.Q(lValueOf);
        }
        map.put(snapPhotoConditionV5, Long.valueOf(jNativeFindFirstInt));
        String facilityCode = snapPhotoConditionV5.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, facilityCode, false);
        }
        String facilityStatusValue = snapPhotoConditionV5.getFacilityStatusValue();
        if (facilityStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, facilityStatusValue, false);
        }
        String facilityStatusMessage = snapPhotoConditionV5.getFacilityStatusMessage();
        if (facilityStatusMessage != null) {
            Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, facilityStatusMessage, false);
        }
        Integer standbyTime = snapPhotoConditionV5.getStandbyTime();
        if (standbyTime != null) {
            Table.nativeSetLong(nativePtr, aVar.i, jNativeFindFirstInt, standbyTime.longValue(), false);
        }
        String standbyTimeDisplayTypeValue = snapPhotoConditionV5.getStandbyTimeDisplayTypeValue();
        if (standbyTimeDisplayTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.j, jNativeFindFirstInt, standbyTimeDisplayTypeValue, false);
        }
        W<SnapPhotoOperatingV5> operatings = snapPhotoConditionV5.getOperatings();
        if (operatings != null) {
            OsList osList = new OsList(tableN1.v(jNativeFindFirstInt), aVar.k);
            for (SnapPhotoOperatingV5 snapPhotoOperatingV5 : operatings) {
                Long lValueOf2 = map.get(snapPhotoOperatingV5);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoOperatingV5RealmProxy.ln(m, snapPhotoOperatingV5, map));
                }
                osList.k(lValueOf2.longValue());
            }
        }
        CameramanConditionV2 cameraman = snapPhotoConditionV5.getCameraman();
        if (cameraman != null) {
            Long lValueOf3 = map.get(cameraman);
            if (lValueOf3 == null) {
                lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.kn(m, cameraman, map));
            }
            Table.nativeSetLink(nativePtr, aVar.l, jNativeFindFirstInt, lValueOf3.longValue(), false);
        }
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void on(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(SnapPhotoConditionV5.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SnapPhotoConditionV5.class);
        long j = aVar.e;
        while (it.hasNext()) {
            SnapPhotoConditionV5 snapPhotoConditionV5 = (SnapPhotoConditionV5) it.next();
            if (!map.containsKey(snapPhotoConditionV5)) {
                if ((snapPhotoConditionV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(snapPhotoConditionV5)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) snapPhotoConditionV5;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(snapPhotoConditionV5, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                Long lValueOf = Long.valueOf(snapPhotoConditionV5.getId());
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, snapPhotoConditionV5.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(snapPhotoConditionV5.getId()));
                } else {
                    Table.Q(lValueOf);
                }
                map.put(snapPhotoConditionV5, Long.valueOf(jNativeFindFirstInt));
                String facilityCode = snapPhotoConditionV5.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, facilityCode, false);
                }
                String facilityStatusValue = snapPhotoConditionV5.getFacilityStatusValue();
                if (facilityStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, facilityStatusValue, false);
                }
                String facilityStatusMessage = snapPhotoConditionV5.getFacilityStatusMessage();
                if (facilityStatusMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, facilityStatusMessage, false);
                }
                Integer standbyTime = snapPhotoConditionV5.getStandbyTime();
                if (standbyTime != null) {
                    Table.nativeSetLong(nativePtr, aVar.i, jNativeFindFirstInt, standbyTime.longValue(), false);
                }
                String standbyTimeDisplayTypeValue = snapPhotoConditionV5.getStandbyTimeDisplayTypeValue();
                if (standbyTimeDisplayTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jNativeFindFirstInt, standbyTimeDisplayTypeValue, false);
                }
                W<SnapPhotoOperatingV5> operatings = snapPhotoConditionV5.getOperatings();
                if (operatings != null) {
                    OsList osList = new OsList(tableN1.v(jNativeFindFirstInt), aVar.k);
                    for (SnapPhotoOperatingV5 snapPhotoOperatingV5 : operatings) {
                        Long lValueOf2 = map.get(snapPhotoOperatingV5);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoOperatingV5RealmProxy.ln(m, snapPhotoOperatingV5, map));
                        }
                        osList.k(lValueOf2.longValue());
                    }
                }
                CameramanConditionV2 cameraman = snapPhotoConditionV5.getCameraman();
                if (cameraman != null) {
                    Long lValueOf3 = map.get(cameraman);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.kn(m, cameraman, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.l, jNativeFindFirstInt, lValueOf3.longValue(), false);
                }
                j = j2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long pn(M m, SnapPhotoConditionV5 snapPhotoConditionV5, Map<Z, Long> map) {
        if ((snapPhotoConditionV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(snapPhotoConditionV5)) {
            io.realm.internal.o oVar = (io.realm.internal.o) snapPhotoConditionV5;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(SnapPhotoConditionV5.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SnapPhotoConditionV5.class);
        long j = aVar.e;
        snapPhotoConditionV5.getId();
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, snapPhotoConditionV5.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(snapPhotoConditionV5.getId()));
        }
        map.put(snapPhotoConditionV5, Long.valueOf(jNativeFindFirstInt));
        String facilityCode = snapPhotoConditionV5.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, facilityCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
        }
        String facilityStatusValue = snapPhotoConditionV5.getFacilityStatusValue();
        if (facilityStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, facilityStatusValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
        }
        String facilityStatusMessage = snapPhotoConditionV5.getFacilityStatusMessage();
        if (facilityStatusMessage != null) {
            Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, facilityStatusMessage, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jNativeFindFirstInt, false);
        }
        Integer standbyTime = snapPhotoConditionV5.getStandbyTime();
        if (standbyTime != null) {
            Table.nativeSetLong(nativePtr, aVar.i, jNativeFindFirstInt, standbyTime.longValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
        }
        String standbyTimeDisplayTypeValue = snapPhotoConditionV5.getStandbyTimeDisplayTypeValue();
        if (standbyTimeDisplayTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.j, jNativeFindFirstInt, standbyTimeDisplayTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.j, jNativeFindFirstInt, false);
        }
        OsList osList = new OsList(tableN1.v(jNativeFindFirstInt), aVar.k);
        W<SnapPhotoOperatingV5> operatings = snapPhotoConditionV5.getOperatings();
        if (operatings == null || operatings.size() != osList.Y()) {
            osList.K();
            if (operatings != null) {
                for (SnapPhotoOperatingV5 snapPhotoOperatingV5 : operatings) {
                    Long lValueOf = map.get(snapPhotoOperatingV5);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoOperatingV5RealmProxy.nn(m, snapPhotoOperatingV5, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = operatings.size();
            for (int i = 0; i < size; i++) {
                SnapPhotoOperatingV5 snapPhotoOperatingV6 = operatings.get(i);
                Long lValueOf2 = map.get(snapPhotoOperatingV6);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoOperatingV5RealmProxy.nn(m, snapPhotoOperatingV6, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        CameramanConditionV2 cameraman = snapPhotoConditionV5.getCameraman();
        if (cameraman == null) {
            Table.nativeNullifyLink(nativePtr, aVar.l, jNativeFindFirstInt);
            return jNativeFindFirstInt;
        }
        Long lValueOf3 = map.get(cameraman);
        if (lValueOf3 == null) {
            lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.mn(m, cameraman, map));
        }
        Table.nativeSetLink(nativePtr, aVar.l, jNativeFindFirstInt, lValueOf3.longValue(), false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void qn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table table;
        long j;
        long j2;
        Table tableN1 = m.n1(SnapPhotoConditionV5.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SnapPhotoConditionV5.class);
        long j3 = aVar.e;
        while (it.hasNext()) {
            SnapPhotoConditionV5 snapPhotoConditionV5 = (SnapPhotoConditionV5) it.next();
            if (!map.containsKey(snapPhotoConditionV5)) {
                if ((snapPhotoConditionV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(snapPhotoConditionV5)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) snapPhotoConditionV5;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(snapPhotoConditionV5, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                snapPhotoConditionV5.getId();
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j3, snapPhotoConditionV5.getId());
                long j4 = j3;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j4, Long.valueOf(snapPhotoConditionV5.getId()));
                }
                map.put(snapPhotoConditionV5, Long.valueOf(jNativeFindFirstInt));
                String facilityCode = snapPhotoConditionV5.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, facilityCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
                }
                String facilityStatusValue = snapPhotoConditionV5.getFacilityStatusValue();
                if (facilityStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, facilityStatusValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
                }
                String facilityStatusMessage = snapPhotoConditionV5.getFacilityStatusMessage();
                if (facilityStatusMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, facilityStatusMessage, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jNativeFindFirstInt, false);
                }
                Integer standbyTime = snapPhotoConditionV5.getStandbyTime();
                if (standbyTime != null) {
                    Table.nativeSetLong(nativePtr, aVar.i, jNativeFindFirstInt, standbyTime.longValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
                }
                String standbyTimeDisplayTypeValue = snapPhotoConditionV5.getStandbyTimeDisplayTypeValue();
                if (standbyTimeDisplayTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jNativeFindFirstInt, standbyTimeDisplayTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, jNativeFindFirstInt, false);
                }
                OsList osList = new OsList(tableN1.v(jNativeFindFirstInt), aVar.k);
                W<SnapPhotoOperatingV5> operatings = snapPhotoConditionV5.getOperatings();
                if (operatings == null || operatings.size() != osList.Y()) {
                    table = tableN1;
                    j = nativePtr;
                    j2 = jNativeFindFirstInt;
                    osList.K();
                    if (operatings != null) {
                        for (SnapPhotoOperatingV5 snapPhotoOperatingV5 : operatings) {
                            Long lValueOf = map.get(snapPhotoOperatingV5);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoOperatingV5RealmProxy.nn(m, snapPhotoOperatingV5, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = operatings.size();
                    int i = 0;
                    while (i < size) {
                        SnapPhotoOperatingV5 snapPhotoOperatingV6 = operatings.get(i);
                        Long lValueOf2 = map.get(snapPhotoOperatingV6);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoOperatingV5RealmProxy.nn(m, snapPhotoOperatingV6, map));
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
                CameramanConditionV2 cameraman = snapPhotoConditionV5.getCameraman();
                if (cameraman != null) {
                    Long lValueOf3 = map.get(cameraman);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.mn(m, cameraman, map));
                    }
                    long j9 = aVar.l;
                    long jLongValue = lValueOf3.longValue();
                    nativePtr = j;
                    Table.nativeSetLink(nativePtr, j9, j2, jLongValue, false);
                } else {
                    nativePtr = j;
                    Table.nativeNullifyLink(nativePtr, aVar.l, j2);
                }
                j3 = j4;
                tableN1 = table;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy rn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(SnapPhotoConditionV5.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy jp_tokyodisneyresort_portalapp_domain_data_snapphotoconditionv5realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_snapphotoconditionv5realmproxy;
    }

    static SnapPhotoConditionV5 sn(M m, a aVar, SnapPhotoConditionV5 snapPhotoConditionV5, SnapPhotoConditionV5 snapPhotoConditionV6, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(SnapPhotoConditionV5.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(snapPhotoConditionV6.getId()));
        osObjectBuilder.n1(aVar.f, snapPhotoConditionV6.getFacilityCode());
        osObjectBuilder.n1(aVar.g, snapPhotoConditionV6.getFacilityStatusValue());
        osObjectBuilder.n1(aVar.h, snapPhotoConditionV6.getFacilityStatusMessage());
        osObjectBuilder.h1(aVar.i, snapPhotoConditionV6.getStandbyTime());
        osObjectBuilder.n1(aVar.j, snapPhotoConditionV6.getStandbyTimeDisplayTypeValue());
        W<SnapPhotoOperatingV5> operatings = snapPhotoConditionV6.getOperatings();
        if (operatings != null) {
            W w = new W();
            for (int i = 0; i < operatings.size(); i++) {
                SnapPhotoOperatingV5 snapPhotoOperatingV5 = operatings.get(i);
                SnapPhotoOperatingV5 snapPhotoOperatingV6 = (SnapPhotoOperatingV5) map.get(snapPhotoOperatingV5);
                if (snapPhotoOperatingV6 != null) {
                    w.add(snapPhotoOperatingV6);
                } else {
                    w.add(jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoOperatingV5RealmProxy.gn(m, (jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoOperatingV5RealmProxy.a) m.Y().h(SnapPhotoOperatingV5.class), snapPhotoOperatingV5, true, map, set));
                }
            }
            osObjectBuilder.m1(aVar.k, w);
        } else {
            osObjectBuilder.m1(aVar.k, new W());
        }
        CameramanConditionV2 cameraman = snapPhotoConditionV6.getCameraman();
        if (cameraman == null) {
            osObjectBuilder.k1(aVar.l);
        } else {
            CameramanConditionV2 cameramanConditionV2 = (CameramanConditionV2) map.get(cameraman);
            if (cameramanConditionV2 != null) {
                osObjectBuilder.l1(aVar.l, cameramanConditionV2);
            } else {
                osObjectBuilder.l1(aVar.l, jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.fn(m, (jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.a) m.Y().h(CameramanConditionV2.class), cameraman, true, map, set));
            }
        }
        osObjectBuilder.p1();
        return snapPhotoConditionV5;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoConditionV5, io.realm.W3
    /* JADX INFO: renamed from: F2 */
    public CameramanConditionV2 getCameraman() {
        this.j.e().i();
        if (this.j.f().N(this.i.l)) {
            return null;
        }
        return (CameramanConditionV2) this.j.e().Q(CameramanConditionV2.class, this.j.f().q(this.i.l), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoConditionV5, io.realm.W3
    public void G2(Integer num) {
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoConditionV5, io.realm.W3
    public void H2(CameramanConditionV2 cameramanConditionV2) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.j.e();
        if (!this.j.g()) {
            this.j.e().i();
            if (cameramanConditionV2 == 0) {
                this.j.f().J(this.i.l);
                return;
            } else {
                this.j.b(cameramanConditionV2);
                this.j.f().i(this.i.l, ((io.realm.internal.o) cameramanConditionV2).wd().f().T());
                return;
            }
        }
        if (this.j.c()) {
            if (this.j.d().contains("cameraman")) {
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
            io.realm.internal.q qVarF = this.j.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.i.l);
            } else {
                this.j.b(abstractC1490c0);
                qVarF.b().L(this.i.l, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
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
        J<SnapPhotoConditionV5> j = new J<>(this);
        this.j = j;
        j.m(dVar.e());
        this.j.n(dVar.f());
        this.j.j(dVar.b());
        this.j.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoConditionV5, io.realm.W3
    /* JADX INFO: renamed from: L2 */
    public Integer getStandbyTime() {
        this.j.e().i();
        if (this.j.f().k(this.i.i)) {
            return null;
        }
        return Integer.valueOf((int) this.j.f().E(this.i.i));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoConditionV5, io.realm.W3
    public void N1(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'standbyTimeDisplayTypeValue' to null.");
            }
            this.j.f().a(this.i.j, str);
            return;
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'standbyTimeDisplayTypeValue' to null.");
            }
            qVarF.b().O(this.i.j, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoConditionV5, io.realm.W3
    /* JADX INFO: renamed from: Z0 */
    public String getFacilityStatusMessage() {
        this.j.e().i();
        return this.j.f().O(this.i.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoConditionV5, io.realm.W3
    /* JADX INFO: renamed from: Z1 */
    public String getStandbyTimeDisplayTypeValue() {
        this.j.e().i();
        return this.j.f().O(this.i.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoConditionV5, io.realm.W3
    /* JADX INFO: renamed from: a */
    public long getId() {
        this.j.e().i();
        return this.j.f().E(this.i.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoConditionV5, io.realm.W3
    /* JADX INFO: renamed from: a1 */
    public String getFacilityStatusValue() {
        this.j.e().i();
        return this.j.f().O(this.i.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoConditionV5, io.realm.W3
    public void d(long j) {
        if (this.j.g()) {
            return;
        }
        this.j.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoConditionV5, io.realm.W3
    /* JADX INFO: renamed from: f */
    public String getFacilityCode() {
        this.j.e().i();
        return this.j.f().O(this.i.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoConditionV5, io.realm.W3
    public void g(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            this.j.f().a(this.i.f, str);
            return;
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            qVarF.b().O(this.i.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoConditionV5, io.realm.W3
    public void j1(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                this.j.f().n(this.i.g);
                return;
            } else {
                this.j.f().a(this.i.g, str);
                return;
            }
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                qVarF.b().N(this.i.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.i.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoConditionV5, io.realm.W3
    /* JADX INFO: renamed from: k1 */
    public W<SnapPhotoOperatingV5> getOperatings() {
        this.j.e().i();
        W<SnapPhotoOperatingV5> w = this.k;
        if (w != null) {
            return w;
        }
        W<SnapPhotoOperatingV5> w2 = new W<>(SnapPhotoOperatingV5.class, this.j.f().G(this.i.k), this.j.e());
        this.k = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoConditionV5, io.realm.W3
    public void m1(W<SnapPhotoOperatingV5> w) {
        int i = 0;
        if (this.j.g()) {
            if (!this.j.c() || this.j.d().contains("operatings")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.j.e();
                W<SnapPhotoOperatingV5> w2 = new W<>();
                for (SnapPhotoOperatingV5 snapPhotoOperatingV5 : w) {
                    if (snapPhotoOperatingV5 == null || AbstractC1490c0.Wm(snapPhotoOperatingV5)) {
                        w2.add(snapPhotoOperatingV5);
                    } else {
                        w2.add((SnapPhotoOperatingV5) m.Z0(snapPhotoOperatingV5, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.j.e().i();
        OsList osListG = this.j.f().G(this.i.k);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (SnapPhotoOperatingV5) w.get(i);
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
            Z z2 = (SnapPhotoOperatingV5) w.get(i);
            this.j.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoConditionV5, io.realm.W3
    public void n1(String str) {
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
    public J<?> wd() {
        return this.j;
    }
}
