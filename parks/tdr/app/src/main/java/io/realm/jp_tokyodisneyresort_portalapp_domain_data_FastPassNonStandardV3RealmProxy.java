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
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardAvailableFacility;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardV3RealmProxy extends FastPassNonStandardV3 implements io.realm.internal.o, InterfaceC1516g2 {
    private static final OsObjectSchemaInfo t = pn();
    private a o;
    private J<FastPassNonStandardV3> p;
    private W<FastPassNonStandardEntitlementV3> q;
    private W<RealmString> r;
    private W<FastPassNonStandardAvailableFacility> s;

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
        long r;

        a(OsSchemaInfo osSchemaInfo) {
            super(14);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("FastPassNonStandardV3");
            this.e = a("startDateTime", "startDateTime", osObjectSchemaInfoB);
            this.f = a("endDateTime", "endDateTime", osObjectSchemaInfoB);
            this.g = a("bookingId", "bookingId", osObjectSchemaInfoB);
            this.h = a("returnStartDate", "returnStartDate", osObjectSchemaInfoB);
            this.i = a("returnEndDate", "returnEndDate", osObjectSchemaInfoB);
            this.j = a("fastPassNonStandardTypeValue", "fastPassNonStandardTypeValue", osObjectSchemaInfoB);
            this.k = a("usesAllowed", "usesAllowed", osObjectSchemaInfoB);
            this.l = a("entitlements", "entitlements", osObjectSchemaInfoB);
            this.m = a("availableFacilityCodeList", "availableFacilityCodeList", osObjectSchemaInfoB);
            this.n = a("availableFacilityList", "availableFacilityList", osObjectSchemaInfoB);
            this.o = a("caution", "caution", osObjectSchemaInfoB);
            this.p = a("imageUrl", "imageUrl", osObjectSchemaInfoB);
            this.q = a("isShowStartTime", "isShowStartTime", osObjectSchemaInfoB);
            this.r = a("refundHtmlText", "refundHtmlText", osObjectSchemaInfoB);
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
            aVar2.r = aVar.r;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardV3RealmProxy() {
        this.p.k();
    }

    public static FastPassNonStandardV3 ln(M m, a aVar, FastPassNonStandardV3 fastPassNonStandardV3, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(fastPassNonStandardV3);
        if (oVar != null) {
            return (FastPassNonStandardV3) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(FastPassNonStandardV3.class), set);
        osObjectBuilder.d1(aVar.e, fastPassNonStandardV3.getStartDateTime());
        osObjectBuilder.d1(aVar.f, fastPassNonStandardV3.getEndDateTime());
        osObjectBuilder.n1(aVar.g, fastPassNonStandardV3.getBookingId());
        osObjectBuilder.d1(aVar.h, fastPassNonStandardV3.getReturnStartDate());
        osObjectBuilder.d1(aVar.i, fastPassNonStandardV3.getReturnEndDate());
        osObjectBuilder.n1(aVar.j, fastPassNonStandardV3.getFastPassNonStandardTypeValue());
        osObjectBuilder.h1(aVar.k, Integer.valueOf(fastPassNonStandardV3.getUsesAllowed()));
        osObjectBuilder.n1(aVar.o, fastPassNonStandardV3.getCaution());
        osObjectBuilder.n1(aVar.p, fastPassNonStandardV3.getImageUrl());
        osObjectBuilder.b1(aVar.q, fastPassNonStandardV3.getIsShowStartTime());
        osObjectBuilder.n1(aVar.r, fastPassNonStandardV3.getRefundHtmlText());
        jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardV3RealmProxy jp_tokyodisneyresort_portalapp_domain_data_fastpassnonstandardv3realmproxyVn = vn(m, osObjectBuilder.o1());
        map.put(fastPassNonStandardV3, jp_tokyodisneyresort_portalapp_domain_data_fastpassnonstandardv3realmproxyVn);
        W<FastPassNonStandardEntitlementV3> entitlements = fastPassNonStandardV3.getEntitlements();
        if (entitlements != null) {
            W<FastPassNonStandardEntitlementV3> entitlements2 = jp_tokyodisneyresort_portalapp_domain_data_fastpassnonstandardv3realmproxyVn.getEntitlements();
            entitlements2.clear();
            for (int i = 0; i < entitlements.size(); i++) {
                FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV3 = entitlements.get(i);
                FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV4 = (FastPassNonStandardEntitlementV3) map.get(fastPassNonStandardEntitlementV3);
                if (fastPassNonStandardEntitlementV4 != null) {
                    entitlements2.add(fastPassNonStandardEntitlementV4);
                } else {
                    entitlements2.add(jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardEntitlementV3RealmProxy.in(m, (jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardEntitlementV3RealmProxy.a) m.Y().h(FastPassNonStandardEntitlementV3.class), fastPassNonStandardEntitlementV3, z, map, set));
                }
            }
        }
        W<RealmString> availableFacilityCodeList = fastPassNonStandardV3.getAvailableFacilityCodeList();
        if (availableFacilityCodeList != null) {
            W<RealmString> availableFacilityCodeList2 = jp_tokyodisneyresort_portalapp_domain_data_fastpassnonstandardv3realmproxyVn.getAvailableFacilityCodeList();
            availableFacilityCodeList2.clear();
            for (int i2 = 0; i2 < availableFacilityCodeList.size(); i2++) {
                RealmString realmString = availableFacilityCodeList.get(i2);
                RealmString realmString2 = (RealmString) map.get(realmString);
                if (realmString2 != null) {
                    availableFacilityCodeList2.add(realmString2);
                } else {
                    availableFacilityCodeList2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m.Y().h(RealmString.class), realmString, z, map, set));
                }
            }
        }
        W<FastPassNonStandardAvailableFacility> availableFacilityList = fastPassNonStandardV3.getAvailableFacilityList();
        if (availableFacilityList != null) {
            W<FastPassNonStandardAvailableFacility> availableFacilityList2 = jp_tokyodisneyresort_portalapp_domain_data_fastpassnonstandardv3realmproxyVn.getAvailableFacilityList();
            availableFacilityList2.clear();
            for (int i3 = 0; i3 < availableFacilityList.size(); i3++) {
                FastPassNonStandardAvailableFacility fastPassNonStandardAvailableFacility = availableFacilityList.get(i3);
                FastPassNonStandardAvailableFacility fastPassNonStandardAvailableFacility2 = (FastPassNonStandardAvailableFacility) map.get(fastPassNonStandardAvailableFacility);
                if (fastPassNonStandardAvailableFacility2 != null) {
                    availableFacilityList2.add(fastPassNonStandardAvailableFacility2);
                } else {
                    availableFacilityList2.add(jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardAvailableFacilityRealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardAvailableFacilityRealmProxy.a) m.Y().h(FastPassNonStandardAvailableFacility.class), fastPassNonStandardAvailableFacility, z, map, set));
                }
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_data_fastpassnonstandardv3realmproxyVn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FastPassNonStandardV3 mn(M m, a aVar, FastPassNonStandardV3 fastPassNonStandardV3, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((fastPassNonStandardV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassNonStandardV3)) {
            io.realm.internal.o oVar = (io.realm.internal.o) fastPassNonStandardV3;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return fastPassNonStandardV3;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(fastPassNonStandardV3);
        return z2 != null ? (FastPassNonStandardV3) z2 : ln(m, aVar, fastPassNonStandardV3, z, map, set);
    }

    public static a nn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FastPassNonStandardV3 on(FastPassNonStandardV3 fastPassNonStandardV3, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        FastPassNonStandardV3 fastPassNonStandardV4;
        if (i > i2 || fastPassNonStandardV3 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(fastPassNonStandardV3);
        if (aVar == null) {
            fastPassNonStandardV4 = new FastPassNonStandardV3();
            map.put(fastPassNonStandardV3, new io.realm.internal.o.a<>(i, fastPassNonStandardV4));
        } else {
            if (i >= aVar.a) {
                return (FastPassNonStandardV3) aVar.b;
            }
            FastPassNonStandardV3 fastPassNonStandardV5 = (FastPassNonStandardV3) aVar.b;
            aVar.a = i;
            fastPassNonStandardV4 = fastPassNonStandardV5;
        }
        fastPassNonStandardV4.g4(fastPassNonStandardV3.getStartDateTime());
        fastPassNonStandardV4.Y2(fastPassNonStandardV3.getEndDateTime());
        fastPassNonStandardV4.c3(fastPassNonStandardV3.getBookingId());
        fastPassNonStandardV4.hk(fastPassNonStandardV3.getReturnStartDate());
        fastPassNonStandardV4.bm(fastPassNonStandardV3.getReturnEndDate());
        fastPassNonStandardV4.Qe(fastPassNonStandardV3.getFastPassNonStandardTypeValue());
        fastPassNonStandardV4.Zf(fastPassNonStandardV3.getUsesAllowed());
        if (i == i2) {
            fastPassNonStandardV4.R3(null);
        } else {
            W<FastPassNonStandardEntitlementV3> entitlements = fastPassNonStandardV3.getEntitlements();
            W<FastPassNonStandardEntitlementV3> w = new W<>();
            fastPassNonStandardV4.R3(w);
            int i3 = i + 1;
            int size = entitlements.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardEntitlementV3RealmProxy.kn(entitlements.get(i4), i3, i2, map));
            }
        }
        if (i == i2) {
            fastPassNonStandardV4.ce(null);
        } else {
            W<RealmString> availableFacilityCodeList = fastPassNonStandardV3.getAvailableFacilityCodeList();
            W<RealmString> w2 = new W<>();
            fastPassNonStandardV4.ce(w2);
            int i9 = i + 1;
            int size2 = availableFacilityCodeList.size();
            for (int i10 = 0; i10 < size2; i10++) {
                w2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(availableFacilityCodeList.get(i10), i9, i2, map));
            }
        }
        if (i == i2) {
            fastPassNonStandardV4.Vh(null);
        } else {
            W<FastPassNonStandardAvailableFacility> availableFacilityList = fastPassNonStandardV3.getAvailableFacilityList();
            W<FastPassNonStandardAvailableFacility> w3 = new W<>();
            fastPassNonStandardV4.Vh(w3);
            int i11 = i + 1;
            int size3 = availableFacilityList.size();
            for (int i12 = 0; i12 < size3; i12++) {
                w3.add(jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardAvailableFacilityRealmProxy.gn(availableFacilityList.get(i12), i11, i2, map));
            }
        }
        fastPassNonStandardV4.G(fastPassNonStandardV3.getCaution());
        fastPassNonStandardV4.K0(fastPassNonStandardV3.getImageUrl());
        fastPassNonStandardV4.te(fastPassNonStandardV3.getIsShowStartTime());
        fastPassNonStandardV4.o7(fastPassNonStandardV3.getRefundHtmlText());
        return fastPassNonStandardV4;
    }

    private static OsObjectSchemaInfo pn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "FastPassNonStandardV3", false, 14, 0);
        RealmFieldType realmFieldType = RealmFieldType.DATE;
        bVar.b("", "startDateTime", realmFieldType, false, false, true);
        bVar.b("", "endDateTime", realmFieldType, false, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.STRING;
        bVar.b("", "bookingId", realmFieldType2, false, false, false);
        bVar.b("", "returnStartDate", realmFieldType, false, false, false);
        bVar.b("", "returnEndDate", realmFieldType, false, false, false);
        bVar.b("", "fastPassNonStandardTypeValue", realmFieldType2, false, false, true);
        bVar.b("", "usesAllowed", RealmFieldType.INTEGER, false, false, true);
        RealmFieldType realmFieldType3 = RealmFieldType.LIST;
        bVar.a("", "entitlements", realmFieldType3, "FastPassNonStandardEntitlementV3");
        bVar.a("", "availableFacilityCodeList", realmFieldType3, "RealmString");
        bVar.a("", "availableFacilityList", realmFieldType3, "FastPassNonStandardAvailableFacility");
        bVar.b("", "caution", realmFieldType2, false, false, false);
        bVar.b("", "imageUrl", realmFieldType2, false, false, false);
        bVar.b("", "isShowStartTime", RealmFieldType.BOOLEAN, false, false, false);
        bVar.b("", "refundHtmlText", realmFieldType2, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo qn() {
        return t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long rn(M m, FastPassNonStandardV3 fastPassNonStandardV3, Map<Z, Long> map) {
        if ((fastPassNonStandardV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassNonStandardV3)) {
            io.realm.internal.o oVar = (io.realm.internal.o) fastPassNonStandardV3;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FastPassNonStandardV3.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FastPassNonStandardV3.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(fastPassNonStandardV3, Long.valueOf(jCreateRow));
        Date startDateTime = fastPassNonStandardV3.getStartDateTime();
        if (startDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startDateTime.getTime(), false);
        }
        Date endDateTime = fastPassNonStandardV3.getEndDateTime();
        if (endDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endDateTime.getTime(), false);
        }
        String bookingId = fastPassNonStandardV3.getBookingId();
        if (bookingId != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, bookingId, false);
        }
        Date returnStartDate = fastPassNonStandardV3.getReturnStartDate();
        if (returnStartDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, returnStartDate.getTime(), false);
        }
        Date returnEndDate = fastPassNonStandardV3.getReturnEndDate();
        if (returnEndDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.i, jCreateRow, returnEndDate.getTime(), false);
        }
        String fastPassNonStandardTypeValue = fastPassNonStandardV3.getFastPassNonStandardTypeValue();
        if (fastPassNonStandardTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, fastPassNonStandardTypeValue, false);
        }
        Table.nativeSetLong(nativePtr, aVar.k, jCreateRow, fastPassNonStandardV3.getUsesAllowed(), false);
        W<FastPassNonStandardEntitlementV3> entitlements = fastPassNonStandardV3.getEntitlements();
        if (entitlements != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.l);
            for (FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV3 : entitlements) {
                Long lValueOf = map.get(fastPassNonStandardEntitlementV3);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardEntitlementV3RealmProxy.nn(m, fastPassNonStandardEntitlementV3, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        W<RealmString> availableFacilityCodeList = fastPassNonStandardV3.getAvailableFacilityCodeList();
        if (availableFacilityCodeList != null) {
            OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.m);
            for (RealmString realmString : availableFacilityCodeList) {
                Long lValueOf2 = map.get(realmString);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString, map));
                }
                osList2.k(lValueOf2.longValue());
            }
        }
        W<FastPassNonStandardAvailableFacility> availableFacilityList = fastPassNonStandardV3.getAvailableFacilityList();
        if (availableFacilityList != null) {
            OsList osList3 = new OsList(tableN1.v(jCreateRow), aVar.n);
            for (FastPassNonStandardAvailableFacility fastPassNonStandardAvailableFacility : availableFacilityList) {
                Long lValueOf3 = map.get(fastPassNonStandardAvailableFacility);
                if (lValueOf3 == null) {
                    lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardAvailableFacilityRealmProxy.jn(m, fastPassNonStandardAvailableFacility, map));
                }
                osList3.k(lValueOf3.longValue());
            }
        }
        String caution = fastPassNonStandardV3.getCaution();
        if (caution != null) {
            Table.nativeSetString(nativePtr, aVar.o, jCreateRow, caution, false);
        }
        String imageUrl = fastPassNonStandardV3.getImageUrl();
        if (imageUrl != null) {
            Table.nativeSetString(nativePtr, aVar.p, jCreateRow, imageUrl, false);
        }
        Boolean isShowStartTime = fastPassNonStandardV3.getIsShowStartTime();
        if (isShowStartTime != null) {
            Table.nativeSetBoolean(nativePtr, aVar.q, jCreateRow, isShowStartTime.booleanValue(), false);
        }
        String refundHtmlText = fastPassNonStandardV3.getRefundHtmlText();
        if (refundHtmlText != null) {
            Table.nativeSetString(nativePtr, aVar.r, jCreateRow, refundHtmlText, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void sn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(FastPassNonStandardV3.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FastPassNonStandardV3.class);
        while (it.hasNext()) {
            FastPassNonStandardV3 fastPassNonStandardV3 = (FastPassNonStandardV3) it.next();
            if (!map.containsKey(fastPassNonStandardV3)) {
                if ((fastPassNonStandardV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassNonStandardV3)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) fastPassNonStandardV3;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(fastPassNonStandardV3, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(fastPassNonStandardV3, Long.valueOf(jCreateRow));
                Date startDateTime = fastPassNonStandardV3.getStartDateTime();
                if (startDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startDateTime.getTime(), false);
                }
                Date endDateTime = fastPassNonStandardV3.getEndDateTime();
                if (endDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endDateTime.getTime(), false);
                }
                String bookingId = fastPassNonStandardV3.getBookingId();
                if (bookingId != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, bookingId, false);
                }
                Date returnStartDate = fastPassNonStandardV3.getReturnStartDate();
                if (returnStartDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, returnStartDate.getTime(), false);
                }
                Date returnEndDate = fastPassNonStandardV3.getReturnEndDate();
                if (returnEndDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.i, jCreateRow, returnEndDate.getTime(), false);
                }
                String fastPassNonStandardTypeValue = fastPassNonStandardV3.getFastPassNonStandardTypeValue();
                if (fastPassNonStandardTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, fastPassNonStandardTypeValue, false);
                }
                Table.nativeSetLong(nativePtr, aVar.k, jCreateRow, fastPassNonStandardV3.getUsesAllowed(), false);
                W<FastPassNonStandardEntitlementV3> entitlements = fastPassNonStandardV3.getEntitlements();
                if (entitlements != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.l);
                    for (FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV3 : entitlements) {
                        Long lValueOf = map.get(fastPassNonStandardEntitlementV3);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardEntitlementV3RealmProxy.nn(m, fastPassNonStandardEntitlementV3, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
                W<RealmString> availableFacilityCodeList = fastPassNonStandardV3.getAvailableFacilityCodeList();
                if (availableFacilityCodeList != null) {
                    OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.m);
                    for (RealmString realmString : availableFacilityCodeList) {
                        Long lValueOf2 = map.get(realmString);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString, map));
                        }
                        osList2.k(lValueOf2.longValue());
                    }
                }
                W<FastPassNonStandardAvailableFacility> availableFacilityList = fastPassNonStandardV3.getAvailableFacilityList();
                if (availableFacilityList != null) {
                    OsList osList3 = new OsList(tableN1.v(jCreateRow), aVar.n);
                    for (FastPassNonStandardAvailableFacility fastPassNonStandardAvailableFacility : availableFacilityList) {
                        Long lValueOf3 = map.get(fastPassNonStandardAvailableFacility);
                        if (lValueOf3 == null) {
                            lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardAvailableFacilityRealmProxy.jn(m, fastPassNonStandardAvailableFacility, map));
                        }
                        osList3.k(lValueOf3.longValue());
                    }
                }
                String caution = fastPassNonStandardV3.getCaution();
                if (caution != null) {
                    Table.nativeSetString(nativePtr, aVar.o, jCreateRow, caution, false);
                }
                String imageUrl = fastPassNonStandardV3.getImageUrl();
                if (imageUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.p, jCreateRow, imageUrl, false);
                }
                Boolean isShowStartTime = fastPassNonStandardV3.getIsShowStartTime();
                if (isShowStartTime != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.q, jCreateRow, isShowStartTime.booleanValue(), false);
                }
                String refundHtmlText = fastPassNonStandardV3.getRefundHtmlText();
                if (refundHtmlText != null) {
                    Table.nativeSetString(nativePtr, aVar.r, jCreateRow, refundHtmlText, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long tn(M m, FastPassNonStandardV3 fastPassNonStandardV3, Map<Z, Long> map) {
        long j;
        long j2;
        if ((fastPassNonStandardV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassNonStandardV3)) {
            io.realm.internal.o oVar = (io.realm.internal.o) fastPassNonStandardV3;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FastPassNonStandardV3.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FastPassNonStandardV3.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(fastPassNonStandardV3, Long.valueOf(jCreateRow));
        Date startDateTime = fastPassNonStandardV3.getStartDateTime();
        if (startDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startDateTime.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        Date endDateTime = fastPassNonStandardV3.getEndDateTime();
        if (endDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endDateTime.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String bookingId = fastPassNonStandardV3.getBookingId();
        if (bookingId != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, bookingId, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        Date returnStartDate = fastPassNonStandardV3.getReturnStartDate();
        if (returnStartDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, returnStartDate.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        Date returnEndDate = fastPassNonStandardV3.getReturnEndDate();
        if (returnEndDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.i, jCreateRow, returnEndDate.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        }
        String fastPassNonStandardTypeValue = fastPassNonStandardV3.getFastPassNonStandardTypeValue();
        if (fastPassNonStandardTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, fastPassNonStandardTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
        }
        Table.nativeSetLong(nativePtr, aVar.k, jCreateRow, fastPassNonStandardV3.getUsesAllowed(), false);
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.l);
        W<FastPassNonStandardEntitlementV3> entitlements = fastPassNonStandardV3.getEntitlements();
        if (entitlements == null || entitlements.size() != osList.Y()) {
            osList.K();
            if (entitlements != null) {
                for (FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV3 : entitlements) {
                    Long lValueOf = map.get(fastPassNonStandardEntitlementV3);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardEntitlementV3RealmProxy.pn(m, fastPassNonStandardEntitlementV3, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int i = 0;
            for (int size = entitlements.size(); i < size; size = size) {
                FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV4 = entitlements.get(i);
                Long lValueOf2 = map.get(fastPassNonStandardEntitlementV4);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardEntitlementV3RealmProxy.pn(m, fastPassNonStandardEntitlementV4, map));
                }
                osList.V(i, lValueOf2.longValue());
                i++;
            }
        }
        OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.m);
        W<RealmString> availableFacilityCodeList = fastPassNonStandardV3.getAvailableFacilityCodeList();
        if (availableFacilityCodeList == null || availableFacilityCodeList.size() != osList2.Y()) {
            j = nativePtr;
            osList2.K();
            if (availableFacilityCodeList != null) {
                for (RealmString realmString : availableFacilityCodeList) {
                    Long lValueOf3 = map.get(realmString);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString, map));
                    }
                    osList2.k(lValueOf3.longValue());
                }
            }
        } else {
            int size2 = availableFacilityCodeList.size();
            int i2 = 0;
            while (i2 < size2) {
                RealmString realmString2 = availableFacilityCodeList.get(i2);
                Long lValueOf4 = map.get(realmString2);
                if (lValueOf4 == null) {
                    lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString2, map));
                }
                osList2.V(i2, lValueOf4.longValue());
                i2++;
                nativePtr = nativePtr;
            }
            j = nativePtr;
        }
        OsList osList3 = new OsList(tableN1.v(jCreateRow), aVar.n);
        W<FastPassNonStandardAvailableFacility> availableFacilityList = fastPassNonStandardV3.getAvailableFacilityList();
        if (availableFacilityList == null || availableFacilityList.size() != osList3.Y()) {
            osList3.K();
            if (availableFacilityList != null) {
                for (FastPassNonStandardAvailableFacility fastPassNonStandardAvailableFacility : availableFacilityList) {
                    Long lValueOf5 = map.get(fastPassNonStandardAvailableFacility);
                    if (lValueOf5 == null) {
                        lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardAvailableFacilityRealmProxy.ln(m, fastPassNonStandardAvailableFacility, map));
                    }
                    osList3.k(lValueOf5.longValue());
                }
            }
        } else {
            int size3 = availableFacilityList.size();
            for (int i3 = 0; i3 < size3; i3++) {
                FastPassNonStandardAvailableFacility fastPassNonStandardAvailableFacility2 = availableFacilityList.get(i3);
                Long lValueOf6 = map.get(fastPassNonStandardAvailableFacility2);
                if (lValueOf6 == null) {
                    lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardAvailableFacilityRealmProxy.ln(m, fastPassNonStandardAvailableFacility2, map));
                }
                osList3.V(i3, lValueOf6.longValue());
            }
        }
        String caution = fastPassNonStandardV3.getCaution();
        if (caution != null) {
            j2 = j;
            Table.nativeSetString(j2, aVar.o, jCreateRow, caution, false);
        } else {
            j2 = j;
            Table.nativeSetNull(j2, aVar.o, jCreateRow, false);
        }
        String imageUrl = fastPassNonStandardV3.getImageUrl();
        if (imageUrl != null) {
            Table.nativeSetString(j2, aVar.p, jCreateRow, imageUrl, false);
        } else {
            Table.nativeSetNull(j2, aVar.p, jCreateRow, false);
        }
        Boolean isShowStartTime = fastPassNonStandardV3.getIsShowStartTime();
        if (isShowStartTime != null) {
            Table.nativeSetBoolean(j2, aVar.q, jCreateRow, isShowStartTime.booleanValue(), false);
        } else {
            Table.nativeSetNull(j2, aVar.q, jCreateRow, false);
        }
        String refundHtmlText = fastPassNonStandardV3.getRefundHtmlText();
        if (refundHtmlText != null) {
            Table.nativeSetString(j2, aVar.r, jCreateRow, refundHtmlText, false);
            return jCreateRow;
        }
        Table.nativeSetNull(j2, aVar.r, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void un(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        long j;
        long j2;
        long j3;
        Table tableN1 = m.n1(FastPassNonStandardV3.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FastPassNonStandardV3.class);
        while (it.hasNext()) {
            FastPassNonStandardV3 fastPassNonStandardV3 = (FastPassNonStandardV3) it.next();
            if (!map.containsKey(fastPassNonStandardV3)) {
                if ((fastPassNonStandardV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassNonStandardV3)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) fastPassNonStandardV3;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(fastPassNonStandardV3, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(fastPassNonStandardV3, Long.valueOf(jCreateRow));
                Date startDateTime = fastPassNonStandardV3.getStartDateTime();
                if (startDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startDateTime.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                Date endDateTime = fastPassNonStandardV3.getEndDateTime();
                if (endDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endDateTime.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String bookingId = fastPassNonStandardV3.getBookingId();
                if (bookingId != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, bookingId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                Date returnStartDate = fastPassNonStandardV3.getReturnStartDate();
                if (returnStartDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, returnStartDate.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                Date returnEndDate = fastPassNonStandardV3.getReturnEndDate();
                if (returnEndDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.i, jCreateRow, returnEndDate.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
                }
                String fastPassNonStandardTypeValue = fastPassNonStandardV3.getFastPassNonStandardTypeValue();
                if (fastPassNonStandardTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, fastPassNonStandardTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
                }
                Table.nativeSetLong(nativePtr, aVar.k, jCreateRow, fastPassNonStandardV3.getUsesAllowed(), false);
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.l);
                W<FastPassNonStandardEntitlementV3> entitlements = fastPassNonStandardV3.getEntitlements();
                if (entitlements == null || entitlements.size() != osList.Y()) {
                    osList.K();
                    if (entitlements != null) {
                        for (FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV3 : entitlements) {
                            Long lValueOf = map.get(fastPassNonStandardEntitlementV3);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardEntitlementV3RealmProxy.pn(m, fastPassNonStandardEntitlementV3, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int i = 0;
                    for (int size = entitlements.size(); i < size; size = size) {
                        FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV4 = entitlements.get(i);
                        Long lValueOf2 = map.get(fastPassNonStandardEntitlementV4);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardEntitlementV3RealmProxy.pn(m, fastPassNonStandardEntitlementV4, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                        i++;
                    }
                }
                OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.m);
                W<RealmString> availableFacilityCodeList = fastPassNonStandardV3.getAvailableFacilityCodeList();
                if (availableFacilityCodeList == null || availableFacilityCodeList.size() != osList2.Y()) {
                    j = nativePtr;
                    osList2.K();
                    if (availableFacilityCodeList != null) {
                        for (RealmString realmString : availableFacilityCodeList) {
                            Long lValueOf3 = map.get(realmString);
                            if (lValueOf3 == null) {
                                lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString, map));
                            }
                            osList2.k(lValueOf3.longValue());
                        }
                    }
                } else {
                    int size2 = availableFacilityCodeList.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        RealmString realmString2 = availableFacilityCodeList.get(i2);
                        Long lValueOf4 = map.get(realmString2);
                        if (lValueOf4 == null) {
                            lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString2, map));
                        }
                        osList2.V(i2, lValueOf4.longValue());
                        i2++;
                        size2 = size2;
                        nativePtr = nativePtr;
                    }
                    j = nativePtr;
                }
                OsList osList3 = new OsList(tableN1.v(jCreateRow), aVar.n);
                W<FastPassNonStandardAvailableFacility> availableFacilityList = fastPassNonStandardV3.getAvailableFacilityList();
                if (availableFacilityList == null || availableFacilityList.size() != osList3.Y()) {
                    j2 = jCreateRow;
                    osList3.K();
                    if (availableFacilityList != null) {
                        for (FastPassNonStandardAvailableFacility fastPassNonStandardAvailableFacility : availableFacilityList) {
                            Long lValueOf5 = map.get(fastPassNonStandardAvailableFacility);
                            if (lValueOf5 == null) {
                                lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardAvailableFacilityRealmProxy.ln(m, fastPassNonStandardAvailableFacility, map));
                            }
                            osList3.k(lValueOf5.longValue());
                        }
                    }
                } else {
                    int size3 = availableFacilityList.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        FastPassNonStandardAvailableFacility fastPassNonStandardAvailableFacility2 = availableFacilityList.get(i3);
                        Long lValueOf6 = map.get(fastPassNonStandardAvailableFacility2);
                        if (lValueOf6 == null) {
                            lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardAvailableFacilityRealmProxy.ln(m, fastPassNonStandardAvailableFacility2, map));
                        }
                        osList3.V(i3, lValueOf6.longValue());
                        i3++;
                        availableFacilityList = availableFacilityList;
                        size3 = size3;
                        jCreateRow = jCreateRow;
                    }
                    j2 = jCreateRow;
                }
                String caution = fastPassNonStandardV3.getCaution();
                if (caution != null) {
                    nativePtr = j;
                    j3 = j2;
                    Table.nativeSetString(nativePtr, aVar.o, j3, caution, false);
                } else {
                    nativePtr = j;
                    j3 = j2;
                    Table.nativeSetNull(nativePtr, aVar.o, j3, false);
                }
                String imageUrl = fastPassNonStandardV3.getImageUrl();
                if (imageUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.p, j3, imageUrl, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.p, j3, false);
                }
                Boolean isShowStartTime = fastPassNonStandardV3.getIsShowStartTime();
                if (isShowStartTime != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.q, j3, isShowStartTime.booleanValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.q, j3, false);
                }
                String refundHtmlText = fastPassNonStandardV3.getRefundHtmlText();
                if (refundHtmlText != null) {
                    Table.nativeSetString(nativePtr, aVar.r, j3, refundHtmlText, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.r, j3, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardV3RealmProxy vn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(FastPassNonStandardV3.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardV3RealmProxy jp_tokyodisneyresort_portalapp_domain_data_fastpassnonstandardv3realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardV3RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_fastpassnonstandardv3realmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3, io.realm.InterfaceC1516g2
    /* JADX INFO: renamed from: A0 */
    public String getImageUrl() {
        this.p.e().i();
        return this.p.f().O(this.o.p);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3, io.realm.InterfaceC1516g2
    /* JADX INFO: renamed from: A7 */
    public W<FastPassNonStandardAvailableFacility> getAvailableFacilityList() {
        this.p.e().i();
        W<FastPassNonStandardAvailableFacility> w = this.s;
        if (w != null) {
            return w;
        }
        W<FastPassNonStandardAvailableFacility> w2 = new W<>(FastPassNonStandardAvailableFacility.class, this.p.f().G(this.o.n), this.p.e());
        this.s = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3, io.realm.InterfaceC1516g2
    /* JADX INFO: renamed from: Bm */
    public Date getReturnEndDate() {
        this.p.e().i();
        if (this.p.f().k(this.o.i)) {
            return null;
        }
        return this.p.f().H(this.o.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3, io.realm.InterfaceC1516g2
    /* JADX INFO: renamed from: D8 */
    public Date getReturnStartDate() {
        this.p.e().i();
        if (this.p.f().k(this.o.h)) {
            return null;
        }
        return this.p.f().H(this.o.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3, io.realm.InterfaceC1516g2
    public void G(String str) {
        if (!this.p.g()) {
            this.p.e().i();
            if (str == null) {
                this.p.f().n(this.o.o);
                return;
            } else {
                this.p.f().a(this.o.o, str);
                return;
            }
        }
        if (this.p.c()) {
            io.realm.internal.q qVarF = this.p.f();
            if (str == null) {
                qVarF.b().N(this.o.o, qVarF.T(), true);
            } else {
                qVarF.b().O(this.o.o, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3, io.realm.InterfaceC1516g2
    /* JADX INFO: renamed from: J */
    public String getCaution() {
        this.p.e().i();
        return this.p.f().O(this.o.o);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3, io.realm.InterfaceC1516g2
    public void K0(String str) {
        if (!this.p.g()) {
            this.p.e().i();
            if (str == null) {
                this.p.f().n(this.o.p);
                return;
            } else {
                this.p.f().a(this.o.p, str);
                return;
            }
        }
        if (this.p.c()) {
            io.realm.internal.q qVarF = this.p.f();
            if (str == null) {
                qVarF.b().N(this.o.p, qVarF.T(), true);
            } else {
                qVarF.b().O(this.o.p, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.p != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.o = (a) dVar.c();
        J<FastPassNonStandardV3> j = new J<>(this);
        this.p = j;
        j.m(dVar.e());
        this.p.n(dVar.f());
        this.p.j(dVar.b());
        this.p.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3, io.realm.InterfaceC1516g2
    public void Qe(String str) {
        if (!this.p.g()) {
            this.p.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'fastPassNonStandardTypeValue' to null.");
            }
            this.p.f().a(this.o.j, str);
            return;
        }
        if (this.p.c()) {
            io.realm.internal.q qVarF = this.p.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'fastPassNonStandardTypeValue' to null.");
            }
            qVarF.b().O(this.o.j, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3, io.realm.InterfaceC1516g2
    /* JADX INFO: renamed from: Qg */
    public String getRefundHtmlText() {
        this.p.e().i();
        return this.p.f().O(this.o.r);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3, io.realm.InterfaceC1516g2
    public void R3(W<FastPassNonStandardEntitlementV3> w) {
        int i = 0;
        if (this.p.g()) {
            if (!this.p.c() || this.p.d().contains("entitlements")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.p.e();
                W<FastPassNonStandardEntitlementV3> w2 = new W<>();
                for (FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV3 : w) {
                    if (fastPassNonStandardEntitlementV3 == null || AbstractC1490c0.Wm(fastPassNonStandardEntitlementV3)) {
                        w2.add(fastPassNonStandardEntitlementV3);
                    } else {
                        w2.add((FastPassNonStandardEntitlementV3) m.Z0(fastPassNonStandardEntitlementV3, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.p.e().i();
        OsList osListG = this.p.f().G(this.o.l);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (FastPassNonStandardEntitlementV3) w.get(i);
                this.p.b(z);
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
            Z z2 = (FastPassNonStandardEntitlementV3) w.get(i);
            this.p.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3, io.realm.InterfaceC1516g2
    /* JADX INFO: renamed from: Tc */
    public int getUsesAllowed() {
        this.p.e().i();
        return (int) this.p.f().E(this.o.k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3, io.realm.InterfaceC1516g2
    public void Vh(W<FastPassNonStandardAvailableFacility> w) {
        int i = 0;
        if (this.p.g()) {
            if (!this.p.c() || this.p.d().contains("availableFacilityList")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.p.e();
                W<FastPassNonStandardAvailableFacility> w2 = new W<>();
                for (FastPassNonStandardAvailableFacility fastPassNonStandardAvailableFacility : w) {
                    if (fastPassNonStandardAvailableFacility == null || AbstractC1490c0.Wm(fastPassNonStandardAvailableFacility)) {
                        w2.add(fastPassNonStandardAvailableFacility);
                    } else {
                        w2.add((FastPassNonStandardAvailableFacility) m.Z0(fastPassNonStandardAvailableFacility, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.p.e().i();
        OsList osListG = this.p.f().G(this.o.n);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (FastPassNonStandardAvailableFacility) w.get(i);
                this.p.b(z);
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
            Z z2 = (FastPassNonStandardAvailableFacility) w.get(i);
            this.p.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3, io.realm.InterfaceC1516g2
    public void Y2(Date date) {
        if (!this.p.g()) {
            this.p.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'endDateTime' to null.");
            }
            this.p.f().t(this.o.f, date);
            return;
        }
        if (this.p.c()) {
            io.realm.internal.q qVarF = this.p.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'endDateTime' to null.");
            }
            qVarF.b().J(this.o.f, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3, io.realm.InterfaceC1516g2
    /* JADX INFO: renamed from: Z2 */
    public String getBookingId() {
        this.p.e().i();
        return this.p.f().O(this.o.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3, io.realm.InterfaceC1516g2
    public void Zf(int i) {
        if (!this.p.g()) {
            this.p.e().i();
            this.p.f().j(this.o.k, i);
        } else if (this.p.c()) {
            io.realm.internal.q qVarF = this.p.f();
            qVarF.b().M(this.o.k, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3, io.realm.InterfaceC1516g2
    /* JADX INFO: renamed from: a3 */
    public W<FastPassNonStandardEntitlementV3> getEntitlements() {
        this.p.e().i();
        W<FastPassNonStandardEntitlementV3> w = this.q;
        if (w != null) {
            return w;
        }
        W<FastPassNonStandardEntitlementV3> w2 = new W<>(FastPassNonStandardEntitlementV3.class, this.p.f().G(this.o.l), this.p.e());
        this.q = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3, io.realm.InterfaceC1516g2
    public void bm(Date date) {
        if (!this.p.g()) {
            this.p.e().i();
            if (date == null) {
                this.p.f().n(this.o.i);
                return;
            } else {
                this.p.f().t(this.o.i, date);
                return;
            }
        }
        if (this.p.c()) {
            io.realm.internal.q qVarF = this.p.f();
            if (date == null) {
                qVarF.b().N(this.o.i, qVarF.T(), true);
            } else {
                qVarF.b().J(this.o.i, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3, io.realm.InterfaceC1516g2
    public void c3(String str) {
        if (!this.p.g()) {
            this.p.e().i();
            if (str == null) {
                this.p.f().n(this.o.g);
                return;
            } else {
                this.p.f().a(this.o.g, str);
                return;
            }
        }
        if (this.p.c()) {
            io.realm.internal.q qVarF = this.p.f();
            if (str == null) {
                qVarF.b().N(this.o.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.o.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3, io.realm.InterfaceC1516g2
    public void ce(W<RealmString> w) {
        int i = 0;
        if (this.p.g()) {
            if (!this.p.c() || this.p.d().contains("availableFacilityCodeList")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.p.e();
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
        this.p.e().i();
        OsList osListG = this.p.f().G(this.o.m);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.p.b(z);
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
            this.p.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3, io.realm.InterfaceC1516g2
    /* JADX INFO: renamed from: db */
    public Boolean getIsShowStartTime() {
        this.p.e().i();
        if (this.p.f().k(this.o.q)) {
            return null;
        }
        return Boolean.valueOf(this.p.f().D(this.o.q));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3, io.realm.InterfaceC1516g2
    /* JADX INFO: renamed from: f4 */
    public Date getStartDateTime() {
        this.p.e().i();
        return this.p.f().H(this.o.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3, io.realm.InterfaceC1516g2
    /* JADX INFO: renamed from: fk */
    public W<RealmString> getAvailableFacilityCodeList() {
        this.p.e().i();
        W<RealmString> w = this.r;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.p.f().G(this.o.m), this.p.e());
        this.r = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3, io.realm.InterfaceC1516g2
    public void g4(Date date) {
        if (!this.p.g()) {
            this.p.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startDateTime' to null.");
            }
            this.p.f().t(this.o.e, date);
            return;
        }
        if (this.p.c()) {
            io.realm.internal.q qVarF = this.p.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startDateTime' to null.");
            }
            qVarF.b().J(this.o.e, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3, io.realm.InterfaceC1516g2
    public void hk(Date date) {
        if (!this.p.g()) {
            this.p.e().i();
            if (date == null) {
                this.p.f().n(this.o.h);
                return;
            } else {
                this.p.f().t(this.o.h, date);
                return;
            }
        }
        if (this.p.c()) {
            io.realm.internal.q qVarF = this.p.f();
            if (date == null) {
                qVarF.b().N(this.o.h, qVarF.T(), true);
            } else {
                qVarF.b().J(this.o.h, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3, io.realm.InterfaceC1516g2
    public void o7(String str) {
        if (!this.p.g()) {
            this.p.e().i();
            if (str == null) {
                this.p.f().n(this.o.r);
                return;
            } else {
                this.p.f().a(this.o.r, str);
                return;
            }
        }
        if (this.p.c()) {
            io.realm.internal.q qVarF = this.p.f();
            if (str == null) {
                qVarF.b().N(this.o.r, qVarF.T(), true);
            } else {
                qVarF.b().O(this.o.r, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3, io.realm.InterfaceC1516g2
    public void te(Boolean bool) {
        if (!this.p.g()) {
            this.p.e().i();
            if (bool == null) {
                this.p.f().n(this.o.q);
                return;
            } else {
                this.p.f().x(this.o.q, bool.booleanValue());
                return;
            }
        }
        if (this.p.c()) {
            io.realm.internal.q qVarF = this.p.f();
            if (bool == null) {
                qVarF.b().N(this.o.q, qVarF.T(), true);
            } else {
                qVarF.b().I(this.o.q, qVarF.T(), bool.booleanValue(), true);
            }
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.p;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3, io.realm.InterfaceC1516g2
    /* JADX INFO: renamed from: y3 */
    public Date getEndDateTime() {
        this.p.e().i();
        return this.p.f().H(this.o.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3, io.realm.InterfaceC1516g2
    /* JADX INFO: renamed from: yc */
    public String getFastPassNonStandardTypeValue() {
        this.p.e().i();
        return this.p.f().O(this.o.j);
    }
}
