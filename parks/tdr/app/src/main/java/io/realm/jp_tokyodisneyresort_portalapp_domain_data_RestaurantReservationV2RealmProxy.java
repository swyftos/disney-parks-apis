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
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantOption;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_RestaurantReservationV2RealmProxy extends RestaurantReservationV2 implements io.realm.internal.o, H3 {
    private static final OsObjectSchemaInfo I = vn();
    private a D;
    private J<RestaurantReservationV2> E;
    private W<RealmString> F;
    private W<RealmString> G;
    private W<RestaurantOption> H;

    static final class a extends io.realm.internal.c {
        long A;
        long B;
        long C;
        long D;
        long E;
        long F;
        long G;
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
            super(29);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("RestaurantReservationV2");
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
            this.o = a("restaurant", "restaurant", osObjectSchemaInfoB);
            this.p = a("productName", "productName", osObjectSchemaInfoB);
            this.q = a("useDate", "useDate", osObjectSchemaInfoB);
            this.r = a("useDateTime", "useDateTime", osObjectSchemaInfoB);
            this.s = a("seqNum", "seqNum", osObjectSchemaInfoB);
            this.t = a("adultNum", "adultNum", osObjectSchemaInfoB);
            this.u = a("childNum", "childNum", osObjectSchemaInfoB);
            this.v = a("childDetails", "childDetails", osObjectSchemaInfoB);
            this.w = a("wheelChairNum", "wheelChairNum", osObjectSchemaInfoB);
            this.x = a("stretcherNum", "stretcherNum", osObjectSchemaInfoB);
            this.y = a("options", "options", osObjectSchemaInfoB);
            this.z = a("analyticsName", "analyticsName", osObjectSchemaInfoB);
            this.A = a("mapId", "mapId", osObjectSchemaInfoB);
            this.B = a("latitude", "latitude", osObjectSchemaInfoB);
            this.C = a("longitude", "longitude", osObjectSchemaInfoB);
            this.D = a("insideMap", "insideMap", osObjectSchemaInfoB);
            this.E = a("iconRes", "iconRes", osObjectSchemaInfoB);
            this.F = a("selectedIconRes", "selectedIconRes", osObjectSchemaInfoB);
            this.G = a("title", "title", osObjectSchemaInfoB);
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
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_RestaurantReservationV2RealmProxy() {
        this.E.k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void An(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        long j;
        long j2;
        long j3;
        long j4;
        long j9;
        long j10;
        long j11;
        long j12;
        Table table;
        long j13;
        long j14;
        long j15;
        Table tableN1 = m.n1(RestaurantReservationV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RestaurantReservationV2.class);
        long j16 = aVar.e;
        while (it.hasNext()) {
            RestaurantReservationV2 restaurantReservationV2 = (RestaurantReservationV2) it.next();
            if (!map.containsKey(restaurantReservationV2)) {
                if ((restaurantReservationV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restaurantReservationV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) restaurantReservationV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(restaurantReservationV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                String id = restaurantReservationV2.getId();
                long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j16, id) : -1L;
                if (jNativeFindFirstString == -1) {
                    jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j16, id);
                }
                long j17 = jNativeFindFirstString;
                map.put(restaurantReservationV2, Long.valueOf(j17));
                Table.nativeSetBoolean(nativePtr, aVar.f, j17, restaurantReservationV2.getOwner(), false);
                String url = restaurantReservationV2.getUrl();
                if (url != null) {
                    Table.nativeSetString(nativePtr, aVar.g, j17, url, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, j17, false);
                }
                OsList osList = new OsList(tableN1.v(j17), aVar.h);
                W<RealmString> displayDates = restaurantReservationV2.getDisplayDates();
                if (displayDates == null || displayDates.size() != osList.Y()) {
                    j = nativePtr;
                    j2 = j17;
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
                        j17 = j17;
                    }
                    j = nativePtr;
                    j2 = j17;
                }
                String receiptNo = restaurantReservationV2.getReceiptNo();
                if (receiptNo != null) {
                    j3 = j;
                    j4 = j2;
                    Table.nativeSetString(j3, aVar.i, j4, receiptNo, false);
                } else {
                    j3 = j;
                    j4 = j2;
                    Table.nativeSetNull(j3, aVar.i, j4, false);
                }
                String reservationNo = restaurantReservationV2.getReservationNo();
                if (reservationNo != null) {
                    Table.nativeSetString(j3, aVar.j, j4, reservationNo, false);
                } else {
                    Table.nativeSetNull(j3, aVar.j, j4, false);
                }
                Date receiptDatetime = restaurantReservationV2.getReceiptDatetime();
                if (receiptDatetime != null) {
                    Table.nativeSetTimestamp(j3, aVar.k, j4, receiptDatetime.getTime(), false);
                } else {
                    Table.nativeSetNull(j3, aVar.k, j4, false);
                }
                Date changeReceiptDatetime = restaurantReservationV2.getChangeReceiptDatetime();
                if (changeReceiptDatetime != null) {
                    Table.nativeSetTimestamp(j3, aVar.l, j4, changeReceiptDatetime.getTime(), false);
                } else {
                    Table.nativeSetNull(j3, aVar.l, j4, false);
                }
                String reservationName = restaurantReservationV2.getReservationName();
                if (reservationName != null) {
                    Table.nativeSetString(j3, aVar.m, j4, reservationName, false);
                } else {
                    Table.nativeSetNull(j3, aVar.m, j4, false);
                }
                Table.nativeSetBoolean(j3, aVar.n, j4, restaurantReservationV2.getAllInclusive(), false);
                Restaurant restaurant = restaurantReservationV2.getRestaurant();
                if (restaurant != null) {
                    Long lValueOf3 = map.get(restaurant);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantRealmProxy.Dn(m, restaurant, map));
                    }
                    Table.nativeSetLink(j3, aVar.o, j4, lValueOf3.longValue(), false);
                } else {
                    Table.nativeNullifyLink(j3, aVar.o, j4);
                }
                String productName = restaurantReservationV2.getProductName();
                if (productName != null) {
                    Table.nativeSetString(j3, aVar.p, j4, productName, false);
                } else {
                    Table.nativeSetNull(j3, aVar.p, j4, false);
                }
                Date useDate = restaurantReservationV2.getUseDate();
                if (useDate != null) {
                    Table.nativeSetTimestamp(j3, aVar.q, j4, useDate.getTime(), false);
                } else {
                    Table.nativeSetNull(j3, aVar.q, j4, false);
                }
                Date useDateTime = restaurantReservationV2.getUseDateTime();
                if (useDateTime != null) {
                    Table.nativeSetTimestamp(j3, aVar.r, j4, useDateTime.getTime(), false);
                } else {
                    Table.nativeSetNull(j3, aVar.r, j4, false);
                }
                Table.nativeSetLong(j3, aVar.s, j4, restaurantReservationV2.getSeqNum(), false);
                Integer adultNum = restaurantReservationV2.getAdultNum();
                if (adultNum != null) {
                    Table.nativeSetLong(j3, aVar.t, j4, adultNum.longValue(), false);
                } else {
                    Table.nativeSetNull(j3, aVar.t, j4, false);
                }
                Integer childNum = restaurantReservationV2.getChildNum();
                if (childNum != null) {
                    Table.nativeSetLong(j3, aVar.u, j4, childNum.longValue(), false);
                } else {
                    Table.nativeSetNull(j3, aVar.u, j4, false);
                }
                OsList osList2 = new OsList(tableN1.v(j4), aVar.v);
                W<RealmString> childDetails = restaurantReservationV2.getChildDetails();
                if (childDetails == null || childDetails.size() != osList2.Y()) {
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
                        j3 = j3;
                        j4 = j4;
                    }
                    j9 = j3;
                    j10 = j4;
                }
                Integer wheelChairNum = restaurantReservationV2.getWheelChairNum();
                if (wheelChairNum != null) {
                    long j18 = aVar.w;
                    long jLongValue = wheelChairNum.longValue();
                    j11 = j9;
                    j12 = j10;
                    Table.nativeSetLong(j11, j18, j12, jLongValue, false);
                } else {
                    j11 = j9;
                    j12 = j10;
                    Table.nativeSetNull(j11, aVar.w, j12, false);
                }
                Integer stretcherNum = restaurantReservationV2.getStretcherNum();
                if (stretcherNum != null) {
                    Table.nativeSetLong(j11, aVar.x, j12, stretcherNum.longValue(), false);
                } else {
                    Table.nativeSetNull(j11, aVar.x, j12, false);
                }
                OsList osList3 = new OsList(tableN1.v(j12), aVar.y);
                W<RestaurantOption> options = restaurantReservationV2.getOptions();
                if (options == null || options.size() != osList3.Y()) {
                    table = tableN1;
                    j13 = j11;
                    j14 = j12;
                    osList3.K();
                    if (options != null) {
                        for (RestaurantOption restaurantOption : options) {
                            Long lValueOf6 = map.get(restaurantOption);
                            if (lValueOf6 == null) {
                                lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantOptionRealmProxy.hn(m, restaurantOption, map));
                            }
                            osList3.k(lValueOf6.longValue());
                        }
                    }
                } else {
                    int size3 = options.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        RestaurantOption restaurantOption2 = options.get(i3);
                        Long lValueOf7 = map.get(restaurantOption2);
                        if (lValueOf7 == null) {
                            lValueOf7 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantOptionRealmProxy.hn(m, restaurantOption2, map));
                        }
                        osList3.V(i3, lValueOf7.longValue());
                        i3++;
                        options = options;
                        tableN1 = tableN1;
                        j11 = j11;
                        j12 = j12;
                    }
                    table = tableN1;
                    j13 = j11;
                    j14 = j12;
                }
                String analyticsName = restaurantReservationV2.getAnalyticsName();
                if (analyticsName != null) {
                    nativePtr = j13;
                    j15 = j14;
                    Table.nativeSetString(nativePtr, aVar.z, j15, analyticsName, false);
                } else {
                    nativePtr = j13;
                    j15 = j14;
                    Table.nativeSetNull(nativePtr, aVar.z, j15, false);
                }
                String mapId = restaurantReservationV2.getMapId();
                if (mapId != null) {
                    Table.nativeSetString(nativePtr, aVar.A, j15, mapId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.A, j15, false);
                }
                String latitude = restaurantReservationV2.getLatitude();
                if (latitude != null) {
                    Table.nativeSetString(nativePtr, aVar.B, j15, latitude, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.B, j15, false);
                }
                String longitude = restaurantReservationV2.getLongitude();
                if (longitude != null) {
                    Table.nativeSetString(nativePtr, aVar.C, j15, longitude, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.C, j15, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.D, j15, restaurantReservationV2.getInsideMap(), false);
                Table.nativeSetLong(nativePtr, aVar.E, j15, restaurantReservationV2.getIconRes(), false);
                Table.nativeSetLong(nativePtr, aVar.F, j15, restaurantReservationV2.getSelectedIconRes(), false);
                String title = restaurantReservationV2.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.G, j15, title, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.G, j15, false);
                }
                tableN1 = table;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_RestaurantReservationV2RealmProxy Bn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(RestaurantReservationV2.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_RestaurantReservationV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_restaurantreservationv2realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_RestaurantReservationV2RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_restaurantreservationv2realmproxy;
    }

    static RestaurantReservationV2 Cn(M m, a aVar, RestaurantReservationV2 restaurantReservationV2, RestaurantReservationV2 restaurantReservationV3, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        Map<Z, io.realm.internal.o> map2 = map;
        Set<EnumC1610u> set2 = set;
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(RestaurantReservationV2.class), set2);
        osObjectBuilder.n1(aVar.e, restaurantReservationV3.getId());
        osObjectBuilder.b1(aVar.f, Boolean.valueOf(restaurantReservationV3.getOwner()));
        osObjectBuilder.n1(aVar.g, restaurantReservationV3.getUrl());
        W<RealmString> displayDates = restaurantReservationV3.getDisplayDates();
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
        osObjectBuilder.n1(aVar.i, restaurantReservationV3.getReceiptNo());
        osObjectBuilder.n1(aVar.j, restaurantReservationV3.getReservationNo());
        osObjectBuilder.d1(aVar.k, restaurantReservationV3.getReceiptDatetime());
        osObjectBuilder.d1(aVar.l, restaurantReservationV3.getChangeReceiptDatetime());
        osObjectBuilder.n1(aVar.m, restaurantReservationV3.getReservationName());
        osObjectBuilder.b1(aVar.n, Boolean.valueOf(restaurantReservationV3.getAllInclusive()));
        Restaurant restaurant = restaurantReservationV3.getRestaurant();
        if (restaurant == null) {
            osObjectBuilder.k1(aVar.o);
        } else {
            Restaurant restaurant2 = (Restaurant) map2.get(restaurant);
            if (restaurant2 != null) {
                osObjectBuilder.l1(aVar.o, restaurant2);
            } else {
                osObjectBuilder.l1(aVar.o, jp_tokyodisneyresort_portalapp_domain_data_RestaurantRealmProxy.wn(m, (jp_tokyodisneyresort_portalapp_domain_data_RestaurantRealmProxy.a) m.Y().h(Restaurant.class), restaurant, true, map2, set));
            }
        }
        osObjectBuilder.n1(aVar.p, restaurantReservationV3.getProductName());
        osObjectBuilder.d1(aVar.q, restaurantReservationV3.getUseDate());
        osObjectBuilder.d1(aVar.r, restaurantReservationV3.getUseDateTime());
        osObjectBuilder.h1(aVar.s, Integer.valueOf(restaurantReservationV3.getSeqNum()));
        osObjectBuilder.h1(aVar.t, restaurantReservationV3.getAdultNum());
        osObjectBuilder.h1(aVar.u, restaurantReservationV3.getChildNum());
        W<RealmString> childDetails = restaurantReservationV3.getChildDetails();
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
            osObjectBuilder.m1(aVar.v, w2);
        } else {
            osObjectBuilder.m1(aVar.v, new W());
        }
        osObjectBuilder.h1(aVar.w, restaurantReservationV3.getWheelChairNum());
        osObjectBuilder.h1(aVar.x, restaurantReservationV3.getStretcherNum());
        W<RestaurantOption> options = restaurantReservationV3.getOptions();
        if (options != null) {
            W w3 = new W();
            while (i < options.size()) {
                RestaurantOption restaurantOption = options.get(i);
                RestaurantOption restaurantOption2 = (RestaurantOption) map2.get(restaurantOption);
                if (restaurantOption2 != null) {
                    w3.add(restaurantOption2);
                } else {
                    w3.add(jp_tokyodisneyresort_portalapp_domain_data_RestaurantOptionRealmProxy.an(m, (jp_tokyodisneyresort_portalapp_domain_data_RestaurantOptionRealmProxy.a) m.Y().h(RestaurantOption.class), restaurantOption, true, map2, set));
                }
                i++;
                map2 = map;
            }
            osObjectBuilder.m1(aVar.y, w3);
        } else {
            osObjectBuilder.m1(aVar.y, new W());
        }
        osObjectBuilder.n1(aVar.z, restaurantReservationV3.getAnalyticsName());
        osObjectBuilder.n1(aVar.A, restaurantReservationV3.getMapId());
        osObjectBuilder.n1(aVar.B, restaurantReservationV3.getLatitude());
        osObjectBuilder.n1(aVar.C, restaurantReservationV3.getLongitude());
        osObjectBuilder.b1(aVar.D, Boolean.valueOf(restaurantReservationV3.getInsideMap()));
        osObjectBuilder.h1(aVar.E, Integer.valueOf(restaurantReservationV3.getIconRes()));
        osObjectBuilder.h1(aVar.F, Integer.valueOf(restaurantReservationV3.getSelectedIconRes()));
        osObjectBuilder.n1(aVar.G, restaurantReservationV3.getTitle());
        osObjectBuilder.p1();
        return restaurantReservationV2;
    }

    public static RestaurantReservationV2 rn(M m, a aVar, RestaurantReservationV2 restaurantReservationV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(restaurantReservationV2);
        if (oVar != null) {
            return (RestaurantReservationV2) oVar;
        }
        Set<EnumC1610u> set2 = set;
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(RestaurantReservationV2.class), set2);
        osObjectBuilder.n1(aVar.e, restaurantReservationV2.getId());
        osObjectBuilder.b1(aVar.f, Boolean.valueOf(restaurantReservationV2.getOwner()));
        osObjectBuilder.n1(aVar.g, restaurantReservationV2.getUrl());
        osObjectBuilder.n1(aVar.i, restaurantReservationV2.getReceiptNo());
        osObjectBuilder.n1(aVar.j, restaurantReservationV2.getReservationNo());
        osObjectBuilder.d1(aVar.k, restaurantReservationV2.getReceiptDatetime());
        osObjectBuilder.d1(aVar.l, restaurantReservationV2.getChangeReceiptDatetime());
        osObjectBuilder.n1(aVar.m, restaurantReservationV2.getReservationName());
        osObjectBuilder.b1(aVar.n, Boolean.valueOf(restaurantReservationV2.getAllInclusive()));
        osObjectBuilder.n1(aVar.p, restaurantReservationV2.getProductName());
        osObjectBuilder.d1(aVar.q, restaurantReservationV2.getUseDate());
        osObjectBuilder.d1(aVar.r, restaurantReservationV2.getUseDateTime());
        osObjectBuilder.h1(aVar.s, Integer.valueOf(restaurantReservationV2.getSeqNum()));
        osObjectBuilder.h1(aVar.t, restaurantReservationV2.getAdultNum());
        osObjectBuilder.h1(aVar.u, restaurantReservationV2.getChildNum());
        osObjectBuilder.h1(aVar.w, restaurantReservationV2.getWheelChairNum());
        osObjectBuilder.h1(aVar.x, restaurantReservationV2.getStretcherNum());
        osObjectBuilder.n1(aVar.z, restaurantReservationV2.getAnalyticsName());
        osObjectBuilder.n1(aVar.A, restaurantReservationV2.getMapId());
        osObjectBuilder.n1(aVar.B, restaurantReservationV2.getLatitude());
        osObjectBuilder.n1(aVar.C, restaurantReservationV2.getLongitude());
        osObjectBuilder.b1(aVar.D, Boolean.valueOf(restaurantReservationV2.getInsideMap()));
        osObjectBuilder.h1(aVar.E, Integer.valueOf(restaurantReservationV2.getIconRes()));
        osObjectBuilder.h1(aVar.F, Integer.valueOf(restaurantReservationV2.getSelectedIconRes()));
        osObjectBuilder.n1(aVar.G, restaurantReservationV2.getTitle());
        jp_tokyodisneyresort_portalapp_domain_data_RestaurantReservationV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_restaurantreservationv2realmproxyBn = Bn(m, osObjectBuilder.o1());
        map.put(restaurantReservationV2, jp_tokyodisneyresort_portalapp_domain_data_restaurantreservationv2realmproxyBn);
        W<RealmString> displayDates = restaurantReservationV2.getDisplayDates();
        if (displayDates != null) {
            W<RealmString> displayDates2 = jp_tokyodisneyresort_portalapp_domain_data_restaurantreservationv2realmproxyBn.getDisplayDates();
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
        Restaurant restaurant = restaurantReservationV2.getRestaurant();
        if (restaurant == null) {
            jp_tokyodisneyresort_portalapp_domain_data_restaurantreservationv2realmproxyBn.h4(null);
        } else {
            Restaurant restaurant2 = (Restaurant) map.get(restaurant);
            if (restaurant2 != null) {
                jp_tokyodisneyresort_portalapp_domain_data_restaurantreservationv2realmproxyBn.h4(restaurant2);
            } else {
                jp_tokyodisneyresort_portalapp_domain_data_restaurantreservationv2realmproxyBn.h4(jp_tokyodisneyresort_portalapp_domain_data_RestaurantRealmProxy.wn(m, (jp_tokyodisneyresort_portalapp_domain_data_RestaurantRealmProxy.a) m.Y().h(Restaurant.class), restaurant, z, map, set));
            }
        }
        W<RealmString> childDetails = restaurantReservationV2.getChildDetails();
        if (childDetails != null) {
            W<RealmString> childDetails2 = jp_tokyodisneyresort_portalapp_domain_data_restaurantreservationv2realmproxyBn.getChildDetails();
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
        W<RestaurantOption> options = restaurantReservationV2.getOptions();
        if (options != null) {
            W<RestaurantOption> options2 = jp_tokyodisneyresort_portalapp_domain_data_restaurantreservationv2realmproxyBn.getOptions();
            options2.clear();
            for (int i3 = 0; i3 < options.size(); i3++) {
                RestaurantOption restaurantOption = options.get(i3);
                RestaurantOption restaurantOption2 = (RestaurantOption) map.get(restaurantOption);
                if (restaurantOption2 != null) {
                    options2.add(restaurantOption2);
                } else {
                    options2.add(jp_tokyodisneyresort_portalapp_domain_data_RestaurantOptionRealmProxy.an(m, (jp_tokyodisneyresort_portalapp_domain_data_RestaurantOptionRealmProxy.a) m.Y().h(RestaurantOption.class), restaurantOption, z, map, set));
                }
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_data_restaurantreservationv2realmproxyBn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RestaurantReservationV2 sn(M m, a aVar, RestaurantReservationV2 restaurantReservationV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((restaurantReservationV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restaurantReservationV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) restaurantReservationV2;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return restaurantReservationV2;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(restaurantReservationV2);
        if (oVar2 != null) {
            return (RestaurantReservationV2) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_RestaurantReservationV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_restaurantreservationv2realmproxy = null;
        if (z) {
            Table tableN1 = m.n1(RestaurantReservationV2.class);
            long jI = tableN1.i(aVar.e, restaurantReservationV2.getId());
            if (jI == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jI), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_restaurantreservationv2realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_RestaurantReservationV2RealmProxy();
                    map.put(restaurantReservationV2, jp_tokyodisneyresort_portalapp_domain_data_restaurantreservationv2realmproxy);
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
        return z2 ? Cn(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_restaurantreservationv2realmproxy, restaurantReservationV2, map, set) : rn(m, aVar, restaurantReservationV2, z, map, set);
    }

    public static a tn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RestaurantReservationV2 un(RestaurantReservationV2 restaurantReservationV2, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        RestaurantReservationV2 restaurantReservationV3;
        if (i > i2 || restaurantReservationV2 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(restaurantReservationV2);
        if (aVar == null) {
            restaurantReservationV3 = new RestaurantReservationV2();
            map.put(restaurantReservationV2, new io.realm.internal.o.a<>(i, restaurantReservationV3));
        } else {
            if (i >= aVar.a) {
                return (RestaurantReservationV2) aVar.b;
            }
            RestaurantReservationV2 restaurantReservationV4 = (RestaurantReservationV2) aVar.b;
            aVar.a = i;
            restaurantReservationV3 = restaurantReservationV4;
        }
        restaurantReservationV3.N(restaurantReservationV2.getId());
        restaurantReservationV3.I(restaurantReservationV2.getOwner());
        restaurantReservationV3.u(restaurantReservationV2.getUrl());
        if (i == i2) {
            restaurantReservationV3.k0(null);
        } else {
            W<RealmString> displayDates = restaurantReservationV2.getDisplayDates();
            W<RealmString> w = new W<>();
            restaurantReservationV3.k0(w);
            int i3 = i + 1;
            int size = displayDates.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(displayDates.get(i4), i3, i2, map));
            }
        }
        restaurantReservationV3.h0(restaurantReservationV2.getReceiptNo());
        restaurantReservationV3.Q0(restaurantReservationV2.getReservationNo());
        restaurantReservationV3.w0(restaurantReservationV2.getReceiptDatetime());
        restaurantReservationV3.B0(restaurantReservationV2.getChangeReceiptDatetime());
        restaurantReservationV3.F0(restaurantReservationV2.getReservationName());
        restaurantReservationV3.E0(restaurantReservationV2.getAllInclusive());
        int i9 = i + 1;
        restaurantReservationV3.h4(jp_tokyodisneyresort_portalapp_domain_data_RestaurantRealmProxy.yn(restaurantReservationV2.getRestaurant(), i9, i2, map));
        restaurantReservationV3.I2(restaurantReservationV2.getProductName());
        restaurantReservationV3.a0(restaurantReservationV2.getUseDate());
        restaurantReservationV3.g1(restaurantReservationV2.getUseDateTime());
        restaurantReservationV3.q1(restaurantReservationV2.getSeqNum());
        restaurantReservationV3.C1(restaurantReservationV2.getAdultNum());
        restaurantReservationV3.z1(restaurantReservationV2.getChildNum());
        if (i == i2) {
            restaurantReservationV3.o1(null);
        } else {
            W<RealmString> childDetails = restaurantReservationV2.getChildDetails();
            W<RealmString> w2 = new W<>();
            restaurantReservationV3.o1(w2);
            int size2 = childDetails.size();
            for (int i10 = 0; i10 < size2; i10++) {
                w2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(childDetails.get(i10), i9, i2, map));
            }
        }
        restaurantReservationV3.R2(restaurantReservationV2.getWheelChairNum());
        restaurantReservationV3.r3(restaurantReservationV2.getStretcherNum());
        if (i == i2) {
            restaurantReservationV3.W4(null);
        } else {
            W<RestaurantOption> options = restaurantReservationV2.getOptions();
            W<RestaurantOption> w3 = new W<>();
            restaurantReservationV3.W4(w3);
            int size3 = options.size();
            for (int i11 = 0; i11 < size3; i11++) {
                w3.add(jp_tokyodisneyresort_portalapp_domain_data_RestaurantOptionRealmProxy.cn(options.get(i11), i9, i2, map));
            }
        }
        restaurantReservationV3.q(restaurantReservationV2.getAnalyticsName());
        restaurantReservationV3.z(restaurantReservationV2.getMapId());
        restaurantReservationV3.p(restaurantReservationV2.getLatitude());
        restaurantReservationV3.o(restaurantReservationV2.getLongitude());
        restaurantReservationV3.t(restaurantReservationV2.getInsideMap());
        restaurantReservationV3.y(restaurantReservationV2.getIconRes());
        restaurantReservationV3.x(restaurantReservationV2.getSelectedIconRes());
        restaurantReservationV3.i(restaurantReservationV2.getTitle());
        return restaurantReservationV3;
    }

    private static OsObjectSchemaInfo vn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "RestaurantReservationV2", false, 29, 0);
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
        bVar.a("", "restaurant", RealmFieldType.OBJECT, "Restaurant");
        bVar.b("", "productName", realmFieldType, false, false, false);
        bVar.b("", "useDate", realmFieldType4, false, false, true);
        bVar.b("", "useDateTime", realmFieldType4, false, false, false);
        RealmFieldType realmFieldType5 = RealmFieldType.INTEGER;
        bVar.b("", "seqNum", realmFieldType5, false, false, true);
        bVar.b("", "adultNum", realmFieldType5, false, false, false);
        bVar.b("", "childNum", realmFieldType5, false, false, false);
        bVar.a("", "childDetails", realmFieldType3, "RealmString");
        bVar.b("", "wheelChairNum", realmFieldType5, false, false, false);
        bVar.b("", "stretcherNum", realmFieldType5, false, false, false);
        bVar.a("", "options", realmFieldType3, "RestaurantOption");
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

    public static OsObjectSchemaInfo wn() {
        return I;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long xn(M m, RestaurantReservationV2 restaurantReservationV2, Map<Z, Long> map) {
        if ((restaurantReservationV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restaurantReservationV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) restaurantReservationV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(RestaurantReservationV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RestaurantReservationV2.class);
        long j = aVar.e;
        String id = restaurantReservationV2.getId();
        long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j, id) : -1L;
        if (jNativeFindFirstString == -1) {
            jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j, id);
        } else {
            Table.Q(id);
        }
        long j2 = jNativeFindFirstString;
        map.put(restaurantReservationV2, Long.valueOf(j2));
        Table.nativeSetBoolean(nativePtr, aVar.f, j2, restaurantReservationV2.getOwner(), false);
        String url = restaurantReservationV2.getUrl();
        if (url != null) {
            Table.nativeSetString(nativePtr, aVar.g, j2, url, false);
        }
        W<RealmString> displayDates = restaurantReservationV2.getDisplayDates();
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
        String receiptNo = restaurantReservationV2.getReceiptNo();
        if (receiptNo != null) {
            Table.nativeSetString(nativePtr, aVar.i, j2, receiptNo, false);
        }
        String reservationNo = restaurantReservationV2.getReservationNo();
        if (reservationNo != null) {
            Table.nativeSetString(nativePtr, aVar.j, j2, reservationNo, false);
        }
        Date receiptDatetime = restaurantReservationV2.getReceiptDatetime();
        if (receiptDatetime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.k, j2, receiptDatetime.getTime(), false);
        }
        Date changeReceiptDatetime = restaurantReservationV2.getChangeReceiptDatetime();
        if (changeReceiptDatetime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.l, j2, changeReceiptDatetime.getTime(), false);
        }
        String reservationName = restaurantReservationV2.getReservationName();
        if (reservationName != null) {
            Table.nativeSetString(nativePtr, aVar.m, j2, reservationName, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.n, j2, restaurantReservationV2.getAllInclusive(), false);
        Restaurant restaurant = restaurantReservationV2.getRestaurant();
        if (restaurant != null) {
            Long lValueOf2 = map.get(restaurant);
            if (lValueOf2 == null) {
                lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantRealmProxy.Bn(m, restaurant, map));
            }
            Table.nativeSetLink(nativePtr, aVar.o, j2, lValueOf2.longValue(), false);
        }
        String productName = restaurantReservationV2.getProductName();
        if (productName != null) {
            Table.nativeSetString(nativePtr, aVar.p, j2, productName, false);
        }
        Date useDate = restaurantReservationV2.getUseDate();
        if (useDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.q, j2, useDate.getTime(), false);
        }
        Date useDateTime = restaurantReservationV2.getUseDateTime();
        if (useDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.r, j2, useDateTime.getTime(), false);
        }
        Table.nativeSetLong(nativePtr, aVar.s, j2, restaurantReservationV2.getSeqNum(), false);
        Integer adultNum = restaurantReservationV2.getAdultNum();
        if (adultNum != null) {
            Table.nativeSetLong(nativePtr, aVar.t, j2, adultNum.longValue(), false);
        }
        Integer childNum = restaurantReservationV2.getChildNum();
        if (childNum != null) {
            Table.nativeSetLong(nativePtr, aVar.u, j2, childNum.longValue(), false);
        }
        W<RealmString> childDetails = restaurantReservationV2.getChildDetails();
        if (childDetails != null) {
            OsList osList2 = new OsList(tableN1.v(j2), aVar.v);
            for (RealmString realmString2 : childDetails) {
                Long lValueOf3 = map.get(realmString2);
                if (lValueOf3 == null) {
                    lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString2, map));
                }
                osList2.k(lValueOf3.longValue());
            }
        }
        Integer wheelChairNum = restaurantReservationV2.getWheelChairNum();
        if (wheelChairNum != null) {
            Table.nativeSetLong(nativePtr, aVar.w, j2, wheelChairNum.longValue(), false);
        }
        Integer stretcherNum = restaurantReservationV2.getStretcherNum();
        if (stretcherNum != null) {
            Table.nativeSetLong(nativePtr, aVar.x, j2, stretcherNum.longValue(), false);
        }
        W<RestaurantOption> options = restaurantReservationV2.getOptions();
        if (options != null) {
            OsList osList3 = new OsList(tableN1.v(j2), aVar.y);
            for (RestaurantOption restaurantOption : options) {
                Long lValueOf4 = map.get(restaurantOption);
                if (lValueOf4 == null) {
                    lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantOptionRealmProxy.fn(m, restaurantOption, map));
                }
                osList3.k(lValueOf4.longValue());
            }
        }
        String analyticsName = restaurantReservationV2.getAnalyticsName();
        if (analyticsName != null) {
            Table.nativeSetString(nativePtr, aVar.z, j2, analyticsName, false);
        }
        String mapId = restaurantReservationV2.getMapId();
        if (mapId != null) {
            Table.nativeSetString(nativePtr, aVar.A, j2, mapId, false);
        }
        String latitude = restaurantReservationV2.getLatitude();
        if (latitude != null) {
            Table.nativeSetString(nativePtr, aVar.B, j2, latitude, false);
        }
        String longitude = restaurantReservationV2.getLongitude();
        if (longitude != null) {
            Table.nativeSetString(nativePtr, aVar.C, j2, longitude, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.D, j2, restaurantReservationV2.getInsideMap(), false);
        Table.nativeSetLong(nativePtr, aVar.E, j2, restaurantReservationV2.getIconRes(), false);
        Table.nativeSetLong(nativePtr, aVar.F, j2, restaurantReservationV2.getSelectedIconRes(), false);
        String title = restaurantReservationV2.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.G, j2, title, false);
        }
        return j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void yn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(RestaurantReservationV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RestaurantReservationV2.class);
        long j = aVar.e;
        while (it.hasNext()) {
            RestaurantReservationV2 restaurantReservationV2 = (RestaurantReservationV2) it.next();
            if (!map.containsKey(restaurantReservationV2)) {
                if ((restaurantReservationV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restaurantReservationV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) restaurantReservationV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(restaurantReservationV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                String id = restaurantReservationV2.getId();
                long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j, id) : -1L;
                if (jNativeFindFirstString == -1) {
                    jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j, id);
                } else {
                    Table.Q(id);
                }
                long j2 = jNativeFindFirstString;
                map.put(restaurantReservationV2, Long.valueOf(j2));
                Table.nativeSetBoolean(nativePtr, aVar.f, j2, restaurantReservationV2.getOwner(), false);
                String url = restaurantReservationV2.getUrl();
                if (url != null) {
                    Table.nativeSetString(nativePtr, aVar.g, j2, url, false);
                }
                W<RealmString> displayDates = restaurantReservationV2.getDisplayDates();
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
                String receiptNo = restaurantReservationV2.getReceiptNo();
                if (receiptNo != null) {
                    Table.nativeSetString(nativePtr, aVar.i, j2, receiptNo, false);
                }
                String reservationNo = restaurantReservationV2.getReservationNo();
                if (reservationNo != null) {
                    Table.nativeSetString(nativePtr, aVar.j, j2, reservationNo, false);
                }
                Date receiptDatetime = restaurantReservationV2.getReceiptDatetime();
                if (receiptDatetime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.k, j2, receiptDatetime.getTime(), false);
                }
                Date changeReceiptDatetime = restaurantReservationV2.getChangeReceiptDatetime();
                if (changeReceiptDatetime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.l, j2, changeReceiptDatetime.getTime(), false);
                }
                String reservationName = restaurantReservationV2.getReservationName();
                if (reservationName != null) {
                    Table.nativeSetString(nativePtr, aVar.m, j2, reservationName, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.n, j2, restaurantReservationV2.getAllInclusive(), false);
                Restaurant restaurant = restaurantReservationV2.getRestaurant();
                if (restaurant != null) {
                    Long lValueOf2 = map.get(restaurant);
                    if (lValueOf2 == null) {
                        lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantRealmProxy.Bn(m, restaurant, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.o, j2, lValueOf2.longValue(), false);
                }
                String productName = restaurantReservationV2.getProductName();
                if (productName != null) {
                    Table.nativeSetString(nativePtr, aVar.p, j2, productName, false);
                }
                Date useDate = restaurantReservationV2.getUseDate();
                if (useDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.q, j2, useDate.getTime(), false);
                }
                Date useDateTime = restaurantReservationV2.getUseDateTime();
                if (useDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.r, j2, useDateTime.getTime(), false);
                }
                Table.nativeSetLong(nativePtr, aVar.s, j2, restaurantReservationV2.getSeqNum(), false);
                Integer adultNum = restaurantReservationV2.getAdultNum();
                if (adultNum != null) {
                    Table.nativeSetLong(nativePtr, aVar.t, j2, adultNum.longValue(), false);
                }
                Integer childNum = restaurantReservationV2.getChildNum();
                if (childNum != null) {
                    Table.nativeSetLong(nativePtr, aVar.u, j2, childNum.longValue(), false);
                }
                W<RealmString> childDetails = restaurantReservationV2.getChildDetails();
                if (childDetails != null) {
                    OsList osList2 = new OsList(tableN1.v(j2), aVar.v);
                    for (RealmString realmString2 : childDetails) {
                        Long lValueOf3 = map.get(realmString2);
                        if (lValueOf3 == null) {
                            lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString2, map));
                        }
                        osList2.k(lValueOf3.longValue());
                    }
                }
                Integer wheelChairNum = restaurantReservationV2.getWheelChairNum();
                if (wheelChairNum != null) {
                    Table.nativeSetLong(nativePtr, aVar.w, j2, wheelChairNum.longValue(), false);
                }
                Integer stretcherNum = restaurantReservationV2.getStretcherNum();
                if (stretcherNum != null) {
                    Table.nativeSetLong(nativePtr, aVar.x, j2, stretcherNum.longValue(), false);
                }
                W<RestaurantOption> options = restaurantReservationV2.getOptions();
                if (options != null) {
                    OsList osList3 = new OsList(tableN1.v(j2), aVar.y);
                    for (RestaurantOption restaurantOption : options) {
                        Long lValueOf4 = map.get(restaurantOption);
                        if (lValueOf4 == null) {
                            lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantOptionRealmProxy.fn(m, restaurantOption, map));
                        }
                        osList3.k(lValueOf4.longValue());
                    }
                }
                String analyticsName = restaurantReservationV2.getAnalyticsName();
                if (analyticsName != null) {
                    Table.nativeSetString(nativePtr, aVar.z, j2, analyticsName, false);
                }
                String mapId = restaurantReservationV2.getMapId();
                if (mapId != null) {
                    Table.nativeSetString(nativePtr, aVar.A, j2, mapId, false);
                }
                String latitude = restaurantReservationV2.getLatitude();
                if (latitude != null) {
                    Table.nativeSetString(nativePtr, aVar.B, j2, latitude, false);
                }
                String longitude = restaurantReservationV2.getLongitude();
                if (longitude != null) {
                    Table.nativeSetString(nativePtr, aVar.C, j2, longitude, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.D, j2, restaurantReservationV2.getInsideMap(), false);
                Table.nativeSetLong(nativePtr, aVar.E, j2, restaurantReservationV2.getIconRes(), false);
                Table.nativeSetLong(nativePtr, aVar.F, j2, restaurantReservationV2.getSelectedIconRes(), false);
                String title = restaurantReservationV2.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.G, j2, title, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long zn(M m, RestaurantReservationV2 restaurantReservationV2, Map<Z, Long> map) {
        long j;
        long j2;
        long j3;
        long j4;
        long j9;
        long j10;
        if ((restaurantReservationV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restaurantReservationV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) restaurantReservationV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(RestaurantReservationV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RestaurantReservationV2.class);
        long j11 = aVar.e;
        String id = restaurantReservationV2.getId();
        long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j11, id) : -1L;
        if (jNativeFindFirstString == -1) {
            jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j11, id);
        }
        long j12 = jNativeFindFirstString;
        map.put(restaurantReservationV2, Long.valueOf(j12));
        Table.nativeSetBoolean(nativePtr, aVar.f, j12, restaurantReservationV2.getOwner(), false);
        String url = restaurantReservationV2.getUrl();
        if (url != null) {
            Table.nativeSetString(nativePtr, aVar.g, j12, url, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, j12, false);
        }
        OsList osList = new OsList(tableN1.v(j12), aVar.h);
        W<RealmString> displayDates = restaurantReservationV2.getDisplayDates();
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
        String receiptNo = restaurantReservationV2.getReceiptNo();
        if (receiptNo != null) {
            j2 = j;
            Table.nativeSetString(j2, aVar.i, j12, receiptNo, false);
        } else {
            j2 = j;
            Table.nativeSetNull(j2, aVar.i, j12, false);
        }
        String reservationNo = restaurantReservationV2.getReservationNo();
        if (reservationNo != null) {
            Table.nativeSetString(j2, aVar.j, j12, reservationNo, false);
        } else {
            Table.nativeSetNull(j2, aVar.j, j12, false);
        }
        Date receiptDatetime = restaurantReservationV2.getReceiptDatetime();
        if (receiptDatetime != null) {
            Table.nativeSetTimestamp(j2, aVar.k, j12, receiptDatetime.getTime(), false);
        } else {
            Table.nativeSetNull(j2, aVar.k, j12, false);
        }
        Date changeReceiptDatetime = restaurantReservationV2.getChangeReceiptDatetime();
        if (changeReceiptDatetime != null) {
            Table.nativeSetTimestamp(j2, aVar.l, j12, changeReceiptDatetime.getTime(), false);
        } else {
            Table.nativeSetNull(j2, aVar.l, j12, false);
        }
        String reservationName = restaurantReservationV2.getReservationName();
        if (reservationName != null) {
            Table.nativeSetString(j2, aVar.m, j12, reservationName, false);
        } else {
            Table.nativeSetNull(j2, aVar.m, j12, false);
        }
        Table.nativeSetBoolean(j2, aVar.n, j12, restaurantReservationV2.getAllInclusive(), false);
        Restaurant restaurant = restaurantReservationV2.getRestaurant();
        if (restaurant != null) {
            Long lValueOf3 = map.get(restaurant);
            if (lValueOf3 == null) {
                lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantRealmProxy.Dn(m, restaurant, map));
            }
            Table.nativeSetLink(j2, aVar.o, j12, lValueOf3.longValue(), false);
        } else {
            Table.nativeNullifyLink(j2, aVar.o, j12);
        }
        String productName = restaurantReservationV2.getProductName();
        if (productName != null) {
            Table.nativeSetString(j2, aVar.p, j12, productName, false);
        } else {
            Table.nativeSetNull(j2, aVar.p, j12, false);
        }
        Date useDate = restaurantReservationV2.getUseDate();
        if (useDate != null) {
            Table.nativeSetTimestamp(j2, aVar.q, j12, useDate.getTime(), false);
        } else {
            Table.nativeSetNull(j2, aVar.q, j12, false);
        }
        Date useDateTime = restaurantReservationV2.getUseDateTime();
        if (useDateTime != null) {
            Table.nativeSetTimestamp(j2, aVar.r, j12, useDateTime.getTime(), false);
        } else {
            Table.nativeSetNull(j2, aVar.r, j12, false);
        }
        Table.nativeSetLong(j2, aVar.s, j12, restaurantReservationV2.getSeqNum(), false);
        Integer adultNum = restaurantReservationV2.getAdultNum();
        if (adultNum != null) {
            Table.nativeSetLong(j2, aVar.t, j12, adultNum.longValue(), false);
        } else {
            Table.nativeSetNull(j2, aVar.t, j12, false);
        }
        Integer childNum = restaurantReservationV2.getChildNum();
        if (childNum != null) {
            Table.nativeSetLong(j2, aVar.u, j12, childNum.longValue(), false);
        } else {
            Table.nativeSetNull(j2, aVar.u, j12, false);
        }
        OsList osList2 = new OsList(tableN1.v(j12), aVar.v);
        W<RealmString> childDetails = restaurantReservationV2.getChildDetails();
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
        Integer wheelChairNum = restaurantReservationV2.getWheelChairNum();
        if (wheelChairNum != null) {
            long j13 = aVar.w;
            long jLongValue = wheelChairNum.longValue();
            j4 = j3;
            Table.nativeSetLong(j4, j13, j12, jLongValue, false);
        } else {
            j4 = j3;
            Table.nativeSetNull(j4, aVar.w, j12, false);
        }
        Integer stretcherNum = restaurantReservationV2.getStretcherNum();
        if (stretcherNum != null) {
            Table.nativeSetLong(j4, aVar.x, j12, stretcherNum.longValue(), false);
        } else {
            Table.nativeSetNull(j4, aVar.x, j12, false);
        }
        OsList osList3 = new OsList(tableN1.v(j12), aVar.y);
        W<RestaurantOption> options = restaurantReservationV2.getOptions();
        if (options == null || options.size() != osList3.Y()) {
            j9 = j4;
            osList3.K();
            if (options != null) {
                for (RestaurantOption restaurantOption : options) {
                    Long lValueOf6 = map.get(restaurantOption);
                    if (lValueOf6 == null) {
                        lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantOptionRealmProxy.hn(m, restaurantOption, map));
                    }
                    osList3.k(lValueOf6.longValue());
                }
            }
        } else {
            int size3 = options.size();
            int i3 = 0;
            while (i3 < size3) {
                RestaurantOption restaurantOption2 = options.get(i3);
                Long lValueOf7 = map.get(restaurantOption2);
                if (lValueOf7 == null) {
                    lValueOf7 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantOptionRealmProxy.hn(m, restaurantOption2, map));
                }
                osList3.V(i3, lValueOf7.longValue());
                i3++;
                options = options;
                j4 = j4;
            }
            j9 = j4;
        }
        String analyticsName = restaurantReservationV2.getAnalyticsName();
        if (analyticsName != null) {
            j10 = j9;
            Table.nativeSetString(j10, aVar.z, j12, analyticsName, false);
        } else {
            j10 = j9;
            Table.nativeSetNull(j10, aVar.z, j12, false);
        }
        String mapId = restaurantReservationV2.getMapId();
        if (mapId != null) {
            Table.nativeSetString(j10, aVar.A, j12, mapId, false);
        } else {
            Table.nativeSetNull(j10, aVar.A, j12, false);
        }
        String latitude = restaurantReservationV2.getLatitude();
        if (latitude != null) {
            Table.nativeSetString(j10, aVar.B, j12, latitude, false);
        } else {
            Table.nativeSetNull(j10, aVar.B, j12, false);
        }
        String longitude = restaurantReservationV2.getLongitude();
        if (longitude != null) {
            Table.nativeSetString(j10, aVar.C, j12, longitude, false);
        } else {
            Table.nativeSetNull(j10, aVar.C, j12, false);
        }
        Table.nativeSetBoolean(j10, aVar.D, j12, restaurantReservationV2.getInsideMap(), false);
        Table.nativeSetLong(j10, aVar.E, j12, restaurantReservationV2.getIconRes(), false);
        Table.nativeSetLong(j10, aVar.F, j12, restaurantReservationV2.getSelectedIconRes(), false);
        String title = restaurantReservationV2.getTitle();
        if (title != null) {
            Table.nativeSetString(j10, aVar.G, j12, title, false);
            return j12;
        }
        Table.nativeSetNull(j10, aVar.G, j12, false);
        return j12;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    /* JADX INFO: renamed from: A */
    public String getUrl() {
        this.E.e().i();
        return this.E.f().O(this.D.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    public void B0(Date date) {
        if (!this.E.g()) {
            this.E.e().i();
            if (date == null) {
                this.E.f().n(this.D.l);
                return;
            } else {
                this.E.f().t(this.D.l, date);
                return;
            }
        }
        if (this.E.c()) {
            io.realm.internal.q qVarF = this.E.f();
            if (date == null) {
                qVarF.b().N(this.D.l, qVarF.T(), true);
            } else {
                qVarF.b().J(this.D.l, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    /* JADX INFO: renamed from: C */
    public String getMapId() {
        this.E.e().i();
        return this.E.f().O(this.D.A);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    public void C1(Integer num) {
        if (!this.E.g()) {
            this.E.e().i();
            if (num == null) {
                this.E.f().n(this.D.t);
                return;
            } else {
                this.E.f().j(this.D.t, num.intValue());
                return;
            }
        }
        if (this.E.c()) {
            io.realm.internal.q qVarF = this.E.f();
            if (num == null) {
                qVarF.b().N(this.D.t, qVarF.T(), true);
            } else {
                qVarF.b().M(this.D.t, qVarF.T(), num.intValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    /* JADX INFO: renamed from: D */
    public int getSelectedIconRes() {
        this.E.e().i();
        return (int) this.E.f().E(this.D.F);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    public void E0(boolean z) {
        if (!this.E.g()) {
            this.E.e().i();
            this.E.f().x(this.D.n, z);
        } else if (this.E.c()) {
            io.realm.internal.q qVarF = this.E.f();
            qVarF.b().I(this.D.n, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    public void F0(String str) {
        if (!this.E.g()) {
            this.E.e().i();
            if (str == null) {
                this.E.f().n(this.D.m);
                return;
            } else {
                this.E.f().a(this.D.m, str);
                return;
            }
        }
        if (this.E.c()) {
            io.realm.internal.q qVarF = this.E.f();
            if (str == null) {
                qVarF.b().N(this.D.m, qVarF.T(), true);
            } else {
                qVarF.b().O(this.D.m, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    /* JADX INFO: renamed from: F1 */
    public Integer getChildNum() {
        this.E.e().i();
        if (this.E.f().k(this.D.u)) {
            return null;
        }
        return Integer.valueOf((int) this.E.f().E(this.D.u));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    /* JADX INFO: renamed from: G0 */
    public Date getChangeReceiptDatetime() {
        this.E.e().i();
        if (this.E.f().k(this.D.l)) {
            return null;
        }
        return this.E.f().H(this.D.l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    /* JADX INFO: renamed from: H1 */
    public Integer getAdultNum() {
        this.E.e().i();
        if (this.E.f().k(this.D.t)) {
            return null;
        }
        return Integer.valueOf((int) this.E.f().E(this.D.t));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    public void I(boolean z) {
        if (!this.E.g()) {
            this.E.e().i();
            this.E.f().x(this.D.f, z);
        } else if (this.E.c()) {
            io.realm.internal.q qVarF = this.E.f();
            qVarF.b().I(this.D.f, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    public void I2(String str) {
        if (!this.E.g()) {
            this.E.e().i();
            if (str == null) {
                this.E.f().n(this.D.p);
                return;
            } else {
                this.E.f().a(this.D.p, str);
                return;
            }
        }
        if (this.E.c()) {
            io.realm.internal.q qVarF = this.E.f();
            if (str == null) {
                qVarF.b().N(this.D.p, qVarF.T(), true);
            } else {
                qVarF.b().O(this.D.p, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    /* JADX INFO: renamed from: K5 */
    public W<RestaurantOption> getOptions() {
        this.E.e().i();
        W<RestaurantOption> w = this.H;
        if (w != null) {
            return w;
        }
        W<RestaurantOption> w2 = new W<>(RestaurantOption.class, this.E.f().G(this.D.y), this.E.e());
        this.H = w2;
        return w2;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.E != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.D = (a) dVar.c();
        J<RestaurantReservationV2> j = new J<>(this);
        this.E = j;
        j.m(dVar.e());
        this.E.n(dVar.f());
        this.E.j(dVar.b());
        this.E.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    /* JADX INFO: renamed from: L */
    public boolean getOwner() {
        this.E.e().i();
        return this.E.f().D(this.D.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    public void N(String str) {
        if (this.E.g()) {
            return;
        }
        this.E.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    /* JADX INFO: renamed from: P0 */
    public String getReservationName() {
        this.E.e().i();
        return this.E.f().O(this.D.m);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    public void Q0(String str) {
        if (!this.E.g()) {
            this.E.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'reservationNo' to null.");
            }
            this.E.f().a(this.D.j, str);
            return;
        }
        if (this.E.c()) {
            io.realm.internal.q qVarF = this.E.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'reservationNo' to null.");
            }
            qVarF.b().O(this.D.j, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    public void R2(Integer num) {
        if (!this.E.g()) {
            this.E.e().i();
            if (num == null) {
                this.E.f().n(this.D.w);
                return;
            } else {
                this.E.f().j(this.D.w, num.intValue());
                return;
            }
        }
        if (this.E.c()) {
            io.realm.internal.q qVarF = this.E.f();
            if (num == null) {
                qVarF.b().N(this.D.w, qVarF.T(), true);
            } else {
                qVarF.b().M(this.D.w, qVarF.T(), num.intValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    /* JADX INFO: renamed from: S2 */
    public String getProductName() {
        this.E.e().i();
        return this.E.f().O(this.D.p);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    public void W4(W<RestaurantOption> w) {
        int i = 0;
        if (this.E.g()) {
            if (!this.E.c() || this.E.d().contains("options")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.E.e();
                W<RestaurantOption> w2 = new W<>();
                for (RestaurantOption restaurantOption : w) {
                    if (restaurantOption == null || AbstractC1490c0.Wm(restaurantOption)) {
                        w2.add(restaurantOption);
                    } else {
                        w2.add((RestaurantOption) m.Z0(restaurantOption, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.E.e().i();
        OsList osListG = this.E.f().G(this.D.y);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RestaurantOption) w.get(i);
                this.E.b(z);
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
            Z z2 = (RestaurantOption) w.get(i);
            this.E.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    /* JADX INFO: renamed from: a */
    public String getId() {
        this.E.e().i();
        return this.E.f().O(this.D.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    public void a0(Date date) {
        if (!this.E.g()) {
            this.E.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'useDate' to null.");
            }
            this.E.f().t(this.D.q, date);
            return;
        }
        if (this.E.c()) {
            io.realm.internal.q qVarF = this.E.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'useDate' to null.");
            }
            qVarF.b().J(this.D.q, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    /* JADX INFO: renamed from: b1 */
    public W<RealmString> getChildDetails() {
        this.E.e().i();
        W<RealmString> w = this.G;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.E.f().G(this.D.v), this.E.e());
        this.G = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    /* JADX INFO: renamed from: b5 */
    public Restaurant getRestaurant() {
        this.E.e().i();
        if (this.E.f().N(this.D.o)) {
            return null;
        }
        return (Restaurant) this.E.e().Q(Restaurant.class, this.E.f().q(this.D.o), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    /* JADX INFO: renamed from: d0 */
    public W<RealmString> getDisplayDates() {
        this.E.e().i();
        W<RealmString> w = this.F;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.E.f().G(this.D.h), this.E.e());
        this.F = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    /* JADX INFO: renamed from: d1 */
    public int getSeqNum() {
        this.E.e().i();
        return (int) this.E.f().E(this.D.s);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    public void g1(Date date) {
        if (!this.E.g()) {
            this.E.e().i();
            if (date == null) {
                this.E.f().n(this.D.r);
                return;
            } else {
                this.E.f().t(this.D.r, date);
                return;
            }
        }
        if (this.E.c()) {
            io.realm.internal.q qVarF = this.E.f();
            if (date == null) {
                qVarF.b().N(this.D.r, qVarF.T(), true);
            } else {
                qVarF.b().J(this.D.r, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    public void h0(String str) {
        if (!this.E.g()) {
            this.E.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'receiptNo' to null.");
            }
            this.E.f().a(this.D.i, str);
            return;
        }
        if (this.E.c()) {
            io.realm.internal.q qVarF = this.E.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'receiptNo' to null.");
            }
            qVarF.b().O(this.D.i, qVarF.T(), str, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    public void h4(Restaurant restaurant) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.E.e();
        if (!this.E.g()) {
            this.E.e().i();
            if (restaurant == 0) {
                this.E.f().J(this.D.o);
                return;
            } else {
                this.E.b(restaurant);
                this.E.f().i(this.D.o, ((io.realm.internal.o) restaurant).wd().f().T());
                return;
            }
        }
        if (this.E.c()) {
            if (this.E.d().contains("restaurant")) {
                abstractC1490c0 = restaurant;
                return;
            }
            if (restaurant != 0) {
                boolean zWm = AbstractC1490c0.Wm(restaurant);
                abstractC1490c0 = restaurant;
                if (!zWm) {
                    abstractC1490c0 = (Restaurant) m.b1(restaurant, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.E.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.D.o);
            } else {
                this.E.b(abstractC1490c0);
                qVarF.b().L(this.D.o, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    public void i(String str) {
        if (!this.E.g()) {
            this.E.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            this.E.f().a(this.D.G, str);
            return;
        }
        if (this.E.c()) {
            io.realm.internal.q qVarF = this.E.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            qVarF.b().O(this.D.G, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    /* JADX INFO: renamed from: i0 */
    public Date getUseDate() {
        this.E.e().i();
        return this.E.f().H(this.D.q);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    /* JADX INFO: renamed from: i1 */
    public Date getUseDateTime() {
        this.E.e().i();
        if (this.E.f().k(this.D.r)) {
            return null;
        }
        return this.E.f().H(this.D.r);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    /* JADX INFO: renamed from: j */
    public String getTitle() {
        this.E.e().i();
        return this.E.f().O(this.D.G);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    public void k0(W<RealmString> w) {
        int i = 0;
        if (this.E.g()) {
            if (!this.E.c() || this.E.d().contains("displayDates")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.E.e();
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
        this.E.e().i();
        OsList osListG = this.E.f().G(this.D.h);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.E.b(z);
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
            this.E.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    /* JADX INFO: renamed from: l0 */
    public String getReceiptNo() {
        this.E.e().i();
        return this.E.f().O(this.D.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    /* JADX INFO: renamed from: m */
    public String getLatitude() {
        this.E.e().i();
        return this.E.f().O(this.D.B);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    /* JADX INFO: renamed from: n */
    public String getLongitude() {
        this.E.e().i();
        return this.E.f().O(this.D.C);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    public void o(String str) {
        if (!this.E.g()) {
            this.E.e().i();
            if (str == null) {
                this.E.f().n(this.D.C);
                return;
            } else {
                this.E.f().a(this.D.C, str);
                return;
            }
        }
        if (this.E.c()) {
            io.realm.internal.q qVarF = this.E.f();
            if (str == null) {
                qVarF.b().N(this.D.C, qVarF.T(), true);
            } else {
                qVarF.b().O(this.D.C, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    public void o1(W<RealmString> w) {
        int i = 0;
        if (this.E.g()) {
            if (!this.E.c() || this.E.d().contains("childDetails")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.E.e();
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
        this.E.e().i();
        OsList osListG = this.E.f().G(this.D.v);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.E.b(z);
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
            this.E.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    /* JADX INFO: renamed from: o3 */
    public Integer getStretcherNum() {
        this.E.e().i();
        if (this.E.f().k(this.D.x)) {
            return null;
        }
        return Integer.valueOf((int) this.E.f().E(this.D.x));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    public void p(String str) {
        if (!this.E.g()) {
            this.E.e().i();
            if (str == null) {
                this.E.f().n(this.D.B);
                return;
            } else {
                this.E.f().a(this.D.B, str);
                return;
            }
        }
        if (this.E.c()) {
            io.realm.internal.q qVarF = this.E.f();
            if (str == null) {
                qVarF.b().N(this.D.B, qVarF.T(), true);
            } else {
                qVarF.b().O(this.D.B, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    public void q(String str) {
        if (!this.E.g()) {
            this.E.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'analyticsName' to null.");
            }
            this.E.f().a(this.D.z, str);
            return;
        }
        if (this.E.c()) {
            io.realm.internal.q qVarF = this.E.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'analyticsName' to null.");
            }
            qVarF.b().O(this.D.z, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    public void q1(int i) {
        if (!this.E.g()) {
            this.E.e().i();
            this.E.f().j(this.D.s, i);
        } else if (this.E.c()) {
            io.realm.internal.q qVarF = this.E.f();
            qVarF.b().M(this.D.s, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    /* JADX INFO: renamed from: r */
    public String getAnalyticsName() {
        this.E.e().i();
        return this.E.f().O(this.D.z);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    public void r3(Integer num) {
        if (!this.E.g()) {
            this.E.e().i();
            if (num == null) {
                this.E.f().n(this.D.x);
                return;
            } else {
                this.E.f().j(this.D.x, num.intValue());
                return;
            }
        }
        if (this.E.c()) {
            io.realm.internal.q qVarF = this.E.f();
            if (num == null) {
                qVarF.b().N(this.D.x, qVarF.T(), true);
            } else {
                qVarF.b().M(this.D.x, qVarF.T(), num.intValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    /* JADX INFO: renamed from: s */
    public boolean getInsideMap() {
        this.E.e().i();
        return this.E.f().D(this.D.D);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    /* JADX INFO: renamed from: s0 */
    public boolean getAllInclusive() {
        this.E.e().i();
        return this.E.f().D(this.D.n);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    public void t(boolean z) {
        if (!this.E.g()) {
            this.E.e().i();
            this.E.f().x(this.D.D, z);
        } else if (this.E.c()) {
            io.realm.internal.q qVarF = this.E.f();
            qVarF.b().I(this.D.D, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    /* JADX INFO: renamed from: t0 */
    public String getReservationNo() {
        this.E.e().i();
        return this.E.f().O(this.D.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    public void u(String str) {
        if (!this.E.g()) {
            this.E.e().i();
            if (str == null) {
                this.E.f().n(this.D.g);
                return;
            } else {
                this.E.f().a(this.D.g, str);
                return;
            }
        }
        if (this.E.c()) {
            io.realm.internal.q qVarF = this.E.f();
            if (str == null) {
                qVarF.b().N(this.D.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.D.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    /* JADX INFO: renamed from: v */
    public int getIconRes() {
        this.E.e().i();
        return (int) this.E.f().E(this.D.E);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    /* JADX INFO: renamed from: v0 */
    public Date getReceiptDatetime() {
        this.E.e().i();
        return this.E.f().H(this.D.k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    public void w0(Date date) {
        if (!this.E.g()) {
            this.E.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'receiptDatetime' to null.");
            }
            this.E.f().t(this.D.k, date);
            return;
        }
        if (this.E.c()) {
            io.realm.internal.q qVarF = this.E.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'receiptDatetime' to null.");
            }
            qVarF.b().J(this.D.k, qVarF.T(), date, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.E;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    public void x(int i) {
        if (!this.E.g()) {
            this.E.e().i();
            this.E.f().j(this.D.F, i);
        } else if (this.E.c()) {
            io.realm.internal.q qVarF = this.E.f();
            qVarF.b().M(this.D.F, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    public void y(int i) {
        if (!this.E.g()) {
            this.E.e().i();
            this.E.f().j(this.D.E, i);
        } else if (this.E.c()) {
            io.realm.internal.q qVarF = this.E.f();
            qVarF.b().M(this.D.E, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    /* JADX INFO: renamed from: y2 */
    public Integer getWheelChairNum() {
        this.E.e().i();
        if (this.E.f().k(this.D.w)) {
            return null;
        }
        return Integer.valueOf((int) this.E.f().E(this.D.w));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    public void z(String str) {
        if (!this.E.g()) {
            this.E.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'mapId' to null.");
            }
            this.E.f().a(this.D.A, str);
            return;
        }
        if (this.E.c()) {
            io.realm.internal.q qVarF = this.E.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'mapId' to null.");
            }
            qVarF.b().O(this.D.A, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2, io.realm.H3
    public void z1(Integer num) {
        if (!this.E.g()) {
            this.E.e().i();
            if (num == null) {
                this.E.f().n(this.D.u);
                return;
            } else {
                this.E.f().j(this.D.u, num.intValue());
                return;
            }
        }
        if (this.E.c()) {
            io.realm.internal.q qVarF = this.E.f();
            if (num == null) {
                qVarF.b().N(this.D.u, qVarF.T(), true);
            } else {
                qVarF.b().M(this.D.u, qVarF.T(), num.intValue(), true);
            }
        }
    }
}
