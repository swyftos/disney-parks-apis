package io.realm;

import io.realm.exceptions.RealmException;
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
import jp.tokyodisneyresort.portalapp.domain.data.HotelSpot;
import jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation;
import jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelRoom;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelReservationRealmProxy extends NehopsHotelReservation implements io.realm.internal.o, H2 {
    private static final OsObjectSchemaInfo A = sn();
    private a x;
    private J<NehopsHotelReservation> y;
    private W<RealmString> z;

    static final class a extends io.realm.internal.c {
        long A;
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
        long x;
        long y;
        long z;

        a(OsSchemaInfo osSchemaInfo) {
            super(23);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("NehopsHotelReservation");
            this.e = a("id", "id", osObjectSchemaInfoB);
            this.f = a("owner", "owner", osObjectSchemaInfoB);
            this.g = a("url", "url", osObjectSchemaInfoB);
            this.h = a("displayDates", "displayDates", osObjectSchemaInfoB);
            this.i = a("nehopsAccountNo", "nehopsAccountNo", osObjectSchemaInfoB);
            this.j = a("nehopsReservationNo", "nehopsReservationNo", osObjectSchemaInfoB);
            this.k = a("agencyName", "agencyName", osObjectSchemaInfoB);
            this.l = a("hotelCodeValue", "hotelCodeValue", osObjectSchemaInfoB);
            this.m = a("useDate", "useDate", osObjectSchemaInfoB);
            this.n = a("useGuestNum", "useGuestNum", osObjectSchemaInfoB);
            this.o = a("stayDays", "stayDays", osObjectSchemaInfoB);
            this.p = a("hotelName", "hotelName", osObjectSchemaInfoB);
            this.q = a("smartCheckinFlag", "smartCheckinFlag", osObjectSchemaInfoB);
            this.r = a("hotelSpot", "hotelSpot", osObjectSchemaInfoB);
            this.s = a("hotelRoom", "hotelRoom", osObjectSchemaInfoB);
            this.t = a("analyticsName", "analyticsName", osObjectSchemaInfoB);
            this.u = a("mapId", "mapId", osObjectSchemaInfoB);
            this.v = a("latitude", "latitude", osObjectSchemaInfoB);
            this.w = a("longitude", "longitude", osObjectSchemaInfoB);
            this.x = a("insideMap", "insideMap", osObjectSchemaInfoB);
            this.y = a("iconRes", "iconRes", osObjectSchemaInfoB);
            this.z = a("selectedIconRes", "selectedIconRes", osObjectSchemaInfoB);
            this.A = a("title", "title", osObjectSchemaInfoB);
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
            aVar2.x = aVar.x;
            aVar2.y = aVar.y;
            aVar2.z = aVar.z;
            aVar2.A = aVar.A;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelReservationRealmProxy() {
        this.y.k();
    }

    public static NehopsHotelReservation on(M m, a aVar, NehopsHotelReservation nehopsHotelReservation, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(nehopsHotelReservation);
        if (z3 != null) {
            return (NehopsHotelReservation) z3;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(NehopsHotelReservation.class), set);
        osObjectBuilder.n1(aVar.e, nehopsHotelReservation.getId());
        osObjectBuilder.b1(aVar.f, Boolean.valueOf(nehopsHotelReservation.getOwner()));
        osObjectBuilder.n1(aVar.g, nehopsHotelReservation.getUrl());
        osObjectBuilder.n1(aVar.i, nehopsHotelReservation.getNehopsAccountNo());
        osObjectBuilder.n1(aVar.j, nehopsHotelReservation.getNehopsReservationNo());
        osObjectBuilder.n1(aVar.k, nehopsHotelReservation.getAgencyName());
        osObjectBuilder.n1(aVar.l, nehopsHotelReservation.getHotelCodeValue());
        osObjectBuilder.d1(aVar.m, nehopsHotelReservation.getUseDate());
        osObjectBuilder.h1(aVar.n, Integer.valueOf(nehopsHotelReservation.getUseGuestNum()));
        osObjectBuilder.h1(aVar.o, Integer.valueOf(nehopsHotelReservation.getStayDays()));
        osObjectBuilder.n1(aVar.p, nehopsHotelReservation.getHotelName());
        osObjectBuilder.b1(aVar.q, Boolean.valueOf(nehopsHotelReservation.getSmartCheckinFlag()));
        osObjectBuilder.n1(aVar.t, nehopsHotelReservation.getAnalyticsName());
        osObjectBuilder.n1(aVar.u, nehopsHotelReservation.getMapId());
        osObjectBuilder.n1(aVar.v, nehopsHotelReservation.getLatitude());
        osObjectBuilder.n1(aVar.w, nehopsHotelReservation.getLongitude());
        osObjectBuilder.b1(aVar.x, Boolean.valueOf(nehopsHotelReservation.getInsideMap()));
        osObjectBuilder.h1(aVar.y, Integer.valueOf(nehopsHotelReservation.getIconRes()));
        osObjectBuilder.h1(aVar.z, Integer.valueOf(nehopsHotelReservation.getSelectedIconRes()));
        osObjectBuilder.n1(aVar.A, nehopsHotelReservation.getTitle());
        jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelReservationRealmProxy jp_tokyodisneyresort_portalapp_domain_data_nehopshotelreservationrealmproxyYn = yn(m, osObjectBuilder.o1());
        map.put(nehopsHotelReservation, jp_tokyodisneyresort_portalapp_domain_data_nehopshotelreservationrealmproxyYn);
        W<RealmString> displayDates = nehopsHotelReservation.getDisplayDates();
        if (displayDates != null) {
            W<RealmString> displayDates2 = jp_tokyodisneyresort_portalapp_domain_data_nehopshotelreservationrealmproxyYn.getDisplayDates();
            displayDates2.clear();
            int i = 0;
            while (i < displayDates.size()) {
                RealmString realmString = displayDates.get(i);
                RealmString realmString2 = (RealmString) map.get(realmString);
                if (realmString2 != null) {
                    displayDates2.add(realmString2);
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
                    displayDates2.add(realmStringBn);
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
        HotelSpot hotelSpot = nehopsHotelReservation.getHotelSpot();
        if (hotelSpot == null) {
            jp_tokyodisneyresort_portalapp_domain_data_nehopshotelreservationrealmproxyYn.O4(null);
        } else {
            HotelSpot hotelSpot2 = (HotelSpot) map4.get(hotelSpot);
            if (hotelSpot2 != null) {
                jp_tokyodisneyresort_portalapp_domain_data_nehopshotelreservationrealmproxyYn.O4(hotelSpot2);
            } else {
                jp_tokyodisneyresort_portalapp_domain_data_nehopshotelreservationrealmproxyYn.O4(jp_tokyodisneyresort_portalapp_domain_data_HotelSpotRealmProxy.kn(m4, (jp_tokyodisneyresort_portalapp_domain_data_HotelSpotRealmProxy.a) m4.Y().h(HotelSpot.class), hotelSpot, z9, map4, set4));
            }
        }
        NehopsHotelRoom hotelRoom = nehopsHotelReservation.getHotelRoom();
        if (hotelRoom == null) {
            jp_tokyodisneyresort_portalapp_domain_data_nehopshotelreservationrealmproxyYn.jd(null);
            return jp_tokyodisneyresort_portalapp_domain_data_nehopshotelreservationrealmproxyYn;
        }
        NehopsHotelRoom nehopsHotelRoom = (NehopsHotelRoom) map4.get(hotelRoom);
        if (nehopsHotelRoom != null) {
            jp_tokyodisneyresort_portalapp_domain_data_nehopshotelreservationrealmproxyYn.jd(nehopsHotelRoom);
            return jp_tokyodisneyresort_portalapp_domain_data_nehopshotelreservationrealmproxyYn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_nehopshotelreservationrealmproxyYn.jd(jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelRoomRealmProxy.dn(m4, (jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelRoomRealmProxy.a) m4.Y().h(NehopsHotelRoom.class), hotelRoom, z9, map4, set4));
        return jp_tokyodisneyresort_portalapp_domain_data_nehopshotelreservationrealmproxyYn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static NehopsHotelReservation pn(M m, a aVar, NehopsHotelReservation nehopsHotelReservation, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((nehopsHotelReservation instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(nehopsHotelReservation)) {
            io.realm.internal.o oVar = (io.realm.internal.o) nehopsHotelReservation;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return nehopsHotelReservation;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(nehopsHotelReservation);
        if (oVar2 != null) {
            return (NehopsHotelReservation) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelReservationRealmProxy jp_tokyodisneyresort_portalapp_domain_data_nehopshotelreservationrealmproxy = null;
        if (z) {
            Table tableN1 = m.n1(NehopsHotelReservation.class);
            long jI = tableN1.i(aVar.e, nehopsHotelReservation.getId());
            if (jI == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jI), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_nehopshotelreservationrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelReservationRealmProxy();
                    map.put(nehopsHotelReservation, jp_tokyodisneyresort_portalapp_domain_data_nehopshotelreservationrealmproxy);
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
        return z2 ? zn(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_nehopshotelreservationrealmproxy, nehopsHotelReservation, map, set) : on(m, aVar, nehopsHotelReservation, z, map, set);
    }

    public static a qn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static NehopsHotelReservation rn(NehopsHotelReservation nehopsHotelReservation, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        NehopsHotelReservation nehopsHotelReservation2;
        if (i > i2 || nehopsHotelReservation == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(nehopsHotelReservation);
        if (aVar == null) {
            nehopsHotelReservation2 = new NehopsHotelReservation();
            map.put(nehopsHotelReservation, new io.realm.internal.o.a<>(i, nehopsHotelReservation2));
        } else {
            if (i >= aVar.a) {
                return (NehopsHotelReservation) aVar.b;
            }
            NehopsHotelReservation nehopsHotelReservation3 = (NehopsHotelReservation) aVar.b;
            aVar.a = i;
            nehopsHotelReservation2 = nehopsHotelReservation3;
        }
        nehopsHotelReservation2.N(nehopsHotelReservation.getId());
        nehopsHotelReservation2.I(nehopsHotelReservation.getOwner());
        nehopsHotelReservation2.u(nehopsHotelReservation.getUrl());
        if (i == i2) {
            nehopsHotelReservation2.k0(null);
        } else {
            W<RealmString> displayDates = nehopsHotelReservation.getDisplayDates();
            W<RealmString> w = new W<>();
            nehopsHotelReservation2.k0(w);
            int i3 = i + 1;
            int size = displayDates.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(displayDates.get(i4), i3, i2, map));
            }
        }
        nehopsHotelReservation2.i7(nehopsHotelReservation.getNehopsAccountNo());
        nehopsHotelReservation2.S8(nehopsHotelReservation.getNehopsReservationNo());
        nehopsHotelReservation2.Fg(nehopsHotelReservation.getAgencyName());
        nehopsHotelReservation2.z3(nehopsHotelReservation.getHotelCodeValue());
        nehopsHotelReservation2.a0(nehopsHotelReservation.getUseDate());
        nehopsHotelReservation2.ol(nehopsHotelReservation.getUseGuestNum());
        nehopsHotelReservation2.vf(nehopsHotelReservation.getStayDays());
        nehopsHotelReservation2.X5(nehopsHotelReservation.getHotelName());
        nehopsHotelReservation2.V4(nehopsHotelReservation.getSmartCheckinFlag());
        int i9 = i + 1;
        nehopsHotelReservation2.O4(jp_tokyodisneyresort_portalapp_domain_data_HotelSpotRealmProxy.mn(nehopsHotelReservation.getHotelSpot(), i9, i2, map));
        nehopsHotelReservation2.jd(jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelRoomRealmProxy.fn(nehopsHotelReservation.getHotelRoom(), i9, i2, map));
        nehopsHotelReservation2.q(nehopsHotelReservation.getAnalyticsName());
        nehopsHotelReservation2.z(nehopsHotelReservation.getMapId());
        nehopsHotelReservation2.p(nehopsHotelReservation.getLatitude());
        nehopsHotelReservation2.o(nehopsHotelReservation.getLongitude());
        nehopsHotelReservation2.t(nehopsHotelReservation.getInsideMap());
        nehopsHotelReservation2.y(nehopsHotelReservation.getIconRes());
        nehopsHotelReservation2.x(nehopsHotelReservation.getSelectedIconRes());
        nehopsHotelReservation2.i(nehopsHotelReservation.getTitle());
        return nehopsHotelReservation2;
    }

    private static OsObjectSchemaInfo sn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "NehopsHotelReservation", false, 23, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "id", realmFieldType, true, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.BOOLEAN;
        bVar.b("", "owner", realmFieldType2, false, false, true);
        bVar.b("", "url", realmFieldType, false, false, false);
        bVar.a("", "displayDates", RealmFieldType.LIST, "RealmString");
        bVar.b("", "nehopsAccountNo", realmFieldType, false, false, true);
        bVar.b("", "nehopsReservationNo", realmFieldType, false, false, true);
        bVar.b("", "agencyName", realmFieldType, false, false, false);
        bVar.b("", "hotelCodeValue", realmFieldType, false, false, false);
        bVar.b("", "useDate", RealmFieldType.DATE, false, false, true);
        RealmFieldType realmFieldType3 = RealmFieldType.INTEGER;
        bVar.b("", "useGuestNum", realmFieldType3, false, false, true);
        bVar.b("", "stayDays", realmFieldType3, false, false, true);
        bVar.b("", "hotelName", realmFieldType, false, false, true);
        bVar.b("", "smartCheckinFlag", realmFieldType2, false, false, true);
        RealmFieldType realmFieldType4 = RealmFieldType.OBJECT;
        bVar.a("", "hotelSpot", realmFieldType4, "HotelSpot");
        bVar.a("", "hotelRoom", realmFieldType4, "NehopsHotelRoom");
        bVar.b("", "analyticsName", realmFieldType, false, false, false);
        bVar.b("", "mapId", realmFieldType, false, false, true);
        bVar.b("", "latitude", realmFieldType, false, false, false);
        bVar.b("", "longitude", realmFieldType, false, false, false);
        bVar.b("", "insideMap", realmFieldType2, false, false, true);
        bVar.b("", "iconRes", realmFieldType3, false, false, true);
        bVar.b("", "selectedIconRes", realmFieldType3, false, false, true);
        bVar.b("", "title", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo tn() {
        return A;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long un(M m, NehopsHotelReservation nehopsHotelReservation, Map<Z, Long> map) {
        if ((nehopsHotelReservation instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(nehopsHotelReservation)) {
            io.realm.internal.o oVar = (io.realm.internal.o) nehopsHotelReservation;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(NehopsHotelReservation.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(NehopsHotelReservation.class);
        long j = aVar.e;
        String id = nehopsHotelReservation.getId();
        long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j, id) : -1L;
        if (jNativeFindFirstString == -1) {
            jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j, id);
        } else {
            Table.Q(id);
        }
        long j2 = jNativeFindFirstString;
        map.put(nehopsHotelReservation, Long.valueOf(j2));
        Table.nativeSetBoolean(nativePtr, aVar.f, j2, nehopsHotelReservation.getOwner(), false);
        String url = nehopsHotelReservation.getUrl();
        if (url != null) {
            Table.nativeSetString(nativePtr, aVar.g, j2, url, false);
        }
        W<RealmString> displayDates = nehopsHotelReservation.getDisplayDates();
        if (displayDates != null) {
            OsList osList = new OsList(tableN1.v(j2), aVar.h);
            for (RealmString realmString : displayDates) {
                Long lValueOf = map.get(realmString);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        String nehopsAccountNo = nehopsHotelReservation.getNehopsAccountNo();
        if (nehopsAccountNo != null) {
            Table.nativeSetString(nativePtr, aVar.i, j2, nehopsAccountNo, false);
        }
        String nehopsReservationNo = nehopsHotelReservation.getNehopsReservationNo();
        if (nehopsReservationNo != null) {
            Table.nativeSetString(nativePtr, aVar.j, j2, nehopsReservationNo, false);
        }
        String agencyName = nehopsHotelReservation.getAgencyName();
        if (agencyName != null) {
            Table.nativeSetString(nativePtr, aVar.k, j2, agencyName, false);
        }
        String hotelCodeValue = nehopsHotelReservation.getHotelCodeValue();
        if (hotelCodeValue != null) {
            Table.nativeSetString(nativePtr, aVar.l, j2, hotelCodeValue, false);
        }
        Date useDate = nehopsHotelReservation.getUseDate();
        if (useDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.m, j2, useDate.getTime(), false);
        }
        Table.nativeSetLong(nativePtr, aVar.n, j2, nehopsHotelReservation.getUseGuestNum(), false);
        Table.nativeSetLong(nativePtr, aVar.o, j2, nehopsHotelReservation.getStayDays(), false);
        String hotelName = nehopsHotelReservation.getHotelName();
        if (hotelName != null) {
            Table.nativeSetString(nativePtr, aVar.p, j2, hotelName, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.q, j2, nehopsHotelReservation.getSmartCheckinFlag(), false);
        HotelSpot hotelSpot = nehopsHotelReservation.getHotelSpot();
        if (hotelSpot != null) {
            Long lValueOf2 = map.get(hotelSpot);
            if (lValueOf2 == null) {
                lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelSpotRealmProxy.pn(m, hotelSpot, map));
            }
            Table.nativeSetLink(nativePtr, aVar.r, j2, lValueOf2.longValue(), false);
        }
        NehopsHotelRoom hotelRoom = nehopsHotelReservation.getHotelRoom();
        if (hotelRoom != null) {
            Long lValueOf3 = map.get(hotelRoom);
            if (lValueOf3 == null) {
                lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelRoomRealmProxy.in(m, hotelRoom, map));
            }
            Table.nativeSetLink(nativePtr, aVar.s, j2, lValueOf3.longValue(), false);
        }
        String analyticsName = nehopsHotelReservation.getAnalyticsName();
        if (analyticsName != null) {
            Table.nativeSetString(nativePtr, aVar.t, j2, analyticsName, false);
        }
        String mapId = nehopsHotelReservation.getMapId();
        if (mapId != null) {
            Table.nativeSetString(nativePtr, aVar.u, j2, mapId, false);
        }
        String latitude = nehopsHotelReservation.getLatitude();
        if (latitude != null) {
            Table.nativeSetString(nativePtr, aVar.v, j2, latitude, false);
        }
        String longitude = nehopsHotelReservation.getLongitude();
        if (longitude != null) {
            Table.nativeSetString(nativePtr, aVar.w, j2, longitude, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.x, j2, nehopsHotelReservation.getInsideMap(), false);
        Table.nativeSetLong(nativePtr, aVar.y, j2, nehopsHotelReservation.getIconRes(), false);
        Table.nativeSetLong(nativePtr, aVar.z, j2, nehopsHotelReservation.getSelectedIconRes(), false);
        String title = nehopsHotelReservation.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.A, j2, title, false);
        }
        return j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void vn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(NehopsHotelReservation.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(NehopsHotelReservation.class);
        long j = aVar.e;
        while (it.hasNext()) {
            NehopsHotelReservation nehopsHotelReservation = (NehopsHotelReservation) it.next();
            if (!map.containsKey(nehopsHotelReservation)) {
                if ((nehopsHotelReservation instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(nehopsHotelReservation)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) nehopsHotelReservation;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(nehopsHotelReservation, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                String id = nehopsHotelReservation.getId();
                long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j, id) : -1L;
                if (jNativeFindFirstString == -1) {
                    jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j, id);
                } else {
                    Table.Q(id);
                }
                long j2 = jNativeFindFirstString;
                map.put(nehopsHotelReservation, Long.valueOf(j2));
                Table.nativeSetBoolean(nativePtr, aVar.f, j2, nehopsHotelReservation.getOwner(), false);
                String url = nehopsHotelReservation.getUrl();
                if (url != null) {
                    Table.nativeSetString(nativePtr, aVar.g, j2, url, false);
                }
                W<RealmString> displayDates = nehopsHotelReservation.getDisplayDates();
                if (displayDates != null) {
                    OsList osList = new OsList(tableN1.v(j2), aVar.h);
                    for (RealmString realmString : displayDates) {
                        Long lValueOf = map.get(realmString);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
                String nehopsAccountNo = nehopsHotelReservation.getNehopsAccountNo();
                if (nehopsAccountNo != null) {
                    Table.nativeSetString(nativePtr, aVar.i, j2, nehopsAccountNo, false);
                }
                String nehopsReservationNo = nehopsHotelReservation.getNehopsReservationNo();
                if (nehopsReservationNo != null) {
                    Table.nativeSetString(nativePtr, aVar.j, j2, nehopsReservationNo, false);
                }
                String agencyName = nehopsHotelReservation.getAgencyName();
                if (agencyName != null) {
                    Table.nativeSetString(nativePtr, aVar.k, j2, agencyName, false);
                }
                String hotelCodeValue = nehopsHotelReservation.getHotelCodeValue();
                if (hotelCodeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.l, j2, hotelCodeValue, false);
                }
                Date useDate = nehopsHotelReservation.getUseDate();
                if (useDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.m, j2, useDate.getTime(), false);
                }
                Table.nativeSetLong(nativePtr, aVar.n, j2, nehopsHotelReservation.getUseGuestNum(), false);
                Table.nativeSetLong(nativePtr, aVar.o, j2, nehopsHotelReservation.getStayDays(), false);
                String hotelName = nehopsHotelReservation.getHotelName();
                if (hotelName != null) {
                    Table.nativeSetString(nativePtr, aVar.p, j2, hotelName, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.q, j2, nehopsHotelReservation.getSmartCheckinFlag(), false);
                HotelSpot hotelSpot = nehopsHotelReservation.getHotelSpot();
                if (hotelSpot != null) {
                    Long lValueOf2 = map.get(hotelSpot);
                    if (lValueOf2 == null) {
                        lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelSpotRealmProxy.pn(m, hotelSpot, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.r, j2, lValueOf2.longValue(), false);
                }
                NehopsHotelRoom hotelRoom = nehopsHotelReservation.getHotelRoom();
                if (hotelRoom != null) {
                    Long lValueOf3 = map.get(hotelRoom);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelRoomRealmProxy.in(m, hotelRoom, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.s, j2, lValueOf3.longValue(), false);
                }
                String analyticsName = nehopsHotelReservation.getAnalyticsName();
                if (analyticsName != null) {
                    Table.nativeSetString(nativePtr, aVar.t, j2, analyticsName, false);
                }
                String mapId = nehopsHotelReservation.getMapId();
                if (mapId != null) {
                    Table.nativeSetString(nativePtr, aVar.u, j2, mapId, false);
                }
                String latitude = nehopsHotelReservation.getLatitude();
                if (latitude != null) {
                    Table.nativeSetString(nativePtr, aVar.v, j2, latitude, false);
                }
                String longitude = nehopsHotelReservation.getLongitude();
                if (longitude != null) {
                    Table.nativeSetString(nativePtr, aVar.w, j2, longitude, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.x, j2, nehopsHotelReservation.getInsideMap(), false);
                Table.nativeSetLong(nativePtr, aVar.y, j2, nehopsHotelReservation.getIconRes(), false);
                Table.nativeSetLong(nativePtr, aVar.z, j2, nehopsHotelReservation.getSelectedIconRes(), false);
                String title = nehopsHotelReservation.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.A, j2, title, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long wn(M m, NehopsHotelReservation nehopsHotelReservation, Map<Z, Long> map) {
        if ((nehopsHotelReservation instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(nehopsHotelReservation)) {
            io.realm.internal.o oVar = (io.realm.internal.o) nehopsHotelReservation;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(NehopsHotelReservation.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(NehopsHotelReservation.class);
        long j = aVar.e;
        String id = nehopsHotelReservation.getId();
        long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j, id) : -1L;
        if (jNativeFindFirstString == -1) {
            jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j, id);
        }
        long j2 = jNativeFindFirstString;
        map.put(nehopsHotelReservation, Long.valueOf(j2));
        Table.nativeSetBoolean(nativePtr, aVar.f, j2, nehopsHotelReservation.getOwner(), false);
        String url = nehopsHotelReservation.getUrl();
        if (url != null) {
            Table.nativeSetString(nativePtr, aVar.g, j2, url, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, j2, false);
        }
        OsList osList = new OsList(tableN1.v(j2), aVar.h);
        W<RealmString> displayDates = nehopsHotelReservation.getDisplayDates();
        if (displayDates == null || displayDates.size() != osList.Y()) {
            osList.K();
            if (displayDates != null) {
                for (RealmString realmString : displayDates) {
                    Long lValueOf = map.get(realmString);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = displayDates.size();
            for (int i = 0; i < size; i++) {
                RealmString realmString2 = displayDates.get(i);
                Long lValueOf2 = map.get(realmString2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString2, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        String nehopsAccountNo = nehopsHotelReservation.getNehopsAccountNo();
        if (nehopsAccountNo != null) {
            Table.nativeSetString(nativePtr, aVar.i, j2, nehopsAccountNo, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, j2, false);
        }
        String nehopsReservationNo = nehopsHotelReservation.getNehopsReservationNo();
        if (nehopsReservationNo != null) {
            Table.nativeSetString(nativePtr, aVar.j, j2, nehopsReservationNo, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.j, j2, false);
        }
        String agencyName = nehopsHotelReservation.getAgencyName();
        if (agencyName != null) {
            Table.nativeSetString(nativePtr, aVar.k, j2, agencyName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.k, j2, false);
        }
        String hotelCodeValue = nehopsHotelReservation.getHotelCodeValue();
        if (hotelCodeValue != null) {
            Table.nativeSetString(nativePtr, aVar.l, j2, hotelCodeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.l, j2, false);
        }
        Date useDate = nehopsHotelReservation.getUseDate();
        if (useDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.m, j2, useDate.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.m, j2, false);
        }
        Table.nativeSetLong(nativePtr, aVar.n, j2, nehopsHotelReservation.getUseGuestNum(), false);
        Table.nativeSetLong(nativePtr, aVar.o, j2, nehopsHotelReservation.getStayDays(), false);
        String hotelName = nehopsHotelReservation.getHotelName();
        if (hotelName != null) {
            Table.nativeSetString(nativePtr, aVar.p, j2, hotelName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.p, j2, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.q, j2, nehopsHotelReservation.getSmartCheckinFlag(), false);
        HotelSpot hotelSpot = nehopsHotelReservation.getHotelSpot();
        if (hotelSpot != null) {
            Long lValueOf3 = map.get(hotelSpot);
            if (lValueOf3 == null) {
                lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelSpotRealmProxy.rn(m, hotelSpot, map));
            }
            Table.nativeSetLink(nativePtr, aVar.r, j2, lValueOf3.longValue(), false);
        } else {
            Table.nativeNullifyLink(nativePtr, aVar.r, j2);
        }
        NehopsHotelRoom hotelRoom = nehopsHotelReservation.getHotelRoom();
        if (hotelRoom != null) {
            Long lValueOf4 = map.get(hotelRoom);
            if (lValueOf4 == null) {
                lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelRoomRealmProxy.kn(m, hotelRoom, map));
            }
            Table.nativeSetLink(nativePtr, aVar.s, j2, lValueOf4.longValue(), false);
        } else {
            Table.nativeNullifyLink(nativePtr, aVar.s, j2);
        }
        String analyticsName = nehopsHotelReservation.getAnalyticsName();
        if (analyticsName != null) {
            Table.nativeSetString(nativePtr, aVar.t, j2, analyticsName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.t, j2, false);
        }
        String mapId = nehopsHotelReservation.getMapId();
        if (mapId != null) {
            Table.nativeSetString(nativePtr, aVar.u, j2, mapId, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.u, j2, false);
        }
        String latitude = nehopsHotelReservation.getLatitude();
        if (latitude != null) {
            Table.nativeSetString(nativePtr, aVar.v, j2, latitude, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.v, j2, false);
        }
        String longitude = nehopsHotelReservation.getLongitude();
        if (longitude != null) {
            Table.nativeSetString(nativePtr, aVar.w, j2, longitude, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.w, j2, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.x, j2, nehopsHotelReservation.getInsideMap(), false);
        Table.nativeSetLong(nativePtr, aVar.y, j2, nehopsHotelReservation.getIconRes(), false);
        Table.nativeSetLong(nativePtr, aVar.z, j2, nehopsHotelReservation.getSelectedIconRes(), false);
        String title = nehopsHotelReservation.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.A, j2, title, false);
            return j2;
        }
        Table.nativeSetNull(nativePtr, aVar.A, j2, false);
        return j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void xn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table table;
        long j;
        long j2;
        long j3;
        Table tableN1 = m.n1(NehopsHotelReservation.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(NehopsHotelReservation.class);
        long j4 = aVar.e;
        while (it.hasNext()) {
            NehopsHotelReservation nehopsHotelReservation = (NehopsHotelReservation) it.next();
            if (!map.containsKey(nehopsHotelReservation)) {
                if ((nehopsHotelReservation instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(nehopsHotelReservation)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) nehopsHotelReservation;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(nehopsHotelReservation, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                String id = nehopsHotelReservation.getId();
                long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j4, id) : -1L;
                if (jNativeFindFirstString == -1) {
                    jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j4, id);
                }
                long j9 = jNativeFindFirstString;
                map.put(nehopsHotelReservation, Long.valueOf(j9));
                Table.nativeSetBoolean(nativePtr, aVar.f, j9, nehopsHotelReservation.getOwner(), false);
                String url = nehopsHotelReservation.getUrl();
                if (url != null) {
                    Table.nativeSetString(nativePtr, aVar.g, j9, url, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, j9, false);
                }
                OsList osList = new OsList(tableN1.v(j9), aVar.h);
                W<RealmString> displayDates = nehopsHotelReservation.getDisplayDates();
                if (displayDates == null || displayDates.size() != osList.Y()) {
                    table = tableN1;
                    j = nativePtr;
                    j2 = j9;
                    osList.K();
                    if (displayDates != null) {
                        for (RealmString realmString : displayDates) {
                            Long lValueOf = map.get(realmString);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = displayDates.size();
                    int i = 0;
                    while (i < size) {
                        RealmString realmString2 = displayDates.get(i);
                        Long lValueOf2 = map.get(realmString2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                        i++;
                        displayDates = displayDates;
                        tableN1 = tableN1;
                        nativePtr = nativePtr;
                        j9 = j9;
                    }
                    table = tableN1;
                    j = nativePtr;
                    j2 = j9;
                }
                String nehopsAccountNo = nehopsHotelReservation.getNehopsAccountNo();
                if (nehopsAccountNo != null) {
                    nativePtr = j;
                    j3 = j2;
                    Table.nativeSetString(nativePtr, aVar.i, j3, nehopsAccountNo, false);
                } else {
                    nativePtr = j;
                    j3 = j2;
                    Table.nativeSetNull(nativePtr, aVar.i, j3, false);
                }
                String nehopsReservationNo = nehopsHotelReservation.getNehopsReservationNo();
                if (nehopsReservationNo != null) {
                    Table.nativeSetString(nativePtr, aVar.j, j3, nehopsReservationNo, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, j3, false);
                }
                String agencyName = nehopsHotelReservation.getAgencyName();
                if (agencyName != null) {
                    Table.nativeSetString(nativePtr, aVar.k, j3, agencyName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.k, j3, false);
                }
                String hotelCodeValue = nehopsHotelReservation.getHotelCodeValue();
                if (hotelCodeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.l, j3, hotelCodeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.l, j3, false);
                }
                Date useDate = nehopsHotelReservation.getUseDate();
                if (useDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.m, j3, useDate.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.m, j3, false);
                }
                Table.nativeSetLong(nativePtr, aVar.n, j3, nehopsHotelReservation.getUseGuestNum(), false);
                Table.nativeSetLong(nativePtr, aVar.o, j3, nehopsHotelReservation.getStayDays(), false);
                String hotelName = nehopsHotelReservation.getHotelName();
                if (hotelName != null) {
                    Table.nativeSetString(nativePtr, aVar.p, j3, hotelName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.p, j3, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.q, j3, nehopsHotelReservation.getSmartCheckinFlag(), false);
                HotelSpot hotelSpot = nehopsHotelReservation.getHotelSpot();
                if (hotelSpot != null) {
                    Long lValueOf3 = map.get(hotelSpot);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelSpotRealmProxy.rn(m, hotelSpot, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.r, j3, lValueOf3.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.r, j3);
                }
                NehopsHotelRoom hotelRoom = nehopsHotelReservation.getHotelRoom();
                if (hotelRoom != null) {
                    Long lValueOf4 = map.get(hotelRoom);
                    if (lValueOf4 == null) {
                        lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelRoomRealmProxy.kn(m, hotelRoom, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.s, j3, lValueOf4.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.s, j3);
                }
                String analyticsName = nehopsHotelReservation.getAnalyticsName();
                if (analyticsName != null) {
                    Table.nativeSetString(nativePtr, aVar.t, j3, analyticsName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.t, j3, false);
                }
                String mapId = nehopsHotelReservation.getMapId();
                if (mapId != null) {
                    Table.nativeSetString(nativePtr, aVar.u, j3, mapId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.u, j3, false);
                }
                String latitude = nehopsHotelReservation.getLatitude();
                if (latitude != null) {
                    Table.nativeSetString(nativePtr, aVar.v, j3, latitude, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.v, j3, false);
                }
                String longitude = nehopsHotelReservation.getLongitude();
                if (longitude != null) {
                    Table.nativeSetString(nativePtr, aVar.w, j3, longitude, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.w, j3, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.x, j3, nehopsHotelReservation.getInsideMap(), false);
                Table.nativeSetLong(nativePtr, aVar.y, j3, nehopsHotelReservation.getIconRes(), false);
                Table.nativeSetLong(nativePtr, aVar.z, j3, nehopsHotelReservation.getSelectedIconRes(), false);
                String title = nehopsHotelReservation.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.A, j3, title, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.A, j3, false);
                }
                tableN1 = table;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelReservationRealmProxy yn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(NehopsHotelReservation.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelReservationRealmProxy jp_tokyodisneyresort_portalapp_domain_data_nehopshotelreservationrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelReservationRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_nehopshotelreservationrealmproxy;
    }

    static NehopsHotelReservation zn(M m, a aVar, NehopsHotelReservation nehopsHotelReservation, NehopsHotelReservation nehopsHotelReservation2, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(NehopsHotelReservation.class), set);
        osObjectBuilder.n1(aVar.e, nehopsHotelReservation2.getId());
        osObjectBuilder.b1(aVar.f, Boolean.valueOf(nehopsHotelReservation2.getOwner()));
        osObjectBuilder.n1(aVar.g, nehopsHotelReservation2.getUrl());
        W<RealmString> displayDates = nehopsHotelReservation2.getDisplayDates();
        if (displayDates != null) {
            W w = new W();
            for (int i = 0; i < displayDates.size(); i++) {
                RealmString realmString = displayDates.get(i);
                RealmString realmString2 = (RealmString) map.get(realmString);
                if (realmString2 != null) {
                    w.add(realmString2);
                } else {
                    w.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m.Y().h(RealmString.class), realmString, true, map, set));
                }
            }
            osObjectBuilder.m1(aVar.h, w);
        } else {
            osObjectBuilder.m1(aVar.h, new W());
        }
        osObjectBuilder.n1(aVar.i, nehopsHotelReservation2.getNehopsAccountNo());
        osObjectBuilder.n1(aVar.j, nehopsHotelReservation2.getNehopsReservationNo());
        osObjectBuilder.n1(aVar.k, nehopsHotelReservation2.getAgencyName());
        osObjectBuilder.n1(aVar.l, nehopsHotelReservation2.getHotelCodeValue());
        osObjectBuilder.d1(aVar.m, nehopsHotelReservation2.getUseDate());
        osObjectBuilder.h1(aVar.n, Integer.valueOf(nehopsHotelReservation2.getUseGuestNum()));
        osObjectBuilder.h1(aVar.o, Integer.valueOf(nehopsHotelReservation2.getStayDays()));
        osObjectBuilder.n1(aVar.p, nehopsHotelReservation2.getHotelName());
        osObjectBuilder.b1(aVar.q, Boolean.valueOf(nehopsHotelReservation2.getSmartCheckinFlag()));
        HotelSpot hotelSpot = nehopsHotelReservation2.getHotelSpot();
        if (hotelSpot == null) {
            osObjectBuilder.k1(aVar.r);
        } else {
            HotelSpot hotelSpot2 = (HotelSpot) map.get(hotelSpot);
            if (hotelSpot2 != null) {
                osObjectBuilder.l1(aVar.r, hotelSpot2);
            } else {
                osObjectBuilder.l1(aVar.r, jp_tokyodisneyresort_portalapp_domain_data_HotelSpotRealmProxy.kn(m, (jp_tokyodisneyresort_portalapp_domain_data_HotelSpotRealmProxy.a) m.Y().h(HotelSpot.class), hotelSpot, true, map, set));
            }
        }
        NehopsHotelRoom hotelRoom = nehopsHotelReservation2.getHotelRoom();
        if (hotelRoom == null) {
            osObjectBuilder.k1(aVar.s);
        } else {
            NehopsHotelRoom nehopsHotelRoom = (NehopsHotelRoom) map.get(hotelRoom);
            if (nehopsHotelRoom != null) {
                osObjectBuilder.l1(aVar.s, nehopsHotelRoom);
            } else {
                osObjectBuilder.l1(aVar.s, jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelRoomRealmProxy.dn(m, (jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelRoomRealmProxy.a) m.Y().h(NehopsHotelRoom.class), hotelRoom, true, map, set));
            }
        }
        osObjectBuilder.n1(aVar.t, nehopsHotelReservation2.getAnalyticsName());
        osObjectBuilder.n1(aVar.u, nehopsHotelReservation2.getMapId());
        osObjectBuilder.n1(aVar.v, nehopsHotelReservation2.getLatitude());
        osObjectBuilder.n1(aVar.w, nehopsHotelReservation2.getLongitude());
        osObjectBuilder.b1(aVar.x, Boolean.valueOf(nehopsHotelReservation2.getInsideMap()));
        osObjectBuilder.h1(aVar.y, Integer.valueOf(nehopsHotelReservation2.getIconRes()));
        osObjectBuilder.h1(aVar.z, Integer.valueOf(nehopsHotelReservation2.getSelectedIconRes()));
        osObjectBuilder.n1(aVar.A, nehopsHotelReservation2.getTitle());
        osObjectBuilder.p1();
        return nehopsHotelReservation;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    /* JADX INFO: renamed from: A */
    public String getUrl() {
        this.y.e().i();
        return this.y.f().O(this.x.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    /* JADX INFO: renamed from: A6 */
    public boolean getSmartCheckinFlag() {
        this.y.e().i();
        return this.y.f().D(this.x.q);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    /* JADX INFO: renamed from: C */
    public String getMapId() {
        this.y.e().i();
        return this.y.f().O(this.x.u);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    /* JADX INFO: renamed from: D */
    public int getSelectedIconRes() {
        this.y.e().i();
        return (int) this.y.f().E(this.x.z);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    public void Fg(String str) {
        if (!this.y.g()) {
            this.y.e().i();
            if (str == null) {
                this.y.f().n(this.x.k);
                return;
            } else {
                this.y.f().a(this.x.k, str);
                return;
            }
        }
        if (this.y.c()) {
            io.realm.internal.q qVarF = this.y.f();
            if (str == null) {
                qVarF.b().N(this.x.k, qVarF.T(), true);
            } else {
                qVarF.b().O(this.x.k, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    public void I(boolean z) {
        if (!this.y.g()) {
            this.y.e().i();
            this.y.f().x(this.x.f, z);
        } else if (this.y.c()) {
            io.realm.internal.q qVarF = this.y.f();
            qVarF.b().I(this.x.f, qVarF.T(), z, true);
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.y != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.x = (a) dVar.c();
        J<NehopsHotelReservation> j = new J<>(this);
        this.y = j;
        j.m(dVar.e());
        this.y.n(dVar.f());
        this.y.j(dVar.b());
        this.y.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    /* JADX INFO: renamed from: L */
    public boolean getOwner() {
        this.y.e().i();
        return this.y.f().D(this.x.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    public void N(String str) {
        if (this.y.g()) {
            return;
        }
        this.y.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    /* JADX INFO: renamed from: N5 */
    public HotelSpot getHotelSpot() {
        this.y.e().i();
        if (this.y.f().N(this.x.r)) {
            return null;
        }
        return (HotelSpot) this.y.e().Q(HotelSpot.class, this.y.f().q(this.x.r), false, Collections.EMPTY_LIST);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    public void O4(HotelSpot hotelSpot) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.y.e();
        if (!this.y.g()) {
            this.y.e().i();
            if (hotelSpot == 0) {
                this.y.f().J(this.x.r);
                return;
            } else {
                this.y.b(hotelSpot);
                this.y.f().i(this.x.r, ((io.realm.internal.o) hotelSpot).wd().f().T());
                return;
            }
        }
        if (this.y.c()) {
            if (this.y.d().contains("hotelSpot")) {
                abstractC1490c0 = hotelSpot;
                return;
            }
            if (hotelSpot != 0) {
                boolean zWm = AbstractC1490c0.Wm(hotelSpot);
                abstractC1490c0 = hotelSpot;
                if (!zWm) {
                    abstractC1490c0 = (HotelSpot) m.b1(hotelSpot, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.y.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.x.r);
            } else {
                this.y.b(abstractC1490c0);
                qVarF.b().L(this.x.r, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    /* JADX INFO: renamed from: P3 */
    public String getHotelCodeValue() {
        this.y.e().i();
        return this.y.f().O(this.x.l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    /* JADX INFO: renamed from: P5 */
    public String getHotelName() {
        this.y.e().i();
        return this.y.f().O(this.x.p);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    /* JADX INFO: renamed from: Qi */
    public String getNehopsReservationNo() {
        this.y.e().i();
        return this.y.f().O(this.x.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    /* JADX INFO: renamed from: S4 */
    public NehopsHotelRoom getHotelRoom() {
        this.y.e().i();
        if (this.y.f().N(this.x.s)) {
            return null;
        }
        return (NehopsHotelRoom) this.y.e().Q(NehopsHotelRoom.class, this.y.f().q(this.x.s), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    public void S8(String str) {
        if (!this.y.g()) {
            this.y.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'nehopsReservationNo' to null.");
            }
            this.y.f().a(this.x.j, str);
            return;
        }
        if (this.y.c()) {
            io.realm.internal.q qVarF = this.y.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'nehopsReservationNo' to null.");
            }
            qVarF.b().O(this.x.j, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    /* JADX INFO: renamed from: Uj */
    public int getUseGuestNum() {
        this.y.e().i();
        return (int) this.y.f().E(this.x.n);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    public void V4(boolean z) {
        if (!this.y.g()) {
            this.y.e().i();
            this.y.f().x(this.x.q, z);
        } else if (this.y.c()) {
            io.realm.internal.q qVarF = this.y.f();
            qVarF.b().I(this.x.q, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    public void X5(String str) {
        if (!this.y.g()) {
            this.y.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'hotelName' to null.");
            }
            this.y.f().a(this.x.p, str);
            return;
        }
        if (this.y.c()) {
            io.realm.internal.q qVarF = this.y.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'hotelName' to null.");
            }
            qVarF.b().O(this.x.p, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    /* JADX INFO: renamed from: a */
    public String getId() {
        this.y.e().i();
        return this.y.f().O(this.x.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    public void a0(Date date) {
        if (!this.y.g()) {
            this.y.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'useDate' to null.");
            }
            this.y.f().t(this.x.m, date);
            return;
        }
        if (this.y.c()) {
            io.realm.internal.q qVarF = this.y.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'useDate' to null.");
            }
            qVarF.b().J(this.x.m, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    /* JADX INFO: renamed from: d0 */
    public W<RealmString> getDisplayDates() {
        this.y.e().i();
        W<RealmString> w = this.z;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.y.f().G(this.x.h), this.y.e());
        this.z = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    /* JADX INFO: renamed from: fh */
    public String getAgencyName() {
        this.y.e().i();
        return this.y.f().O(this.x.k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    /* JADX INFO: renamed from: gi */
    public String getNehopsAccountNo() {
        this.y.e().i();
        return this.y.f().O(this.x.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    public void i(String str) {
        if (!this.y.g()) {
            this.y.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            this.y.f().a(this.x.A, str);
            return;
        }
        if (this.y.c()) {
            io.realm.internal.q qVarF = this.y.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            qVarF.b().O(this.x.A, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    /* JADX INFO: renamed from: i0 */
    public Date getUseDate() {
        this.y.e().i();
        return this.y.f().H(this.x.m);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    public void i7(String str) {
        if (!this.y.g()) {
            this.y.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'nehopsAccountNo' to null.");
            }
            this.y.f().a(this.x.i, str);
            return;
        }
        if (this.y.c()) {
            io.realm.internal.q qVarF = this.y.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'nehopsAccountNo' to null.");
            }
            qVarF.b().O(this.x.i, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    /* JADX INFO: renamed from: j */
    public String getTitle() {
        this.y.e().i();
        return this.y.f().O(this.x.A);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    public void jd(NehopsHotelRoom nehopsHotelRoom) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.y.e();
        if (!this.y.g()) {
            this.y.e().i();
            if (nehopsHotelRoom == 0) {
                this.y.f().J(this.x.s);
                return;
            } else {
                this.y.b(nehopsHotelRoom);
                this.y.f().i(this.x.s, ((io.realm.internal.o) nehopsHotelRoom).wd().f().T());
                return;
            }
        }
        if (this.y.c()) {
            if (this.y.d().contains("hotelRoom")) {
                abstractC1490c0 = nehopsHotelRoom;
                return;
            }
            if (nehopsHotelRoom != 0) {
                boolean zWm = AbstractC1490c0.Wm(nehopsHotelRoom);
                abstractC1490c0 = nehopsHotelRoom;
                if (!zWm) {
                    abstractC1490c0 = (NehopsHotelRoom) m.Z0(nehopsHotelRoom, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.y.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.x.s);
            } else {
                this.y.b(abstractC1490c0);
                qVarF.b().L(this.x.s, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    public void k0(W<RealmString> w) {
        int i = 0;
        if (this.y.g()) {
            if (!this.y.c() || this.y.d().contains("displayDates")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.y.e();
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
        this.y.e().i();
        OsList osListG = this.y.f().G(this.x.h);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.y.b(z);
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
            this.y.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    /* JADX INFO: renamed from: m */
    public String getLatitude() {
        this.y.e().i();
        return this.y.f().O(this.x.v);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    /* JADX INFO: renamed from: n */
    public String getLongitude() {
        this.y.e().i();
        return this.y.f().O(this.x.w);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    public void o(String str) {
        if (!this.y.g()) {
            this.y.e().i();
            if (str == null) {
                this.y.f().n(this.x.w);
                return;
            } else {
                this.y.f().a(this.x.w, str);
                return;
            }
        }
        if (this.y.c()) {
            io.realm.internal.q qVarF = this.y.f();
            if (str == null) {
                qVarF.b().N(this.x.w, qVarF.T(), true);
            } else {
                qVarF.b().O(this.x.w, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    public void ol(int i) {
        if (!this.y.g()) {
            this.y.e().i();
            this.y.f().j(this.x.n, i);
        } else if (this.y.c()) {
            io.realm.internal.q qVarF = this.y.f();
            qVarF.b().M(this.x.n, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    public void p(String str) {
        if (!this.y.g()) {
            this.y.e().i();
            if (str == null) {
                this.y.f().n(this.x.v);
                return;
            } else {
                this.y.f().a(this.x.v, str);
                return;
            }
        }
        if (this.y.c()) {
            io.realm.internal.q qVarF = this.y.f();
            if (str == null) {
                qVarF.b().N(this.x.v, qVarF.T(), true);
            } else {
                qVarF.b().O(this.x.v, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    public void q(String str) {
        if (!this.y.g()) {
            this.y.e().i();
            if (str == null) {
                this.y.f().n(this.x.t);
                return;
            } else {
                this.y.f().a(this.x.t, str);
                return;
            }
        }
        if (this.y.c()) {
            io.realm.internal.q qVarF = this.y.f();
            if (str == null) {
                qVarF.b().N(this.x.t, qVarF.T(), true);
            } else {
                qVarF.b().O(this.x.t, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    /* JADX INFO: renamed from: r */
    public String getAnalyticsName() {
        this.y.e().i();
        return this.y.f().O(this.x.t);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    /* JADX INFO: renamed from: s */
    public boolean getInsideMap() {
        this.y.e().i();
        return this.y.f().D(this.x.x);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    public void t(boolean z) {
        if (!this.y.g()) {
            this.y.e().i();
            this.y.f().x(this.x.x, z);
        } else if (this.y.c()) {
            io.realm.internal.q qVarF = this.y.f();
            qVarF.b().I(this.x.x, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    public void u(String str) {
        if (!this.y.g()) {
            this.y.e().i();
            if (str == null) {
                this.y.f().n(this.x.g);
                return;
            } else {
                this.y.f().a(this.x.g, str);
                return;
            }
        }
        if (this.y.c()) {
            io.realm.internal.q qVarF = this.y.f();
            if (str == null) {
                qVarF.b().N(this.x.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.x.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    /* JADX INFO: renamed from: v */
    public int getIconRes() {
        this.y.e().i();
        return (int) this.y.f().E(this.x.y);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    /* JADX INFO: renamed from: v5 */
    public int getStayDays() {
        this.y.e().i();
        return (int) this.y.f().E(this.x.o);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    public void vf(int i) {
        if (!this.y.g()) {
            this.y.e().i();
            this.y.f().j(this.x.o, i);
        } else if (this.y.c()) {
            io.realm.internal.q qVarF = this.y.f();
            qVarF.b().M(this.x.o, qVarF.T(), i, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.y;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    public void x(int i) {
        if (!this.y.g()) {
            this.y.e().i();
            this.y.f().j(this.x.z, i);
        } else if (this.y.c()) {
            io.realm.internal.q qVarF = this.y.f();
            qVarF.b().M(this.x.z, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    public void y(int i) {
        if (!this.y.g()) {
            this.y.e().i();
            this.y.f().j(this.x.y, i);
        } else if (this.y.c()) {
            io.realm.internal.q qVarF = this.y.f();
            qVarF.b().M(this.x.y, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    public void z(String str) {
        if (!this.y.g()) {
            this.y.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'mapId' to null.");
            }
            this.y.f().a(this.x.u, str);
            return;
        }
        if (this.y.c()) {
            io.realm.internal.q qVarF = this.y.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'mapId' to null.");
            }
            qVarF.b().O(this.x.u, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation, io.realm.H2
    public void z3(String str) {
        if (!this.y.g()) {
            this.y.e().i();
            if (str == null) {
                this.y.f().n(this.x.l);
                return;
            } else {
                this.y.f().a(this.x.l, str);
                return;
            }
        }
        if (this.y.c()) {
            io.realm.internal.q qVarF = this.y.f();
            if (str == null) {
                qVarF.b().N(this.x.l, qVarF.T(), true);
            } else {
                qVarF.b().O(this.x.l, qVarF.T(), str, true);
            }
        }
    }
}
