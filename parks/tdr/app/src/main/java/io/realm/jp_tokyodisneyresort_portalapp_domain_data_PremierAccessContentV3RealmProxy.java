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
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessAvailableFacility;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessEntitlementV2;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_PremierAccessContentV3RealmProxy extends PremierAccessContentV3 implements io.realm.internal.o, InterfaceC1560k3 {
    private static final OsObjectSchemaInfo w = tn();
    private a t;
    private J<PremierAccessContentV3> u;
    private W<PremierAccessEntitlementV2> v;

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
        long s;
        long t;
        long u;
        long v;
        long w;

        a(OsSchemaInfo osSchemaInfo) {
            super(19);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PremierAccessContentV3");
            this.e = a("startDateTime", "startDateTime", osObjectSchemaInfoB);
            this.f = a("endDateTime", "endDateTime", osObjectSchemaInfoB);
            this.g = a("bookingId", "bookingId", osObjectSchemaInfoB);
            this.h = a("operationalDate", "operationalDate", osObjectSchemaInfoB);
            this.i = a("showStartDateTime", "showStartDateTime", osObjectSchemaInfoB);
            this.j = a("showEndDateTime", "showEndDateTime", osObjectSchemaInfoB);
            this.k = a("premierAccessShowSeatTypeValue", "premierAccessShowSeatTypeValue", osObjectSchemaInfoB);
            this.l = a("seatAmount", "seatAmount", osObjectSchemaInfoB);
            this.m = a("ticketUseSeatAmount", "ticketUseSeatAmount", osObjectSchemaInfoB);
            this.n = a("additionalSeatAmount", "additionalSeatAmount", osObjectSchemaInfoB);
            this.o = a("entitlements", "entitlements", osObjectSchemaInfoB);
            this.p = a("availableFacility", "availableFacility", osObjectSchemaInfoB);
            this.q = a("caution", "caution", osObjectSchemaInfoB);
            this.r = a("imageUrl", "imageUrl", osObjectSchemaInfoB);
            this.s = a("premierAccessAreaName", "premierAccessAreaName", osObjectSchemaInfoB);
            this.t = a("premierAccessAreaAllImageUrl", "premierAccessAreaAllImageUrl", osObjectSchemaInfoB);
            this.u = a("premierAccessAreaDetailImageUrl", "premierAccessAreaDetailImageUrl", osObjectSchemaInfoB);
            this.v = a("premierAccessAreaLatitude", "premierAccessAreaLatitude", osObjectSchemaInfoB);
            this.w = a("premierAccessAreaLongitude", "premierAccessAreaLongitude", osObjectSchemaInfoB);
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
            aVar2.s = aVar.s;
            aVar2.t = aVar.t;
            aVar2.u = aVar.u;
            aVar2.v = aVar.v;
            aVar2.w = aVar.w;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_PremierAccessContentV3RealmProxy() {
        this.u.k();
    }

    public static PremierAccessContentV3 pn(M m, a aVar, PremierAccessContentV3 premierAccessContentV3, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(premierAccessContentV3);
        if (z3 != null) {
            return (PremierAccessContentV3) z3;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(PremierAccessContentV3.class), set);
        osObjectBuilder.d1(aVar.e, premierAccessContentV3.getStartDateTime());
        osObjectBuilder.d1(aVar.f, premierAccessContentV3.getEndDateTime());
        osObjectBuilder.n1(aVar.g, premierAccessContentV3.getBookingId());
        osObjectBuilder.d1(aVar.h, premierAccessContentV3.getOperationalDate());
        osObjectBuilder.d1(aVar.i, premierAccessContentV3.getShowStartDateTime());
        osObjectBuilder.d1(aVar.j, premierAccessContentV3.getShowEndDateTime());
        osObjectBuilder.n1(aVar.k, premierAccessContentV3.getPremierAccessShowSeatTypeValue());
        osObjectBuilder.h1(aVar.l, premierAccessContentV3.getSeatAmount());
        osObjectBuilder.h1(aVar.m, premierAccessContentV3.getTicketUseSeatAmount());
        osObjectBuilder.h1(aVar.n, premierAccessContentV3.getAdditionalSeatAmount());
        osObjectBuilder.n1(aVar.q, premierAccessContentV3.getCaution());
        osObjectBuilder.n1(aVar.r, premierAccessContentV3.getImageUrl());
        osObjectBuilder.n1(aVar.s, premierAccessContentV3.getPremierAccessAreaName());
        osObjectBuilder.n1(aVar.t, premierAccessContentV3.getPremierAccessAreaAllImageUrl());
        osObjectBuilder.n1(aVar.u, premierAccessContentV3.getPremierAccessAreaDetailImageUrl());
        osObjectBuilder.n1(aVar.v, premierAccessContentV3.getPremierAccessAreaLatitude());
        osObjectBuilder.n1(aVar.w, premierAccessContentV3.getPremierAccessAreaLongitude());
        jp_tokyodisneyresort_portalapp_domain_data_PremierAccessContentV3RealmProxy jp_tokyodisneyresort_portalapp_domain_data_premieraccesscontentv3realmproxyZn = zn(m, osObjectBuilder.o1());
        map.put(premierAccessContentV3, jp_tokyodisneyresort_portalapp_domain_data_premieraccesscontentv3realmproxyZn);
        W<PremierAccessEntitlementV2> entitlements = premierAccessContentV3.getEntitlements();
        if (entitlements != null) {
            W<PremierAccessEntitlementV2> entitlements2 = jp_tokyodisneyresort_portalapp_domain_data_premieraccesscontentv3realmproxyZn.getEntitlements();
            entitlements2.clear();
            int i = 0;
            while (i < entitlements.size()) {
                PremierAccessEntitlementV2 premierAccessEntitlementV2 = entitlements.get(i);
                PremierAccessEntitlementV2 premierAccessEntitlementV3 = (PremierAccessEntitlementV2) map.get(premierAccessEntitlementV2);
                if (premierAccessEntitlementV3 != null) {
                    entitlements2.add(premierAccessEntitlementV3);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    M m3 = m;
                    boolean z8 = z;
                    Map<Z, io.realm.internal.o> map3 = map;
                    Set<EnumC1610u> set3 = set;
                    PremierAccessEntitlementV2 premierAccessEntitlementV2En = jp_tokyodisneyresort_portalapp_domain_data_PremierAccessEntitlementV2RealmProxy.en(m3, (jp_tokyodisneyresort_portalapp_domain_data_PremierAccessEntitlementV2RealmProxy.a) m.Y().h(PremierAccessEntitlementV2.class), premierAccessEntitlementV2, z8, map3, set3);
                    m2 = m3;
                    z2 = z8;
                    map2 = map3;
                    set2 = set3;
                    entitlements2.add(premierAccessEntitlementV2En);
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
        PremierAccessAvailableFacility availableFacility = premierAccessContentV3.getAvailableFacility();
        if (availableFacility == null) {
            jp_tokyodisneyresort_portalapp_domain_data_premieraccesscontentv3realmproxyZn.Dh(null);
            return jp_tokyodisneyresort_portalapp_domain_data_premieraccesscontentv3realmproxyZn;
        }
        PremierAccessAvailableFacility premierAccessAvailableFacility = (PremierAccessAvailableFacility) map4.get(availableFacility);
        if (premierAccessAvailableFacility != null) {
            jp_tokyodisneyresort_portalapp_domain_data_premieraccesscontentv3realmproxyZn.Dh(premierAccessAvailableFacility);
            return jp_tokyodisneyresort_portalapp_domain_data_premieraccesscontentv3realmproxyZn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_premieraccesscontentv3realmproxyZn.Dh(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessAvailableFacilityRealmProxy.cn(m4, (jp_tokyodisneyresort_portalapp_domain_data_PremierAccessAvailableFacilityRealmProxy.a) m4.Y().h(PremierAccessAvailableFacility.class), availableFacility, z9, map4, set4));
        return jp_tokyodisneyresort_portalapp_domain_data_premieraccesscontentv3realmproxyZn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PremierAccessContentV3 qn(M m, a aVar, PremierAccessContentV3 premierAccessContentV3, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((premierAccessContentV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessContentV3)) {
            io.realm.internal.o oVar = (io.realm.internal.o) premierAccessContentV3;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return premierAccessContentV3;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(premierAccessContentV3);
        return z2 != null ? (PremierAccessContentV3) z2 : pn(m, aVar, premierAccessContentV3, z, map, set);
    }

    public static a rn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PremierAccessContentV3 sn(PremierAccessContentV3 premierAccessContentV3, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PremierAccessContentV3 premierAccessContentV4;
        if (i > i2 || premierAccessContentV3 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(premierAccessContentV3);
        if (aVar == null) {
            premierAccessContentV4 = new PremierAccessContentV3();
            map.put(premierAccessContentV3, new io.realm.internal.o.a<>(i, premierAccessContentV4));
        } else {
            if (i >= aVar.a) {
                return (PremierAccessContentV3) aVar.b;
            }
            PremierAccessContentV3 premierAccessContentV5 = (PremierAccessContentV3) aVar.b;
            aVar.a = i;
            premierAccessContentV4 = premierAccessContentV5;
        }
        premierAccessContentV4.g4(premierAccessContentV3.getStartDateTime());
        premierAccessContentV4.Y2(premierAccessContentV3.getEndDateTime());
        premierAccessContentV4.c3(premierAccessContentV3.getBookingId());
        premierAccessContentV4.l4(premierAccessContentV3.getOperationalDate());
        premierAccessContentV4.V8(premierAccessContentV3.getShowStartDateTime());
        premierAccessContentV4.Ma(premierAccessContentV3.getShowEndDateTime());
        premierAccessContentV4.Rb(premierAccessContentV3.getPremierAccessShowSeatTypeValue());
        premierAccessContentV4.g3(premierAccessContentV3.getSeatAmount());
        premierAccessContentV4.u3(premierAccessContentV3.getTicketUseSeatAmount());
        premierAccessContentV4.G3(premierAccessContentV3.getAdditionalSeatAmount());
        if (i == i2) {
            premierAccessContentV4.R3(null);
        } else {
            W<PremierAccessEntitlementV2> entitlements = premierAccessContentV3.getEntitlements();
            W<PremierAccessEntitlementV2> w2 = new W<>();
            premierAccessContentV4.R3(w2);
            int i3 = i + 1;
            int size = entitlements.size();
            for (int i4 = 0; i4 < size; i4++) {
                w2.add(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessEntitlementV2RealmProxy.gn(entitlements.get(i4), i3, i2, map));
            }
        }
        premierAccessContentV4.Dh(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessAvailableFacilityRealmProxy.en(premierAccessContentV3.getAvailableFacility(), i + 1, i2, map));
        premierAccessContentV4.G(premierAccessContentV3.getCaution());
        premierAccessContentV4.K0(premierAccessContentV3.getImageUrl());
        premierAccessContentV4.o9(premierAccessContentV3.getPremierAccessAreaName());
        premierAccessContentV4.Yc(premierAccessContentV3.getPremierAccessAreaAllImageUrl());
        premierAccessContentV4.Zb(premierAccessContentV3.getPremierAccessAreaDetailImageUrl());
        premierAccessContentV4.fl(premierAccessContentV3.getPremierAccessAreaLatitude());
        premierAccessContentV4.O9(premierAccessContentV3.getPremierAccessAreaLongitude());
        return premierAccessContentV4;
    }

    private static OsObjectSchemaInfo tn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PremierAccessContentV3", false, 19, 0);
        RealmFieldType realmFieldType = RealmFieldType.DATE;
        bVar.b("", "startDateTime", realmFieldType, false, false, true);
        bVar.b("", "endDateTime", realmFieldType, false, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.STRING;
        bVar.b("", "bookingId", realmFieldType2, false, false, false);
        bVar.b("", "operationalDate", realmFieldType, false, false, true);
        bVar.b("", "showStartDateTime", realmFieldType, false, false, false);
        bVar.b("", "showEndDateTime", realmFieldType, false, false, false);
        bVar.b("", "premierAccessShowSeatTypeValue", realmFieldType2, false, false, false);
        RealmFieldType realmFieldType3 = RealmFieldType.INTEGER;
        bVar.b("", "seatAmount", realmFieldType3, false, false, false);
        bVar.b("", "ticketUseSeatAmount", realmFieldType3, false, false, false);
        bVar.b("", "additionalSeatAmount", realmFieldType3, false, false, false);
        bVar.a("", "entitlements", RealmFieldType.LIST, "PremierAccessEntitlementV2");
        bVar.a("", "availableFacility", RealmFieldType.OBJECT, "PremierAccessAvailableFacility");
        bVar.b("", "caution", realmFieldType2, false, false, false);
        bVar.b("", "imageUrl", realmFieldType2, false, false, false);
        bVar.b("", "premierAccessAreaName", realmFieldType2, false, false, false);
        bVar.b("", "premierAccessAreaAllImageUrl", realmFieldType2, false, false, false);
        bVar.b("", "premierAccessAreaDetailImageUrl", realmFieldType2, false, false, false);
        bVar.b("", "premierAccessAreaLatitude", realmFieldType2, false, false, false);
        bVar.b("", "premierAccessAreaLongitude", realmFieldType2, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo un() {
        return w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long vn(M m, PremierAccessContentV3 premierAccessContentV3, Map<Z, Long> map) {
        if ((premierAccessContentV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessContentV3)) {
            io.realm.internal.o oVar = (io.realm.internal.o) premierAccessContentV3;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PremierAccessContentV3.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PremierAccessContentV3.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(premierAccessContentV3, Long.valueOf(jCreateRow));
        Date startDateTime = premierAccessContentV3.getStartDateTime();
        if (startDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startDateTime.getTime(), false);
        }
        Date endDateTime = premierAccessContentV3.getEndDateTime();
        if (endDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endDateTime.getTime(), false);
        }
        String bookingId = premierAccessContentV3.getBookingId();
        if (bookingId != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, bookingId, false);
        }
        Date operationalDate = premierAccessContentV3.getOperationalDate();
        if (operationalDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, operationalDate.getTime(), false);
        }
        Date showStartDateTime = premierAccessContentV3.getShowStartDateTime();
        if (showStartDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.i, jCreateRow, showStartDateTime.getTime(), false);
        }
        Date showEndDateTime = premierAccessContentV3.getShowEndDateTime();
        if (showEndDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.j, jCreateRow, showEndDateTime.getTime(), false);
        }
        String premierAccessShowSeatTypeValue = premierAccessContentV3.getPremierAccessShowSeatTypeValue();
        if (premierAccessShowSeatTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.k, jCreateRow, premierAccessShowSeatTypeValue, false);
        }
        Integer seatAmount = premierAccessContentV3.getSeatAmount();
        if (seatAmount != null) {
            Table.nativeSetLong(nativePtr, aVar.l, jCreateRow, seatAmount.longValue(), false);
        }
        Integer ticketUseSeatAmount = premierAccessContentV3.getTicketUseSeatAmount();
        if (ticketUseSeatAmount != null) {
            Table.nativeSetLong(nativePtr, aVar.m, jCreateRow, ticketUseSeatAmount.longValue(), false);
        }
        Integer additionalSeatAmount = premierAccessContentV3.getAdditionalSeatAmount();
        if (additionalSeatAmount != null) {
            Table.nativeSetLong(nativePtr, aVar.n, jCreateRow, additionalSeatAmount.longValue(), false);
        }
        W<PremierAccessEntitlementV2> entitlements = premierAccessContentV3.getEntitlements();
        if (entitlements != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.o);
            for (PremierAccessEntitlementV2 premierAccessEntitlementV2 : entitlements) {
                Long lValueOf = map.get(premierAccessEntitlementV2);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessEntitlementV2RealmProxy.jn(m, premierAccessEntitlementV2, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        PremierAccessAvailableFacility availableFacility = premierAccessContentV3.getAvailableFacility();
        if (availableFacility != null) {
            Long lValueOf2 = map.get(availableFacility);
            if (lValueOf2 == null) {
                lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessAvailableFacilityRealmProxy.hn(m, availableFacility, map));
            }
            Table.nativeSetLink(nativePtr, aVar.p, jCreateRow, lValueOf2.longValue(), false);
        }
        String caution = premierAccessContentV3.getCaution();
        if (caution != null) {
            Table.nativeSetString(nativePtr, aVar.q, jCreateRow, caution, false);
        }
        String imageUrl = premierAccessContentV3.getImageUrl();
        if (imageUrl != null) {
            Table.nativeSetString(nativePtr, aVar.r, jCreateRow, imageUrl, false);
        }
        String premierAccessAreaName = premierAccessContentV3.getPremierAccessAreaName();
        if (premierAccessAreaName != null) {
            Table.nativeSetString(nativePtr, aVar.s, jCreateRow, premierAccessAreaName, false);
        }
        String premierAccessAreaAllImageUrl = premierAccessContentV3.getPremierAccessAreaAllImageUrl();
        if (premierAccessAreaAllImageUrl != null) {
            Table.nativeSetString(nativePtr, aVar.t, jCreateRow, premierAccessAreaAllImageUrl, false);
        }
        String premierAccessAreaDetailImageUrl = premierAccessContentV3.getPremierAccessAreaDetailImageUrl();
        if (premierAccessAreaDetailImageUrl != null) {
            Table.nativeSetString(nativePtr, aVar.u, jCreateRow, premierAccessAreaDetailImageUrl, false);
        }
        String premierAccessAreaLatitude = premierAccessContentV3.getPremierAccessAreaLatitude();
        if (premierAccessAreaLatitude != null) {
            Table.nativeSetString(nativePtr, aVar.v, jCreateRow, premierAccessAreaLatitude, false);
        }
        String premierAccessAreaLongitude = premierAccessContentV3.getPremierAccessAreaLongitude();
        if (premierAccessAreaLongitude != null) {
            Table.nativeSetString(nativePtr, aVar.w, jCreateRow, premierAccessAreaLongitude, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void wn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PremierAccessContentV3.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PremierAccessContentV3.class);
        while (it.hasNext()) {
            PremierAccessContentV3 premierAccessContentV3 = (PremierAccessContentV3) it.next();
            if (!map.containsKey(premierAccessContentV3)) {
                if ((premierAccessContentV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessContentV3)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) premierAccessContentV3;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(premierAccessContentV3, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(premierAccessContentV3, Long.valueOf(jCreateRow));
                Date startDateTime = premierAccessContentV3.getStartDateTime();
                if (startDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startDateTime.getTime(), false);
                }
                Date endDateTime = premierAccessContentV3.getEndDateTime();
                if (endDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endDateTime.getTime(), false);
                }
                String bookingId = premierAccessContentV3.getBookingId();
                if (bookingId != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, bookingId, false);
                }
                Date operationalDate = premierAccessContentV3.getOperationalDate();
                if (operationalDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, operationalDate.getTime(), false);
                }
                Date showStartDateTime = premierAccessContentV3.getShowStartDateTime();
                if (showStartDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.i, jCreateRow, showStartDateTime.getTime(), false);
                }
                Date showEndDateTime = premierAccessContentV3.getShowEndDateTime();
                if (showEndDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.j, jCreateRow, showEndDateTime.getTime(), false);
                }
                String premierAccessShowSeatTypeValue = premierAccessContentV3.getPremierAccessShowSeatTypeValue();
                if (premierAccessShowSeatTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.k, jCreateRow, premierAccessShowSeatTypeValue, false);
                }
                Integer seatAmount = premierAccessContentV3.getSeatAmount();
                if (seatAmount != null) {
                    Table.nativeSetLong(nativePtr, aVar.l, jCreateRow, seatAmount.longValue(), false);
                }
                Integer ticketUseSeatAmount = premierAccessContentV3.getTicketUseSeatAmount();
                if (ticketUseSeatAmount != null) {
                    Table.nativeSetLong(nativePtr, aVar.m, jCreateRow, ticketUseSeatAmount.longValue(), false);
                }
                Integer additionalSeatAmount = premierAccessContentV3.getAdditionalSeatAmount();
                if (additionalSeatAmount != null) {
                    Table.nativeSetLong(nativePtr, aVar.n, jCreateRow, additionalSeatAmount.longValue(), false);
                }
                W<PremierAccessEntitlementV2> entitlements = premierAccessContentV3.getEntitlements();
                if (entitlements != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.o);
                    for (PremierAccessEntitlementV2 premierAccessEntitlementV2 : entitlements) {
                        Long lValueOf = map.get(premierAccessEntitlementV2);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessEntitlementV2RealmProxy.jn(m, premierAccessEntitlementV2, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
                PremierAccessAvailableFacility availableFacility = premierAccessContentV3.getAvailableFacility();
                if (availableFacility != null) {
                    Long lValueOf2 = map.get(availableFacility);
                    if (lValueOf2 == null) {
                        lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessAvailableFacilityRealmProxy.hn(m, availableFacility, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.p, jCreateRow, lValueOf2.longValue(), false);
                }
                String caution = premierAccessContentV3.getCaution();
                if (caution != null) {
                    Table.nativeSetString(nativePtr, aVar.q, jCreateRow, caution, false);
                }
                String imageUrl = premierAccessContentV3.getImageUrl();
                if (imageUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.r, jCreateRow, imageUrl, false);
                }
                String premierAccessAreaName = premierAccessContentV3.getPremierAccessAreaName();
                if (premierAccessAreaName != null) {
                    Table.nativeSetString(nativePtr, aVar.s, jCreateRow, premierAccessAreaName, false);
                }
                String premierAccessAreaAllImageUrl = premierAccessContentV3.getPremierAccessAreaAllImageUrl();
                if (premierAccessAreaAllImageUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.t, jCreateRow, premierAccessAreaAllImageUrl, false);
                }
                String premierAccessAreaDetailImageUrl = premierAccessContentV3.getPremierAccessAreaDetailImageUrl();
                if (premierAccessAreaDetailImageUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.u, jCreateRow, premierAccessAreaDetailImageUrl, false);
                }
                String premierAccessAreaLatitude = premierAccessContentV3.getPremierAccessAreaLatitude();
                if (premierAccessAreaLatitude != null) {
                    Table.nativeSetString(nativePtr, aVar.v, jCreateRow, premierAccessAreaLatitude, false);
                }
                String premierAccessAreaLongitude = premierAccessContentV3.getPremierAccessAreaLongitude();
                if (premierAccessAreaLongitude != null) {
                    Table.nativeSetString(nativePtr, aVar.w, jCreateRow, premierAccessAreaLongitude, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long xn(M m, PremierAccessContentV3 premierAccessContentV3, Map<Z, Long> map) {
        if ((premierAccessContentV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessContentV3)) {
            io.realm.internal.o oVar = (io.realm.internal.o) premierAccessContentV3;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PremierAccessContentV3.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PremierAccessContentV3.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(premierAccessContentV3, Long.valueOf(jCreateRow));
        Date startDateTime = premierAccessContentV3.getStartDateTime();
        if (startDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startDateTime.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        Date endDateTime = premierAccessContentV3.getEndDateTime();
        if (endDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endDateTime.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String bookingId = premierAccessContentV3.getBookingId();
        if (bookingId != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, bookingId, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        Date operationalDate = premierAccessContentV3.getOperationalDate();
        if (operationalDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, operationalDate.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        Date showStartDateTime = premierAccessContentV3.getShowStartDateTime();
        if (showStartDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.i, jCreateRow, showStartDateTime.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        }
        Date showEndDateTime = premierAccessContentV3.getShowEndDateTime();
        if (showEndDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.j, jCreateRow, showEndDateTime.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
        }
        String premierAccessShowSeatTypeValue = premierAccessContentV3.getPremierAccessShowSeatTypeValue();
        if (premierAccessShowSeatTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.k, jCreateRow, premierAccessShowSeatTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
        }
        Integer seatAmount = premierAccessContentV3.getSeatAmount();
        if (seatAmount != null) {
            Table.nativeSetLong(nativePtr, aVar.l, jCreateRow, seatAmount.longValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.l, jCreateRow, false);
        }
        Integer ticketUseSeatAmount = premierAccessContentV3.getTicketUseSeatAmount();
        if (ticketUseSeatAmount != null) {
            Table.nativeSetLong(nativePtr, aVar.m, jCreateRow, ticketUseSeatAmount.longValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.m, jCreateRow, false);
        }
        Integer additionalSeatAmount = premierAccessContentV3.getAdditionalSeatAmount();
        if (additionalSeatAmount != null) {
            Table.nativeSetLong(nativePtr, aVar.n, jCreateRow, additionalSeatAmount.longValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.n, jCreateRow, false);
        }
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.o);
        W<PremierAccessEntitlementV2> entitlements = premierAccessContentV3.getEntitlements();
        if (entitlements == null || entitlements.size() != osList.Y()) {
            osList.K();
            if (entitlements != null) {
                for (PremierAccessEntitlementV2 premierAccessEntitlementV2 : entitlements) {
                    Long lValueOf = map.get(premierAccessEntitlementV2);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessEntitlementV2RealmProxy.ln(m, premierAccessEntitlementV2, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = entitlements.size();
            for (int i = 0; i < size; i++) {
                PremierAccessEntitlementV2 premierAccessEntitlementV3 = entitlements.get(i);
                Long lValueOf2 = map.get(premierAccessEntitlementV3);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessEntitlementV2RealmProxy.ln(m, premierAccessEntitlementV3, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        PremierAccessAvailableFacility availableFacility = premierAccessContentV3.getAvailableFacility();
        if (availableFacility != null) {
            Long lValueOf3 = map.get(availableFacility);
            if (lValueOf3 == null) {
                lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessAvailableFacilityRealmProxy.jn(m, availableFacility, map));
            }
            Table.nativeSetLink(nativePtr, aVar.p, jCreateRow, lValueOf3.longValue(), false);
        } else {
            Table.nativeNullifyLink(nativePtr, aVar.p, jCreateRow);
        }
        String caution = premierAccessContentV3.getCaution();
        if (caution != null) {
            Table.nativeSetString(nativePtr, aVar.q, jCreateRow, caution, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.q, jCreateRow, false);
        }
        String imageUrl = premierAccessContentV3.getImageUrl();
        if (imageUrl != null) {
            Table.nativeSetString(nativePtr, aVar.r, jCreateRow, imageUrl, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.r, jCreateRow, false);
        }
        String premierAccessAreaName = premierAccessContentV3.getPremierAccessAreaName();
        if (premierAccessAreaName != null) {
            Table.nativeSetString(nativePtr, aVar.s, jCreateRow, premierAccessAreaName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.s, jCreateRow, false);
        }
        String premierAccessAreaAllImageUrl = premierAccessContentV3.getPremierAccessAreaAllImageUrl();
        if (premierAccessAreaAllImageUrl != null) {
            Table.nativeSetString(nativePtr, aVar.t, jCreateRow, premierAccessAreaAllImageUrl, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.t, jCreateRow, false);
        }
        String premierAccessAreaDetailImageUrl = premierAccessContentV3.getPremierAccessAreaDetailImageUrl();
        if (premierAccessAreaDetailImageUrl != null) {
            Table.nativeSetString(nativePtr, aVar.u, jCreateRow, premierAccessAreaDetailImageUrl, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.u, jCreateRow, false);
        }
        String premierAccessAreaLatitude = premierAccessContentV3.getPremierAccessAreaLatitude();
        if (premierAccessAreaLatitude != null) {
            Table.nativeSetString(nativePtr, aVar.v, jCreateRow, premierAccessAreaLatitude, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.v, jCreateRow, false);
        }
        String premierAccessAreaLongitude = premierAccessContentV3.getPremierAccessAreaLongitude();
        if (premierAccessAreaLongitude != null) {
            Table.nativeSetString(nativePtr, aVar.w, jCreateRow, premierAccessAreaLongitude, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.w, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void yn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table table;
        long j;
        long j2;
        long j3;
        Table tableN1 = m.n1(PremierAccessContentV3.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PremierAccessContentV3.class);
        while (it.hasNext()) {
            PremierAccessContentV3 premierAccessContentV3 = (PremierAccessContentV3) it.next();
            if (!map.containsKey(premierAccessContentV3)) {
                if ((premierAccessContentV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessContentV3)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) premierAccessContentV3;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(premierAccessContentV3, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(premierAccessContentV3, Long.valueOf(jCreateRow));
                Date startDateTime = premierAccessContentV3.getStartDateTime();
                if (startDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startDateTime.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                Date endDateTime = premierAccessContentV3.getEndDateTime();
                if (endDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endDateTime.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String bookingId = premierAccessContentV3.getBookingId();
                if (bookingId != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, bookingId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                Date operationalDate = premierAccessContentV3.getOperationalDate();
                if (operationalDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, operationalDate.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                Date showStartDateTime = premierAccessContentV3.getShowStartDateTime();
                if (showStartDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.i, jCreateRow, showStartDateTime.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
                }
                Date showEndDateTime = premierAccessContentV3.getShowEndDateTime();
                if (showEndDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.j, jCreateRow, showEndDateTime.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
                }
                String premierAccessShowSeatTypeValue = premierAccessContentV3.getPremierAccessShowSeatTypeValue();
                if (premierAccessShowSeatTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.k, jCreateRow, premierAccessShowSeatTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
                }
                Integer seatAmount = premierAccessContentV3.getSeatAmount();
                if (seatAmount != null) {
                    Table.nativeSetLong(nativePtr, aVar.l, jCreateRow, seatAmount.longValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.l, jCreateRow, false);
                }
                Integer ticketUseSeatAmount = premierAccessContentV3.getTicketUseSeatAmount();
                if (ticketUseSeatAmount != null) {
                    Table.nativeSetLong(nativePtr, aVar.m, jCreateRow, ticketUseSeatAmount.longValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.m, jCreateRow, false);
                }
                Integer additionalSeatAmount = premierAccessContentV3.getAdditionalSeatAmount();
                if (additionalSeatAmount != null) {
                    Table.nativeSetLong(nativePtr, aVar.n, jCreateRow, additionalSeatAmount.longValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.n, jCreateRow, false);
                }
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.o);
                W<PremierAccessEntitlementV2> entitlements = premierAccessContentV3.getEntitlements();
                if (entitlements == null || entitlements.size() != osList.Y()) {
                    table = tableN1;
                    j = nativePtr;
                    j2 = jCreateRow;
                    osList.K();
                    if (entitlements != null) {
                        for (PremierAccessEntitlementV2 premierAccessEntitlementV2 : entitlements) {
                            Long lValueOf = map.get(premierAccessEntitlementV2);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessEntitlementV2RealmProxy.ln(m, premierAccessEntitlementV2, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = entitlements.size();
                    int i = 0;
                    while (i < size) {
                        PremierAccessEntitlementV2 premierAccessEntitlementV3 = entitlements.get(i);
                        Long lValueOf2 = map.get(premierAccessEntitlementV3);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessEntitlementV2RealmProxy.ln(m, premierAccessEntitlementV3, map));
                        }
                        osList.V(i, lValueOf2.longValue());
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
                PremierAccessAvailableFacility availableFacility = premierAccessContentV3.getAvailableFacility();
                if (availableFacility != null) {
                    Long lValueOf3 = map.get(availableFacility);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessAvailableFacilityRealmProxy.jn(m, availableFacility, map));
                    }
                    long j4 = aVar.p;
                    long jLongValue = lValueOf3.longValue();
                    nativePtr = j;
                    j3 = j2;
                    Table.nativeSetLink(nativePtr, j4, j3, jLongValue, false);
                } else {
                    nativePtr = j;
                    j3 = j2;
                    Table.nativeNullifyLink(nativePtr, aVar.p, j3);
                }
                String caution = premierAccessContentV3.getCaution();
                if (caution != null) {
                    Table.nativeSetString(nativePtr, aVar.q, j3, caution, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.q, j3, false);
                }
                String imageUrl = premierAccessContentV3.getImageUrl();
                if (imageUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.r, j3, imageUrl, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.r, j3, false);
                }
                String premierAccessAreaName = premierAccessContentV3.getPremierAccessAreaName();
                if (premierAccessAreaName != null) {
                    Table.nativeSetString(nativePtr, aVar.s, j3, premierAccessAreaName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.s, j3, false);
                }
                String premierAccessAreaAllImageUrl = premierAccessContentV3.getPremierAccessAreaAllImageUrl();
                if (premierAccessAreaAllImageUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.t, j3, premierAccessAreaAllImageUrl, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.t, j3, false);
                }
                String premierAccessAreaDetailImageUrl = premierAccessContentV3.getPremierAccessAreaDetailImageUrl();
                if (premierAccessAreaDetailImageUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.u, j3, premierAccessAreaDetailImageUrl, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.u, j3, false);
                }
                String premierAccessAreaLatitude = premierAccessContentV3.getPremierAccessAreaLatitude();
                if (premierAccessAreaLatitude != null) {
                    Table.nativeSetString(nativePtr, aVar.v, j3, premierAccessAreaLatitude, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.v, j3, false);
                }
                String premierAccessAreaLongitude = premierAccessContentV3.getPremierAccessAreaLongitude();
                if (premierAccessAreaLongitude != null) {
                    Table.nativeSetString(nativePtr, aVar.w, j3, premierAccessAreaLongitude, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.w, j3, false);
                }
                tableN1 = table;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_PremierAccessContentV3RealmProxy zn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PremierAccessContentV3.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_PremierAccessContentV3RealmProxy jp_tokyodisneyresort_portalapp_domain_data_premieraccesscontentv3realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_PremierAccessContentV3RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_premieraccesscontentv3realmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3, io.realm.InterfaceC1560k3
    /* JADX INFO: renamed from: A0 */
    public String getImageUrl() {
        this.u.e().i();
        return this.u.f().O(this.t.r);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3, io.realm.InterfaceC1560k3
    /* JADX INFO: renamed from: Bd */
    public String getPremierAccessAreaDetailImageUrl() {
        this.u.e().i();
        return this.u.f().O(this.t.u);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3, io.realm.InterfaceC1560k3
    /* JADX INFO: renamed from: Cl */
    public Date getShowStartDateTime() {
        this.u.e().i();
        if (this.u.f().k(this.t.i)) {
            return null;
        }
        return this.u.f().H(this.t.i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3, io.realm.InterfaceC1560k3
    public void Dh(PremierAccessAvailableFacility premierAccessAvailableFacility) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.u.e();
        if (!this.u.g()) {
            this.u.e().i();
            if (premierAccessAvailableFacility == 0) {
                this.u.f().J(this.t.p);
                return;
            } else {
                this.u.b(premierAccessAvailableFacility);
                this.u.f().i(this.t.p, ((io.realm.internal.o) premierAccessAvailableFacility).wd().f().T());
                return;
            }
        }
        if (this.u.c()) {
            if (this.u.d().contains("availableFacility")) {
                abstractC1490c0 = premierAccessAvailableFacility;
                return;
            }
            if (premierAccessAvailableFacility != 0) {
                boolean zWm = AbstractC1490c0.Wm(premierAccessAvailableFacility);
                abstractC1490c0 = premierAccessAvailableFacility;
                if (!zWm) {
                    abstractC1490c0 = (PremierAccessAvailableFacility) m.Z0(premierAccessAvailableFacility, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.u.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.t.p);
            } else {
                this.u.b(abstractC1490c0);
                qVarF.b().L(this.t.p, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3, io.realm.InterfaceC1560k3
    /* JADX INFO: renamed from: Em */
    public String getPremierAccessAreaLatitude() {
        this.u.e().i();
        return this.u.f().O(this.t.v);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3, io.realm.InterfaceC1560k3
    public void G(String str) {
        if (!this.u.g()) {
            this.u.e().i();
            if (str == null) {
                this.u.f().n(this.t.q);
                return;
            } else {
                this.u.f().a(this.t.q, str);
                return;
            }
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (str == null) {
                qVarF.b().N(this.t.q, qVarF.T(), true);
            } else {
                qVarF.b().O(this.t.q, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3, io.realm.InterfaceC1560k3
    public void G3(Integer num) {
        if (!this.u.g()) {
            this.u.e().i();
            if (num == null) {
                this.u.f().n(this.t.n);
                return;
            } else {
                this.u.f().j(this.t.n, num.intValue());
                return;
            }
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (num == null) {
                qVarF.b().N(this.t.n, qVarF.T(), true);
            } else {
                qVarF.b().M(this.t.n, qVarF.T(), num.intValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3, io.realm.InterfaceC1560k3
    /* JADX INFO: renamed from: J */
    public String getCaution() {
        this.u.e().i();
        return this.u.f().O(this.t.q);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3, io.realm.InterfaceC1560k3
    /* JADX INFO: renamed from: J3 */
    public Integer getSeatAmount() {
        this.u.e().i();
        if (this.u.f().k(this.t.l)) {
            return null;
        }
        return Integer.valueOf((int) this.u.f().E(this.t.l));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3, io.realm.InterfaceC1560k3
    public void K0(String str) {
        if (!this.u.g()) {
            this.u.e().i();
            if (str == null) {
                this.u.f().n(this.t.r);
                return;
            } else {
                this.u.f().a(this.t.r, str);
                return;
            }
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (str == null) {
                qVarF.b().N(this.t.r, qVarF.T(), true);
            } else {
                qVarF.b().O(this.t.r, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3, io.realm.InterfaceC1560k3
    /* JADX INFO: renamed from: K4 */
    public Date getOperationalDate() {
        this.u.e().i();
        return this.u.f().H(this.t.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3, io.realm.InterfaceC1560k3
    /* JADX INFO: renamed from: Ka */
    public Date getShowEndDateTime() {
        this.u.e().i();
        if (this.u.f().k(this.t.j)) {
            return null;
        }
        return this.u.f().H(this.t.j);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.u != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.t = (a) dVar.c();
        J<PremierAccessContentV3> j = new J<>(this);
        this.u = j;
        j.m(dVar.e());
        this.u.n(dVar.f());
        this.u.j(dVar.b());
        this.u.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3, io.realm.InterfaceC1560k3
    public void Ma(Date date) {
        if (!this.u.g()) {
            this.u.e().i();
            if (date == null) {
                this.u.f().n(this.t.j);
                return;
            } else {
                this.u.f().t(this.t.j, date);
                return;
            }
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (date == null) {
                qVarF.b().N(this.t.j, qVarF.T(), true);
            } else {
                qVarF.b().J(this.t.j, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3, io.realm.InterfaceC1560k3
    public void O9(String str) {
        if (!this.u.g()) {
            this.u.e().i();
            if (str == null) {
                this.u.f().n(this.t.w);
                return;
            } else {
                this.u.f().a(this.t.w, str);
                return;
            }
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (str == null) {
                qVarF.b().N(this.t.w, qVarF.T(), true);
            } else {
                qVarF.b().O(this.t.w, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3, io.realm.InterfaceC1560k3
    public void R3(W<PremierAccessEntitlementV2> w2) {
        int i = 0;
        if (this.u.g()) {
            if (!this.u.c() || this.u.d().contains("entitlements")) {
                return;
            }
            if (w2 != null && !w2.w()) {
                M m = (M) this.u.e();
                W<PremierAccessEntitlementV2> w3 = new W<>();
                for (PremierAccessEntitlementV2 premierAccessEntitlementV2 : w2) {
                    if (premierAccessEntitlementV2 == null || AbstractC1490c0.Wm(premierAccessEntitlementV2)) {
                        w3.add(premierAccessEntitlementV2);
                    } else {
                        w3.add((PremierAccessEntitlementV2) m.Z0(premierAccessEntitlementV2, new EnumC1610u[0]));
                    }
                }
                w2 = w3;
            }
        }
        this.u.e().i();
        OsList osListG = this.u.f().G(this.t.o);
        if (w2 != null && w2.size() == osListG.Y()) {
            int size = w2.size();
            while (i < size) {
                Z z = (PremierAccessEntitlementV2) w2.get(i);
                this.u.b(z);
                osListG.V(i, ((io.realm.internal.o) z).wd().f().T());
                i++;
            }
            return;
        }
        osListG.K();
        if (w2 == null) {
            return;
        }
        int size2 = w2.size();
        while (i < size2) {
            Z z2 = (PremierAccessEntitlementV2) w2.get(i);
            this.u.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3, io.realm.InterfaceC1560k3
    public void Rb(String str) {
        if (!this.u.g()) {
            this.u.e().i();
            if (str == null) {
                this.u.f().n(this.t.k);
                return;
            } else {
                this.u.f().a(this.t.k, str);
                return;
            }
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (str == null) {
                qVarF.b().N(this.t.k, qVarF.T(), true);
            } else {
                qVarF.b().O(this.t.k, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3, io.realm.InterfaceC1560k3
    /* JADX INFO: renamed from: T3 */
    public Integer getTicketUseSeatAmount() {
        this.u.e().i();
        if (this.u.f().k(this.t.m)) {
            return null;
        }
        return Integer.valueOf((int) this.u.f().E(this.t.m));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3, io.realm.InterfaceC1560k3
    /* JADX INFO: renamed from: U9 */
    public String getPremierAccessAreaName() {
        this.u.e().i();
        return this.u.f().O(this.t.s);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3, io.realm.InterfaceC1560k3
    /* JADX INFO: renamed from: Ub */
    public String getPremierAccessAreaAllImageUrl() {
        this.u.e().i();
        return this.u.f().O(this.t.t);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3, io.realm.InterfaceC1560k3
    public void V8(Date date) {
        if (!this.u.g()) {
            this.u.e().i();
            if (date == null) {
                this.u.f().n(this.t.i);
                return;
            } else {
                this.u.f().t(this.t.i, date);
                return;
            }
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (date == null) {
                qVarF.b().N(this.t.i, qVarF.T(), true);
            } else {
                qVarF.b().J(this.t.i, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3, io.realm.InterfaceC1560k3
    public void Y2(Date date) {
        if (!this.u.g()) {
            this.u.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'endDateTime' to null.");
            }
            this.u.f().t(this.t.f, date);
            return;
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'endDateTime' to null.");
            }
            qVarF.b().J(this.t.f, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3, io.realm.InterfaceC1560k3
    public void Yc(String str) {
        if (!this.u.g()) {
            this.u.e().i();
            if (str == null) {
                this.u.f().n(this.t.t);
                return;
            } else {
                this.u.f().a(this.t.t, str);
                return;
            }
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (str == null) {
                qVarF.b().N(this.t.t, qVarF.T(), true);
            } else {
                qVarF.b().O(this.t.t, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3, io.realm.InterfaceC1560k3
    /* JADX INFO: renamed from: Z2 */
    public String getBookingId() {
        this.u.e().i();
        return this.u.f().O(this.t.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3, io.realm.InterfaceC1560k3
    public void Zb(String str) {
        if (!this.u.g()) {
            this.u.e().i();
            if (str == null) {
                this.u.f().n(this.t.u);
                return;
            } else {
                this.u.f().a(this.t.u, str);
                return;
            }
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (str == null) {
                qVarF.b().N(this.t.u, qVarF.T(), true);
            } else {
                qVarF.b().O(this.t.u, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3, io.realm.InterfaceC1560k3
    /* JADX INFO: renamed from: a3 */
    public W<PremierAccessEntitlementV2> getEntitlements() {
        this.u.e().i();
        W<PremierAccessEntitlementV2> w2 = this.v;
        if (w2 != null) {
            return w2;
        }
        W<PremierAccessEntitlementV2> w3 = new W<>(PremierAccessEntitlementV2.class, this.u.f().G(this.t.o), this.u.e());
        this.v = w3;
        return w3;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3, io.realm.InterfaceC1560k3
    public void c3(String str) {
        if (!this.u.g()) {
            this.u.e().i();
            if (str == null) {
                this.u.f().n(this.t.g);
                return;
            } else {
                this.u.f().a(this.t.g, str);
                return;
            }
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (str == null) {
                qVarF.b().N(this.t.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.t.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3, io.realm.InterfaceC1560k3
    /* JADX INFO: renamed from: e4 */
    public Integer getAdditionalSeatAmount() {
        this.u.e().i();
        if (this.u.f().k(this.t.n)) {
            return null;
        }
        return Integer.valueOf((int) this.u.f().E(this.t.n));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3, io.realm.InterfaceC1560k3
    /* JADX INFO: renamed from: f4 */
    public Date getStartDateTime() {
        this.u.e().i();
        return this.u.f().H(this.t.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3, io.realm.InterfaceC1560k3
    public void fl(String str) {
        if (!this.u.g()) {
            this.u.e().i();
            if (str == null) {
                this.u.f().n(this.t.v);
                return;
            } else {
                this.u.f().a(this.t.v, str);
                return;
            }
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (str == null) {
                qVarF.b().N(this.t.v, qVarF.T(), true);
            } else {
                qVarF.b().O(this.t.v, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3, io.realm.InterfaceC1560k3
    public void g3(Integer num) {
        if (!this.u.g()) {
            this.u.e().i();
            if (num == null) {
                this.u.f().n(this.t.l);
                return;
            } else {
                this.u.f().j(this.t.l, num.intValue());
                return;
            }
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (num == null) {
                qVarF.b().N(this.t.l, qVarF.T(), true);
            } else {
                qVarF.b().M(this.t.l, qVarF.T(), num.intValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3, io.realm.InterfaceC1560k3
    public void g4(Date date) {
        if (!this.u.g()) {
            this.u.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startDateTime' to null.");
            }
            this.u.f().t(this.t.e, date);
            return;
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startDateTime' to null.");
            }
            qVarF.b().J(this.t.e, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3, io.realm.InterfaceC1560k3
    /* JADX INFO: renamed from: ke */
    public String getPremierAccessShowSeatTypeValue() {
        this.u.e().i();
        return this.u.f().O(this.t.k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3, io.realm.InterfaceC1560k3
    public void l4(Date date) {
        if (!this.u.g()) {
            this.u.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'operationalDate' to null.");
            }
            this.u.f().t(this.t.h, date);
            return;
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'operationalDate' to null.");
            }
            qVarF.b().J(this.t.h, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3, io.realm.InterfaceC1560k3
    /* JADX INFO: renamed from: o6 */
    public PremierAccessAvailableFacility getAvailableFacility() {
        this.u.e().i();
        if (this.u.f().N(this.t.p)) {
            return null;
        }
        return (PremierAccessAvailableFacility) this.u.e().Q(PremierAccessAvailableFacility.class, this.u.f().q(this.t.p), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3, io.realm.InterfaceC1560k3
    public void o9(String str) {
        if (!this.u.g()) {
            this.u.e().i();
            if (str == null) {
                this.u.f().n(this.t.s);
                return;
            } else {
                this.u.f().a(this.t.s, str);
                return;
            }
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (str == null) {
                qVarF.b().N(this.t.s, qVarF.T(), true);
            } else {
                qVarF.b().O(this.t.s, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3, io.realm.InterfaceC1560k3
    /* JADX INFO: renamed from: sc */
    public String getPremierAccessAreaLongitude() {
        this.u.e().i();
        return this.u.f().O(this.t.w);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3, io.realm.InterfaceC1560k3
    public void u3(Integer num) {
        if (!this.u.g()) {
            this.u.e().i();
            if (num == null) {
                this.u.f().n(this.t.m);
                return;
            } else {
                this.u.f().j(this.t.m, num.intValue());
                return;
            }
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (num == null) {
                qVarF.b().N(this.t.m, qVarF.T(), true);
            } else {
                qVarF.b().M(this.t.m, qVarF.T(), num.intValue(), true);
            }
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.u;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3, io.realm.InterfaceC1560k3
    /* JADX INFO: renamed from: y3 */
    public Date getEndDateTime() {
        this.u.e().i();
        return this.u.f().H(this.t.f);
    }
}
