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
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantOperatingV5;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy extends RestaurantConditionV5 implements io.realm.internal.o, C3 {
    private static final OsObjectSchemaInfo n = on();
    private a k;
    private J<RestaurantConditionV5> l;
    private W<RestaurantOperatingV5> m;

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
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("RestaurantConditionV5");
            this.e = a("id", "id", osObjectSchemaInfoB);
            this.f = a("facilityCode", "facilityCode", osObjectSchemaInfoB);
            this.g = a("facilityStatusValue", "facilityStatusValue", osObjectSchemaInfoB);
            this.h = a("facilityStatusMessage", "facilityStatusMessage", osObjectSchemaInfoB);
            this.i = a("standbyTimeMin", "standbyTimeMin", osObjectSchemaInfoB);
            this.j = a("standbyTimeMax", "standbyTimeMax", osObjectSchemaInfoB);
            this.k = a("standbyTimeDisplayTypeValue", "standbyTimeDisplayTypeValue", osObjectSchemaInfoB);
            this.l = a("flavor", "flavor", osObjectSchemaInfoB);
            this.m = a("standbyPassStatusValue", "standbyPassStatusValue", osObjectSchemaInfoB);
            this.n = a("operatings", "operatings", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy() {
        this.l.k();
    }

    public static RestaurantConditionV5 kn(M m, a aVar, RestaurantConditionV5 restaurantConditionV5, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(restaurantConditionV5);
        if (z3 != null) {
            return (RestaurantConditionV5) z3;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(RestaurantConditionV5.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(restaurantConditionV5.getId()));
        osObjectBuilder.n1(aVar.f, restaurantConditionV5.getFacilityCode());
        osObjectBuilder.n1(aVar.g, restaurantConditionV5.getFacilityStatusValue());
        osObjectBuilder.n1(aVar.h, restaurantConditionV5.getFacilityStatusMessage());
        osObjectBuilder.h1(aVar.i, restaurantConditionV5.getStandbyTimeMin());
        osObjectBuilder.h1(aVar.j, restaurantConditionV5.getStandbyTimeMax());
        osObjectBuilder.n1(aVar.k, restaurantConditionV5.getStandbyTimeDisplayTypeValue());
        osObjectBuilder.n1(aVar.l, restaurantConditionV5.getFlavor());
        osObjectBuilder.n1(aVar.m, restaurantConditionV5.getStandbyPassStatusValue());
        jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy jp_tokyodisneyresort_portalapp_domain_data_restaurantconditionv5realmproxyUn = un(m, osObjectBuilder.o1());
        map.put(restaurantConditionV5, jp_tokyodisneyresort_portalapp_domain_data_restaurantconditionv5realmproxyUn);
        W<RestaurantOperatingV5> operatings = restaurantConditionV5.getOperatings();
        if (operatings != null) {
            W<RestaurantOperatingV5> operatings2 = jp_tokyodisneyresort_portalapp_domain_data_restaurantconditionv5realmproxyUn.getOperatings();
            operatings2.clear();
            int i = 0;
            while (i < operatings.size()) {
                RestaurantOperatingV5 restaurantOperatingV5 = operatings.get(i);
                RestaurantOperatingV5 restaurantOperatingV6 = (RestaurantOperatingV5) map.get(restaurantOperatingV5);
                if (restaurantOperatingV6 != null) {
                    operatings2.add(restaurantOperatingV6);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    operatings2.add(jp_tokyodisneyresort_portalapp_domain_data_RestaurantOperatingV5RealmProxy.in(m2, (jp_tokyodisneyresort_portalapp_domain_data_RestaurantOperatingV5RealmProxy.a) m.Y().h(RestaurantOperatingV5.class), restaurantOperatingV5, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_data_restaurantconditionv5realmproxyUn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RestaurantConditionV5 ln(M m, a aVar, RestaurantConditionV5 restaurantConditionV5, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((restaurantConditionV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restaurantConditionV5)) {
            io.realm.internal.o oVar = (io.realm.internal.o) restaurantConditionV5;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return restaurantConditionV5;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(restaurantConditionV5);
        if (oVar2 != null) {
            return (RestaurantConditionV5) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy jp_tokyodisneyresort_portalapp_domain_data_restaurantconditionv5realmproxy = null;
        if (z) {
            Table tableN1 = m.n1(RestaurantConditionV5.class);
            long jG = tableN1.g(aVar.e, restaurantConditionV5.getId());
            if (jG == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jG), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_restaurantconditionv5realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy();
                    map.put(restaurantConditionV5, jp_tokyodisneyresort_portalapp_domain_data_restaurantconditionv5realmproxy);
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
        return z2 ? vn(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_restaurantconditionv5realmproxy, restaurantConditionV5, map, set) : kn(m, aVar, restaurantConditionV5, z, map, set);
    }

    public static a mn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RestaurantConditionV5 nn(RestaurantConditionV5 restaurantConditionV5, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        RestaurantConditionV5 restaurantConditionV6;
        if (i > i2 || restaurantConditionV5 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(restaurantConditionV5);
        if (aVar == null) {
            restaurantConditionV6 = new RestaurantConditionV5();
            map.put(restaurantConditionV5, new io.realm.internal.o.a<>(i, restaurantConditionV6));
        } else {
            if (i >= aVar.a) {
                return (RestaurantConditionV5) aVar.b;
            }
            RestaurantConditionV5 restaurantConditionV7 = (RestaurantConditionV5) aVar.b;
            aVar.a = i;
            restaurantConditionV6 = restaurantConditionV7;
        }
        restaurantConditionV6.d(restaurantConditionV5.getId());
        restaurantConditionV6.g(restaurantConditionV5.getFacilityCode());
        restaurantConditionV6.j1(restaurantConditionV5.getFacilityStatusValue());
        restaurantConditionV6.n1(restaurantConditionV5.getFacilityStatusMessage());
        restaurantConditionV6.jj(restaurantConditionV5.getStandbyTimeMin());
        restaurantConditionV6.Bk(restaurantConditionV5.getStandbyTimeMax());
        restaurantConditionV6.N1(restaurantConditionV5.getStandbyTimeDisplayTypeValue());
        restaurantConditionV6.Aj(restaurantConditionV5.getFlavor());
        restaurantConditionV6.Q3(restaurantConditionV5.getStandbyPassStatusValue());
        if (i == i2) {
            restaurantConditionV6.m1(null);
            return restaurantConditionV6;
        }
        W<RestaurantOperatingV5> operatings = restaurantConditionV5.getOperatings();
        W<RestaurantOperatingV5> w = new W<>();
        restaurantConditionV6.m1(w);
        int i3 = i + 1;
        int size = operatings.size();
        for (int i4 = 0; i4 < size; i4++) {
            w.add(jp_tokyodisneyresort_portalapp_domain_data_RestaurantOperatingV5RealmProxy.kn(operatings.get(i4), i3, i2, map));
        }
        return restaurantConditionV6;
    }

    private static OsObjectSchemaInfo on() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "RestaurantConditionV5", false, 10, 0);
        RealmFieldType realmFieldType = RealmFieldType.INTEGER;
        bVar.b("", "id", realmFieldType, true, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.STRING;
        bVar.b("", "facilityCode", realmFieldType2, false, false, true);
        bVar.b("", "facilityStatusValue", realmFieldType2, false, false, false);
        bVar.b("", "facilityStatusMessage", realmFieldType2, false, false, false);
        bVar.b("", "standbyTimeMin", realmFieldType, false, false, false);
        bVar.b("", "standbyTimeMax", realmFieldType, false, false, false);
        bVar.b("", "standbyTimeDisplayTypeValue", realmFieldType2, false, false, true);
        bVar.b("", "flavor", realmFieldType2, false, false, false);
        bVar.b("", "standbyPassStatusValue", realmFieldType2, false, false, false);
        bVar.a("", "operatings", RealmFieldType.LIST, "RestaurantOperatingV5");
        return bVar.d();
    }

    public static OsObjectSchemaInfo pn() {
        return n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long qn(M m, RestaurantConditionV5 restaurantConditionV5, Map<Z, Long> map) {
        if ((restaurantConditionV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restaurantConditionV5)) {
            io.realm.internal.o oVar = (io.realm.internal.o) restaurantConditionV5;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(RestaurantConditionV5.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RestaurantConditionV5.class);
        long j = aVar.e;
        Long lValueOf = Long.valueOf(restaurantConditionV5.getId());
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, restaurantConditionV5.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(restaurantConditionV5.getId()));
        } else {
            Table.Q(lValueOf);
        }
        map.put(restaurantConditionV5, Long.valueOf(jNativeFindFirstInt));
        String facilityCode = restaurantConditionV5.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, facilityCode, false);
        }
        String facilityStatusValue = restaurantConditionV5.getFacilityStatusValue();
        if (facilityStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, facilityStatusValue, false);
        }
        String facilityStatusMessage = restaurantConditionV5.getFacilityStatusMessage();
        if (facilityStatusMessage != null) {
            Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, facilityStatusMessage, false);
        }
        Integer standbyTimeMin = restaurantConditionV5.getStandbyTimeMin();
        if (standbyTimeMin != null) {
            Table.nativeSetLong(nativePtr, aVar.i, jNativeFindFirstInt, standbyTimeMin.longValue(), false);
        }
        Integer standbyTimeMax = restaurantConditionV5.getStandbyTimeMax();
        if (standbyTimeMax != null) {
            Table.nativeSetLong(nativePtr, aVar.j, jNativeFindFirstInt, standbyTimeMax.longValue(), false);
        }
        String standbyTimeDisplayTypeValue = restaurantConditionV5.getStandbyTimeDisplayTypeValue();
        if (standbyTimeDisplayTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.k, jNativeFindFirstInt, standbyTimeDisplayTypeValue, false);
        }
        String flavor = restaurantConditionV5.getFlavor();
        if (flavor != null) {
            Table.nativeSetString(nativePtr, aVar.l, jNativeFindFirstInt, flavor, false);
        }
        String standbyPassStatusValue = restaurantConditionV5.getStandbyPassStatusValue();
        if (standbyPassStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.m, jNativeFindFirstInt, standbyPassStatusValue, false);
        }
        W<RestaurantOperatingV5> operatings = restaurantConditionV5.getOperatings();
        if (operatings != null) {
            OsList osList = new OsList(tableN1.v(jNativeFindFirstInt), aVar.n);
            for (RestaurantOperatingV5 restaurantOperatingV5 : operatings) {
                Long lValueOf2 = map.get(restaurantOperatingV5);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantOperatingV5RealmProxy.nn(m, restaurantOperatingV5, map));
                }
                osList.k(lValueOf2.longValue());
            }
        }
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void rn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(RestaurantConditionV5.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RestaurantConditionV5.class);
        long j = aVar.e;
        while (it.hasNext()) {
            RestaurantConditionV5 restaurantConditionV5 = (RestaurantConditionV5) it.next();
            if (!map.containsKey(restaurantConditionV5)) {
                if ((restaurantConditionV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restaurantConditionV5)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) restaurantConditionV5;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(restaurantConditionV5, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                Long lValueOf = Long.valueOf(restaurantConditionV5.getId());
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, restaurantConditionV5.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(restaurantConditionV5.getId()));
                } else {
                    Table.Q(lValueOf);
                }
                map.put(restaurantConditionV5, Long.valueOf(jNativeFindFirstInt));
                String facilityCode = restaurantConditionV5.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, facilityCode, false);
                }
                String facilityStatusValue = restaurantConditionV5.getFacilityStatusValue();
                if (facilityStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, facilityStatusValue, false);
                }
                String facilityStatusMessage = restaurantConditionV5.getFacilityStatusMessage();
                if (facilityStatusMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, facilityStatusMessage, false);
                }
                Integer standbyTimeMin = restaurantConditionV5.getStandbyTimeMin();
                if (standbyTimeMin != null) {
                    Table.nativeSetLong(nativePtr, aVar.i, jNativeFindFirstInt, standbyTimeMin.longValue(), false);
                }
                Integer standbyTimeMax = restaurantConditionV5.getStandbyTimeMax();
                if (standbyTimeMax != null) {
                    Table.nativeSetLong(nativePtr, aVar.j, jNativeFindFirstInt, standbyTimeMax.longValue(), false);
                }
                String standbyTimeDisplayTypeValue = restaurantConditionV5.getStandbyTimeDisplayTypeValue();
                if (standbyTimeDisplayTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.k, jNativeFindFirstInt, standbyTimeDisplayTypeValue, false);
                }
                String flavor = restaurantConditionV5.getFlavor();
                if (flavor != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jNativeFindFirstInt, flavor, false);
                }
                String standbyPassStatusValue = restaurantConditionV5.getStandbyPassStatusValue();
                if (standbyPassStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.m, jNativeFindFirstInt, standbyPassStatusValue, false);
                }
                W<RestaurantOperatingV5> operatings = restaurantConditionV5.getOperatings();
                if (operatings != null) {
                    OsList osList = new OsList(tableN1.v(jNativeFindFirstInt), aVar.n);
                    for (RestaurantOperatingV5 restaurantOperatingV5 : operatings) {
                        Long lValueOf2 = map.get(restaurantOperatingV5);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantOperatingV5RealmProxy.nn(m, restaurantOperatingV5, map));
                        }
                        osList.k(lValueOf2.longValue());
                    }
                }
                j = j2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long sn(M m, RestaurantConditionV5 restaurantConditionV5, Map<Z, Long> map) {
        if ((restaurantConditionV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restaurantConditionV5)) {
            io.realm.internal.o oVar = (io.realm.internal.o) restaurantConditionV5;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(RestaurantConditionV5.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RestaurantConditionV5.class);
        long j = aVar.e;
        restaurantConditionV5.getId();
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, restaurantConditionV5.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(restaurantConditionV5.getId()));
        }
        map.put(restaurantConditionV5, Long.valueOf(jNativeFindFirstInt));
        String facilityCode = restaurantConditionV5.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, facilityCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
        }
        String facilityStatusValue = restaurantConditionV5.getFacilityStatusValue();
        if (facilityStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, facilityStatusValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
        }
        String facilityStatusMessage = restaurantConditionV5.getFacilityStatusMessage();
        if (facilityStatusMessage != null) {
            Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, facilityStatusMessage, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jNativeFindFirstInt, false);
        }
        Integer standbyTimeMin = restaurantConditionV5.getStandbyTimeMin();
        if (standbyTimeMin != null) {
            Table.nativeSetLong(nativePtr, aVar.i, jNativeFindFirstInt, standbyTimeMin.longValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
        }
        Integer standbyTimeMax = restaurantConditionV5.getStandbyTimeMax();
        if (standbyTimeMax != null) {
            Table.nativeSetLong(nativePtr, aVar.j, jNativeFindFirstInt, standbyTimeMax.longValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.j, jNativeFindFirstInt, false);
        }
        String standbyTimeDisplayTypeValue = restaurantConditionV5.getStandbyTimeDisplayTypeValue();
        if (standbyTimeDisplayTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.k, jNativeFindFirstInt, standbyTimeDisplayTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.k, jNativeFindFirstInt, false);
        }
        String flavor = restaurantConditionV5.getFlavor();
        if (flavor != null) {
            Table.nativeSetString(nativePtr, aVar.l, jNativeFindFirstInt, flavor, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.l, jNativeFindFirstInt, false);
        }
        String standbyPassStatusValue = restaurantConditionV5.getStandbyPassStatusValue();
        if (standbyPassStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.m, jNativeFindFirstInt, standbyPassStatusValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.m, jNativeFindFirstInt, false);
        }
        OsList osList = new OsList(tableN1.v(jNativeFindFirstInt), aVar.n);
        W<RestaurantOperatingV5> operatings = restaurantConditionV5.getOperatings();
        if (operatings == null || operatings.size() != osList.Y()) {
            osList.K();
            if (operatings != null) {
                for (RestaurantOperatingV5 restaurantOperatingV5 : operatings) {
                    Long lValueOf = map.get(restaurantOperatingV5);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantOperatingV5RealmProxy.pn(m, restaurantOperatingV5, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = operatings.size();
            for (int i = 0; i < size; i++) {
                RestaurantOperatingV5 restaurantOperatingV6 = operatings.get(i);
                Long lValueOf2 = map.get(restaurantOperatingV6);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantOperatingV5RealmProxy.pn(m, restaurantOperatingV6, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void tn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(RestaurantConditionV5.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RestaurantConditionV5.class);
        long j = aVar.e;
        while (it.hasNext()) {
            RestaurantConditionV5 restaurantConditionV5 = (RestaurantConditionV5) it.next();
            if (!map.containsKey(restaurantConditionV5)) {
                if ((restaurantConditionV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restaurantConditionV5)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) restaurantConditionV5;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(restaurantConditionV5, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                restaurantConditionV5.getId();
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, restaurantConditionV5.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(restaurantConditionV5.getId()));
                }
                map.put(restaurantConditionV5, Long.valueOf(jNativeFindFirstInt));
                String facilityCode = restaurantConditionV5.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, facilityCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
                }
                String facilityStatusValue = restaurantConditionV5.getFacilityStatusValue();
                if (facilityStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, facilityStatusValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
                }
                String facilityStatusMessage = restaurantConditionV5.getFacilityStatusMessage();
                if (facilityStatusMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, facilityStatusMessage, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jNativeFindFirstInt, false);
                }
                Integer standbyTimeMin = restaurantConditionV5.getStandbyTimeMin();
                if (standbyTimeMin != null) {
                    Table.nativeSetLong(nativePtr, aVar.i, jNativeFindFirstInt, standbyTimeMin.longValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
                }
                Integer standbyTimeMax = restaurantConditionV5.getStandbyTimeMax();
                if (standbyTimeMax != null) {
                    Table.nativeSetLong(nativePtr, aVar.j, jNativeFindFirstInt, standbyTimeMax.longValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, jNativeFindFirstInt, false);
                }
                String standbyTimeDisplayTypeValue = restaurantConditionV5.getStandbyTimeDisplayTypeValue();
                if (standbyTimeDisplayTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.k, jNativeFindFirstInt, standbyTimeDisplayTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.k, jNativeFindFirstInt, false);
                }
                String flavor = restaurantConditionV5.getFlavor();
                if (flavor != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jNativeFindFirstInt, flavor, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.l, jNativeFindFirstInt, false);
                }
                String standbyPassStatusValue = restaurantConditionV5.getStandbyPassStatusValue();
                if (standbyPassStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.m, jNativeFindFirstInt, standbyPassStatusValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.m, jNativeFindFirstInt, false);
                }
                OsList osList = new OsList(tableN1.v(jNativeFindFirstInt), aVar.n);
                W<RestaurantOperatingV5> operatings = restaurantConditionV5.getOperatings();
                if (operatings == null || operatings.size() != osList.Y()) {
                    osList.K();
                    if (operatings != null) {
                        for (RestaurantOperatingV5 restaurantOperatingV5 : operatings) {
                            Long lValueOf = map.get(restaurantOperatingV5);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantOperatingV5RealmProxy.pn(m, restaurantOperatingV5, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = operatings.size();
                    for (int i = 0; i < size; i++) {
                        RestaurantOperatingV5 restaurantOperatingV6 = operatings.get(i);
                        Long lValueOf2 = map.get(restaurantOperatingV6);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantOperatingV5RealmProxy.pn(m, restaurantOperatingV6, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                    }
                }
                j = j2;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy un(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(RestaurantConditionV5.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy jp_tokyodisneyresort_portalapp_domain_data_restaurantconditionv5realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_restaurantconditionv5realmproxy;
    }

    static RestaurantConditionV5 vn(M m, a aVar, RestaurantConditionV5 restaurantConditionV5, RestaurantConditionV5 restaurantConditionV6, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(RestaurantConditionV5.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(restaurantConditionV6.getId()));
        osObjectBuilder.n1(aVar.f, restaurantConditionV6.getFacilityCode());
        osObjectBuilder.n1(aVar.g, restaurantConditionV6.getFacilityStatusValue());
        osObjectBuilder.n1(aVar.h, restaurantConditionV6.getFacilityStatusMessage());
        osObjectBuilder.h1(aVar.i, restaurantConditionV6.getStandbyTimeMin());
        osObjectBuilder.h1(aVar.j, restaurantConditionV6.getStandbyTimeMax());
        osObjectBuilder.n1(aVar.k, restaurantConditionV6.getStandbyTimeDisplayTypeValue());
        osObjectBuilder.n1(aVar.l, restaurantConditionV6.getFlavor());
        osObjectBuilder.n1(aVar.m, restaurantConditionV6.getStandbyPassStatusValue());
        W<RestaurantOperatingV5> operatings = restaurantConditionV6.getOperatings();
        if (operatings != null) {
            W w = new W();
            int i = 0;
            while (i < operatings.size()) {
                RestaurantOperatingV5 restaurantOperatingV5 = operatings.get(i);
                RestaurantOperatingV5 restaurantOperatingV6 = (RestaurantOperatingV5) map.get(restaurantOperatingV5);
                if (restaurantOperatingV6 != null) {
                    w.add(restaurantOperatingV6);
                    m2 = m;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    map2 = map;
                    set2 = set;
                    w.add(jp_tokyodisneyresort_portalapp_domain_data_RestaurantOperatingV5RealmProxy.in(m2, (jp_tokyodisneyresort_portalapp_domain_data_RestaurantOperatingV5RealmProxy.a) m.Y().h(RestaurantOperatingV5.class), restaurantOperatingV5, true, map2, set2));
                }
                i++;
                m = m2;
                map = map2;
                set = set2;
            }
            osObjectBuilder.m1(aVar.n, w);
        } else {
            osObjectBuilder.m1(aVar.n, new W());
        }
        osObjectBuilder.p1();
        return restaurantConditionV5;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantConditionV5, io.realm.C3
    public void Aj(String str) {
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantConditionV5, io.realm.C3
    public void Bk(Integer num) {
        if (!this.l.g()) {
            this.l.e().i();
            if (num == null) {
                this.l.f().n(this.k.j);
                return;
            } else {
                this.l.f().j(this.k.j, num.intValue());
                return;
            }
        }
        if (this.l.c()) {
            io.realm.internal.q qVarF = this.l.f();
            if (num == null) {
                qVarF.b().N(this.k.j, qVarF.T(), true);
            } else {
                qVarF.b().M(this.k.j, qVarF.T(), num.intValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantConditionV5, io.realm.C3
    /* JADX INFO: renamed from: E3 */
    public String getStandbyPassStatusValue() {
        this.l.e().i();
        return this.l.f().O(this.k.m);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantConditionV5, io.realm.C3
    /* JADX INFO: renamed from: Jc */
    public Integer getStandbyTimeMax() {
        this.l.e().i();
        if (this.l.f().k(this.k.j)) {
            return null;
        }
        return Integer.valueOf((int) this.l.f().E(this.k.j));
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.l != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.k = (a) dVar.c();
        J<RestaurantConditionV5> j = new J<>(this);
        this.l = j;
        j.m(dVar.e());
        this.l.n(dVar.f());
        this.l.j(dVar.b());
        this.l.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantConditionV5, io.realm.C3
    public void N1(String str) {
        if (!this.l.g()) {
            this.l.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'standbyTimeDisplayTypeValue' to null.");
            }
            this.l.f().a(this.k.k, str);
            return;
        }
        if (this.l.c()) {
            io.realm.internal.q qVarF = this.l.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'standbyTimeDisplayTypeValue' to null.");
            }
            qVarF.b().O(this.k.k, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantConditionV5, io.realm.C3
    public void Q3(String str) {
        if (!this.l.g()) {
            this.l.e().i();
            if (str == null) {
                this.l.f().n(this.k.m);
                return;
            } else {
                this.l.f().a(this.k.m, str);
                return;
            }
        }
        if (this.l.c()) {
            io.realm.internal.q qVarF = this.l.f();
            if (str == null) {
                qVarF.b().N(this.k.m, qVarF.T(), true);
            } else {
                qVarF.b().O(this.k.m, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantConditionV5, io.realm.C3
    /* JADX INFO: renamed from: Y8 */
    public String getFlavor() {
        this.l.e().i();
        return this.l.f().O(this.k.l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantConditionV5, io.realm.C3
    /* JADX INFO: renamed from: Z0 */
    public String getFacilityStatusMessage() {
        this.l.e().i();
        return this.l.f().O(this.k.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantConditionV5, io.realm.C3
    /* JADX INFO: renamed from: Z1 */
    public String getStandbyTimeDisplayTypeValue() {
        this.l.e().i();
        return this.l.f().O(this.k.k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantConditionV5, io.realm.C3
    /* JADX INFO: renamed from: a */
    public long getId() {
        this.l.e().i();
        return this.l.f().E(this.k.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantConditionV5, io.realm.C3
    /* JADX INFO: renamed from: a1 */
    public String getFacilityStatusValue() {
        this.l.e().i();
        return this.l.f().O(this.k.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantConditionV5, io.realm.C3
    public void d(long j) {
        if (this.l.g()) {
            return;
        }
        this.l.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantConditionV5, io.realm.C3
    /* JADX INFO: renamed from: f */
    public String getFacilityCode() {
        this.l.e().i();
        return this.l.f().O(this.k.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantConditionV5, io.realm.C3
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantConditionV5, io.realm.C3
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantConditionV5, io.realm.C3
    public void jj(Integer num) {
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantConditionV5, io.realm.C3
    /* JADX INFO: renamed from: k1 */
    public W<RestaurantOperatingV5> getOperatings() {
        this.l.e().i();
        W<RestaurantOperatingV5> w = this.m;
        if (w != null) {
            return w;
        }
        W<RestaurantOperatingV5> w2 = new W<>(RestaurantOperatingV5.class, this.l.f().G(this.k.n), this.l.e());
        this.m = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantConditionV5, io.realm.C3
    public void m1(W<RestaurantOperatingV5> w) {
        int i = 0;
        if (this.l.g()) {
            if (!this.l.c() || this.l.d().contains("operatings")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.l.e();
                W<RestaurantOperatingV5> w2 = new W<>();
                for (RestaurantOperatingV5 restaurantOperatingV5 : w) {
                    if (restaurantOperatingV5 == null || AbstractC1490c0.Wm(restaurantOperatingV5)) {
                        w2.add(restaurantOperatingV5);
                    } else {
                        w2.add((RestaurantOperatingV5) m.Z0(restaurantOperatingV5, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.l.e().i();
        OsList osListG = this.l.f().G(this.k.n);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RestaurantOperatingV5) w.get(i);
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
            Z z2 = (RestaurantOperatingV5) w.get(i);
            this.l.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantConditionV5, io.realm.C3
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantConditionV5, io.realm.C3
    /* JADX INFO: renamed from: td */
    public Integer getStandbyTimeMin() {
        this.l.e().i();
        if (this.l.f().k(this.k.i)) {
            return null;
        }
        return Integer.valueOf((int) this.l.f().E(this.k.i));
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.l;
    }
}
