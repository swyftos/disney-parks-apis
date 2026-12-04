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
import jp.tokyodisneyresort.portalapp.domain.data.FastPassAvailableFacility;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy extends FastPassStandardV2 implements io.realm.internal.o, InterfaceC1553j2 {
    private static final OsObjectSchemaInfo n = kn();
    private a k;
    private J<FastPassStandardV2> l;
    private W<FastPassStandardEntitlementV2> m;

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
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("FastPassStandardV2");
            this.e = a("startDateTime", "startDateTime", osObjectSchemaInfoB);
            this.f = a("endDateTime", "endDateTime", osObjectSchemaInfoB);
            this.g = a("bookingId", "bookingId", osObjectSchemaInfoB);
            this.h = a("facilityCode", "facilityCode", osObjectSchemaInfoB);
            this.i = a("availableFacility", "availableFacility", osObjectSchemaInfoB);
            this.j = a("caution", "caution", osObjectSchemaInfoB);
            this.k = a("operationalDate", "operationalDate", osObjectSchemaInfoB);
            this.l = a("entitlements", "entitlements", osObjectSchemaInfoB);
            this.m = a("imageUrl", "imageUrl", osObjectSchemaInfoB);
            this.n = a("standardTypeValue", "standardTypeValue", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy() {
        this.l.k();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:19:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:21:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:22:0x00c3  */
    public static FastPassStandardV2 gn(M m, a aVar, FastPassStandardV2 fastPassStandardV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Set<EnumC1610u> set2;
        Map map2;
        W<FastPassStandardEntitlementV2> entitlements;
        W<FastPassStandardEntitlementV2> entitlements2;
        int i;
        FastPassStandardEntitlementV2 fastPassStandardEntitlementV2;
        FastPassStandardEntitlementV2 fastPassStandardEntitlementV3;
        io.realm.internal.o oVar = map.get(fastPassStandardV2);
        if (oVar != null) {
            return (FastPassStandardV2) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(FastPassStandardV2.class), set);
        osObjectBuilder.d1(aVar.e, fastPassStandardV2.getStartDateTime());
        osObjectBuilder.d1(aVar.f, fastPassStandardV2.getEndDateTime());
        osObjectBuilder.n1(aVar.g, fastPassStandardV2.getBookingId());
        osObjectBuilder.n1(aVar.h, fastPassStandardV2.getFacilityCode());
        osObjectBuilder.n1(aVar.j, fastPassStandardV2.getCaution());
        osObjectBuilder.d1(aVar.k, fastPassStandardV2.getOperationalDate());
        osObjectBuilder.n1(aVar.m, fastPassStandardV2.getImageUrl());
        osObjectBuilder.n1(aVar.n, fastPassStandardV2.getStandardTypeValue());
        jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_fastpassstandardv2realmproxyQn = qn(m, osObjectBuilder.o1());
        map.put(fastPassStandardV2, jp_tokyodisneyresort_portalapp_domain_data_fastpassstandardv2realmproxyQn);
        FastPassAvailableFacility availableFacility = fastPassStandardV2.getAvailableFacility();
        if (availableFacility != null) {
            FastPassAvailableFacility fastPassAvailableFacility = (FastPassAvailableFacility) map.get(availableFacility);
            if (fastPassAvailableFacility != null) {
                jp_tokyodisneyresort_portalapp_domain_data_fastpassstandardv2realmproxyQn.b9(fastPassAvailableFacility);
            } else {
                m2 = m;
                z2 = z;
                Map map3 = map;
                set2 = set;
                jp_tokyodisneyresort_portalapp_domain_data_fastpassstandardv2realmproxyQn.b9(jp_tokyodisneyresort_portalapp_domain_data_FastPassAvailableFacilityRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_FastPassAvailableFacilityRealmProxy.a) m.Y().h(FastPassAvailableFacility.class), availableFacility, z2, map3, set2));
                map2 = map3;
            }
            entitlements = fastPassStandardV2.getEntitlements();
            if (entitlements != null) {
                entitlements2 = jp_tokyodisneyresort_portalapp_domain_data_fastpassstandardv2realmproxyQn.getEntitlements();
                entitlements2.clear();
                for (i = 0; i < entitlements.size(); i++) {
                    fastPassStandardEntitlementV2 = entitlements.get(i);
                    fastPassStandardEntitlementV3 = (FastPassStandardEntitlementV2) map2.get(fastPassStandardEntitlementV2);
                    if (fastPassStandardEntitlementV3 != null) {
                        entitlements2.add(fastPassStandardEntitlementV3);
                    } else {
                        entitlements2.add(jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardEntitlementV2RealmProxy.dn(m2, (jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardEntitlementV2RealmProxy.a) m2.Y().h(FastPassStandardEntitlementV2.class), fastPassStandardEntitlementV2, z2, map2, set2));
                    }
                }
            }
            return jp_tokyodisneyresort_portalapp_domain_data_fastpassstandardv2realmproxyQn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_fastpassstandardv2realmproxyQn.b9(null);
        m2 = m;
        z2 = z;
        map2 = map;
        set2 = set;
        entitlements = fastPassStandardV2.getEntitlements();
        if (entitlements != null) {
            entitlements2 = jp_tokyodisneyresort_portalapp_domain_data_fastpassstandardv2realmproxyQn.getEntitlements();
            entitlements2.clear();
            while (i < entitlements.size()) {
                fastPassStandardEntitlementV2 = entitlements.get(i);
                fastPassStandardEntitlementV3 = (FastPassStandardEntitlementV2) map2.get(fastPassStandardEntitlementV2);
                if (fastPassStandardEntitlementV3 != null) {
                    entitlements2.add(fastPassStandardEntitlementV3);
                } else {
                    entitlements2.add(jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardEntitlementV2RealmProxy.dn(m2, (jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardEntitlementV2RealmProxy.a) m2.Y().h(FastPassStandardEntitlementV2.class), fastPassStandardEntitlementV2, z2, map2, set2));
                }
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_data_fastpassstandardv2realmproxyQn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FastPassStandardV2 hn(M m, a aVar, FastPassStandardV2 fastPassStandardV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((fastPassStandardV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassStandardV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) fastPassStandardV2;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return fastPassStandardV2;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(fastPassStandardV2);
        return z2 != null ? (FastPassStandardV2) z2 : gn(m, aVar, fastPassStandardV2, z, map, set);
    }

    public static a in(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FastPassStandardV2 jn(FastPassStandardV2 fastPassStandardV2, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        FastPassStandardV2 fastPassStandardV3;
        if (i > i2 || fastPassStandardV2 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(fastPassStandardV2);
        if (aVar == null) {
            fastPassStandardV3 = new FastPassStandardV2();
            map.put(fastPassStandardV2, new io.realm.internal.o.a<>(i, fastPassStandardV3));
        } else {
            if (i >= aVar.a) {
                return (FastPassStandardV2) aVar.b;
            }
            FastPassStandardV2 fastPassStandardV4 = (FastPassStandardV2) aVar.b;
            aVar.a = i;
            fastPassStandardV3 = fastPassStandardV4;
        }
        fastPassStandardV3.g4(fastPassStandardV2.getStartDateTime());
        fastPassStandardV3.Y2(fastPassStandardV2.getEndDateTime());
        fastPassStandardV3.c3(fastPassStandardV2.getBookingId());
        fastPassStandardV3.g(fastPassStandardV2.getFacilityCode());
        int i3 = i + 1;
        fastPassStandardV3.b9(jp_tokyodisneyresort_portalapp_domain_data_FastPassAvailableFacilityRealmProxy.dn(fastPassStandardV2.getAvailableFacility(), i3, i2, map));
        fastPassStandardV3.G(fastPassStandardV2.getCaution());
        fastPassStandardV3.l4(fastPassStandardV2.getOperationalDate());
        if (i == i2) {
            fastPassStandardV3.R3(null);
        } else {
            W<FastPassStandardEntitlementV2> entitlements = fastPassStandardV2.getEntitlements();
            W<FastPassStandardEntitlementV2> w = new W<>();
            fastPassStandardV3.R3(w);
            int size = entitlements.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardEntitlementV2RealmProxy.fn(entitlements.get(i4), i3, i2, map));
            }
        }
        fastPassStandardV3.K0(fastPassStandardV2.getImageUrl());
        fastPassStandardV3.pe(fastPassStandardV2.getStandardTypeValue());
        return fastPassStandardV3;
    }

    private static OsObjectSchemaInfo kn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "FastPassStandardV2", false, 10, 0);
        RealmFieldType realmFieldType = RealmFieldType.DATE;
        bVar.b("", "startDateTime", realmFieldType, false, false, true);
        bVar.b("", "endDateTime", realmFieldType, false, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.STRING;
        bVar.b("", "bookingId", realmFieldType2, false, false, false);
        bVar.b("", "facilityCode", realmFieldType2, false, false, true);
        bVar.a("", "availableFacility", RealmFieldType.OBJECT, "FastPassAvailableFacility");
        bVar.b("", "caution", realmFieldType2, false, false, false);
        bVar.b("", "operationalDate", realmFieldType, false, false, true);
        bVar.a("", "entitlements", RealmFieldType.LIST, "FastPassStandardEntitlementV2");
        bVar.b("", "imageUrl", realmFieldType2, false, false, false);
        bVar.b("", "standardTypeValue", realmFieldType2, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo ln() {
        return n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long mn(M m, FastPassStandardV2 fastPassStandardV2, Map<Z, Long> map) {
        if ((fastPassStandardV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassStandardV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) fastPassStandardV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FastPassStandardV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FastPassStandardV2.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(fastPassStandardV2, Long.valueOf(jCreateRow));
        Date startDateTime = fastPassStandardV2.getStartDateTime();
        if (startDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startDateTime.getTime(), false);
        }
        Date endDateTime = fastPassStandardV2.getEndDateTime();
        if (endDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endDateTime.getTime(), false);
        }
        String bookingId = fastPassStandardV2.getBookingId();
        if (bookingId != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, bookingId, false);
        }
        String facilityCode = fastPassStandardV2.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, facilityCode, false);
        }
        FastPassAvailableFacility availableFacility = fastPassStandardV2.getAvailableFacility();
        if (availableFacility != null) {
            Long lValueOf = map.get(availableFacility);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassAvailableFacilityRealmProxy.gn(m, availableFacility, map));
            }
            Table.nativeSetLink(nativePtr, aVar.i, jCreateRow, lValueOf.longValue(), false);
        }
        String caution = fastPassStandardV2.getCaution();
        if (caution != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, caution, false);
        }
        Date operationalDate = fastPassStandardV2.getOperationalDate();
        if (operationalDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.k, jCreateRow, operationalDate.getTime(), false);
        }
        W<FastPassStandardEntitlementV2> entitlements = fastPassStandardV2.getEntitlements();
        if (entitlements != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.l);
            for (FastPassStandardEntitlementV2 fastPassStandardEntitlementV2 : entitlements) {
                Long lValueOf2 = map.get(fastPassStandardEntitlementV2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardEntitlementV2RealmProxy.in(m, fastPassStandardEntitlementV2, map));
                }
                osList.k(lValueOf2.longValue());
            }
        }
        String imageUrl = fastPassStandardV2.getImageUrl();
        if (imageUrl != null) {
            Table.nativeSetString(nativePtr, aVar.m, jCreateRow, imageUrl, false);
        }
        String standardTypeValue = fastPassStandardV2.getStandardTypeValue();
        if (standardTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.n, jCreateRow, standardTypeValue, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void nn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(FastPassStandardV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FastPassStandardV2.class);
        while (it.hasNext()) {
            FastPassStandardV2 fastPassStandardV2 = (FastPassStandardV2) it.next();
            if (!map.containsKey(fastPassStandardV2)) {
                if ((fastPassStandardV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassStandardV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) fastPassStandardV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(fastPassStandardV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(fastPassStandardV2, Long.valueOf(jCreateRow));
                Date startDateTime = fastPassStandardV2.getStartDateTime();
                if (startDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startDateTime.getTime(), false);
                }
                Date endDateTime = fastPassStandardV2.getEndDateTime();
                if (endDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endDateTime.getTime(), false);
                }
                String bookingId = fastPassStandardV2.getBookingId();
                if (bookingId != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, bookingId, false);
                }
                String facilityCode = fastPassStandardV2.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, facilityCode, false);
                }
                FastPassAvailableFacility availableFacility = fastPassStandardV2.getAvailableFacility();
                if (availableFacility != null) {
                    Long lValueOf = map.get(availableFacility);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassAvailableFacilityRealmProxy.gn(m, availableFacility, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.i, jCreateRow, lValueOf.longValue(), false);
                }
                String caution = fastPassStandardV2.getCaution();
                if (caution != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, caution, false);
                }
                Date operationalDate = fastPassStandardV2.getOperationalDate();
                if (operationalDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.k, jCreateRow, operationalDate.getTime(), false);
                }
                W<FastPassStandardEntitlementV2> entitlements = fastPassStandardV2.getEntitlements();
                if (entitlements != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.l);
                    for (FastPassStandardEntitlementV2 fastPassStandardEntitlementV2 : entitlements) {
                        Long lValueOf2 = map.get(fastPassStandardEntitlementV2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardEntitlementV2RealmProxy.in(m, fastPassStandardEntitlementV2, map));
                        }
                        osList.k(lValueOf2.longValue());
                    }
                }
                String imageUrl = fastPassStandardV2.getImageUrl();
                if (imageUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.m, jCreateRow, imageUrl, false);
                }
                String standardTypeValue = fastPassStandardV2.getStandardTypeValue();
                if (standardTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.n, jCreateRow, standardTypeValue, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long on(M m, FastPassStandardV2 fastPassStandardV2, Map<Z, Long> map) {
        if ((fastPassStandardV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassStandardV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) fastPassStandardV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FastPassStandardV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FastPassStandardV2.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(fastPassStandardV2, Long.valueOf(jCreateRow));
        Date startDateTime = fastPassStandardV2.getStartDateTime();
        if (startDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startDateTime.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        Date endDateTime = fastPassStandardV2.getEndDateTime();
        if (endDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endDateTime.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String bookingId = fastPassStandardV2.getBookingId();
        if (bookingId != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, bookingId, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        String facilityCode = fastPassStandardV2.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, facilityCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        FastPassAvailableFacility availableFacility = fastPassStandardV2.getAvailableFacility();
        if (availableFacility != null) {
            Long lValueOf = map.get(availableFacility);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassAvailableFacilityRealmProxy.in(m, availableFacility, map));
            }
            Table.nativeSetLink(nativePtr, aVar.i, jCreateRow, lValueOf.longValue(), false);
        } else {
            Table.nativeNullifyLink(nativePtr, aVar.i, jCreateRow);
        }
        String caution = fastPassStandardV2.getCaution();
        if (caution != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, caution, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
        }
        Date operationalDate = fastPassStandardV2.getOperationalDate();
        if (operationalDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.k, jCreateRow, operationalDate.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
        }
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.l);
        W<FastPassStandardEntitlementV2> entitlements = fastPassStandardV2.getEntitlements();
        if (entitlements == null || entitlements.size() != osList.Y()) {
            osList.K();
            if (entitlements != null) {
                for (FastPassStandardEntitlementV2 fastPassStandardEntitlementV2 : entitlements) {
                    Long lValueOf2 = map.get(fastPassStandardEntitlementV2);
                    if (lValueOf2 == null) {
                        lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardEntitlementV2RealmProxy.kn(m, fastPassStandardEntitlementV2, map));
                    }
                    osList.k(lValueOf2.longValue());
                }
            }
        } else {
            int size = entitlements.size();
            for (int i = 0; i < size; i++) {
                FastPassStandardEntitlementV2 fastPassStandardEntitlementV3 = entitlements.get(i);
                Long lValueOf3 = map.get(fastPassStandardEntitlementV3);
                if (lValueOf3 == null) {
                    lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardEntitlementV2RealmProxy.kn(m, fastPassStandardEntitlementV3, map));
                }
                osList.V(i, lValueOf3.longValue());
            }
        }
        String imageUrl = fastPassStandardV2.getImageUrl();
        if (imageUrl != null) {
            Table.nativeSetString(nativePtr, aVar.m, jCreateRow, imageUrl, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.m, jCreateRow, false);
        }
        String standardTypeValue = fastPassStandardV2.getStandardTypeValue();
        if (standardTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.n, jCreateRow, standardTypeValue, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.n, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void pn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table table;
        long j;
        long j2;
        long j3;
        Table tableN1 = m.n1(FastPassStandardV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FastPassStandardV2.class);
        while (it.hasNext()) {
            FastPassStandardV2 fastPassStandardV2 = (FastPassStandardV2) it.next();
            if (!map.containsKey(fastPassStandardV2)) {
                if ((fastPassStandardV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassStandardV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) fastPassStandardV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(fastPassStandardV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(fastPassStandardV2, Long.valueOf(jCreateRow));
                Date startDateTime = fastPassStandardV2.getStartDateTime();
                if (startDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startDateTime.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                Date endDateTime = fastPassStandardV2.getEndDateTime();
                if (endDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endDateTime.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String bookingId = fastPassStandardV2.getBookingId();
                if (bookingId != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, bookingId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                String facilityCode = fastPassStandardV2.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, facilityCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                FastPassAvailableFacility availableFacility = fastPassStandardV2.getAvailableFacility();
                if (availableFacility != null) {
                    Long lValueOf = map.get(availableFacility);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassAvailableFacilityRealmProxy.in(m, availableFacility, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.i, jCreateRow, lValueOf.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.i, jCreateRow);
                }
                String caution = fastPassStandardV2.getCaution();
                if (caution != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, caution, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
                }
                Date operationalDate = fastPassStandardV2.getOperationalDate();
                if (operationalDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.k, jCreateRow, operationalDate.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
                }
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.l);
                W<FastPassStandardEntitlementV2> entitlements = fastPassStandardV2.getEntitlements();
                if (entitlements == null || entitlements.size() != osList.Y()) {
                    table = tableN1;
                    j = nativePtr;
                    j2 = jCreateRow;
                    osList.K();
                    if (entitlements != null) {
                        for (FastPassStandardEntitlementV2 fastPassStandardEntitlementV2 : entitlements) {
                            Long lValueOf2 = map.get(fastPassStandardEntitlementV2);
                            if (lValueOf2 == null) {
                                lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardEntitlementV2RealmProxy.kn(m, fastPassStandardEntitlementV2, map));
                            }
                            osList.k(lValueOf2.longValue());
                        }
                    }
                } else {
                    int size = entitlements.size();
                    int i = 0;
                    while (i < size) {
                        FastPassStandardEntitlementV2 fastPassStandardEntitlementV3 = entitlements.get(i);
                        Long lValueOf3 = map.get(fastPassStandardEntitlementV3);
                        if (lValueOf3 == null) {
                            lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardEntitlementV2RealmProxy.kn(m, fastPassStandardEntitlementV3, map));
                        }
                        osList.V(i, lValueOf3.longValue());
                        i++;
                        entitlements = entitlements;
                        tableN1 = tableN1;
                        nativePtr = nativePtr;
                        jCreateRow = jCreateRow;
                    }
                    table = tableN1;
                    j = nativePtr;
                    j2 = jCreateRow;
                }
                String imageUrl = fastPassStandardV2.getImageUrl();
                if (imageUrl != null) {
                    nativePtr = j;
                    j3 = j2;
                    Table.nativeSetString(nativePtr, aVar.m, j3, imageUrl, false);
                } else {
                    nativePtr = j;
                    j3 = j2;
                    Table.nativeSetNull(nativePtr, aVar.m, j3, false);
                }
                String standardTypeValue = fastPassStandardV2.getStandardTypeValue();
                if (standardTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.n, j3, standardTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.n, j3, false);
                }
                tableN1 = table;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy qn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(FastPassStandardV2.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_fastpassstandardv2realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_fastpassstandardv2realmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2, io.realm.InterfaceC1553j2
    /* JADX INFO: renamed from: A0 */
    public String getImageUrl() {
        this.l.e().i();
        return this.l.f().O(this.k.m);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2, io.realm.InterfaceC1553j2
    public void G(String str) {
        if (!this.l.g()) {
            this.l.e().i();
            if (str == null) {
                this.l.f().n(this.k.j);
                return;
            } else {
                this.l.f().a(this.k.j, str);
                return;
            }
        }
        if (this.l.c()) {
            io.realm.internal.q qVarF = this.l.f();
            if (str == null) {
                qVarF.b().N(this.k.j, qVarF.T(), true);
            } else {
                qVarF.b().O(this.k.j, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2, io.realm.InterfaceC1553j2
    /* JADX INFO: renamed from: J */
    public String getCaution() {
        this.l.e().i();
        return this.l.f().O(this.k.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2, io.realm.InterfaceC1553j2
    public void K0(String str) {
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2, io.realm.InterfaceC1553j2
    /* JADX INFO: renamed from: K4 */
    public Date getOperationalDate() {
        this.l.e().i();
        return this.l.f().H(this.k.k);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.l != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.k = (a) dVar.c();
        J<FastPassStandardV2> j = new J<>(this);
        this.l = j;
        j.m(dVar.e());
        this.l.n(dVar.f());
        this.l.j(dVar.b());
        this.l.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2, io.realm.InterfaceC1553j2
    public void R3(W<FastPassStandardEntitlementV2> w) {
        int i = 0;
        if (this.l.g()) {
            if (!this.l.c() || this.l.d().contains("entitlements")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.l.e();
                W<FastPassStandardEntitlementV2> w2 = new W<>();
                for (FastPassStandardEntitlementV2 fastPassStandardEntitlementV2 : w) {
                    if (fastPassStandardEntitlementV2 == null || AbstractC1490c0.Wm(fastPassStandardEntitlementV2)) {
                        w2.add(fastPassStandardEntitlementV2);
                    } else {
                        w2.add((FastPassStandardEntitlementV2) m.Z0(fastPassStandardEntitlementV2, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.l.e().i();
        OsList osListG = this.l.f().G(this.k.l);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (FastPassStandardEntitlementV2) w.get(i);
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
            Z z2 = (FastPassStandardEntitlementV2) w.get(i);
            this.l.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2, io.realm.InterfaceC1553j2
    public void Y2(Date date) {
        if (!this.l.g()) {
            this.l.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'endDateTime' to null.");
            }
            this.l.f().t(this.k.f, date);
            return;
        }
        if (this.l.c()) {
            io.realm.internal.q qVarF = this.l.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'endDateTime' to null.");
            }
            qVarF.b().J(this.k.f, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2, io.realm.InterfaceC1553j2
    /* JADX INFO: renamed from: Z2 */
    public String getBookingId() {
        this.l.e().i();
        return this.l.f().O(this.k.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2, io.realm.InterfaceC1553j2
    /* JADX INFO: renamed from: a3 */
    public W<FastPassStandardEntitlementV2> getEntitlements() {
        this.l.e().i();
        W<FastPassStandardEntitlementV2> w = this.m;
        if (w != null) {
            return w;
        }
        W<FastPassStandardEntitlementV2> w2 = new W<>(FastPassStandardEntitlementV2.class, this.l.f().G(this.k.l), this.l.e());
        this.m = w2;
        return w2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2, io.realm.InterfaceC1553j2
    public void b9(FastPassAvailableFacility fastPassAvailableFacility) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.l.e();
        if (!this.l.g()) {
            this.l.e().i();
            if (fastPassAvailableFacility == 0) {
                this.l.f().J(this.k.i);
                return;
            } else {
                this.l.b(fastPassAvailableFacility);
                this.l.f().i(this.k.i, ((io.realm.internal.o) fastPassAvailableFacility).wd().f().T());
                return;
            }
        }
        if (this.l.c()) {
            if (this.l.d().contains("availableFacility")) {
                abstractC1490c0 = fastPassAvailableFacility;
                return;
            }
            if (fastPassAvailableFacility != 0) {
                boolean zWm = AbstractC1490c0.Wm(fastPassAvailableFacility);
                abstractC1490c0 = fastPassAvailableFacility;
                if (!zWm) {
                    abstractC1490c0 = (FastPassAvailableFacility) m.Z0(fastPassAvailableFacility, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.l.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.k.i);
            } else {
                this.l.b(abstractC1490c0);
                qVarF.b().L(this.k.i, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2, io.realm.InterfaceC1553j2
    public void c3(String str) {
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2, io.realm.InterfaceC1553j2
    /* JADX INFO: renamed from: f */
    public String getFacilityCode() {
        this.l.e().i();
        return this.l.f().O(this.k.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2, io.realm.InterfaceC1553j2
    /* JADX INFO: renamed from: f4 */
    public Date getStartDateTime() {
        this.l.e().i();
        return this.l.f().H(this.k.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2, io.realm.InterfaceC1553j2
    public void g(String str) {
        if (!this.l.g()) {
            this.l.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            this.l.f().a(this.k.h, str);
            return;
        }
        if (this.l.c()) {
            io.realm.internal.q qVarF = this.l.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            qVarF.b().O(this.k.h, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2, io.realm.InterfaceC1553j2
    public void g4(Date date) {
        if (!this.l.g()) {
            this.l.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startDateTime' to null.");
            }
            this.l.f().t(this.k.e, date);
            return;
        }
        if (this.l.c()) {
            io.realm.internal.q qVarF = this.l.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startDateTime' to null.");
            }
            qVarF.b().J(this.k.e, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2, io.realm.InterfaceC1553j2
    public void l4(Date date) {
        if (!this.l.g()) {
            this.l.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'operationalDate' to null.");
            }
            this.l.f().t(this.k.k, date);
            return;
        }
        if (this.l.c()) {
            io.realm.internal.q qVarF = this.l.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'operationalDate' to null.");
            }
            qVarF.b().J(this.k.k, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2, io.realm.InterfaceC1553j2
    /* JADX INFO: renamed from: o6 */
    public FastPassAvailableFacility getAvailableFacility() {
        this.l.e().i();
        if (this.l.f().N(this.k.i)) {
            return null;
        }
        return (FastPassAvailableFacility) this.l.e().Q(FastPassAvailableFacility.class, this.l.f().q(this.k.i), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2, io.realm.InterfaceC1553j2
    public void pe(String str) {
        if (!this.l.g()) {
            this.l.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'standardTypeValue' to null.");
            }
            this.l.f().a(this.k.n, str);
            return;
        }
        if (this.l.c()) {
            io.realm.internal.q qVarF = this.l.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'standardTypeValue' to null.");
            }
            qVarF.b().O(this.k.n, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2, io.realm.InterfaceC1553j2
    /* JADX INFO: renamed from: ua */
    public String getStandardTypeValue() {
        this.l.e().i();
        return this.l.f().O(this.k.n);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.l;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2, io.realm.InterfaceC1553j2
    /* JADX INFO: renamed from: y3 */
    public Date getEndDateTime() {
        this.l.e().i();
        return this.l.f().H(this.k.f);
    }
}
