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
import jp.tokyodisneyresort.portalapp.domain.data.ShopConditionOperatingV5;
import jp.tokyodisneyresort.portalapp.domain.data.ShopConditionV5;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy extends ShopConditionV5 implements io.realm.internal.o, R3 {
    private static final OsObjectSchemaInfo n = on();
    private a k;
    private J<ShopConditionV5> l;
    private W<ShopConditionOperatingV5> m;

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

        a(OsSchemaInfo osSchemaInfo) {
            super(10);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("ShopConditionV5");
            this.e = a("id", "id", osObjectSchemaInfoB);
            this.f = a("facilityCode", "facilityCode", osObjectSchemaInfoB);
            this.g = a("facilityStatusValue", "facilityStatusValue", osObjectSchemaInfoB);
            this.h = a("facilityStatusMessage", "facilityStatusMessage", osObjectSchemaInfoB);
            this.i = a("standbyTime", "standbyTime", osObjectSchemaInfoB);
            this.j = a("standbyTimeDisplayTypeValue", "standbyTimeDisplayTypeValue", osObjectSchemaInfoB);
            this.k = a("isSunset", "isSunset", osObjectSchemaInfoB);
            this.l = a("standbyPassStatusValue", "standbyPassStatusValue", osObjectSchemaInfoB);
            this.m = a("operatings", "operatings", osObjectSchemaInfoB);
            this.n = a("cameraman", "cameraman", osObjectSchemaInfoB);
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
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy() {
        this.l.k();
    }

    public static ShopConditionV5 kn(M m, a aVar, ShopConditionV5 shopConditionV5, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(shopConditionV5);
        if (z3 != null) {
            return (ShopConditionV5) z3;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(ShopConditionV5.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(shopConditionV5.getId()));
        osObjectBuilder.n1(aVar.f, shopConditionV5.getFacilityCode());
        osObjectBuilder.n1(aVar.g, shopConditionV5.getFacilityStatusValue());
        osObjectBuilder.n1(aVar.h, shopConditionV5.getFacilityStatusMessage());
        osObjectBuilder.h1(aVar.i, shopConditionV5.getStandbyTime());
        osObjectBuilder.n1(aVar.j, shopConditionV5.getStandbyTimeDisplayTypeValue());
        osObjectBuilder.b1(aVar.k, shopConditionV5.getIsSunset());
        osObjectBuilder.n1(aVar.l, shopConditionV5.getStandbyPassStatusValue());
        jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy jp_tokyodisneyresort_portalapp_domain_data_shopconditionv5realmproxyUn = un(m, osObjectBuilder.o1());
        map.put(shopConditionV5, jp_tokyodisneyresort_portalapp_domain_data_shopconditionv5realmproxyUn);
        W<ShopConditionOperatingV5> operatings = shopConditionV5.getOperatings();
        if (operatings != null) {
            W<ShopConditionOperatingV5> operatings2 = jp_tokyodisneyresort_portalapp_domain_data_shopconditionv5realmproxyUn.getOperatings();
            operatings2.clear();
            int i = 0;
            while (i < operatings.size()) {
                ShopConditionOperatingV5 shopConditionOperatingV5 = operatings.get(i);
                ShopConditionOperatingV5 shopConditionOperatingV6 = (ShopConditionOperatingV5) map.get(shopConditionOperatingV5);
                if (shopConditionOperatingV6 != null) {
                    operatings2.add(shopConditionOperatingV6);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    M m3 = m;
                    boolean z8 = z;
                    Map<Z, io.realm.internal.o> map3 = map;
                    Set<EnumC1610u> set3 = set;
                    ShopConditionOperatingV5 shopConditionOperatingV5In = jp_tokyodisneyresort_portalapp_domain_data_ShopConditionOperatingV5RealmProxy.in(m3, (jp_tokyodisneyresort_portalapp_domain_data_ShopConditionOperatingV5RealmProxy.a) m.Y().h(ShopConditionOperatingV5.class), shopConditionOperatingV5, z8, map3, set3);
                    m2 = m3;
                    z2 = z8;
                    map2 = map3;
                    set2 = set3;
                    operatings2.add(shopConditionOperatingV5In);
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
        CameramanConditionV2 cameraman = shopConditionV5.getCameraman();
        if (cameraman == null) {
            jp_tokyodisneyresort_portalapp_domain_data_shopconditionv5realmproxyUn.H2(null);
            return jp_tokyodisneyresort_portalapp_domain_data_shopconditionv5realmproxyUn;
        }
        CameramanConditionV2 cameramanConditionV2 = (CameramanConditionV2) map4.get(cameraman);
        if (cameramanConditionV2 != null) {
            jp_tokyodisneyresort_portalapp_domain_data_shopconditionv5realmproxyUn.H2(cameramanConditionV2);
            return jp_tokyodisneyresort_portalapp_domain_data_shopconditionv5realmproxyUn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_shopconditionv5realmproxyUn.H2(jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.fn(m4, (jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.a) m4.Y().h(CameramanConditionV2.class), cameraman, z9, map4, set4));
        return jp_tokyodisneyresort_portalapp_domain_data_shopconditionv5realmproxyUn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ShopConditionV5 ln(M m, a aVar, ShopConditionV5 shopConditionV5, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((shopConditionV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(shopConditionV5)) {
            io.realm.internal.o oVar = (io.realm.internal.o) shopConditionV5;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return shopConditionV5;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(shopConditionV5);
        if (oVar2 != null) {
            return (ShopConditionV5) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy jp_tokyodisneyresort_portalapp_domain_data_shopconditionv5realmproxy = null;
        if (z) {
            Table tableN1 = m.n1(ShopConditionV5.class);
            long jG = tableN1.g(aVar.e, shopConditionV5.getId());
            if (jG == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jG), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_shopconditionv5realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy();
                    map.put(shopConditionV5, jp_tokyodisneyresort_portalapp_domain_data_shopconditionv5realmproxy);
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
        return z2 ? vn(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_shopconditionv5realmproxy, shopConditionV5, map, set) : kn(m, aVar, shopConditionV5, z, map, set);
    }

    public static a mn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ShopConditionV5 nn(ShopConditionV5 shopConditionV5, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        ShopConditionV5 shopConditionV6;
        if (i > i2 || shopConditionV5 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(shopConditionV5);
        if (aVar == null) {
            shopConditionV6 = new ShopConditionV5();
            map.put(shopConditionV5, new io.realm.internal.o.a<>(i, shopConditionV6));
        } else {
            if (i >= aVar.a) {
                return (ShopConditionV5) aVar.b;
            }
            ShopConditionV5 shopConditionV7 = (ShopConditionV5) aVar.b;
            aVar.a = i;
            shopConditionV6 = shopConditionV7;
        }
        shopConditionV6.d(shopConditionV5.getId());
        shopConditionV6.g(shopConditionV5.getFacilityCode());
        shopConditionV6.j1(shopConditionV5.getFacilityStatusValue());
        shopConditionV6.n1(shopConditionV5.getFacilityStatusMessage());
        shopConditionV6.G2(shopConditionV5.getStandbyTime());
        shopConditionV6.N1(shopConditionV5.getStandbyTimeDisplayTypeValue());
        shopConditionV6.f6(shopConditionV5.getIsSunset());
        shopConditionV6.Q3(shopConditionV5.getStandbyPassStatusValue());
        if (i == i2) {
            shopConditionV6.m1(null);
        } else {
            W<ShopConditionOperatingV5> operatings = shopConditionV5.getOperatings();
            W<ShopConditionOperatingV5> w = new W<>();
            shopConditionV6.m1(w);
            int i3 = i + 1;
            int size = operatings.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_data_ShopConditionOperatingV5RealmProxy.kn(operatings.get(i4), i3, i2, map));
            }
        }
        shopConditionV6.H2(jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.hn(shopConditionV5.getCameraman(), i + 1, i2, map));
        return shopConditionV6;
    }

    private static OsObjectSchemaInfo on() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "ShopConditionV5", false, 10, 0);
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
        bVar.a("", "operatings", RealmFieldType.LIST, "ShopConditionOperatingV5");
        bVar.a("", "cameraman", RealmFieldType.OBJECT, "CameramanConditionV2");
        return bVar.d();
    }

    public static OsObjectSchemaInfo pn() {
        return n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long qn(M m, ShopConditionV5 shopConditionV5, Map<Z, Long> map) {
        if ((shopConditionV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(shopConditionV5)) {
            io.realm.internal.o oVar = (io.realm.internal.o) shopConditionV5;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(ShopConditionV5.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ShopConditionV5.class);
        long j = aVar.e;
        Long lValueOf = Long.valueOf(shopConditionV5.getId());
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, shopConditionV5.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(shopConditionV5.getId()));
        } else {
            Table.Q(lValueOf);
        }
        map.put(shopConditionV5, Long.valueOf(jNativeFindFirstInt));
        String facilityCode = shopConditionV5.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, facilityCode, false);
        }
        String facilityStatusValue = shopConditionV5.getFacilityStatusValue();
        if (facilityStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, facilityStatusValue, false);
        }
        String facilityStatusMessage = shopConditionV5.getFacilityStatusMessage();
        if (facilityStatusMessage != null) {
            Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, facilityStatusMessage, false);
        }
        Integer standbyTime = shopConditionV5.getStandbyTime();
        if (standbyTime != null) {
            Table.nativeSetLong(nativePtr, aVar.i, jNativeFindFirstInt, standbyTime.longValue(), false);
        }
        String standbyTimeDisplayTypeValue = shopConditionV5.getStandbyTimeDisplayTypeValue();
        if (standbyTimeDisplayTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.j, jNativeFindFirstInt, standbyTimeDisplayTypeValue, false);
        }
        Boolean isSunset = shopConditionV5.getIsSunset();
        if (isSunset != null) {
            Table.nativeSetBoolean(nativePtr, aVar.k, jNativeFindFirstInt, isSunset.booleanValue(), false);
        }
        String standbyPassStatusValue = shopConditionV5.getStandbyPassStatusValue();
        if (standbyPassStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.l, jNativeFindFirstInt, standbyPassStatusValue, false);
        }
        W<ShopConditionOperatingV5> operatings = shopConditionV5.getOperatings();
        if (operatings != null) {
            OsList osList = new OsList(tableN1.v(jNativeFindFirstInt), aVar.m);
            for (ShopConditionOperatingV5 shopConditionOperatingV5 : operatings) {
                Long lValueOf2 = map.get(shopConditionOperatingV5);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShopConditionOperatingV5RealmProxy.nn(m, shopConditionOperatingV5, map));
                }
                osList.k(lValueOf2.longValue());
            }
        }
        CameramanConditionV2 cameraman = shopConditionV5.getCameraman();
        if (cameraman != null) {
            Long lValueOf3 = map.get(cameraman);
            if (lValueOf3 == null) {
                lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.kn(m, cameraman, map));
            }
            Table.nativeSetLink(nativePtr, aVar.n, jNativeFindFirstInt, lValueOf3.longValue(), false);
        }
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void rn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(ShopConditionV5.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ShopConditionV5.class);
        long j = aVar.e;
        while (it.hasNext()) {
            ShopConditionV5 shopConditionV5 = (ShopConditionV5) it.next();
            if (!map.containsKey(shopConditionV5)) {
                if ((shopConditionV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(shopConditionV5)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) shopConditionV5;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(shopConditionV5, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                Long lValueOf = Long.valueOf(shopConditionV5.getId());
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, shopConditionV5.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(shopConditionV5.getId()));
                } else {
                    Table.Q(lValueOf);
                }
                map.put(shopConditionV5, Long.valueOf(jNativeFindFirstInt));
                String facilityCode = shopConditionV5.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, facilityCode, false);
                }
                String facilityStatusValue = shopConditionV5.getFacilityStatusValue();
                if (facilityStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, facilityStatusValue, false);
                }
                String facilityStatusMessage = shopConditionV5.getFacilityStatusMessage();
                if (facilityStatusMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, facilityStatusMessage, false);
                }
                Integer standbyTime = shopConditionV5.getStandbyTime();
                if (standbyTime != null) {
                    Table.nativeSetLong(nativePtr, aVar.i, jNativeFindFirstInt, standbyTime.longValue(), false);
                }
                String standbyTimeDisplayTypeValue = shopConditionV5.getStandbyTimeDisplayTypeValue();
                if (standbyTimeDisplayTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jNativeFindFirstInt, standbyTimeDisplayTypeValue, false);
                }
                Boolean isSunset = shopConditionV5.getIsSunset();
                if (isSunset != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.k, jNativeFindFirstInt, isSunset.booleanValue(), false);
                }
                String standbyPassStatusValue = shopConditionV5.getStandbyPassStatusValue();
                if (standbyPassStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jNativeFindFirstInt, standbyPassStatusValue, false);
                }
                W<ShopConditionOperatingV5> operatings = shopConditionV5.getOperatings();
                if (operatings != null) {
                    OsList osList = new OsList(tableN1.v(jNativeFindFirstInt), aVar.m);
                    for (ShopConditionOperatingV5 shopConditionOperatingV5 : operatings) {
                        Long lValueOf2 = map.get(shopConditionOperatingV5);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShopConditionOperatingV5RealmProxy.nn(m, shopConditionOperatingV5, map));
                        }
                        osList.k(lValueOf2.longValue());
                    }
                }
                CameramanConditionV2 cameraman = shopConditionV5.getCameraman();
                if (cameraman != null) {
                    Long lValueOf3 = map.get(cameraman);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.kn(m, cameraman, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.n, jNativeFindFirstInt, lValueOf3.longValue(), false);
                }
                j = j2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long sn(M m, ShopConditionV5 shopConditionV5, Map<Z, Long> map) {
        if ((shopConditionV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(shopConditionV5)) {
            io.realm.internal.o oVar = (io.realm.internal.o) shopConditionV5;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(ShopConditionV5.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ShopConditionV5.class);
        long j = aVar.e;
        shopConditionV5.getId();
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, shopConditionV5.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(shopConditionV5.getId()));
        }
        map.put(shopConditionV5, Long.valueOf(jNativeFindFirstInt));
        String facilityCode = shopConditionV5.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, facilityCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
        }
        String facilityStatusValue = shopConditionV5.getFacilityStatusValue();
        if (facilityStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, facilityStatusValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
        }
        String facilityStatusMessage = shopConditionV5.getFacilityStatusMessage();
        if (facilityStatusMessage != null) {
            Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, facilityStatusMessage, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jNativeFindFirstInt, false);
        }
        Integer standbyTime = shopConditionV5.getStandbyTime();
        if (standbyTime != null) {
            Table.nativeSetLong(nativePtr, aVar.i, jNativeFindFirstInt, standbyTime.longValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
        }
        String standbyTimeDisplayTypeValue = shopConditionV5.getStandbyTimeDisplayTypeValue();
        if (standbyTimeDisplayTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.j, jNativeFindFirstInt, standbyTimeDisplayTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.j, jNativeFindFirstInt, false);
        }
        Boolean isSunset = shopConditionV5.getIsSunset();
        if (isSunset != null) {
            Table.nativeSetBoolean(nativePtr, aVar.k, jNativeFindFirstInt, isSunset.booleanValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.k, jNativeFindFirstInt, false);
        }
        String standbyPassStatusValue = shopConditionV5.getStandbyPassStatusValue();
        if (standbyPassStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.l, jNativeFindFirstInt, standbyPassStatusValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.l, jNativeFindFirstInt, false);
        }
        OsList osList = new OsList(tableN1.v(jNativeFindFirstInt), aVar.m);
        W<ShopConditionOperatingV5> operatings = shopConditionV5.getOperatings();
        if (operatings == null || operatings.size() != osList.Y()) {
            osList.K();
            if (operatings != null) {
                for (ShopConditionOperatingV5 shopConditionOperatingV5 : operatings) {
                    Long lValueOf = map.get(shopConditionOperatingV5);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShopConditionOperatingV5RealmProxy.pn(m, shopConditionOperatingV5, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = operatings.size();
            for (int i = 0; i < size; i++) {
                ShopConditionOperatingV5 shopConditionOperatingV6 = operatings.get(i);
                Long lValueOf2 = map.get(shopConditionOperatingV6);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShopConditionOperatingV5RealmProxy.pn(m, shopConditionOperatingV6, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        CameramanConditionV2 cameraman = shopConditionV5.getCameraman();
        if (cameraman == null) {
            Table.nativeNullifyLink(nativePtr, aVar.n, jNativeFindFirstInt);
            return jNativeFindFirstInt;
        }
        Long lValueOf3 = map.get(cameraman);
        if (lValueOf3 == null) {
            lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.mn(m, cameraman, map));
        }
        Table.nativeSetLink(nativePtr, aVar.n, jNativeFindFirstInt, lValueOf3.longValue(), false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void tn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table table;
        long j;
        long j2;
        Table tableN1 = m.n1(ShopConditionV5.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ShopConditionV5.class);
        long j3 = aVar.e;
        while (it.hasNext()) {
            ShopConditionV5 shopConditionV5 = (ShopConditionV5) it.next();
            if (!map.containsKey(shopConditionV5)) {
                if ((shopConditionV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(shopConditionV5)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) shopConditionV5;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(shopConditionV5, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                shopConditionV5.getId();
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j3, shopConditionV5.getId());
                long j4 = j3;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j4, Long.valueOf(shopConditionV5.getId()));
                }
                map.put(shopConditionV5, Long.valueOf(jNativeFindFirstInt));
                String facilityCode = shopConditionV5.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, facilityCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
                }
                String facilityStatusValue = shopConditionV5.getFacilityStatusValue();
                if (facilityStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, facilityStatusValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
                }
                String facilityStatusMessage = shopConditionV5.getFacilityStatusMessage();
                if (facilityStatusMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, facilityStatusMessage, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jNativeFindFirstInt, false);
                }
                Integer standbyTime = shopConditionV5.getStandbyTime();
                if (standbyTime != null) {
                    Table.nativeSetLong(nativePtr, aVar.i, jNativeFindFirstInt, standbyTime.longValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
                }
                String standbyTimeDisplayTypeValue = shopConditionV5.getStandbyTimeDisplayTypeValue();
                if (standbyTimeDisplayTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jNativeFindFirstInt, standbyTimeDisplayTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, jNativeFindFirstInt, false);
                }
                Boolean isSunset = shopConditionV5.getIsSunset();
                if (isSunset != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.k, jNativeFindFirstInt, isSunset.booleanValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.k, jNativeFindFirstInt, false);
                }
                String standbyPassStatusValue = shopConditionV5.getStandbyPassStatusValue();
                if (standbyPassStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jNativeFindFirstInt, standbyPassStatusValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.l, jNativeFindFirstInt, false);
                }
                OsList osList = new OsList(tableN1.v(jNativeFindFirstInt), aVar.m);
                W<ShopConditionOperatingV5> operatings = shopConditionV5.getOperatings();
                if (operatings == null || operatings.size() != osList.Y()) {
                    table = tableN1;
                    j = nativePtr;
                    j2 = jNativeFindFirstInt;
                    osList.K();
                    if (operatings != null) {
                        for (ShopConditionOperatingV5 shopConditionOperatingV5 : operatings) {
                            Long lValueOf = map.get(shopConditionOperatingV5);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShopConditionOperatingV5RealmProxy.pn(m, shopConditionOperatingV5, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = operatings.size();
                    int i = 0;
                    while (i < size) {
                        ShopConditionOperatingV5 shopConditionOperatingV6 = operatings.get(i);
                        Long lValueOf2 = map.get(shopConditionOperatingV6);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShopConditionOperatingV5RealmProxy.pn(m, shopConditionOperatingV6, map));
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
                CameramanConditionV2 cameraman = shopConditionV5.getCameraman();
                if (cameraman != null) {
                    Long lValueOf3 = map.get(cameraman);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.mn(m, cameraman, map));
                    }
                    long j9 = aVar.n;
                    long jLongValue = lValueOf3.longValue();
                    nativePtr = j;
                    Table.nativeSetLink(nativePtr, j9, j2, jLongValue, false);
                } else {
                    nativePtr = j;
                    Table.nativeNullifyLink(nativePtr, aVar.n, j2);
                }
                j3 = j4;
                tableN1 = table;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy un(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(ShopConditionV5.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy jp_tokyodisneyresort_portalapp_domain_data_shopconditionv5realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_shopconditionv5realmproxy;
    }

    static ShopConditionV5 vn(M m, a aVar, ShopConditionV5 shopConditionV5, ShopConditionV5 shopConditionV6, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(ShopConditionV5.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(shopConditionV6.getId()));
        osObjectBuilder.n1(aVar.f, shopConditionV6.getFacilityCode());
        osObjectBuilder.n1(aVar.g, shopConditionV6.getFacilityStatusValue());
        osObjectBuilder.n1(aVar.h, shopConditionV6.getFacilityStatusMessage());
        osObjectBuilder.h1(aVar.i, shopConditionV6.getStandbyTime());
        osObjectBuilder.n1(aVar.j, shopConditionV6.getStandbyTimeDisplayTypeValue());
        osObjectBuilder.b1(aVar.k, shopConditionV6.getIsSunset());
        osObjectBuilder.n1(aVar.l, shopConditionV6.getStandbyPassStatusValue());
        W<ShopConditionOperatingV5> operatings = shopConditionV6.getOperatings();
        if (operatings != null) {
            W w = new W();
            for (int i = 0; i < operatings.size(); i++) {
                ShopConditionOperatingV5 shopConditionOperatingV5 = operatings.get(i);
                ShopConditionOperatingV5 shopConditionOperatingV6 = (ShopConditionOperatingV5) map.get(shopConditionOperatingV5);
                if (shopConditionOperatingV6 != null) {
                    w.add(shopConditionOperatingV6);
                } else {
                    w.add(jp_tokyodisneyresort_portalapp_domain_data_ShopConditionOperatingV5RealmProxy.in(m, (jp_tokyodisneyresort_portalapp_domain_data_ShopConditionOperatingV5RealmProxy.a) m.Y().h(ShopConditionOperatingV5.class), shopConditionOperatingV5, true, map, set));
                }
            }
            osObjectBuilder.m1(aVar.m, w);
        } else {
            osObjectBuilder.m1(aVar.m, new W());
        }
        CameramanConditionV2 cameraman = shopConditionV6.getCameraman();
        if (cameraman == null) {
            osObjectBuilder.k1(aVar.n);
        } else {
            CameramanConditionV2 cameramanConditionV2 = (CameramanConditionV2) map.get(cameraman);
            if (cameramanConditionV2 != null) {
                osObjectBuilder.l1(aVar.n, cameramanConditionV2);
            } else {
                osObjectBuilder.l1(aVar.n, jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.fn(m, (jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy.a) m.Y().h(CameramanConditionV2.class), cameraman, true, map, set));
            }
        }
        osObjectBuilder.p1();
        return shopConditionV5;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShopConditionV5, io.realm.R3
    /* JADX INFO: renamed from: E3 */
    public String getStandbyPassStatusValue() {
        this.l.e().i();
        return this.l.f().O(this.k.l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShopConditionV5, io.realm.R3
    /* JADX INFO: renamed from: F2 */
    public CameramanConditionV2 getCameraman() {
        this.l.e().i();
        if (this.l.f().N(this.k.n)) {
            return null;
        }
        return (CameramanConditionV2) this.l.e().Q(CameramanConditionV2.class, this.l.f().q(this.k.n), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShopConditionV5, io.realm.R3
    public void G2(Integer num) {
        if (!this.l.g()) {
            this.l.e().i();
            if (num == null) {
                this.l.f().n(this.k.i);
                return;
            } else {
                this.l.f().j(this.k.i, num.intValue());
                return;
            }
        }
        if (this.l.c()) {
            io.realm.internal.q qVarF = this.l.f();
            if (num == null) {
                qVarF.b().N(this.k.i, qVarF.T(), true);
            } else {
                qVarF.b().M(this.k.i, qVarF.T(), num.intValue(), true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShopConditionV5, io.realm.R3
    public void H2(CameramanConditionV2 cameramanConditionV2) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.l.e();
        if (!this.l.g()) {
            this.l.e().i();
            if (cameramanConditionV2 == 0) {
                this.l.f().J(this.k.n);
                return;
            } else {
                this.l.b(cameramanConditionV2);
                this.l.f().i(this.k.n, ((io.realm.internal.o) cameramanConditionV2).wd().f().T());
                return;
            }
        }
        if (this.l.c()) {
            if (this.l.d().contains("cameraman")) {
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
            io.realm.internal.q qVarF = this.l.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.k.n);
            } else {
                this.l.b(abstractC1490c0);
                qVarF.b().L(this.k.n, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.l != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.k = (a) dVar.c();
        J<ShopConditionV5> j = new J<>(this);
        this.l = j;
        j.m(dVar.e());
        this.l.n(dVar.f());
        this.l.j(dVar.b());
        this.l.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShopConditionV5, io.realm.R3
    /* JADX INFO: renamed from: L2 */
    public Integer getStandbyTime() {
        this.l.e().i();
        if (this.l.f().k(this.k.i)) {
            return null;
        }
        return Integer.valueOf((int) this.l.f().E(this.k.i));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShopConditionV5, io.realm.R3
    public void N1(String str) {
        if (!this.l.g()) {
            this.l.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'standbyTimeDisplayTypeValue' to null.");
            }
            this.l.f().a(this.k.j, str);
            return;
        }
        if (this.l.c()) {
            io.realm.internal.q qVarF = this.l.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'standbyTimeDisplayTypeValue' to null.");
            }
            qVarF.b().O(this.k.j, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShopConditionV5, io.realm.R3
    public void Q3(String str) {
        if (!this.l.g()) {
            this.l.e().i();
            if (str == null) {
                this.l.f().n(this.k.l);
                return;
            } else {
                this.l.f().a(this.k.l, str);
                return;
            }
        }
        if (this.l.c()) {
            io.realm.internal.q qVarF = this.l.f();
            if (str == null) {
                qVarF.b().N(this.k.l, qVarF.T(), true);
            } else {
                qVarF.b().O(this.k.l, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShopConditionV5, io.realm.R3
    /* JADX INFO: renamed from: Z0 */
    public String getFacilityStatusMessage() {
        this.l.e().i();
        return this.l.f().O(this.k.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShopConditionV5, io.realm.R3
    /* JADX INFO: renamed from: Z1 */
    public String getStandbyTimeDisplayTypeValue() {
        this.l.e().i();
        return this.l.f().O(this.k.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShopConditionV5, io.realm.R3
    /* JADX INFO: renamed from: a */
    public long getId() {
        this.l.e().i();
        return this.l.f().E(this.k.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShopConditionV5, io.realm.R3
    /* JADX INFO: renamed from: a1 */
    public String getFacilityStatusValue() {
        this.l.e().i();
        return this.l.f().O(this.k.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShopConditionV5, io.realm.R3
    /* JADX INFO: renamed from: c0 */
    public Boolean getIsSunset() {
        this.l.e().i();
        if (this.l.f().k(this.k.k)) {
            return null;
        }
        return Boolean.valueOf(this.l.f().D(this.k.k));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShopConditionV5, io.realm.R3
    public void d(long j) {
        if (this.l.g()) {
            return;
        }
        this.l.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShopConditionV5, io.realm.R3
    /* JADX INFO: renamed from: f */
    public String getFacilityCode() {
        this.l.e().i();
        return this.l.f().O(this.k.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShopConditionV5, io.realm.R3
    public void f6(Boolean bool) {
        if (!this.l.g()) {
            this.l.e().i();
            if (bool == null) {
                this.l.f().n(this.k.k);
                return;
            } else {
                this.l.f().x(this.k.k, bool.booleanValue());
                return;
            }
        }
        if (this.l.c()) {
            io.realm.internal.q qVarF = this.l.f();
            if (bool == null) {
                qVarF.b().N(this.k.k, qVarF.T(), true);
            } else {
                qVarF.b().I(this.k.k, qVarF.T(), bool.booleanValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShopConditionV5, io.realm.R3
    public void g(String str) {
        if (!this.l.g()) {
            this.l.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            this.l.f().a(this.k.f, str);
            return;
        }
        if (this.l.c()) {
            io.realm.internal.q qVarF = this.l.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            qVarF.b().O(this.k.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShopConditionV5, io.realm.R3
    public void j1(String str) {
        if (!this.l.g()) {
            this.l.e().i();
            if (str == null) {
                this.l.f().n(this.k.g);
                return;
            } else {
                this.l.f().a(this.k.g, str);
                return;
            }
        }
        if (this.l.c()) {
            io.realm.internal.q qVarF = this.l.f();
            if (str == null) {
                qVarF.b().N(this.k.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.k.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShopConditionV5, io.realm.R3
    /* JADX INFO: renamed from: k1 */
    public W<ShopConditionOperatingV5> getOperatings() {
        this.l.e().i();
        W<ShopConditionOperatingV5> w = this.m;
        if (w != null) {
            return w;
        }
        W<ShopConditionOperatingV5> w2 = new W<>(ShopConditionOperatingV5.class, this.l.f().G(this.k.m), this.l.e());
        this.m = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShopConditionV5, io.realm.R3
    public void m1(W<ShopConditionOperatingV5> w) {
        int i = 0;
        if (this.l.g()) {
            if (!this.l.c() || this.l.d().contains("operatings")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.l.e();
                W<ShopConditionOperatingV5> w2 = new W<>();
                for (ShopConditionOperatingV5 shopConditionOperatingV5 : w) {
                    if (shopConditionOperatingV5 == null || AbstractC1490c0.Wm(shopConditionOperatingV5)) {
                        w2.add(shopConditionOperatingV5);
                    } else {
                        w2.add((ShopConditionOperatingV5) m.Z0(shopConditionOperatingV5, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.l.e().i();
        OsList osListG = this.l.f().G(this.k.m);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (ShopConditionOperatingV5) w.get(i);
                this.l.b(z);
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
            Z z2 = (ShopConditionOperatingV5) w.get(i);
            this.l.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShopConditionV5, io.realm.R3
    public void n1(String str) {
        if (!this.l.g()) {
            this.l.e().i();
            if (str == null) {
                this.l.f().n(this.k.h);
                return;
            } else {
                this.l.f().a(this.k.h, str);
                return;
            }
        }
        if (this.l.c()) {
            io.realm.internal.q qVarF = this.l.f();
            if (str == null) {
                qVarF.b().N(this.k.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.k.h, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.l;
    }
}
