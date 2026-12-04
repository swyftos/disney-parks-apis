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
import jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.HotelRoom;
import jp.tokyodisneyresort.portalapp.domain.data.HotelSpot;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_HotelReservationV2RealmProxy extends HotelReservationV2 implements io.realm.internal.o, InterfaceC1618v2 {
    private static final OsObjectSchemaInfo G = vn();
    private a C;
    private J<HotelReservationV2> D;
    private W<RealmString> E;
    private W<RealmString> F;

    static final class a extends io.realm.internal.c {
        long A;
        long B;
        long C;
        long D;
        long E;
        long F;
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
            super(28);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("HotelReservationV2");
            this.e = a("id", "id", osObjectSchemaInfoB);
            this.f = a("owner", "owner", osObjectSchemaInfoB);
            this.g = a("url", "url", osObjectSchemaInfoB);
            this.h = a("displayDates", "displayDates", osObjectSchemaInfoB);
            this.i = a("receiptNo", "receiptNo", osObjectSchemaInfoB);
            this.j = a("reservationNo", "reservationNo", osObjectSchemaInfoB);
            this.k = a("receiptDatetime", "receiptDatetime", osObjectSchemaInfoB);
            this.l = a("changeReceiptDatetime", "changeReceiptDatetime", osObjectSchemaInfoB);
            this.m = a("reservationName", "reservationName", osObjectSchemaInfoB);
            this.n = a("allInclusive", "allInclusive", osObjectSchemaInfoB);
            this.o = a("hotelSpot", "hotelSpot", osObjectSchemaInfoB);
            this.p = a("useDate", "useDate", osObjectSchemaInfoB);
            this.q = a("adultNum", "adultNum", osObjectSchemaInfoB);
            this.r = a("childNum", "childNum", osObjectSchemaInfoB);
            this.s = a("childDetails", "childDetails", osObjectSchemaInfoB);
            this.t = a("hotelCodeValue", "hotelCodeValue", osObjectSchemaInfoB);
            this.u = a("hotelName", "hotelName", osObjectSchemaInfoB);
            this.v = a("smartCheckinFlag", "smartCheckinFlag", osObjectSchemaInfoB);
            this.w = a("stayDays", "stayDays", osObjectSchemaInfoB);
            this.x = a("hotelRoom", "hotelRoom", osObjectSchemaInfoB);
            this.y = a("analyticsName", "analyticsName", osObjectSchemaInfoB);
            this.z = a("mapId", "mapId", osObjectSchemaInfoB);
            this.A = a("latitude", "latitude", osObjectSchemaInfoB);
            this.B = a("longitude", "longitude", osObjectSchemaInfoB);
            this.C = a("insideMap", "insideMap", osObjectSchemaInfoB);
            this.D = a("iconRes", "iconRes", osObjectSchemaInfoB);
            this.E = a("selectedIconRes", "selectedIconRes", osObjectSchemaInfoB);
            this.F = a("title", "title", osObjectSchemaInfoB);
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
            aVar2.B = aVar.B;
            aVar2.C = aVar.C;
            aVar2.D = aVar.D;
            aVar2.E = aVar.E;
            aVar2.F = aVar.F;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_HotelReservationV2RealmProxy() {
        this.D.k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void An(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        long j;
        long j2;
        long j3;
        long j4;
        Table table;
        long j9;
        long j10;
        long j11;
        Table tableN1 = m.n1(HotelReservationV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(HotelReservationV2.class);
        long j12 = aVar.e;
        while (it.hasNext()) {
            HotelReservationV2 hotelReservationV2 = (HotelReservationV2) it.next();
            if (!map.containsKey(hotelReservationV2)) {
                if ((hotelReservationV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(hotelReservationV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) hotelReservationV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(hotelReservationV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                String id = hotelReservationV2.getId();
                long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j12, id) : -1L;
                if (jNativeFindFirstString == -1) {
                    jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j12, id);
                }
                long j13 = jNativeFindFirstString;
                map.put(hotelReservationV2, Long.valueOf(j13));
                Table.nativeSetBoolean(nativePtr, aVar.f, j13, hotelReservationV2.getOwner(), false);
                String url = hotelReservationV2.getUrl();
                if (url != null) {
                    Table.nativeSetString(nativePtr, aVar.g, j13, url, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, j13, false);
                }
                OsList osList = new OsList(tableN1.v(j13), aVar.h);
                W<RealmString> displayDates = hotelReservationV2.getDisplayDates();
                if (displayDates == null || displayDates.size() != osList.Y()) {
                    j = nativePtr;
                    j2 = j13;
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
                        nativePtr = nativePtr;
                        j13 = j13;
                    }
                    j = nativePtr;
                    j2 = j13;
                }
                String receiptNo = hotelReservationV2.getReceiptNo();
                if (receiptNo != null) {
                    j3 = j;
                    j4 = j2;
                    Table.nativeSetString(j3, aVar.i, j4, receiptNo, false);
                } else {
                    j3 = j;
                    j4 = j2;
                    Table.nativeSetNull(j3, aVar.i, j4, false);
                }
                String reservationNo = hotelReservationV2.getReservationNo();
                if (reservationNo != null) {
                    Table.nativeSetString(j3, aVar.j, j4, reservationNo, false);
                } else {
                    Table.nativeSetNull(j3, aVar.j, j4, false);
                }
                Date receiptDatetime = hotelReservationV2.getReceiptDatetime();
                if (receiptDatetime != null) {
                    Table.nativeSetTimestamp(j3, aVar.k, j4, receiptDatetime.getTime(), false);
                } else {
                    Table.nativeSetNull(j3, aVar.k, j4, false);
                }
                Date changeReceiptDatetime = hotelReservationV2.getChangeReceiptDatetime();
                if (changeReceiptDatetime != null) {
                    Table.nativeSetTimestamp(j3, aVar.l, j4, changeReceiptDatetime.getTime(), false);
                } else {
                    Table.nativeSetNull(j3, aVar.l, j4, false);
                }
                String reservationName = hotelReservationV2.getReservationName();
                if (reservationName != null) {
                    Table.nativeSetString(j3, aVar.m, j4, reservationName, false);
                } else {
                    Table.nativeSetNull(j3, aVar.m, j4, false);
                }
                Table.nativeSetBoolean(j3, aVar.n, j4, hotelReservationV2.getAllInclusive(), false);
                HotelSpot hotelSpot = hotelReservationV2.getHotelSpot();
                if (hotelSpot != null) {
                    Long lValueOf3 = map.get(hotelSpot);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelSpotRealmProxy.rn(m, hotelSpot, map));
                    }
                    Table.nativeSetLink(j3, aVar.o, j4, lValueOf3.longValue(), false);
                } else {
                    Table.nativeNullifyLink(j3, aVar.o, j4);
                }
                Date useDate = hotelReservationV2.getUseDate();
                if (useDate != null) {
                    Table.nativeSetTimestamp(j3, aVar.p, j4, useDate.getTime(), false);
                } else {
                    Table.nativeSetNull(j3, aVar.p, j4, false);
                }
                Integer adultNum = hotelReservationV2.getAdultNum();
                if (adultNum != null) {
                    Table.nativeSetLong(j3, aVar.q, j4, adultNum.longValue(), false);
                } else {
                    Table.nativeSetNull(j3, aVar.q, j4, false);
                }
                Integer childNum = hotelReservationV2.getChildNum();
                if (childNum != null) {
                    Table.nativeSetLong(j3, aVar.r, j4, childNum.longValue(), false);
                } else {
                    Table.nativeSetNull(j3, aVar.r, j4, false);
                }
                OsList osList2 = new OsList(tableN1.v(j4), aVar.s);
                W<RealmString> childDetails = hotelReservationV2.getChildDetails();
                if (childDetails == null || childDetails.size() != osList2.Y()) {
                    table = tableN1;
                    j9 = j3;
                    j10 = j4;
                    osList2.K();
                    if (childDetails != null) {
                        for (RealmString realmString3 : childDetails) {
                            Long lValueOf4 = map.get(realmString3);
                            if (lValueOf4 == null) {
                                lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString3, map));
                            }
                            osList2.k(lValueOf4.longValue());
                        }
                    }
                } else {
                    int size2 = childDetails.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        RealmString realmString4 = childDetails.get(i2);
                        Long lValueOf5 = map.get(realmString4);
                        if (lValueOf5 == null) {
                            lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString4, map));
                        }
                        osList2.V(i2, lValueOf5.longValue());
                        i2++;
                        childDetails = childDetails;
                        tableN1 = tableN1;
                        j3 = j3;
                        j4 = j4;
                    }
                    table = tableN1;
                    j9 = j3;
                    j10 = j4;
                }
                String hotelCodeValue = hotelReservationV2.getHotelCodeValue();
                if (hotelCodeValue != null) {
                    nativePtr = j9;
                    j11 = j10;
                    Table.nativeSetString(nativePtr, aVar.t, j11, hotelCodeValue, false);
                } else {
                    nativePtr = j9;
                    j11 = j10;
                    Table.nativeSetNull(nativePtr, aVar.t, j11, false);
                }
                String hotelName = hotelReservationV2.getHotelName();
                if (hotelName != null) {
                    Table.nativeSetString(nativePtr, aVar.u, j11, hotelName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.u, j11, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.v, j11, hotelReservationV2.getSmartCheckinFlag(), false);
                Integer stayDays = hotelReservationV2.getStayDays();
                if (stayDays != null) {
                    Table.nativeSetLong(nativePtr, aVar.w, j11, stayDays.longValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.w, j11, false);
                }
                HotelRoom hotelRoom = hotelReservationV2.getHotelRoom();
                if (hotelRoom != null) {
                    Long lValueOf6 = map.get(hotelRoom);
                    if (lValueOf6 == null) {
                        lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelRoomRealmProxy.ln(m, hotelRoom, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.x, j11, lValueOf6.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.x, j11);
                }
                String analyticsName = hotelReservationV2.getAnalyticsName();
                if (analyticsName != null) {
                    Table.nativeSetString(nativePtr, aVar.y, j11, analyticsName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.y, j11, false);
                }
                String mapId = hotelReservationV2.getMapId();
                if (mapId != null) {
                    Table.nativeSetString(nativePtr, aVar.z, j11, mapId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.z, j11, false);
                }
                String latitude = hotelReservationV2.getLatitude();
                if (latitude != null) {
                    Table.nativeSetString(nativePtr, aVar.A, j11, latitude, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.A, j11, false);
                }
                String longitude = hotelReservationV2.getLongitude();
                if (longitude != null) {
                    Table.nativeSetString(nativePtr, aVar.B, j11, longitude, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.B, j11, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.C, j11, hotelReservationV2.getInsideMap(), false);
                Table.nativeSetLong(nativePtr, aVar.D, j11, hotelReservationV2.getIconRes(), false);
                Table.nativeSetLong(nativePtr, aVar.E, j11, hotelReservationV2.getSelectedIconRes(), false);
                String title = hotelReservationV2.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.F, j11, title, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.F, j11, false);
                }
                tableN1 = table;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_HotelReservationV2RealmProxy Bn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(HotelReservationV2.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_HotelReservationV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_hotelreservationv2realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_HotelReservationV2RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_hotelreservationv2realmproxy;
    }

    static HotelReservationV2 Cn(M m, a aVar, HotelReservationV2 hotelReservationV2, HotelReservationV2 hotelReservationV3, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        Set<EnumC1610u> set2 = set;
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(HotelReservationV2.class), set2);
        osObjectBuilder.n1(aVar.e, hotelReservationV3.getId());
        osObjectBuilder.b1(aVar.f, Boolean.valueOf(hotelReservationV3.getOwner()));
        osObjectBuilder.n1(aVar.g, hotelReservationV3.getUrl());
        W<RealmString> displayDates = hotelReservationV3.getDisplayDates();
        if (displayDates != null) {
            W w = new W();
            int i = 0;
            while (i < displayDates.size()) {
                RealmString realmString = displayDates.get(i);
                RealmString realmString2 = (RealmString) map.get(realmString);
                if (realmString2 != null) {
                    w.add(realmString2);
                } else {
                    w.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m.Y().h(RealmString.class), realmString, true, map, set2));
                }
                i++;
                set2 = set;
            }
            osObjectBuilder.m1(aVar.h, w);
        } else {
            osObjectBuilder.m1(aVar.h, new W());
        }
        osObjectBuilder.n1(aVar.i, hotelReservationV3.getReceiptNo());
        osObjectBuilder.n1(aVar.j, hotelReservationV3.getReservationNo());
        osObjectBuilder.d1(aVar.k, hotelReservationV3.getReceiptDatetime());
        osObjectBuilder.d1(aVar.l, hotelReservationV3.getChangeReceiptDatetime());
        osObjectBuilder.n1(aVar.m, hotelReservationV3.getReservationName());
        osObjectBuilder.b1(aVar.n, Boolean.valueOf(hotelReservationV3.getAllInclusive()));
        HotelSpot hotelSpot = hotelReservationV3.getHotelSpot();
        if (hotelSpot == null) {
            osObjectBuilder.k1(aVar.o);
        } else {
            HotelSpot hotelSpot2 = (HotelSpot) map.get(hotelSpot);
            if (hotelSpot2 != null) {
                osObjectBuilder.l1(aVar.o, hotelSpot2);
            } else {
                osObjectBuilder.l1(aVar.o, jp_tokyodisneyresort_portalapp_domain_data_HotelSpotRealmProxy.kn(m, (jp_tokyodisneyresort_portalapp_domain_data_HotelSpotRealmProxy.a) m.Y().h(HotelSpot.class), hotelSpot, true, map, set));
            }
        }
        osObjectBuilder.d1(aVar.p, hotelReservationV3.getUseDate());
        osObjectBuilder.h1(aVar.q, hotelReservationV3.getAdultNum());
        osObjectBuilder.h1(aVar.r, hotelReservationV3.getChildNum());
        W<RealmString> childDetails = hotelReservationV3.getChildDetails();
        if (childDetails != null) {
            W w2 = new W();
            for (int i2 = 0; i2 < childDetails.size(); i2++) {
                RealmString realmString3 = childDetails.get(i2);
                RealmString realmString4 = (RealmString) map.get(realmString3);
                if (realmString4 != null) {
                    w2.add(realmString4);
                } else {
                    w2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m.Y().h(RealmString.class), realmString3, true, map, set));
                }
            }
            osObjectBuilder.m1(aVar.s, w2);
        } else {
            osObjectBuilder.m1(aVar.s, new W());
        }
        osObjectBuilder.n1(aVar.t, hotelReservationV3.getHotelCodeValue());
        osObjectBuilder.n1(aVar.u, hotelReservationV3.getHotelName());
        osObjectBuilder.b1(aVar.v, Boolean.valueOf(hotelReservationV3.getSmartCheckinFlag()));
        osObjectBuilder.h1(aVar.w, hotelReservationV3.getStayDays());
        HotelRoom hotelRoom = hotelReservationV3.getHotelRoom();
        if (hotelRoom == null) {
            osObjectBuilder.k1(aVar.x);
        } else {
            HotelRoom hotelRoom2 = (HotelRoom) map.get(hotelRoom);
            if (hotelRoom2 != null) {
                osObjectBuilder.l1(aVar.x, hotelRoom2);
            } else {
                osObjectBuilder.l1(aVar.x, jp_tokyodisneyresort_portalapp_domain_data_HotelRoomRealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_data_HotelRoomRealmProxy.a) m.Y().h(HotelRoom.class), hotelRoom, true, map, set));
            }
        }
        osObjectBuilder.n1(aVar.y, hotelReservationV3.getAnalyticsName());
        osObjectBuilder.n1(aVar.z, hotelReservationV3.getMapId());
        osObjectBuilder.n1(aVar.A, hotelReservationV3.getLatitude());
        osObjectBuilder.n1(aVar.B, hotelReservationV3.getLongitude());
        osObjectBuilder.b1(aVar.C, Boolean.valueOf(hotelReservationV3.getInsideMap()));
        osObjectBuilder.h1(aVar.D, Integer.valueOf(hotelReservationV3.getIconRes()));
        osObjectBuilder.h1(aVar.E, Integer.valueOf(hotelReservationV3.getSelectedIconRes()));
        osObjectBuilder.n1(aVar.F, hotelReservationV3.getTitle());
        osObjectBuilder.p1();
        return hotelReservationV2;
    }

    public static HotelReservationV2 rn(M m, a aVar, HotelReservationV2 hotelReservationV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(hotelReservationV2);
        if (oVar != null) {
            return (HotelReservationV2) oVar;
        }
        Set<EnumC1610u> set2 = set;
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(HotelReservationV2.class), set2);
        osObjectBuilder.n1(aVar.e, hotelReservationV2.getId());
        osObjectBuilder.b1(aVar.f, Boolean.valueOf(hotelReservationV2.getOwner()));
        osObjectBuilder.n1(aVar.g, hotelReservationV2.getUrl());
        osObjectBuilder.n1(aVar.i, hotelReservationV2.getReceiptNo());
        osObjectBuilder.n1(aVar.j, hotelReservationV2.getReservationNo());
        osObjectBuilder.d1(aVar.k, hotelReservationV2.getReceiptDatetime());
        osObjectBuilder.d1(aVar.l, hotelReservationV2.getChangeReceiptDatetime());
        osObjectBuilder.n1(aVar.m, hotelReservationV2.getReservationName());
        osObjectBuilder.b1(aVar.n, Boolean.valueOf(hotelReservationV2.getAllInclusive()));
        osObjectBuilder.d1(aVar.p, hotelReservationV2.getUseDate());
        osObjectBuilder.h1(aVar.q, hotelReservationV2.getAdultNum());
        osObjectBuilder.h1(aVar.r, hotelReservationV2.getChildNum());
        osObjectBuilder.n1(aVar.t, hotelReservationV2.getHotelCodeValue());
        osObjectBuilder.n1(aVar.u, hotelReservationV2.getHotelName());
        osObjectBuilder.b1(aVar.v, Boolean.valueOf(hotelReservationV2.getSmartCheckinFlag()));
        osObjectBuilder.h1(aVar.w, hotelReservationV2.getStayDays());
        osObjectBuilder.n1(aVar.y, hotelReservationV2.getAnalyticsName());
        osObjectBuilder.n1(aVar.z, hotelReservationV2.getMapId());
        osObjectBuilder.n1(aVar.A, hotelReservationV2.getLatitude());
        osObjectBuilder.n1(aVar.B, hotelReservationV2.getLongitude());
        osObjectBuilder.b1(aVar.C, Boolean.valueOf(hotelReservationV2.getInsideMap()));
        osObjectBuilder.h1(aVar.D, Integer.valueOf(hotelReservationV2.getIconRes()));
        osObjectBuilder.h1(aVar.E, Integer.valueOf(hotelReservationV2.getSelectedIconRes()));
        osObjectBuilder.n1(aVar.F, hotelReservationV2.getTitle());
        jp_tokyodisneyresort_portalapp_domain_data_HotelReservationV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_hotelreservationv2realmproxyBn = Bn(m, osObjectBuilder.o1());
        map.put(hotelReservationV2, jp_tokyodisneyresort_portalapp_domain_data_hotelreservationv2realmproxyBn);
        W<RealmString> displayDates = hotelReservationV2.getDisplayDates();
        if (displayDates != null) {
            W<RealmString> displayDates2 = jp_tokyodisneyresort_portalapp_domain_data_hotelreservationv2realmproxyBn.getDisplayDates();
            displayDates2.clear();
            int i = 0;
            while (i < displayDates.size()) {
                RealmString realmString = displayDates.get(i);
                RealmString realmString2 = (RealmString) map.get(realmString);
                if (realmString2 != null) {
                    displayDates2.add(realmString2);
                } else {
                    displayDates2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m.Y().h(RealmString.class), realmString, z, map, set2));
                }
                i++;
                set2 = set;
            }
        }
        HotelSpot hotelSpot = hotelReservationV2.getHotelSpot();
        if (hotelSpot == null) {
            jp_tokyodisneyresort_portalapp_domain_data_hotelreservationv2realmproxyBn.O4(null);
        } else {
            HotelSpot hotelSpot2 = (HotelSpot) map.get(hotelSpot);
            if (hotelSpot2 != null) {
                jp_tokyodisneyresort_portalapp_domain_data_hotelreservationv2realmproxyBn.O4(hotelSpot2);
            } else {
                jp_tokyodisneyresort_portalapp_domain_data_hotelreservationv2realmproxyBn.O4(jp_tokyodisneyresort_portalapp_domain_data_HotelSpotRealmProxy.kn(m, (jp_tokyodisneyresort_portalapp_domain_data_HotelSpotRealmProxy.a) m.Y().h(HotelSpot.class), hotelSpot, z, map, set));
            }
        }
        W<RealmString> childDetails = hotelReservationV2.getChildDetails();
        if (childDetails != null) {
            W<RealmString> childDetails2 = jp_tokyodisneyresort_portalapp_domain_data_hotelreservationv2realmproxyBn.getChildDetails();
            childDetails2.clear();
            for (int i2 = 0; i2 < childDetails.size(); i2++) {
                RealmString realmString3 = childDetails.get(i2);
                RealmString realmString4 = (RealmString) map.get(realmString3);
                if (realmString4 != null) {
                    childDetails2.add(realmString4);
                } else {
                    childDetails2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m.Y().h(RealmString.class), realmString3, z, map, set));
                }
            }
        }
        HotelRoom hotelRoom = hotelReservationV2.getHotelRoom();
        if (hotelRoom == null) {
            jp_tokyodisneyresort_portalapp_domain_data_hotelreservationv2realmproxyBn.Ye(null);
            return jp_tokyodisneyresort_portalapp_domain_data_hotelreservationv2realmproxyBn;
        }
        HotelRoom hotelRoom2 = (HotelRoom) map.get(hotelRoom);
        if (hotelRoom2 != null) {
            jp_tokyodisneyresort_portalapp_domain_data_hotelreservationv2realmproxyBn.Ye(hotelRoom2);
            return jp_tokyodisneyresort_portalapp_domain_data_hotelreservationv2realmproxyBn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_hotelreservationv2realmproxyBn.Ye(jp_tokyodisneyresort_portalapp_domain_data_HotelRoomRealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_data_HotelRoomRealmProxy.a) m.Y().h(HotelRoom.class), hotelRoom, z, map, set));
        return jp_tokyodisneyresort_portalapp_domain_data_hotelreservationv2realmproxyBn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static HotelReservationV2 sn(M m, a aVar, HotelReservationV2 hotelReservationV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((hotelReservationV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(hotelReservationV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) hotelReservationV2;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return hotelReservationV2;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(hotelReservationV2);
        if (oVar2 != null) {
            return (HotelReservationV2) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_HotelReservationV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_hotelreservationv2realmproxy = null;
        if (z) {
            Table tableN1 = m.n1(HotelReservationV2.class);
            long jI = tableN1.i(aVar.e, hotelReservationV2.getId());
            if (jI == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jI), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_hotelreservationv2realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_HotelReservationV2RealmProxy();
                    map.put(hotelReservationV2, jp_tokyodisneyresort_portalapp_domain_data_hotelreservationv2realmproxy);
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
        return z2 ? Cn(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_hotelreservationv2realmproxy, hotelReservationV2, map, set) : rn(m, aVar, hotelReservationV2, z, map, set);
    }

    public static a tn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static HotelReservationV2 un(HotelReservationV2 hotelReservationV2, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        HotelReservationV2 hotelReservationV3;
        if (i > i2 || hotelReservationV2 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(hotelReservationV2);
        if (aVar == null) {
            hotelReservationV3 = new HotelReservationV2();
            map.put(hotelReservationV2, new io.realm.internal.o.a<>(i, hotelReservationV3));
        } else {
            if (i >= aVar.a) {
                return (HotelReservationV2) aVar.b;
            }
            HotelReservationV2 hotelReservationV4 = (HotelReservationV2) aVar.b;
            aVar.a = i;
            hotelReservationV3 = hotelReservationV4;
        }
        hotelReservationV3.N(hotelReservationV2.getId());
        hotelReservationV3.I(hotelReservationV2.getOwner());
        hotelReservationV3.u(hotelReservationV2.getUrl());
        if (i == i2) {
            hotelReservationV3.k0(null);
        } else {
            W<RealmString> displayDates = hotelReservationV2.getDisplayDates();
            W<RealmString> w = new W<>();
            hotelReservationV3.k0(w);
            int i3 = i + 1;
            int size = displayDates.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(displayDates.get(i4), i3, i2, map));
            }
        }
        hotelReservationV3.h0(hotelReservationV2.getReceiptNo());
        hotelReservationV3.Q0(hotelReservationV2.getReservationNo());
        hotelReservationV3.w0(hotelReservationV2.getReceiptDatetime());
        hotelReservationV3.B0(hotelReservationV2.getChangeReceiptDatetime());
        hotelReservationV3.F0(hotelReservationV2.getReservationName());
        hotelReservationV3.E0(hotelReservationV2.getAllInclusive());
        int i9 = i + 1;
        hotelReservationV3.O4(jp_tokyodisneyresort_portalapp_domain_data_HotelSpotRealmProxy.mn(hotelReservationV2.getHotelSpot(), i9, i2, map));
        hotelReservationV3.a0(hotelReservationV2.getUseDate());
        hotelReservationV3.C1(hotelReservationV2.getAdultNum());
        hotelReservationV3.z1(hotelReservationV2.getChildNum());
        if (i == i2) {
            hotelReservationV3.o1(null);
        } else {
            W<RealmString> childDetails = hotelReservationV2.getChildDetails();
            W<RealmString> w2 = new W<>();
            hotelReservationV3.o1(w2);
            int size2 = childDetails.size();
            for (int i10 = 0; i10 < size2; i10++) {
                w2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(childDetails.get(i10), i9, i2, map));
            }
        }
        hotelReservationV3.z3(hotelReservationV2.getHotelCodeValue());
        hotelReservationV3.X5(hotelReservationV2.getHotelName());
        hotelReservationV3.V4(hotelReservationV2.getSmartCheckinFlag());
        hotelReservationV3.Li(hotelReservationV2.getStayDays());
        hotelReservationV3.Ye(jp_tokyodisneyresort_portalapp_domain_data_HotelRoomRealmProxy.gn(hotelReservationV2.getHotelRoom(), i9, i2, map));
        hotelReservationV3.q(hotelReservationV2.getAnalyticsName());
        hotelReservationV3.z(hotelReservationV2.getMapId());
        hotelReservationV3.p(hotelReservationV2.getLatitude());
        hotelReservationV3.o(hotelReservationV2.getLongitude());
        hotelReservationV3.t(hotelReservationV2.getInsideMap());
        hotelReservationV3.y(hotelReservationV2.getIconRes());
        hotelReservationV3.x(hotelReservationV2.getSelectedIconRes());
        hotelReservationV3.i(hotelReservationV2.getTitle());
        return hotelReservationV3;
    }

    private static OsObjectSchemaInfo vn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "HotelReservationV2", false, 28, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "id", realmFieldType, true, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.BOOLEAN;
        bVar.b("", "owner", realmFieldType2, false, false, true);
        bVar.b("", "url", realmFieldType, false, false, false);
        RealmFieldType realmFieldType3 = RealmFieldType.LIST;
        bVar.a("", "displayDates", realmFieldType3, "RealmString");
        bVar.b("", "receiptNo", realmFieldType, false, false, true);
        bVar.b("", "reservationNo", realmFieldType, false, false, true);
        RealmFieldType realmFieldType4 = RealmFieldType.DATE;
        bVar.b("", "receiptDatetime", realmFieldType4, false, false, true);
        bVar.b("", "changeReceiptDatetime", realmFieldType4, false, false, false);
        bVar.b("", "reservationName", realmFieldType, false, false, false);
        bVar.b("", "allInclusive", realmFieldType2, false, false, true);
        RealmFieldType realmFieldType5 = RealmFieldType.OBJECT;
        bVar.a("", "hotelSpot", realmFieldType5, "HotelSpot");
        bVar.b("", "useDate", realmFieldType4, false, false, true);
        RealmFieldType realmFieldType6 = RealmFieldType.INTEGER;
        bVar.b("", "adultNum", realmFieldType6, false, false, false);
        bVar.b("", "childNum", realmFieldType6, false, false, false);
        bVar.a("", "childDetails", realmFieldType3, "RealmString");
        bVar.b("", "hotelCodeValue", realmFieldType, false, false, false);
        bVar.b("", "hotelName", realmFieldType, false, false, false);
        bVar.b("", "smartCheckinFlag", realmFieldType2, false, false, true);
        bVar.b("", "stayDays", realmFieldType6, false, false, false);
        bVar.a("", "hotelRoom", realmFieldType5, "HotelRoom");
        bVar.b("", "analyticsName", realmFieldType, false, false, true);
        bVar.b("", "mapId", realmFieldType, false, false, true);
        bVar.b("", "latitude", realmFieldType, false, false, false);
        bVar.b("", "longitude", realmFieldType, false, false, false);
        bVar.b("", "insideMap", realmFieldType2, false, false, true);
        bVar.b("", "iconRes", realmFieldType6, false, false, true);
        bVar.b("", "selectedIconRes", realmFieldType6, false, false, true);
        bVar.b("", "title", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo wn() {
        return G;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long xn(M m, HotelReservationV2 hotelReservationV2, Map<Z, Long> map) {
        if ((hotelReservationV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(hotelReservationV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) hotelReservationV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(HotelReservationV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(HotelReservationV2.class);
        long j = aVar.e;
        String id = hotelReservationV2.getId();
        long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j, id) : -1L;
        if (jNativeFindFirstString == -1) {
            jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j, id);
        } else {
            Table.Q(id);
        }
        long j2 = jNativeFindFirstString;
        map.put(hotelReservationV2, Long.valueOf(j2));
        Table.nativeSetBoolean(nativePtr, aVar.f, j2, hotelReservationV2.getOwner(), false);
        String url = hotelReservationV2.getUrl();
        if (url != null) {
            Table.nativeSetString(nativePtr, aVar.g, j2, url, false);
        }
        W<RealmString> displayDates = hotelReservationV2.getDisplayDates();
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
        String receiptNo = hotelReservationV2.getReceiptNo();
        if (receiptNo != null) {
            Table.nativeSetString(nativePtr, aVar.i, j2, receiptNo, false);
        }
        String reservationNo = hotelReservationV2.getReservationNo();
        if (reservationNo != null) {
            Table.nativeSetString(nativePtr, aVar.j, j2, reservationNo, false);
        }
        Date receiptDatetime = hotelReservationV2.getReceiptDatetime();
        if (receiptDatetime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.k, j2, receiptDatetime.getTime(), false);
        }
        Date changeReceiptDatetime = hotelReservationV2.getChangeReceiptDatetime();
        if (changeReceiptDatetime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.l, j2, changeReceiptDatetime.getTime(), false);
        }
        String reservationName = hotelReservationV2.getReservationName();
        if (reservationName != null) {
            Table.nativeSetString(nativePtr, aVar.m, j2, reservationName, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.n, j2, hotelReservationV2.getAllInclusive(), false);
        HotelSpot hotelSpot = hotelReservationV2.getHotelSpot();
        if (hotelSpot != null) {
            Long lValueOf2 = map.get(hotelSpot);
            if (lValueOf2 == null) {
                lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelSpotRealmProxy.pn(m, hotelSpot, map));
            }
            Table.nativeSetLink(nativePtr, aVar.o, j2, lValueOf2.longValue(), false);
        }
        Date useDate = hotelReservationV2.getUseDate();
        if (useDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.p, j2, useDate.getTime(), false);
        }
        Integer adultNum = hotelReservationV2.getAdultNum();
        if (adultNum != null) {
            Table.nativeSetLong(nativePtr, aVar.q, j2, adultNum.longValue(), false);
        }
        Integer childNum = hotelReservationV2.getChildNum();
        if (childNum != null) {
            Table.nativeSetLong(nativePtr, aVar.r, j2, childNum.longValue(), false);
        }
        W<RealmString> childDetails = hotelReservationV2.getChildDetails();
        if (childDetails != null) {
            OsList osList2 = new OsList(tableN1.v(j2), aVar.s);
            for (RealmString realmString2 : childDetails) {
                Long lValueOf3 = map.get(realmString2);
                if (lValueOf3 == null) {
                    lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString2, map));
                }
                osList2.k(lValueOf3.longValue());
            }
        }
        String hotelCodeValue = hotelReservationV2.getHotelCodeValue();
        if (hotelCodeValue != null) {
            Table.nativeSetString(nativePtr, aVar.t, j2, hotelCodeValue, false);
        }
        String hotelName = hotelReservationV2.getHotelName();
        if (hotelName != null) {
            Table.nativeSetString(nativePtr, aVar.u, j2, hotelName, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.v, j2, hotelReservationV2.getSmartCheckinFlag(), false);
        Integer stayDays = hotelReservationV2.getStayDays();
        if (stayDays != null) {
            Table.nativeSetLong(nativePtr, aVar.w, j2, stayDays.longValue(), false);
        }
        HotelRoom hotelRoom = hotelReservationV2.getHotelRoom();
        if (hotelRoom != null) {
            Long lValueOf4 = map.get(hotelRoom);
            if (lValueOf4 == null) {
                lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelRoomRealmProxy.jn(m, hotelRoom, map));
            }
            Table.nativeSetLink(nativePtr, aVar.x, j2, lValueOf4.longValue(), false);
        }
        String analyticsName = hotelReservationV2.getAnalyticsName();
        if (analyticsName != null) {
            Table.nativeSetString(nativePtr, aVar.y, j2, analyticsName, false);
        }
        String mapId = hotelReservationV2.getMapId();
        if (mapId != null) {
            Table.nativeSetString(nativePtr, aVar.z, j2, mapId, false);
        }
        String latitude = hotelReservationV2.getLatitude();
        if (latitude != null) {
            Table.nativeSetString(nativePtr, aVar.A, j2, latitude, false);
        }
        String longitude = hotelReservationV2.getLongitude();
        if (longitude != null) {
            Table.nativeSetString(nativePtr, aVar.B, j2, longitude, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.C, j2, hotelReservationV2.getInsideMap(), false);
        Table.nativeSetLong(nativePtr, aVar.D, j2, hotelReservationV2.getIconRes(), false);
        Table.nativeSetLong(nativePtr, aVar.E, j2, hotelReservationV2.getSelectedIconRes(), false);
        String title = hotelReservationV2.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.F, j2, title, false);
        }
        return j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void yn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(HotelReservationV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(HotelReservationV2.class);
        long j = aVar.e;
        while (it.hasNext()) {
            HotelReservationV2 hotelReservationV2 = (HotelReservationV2) it.next();
            if (!map.containsKey(hotelReservationV2)) {
                if ((hotelReservationV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(hotelReservationV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) hotelReservationV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(hotelReservationV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                String id = hotelReservationV2.getId();
                long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j, id) : -1L;
                if (jNativeFindFirstString == -1) {
                    jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j, id);
                } else {
                    Table.Q(id);
                }
                long j2 = jNativeFindFirstString;
                map.put(hotelReservationV2, Long.valueOf(j2));
                Table.nativeSetBoolean(nativePtr, aVar.f, j2, hotelReservationV2.getOwner(), false);
                String url = hotelReservationV2.getUrl();
                if (url != null) {
                    Table.nativeSetString(nativePtr, aVar.g, j2, url, false);
                }
                W<RealmString> displayDates = hotelReservationV2.getDisplayDates();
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
                String receiptNo = hotelReservationV2.getReceiptNo();
                if (receiptNo != null) {
                    Table.nativeSetString(nativePtr, aVar.i, j2, receiptNo, false);
                }
                String reservationNo = hotelReservationV2.getReservationNo();
                if (reservationNo != null) {
                    Table.nativeSetString(nativePtr, aVar.j, j2, reservationNo, false);
                }
                Date receiptDatetime = hotelReservationV2.getReceiptDatetime();
                if (receiptDatetime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.k, j2, receiptDatetime.getTime(), false);
                }
                Date changeReceiptDatetime = hotelReservationV2.getChangeReceiptDatetime();
                if (changeReceiptDatetime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.l, j2, changeReceiptDatetime.getTime(), false);
                }
                String reservationName = hotelReservationV2.getReservationName();
                if (reservationName != null) {
                    Table.nativeSetString(nativePtr, aVar.m, j2, reservationName, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.n, j2, hotelReservationV2.getAllInclusive(), false);
                HotelSpot hotelSpot = hotelReservationV2.getHotelSpot();
                if (hotelSpot != null) {
                    Long lValueOf2 = map.get(hotelSpot);
                    if (lValueOf2 == null) {
                        lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelSpotRealmProxy.pn(m, hotelSpot, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.o, j2, lValueOf2.longValue(), false);
                }
                Date useDate = hotelReservationV2.getUseDate();
                if (useDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.p, j2, useDate.getTime(), false);
                }
                Integer adultNum = hotelReservationV2.getAdultNum();
                if (adultNum != null) {
                    Table.nativeSetLong(nativePtr, aVar.q, j2, adultNum.longValue(), false);
                }
                Integer childNum = hotelReservationV2.getChildNum();
                if (childNum != null) {
                    Table.nativeSetLong(nativePtr, aVar.r, j2, childNum.longValue(), false);
                }
                W<RealmString> childDetails = hotelReservationV2.getChildDetails();
                if (childDetails != null) {
                    OsList osList2 = new OsList(tableN1.v(j2), aVar.s);
                    for (RealmString realmString2 : childDetails) {
                        Long lValueOf3 = map.get(realmString2);
                        if (lValueOf3 == null) {
                            lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString2, map));
                        }
                        osList2.k(lValueOf3.longValue());
                    }
                }
                String hotelCodeValue = hotelReservationV2.getHotelCodeValue();
                if (hotelCodeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.t, j2, hotelCodeValue, false);
                }
                String hotelName = hotelReservationV2.getHotelName();
                if (hotelName != null) {
                    Table.nativeSetString(nativePtr, aVar.u, j2, hotelName, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.v, j2, hotelReservationV2.getSmartCheckinFlag(), false);
                Integer stayDays = hotelReservationV2.getStayDays();
                if (stayDays != null) {
                    Table.nativeSetLong(nativePtr, aVar.w, j2, stayDays.longValue(), false);
                }
                HotelRoom hotelRoom = hotelReservationV2.getHotelRoom();
                if (hotelRoom != null) {
                    Long lValueOf4 = map.get(hotelRoom);
                    if (lValueOf4 == null) {
                        lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelRoomRealmProxy.jn(m, hotelRoom, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.x, j2, lValueOf4.longValue(), false);
                }
                String analyticsName = hotelReservationV2.getAnalyticsName();
                if (analyticsName != null) {
                    Table.nativeSetString(nativePtr, aVar.y, j2, analyticsName, false);
                }
                String mapId = hotelReservationV2.getMapId();
                if (mapId != null) {
                    Table.nativeSetString(nativePtr, aVar.z, j2, mapId, false);
                }
                String latitude = hotelReservationV2.getLatitude();
                if (latitude != null) {
                    Table.nativeSetString(nativePtr, aVar.A, j2, latitude, false);
                }
                String longitude = hotelReservationV2.getLongitude();
                if (longitude != null) {
                    Table.nativeSetString(nativePtr, aVar.B, j2, longitude, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.C, j2, hotelReservationV2.getInsideMap(), false);
                Table.nativeSetLong(nativePtr, aVar.D, j2, hotelReservationV2.getIconRes(), false);
                Table.nativeSetLong(nativePtr, aVar.E, j2, hotelReservationV2.getSelectedIconRes(), false);
                String title = hotelReservationV2.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.F, j2, title, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long zn(M m, HotelReservationV2 hotelReservationV2, Map<Z, Long> map) {
        long j;
        long j2;
        long j3;
        long j4;
        if ((hotelReservationV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(hotelReservationV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) hotelReservationV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(HotelReservationV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(HotelReservationV2.class);
        long j9 = aVar.e;
        String id = hotelReservationV2.getId();
        long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j9, id) : -1L;
        if (jNativeFindFirstString == -1) {
            jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j9, id);
        }
        long j10 = jNativeFindFirstString;
        map.put(hotelReservationV2, Long.valueOf(j10));
        Table.nativeSetBoolean(nativePtr, aVar.f, j10, hotelReservationV2.getOwner(), false);
        String url = hotelReservationV2.getUrl();
        if (url != null) {
            Table.nativeSetString(nativePtr, aVar.g, j10, url, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, j10, false);
        }
        OsList osList = new OsList(tableN1.v(j10), aVar.h);
        W<RealmString> displayDates = hotelReservationV2.getDisplayDates();
        if (displayDates == null || displayDates.size() != osList.Y()) {
            j = nativePtr;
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
                nativePtr = nativePtr;
            }
            j = nativePtr;
        }
        String receiptNo = hotelReservationV2.getReceiptNo();
        if (receiptNo != null) {
            j2 = j;
            Table.nativeSetString(j2, aVar.i, j10, receiptNo, false);
        } else {
            j2 = j;
            Table.nativeSetNull(j2, aVar.i, j10, false);
        }
        String reservationNo = hotelReservationV2.getReservationNo();
        if (reservationNo != null) {
            Table.nativeSetString(j2, aVar.j, j10, reservationNo, false);
        } else {
            Table.nativeSetNull(j2, aVar.j, j10, false);
        }
        Date receiptDatetime = hotelReservationV2.getReceiptDatetime();
        if (receiptDatetime != null) {
            Table.nativeSetTimestamp(j2, aVar.k, j10, receiptDatetime.getTime(), false);
        } else {
            Table.nativeSetNull(j2, aVar.k, j10, false);
        }
        Date changeReceiptDatetime = hotelReservationV2.getChangeReceiptDatetime();
        if (changeReceiptDatetime != null) {
            Table.nativeSetTimestamp(j2, aVar.l, j10, changeReceiptDatetime.getTime(), false);
        } else {
            Table.nativeSetNull(j2, aVar.l, j10, false);
        }
        String reservationName = hotelReservationV2.getReservationName();
        if (reservationName != null) {
            Table.nativeSetString(j2, aVar.m, j10, reservationName, false);
        } else {
            Table.nativeSetNull(j2, aVar.m, j10, false);
        }
        Table.nativeSetBoolean(j2, aVar.n, j10, hotelReservationV2.getAllInclusive(), false);
        HotelSpot hotelSpot = hotelReservationV2.getHotelSpot();
        if (hotelSpot != null) {
            Long lValueOf3 = map.get(hotelSpot);
            if (lValueOf3 == null) {
                lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelSpotRealmProxy.rn(m, hotelSpot, map));
            }
            Table.nativeSetLink(j2, aVar.o, j10, lValueOf3.longValue(), false);
        } else {
            Table.nativeNullifyLink(j2, aVar.o, j10);
        }
        Date useDate = hotelReservationV2.getUseDate();
        if (useDate != null) {
            Table.nativeSetTimestamp(j2, aVar.p, j10, useDate.getTime(), false);
        } else {
            Table.nativeSetNull(j2, aVar.p, j10, false);
        }
        Integer adultNum = hotelReservationV2.getAdultNum();
        if (adultNum != null) {
            Table.nativeSetLong(j2, aVar.q, j10, adultNum.longValue(), false);
        } else {
            Table.nativeSetNull(j2, aVar.q, j10, false);
        }
        Integer childNum = hotelReservationV2.getChildNum();
        if (childNum != null) {
            Table.nativeSetLong(j2, aVar.r, j10, childNum.longValue(), false);
        } else {
            Table.nativeSetNull(j2, aVar.r, j10, false);
        }
        OsList osList2 = new OsList(tableN1.v(j10), aVar.s);
        W<RealmString> childDetails = hotelReservationV2.getChildDetails();
        if (childDetails == null || childDetails.size() != osList2.Y()) {
            j3 = j2;
            osList2.K();
            if (childDetails != null) {
                for (RealmString realmString3 : childDetails) {
                    Long lValueOf4 = map.get(realmString3);
                    if (lValueOf4 == null) {
                        lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString3, map));
                    }
                    osList2.k(lValueOf4.longValue());
                }
            }
        } else {
            int size2 = childDetails.size();
            int i2 = 0;
            while (i2 < size2) {
                RealmString realmString4 = childDetails.get(i2);
                Long lValueOf5 = map.get(realmString4);
                if (lValueOf5 == null) {
                    lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString4, map));
                }
                osList2.V(i2, lValueOf5.longValue());
                i2++;
                childDetails = childDetails;
                j2 = j2;
            }
            j3 = j2;
        }
        String hotelCodeValue = hotelReservationV2.getHotelCodeValue();
        if (hotelCodeValue != null) {
            j4 = j3;
            Table.nativeSetString(j4, aVar.t, j10, hotelCodeValue, false);
        } else {
            j4 = j3;
            Table.nativeSetNull(j4, aVar.t, j10, false);
        }
        String hotelName = hotelReservationV2.getHotelName();
        if (hotelName != null) {
            Table.nativeSetString(j4, aVar.u, j10, hotelName, false);
        } else {
            Table.nativeSetNull(j4, aVar.u, j10, false);
        }
        Table.nativeSetBoolean(j4, aVar.v, j10, hotelReservationV2.getSmartCheckinFlag(), false);
        Integer stayDays = hotelReservationV2.getStayDays();
        if (stayDays != null) {
            Table.nativeSetLong(j4, aVar.w, j10, stayDays.longValue(), false);
        } else {
            Table.nativeSetNull(j4, aVar.w, j10, false);
        }
        HotelRoom hotelRoom = hotelReservationV2.getHotelRoom();
        if (hotelRoom != null) {
            Long lValueOf6 = map.get(hotelRoom);
            if (lValueOf6 == null) {
                lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelRoomRealmProxy.ln(m, hotelRoom, map));
            }
            Table.nativeSetLink(j4, aVar.x, j10, lValueOf6.longValue(), false);
        } else {
            Table.nativeNullifyLink(j4, aVar.x, j10);
        }
        String analyticsName = hotelReservationV2.getAnalyticsName();
        if (analyticsName != null) {
            Table.nativeSetString(j4, aVar.y, j10, analyticsName, false);
        } else {
            Table.nativeSetNull(j4, aVar.y, j10, false);
        }
        String mapId = hotelReservationV2.getMapId();
        if (mapId != null) {
            Table.nativeSetString(j4, aVar.z, j10, mapId, false);
        } else {
            Table.nativeSetNull(j4, aVar.z, j10, false);
        }
        String latitude = hotelReservationV2.getLatitude();
        if (latitude != null) {
            Table.nativeSetString(j4, aVar.A, j10, latitude, false);
        } else {
            Table.nativeSetNull(j4, aVar.A, j10, false);
        }
        String longitude = hotelReservationV2.getLongitude();
        if (longitude != null) {
            Table.nativeSetString(j4, aVar.B, j10, longitude, false);
        } else {
            Table.nativeSetNull(j4, aVar.B, j10, false);
        }
        Table.nativeSetBoolean(j4, aVar.C, j10, hotelReservationV2.getInsideMap(), false);
        Table.nativeSetLong(j4, aVar.D, j10, hotelReservationV2.getIconRes(), false);
        Table.nativeSetLong(j4, aVar.E, j10, hotelReservationV2.getSelectedIconRes(), false);
        String title = hotelReservationV2.getTitle();
        if (title != null) {
            Table.nativeSetString(j4, aVar.F, j10, title, false);
            return j10;
        }
        Table.nativeSetNull(j4, aVar.F, j10, false);
        return j10;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    /* JADX INFO: renamed from: A */
    public String getUrl() {
        this.D.e().i();
        return this.D.f().O(this.C.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    /* JADX INFO: renamed from: A6 */
    public boolean getSmartCheckinFlag() {
        this.D.e().i();
        return this.D.f().D(this.C.v);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    public void B0(Date date) {
        if (!this.D.g()) {
            this.D.e().i();
            if (date == null) {
                this.D.f().n(this.C.l);
                return;
            } else {
                this.D.f().t(this.C.l, date);
                return;
            }
        }
        if (this.D.c()) {
            io.realm.internal.q qVarF = this.D.f();
            if (date == null) {
                qVarF.b().N(this.C.l, qVarF.T(), true);
            } else {
                qVarF.b().J(this.C.l, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    /* JADX INFO: renamed from: C */
    public String getMapId() {
        this.D.e().i();
        return this.D.f().O(this.C.z);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    public void C1(Integer num) {
        if (!this.D.g()) {
            this.D.e().i();
            if (num == null) {
                this.D.f().n(this.C.q);
                return;
            } else {
                this.D.f().j(this.C.q, num.intValue());
                return;
            }
        }
        if (this.D.c()) {
            io.realm.internal.q qVarF = this.D.f();
            if (num == null) {
                qVarF.b().N(this.C.q, qVarF.T(), true);
            } else {
                qVarF.b().M(this.C.q, qVarF.T(), num.intValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    /* JADX INFO: renamed from: D */
    public int getSelectedIconRes() {
        this.D.e().i();
        return (int) this.D.f().E(this.C.E);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    public void E0(boolean z) {
        if (!this.D.g()) {
            this.D.e().i();
            this.D.f().x(this.C.n, z);
        } else if (this.D.c()) {
            io.realm.internal.q qVarF = this.D.f();
            qVarF.b().I(this.C.n, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    public void F0(String str) {
        if (!this.D.g()) {
            this.D.e().i();
            if (str == null) {
                this.D.f().n(this.C.m);
                return;
            } else {
                this.D.f().a(this.C.m, str);
                return;
            }
        }
        if (this.D.c()) {
            io.realm.internal.q qVarF = this.D.f();
            if (str == null) {
                qVarF.b().N(this.C.m, qVarF.T(), true);
            } else {
                qVarF.b().O(this.C.m, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    /* JADX INFO: renamed from: F1 */
    public Integer getChildNum() {
        this.D.e().i();
        if (this.D.f().k(this.C.r)) {
            return null;
        }
        return Integer.valueOf((int) this.D.f().E(this.C.r));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    /* JADX INFO: renamed from: G0 */
    public Date getChangeReceiptDatetime() {
        this.D.e().i();
        if (this.D.f().k(this.C.l)) {
            return null;
        }
        return this.D.f().H(this.C.l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    /* JADX INFO: renamed from: H1 */
    public Integer getAdultNum() {
        this.D.e().i();
        if (this.D.f().k(this.C.q)) {
            return null;
        }
        return Integer.valueOf((int) this.D.f().E(this.C.q));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    public void I(boolean z) {
        if (!this.D.g()) {
            this.D.e().i();
            this.D.f().x(this.C.f, z);
        } else if (this.D.c()) {
            io.realm.internal.q qVarF = this.D.f();
            qVarF.b().I(this.C.f, qVarF.T(), z, true);
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.D != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.C = (a) dVar.c();
        J<HotelReservationV2> j = new J<>(this);
        this.D = j;
        j.m(dVar.e());
        this.D.n(dVar.f());
        this.D.j(dVar.b());
        this.D.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    /* JADX INFO: renamed from: L */
    public boolean getOwner() {
        this.D.e().i();
        return this.D.f().D(this.C.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    public void Li(Integer num) {
        if (!this.D.g()) {
            this.D.e().i();
            if (num == null) {
                this.D.f().n(this.C.w);
                return;
            } else {
                this.D.f().j(this.C.w, num.intValue());
                return;
            }
        }
        if (this.D.c()) {
            io.realm.internal.q qVarF = this.D.f();
            if (num == null) {
                qVarF.b().N(this.C.w, qVarF.T(), true);
            } else {
                qVarF.b().M(this.C.w, qVarF.T(), num.intValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    public void N(String str) {
        if (this.D.g()) {
            return;
        }
        this.D.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    /* JADX INFO: renamed from: N5 */
    public HotelSpot getHotelSpot() {
        this.D.e().i();
        if (this.D.f().N(this.C.o)) {
            return null;
        }
        return (HotelSpot) this.D.e().Q(HotelSpot.class, this.D.f().q(this.C.o), false, Collections.EMPTY_LIST);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    public void O4(HotelSpot hotelSpot) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.D.e();
        if (!this.D.g()) {
            this.D.e().i();
            if (hotelSpot == 0) {
                this.D.f().J(this.C.o);
                return;
            } else {
                this.D.b(hotelSpot);
                this.D.f().i(this.C.o, ((io.realm.internal.o) hotelSpot).wd().f().T());
                return;
            }
        }
        if (this.D.c()) {
            if (this.D.d().contains("hotelSpot")) {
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
            io.realm.internal.q qVarF = this.D.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.C.o);
            } else {
                this.D.b(abstractC1490c0);
                qVarF.b().L(this.C.o, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    /* JADX INFO: renamed from: P0 */
    public String getReservationName() {
        this.D.e().i();
        return this.D.f().O(this.C.m);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    /* JADX INFO: renamed from: P3 */
    public String getHotelCodeValue() {
        this.D.e().i();
        return this.D.f().O(this.C.t);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    /* JADX INFO: renamed from: P5 */
    public String getHotelName() {
        this.D.e().i();
        return this.D.f().O(this.C.u);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    public void Q0(String str) {
        if (!this.D.g()) {
            this.D.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'reservationNo' to null.");
            }
            this.D.f().a(this.C.j, str);
            return;
        }
        if (this.D.c()) {
            io.realm.internal.q qVarF = this.D.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'reservationNo' to null.");
            }
            qVarF.b().O(this.C.j, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    /* JADX INFO: renamed from: S4 */
    public HotelRoom getHotelRoom() {
        this.D.e().i();
        if (this.D.f().N(this.C.x)) {
            return null;
        }
        return (HotelRoom) this.D.e().Q(HotelRoom.class, this.D.f().q(this.C.x), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    public void V4(boolean z) {
        if (!this.D.g()) {
            this.D.e().i();
            this.D.f().x(this.C.v, z);
        } else if (this.D.c()) {
            io.realm.internal.q qVarF = this.D.f();
            qVarF.b().I(this.C.v, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    public void X5(String str) {
        if (!this.D.g()) {
            this.D.e().i();
            if (str == null) {
                this.D.f().n(this.C.u);
                return;
            } else {
                this.D.f().a(this.C.u, str);
                return;
            }
        }
        if (this.D.c()) {
            io.realm.internal.q qVarF = this.D.f();
            if (str == null) {
                qVarF.b().N(this.C.u, qVarF.T(), true);
            } else {
                qVarF.b().O(this.C.u, qVarF.T(), str, true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    public void Ye(HotelRoom hotelRoom) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.D.e();
        if (!this.D.g()) {
            this.D.e().i();
            if (hotelRoom == 0) {
                this.D.f().J(this.C.x);
                return;
            } else {
                this.D.b(hotelRoom);
                this.D.f().i(this.C.x, ((io.realm.internal.o) hotelRoom).wd().f().T());
                return;
            }
        }
        if (this.D.c()) {
            if (this.D.d().contains("hotelRoom")) {
                abstractC1490c0 = hotelRoom;
                return;
            }
            if (hotelRoom != 0) {
                boolean zWm = AbstractC1490c0.Wm(hotelRoom);
                abstractC1490c0 = hotelRoom;
                if (!zWm) {
                    abstractC1490c0 = (HotelRoom) m.Z0(hotelRoom, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.D.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.C.x);
            } else {
                this.D.b(abstractC1490c0);
                qVarF.b().L(this.C.x, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    /* JADX INFO: renamed from: a */
    public String getId() {
        this.D.e().i();
        return this.D.f().O(this.C.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    public void a0(Date date) {
        if (!this.D.g()) {
            this.D.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'useDate' to null.");
            }
            this.D.f().t(this.C.p, date);
            return;
        }
        if (this.D.c()) {
            io.realm.internal.q qVarF = this.D.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'useDate' to null.");
            }
            qVarF.b().J(this.C.p, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    /* JADX INFO: renamed from: b1 */
    public W<RealmString> getChildDetails() {
        this.D.e().i();
        W<RealmString> w = this.F;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.D.f().G(this.C.s), this.D.e());
        this.F = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    /* JADX INFO: renamed from: d0 */
    public W<RealmString> getDisplayDates() {
        this.D.e().i();
        W<RealmString> w = this.E;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.D.f().G(this.C.h), this.D.e());
        this.E = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    public void h0(String str) {
        if (!this.D.g()) {
            this.D.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'receiptNo' to null.");
            }
            this.D.f().a(this.C.i, str);
            return;
        }
        if (this.D.c()) {
            io.realm.internal.q qVarF = this.D.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'receiptNo' to null.");
            }
            qVarF.b().O(this.C.i, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    public void i(String str) {
        if (!this.D.g()) {
            this.D.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            this.D.f().a(this.C.F, str);
            return;
        }
        if (this.D.c()) {
            io.realm.internal.q qVarF = this.D.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            qVarF.b().O(this.C.F, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    /* JADX INFO: renamed from: i0 */
    public Date getUseDate() {
        this.D.e().i();
        return this.D.f().H(this.C.p);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    /* JADX INFO: renamed from: j */
    public String getTitle() {
        this.D.e().i();
        return this.D.f().O(this.C.F);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    public void k0(W<RealmString> w) {
        int i = 0;
        if (this.D.g()) {
            if (!this.D.c() || this.D.d().contains("displayDates")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.D.e();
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
        this.D.e().i();
        OsList osListG = this.D.f().G(this.C.h);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.D.b(z);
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
            this.D.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    /* JADX INFO: renamed from: l0 */
    public String getReceiptNo() {
        this.D.e().i();
        return this.D.f().O(this.C.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    /* JADX INFO: renamed from: m */
    public String getLatitude() {
        this.D.e().i();
        return this.D.f().O(this.C.A);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    /* JADX INFO: renamed from: n */
    public String getLongitude() {
        this.D.e().i();
        return this.D.f().O(this.C.B);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    public void o(String str) {
        if (!this.D.g()) {
            this.D.e().i();
            if (str == null) {
                this.D.f().n(this.C.B);
                return;
            } else {
                this.D.f().a(this.C.B, str);
                return;
            }
        }
        if (this.D.c()) {
            io.realm.internal.q qVarF = this.D.f();
            if (str == null) {
                qVarF.b().N(this.C.B, qVarF.T(), true);
            } else {
                qVarF.b().O(this.C.B, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    public void o1(W<RealmString> w) {
        int i = 0;
        if (this.D.g()) {
            if (!this.D.c() || this.D.d().contains("childDetails")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.D.e();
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
        this.D.e().i();
        OsList osListG = this.D.f().G(this.C.s);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.D.b(z);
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
            this.D.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    public void p(String str) {
        if (!this.D.g()) {
            this.D.e().i();
            if (str == null) {
                this.D.f().n(this.C.A);
                return;
            } else {
                this.D.f().a(this.C.A, str);
                return;
            }
        }
        if (this.D.c()) {
            io.realm.internal.q qVarF = this.D.f();
            if (str == null) {
                qVarF.b().N(this.C.A, qVarF.T(), true);
            } else {
                qVarF.b().O(this.C.A, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    public void q(String str) {
        if (!this.D.g()) {
            this.D.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'analyticsName' to null.");
            }
            this.D.f().a(this.C.y, str);
            return;
        }
        if (this.D.c()) {
            io.realm.internal.q qVarF = this.D.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'analyticsName' to null.");
            }
            qVarF.b().O(this.C.y, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    /* JADX INFO: renamed from: r */
    public String getAnalyticsName() {
        this.D.e().i();
        return this.D.f().O(this.C.y);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    /* JADX INFO: renamed from: s */
    public boolean getInsideMap() {
        this.D.e().i();
        return this.D.f().D(this.C.C);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    /* JADX INFO: renamed from: s0 */
    public boolean getAllInclusive() {
        this.D.e().i();
        return this.D.f().D(this.C.n);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    public void t(boolean z) {
        if (!this.D.g()) {
            this.D.e().i();
            this.D.f().x(this.C.C, z);
        } else if (this.D.c()) {
            io.realm.internal.q qVarF = this.D.f();
            qVarF.b().I(this.C.C, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    /* JADX INFO: renamed from: t0 */
    public String getReservationNo() {
        this.D.e().i();
        return this.D.f().O(this.C.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    public void u(String str) {
        if (!this.D.g()) {
            this.D.e().i();
            if (str == null) {
                this.D.f().n(this.C.g);
                return;
            } else {
                this.D.f().a(this.C.g, str);
                return;
            }
        }
        if (this.D.c()) {
            io.realm.internal.q qVarF = this.D.f();
            if (str == null) {
                qVarF.b().N(this.C.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.C.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    /* JADX INFO: renamed from: v */
    public int getIconRes() {
        this.D.e().i();
        return (int) this.D.f().E(this.C.D);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    /* JADX INFO: renamed from: v0 */
    public Date getReceiptDatetime() {
        this.D.e().i();
        return this.D.f().H(this.C.k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    /* JADX INFO: renamed from: v5 */
    public Integer getStayDays() {
        this.D.e().i();
        if (this.D.f().k(this.C.w)) {
            return null;
        }
        return Integer.valueOf((int) this.D.f().E(this.C.w));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    public void w0(Date date) {
        if (!this.D.g()) {
            this.D.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'receiptDatetime' to null.");
            }
            this.D.f().t(this.C.k, date);
            return;
        }
        if (this.D.c()) {
            io.realm.internal.q qVarF = this.D.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'receiptDatetime' to null.");
            }
            qVarF.b().J(this.C.k, qVarF.T(), date, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.D;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    public void x(int i) {
        if (!this.D.g()) {
            this.D.e().i();
            this.D.f().j(this.C.E, i);
        } else if (this.D.c()) {
            io.realm.internal.q qVarF = this.D.f();
            qVarF.b().M(this.C.E, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    public void y(int i) {
        if (!this.D.g()) {
            this.D.e().i();
            this.D.f().j(this.C.D, i);
        } else if (this.D.c()) {
            io.realm.internal.q qVarF = this.D.f();
            qVarF.b().M(this.C.D, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    public void z(String str) {
        if (!this.D.g()) {
            this.D.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'mapId' to null.");
            }
            this.D.f().a(this.C.z, str);
            return;
        }
        if (this.D.c()) {
            io.realm.internal.q qVarF = this.D.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'mapId' to null.");
            }
            qVarF.b().O(this.C.z, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    public void z1(Integer num) {
        if (!this.D.g()) {
            this.D.e().i();
            if (num == null) {
                this.D.f().n(this.C.r);
                return;
            } else {
                this.D.f().j(this.C.r, num.intValue());
                return;
            }
        }
        if (this.D.c()) {
            io.realm.internal.q qVarF = this.D.f();
            if (num == null) {
                qVarF.b().N(this.C.r, qVarF.T(), true);
            } else {
                qVarF.b().M(this.C.r, qVarF.T(), num.intValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2, io.realm.InterfaceC1618v2
    public void z3(String str) {
        if (!this.D.g()) {
            this.D.e().i();
            if (str == null) {
                this.D.f().n(this.C.t);
                return;
            } else {
                this.D.f().a(this.C.t, str);
                return;
            }
        }
        if (this.D.c()) {
            io.realm.internal.q qVarF = this.D.f();
            if (str == null) {
                qVarF.b().N(this.C.t, qVarF.T(), true);
            } else {
                qVarF.b().O(this.C.t, qVarF.T(), str, true);
            }
        }
    }
}
