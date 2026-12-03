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
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_ShowReservationV2RealmProxy extends ShowReservationV2 implements io.realm.internal.o, U3 {
    private static final OsObjectSchemaInfo J = wn();
    private a E;
    private J<ShowReservationV2> F;
    private W<RealmString> G;
    private W<RealmString> H;
    private W<RealmString> I;

    static final class a extends io.realm.internal.c {
        long A;
        long B;
        long C;
        long D;
        long E;
        long F;
        long G;
        long H;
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
            super(30);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("ShowReservationV2");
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
            this.o = a("entertainment", "entertainment", osObjectSchemaInfoB);
            this.p = a("showName", "showName", osObjectSchemaInfoB);
            this.q = a("useDate", "useDate", osObjectSchemaInfoB);
            this.r = a("useDateTime", "useDateTime", osObjectSchemaInfoB);
            this.s = a("seqNum", "seqNum", osObjectSchemaInfoB);
            this.t = a("entranceDateTime", "entranceDateTime", osObjectSchemaInfoB);
            this.u = a("venue", "venue", osObjectSchemaInfoB);
            this.v = a("adultNum", "adultNum", osObjectSchemaInfoB);
            this.w = a("childNum", "childNum", osObjectSchemaInfoB);
            this.x = a("childDetails", "childDetails", osObjectSchemaInfoB);
            this.y = a("seats", "seats", osObjectSchemaInfoB);
            this.z = a("seatImageUrl", "seatImageUrl", osObjectSchemaInfoB);
            this.A = a("analyticsName", "analyticsName", osObjectSchemaInfoB);
            this.B = a("mapId", "mapId", osObjectSchemaInfoB);
            this.C = a("latitude", "latitude", osObjectSchemaInfoB);
            this.D = a("longitude", "longitude", osObjectSchemaInfoB);
            this.E = a("insideMap", "insideMap", osObjectSchemaInfoB);
            this.F = a("iconRes", "iconRes", osObjectSchemaInfoB);
            this.G = a("selectedIconRes", "selectedIconRes", osObjectSchemaInfoB);
            this.H = a("title", "title", osObjectSchemaInfoB);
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
            aVar2.G = aVar.G;
            aVar2.H = aVar.H;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_ShowReservationV2RealmProxy() {
        this.F.k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long An(M m, ShowReservationV2 showReservationV2, Map<Z, Long> map) {
        long j;
        long j2;
        long j3;
        long j4;
        if ((showReservationV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(showReservationV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) showReservationV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(ShowReservationV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ShowReservationV2.class);
        long j9 = aVar.e;
        String id = showReservationV2.getId();
        long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j9, id) : -1L;
        if (jNativeFindFirstString == -1) {
            jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j9, id);
        }
        long j10 = jNativeFindFirstString;
        map.put(showReservationV2, Long.valueOf(j10));
        Table.nativeSetBoolean(nativePtr, aVar.f, j10, showReservationV2.getOwner(), false);
        String url = showReservationV2.getUrl();
        if (url != null) {
            Table.nativeSetString(nativePtr, aVar.g, j10, url, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, j10, false);
        }
        OsList osList = new OsList(tableN1.v(j10), aVar.h);
        W<RealmString> displayDates = showReservationV2.getDisplayDates();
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
        String receiptNo = showReservationV2.getReceiptNo();
        if (receiptNo != null) {
            j2 = j;
            Table.nativeSetString(j2, aVar.i, j10, receiptNo, false);
        } else {
            j2 = j;
            Table.nativeSetNull(j2, aVar.i, j10, false);
        }
        String reservationNo = showReservationV2.getReservationNo();
        if (reservationNo != null) {
            Table.nativeSetString(j2, aVar.j, j10, reservationNo, false);
        } else {
            Table.nativeSetNull(j2, aVar.j, j10, false);
        }
        Date receiptDatetime = showReservationV2.getReceiptDatetime();
        if (receiptDatetime != null) {
            Table.nativeSetTimestamp(j2, aVar.k, j10, receiptDatetime.getTime(), false);
        } else {
            Table.nativeSetNull(j2, aVar.k, j10, false);
        }
        Date changeReceiptDatetime = showReservationV2.getChangeReceiptDatetime();
        if (changeReceiptDatetime != null) {
            Table.nativeSetTimestamp(j2, aVar.l, j10, changeReceiptDatetime.getTime(), false);
        } else {
            Table.nativeSetNull(j2, aVar.l, j10, false);
        }
        String reservationName = showReservationV2.getReservationName();
        if (reservationName != null) {
            Table.nativeSetString(j2, aVar.m, j10, reservationName, false);
        } else {
            Table.nativeSetNull(j2, aVar.m, j10, false);
        }
        Table.nativeSetBoolean(j2, aVar.n, j10, showReservationV2.getAllInclusive(), false);
        Entertainment entertainment = showReservationV2.getEntertainment();
        if (entertainment != null) {
            Long lValueOf3 = map.get(entertainment);
            if (lValueOf3 == null) {
                lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.Cn(m, entertainment, map));
            }
            Table.nativeSetLink(j2, aVar.o, j10, lValueOf3.longValue(), false);
        } else {
            Table.nativeNullifyLink(j2, aVar.o, j10);
        }
        String showName = showReservationV2.getShowName();
        if (showName != null) {
            Table.nativeSetString(j2, aVar.p, j10, showName, false);
        } else {
            Table.nativeSetNull(j2, aVar.p, j10, false);
        }
        Date useDate = showReservationV2.getUseDate();
        if (useDate != null) {
            Table.nativeSetTimestamp(j2, aVar.q, j10, useDate.getTime(), false);
        } else {
            Table.nativeSetNull(j2, aVar.q, j10, false);
        }
        Date useDateTime = showReservationV2.getUseDateTime();
        if (useDateTime != null) {
            Table.nativeSetTimestamp(j2, aVar.r, j10, useDateTime.getTime(), false);
        } else {
            Table.nativeSetNull(j2, aVar.r, j10, false);
        }
        Table.nativeSetLong(j2, aVar.s, j10, showReservationV2.getSeqNum(), false);
        Date entranceDateTime = showReservationV2.getEntranceDateTime();
        if (entranceDateTime != null) {
            Table.nativeSetTimestamp(j2, aVar.t, j10, entranceDateTime.getTime(), false);
        } else {
            Table.nativeSetNull(j2, aVar.t, j10, false);
        }
        String venue = showReservationV2.getVenue();
        if (venue != null) {
            Table.nativeSetString(j2, aVar.u, j10, venue, false);
        } else {
            Table.nativeSetNull(j2, aVar.u, j10, false);
        }
        Integer adultNum = showReservationV2.getAdultNum();
        if (adultNum != null) {
            Table.nativeSetLong(j2, aVar.v, j10, adultNum.longValue(), false);
        } else {
            Table.nativeSetNull(j2, aVar.v, j10, false);
        }
        Integer childNum = showReservationV2.getChildNum();
        if (childNum != null) {
            Table.nativeSetLong(j2, aVar.w, j10, childNum.longValue(), false);
        } else {
            Table.nativeSetNull(j2, aVar.w, j10, false);
        }
        OsList osList2 = new OsList(tableN1.v(j10), aVar.x);
        W<RealmString> childDetails = showReservationV2.getChildDetails();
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
                j2 = j2;
            }
            j3 = j2;
        }
        OsList osList3 = new OsList(tableN1.v(j10), aVar.y);
        W<RealmString> seats = showReservationV2.getSeats();
        if (seats == null || seats.size() != osList3.Y()) {
            osList3.K();
            if (seats != null) {
                for (RealmString realmString5 : seats) {
                    Long lValueOf6 = map.get(realmString5);
                    if (lValueOf6 == null) {
                        lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString5, map));
                    }
                    osList3.k(lValueOf6.longValue());
                }
            }
        } else {
            int size3 = seats.size();
            for (int i3 = 0; i3 < size3; i3++) {
                RealmString realmString6 = seats.get(i3);
                Long lValueOf7 = map.get(realmString6);
                if (lValueOf7 == null) {
                    lValueOf7 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString6, map));
                }
                osList3.V(i3, lValueOf7.longValue());
            }
        }
        String seatImageUrl = showReservationV2.getSeatImageUrl();
        if (seatImageUrl != null) {
            j4 = j3;
            Table.nativeSetString(j4, aVar.z, j10, seatImageUrl, false);
        } else {
            j4 = j3;
            Table.nativeSetNull(j4, aVar.z, j10, false);
        }
        String analyticsName = showReservationV2.getAnalyticsName();
        if (analyticsName != null) {
            Table.nativeSetString(j4, aVar.A, j10, analyticsName, false);
        } else {
            Table.nativeSetNull(j4, aVar.A, j10, false);
        }
        String mapId = showReservationV2.getMapId();
        if (mapId != null) {
            Table.nativeSetString(j4, aVar.B, j10, mapId, false);
        } else {
            Table.nativeSetNull(j4, aVar.B, j10, false);
        }
        String latitude = showReservationV2.getLatitude();
        if (latitude != null) {
            Table.nativeSetString(j4, aVar.C, j10, latitude, false);
        } else {
            Table.nativeSetNull(j4, aVar.C, j10, false);
        }
        String longitude = showReservationV2.getLongitude();
        if (longitude != null) {
            Table.nativeSetString(j4, aVar.D, j10, longitude, false);
        } else {
            Table.nativeSetNull(j4, aVar.D, j10, false);
        }
        Table.nativeSetBoolean(j4, aVar.E, j10, showReservationV2.getInsideMap(), false);
        Table.nativeSetLong(j4, aVar.F, j10, showReservationV2.getIconRes(), false);
        Table.nativeSetLong(j4, aVar.G, j10, showReservationV2.getSelectedIconRes(), false);
        String title = showReservationV2.getTitle();
        if (title != null) {
            Table.nativeSetString(j4, aVar.H, j10, title, false);
            return j10;
        }
        Table.nativeSetNull(j4, aVar.H, j10, false);
        return j10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Bn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        long j;
        long j2;
        long j3;
        long j4;
        long j9;
        long j10;
        long j11;
        Table tableN1 = m.n1(ShowReservationV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ShowReservationV2.class);
        long j12 = aVar.e;
        while (it.hasNext()) {
            ShowReservationV2 showReservationV2 = (ShowReservationV2) it.next();
            if (!map.containsKey(showReservationV2)) {
                if ((showReservationV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(showReservationV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) showReservationV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(showReservationV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                String id = showReservationV2.getId();
                long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j12, id) : -1L;
                if (jNativeFindFirstString == -1) {
                    jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j12, id);
                }
                long j13 = jNativeFindFirstString;
                map.put(showReservationV2, Long.valueOf(j13));
                Table.nativeSetBoolean(nativePtr, aVar.f, j13, showReservationV2.getOwner(), false);
                String url = showReservationV2.getUrl();
                if (url != null) {
                    Table.nativeSetString(nativePtr, aVar.g, j13, url, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, j13, false);
                }
                OsList osList = new OsList(tableN1.v(j13), aVar.h);
                W<RealmString> displayDates = showReservationV2.getDisplayDates();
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
                String receiptNo = showReservationV2.getReceiptNo();
                if (receiptNo != null) {
                    j3 = j;
                    j4 = j2;
                    Table.nativeSetString(j3, aVar.i, j4, receiptNo, false);
                } else {
                    j3 = j;
                    j4 = j2;
                    Table.nativeSetNull(j3, aVar.i, j4, false);
                }
                String reservationNo = showReservationV2.getReservationNo();
                if (reservationNo != null) {
                    Table.nativeSetString(j3, aVar.j, j4, reservationNo, false);
                } else {
                    Table.nativeSetNull(j3, aVar.j, j4, false);
                }
                Date receiptDatetime = showReservationV2.getReceiptDatetime();
                if (receiptDatetime != null) {
                    Table.nativeSetTimestamp(j3, aVar.k, j4, receiptDatetime.getTime(), false);
                } else {
                    Table.nativeSetNull(j3, aVar.k, j4, false);
                }
                Date changeReceiptDatetime = showReservationV2.getChangeReceiptDatetime();
                if (changeReceiptDatetime != null) {
                    Table.nativeSetTimestamp(j3, aVar.l, j4, changeReceiptDatetime.getTime(), false);
                } else {
                    Table.nativeSetNull(j3, aVar.l, j4, false);
                }
                String reservationName = showReservationV2.getReservationName();
                if (reservationName != null) {
                    Table.nativeSetString(j3, aVar.m, j4, reservationName, false);
                } else {
                    Table.nativeSetNull(j3, aVar.m, j4, false);
                }
                Table.nativeSetBoolean(j3, aVar.n, j4, showReservationV2.getAllInclusive(), false);
                Entertainment entertainment = showReservationV2.getEntertainment();
                if (entertainment != null) {
                    Long lValueOf3 = map.get(entertainment);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.Cn(m, entertainment, map));
                    }
                    Table.nativeSetLink(j3, aVar.o, j4, lValueOf3.longValue(), false);
                } else {
                    Table.nativeNullifyLink(j3, aVar.o, j4);
                }
                String showName = showReservationV2.getShowName();
                if (showName != null) {
                    Table.nativeSetString(j3, aVar.p, j4, showName, false);
                } else {
                    Table.nativeSetNull(j3, aVar.p, j4, false);
                }
                Date useDate = showReservationV2.getUseDate();
                if (useDate != null) {
                    Table.nativeSetTimestamp(j3, aVar.q, j4, useDate.getTime(), false);
                } else {
                    Table.nativeSetNull(j3, aVar.q, j4, false);
                }
                Date useDateTime = showReservationV2.getUseDateTime();
                if (useDateTime != null) {
                    Table.nativeSetTimestamp(j3, aVar.r, j4, useDateTime.getTime(), false);
                } else {
                    Table.nativeSetNull(j3, aVar.r, j4, false);
                }
                Table.nativeSetLong(j3, aVar.s, j4, showReservationV2.getSeqNum(), false);
                Date entranceDateTime = showReservationV2.getEntranceDateTime();
                if (entranceDateTime != null) {
                    Table.nativeSetTimestamp(j3, aVar.t, j4, entranceDateTime.getTime(), false);
                } else {
                    Table.nativeSetNull(j3, aVar.t, j4, false);
                }
                String venue = showReservationV2.getVenue();
                if (venue != null) {
                    Table.nativeSetString(j3, aVar.u, j4, venue, false);
                } else {
                    Table.nativeSetNull(j3, aVar.u, j4, false);
                }
                Integer adultNum = showReservationV2.getAdultNum();
                if (adultNum != null) {
                    Table.nativeSetLong(j3, aVar.v, j4, adultNum.longValue(), false);
                } else {
                    Table.nativeSetNull(j3, aVar.v, j4, false);
                }
                Integer childNum = showReservationV2.getChildNum();
                if (childNum != null) {
                    Table.nativeSetLong(j3, aVar.w, j4, childNum.longValue(), false);
                } else {
                    Table.nativeSetNull(j3, aVar.w, j4, false);
                }
                OsList osList2 = new OsList(tableN1.v(j4), aVar.x);
                W<RealmString> childDetails = showReservationV2.getChildDetails();
                if (childDetails == null || childDetails.size() != osList2.Y()) {
                    j9 = j3;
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
                        size2 = size2;
                        j3 = j3;
                    }
                    j9 = j3;
                }
                OsList osList3 = new OsList(tableN1.v(j4), aVar.y);
                W<RealmString> seats = showReservationV2.getSeats();
                if (seats == null || seats.size() != osList3.Y()) {
                    j10 = j4;
                    osList3.K();
                    if (seats != null) {
                        for (RealmString realmString5 : seats) {
                            Long lValueOf6 = map.get(realmString5);
                            if (lValueOf6 == null) {
                                lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString5, map));
                            }
                            osList3.k(lValueOf6.longValue());
                        }
                    }
                } else {
                    int size3 = seats.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        RealmString realmString6 = seats.get(i3);
                        Long lValueOf7 = map.get(realmString6);
                        if (lValueOf7 == null) {
                            lValueOf7 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString6, map));
                        }
                        osList3.V(i3, lValueOf7.longValue());
                        i3++;
                        seats = seats;
                        size3 = size3;
                        j4 = j4;
                    }
                    j10 = j4;
                }
                String seatImageUrl = showReservationV2.getSeatImageUrl();
                if (seatImageUrl != null) {
                    nativePtr = j9;
                    j11 = j10;
                    Table.nativeSetString(nativePtr, aVar.z, j11, seatImageUrl, false);
                } else {
                    nativePtr = j9;
                    j11 = j10;
                    Table.nativeSetNull(nativePtr, aVar.z, j11, false);
                }
                String analyticsName = showReservationV2.getAnalyticsName();
                if (analyticsName != null) {
                    Table.nativeSetString(nativePtr, aVar.A, j11, analyticsName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.A, j11, false);
                }
                String mapId = showReservationV2.getMapId();
                if (mapId != null) {
                    Table.nativeSetString(nativePtr, aVar.B, j11, mapId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.B, j11, false);
                }
                String latitude = showReservationV2.getLatitude();
                if (latitude != null) {
                    Table.nativeSetString(nativePtr, aVar.C, j11, latitude, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.C, j11, false);
                }
                String longitude = showReservationV2.getLongitude();
                if (longitude != null) {
                    Table.nativeSetString(nativePtr, aVar.D, j11, longitude, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.D, j11, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.E, j11, showReservationV2.getInsideMap(), false);
                Table.nativeSetLong(nativePtr, aVar.F, j11, showReservationV2.getIconRes(), false);
                Table.nativeSetLong(nativePtr, aVar.G, j11, showReservationV2.getSelectedIconRes(), false);
                String title = showReservationV2.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.H, j11, title, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.H, j11, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_ShowReservationV2RealmProxy Cn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(ShowReservationV2.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_ShowReservationV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_showreservationv2realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_ShowReservationV2RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_showreservationv2realmproxy;
    }

    static ShowReservationV2 Dn(M m, a aVar, ShowReservationV2 showReservationV2, ShowReservationV2 showReservationV3, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        Map<Z, io.realm.internal.o> map2 = map;
        Set<EnumC1610u> set2 = set;
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(ShowReservationV2.class), set2);
        osObjectBuilder.n1(aVar.e, showReservationV3.getId());
        osObjectBuilder.b1(aVar.f, Boolean.valueOf(showReservationV3.getOwner()));
        osObjectBuilder.n1(aVar.g, showReservationV3.getUrl());
        W<RealmString> displayDates = showReservationV3.getDisplayDates();
        int i = 0;
        if (displayDates != null) {
            W w = new W();
            int i2 = 0;
            while (i2 < displayDates.size()) {
                RealmString realmString = displayDates.get(i2);
                RealmString realmString2 = (RealmString) map2.get(realmString);
                if (realmString2 != null) {
                    w.add(realmString2);
                } else {
                    w.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m.Y().h(RealmString.class), realmString, true, map2, set2));
                }
                i2++;
                set2 = set;
            }
            osObjectBuilder.m1(aVar.h, w);
        } else {
            osObjectBuilder.m1(aVar.h, new W());
        }
        osObjectBuilder.n1(aVar.i, showReservationV3.getReceiptNo());
        osObjectBuilder.n1(aVar.j, showReservationV3.getReservationNo());
        osObjectBuilder.d1(aVar.k, showReservationV3.getReceiptDatetime());
        osObjectBuilder.d1(aVar.l, showReservationV3.getChangeReceiptDatetime());
        osObjectBuilder.n1(aVar.m, showReservationV3.getReservationName());
        osObjectBuilder.b1(aVar.n, Boolean.valueOf(showReservationV3.getAllInclusive()));
        Entertainment entertainment = showReservationV3.getEntertainment();
        if (entertainment == null) {
            osObjectBuilder.k1(aVar.o);
        } else {
            Entertainment entertainment2 = (Entertainment) map2.get(entertainment);
            if (entertainment2 != null) {
                osObjectBuilder.l1(aVar.o, entertainment2);
            } else {
                osObjectBuilder.l1(aVar.o, jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.vn(m, (jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.a) m.Y().h(Entertainment.class), entertainment, true, map2, set));
            }
        }
        osObjectBuilder.n1(aVar.p, showReservationV3.getShowName());
        osObjectBuilder.d1(aVar.q, showReservationV3.getUseDate());
        osObjectBuilder.d1(aVar.r, showReservationV3.getUseDateTime());
        osObjectBuilder.h1(aVar.s, Integer.valueOf(showReservationV3.getSeqNum()));
        osObjectBuilder.d1(aVar.t, showReservationV3.getEntranceDateTime());
        osObjectBuilder.n1(aVar.u, showReservationV3.getVenue());
        osObjectBuilder.h1(aVar.v, showReservationV3.getAdultNum());
        osObjectBuilder.h1(aVar.w, showReservationV3.getChildNum());
        W<RealmString> childDetails = showReservationV3.getChildDetails();
        if (childDetails != null) {
            W w2 = new W();
            for (int i3 = 0; i3 < childDetails.size(); i3++) {
                RealmString realmString3 = childDetails.get(i3);
                RealmString realmString4 = (RealmString) map2.get(realmString3);
                if (realmString4 != null) {
                    w2.add(realmString4);
                } else {
                    w2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m.Y().h(RealmString.class), realmString3, true, map2, set));
                }
            }
            osObjectBuilder.m1(aVar.x, w2);
        } else {
            osObjectBuilder.m1(aVar.x, new W());
        }
        W<RealmString> seats = showReservationV3.getSeats();
        if (seats != null) {
            W w3 = new W();
            while (i < seats.size()) {
                RealmString realmString5 = seats.get(i);
                RealmString realmString6 = (RealmString) map2.get(realmString5);
                if (realmString6 != null) {
                    w3.add(realmString6);
                } else {
                    w3.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m.Y().h(RealmString.class), realmString5, true, map2, set));
                }
                i++;
                map2 = map;
            }
            osObjectBuilder.m1(aVar.y, w3);
        } else {
            osObjectBuilder.m1(aVar.y, new W());
        }
        osObjectBuilder.n1(aVar.z, showReservationV3.getSeatImageUrl());
        osObjectBuilder.n1(aVar.A, showReservationV3.getAnalyticsName());
        osObjectBuilder.n1(aVar.B, showReservationV3.getMapId());
        osObjectBuilder.n1(aVar.C, showReservationV3.getLatitude());
        osObjectBuilder.n1(aVar.D, showReservationV3.getLongitude());
        osObjectBuilder.b1(aVar.E, Boolean.valueOf(showReservationV3.getInsideMap()));
        osObjectBuilder.h1(aVar.F, Integer.valueOf(showReservationV3.getIconRes()));
        osObjectBuilder.h1(aVar.G, Integer.valueOf(showReservationV3.getSelectedIconRes()));
        osObjectBuilder.n1(aVar.H, showReservationV3.getTitle());
        osObjectBuilder.p1();
        return showReservationV2;
    }

    public static ShowReservationV2 sn(M m, a aVar, ShowReservationV2 showReservationV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(showReservationV2);
        if (oVar != null) {
            return (ShowReservationV2) oVar;
        }
        Set<EnumC1610u> set2 = set;
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(ShowReservationV2.class), set2);
        osObjectBuilder.n1(aVar.e, showReservationV2.getId());
        osObjectBuilder.b1(aVar.f, Boolean.valueOf(showReservationV2.getOwner()));
        osObjectBuilder.n1(aVar.g, showReservationV2.getUrl());
        osObjectBuilder.n1(aVar.i, showReservationV2.getReceiptNo());
        osObjectBuilder.n1(aVar.j, showReservationV2.getReservationNo());
        osObjectBuilder.d1(aVar.k, showReservationV2.getReceiptDatetime());
        osObjectBuilder.d1(aVar.l, showReservationV2.getChangeReceiptDatetime());
        osObjectBuilder.n1(aVar.m, showReservationV2.getReservationName());
        osObjectBuilder.b1(aVar.n, Boolean.valueOf(showReservationV2.getAllInclusive()));
        osObjectBuilder.n1(aVar.p, showReservationV2.getShowName());
        osObjectBuilder.d1(aVar.q, showReservationV2.getUseDate());
        osObjectBuilder.d1(aVar.r, showReservationV2.getUseDateTime());
        osObjectBuilder.h1(aVar.s, Integer.valueOf(showReservationV2.getSeqNum()));
        osObjectBuilder.d1(aVar.t, showReservationV2.getEntranceDateTime());
        osObjectBuilder.n1(aVar.u, showReservationV2.getVenue());
        osObjectBuilder.h1(aVar.v, showReservationV2.getAdultNum());
        osObjectBuilder.h1(aVar.w, showReservationV2.getChildNum());
        osObjectBuilder.n1(aVar.z, showReservationV2.getSeatImageUrl());
        osObjectBuilder.n1(aVar.A, showReservationV2.getAnalyticsName());
        osObjectBuilder.n1(aVar.B, showReservationV2.getMapId());
        osObjectBuilder.n1(aVar.C, showReservationV2.getLatitude());
        osObjectBuilder.n1(aVar.D, showReservationV2.getLongitude());
        osObjectBuilder.b1(aVar.E, Boolean.valueOf(showReservationV2.getInsideMap()));
        osObjectBuilder.h1(aVar.F, Integer.valueOf(showReservationV2.getIconRes()));
        osObjectBuilder.h1(aVar.G, Integer.valueOf(showReservationV2.getSelectedIconRes()));
        osObjectBuilder.n1(aVar.H, showReservationV2.getTitle());
        jp_tokyodisneyresort_portalapp_domain_data_ShowReservationV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_showreservationv2realmproxyCn = Cn(m, osObjectBuilder.o1());
        map.put(showReservationV2, jp_tokyodisneyresort_portalapp_domain_data_showreservationv2realmproxyCn);
        W<RealmString> displayDates = showReservationV2.getDisplayDates();
        if (displayDates != null) {
            W<RealmString> displayDates2 = jp_tokyodisneyresort_portalapp_domain_data_showreservationv2realmproxyCn.getDisplayDates();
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
        Entertainment entertainment = showReservationV2.getEntertainment();
        if (entertainment == null) {
            jp_tokyodisneyresort_portalapp_domain_data_showreservationv2realmproxyCn.W2(null);
        } else {
            Entertainment entertainment2 = (Entertainment) map.get(entertainment);
            if (entertainment2 != null) {
                jp_tokyodisneyresort_portalapp_domain_data_showreservationv2realmproxyCn.W2(entertainment2);
            } else {
                jp_tokyodisneyresort_portalapp_domain_data_showreservationv2realmproxyCn.W2(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.vn(m, (jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.a) m.Y().h(Entertainment.class), entertainment, z, map, set));
            }
        }
        W<RealmString> childDetails = showReservationV2.getChildDetails();
        if (childDetails != null) {
            W<RealmString> childDetails2 = jp_tokyodisneyresort_portalapp_domain_data_showreservationv2realmproxyCn.getChildDetails();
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
        W<RealmString> seats = showReservationV2.getSeats();
        if (seats != null) {
            W<RealmString> seats2 = jp_tokyodisneyresort_portalapp_domain_data_showreservationv2realmproxyCn.getSeats();
            seats2.clear();
            for (int i3 = 0; i3 < seats.size(); i3++) {
                RealmString realmString5 = seats.get(i3);
                RealmString realmString6 = (RealmString) map.get(realmString5);
                if (realmString6 != null) {
                    seats2.add(realmString6);
                } else {
                    seats2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m.Y().h(RealmString.class), realmString5, z, map, set));
                }
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_data_showreservationv2realmproxyCn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ShowReservationV2 tn(M m, a aVar, ShowReservationV2 showReservationV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((showReservationV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(showReservationV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) showReservationV2;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return showReservationV2;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(showReservationV2);
        if (oVar2 != null) {
            return (ShowReservationV2) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_ShowReservationV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_showreservationv2realmproxy = null;
        if (z) {
            Table tableN1 = m.n1(ShowReservationV2.class);
            long jI = tableN1.i(aVar.e, showReservationV2.getId());
            if (jI == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jI), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_showreservationv2realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_ShowReservationV2RealmProxy();
                    map.put(showReservationV2, jp_tokyodisneyresort_portalapp_domain_data_showreservationv2realmproxy);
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
        return z2 ? Dn(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_showreservationv2realmproxy, showReservationV2, map, set) : sn(m, aVar, showReservationV2, z, map, set);
    }

    public static a un(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ShowReservationV2 vn(ShowReservationV2 showReservationV2, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        ShowReservationV2 showReservationV3;
        if (i > i2 || showReservationV2 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(showReservationV2);
        if (aVar == null) {
            showReservationV3 = new ShowReservationV2();
            map.put(showReservationV2, new io.realm.internal.o.a<>(i, showReservationV3));
        } else {
            if (i >= aVar.a) {
                return (ShowReservationV2) aVar.b;
            }
            ShowReservationV2 showReservationV4 = (ShowReservationV2) aVar.b;
            aVar.a = i;
            showReservationV3 = showReservationV4;
        }
        showReservationV3.N(showReservationV2.getId());
        showReservationV3.I(showReservationV2.getOwner());
        showReservationV3.u(showReservationV2.getUrl());
        if (i == i2) {
            showReservationV3.k0(null);
        } else {
            W<RealmString> displayDates = showReservationV2.getDisplayDates();
            W<RealmString> w = new W<>();
            showReservationV3.k0(w);
            int i3 = i + 1;
            int size = displayDates.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(displayDates.get(i4), i3, i2, map));
            }
        }
        showReservationV3.h0(showReservationV2.getReceiptNo());
        showReservationV3.Q0(showReservationV2.getReservationNo());
        showReservationV3.w0(showReservationV2.getReceiptDatetime());
        showReservationV3.B0(showReservationV2.getChangeReceiptDatetime());
        showReservationV3.F0(showReservationV2.getReservationName());
        showReservationV3.E0(showReservationV2.getAllInclusive());
        int i9 = i + 1;
        showReservationV3.W2(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.xn(showReservationV2.getEntertainment(), i9, i2, map));
        showReservationV3.i3(showReservationV2.getShowName());
        showReservationV3.a0(showReservationV2.getUseDate());
        showReservationV3.g1(showReservationV2.getUseDateTime());
        showReservationV3.q1(showReservationV2.getSeqNum());
        showReservationV3.um(showReservationV2.getEntranceDateTime());
        showReservationV3.S3(showReservationV2.getVenue());
        showReservationV3.C1(showReservationV2.getAdultNum());
        showReservationV3.z1(showReservationV2.getChildNum());
        if (i == i2) {
            showReservationV3.o1(null);
        } else {
            W<RealmString> childDetails = showReservationV2.getChildDetails();
            W<RealmString> w2 = new W<>();
            showReservationV3.o1(w2);
            int size2 = childDetails.size();
            for (int i10 = 0; i10 < size2; i10++) {
                w2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(childDetails.get(i10), i9, i2, map));
            }
        }
        if (i == i2) {
            showReservationV3.v3(null);
        } else {
            W<RealmString> seats = showReservationV2.getSeats();
            W<RealmString> w3 = new W<>();
            showReservationV3.v3(w3);
            int size3 = seats.size();
            for (int i11 = 0; i11 < size3; i11++) {
                w3.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(seats.get(i11), i9, i2, map));
            }
        }
        showReservationV3.Gg(showReservationV2.getSeatImageUrl());
        showReservationV3.q(showReservationV2.getAnalyticsName());
        showReservationV3.z(showReservationV2.getMapId());
        showReservationV3.p(showReservationV2.getLatitude());
        showReservationV3.o(showReservationV2.getLongitude());
        showReservationV3.t(showReservationV2.getInsideMap());
        showReservationV3.y(showReservationV2.getIconRes());
        showReservationV3.x(showReservationV2.getSelectedIconRes());
        showReservationV3.i(showReservationV2.getTitle());
        return showReservationV3;
    }

    private static OsObjectSchemaInfo wn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "ShowReservationV2", false, 30, 0);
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
        bVar.a("", "entertainment", RealmFieldType.OBJECT, "Entertainment");
        bVar.b("", "showName", realmFieldType, false, false, false);
        bVar.b("", "useDate", realmFieldType4, false, false, true);
        bVar.b("", "useDateTime", realmFieldType4, false, false, false);
        RealmFieldType realmFieldType5 = RealmFieldType.INTEGER;
        bVar.b("", "seqNum", realmFieldType5, false, false, true);
        bVar.b("", "entranceDateTime", realmFieldType4, false, false, false);
        bVar.b("", "venue", realmFieldType, false, false, false);
        bVar.b("", "adultNum", realmFieldType5, false, false, false);
        bVar.b("", "childNum", realmFieldType5, false, false, false);
        bVar.a("", "childDetails", realmFieldType3, "RealmString");
        bVar.a("", "seats", realmFieldType3, "RealmString");
        bVar.b("", "seatImageUrl", realmFieldType, false, false, false);
        bVar.b("", "analyticsName", realmFieldType, false, false, true);
        bVar.b("", "mapId", realmFieldType, false, false, true);
        bVar.b("", "latitude", realmFieldType, false, false, false);
        bVar.b("", "longitude", realmFieldType, false, false, false);
        bVar.b("", "insideMap", realmFieldType2, false, false, true);
        bVar.b("", "iconRes", realmFieldType5, false, false, true);
        bVar.b("", "selectedIconRes", realmFieldType5, false, false, true);
        bVar.b("", "title", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo xn() {
        return J;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long yn(M m, ShowReservationV2 showReservationV2, Map<Z, Long> map) {
        if ((showReservationV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(showReservationV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) showReservationV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(ShowReservationV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ShowReservationV2.class);
        long j = aVar.e;
        String id = showReservationV2.getId();
        long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j, id) : -1L;
        if (jNativeFindFirstString == -1) {
            jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j, id);
        } else {
            Table.Q(id);
        }
        long j2 = jNativeFindFirstString;
        map.put(showReservationV2, Long.valueOf(j2));
        Table.nativeSetBoolean(nativePtr, aVar.f, j2, showReservationV2.getOwner(), false);
        String url = showReservationV2.getUrl();
        if (url != null) {
            Table.nativeSetString(nativePtr, aVar.g, j2, url, false);
        }
        W<RealmString> displayDates = showReservationV2.getDisplayDates();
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
        String receiptNo = showReservationV2.getReceiptNo();
        if (receiptNo != null) {
            Table.nativeSetString(nativePtr, aVar.i, j2, receiptNo, false);
        }
        String reservationNo = showReservationV2.getReservationNo();
        if (reservationNo != null) {
            Table.nativeSetString(nativePtr, aVar.j, j2, reservationNo, false);
        }
        Date receiptDatetime = showReservationV2.getReceiptDatetime();
        if (receiptDatetime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.k, j2, receiptDatetime.getTime(), false);
        }
        Date changeReceiptDatetime = showReservationV2.getChangeReceiptDatetime();
        if (changeReceiptDatetime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.l, j2, changeReceiptDatetime.getTime(), false);
        }
        String reservationName = showReservationV2.getReservationName();
        if (reservationName != null) {
            Table.nativeSetString(nativePtr, aVar.m, j2, reservationName, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.n, j2, showReservationV2.getAllInclusive(), false);
        Entertainment entertainment = showReservationV2.getEntertainment();
        if (entertainment != null) {
            Long lValueOf2 = map.get(entertainment);
            if (lValueOf2 == null) {
                lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.An(m, entertainment, map));
            }
            Table.nativeSetLink(nativePtr, aVar.o, j2, lValueOf2.longValue(), false);
        }
        String showName = showReservationV2.getShowName();
        if (showName != null) {
            Table.nativeSetString(nativePtr, aVar.p, j2, showName, false);
        }
        Date useDate = showReservationV2.getUseDate();
        if (useDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.q, j2, useDate.getTime(), false);
        }
        Date useDateTime = showReservationV2.getUseDateTime();
        if (useDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.r, j2, useDateTime.getTime(), false);
        }
        Table.nativeSetLong(nativePtr, aVar.s, j2, showReservationV2.getSeqNum(), false);
        Date entranceDateTime = showReservationV2.getEntranceDateTime();
        if (entranceDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.t, j2, entranceDateTime.getTime(), false);
        }
        String venue = showReservationV2.getVenue();
        if (venue != null) {
            Table.nativeSetString(nativePtr, aVar.u, j2, venue, false);
        }
        Integer adultNum = showReservationV2.getAdultNum();
        if (adultNum != null) {
            Table.nativeSetLong(nativePtr, aVar.v, j2, adultNum.longValue(), false);
        }
        Integer childNum = showReservationV2.getChildNum();
        if (childNum != null) {
            Table.nativeSetLong(nativePtr, aVar.w, j2, childNum.longValue(), false);
        }
        W<RealmString> childDetails = showReservationV2.getChildDetails();
        if (childDetails != null) {
            OsList osList2 = new OsList(tableN1.v(j2), aVar.x);
            for (RealmString realmString2 : childDetails) {
                Long lValueOf3 = map.get(realmString2);
                if (lValueOf3 == null) {
                    lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString2, map));
                }
                osList2.k(lValueOf3.longValue());
            }
        }
        W<RealmString> seats = showReservationV2.getSeats();
        if (seats != null) {
            OsList osList3 = new OsList(tableN1.v(j2), aVar.y);
            for (RealmString realmString3 : seats) {
                Long lValueOf4 = map.get(realmString3);
                if (lValueOf4 == null) {
                    lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString3, map));
                }
                osList3.k(lValueOf4.longValue());
            }
        }
        String seatImageUrl = showReservationV2.getSeatImageUrl();
        if (seatImageUrl != null) {
            Table.nativeSetString(nativePtr, aVar.z, j2, seatImageUrl, false);
        }
        String analyticsName = showReservationV2.getAnalyticsName();
        if (analyticsName != null) {
            Table.nativeSetString(nativePtr, aVar.A, j2, analyticsName, false);
        }
        String mapId = showReservationV2.getMapId();
        if (mapId != null) {
            Table.nativeSetString(nativePtr, aVar.B, j2, mapId, false);
        }
        String latitude = showReservationV2.getLatitude();
        if (latitude != null) {
            Table.nativeSetString(nativePtr, aVar.C, j2, latitude, false);
        }
        String longitude = showReservationV2.getLongitude();
        if (longitude != null) {
            Table.nativeSetString(nativePtr, aVar.D, j2, longitude, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.E, j2, showReservationV2.getInsideMap(), false);
        Table.nativeSetLong(nativePtr, aVar.F, j2, showReservationV2.getIconRes(), false);
        Table.nativeSetLong(nativePtr, aVar.G, j2, showReservationV2.getSelectedIconRes(), false);
        String title = showReservationV2.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.H, j2, title, false);
        }
        return j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void zn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(ShowReservationV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ShowReservationV2.class);
        long j = aVar.e;
        while (it.hasNext()) {
            ShowReservationV2 showReservationV2 = (ShowReservationV2) it.next();
            if (!map.containsKey(showReservationV2)) {
                if ((showReservationV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(showReservationV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) showReservationV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(showReservationV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                String id = showReservationV2.getId();
                long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j, id) : -1L;
                if (jNativeFindFirstString == -1) {
                    jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j, id);
                } else {
                    Table.Q(id);
                }
                long j2 = jNativeFindFirstString;
                map.put(showReservationV2, Long.valueOf(j2));
                Table.nativeSetBoolean(nativePtr, aVar.f, j2, showReservationV2.getOwner(), false);
                String url = showReservationV2.getUrl();
                if (url != null) {
                    Table.nativeSetString(nativePtr, aVar.g, j2, url, false);
                }
                W<RealmString> displayDates = showReservationV2.getDisplayDates();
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
                String receiptNo = showReservationV2.getReceiptNo();
                if (receiptNo != null) {
                    Table.nativeSetString(nativePtr, aVar.i, j2, receiptNo, false);
                }
                String reservationNo = showReservationV2.getReservationNo();
                if (reservationNo != null) {
                    Table.nativeSetString(nativePtr, aVar.j, j2, reservationNo, false);
                }
                Date receiptDatetime = showReservationV2.getReceiptDatetime();
                if (receiptDatetime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.k, j2, receiptDatetime.getTime(), false);
                }
                Date changeReceiptDatetime = showReservationV2.getChangeReceiptDatetime();
                if (changeReceiptDatetime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.l, j2, changeReceiptDatetime.getTime(), false);
                }
                String reservationName = showReservationV2.getReservationName();
                if (reservationName != null) {
                    Table.nativeSetString(nativePtr, aVar.m, j2, reservationName, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.n, j2, showReservationV2.getAllInclusive(), false);
                Entertainment entertainment = showReservationV2.getEntertainment();
                if (entertainment != null) {
                    Long lValueOf2 = map.get(entertainment);
                    if (lValueOf2 == null) {
                        lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.An(m, entertainment, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.o, j2, lValueOf2.longValue(), false);
                }
                String showName = showReservationV2.getShowName();
                if (showName != null) {
                    Table.nativeSetString(nativePtr, aVar.p, j2, showName, false);
                }
                Date useDate = showReservationV2.getUseDate();
                if (useDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.q, j2, useDate.getTime(), false);
                }
                Date useDateTime = showReservationV2.getUseDateTime();
                if (useDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.r, j2, useDateTime.getTime(), false);
                }
                Table.nativeSetLong(nativePtr, aVar.s, j2, showReservationV2.getSeqNum(), false);
                Date entranceDateTime = showReservationV2.getEntranceDateTime();
                if (entranceDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.t, j2, entranceDateTime.getTime(), false);
                }
                String venue = showReservationV2.getVenue();
                if (venue != null) {
                    Table.nativeSetString(nativePtr, aVar.u, j2, venue, false);
                }
                Integer adultNum = showReservationV2.getAdultNum();
                if (adultNum != null) {
                    Table.nativeSetLong(nativePtr, aVar.v, j2, adultNum.longValue(), false);
                }
                Integer childNum = showReservationV2.getChildNum();
                if (childNum != null) {
                    Table.nativeSetLong(nativePtr, aVar.w, j2, childNum.longValue(), false);
                }
                W<RealmString> childDetails = showReservationV2.getChildDetails();
                if (childDetails != null) {
                    OsList osList2 = new OsList(tableN1.v(j2), aVar.x);
                    for (RealmString realmString2 : childDetails) {
                        Long lValueOf3 = map.get(realmString2);
                        if (lValueOf3 == null) {
                            lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString2, map));
                        }
                        osList2.k(lValueOf3.longValue());
                    }
                }
                W<RealmString> seats = showReservationV2.getSeats();
                if (seats != null) {
                    OsList osList3 = new OsList(tableN1.v(j2), aVar.y);
                    for (RealmString realmString3 : seats) {
                        Long lValueOf4 = map.get(realmString3);
                        if (lValueOf4 == null) {
                            lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString3, map));
                        }
                        osList3.k(lValueOf4.longValue());
                    }
                }
                String seatImageUrl = showReservationV2.getSeatImageUrl();
                if (seatImageUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.z, j2, seatImageUrl, false);
                }
                String analyticsName = showReservationV2.getAnalyticsName();
                if (analyticsName != null) {
                    Table.nativeSetString(nativePtr, aVar.A, j2, analyticsName, false);
                }
                String mapId = showReservationV2.getMapId();
                if (mapId != null) {
                    Table.nativeSetString(nativePtr, aVar.B, j2, mapId, false);
                }
                String latitude = showReservationV2.getLatitude();
                if (latitude != null) {
                    Table.nativeSetString(nativePtr, aVar.C, j2, latitude, false);
                }
                String longitude = showReservationV2.getLongitude();
                if (longitude != null) {
                    Table.nativeSetString(nativePtr, aVar.D, j2, longitude, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.E, j2, showReservationV2.getInsideMap(), false);
                Table.nativeSetLong(nativePtr, aVar.F, j2, showReservationV2.getIconRes(), false);
                Table.nativeSetLong(nativePtr, aVar.G, j2, showReservationV2.getSelectedIconRes(), false);
                String title = showReservationV2.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.H, j2, title, false);
                }
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    /* JADX INFO: renamed from: A */
    public String getUrl() {
        this.F.e().i();
        return this.F.f().O(this.E.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    public void B0(Date date) {
        if (!this.F.g()) {
            this.F.e().i();
            if (date == null) {
                this.F.f().n(this.E.l);
                return;
            } else {
                this.F.f().t(this.E.l, date);
                return;
            }
        }
        if (this.F.c()) {
            io.realm.internal.q qVarF = this.F.f();
            if (date == null) {
                qVarF.b().N(this.E.l, qVarF.T(), true);
            } else {
                qVarF.b().J(this.E.l, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    /* JADX INFO: renamed from: C */
    public String getMapId() {
        this.F.e().i();
        return this.F.f().O(this.E.B);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    public void C1(Integer num) {
        if (!this.F.g()) {
            this.F.e().i();
            if (num == null) {
                this.F.f().n(this.E.v);
                return;
            } else {
                this.F.f().j(this.E.v, num.intValue());
                return;
            }
        }
        if (this.F.c()) {
            io.realm.internal.q qVarF = this.F.f();
            if (num == null) {
                qVarF.b().N(this.E.v, qVarF.T(), true);
            } else {
                qVarF.b().M(this.E.v, qVarF.T(), num.intValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    /* JADX INFO: renamed from: D */
    public int getSelectedIconRes() {
        this.F.e().i();
        return (int) this.F.f().E(this.E.G);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    public void E0(boolean z) {
        if (!this.F.g()) {
            this.F.e().i();
            this.F.f().x(this.E.n, z);
        } else if (this.F.c()) {
            io.realm.internal.q qVarF = this.F.f();
            qVarF.b().I(this.E.n, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    public void F0(String str) {
        if (!this.F.g()) {
            this.F.e().i();
            if (str == null) {
                this.F.f().n(this.E.m);
                return;
            } else {
                this.F.f().a(this.E.m, str);
                return;
            }
        }
        if (this.F.c()) {
            io.realm.internal.q qVarF = this.F.f();
            if (str == null) {
                qVarF.b().N(this.E.m, qVarF.T(), true);
            } else {
                qVarF.b().O(this.E.m, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    /* JADX INFO: renamed from: F1 */
    public Integer getChildNum() {
        this.F.e().i();
        if (this.F.f().k(this.E.w)) {
            return null;
        }
        return Integer.valueOf((int) this.F.f().E(this.E.w));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    /* JADX INFO: renamed from: G0 */
    public Date getChangeReceiptDatetime() {
        this.F.e().i();
        if (this.F.f().k(this.E.l)) {
            return null;
        }
        return this.F.f().H(this.E.l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    public void Gg(String str) {
        if (!this.F.g()) {
            this.F.e().i();
            if (str == null) {
                this.F.f().n(this.E.z);
                return;
            } else {
                this.F.f().a(this.E.z, str);
                return;
            }
        }
        if (this.F.c()) {
            io.realm.internal.q qVarF = this.F.f();
            if (str == null) {
                qVarF.b().N(this.E.z, qVarF.T(), true);
            } else {
                qVarF.b().O(this.E.z, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    /* JADX INFO: renamed from: Gh */
    public Date getEntranceDateTime() {
        this.F.e().i();
        if (this.F.f().k(this.E.t)) {
            return null;
        }
        return this.F.f().H(this.E.t);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    /* JADX INFO: renamed from: H1 */
    public Integer getAdultNum() {
        this.F.e().i();
        if (this.F.f().k(this.E.v)) {
            return null;
        }
        return Integer.valueOf((int) this.F.f().E(this.E.v));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    public void I(boolean z) {
        if (!this.F.g()) {
            this.F.e().i();
            this.F.f().x(this.E.f, z);
        } else if (this.F.c()) {
            io.realm.internal.q qVarF = this.F.f();
            qVarF.b().I(this.E.f, qVarF.T(), z, true);
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.F != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.E = (a) dVar.c();
        J<ShowReservationV2> j = new J<>(this);
        this.F = j;
        j.m(dVar.e());
        this.F.n(dVar.f());
        this.F.j(dVar.b());
        this.F.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    /* JADX INFO: renamed from: L */
    public boolean getOwner() {
        this.F.e().i();
        return this.F.f().D(this.E.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    public void N(String str) {
        if (this.F.g()) {
            return;
        }
        this.F.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    /* JADX INFO: renamed from: O2 */
    public String getVenue() {
        this.F.e().i();
        return this.F.f().O(this.E.u);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    /* JADX INFO: renamed from: P0 */
    public String getReservationName() {
        this.F.e().i();
        return this.F.f().O(this.E.m);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    public void Q0(String str) {
        if (!this.F.g()) {
            this.F.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'reservationNo' to null.");
            }
            this.F.f().a(this.E.j, str);
            return;
        }
        if (this.F.c()) {
            io.realm.internal.q qVarF = this.F.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'reservationNo' to null.");
            }
            qVarF.b().O(this.E.j, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    public void S3(String str) {
        if (!this.F.g()) {
            this.F.e().i();
            if (str == null) {
                this.F.f().n(this.E.u);
                return;
            } else {
                this.F.f().a(this.E.u, str);
                return;
            }
        }
        if (this.F.c()) {
            io.realm.internal.q qVarF = this.F.f();
            if (str == null) {
                qVarF.b().N(this.E.u, qVarF.T(), true);
            } else {
                qVarF.b().O(this.E.u, qVarF.T(), str, true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    public void W2(Entertainment entertainment) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.F.e();
        if (!this.F.g()) {
            this.F.e().i();
            if (entertainment == 0) {
                this.F.f().J(this.E.o);
                return;
            } else {
                this.F.b(entertainment);
                this.F.f().i(this.E.o, ((io.realm.internal.o) entertainment).wd().f().T());
                return;
            }
        }
        if (this.F.c()) {
            if (this.F.d().contains("entertainment")) {
                abstractC1490c0 = entertainment;
                return;
            }
            if (entertainment != 0) {
                boolean zWm = AbstractC1490c0.Wm(entertainment);
                abstractC1490c0 = entertainment;
                if (!zWm) {
                    abstractC1490c0 = (Entertainment) m.b1(entertainment, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.F.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.E.o);
            } else {
                this.F.b(abstractC1490c0);
                qVarF.b().L(this.E.o, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    /* JADX INFO: renamed from: a */
    public String getId() {
        this.F.e().i();
        return this.F.f().O(this.E.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    public void a0(Date date) {
        if (!this.F.g()) {
            this.F.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'useDate' to null.");
            }
            this.F.f().t(this.E.q, date);
            return;
        }
        if (this.F.c()) {
            io.realm.internal.q qVarF = this.F.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'useDate' to null.");
            }
            qVarF.b().J(this.E.q, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    /* JADX INFO: renamed from: b1 */
    public W<RealmString> getChildDetails() {
        this.F.e().i();
        W<RealmString> w = this.H;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.F.f().G(this.E.x), this.F.e());
        this.H = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    /* JADX INFO: renamed from: b4 */
    public W<RealmString> getSeats() {
        this.F.e().i();
        W<RealmString> w = this.I;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.F.f().G(this.E.y), this.F.e());
        this.I = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    /* JADX INFO: renamed from: d0 */
    public W<RealmString> getDisplayDates() {
        this.F.e().i();
        W<RealmString> w = this.G;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.F.f().G(this.E.h), this.F.e());
        this.G = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    /* JADX INFO: renamed from: d1 */
    public int getSeqNum() {
        this.F.e().i();
        return (int) this.F.f().E(this.E.s);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    public void g1(Date date) {
        if (!this.F.g()) {
            this.F.e().i();
            if (date == null) {
                this.F.f().n(this.E.r);
                return;
            } else {
                this.F.f().t(this.E.r, date);
                return;
            }
        }
        if (this.F.c()) {
            io.realm.internal.q qVarF = this.F.f();
            if (date == null) {
                qVarF.b().N(this.E.r, qVarF.T(), true);
            } else {
                qVarF.b().J(this.E.r, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    public void h0(String str) {
        if (!this.F.g()) {
            this.F.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'receiptNo' to null.");
            }
            this.F.f().a(this.E.i, str);
            return;
        }
        if (this.F.c()) {
            io.realm.internal.q qVarF = this.F.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'receiptNo' to null.");
            }
            qVarF.b().O(this.E.i, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    public void i(String str) {
        if (!this.F.g()) {
            this.F.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            this.F.f().a(this.E.H, str);
            return;
        }
        if (this.F.c()) {
            io.realm.internal.q qVarF = this.F.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            qVarF.b().O(this.E.H, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    /* JADX INFO: renamed from: i0 */
    public Date getUseDate() {
        this.F.e().i();
        return this.F.f().H(this.E.q);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    /* JADX INFO: renamed from: i1 */
    public Date getUseDateTime() {
        this.F.e().i();
        if (this.F.f().k(this.E.r)) {
            return null;
        }
        return this.F.f().H(this.E.r);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    public void i3(String str) {
        if (!this.F.g()) {
            this.F.e().i();
            if (str == null) {
                this.F.f().n(this.E.p);
                return;
            } else {
                this.F.f().a(this.E.p, str);
                return;
            }
        }
        if (this.F.c()) {
            io.realm.internal.q qVarF = this.F.f();
            if (str == null) {
                qVarF.b().N(this.E.p, qVarF.T(), true);
            } else {
                qVarF.b().O(this.E.p, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    /* JADX INFO: renamed from: j */
    public String getTitle() {
        this.F.e().i();
        return this.F.f().O(this.E.H);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    public void k0(W<RealmString> w) {
        int i = 0;
        if (this.F.g()) {
            if (!this.F.c() || this.F.d().contains("displayDates")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.F.e();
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
        this.F.e().i();
        OsList osListG = this.F.f().G(this.E.h);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.F.b(z);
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
            this.F.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    /* JADX INFO: renamed from: l0 */
    public String getReceiptNo() {
        this.F.e().i();
        return this.F.f().O(this.E.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    /* JADX INFO: renamed from: m */
    public String getLatitude() {
        this.F.e().i();
        return this.F.f().O(this.E.C);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    /* JADX INFO: renamed from: n */
    public String getLongitude() {
        this.F.e().i();
        return this.F.f().O(this.E.D);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    public void o(String str) {
        if (!this.F.g()) {
            this.F.e().i();
            if (str == null) {
                this.F.f().n(this.E.D);
                return;
            } else {
                this.F.f().a(this.E.D, str);
                return;
            }
        }
        if (this.F.c()) {
            io.realm.internal.q qVarF = this.F.f();
            if (str == null) {
                qVarF.b().N(this.E.D, qVarF.T(), true);
            } else {
                qVarF.b().O(this.E.D, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    public void o1(W<RealmString> w) {
        int i = 0;
        if (this.F.g()) {
            if (!this.F.c() || this.F.d().contains("childDetails")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.F.e();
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
        this.F.e().i();
        OsList osListG = this.F.f().G(this.E.x);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.F.b(z);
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
            this.F.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    public void p(String str) {
        if (!this.F.g()) {
            this.F.e().i();
            if (str == null) {
                this.F.f().n(this.E.C);
                return;
            } else {
                this.F.f().a(this.E.C, str);
                return;
            }
        }
        if (this.F.c()) {
            io.realm.internal.q qVarF = this.F.f();
            if (str == null) {
                qVarF.b().N(this.E.C, qVarF.T(), true);
            } else {
                qVarF.b().O(this.E.C, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    public void q(String str) {
        if (!this.F.g()) {
            this.F.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'analyticsName' to null.");
            }
            this.F.f().a(this.E.A, str);
            return;
        }
        if (this.F.c()) {
            io.realm.internal.q qVarF = this.F.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'analyticsName' to null.");
            }
            qVarF.b().O(this.E.A, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    public void q1(int i) {
        if (!this.F.g()) {
            this.F.e().i();
            this.F.f().j(this.E.s, i);
        } else if (this.F.c()) {
            io.realm.internal.q qVarF = this.F.f();
            qVarF.b().M(this.E.s, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    /* JADX INFO: renamed from: q2 */
    public Entertainment getEntertainment() {
        this.F.e().i();
        if (this.F.f().N(this.E.o)) {
            return null;
        }
        return (Entertainment) this.F.e().Q(Entertainment.class, this.F.f().q(this.E.o), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    /* JADX INFO: renamed from: r */
    public String getAnalyticsName() {
        this.F.e().i();
        return this.F.f().O(this.E.A);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    /* JADX INFO: renamed from: s */
    public boolean getInsideMap() {
        this.F.e().i();
        return this.F.f().D(this.E.E);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    /* JADX INFO: renamed from: s0 */
    public boolean getAllInclusive() {
        this.F.e().i();
        return this.F.f().D(this.E.n);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    public void t(boolean z) {
        if (!this.F.g()) {
            this.F.e().i();
            this.F.f().x(this.E.E, z);
        } else if (this.F.c()) {
            io.realm.internal.q qVarF = this.F.f();
            qVarF.b().I(this.E.E, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    /* JADX INFO: renamed from: t0 */
    public String getReservationNo() {
        this.F.e().i();
        return this.F.f().O(this.E.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    /* JADX INFO: renamed from: t3 */
    public String getShowName() {
        this.F.e().i();
        return this.F.f().O(this.E.p);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    public void u(String str) {
        if (!this.F.g()) {
            this.F.e().i();
            if (str == null) {
                this.F.f().n(this.E.g);
                return;
            } else {
                this.F.f().a(this.E.g, str);
                return;
            }
        }
        if (this.F.c()) {
            io.realm.internal.q qVarF = this.F.f();
            if (str == null) {
                qVarF.b().N(this.E.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.E.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    public void um(Date date) {
        if (!this.F.g()) {
            this.F.e().i();
            if (date == null) {
                this.F.f().n(this.E.t);
                return;
            } else {
                this.F.f().t(this.E.t, date);
                return;
            }
        }
        if (this.F.c()) {
            io.realm.internal.q qVarF = this.F.f();
            if (date == null) {
                qVarF.b().N(this.E.t, qVarF.T(), true);
            } else {
                qVarF.b().J(this.E.t, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    /* JADX INFO: renamed from: v */
    public int getIconRes() {
        this.F.e().i();
        return (int) this.F.f().E(this.E.F);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    /* JADX INFO: renamed from: v0 */
    public Date getReceiptDatetime() {
        this.F.e().i();
        return this.F.f().H(this.E.k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    public void v3(W<RealmString> w) {
        int i = 0;
        if (this.F.g()) {
            if (!this.F.c() || this.F.d().contains("seats")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.F.e();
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
        this.F.e().i();
        OsList osListG = this.F.f().G(this.E.y);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.F.b(z);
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
            this.F.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    public void w0(Date date) {
        if (!this.F.g()) {
            this.F.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'receiptDatetime' to null.");
            }
            this.F.f().t(this.E.k, date);
            return;
        }
        if (this.F.c()) {
            io.realm.internal.q qVarF = this.F.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'receiptDatetime' to null.");
            }
            qVarF.b().J(this.E.k, qVarF.T(), date, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.F;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    public void x(int i) {
        if (!this.F.g()) {
            this.F.e().i();
            this.F.f().j(this.E.G, i);
        } else if (this.F.c()) {
            io.realm.internal.q qVarF = this.F.f();
            qVarF.b().M(this.E.G, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    public void y(int i) {
        if (!this.F.g()) {
            this.F.e().i();
            this.F.f().j(this.E.F, i);
        } else if (this.F.c()) {
            io.realm.internal.q qVarF = this.F.f();
            qVarF.b().M(this.E.F, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    public void z(String str) {
        if (!this.F.g()) {
            this.F.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'mapId' to null.");
            }
            this.F.f().a(this.E.B, str);
            return;
        }
        if (this.F.c()) {
            io.realm.internal.q qVarF = this.F.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'mapId' to null.");
            }
            qVarF.b().O(this.E.B, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    public void z1(Integer num) {
        if (!this.F.g()) {
            this.F.e().i();
            if (num == null) {
                this.F.f().n(this.E.w);
                return;
            } else {
                this.F.f().j(this.E.w, num.intValue());
                return;
            }
        }
        if (this.F.c()) {
            io.realm.internal.q qVarF = this.F.f();
            if (num == null) {
                qVarF.b().N(this.E.w, qVarF.T(), true);
            } else {
                qVarF.b().M(this.E.w, qVarF.T(), num.intValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2, io.realm.U3
    /* JADX INFO: renamed from: zd */
    public String getSeatImageUrl() {
        this.F.e().i();
        return this.F.f().O(this.E.z);
    }
}
