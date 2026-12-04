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
import jp.tokyodisneyresort.portalapp.domain.data.Accessibility;
import jp.tokyodisneyresort.portalapp.domain.data.Announcement;
import jp.tokyodisneyresort.portalapp.domain.data.Area;
import jp.tokyodisneyresort.portalapp.domain.data.ParkOutArea;
import jp.tokyodisneyresort.portalapp.domain.data.Shop;
import jp.tokyodisneyresort.portalapp.domain.data.ShopCategory;
import jp.tokyodisneyresort.portalapp.domain.data.ShopConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.ShopProduct;
import jp.tokyodisneyresort.portalapp.domain.data.Tag;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_ShopRealmProxy extends Shop implements io.realm.internal.o, T3 {
    private static final OsObjectSchemaInfo V = vn();
    private a M;
    private J<Shop> N;
    private W<Announcement> O;
    private W<Tag> P;
    private W<Accessibility> Q;
    private W<RealmString> R;
    private W<RealmString> S;
    private W<ShopCategory> T;
    private W<ShopProduct> U;

    static final class a extends io.realm.internal.c {
        long A;
        long B;
        long C;
        long D;
        long E;
        long F;
        long G;
        long H;
        long I;
        long J;
        long K;
        long L;
        long M;
        long N;
        long O;
        long P;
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
            super(38);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("Shop");
            this.e = a("id", "id", osObjectSchemaInfoB);
            this.f = a("name", "name", osObjectSchemaInfoB);
            this.g = a("nameKana", "nameKana", osObjectSchemaInfoB);
            this.h = a("weight", "weight", osObjectSchemaInfoB);
            this.i = a("parkTypeValue", "parkTypeValue", osObjectSchemaInfoB);
            this.j = a("area", "area", osObjectSchemaInfoB);
            this.k = a("announcements", "announcements", osObjectSchemaInfoB);
            this.l = a("sponsor", "sponsor", osObjectSchemaInfoB);
            this.m = a("overview", "overview", osObjectSchemaInfoB);
            this.n = a("tags", "tags", osObjectSchemaInfoB);
            this.o = a("accessibilities", "accessibilities", osObjectSchemaInfoB);
            this.p = a("locationCode", "locationCode", osObjectSchemaInfoB);
            this.q = a("latitude", "latitude", osObjectSchemaInfoB);
            this.r = a("longitude", "longitude", osObjectSchemaInfoB);
            this.s = a("insideMap", "insideMap", osObjectSchemaInfoB);
            this.t = a("images", "images", osObjectSchemaInfoB);
            this.u = a("thumbnail", "thumbnail", osObjectSchemaInfoB);
            this.v = a("souvenirMedal", "souvenirMedal", osObjectSchemaInfoB);
            this.w = a("note", "note", osObjectSchemaInfoB);
            this.x = a("filters", "filters", osObjectSchemaInfoB);
            this.y = a("facilityCode", "facilityCode", osObjectSchemaInfoB);
            this.z = a("photoMapFlg", "photoMapFlg", osObjectSchemaInfoB);
            this.A = a("standbyPass", "standbyPass", osObjectSchemaInfoB);
            this.B = a("premierAccess", "premierAccess", osObjectSchemaInfoB);
            this.C = a("entryRequest", "entryRequest", osObjectSchemaInfoB);
            this.D = a("dummyFacility", "dummyFacility", osObjectSchemaInfoB);
            this.E = a("onlineReservationTypeValue", "onlineReservationTypeValue", osObjectSchemaInfoB);
            this.F = a("facilityCodeForReservation", "facilityCodeForReservation", osObjectSchemaInfoB);
            this.G = a("reservation", "reservation", osObjectSchemaInfoB);
            this.H = a("categories", "categories", osObjectSchemaInfoB);
            this.I = a("products", "products", osObjectSchemaInfoB);
            this.J = a("parkOutArea", "parkOutArea", osObjectSchemaInfoB);
            this.K = a("analyticsName", "analyticsName", osObjectSchemaInfoB);
            this.L = a("condition", "condition", osObjectSchemaInfoB);
            this.M = a("mapId", "mapId", osObjectSchemaInfoB);
            this.N = a("iconRes", "iconRes", osObjectSchemaInfoB);
            this.O = a("selectedIconRes", "selectedIconRes", osObjectSchemaInfoB);
            this.P = a("title", "title", osObjectSchemaInfoB);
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
            aVar2.I = aVar.I;
            aVar2.J = aVar.J;
            aVar2.K = aVar.K;
            aVar2.L = aVar.L;
            aVar2.M = aVar.M;
            aVar2.N = aVar.N;
            aVar2.O = aVar.O;
            aVar2.P = aVar.P;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_ShopRealmProxy() {
        this.N.k();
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
        long j13;
        long j14;
        long j15;
        long j16;
        long j17;
        long j18;
        long j19;
        long j20;
        long j21;
        long j22;
        long j23;
        Table tableN1 = m.n1(Shop.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Shop.class);
        long j24 = aVar.e;
        while (it.hasNext()) {
            Shop shop = (Shop) it.next();
            if (!map.containsKey(shop)) {
                if ((shop instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(shop)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) shop;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(shop, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                shop.getId();
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j24, shop.getId());
                long j25 = j24;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j25, Long.valueOf(shop.getId()));
                }
                map.put(shop, Long.valueOf(jNativeFindFirstInt));
                String name = shop.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
                }
                String nameKana = shop.getNameKana();
                if (nameKana != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
                }
                Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, shop.getWeight(), false);
                String parkTypeValue = shop.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, parkTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
                }
                Area area = shop.getArea();
                if (area != null) {
                    Long lValueOf = map.get(area);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.jn(m, area, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.j, jNativeFindFirstInt, lValueOf.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.j, jNativeFindFirstInt);
                }
                OsList osList = new OsList(tableN1.v(jNativeFindFirstInt), aVar.k);
                W<Announcement> announcements = shop.getAnnouncements();
                if (announcements == null || announcements.size() != osList.Y()) {
                    j = nativePtr;
                    j2 = jNativeFindFirstInt;
                    osList.K();
                    if (announcements != null) {
                        for (Announcement announcement : announcements) {
                            Long lValueOf2 = map.get(announcement);
                            if (lValueOf2 == null) {
                                lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.in(m, announcement, map));
                            }
                            osList.k(lValueOf2.longValue());
                        }
                    }
                } else {
                    int size = announcements.size();
                    int i = 0;
                    while (i < size) {
                        Announcement announcement2 = announcements.get(i);
                        Long lValueOf3 = map.get(announcement2);
                        if (lValueOf3 == null) {
                            lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.in(m, announcement2, map));
                        }
                        osList.V(i, lValueOf3.longValue());
                        i++;
                        announcements = announcements;
                        nativePtr = nativePtr;
                        jNativeFindFirstInt = jNativeFindFirstInt;
                    }
                    j = nativePtr;
                    j2 = jNativeFindFirstInt;
                }
                String sponsor = shop.getSponsor();
                if (sponsor != null) {
                    j3 = j;
                    j4 = j2;
                    Table.nativeSetString(j3, aVar.l, j4, sponsor, false);
                } else {
                    j3 = j;
                    j4 = j2;
                    Table.nativeSetNull(j3, aVar.l, j4, false);
                }
                String overview = shop.getOverview();
                if (overview != null) {
                    Table.nativeSetString(j3, aVar.m, j4, overview, false);
                } else {
                    Table.nativeSetNull(j3, aVar.m, j4, false);
                }
                OsList osList2 = new OsList(tableN1.v(j4), aVar.n);
                W<Tag> tags = shop.getTags();
                if (tags == null || tags.size() != osList2.Y()) {
                    j9 = j3;
                    osList2.K();
                    if (tags != null) {
                        for (Tag tag : tags) {
                            Long lValueOf4 = map.get(tag);
                            if (lValueOf4 == null) {
                                lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.hn(m, tag, map));
                            }
                            osList2.k(lValueOf4.longValue());
                        }
                    }
                } else {
                    int size2 = tags.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Tag tag2 = tags.get(i2);
                        Long lValueOf5 = map.get(tag2);
                        if (lValueOf5 == null) {
                            lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.hn(m, tag2, map));
                        }
                        osList2.V(i2, lValueOf5.longValue());
                        i2++;
                        size2 = size2;
                        j3 = j3;
                    }
                    j9 = j3;
                }
                OsList osList3 = new OsList(tableN1.v(j4), aVar.o);
                W<Accessibility> accessibilities = shop.getAccessibilities();
                if (accessibilities == null || accessibilities.size() != osList3.Y()) {
                    j10 = j4;
                    osList3.K();
                    if (accessibilities != null) {
                        for (Accessibility accessibility : accessibilities) {
                            Long lValueOf6 = map.get(accessibility);
                            if (lValueOf6 == null) {
                                lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.in(m, accessibility, map));
                            }
                            osList3.k(lValueOf6.longValue());
                        }
                    }
                } else {
                    int size3 = accessibilities.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        Accessibility accessibility2 = accessibilities.get(i3);
                        Long lValueOf7 = map.get(accessibility2);
                        if (lValueOf7 == null) {
                            lValueOf7 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.in(m, accessibility2, map));
                        }
                        osList3.V(i3, lValueOf7.longValue());
                        i3++;
                        accessibilities = accessibilities;
                        size3 = size3;
                        j4 = j4;
                    }
                    j10 = j4;
                }
                String locationCode = shop.getLocationCode();
                if (locationCode != null) {
                    j11 = j9;
                    j12 = j10;
                    Table.nativeSetString(j11, aVar.p, j12, locationCode, false);
                } else {
                    j11 = j9;
                    j12 = j10;
                    Table.nativeSetNull(j11, aVar.p, j12, false);
                }
                String latitude = shop.getLatitude();
                if (latitude != null) {
                    Table.nativeSetString(j11, aVar.q, j12, latitude, false);
                } else {
                    Table.nativeSetNull(j11, aVar.q, j12, false);
                }
                String longitude = shop.getLongitude();
                if (longitude != null) {
                    Table.nativeSetString(j11, aVar.r, j12, longitude, false);
                } else {
                    Table.nativeSetNull(j11, aVar.r, j12, false);
                }
                Table.nativeSetBoolean(j11, aVar.s, j12, shop.getInsideMap(), false);
                OsList osList4 = new OsList(tableN1.v(j12), aVar.t);
                W<RealmString> images = shop.getImages();
                if (images == null || images.size() != osList4.Y()) {
                    j13 = j11;
                    j14 = j12;
                    osList4.K();
                    if (images != null) {
                        for (RealmString realmString : images) {
                            Long lValueOf8 = map.get(realmString);
                            if (lValueOf8 == null) {
                                lValueOf8 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString, map));
                            }
                            osList4.k(lValueOf8.longValue());
                        }
                    }
                } else {
                    int size4 = images.size();
                    int i4 = 0;
                    while (i4 < size4) {
                        RealmString realmString2 = images.get(i4);
                        Long lValueOf9 = map.get(realmString2);
                        if (lValueOf9 == null) {
                            lValueOf9 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString2, map));
                        }
                        osList4.V(i4, lValueOf9.longValue());
                        i4++;
                        images = images;
                        j11 = j11;
                        j12 = j12;
                    }
                    j13 = j11;
                    j14 = j12;
                }
                String thumbnail = shop.getThumbnail();
                if (thumbnail != null) {
                    j15 = j13;
                    j16 = j14;
                    Table.nativeSetString(j15, aVar.u, j16, thumbnail, false);
                } else {
                    j15 = j13;
                    j16 = j14;
                    Table.nativeSetNull(j15, aVar.u, j16, false);
                }
                Table.nativeSetBoolean(j15, aVar.v, j16, shop.getSouvenirMedal(), false);
                String note = shop.getNote();
                if (note != null) {
                    Table.nativeSetString(j15, aVar.w, j16, note, false);
                } else {
                    Table.nativeSetNull(j15, aVar.w, j16, false);
                }
                OsList osList5 = new OsList(tableN1.v(j16), aVar.x);
                W<RealmString> filters = shop.getFilters();
                if (filters == null || filters.size() != osList5.Y()) {
                    j17 = j15;
                    j18 = j16;
                    osList5.K();
                    if (filters != null) {
                        for (RealmString realmString3 : filters) {
                            Long lValueOf10 = map.get(realmString3);
                            if (lValueOf10 == null) {
                                lValueOf10 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString3, map));
                            }
                            osList5.k(lValueOf10.longValue());
                        }
                    }
                } else {
                    int size5 = filters.size();
                    int i9 = 0;
                    while (i9 < size5) {
                        RealmString realmString4 = filters.get(i9);
                        Long lValueOf11 = map.get(realmString4);
                        if (lValueOf11 == null) {
                            lValueOf11 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString4, map));
                        }
                        osList5.V(i9, lValueOf11.longValue());
                        i9++;
                        filters = filters;
                        j15 = j15;
                        j16 = j16;
                    }
                    j17 = j15;
                    j18 = j16;
                }
                String facilityCode = shop.getFacilityCode();
                if (facilityCode != null) {
                    j19 = j17;
                    j20 = j18;
                    Table.nativeSetString(j19, aVar.y, j20, facilityCode, false);
                } else {
                    j19 = j17;
                    j20 = j18;
                    Table.nativeSetNull(j19, aVar.y, j20, false);
                }
                Boolean photoMapFlg = shop.getPhotoMapFlg();
                if (photoMapFlg != null) {
                    Table.nativeSetBoolean(j19, aVar.z, j20, photoMapFlg.booleanValue(), false);
                } else {
                    Table.nativeSetNull(j19, aVar.z, j20, false);
                }
                Table.nativeSetBoolean(j19, aVar.A, j20, shop.getStandbyPass(), false);
                Table.nativeSetBoolean(j19, aVar.B, j20, shop.getPremierAccess(), false);
                Table.nativeSetBoolean(j19, aVar.C, j20, shop.getEntryRequest(), false);
                Table.nativeSetBoolean(j19, aVar.D, j20, shop.getDummyFacility(), false);
                String onlineReservationTypeValue = shop.getOnlineReservationTypeValue();
                if (onlineReservationTypeValue != null) {
                    Table.nativeSetString(j19, aVar.E, j20, onlineReservationTypeValue, false);
                } else {
                    Table.nativeSetNull(j19, aVar.E, j20, false);
                }
                String facilityCodeForReservation = shop.getFacilityCodeForReservation();
                if (facilityCodeForReservation != null) {
                    Table.nativeSetString(j19, aVar.F, j20, facilityCodeForReservation, false);
                } else {
                    Table.nativeSetNull(j19, aVar.F, j20, false);
                }
                Table.nativeSetBoolean(j19, aVar.G, j20, shop.getReservation(), false);
                OsList osList6 = new OsList(tableN1.v(j20), aVar.H);
                W<ShopCategory> categories = shop.getCategories();
                if (categories == null || categories.size() != osList6.Y()) {
                    j21 = j19;
                    osList6.K();
                    if (categories != null) {
                        for (ShopCategory shopCategory : categories) {
                            Long lValueOf12 = map.get(shopCategory);
                            if (lValueOf12 == null) {
                                lValueOf12 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShopCategoryRealmProxy.hn(m, shopCategory, map));
                            }
                            osList6.k(lValueOf12.longValue());
                        }
                    }
                } else {
                    int size6 = categories.size();
                    int i10 = 0;
                    while (i10 < size6) {
                        ShopCategory shopCategory2 = categories.get(i10);
                        Long lValueOf13 = map.get(shopCategory2);
                        if (lValueOf13 == null) {
                            lValueOf13 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShopCategoryRealmProxy.hn(m, shopCategory2, map));
                        }
                        osList6.V(i10, lValueOf13.longValue());
                        i10++;
                        size6 = size6;
                        j19 = j19;
                    }
                    j21 = j19;
                }
                OsList osList7 = new OsList(tableN1.v(j20), aVar.I);
                W<ShopProduct> products = shop.getProducts();
                if (products == null || products.size() != osList7.Y()) {
                    j22 = j20;
                    osList7.K();
                    if (products != null) {
                        for (ShopProduct shopProduct : products) {
                            Long lValueOf14 = map.get(shopProduct);
                            if (lValueOf14 == null) {
                                lValueOf14 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShopProductRealmProxy.hn(m, shopProduct, map));
                            }
                            osList7.k(lValueOf14.longValue());
                        }
                    }
                } else {
                    int size7 = products.size();
                    int i11 = 0;
                    while (i11 < size7) {
                        ShopProduct shopProduct2 = products.get(i11);
                        Long lValueOf15 = map.get(shopProduct2);
                        if (lValueOf15 == null) {
                            lValueOf15 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShopProductRealmProxy.hn(m, shopProduct2, map));
                        }
                        osList7.V(i11, lValueOf15.longValue());
                        i11++;
                        products = products;
                        size7 = size7;
                        j20 = j20;
                    }
                    j22 = j20;
                }
                ParkOutArea parkOutArea = shop.getParkOutArea();
                if (parkOutArea != null) {
                    Long lValueOf16 = map.get(parkOutArea);
                    if (lValueOf16 == null) {
                        lValueOf16 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.in(m, parkOutArea, map));
                    }
                    nativePtr = j21;
                    j23 = j22;
                    Table.nativeSetLink(nativePtr, aVar.J, j23, lValueOf16.longValue(), false);
                } else {
                    nativePtr = j21;
                    j23 = j22;
                    Table.nativeNullifyLink(nativePtr, aVar.J, j23);
                }
                String analyticsName = shop.getAnalyticsName();
                if (analyticsName != null) {
                    Table.nativeSetString(nativePtr, aVar.K, j23, analyticsName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.K, j23, false);
                }
                ShopConditionV5 condition = shop.getCondition();
                if (condition != null) {
                    Long lValueOf17 = map.get(condition);
                    if (lValueOf17 == null) {
                        lValueOf17 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy.sn(m, condition, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.L, j23, lValueOf17.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.L, j23);
                }
                String mapId = shop.getMapId();
                if (mapId != null) {
                    Table.nativeSetString(nativePtr, aVar.M, j23, mapId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.M, j23, false);
                }
                Table.nativeSetLong(nativePtr, aVar.N, j23, shop.getIconRes(), false);
                Table.nativeSetLong(nativePtr, aVar.O, j23, shop.getSelectedIconRes(), false);
                String title = shop.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.P, j23, title, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.P, j23, false);
                }
                j24 = j25;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_ShopRealmProxy Bn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(Shop.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_ShopRealmProxy jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_ShopRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxy;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0368  */
    /* JADX WARN: Code duplicated, block: B:103:0x038e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0394  */
    /* JADX WARN: Code duplicated, block: B:106:0x039c  */
    /* JADX WARN: Code duplicated, block: B:107:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:12:0x007e  */
    /* JADX WARN: Code duplicated, block: B:15:0x008a  */
    /* JADX WARN: Code duplicated, block: B:17:0x0099  */
    /* JADX WARN: Code duplicated, block: B:18:0x009d  */
    /* JADX WARN: Code duplicated, block: B:21:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:24:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:27:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:29:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:30:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:33:0x011a  */
    /* JADX WARN: Code duplicated, block: B:36:0x012a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0136  */
    /* JADX WARN: Code duplicated, block: B:41:0x0145  */
    /* JADX WARN: Code duplicated, block: B:42:0x0149  */
    /* JADX WARN: Code duplicated, block: B:45:0x0167  */
    /* JADX WARN: Code duplicated, block: B:48:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:51:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:53:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:54:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:57:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:60:0x020b  */
    /* JADX WARN: Code duplicated, block: B:63:0x0217  */
    /* JADX WARN: Code duplicated, block: B:65:0x0226  */
    /* JADX WARN: Code duplicated, block: B:66:0x022a  */
    /* JADX WARN: Code duplicated, block: B:69:0x0246  */
    /* JADX WARN: Code duplicated, block: B:72:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:75:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:77:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:78:0x02da  */
    /* JADX WARN: Code duplicated, block: B:81:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:84:0x0308  */
    /* JADX WARN: Code duplicated, block: B:87:0x0313  */
    /* JADX WARN: Code duplicated, block: B:89:0x0322  */
    /* JADX WARN: Code duplicated, block: B:90:0x0326  */
    /* JADX WARN: Code duplicated, block: B:93:0x0344  */
    /* JADX WARN: Code duplicated, block: B:96:0x0354  */
    /* JADX WARN: Code duplicated, block: B:97:0x035a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0362  */
    static Shop Cn(M m, a aVar, Shop shop, Shop shop2, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        W<Announcement> announcements;
        int i;
        W<Tag> tags;
        W<Accessibility> accessibilities;
        W<RealmString> images;
        W<RealmString> filters;
        W<ShopCategory> categories;
        W<ShopProduct> products;
        ParkOutArea parkOutArea;
        ParkOutArea parkOutArea2;
        ShopConditionV5 condition;
        ShopConditionV5 shopConditionV5;
        W w;
        ShopProduct shopProduct;
        ShopProduct shopProduct2;
        W w2;
        int i2;
        ShopCategory shopCategory;
        ShopCategory shopCategory2;
        W w3;
        int i3;
        RealmString realmString;
        RealmString realmString2;
        W w8;
        int i4;
        RealmString realmString3;
        RealmString realmString4;
        W w9;
        int i9;
        Accessibility accessibility;
        Accessibility accessibility2;
        W w10;
        int i10;
        Tag tag;
        Tag tag2;
        W w11;
        int i11;
        Announcement announcement;
        Announcement announcement2;
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(Shop.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(shop2.getId()));
        osObjectBuilder.n1(aVar.f, shop2.getName());
        osObjectBuilder.n1(aVar.g, shop2.getNameKana());
        osObjectBuilder.i1(aVar.h, Long.valueOf(shop2.getWeight()));
        osObjectBuilder.n1(aVar.i, shop2.getParkTypeValue());
        Area area = shop2.getArea();
        if (area != null) {
            Area area2 = (Area) map.get(area);
            if (area2 != null) {
                osObjectBuilder.l1(aVar.j, area2);
            } else {
                m2 = m;
                map2 = map;
                set2 = set;
                osObjectBuilder.l1(aVar.j, jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.a) m.Y().h(Area.class), area, true, map2, set2));
            }
            announcements = shop2.getAnnouncements();
            if (announcements != null) {
                w11 = new W();
                for (i11 = 0; i11 < announcements.size(); i11++) {
                    announcement = announcements.get(i11);
                    announcement2 = (Announcement) map2.get(announcement);
                    if (announcement2 != null) {
                        w11.add(announcement2);
                    } else {
                        w11.add(jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.a) m2.Y().h(Announcement.class), announcement, true, map2, set2));
                    }
                }
                osObjectBuilder.m1(aVar.k, w11);
            } else {
                osObjectBuilder.m1(aVar.k, new W());
            }
            osObjectBuilder.n1(aVar.l, shop2.getSponsor());
            osObjectBuilder.n1(aVar.m, shop2.getOverview());
            tags = shop2.getTags();
            if (tags != null) {
                w10 = new W();
                for (i10 = 0; i10 < tags.size(); i10++) {
                    tag = tags.get(i10);
                    tag2 = (Tag) map2.get(tag);
                    if (tag2 != null) {
                        w10.add(tag2);
                    } else {
                        w10.add(jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.a) m2.Y().h(Tag.class), tag, true, map2, set2));
                    }
                }
                osObjectBuilder.m1(aVar.n, w10);
            } else {
                osObjectBuilder.m1(aVar.n, new W());
            }
            accessibilities = shop2.getAccessibilities();
            if (accessibilities != null) {
                w9 = new W();
                for (i9 = 0; i9 < accessibilities.size(); i9++) {
                    accessibility = accessibilities.get(i9);
                    accessibility2 = (Accessibility) map2.get(accessibility);
                    if (accessibility2 != null) {
                        w9.add(accessibility2);
                    } else {
                        w9.add(jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.a) m2.Y().h(Accessibility.class), accessibility, true, map2, set2));
                    }
                }
                osObjectBuilder.m1(aVar.o, w9);
            } else {
                osObjectBuilder.m1(aVar.o, new W());
            }
            osObjectBuilder.n1(aVar.p, shop2.getLocationCode());
            osObjectBuilder.n1(aVar.q, shop2.getLatitude());
            osObjectBuilder.n1(aVar.r, shop2.getLongitude());
            osObjectBuilder.b1(aVar.s, Boolean.valueOf(shop2.getInsideMap()));
            images = shop2.getImages();
            if (images != null) {
                w8 = new W();
                for (i4 = 0; i4 < images.size(); i4++) {
                    realmString3 = images.get(i4);
                    realmString4 = (RealmString) map2.get(realmString3);
                    if (realmString4 != null) {
                        w8.add(realmString4);
                    } else {
                        w8.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m2.Y().h(RealmString.class), realmString3, true, map2, set2));
                    }
                }
                osObjectBuilder.m1(aVar.t, w8);
            } else {
                osObjectBuilder.m1(aVar.t, new W());
            }
            osObjectBuilder.n1(aVar.u, shop2.getThumbnail());
            osObjectBuilder.b1(aVar.v, Boolean.valueOf(shop2.getSouvenirMedal()));
            osObjectBuilder.n1(aVar.w, shop2.getNote());
            filters = shop2.getFilters();
            if (filters != null) {
                w3 = new W();
                for (i3 = 0; i3 < filters.size(); i3++) {
                    realmString = filters.get(i3);
                    realmString2 = (RealmString) map2.get(realmString);
                    if (realmString2 != null) {
                        w3.add(realmString2);
                    } else {
                        w3.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m2.Y().h(RealmString.class), realmString, true, map2, set2));
                    }
                }
                osObjectBuilder.m1(aVar.x, w3);
            } else {
                osObjectBuilder.m1(aVar.x, new W());
            }
            osObjectBuilder.n1(aVar.y, shop2.getFacilityCode());
            osObjectBuilder.b1(aVar.z, shop2.getPhotoMapFlg());
            osObjectBuilder.b1(aVar.A, Boolean.valueOf(shop2.getStandbyPass()));
            osObjectBuilder.b1(aVar.B, Boolean.valueOf(shop2.getPremierAccess()));
            osObjectBuilder.b1(aVar.C, Boolean.valueOf(shop2.getEntryRequest()));
            osObjectBuilder.b1(aVar.D, Boolean.valueOf(shop2.getDummyFacility()));
            osObjectBuilder.n1(aVar.E, shop2.getOnlineReservationTypeValue());
            osObjectBuilder.n1(aVar.F, shop2.getFacilityCodeForReservation());
            osObjectBuilder.b1(aVar.G, Boolean.valueOf(shop2.getReservation()));
            categories = shop2.getCategories();
            if (categories != null) {
                w2 = new W();
                for (i2 = 0; i2 < categories.size(); i2++) {
                    shopCategory = categories.get(i2);
                    shopCategory2 = (ShopCategory) map2.get(shopCategory);
                    if (shopCategory2 != null) {
                        w2.add(shopCategory2);
                    } else {
                        w2.add(jp_tokyodisneyresort_portalapp_domain_data_ShopCategoryRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_ShopCategoryRealmProxy.a) m2.Y().h(ShopCategory.class), shopCategory, true, map2, set2));
                    }
                }
                osObjectBuilder.m1(aVar.H, w2);
            } else {
                osObjectBuilder.m1(aVar.H, new W());
            }
            products = shop2.getProducts();
            if (products != null) {
                w = new W();
                for (i = 0; i < products.size(); i++) {
                    shopProduct = products.get(i);
                    shopProduct2 = (ShopProduct) map2.get(shopProduct);
                    if (shopProduct2 != null) {
                        w.add(shopProduct2);
                    } else {
                        w.add(jp_tokyodisneyresort_portalapp_domain_data_ShopProductRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_ShopProductRealmProxy.a) m2.Y().h(ShopProduct.class), shopProduct, true, map2, set2));
                    }
                }
                osObjectBuilder.m1(aVar.I, w);
            } else {
                osObjectBuilder.m1(aVar.I, new W());
            }
            parkOutArea = shop2.getParkOutArea();
            if (parkOutArea == null) {
                osObjectBuilder.k1(aVar.J);
            } else {
                parkOutArea2 = (ParkOutArea) map2.get(parkOutArea);
                if (parkOutArea2 != null) {
                    osObjectBuilder.l1(aVar.J, parkOutArea2);
                } else {
                    osObjectBuilder.l1(aVar.J, jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.a) m2.Y().h(ParkOutArea.class), parkOutArea, true, map2, set2));
                }
            }
            osObjectBuilder.n1(aVar.K, shop2.getAnalyticsName());
            condition = shop2.getCondition();
            if (condition == null) {
                osObjectBuilder.k1(aVar.L);
            } else {
                shopConditionV5 = (ShopConditionV5) map2.get(condition);
                if (shopConditionV5 != null) {
                    osObjectBuilder.l1(aVar.L, shopConditionV5);
                } else {
                    osObjectBuilder.l1(aVar.L, jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy.ln(m2, (jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy.a) m2.Y().h(ShopConditionV5.class), condition, true, map2, set2));
                }
            }
            osObjectBuilder.n1(aVar.M, shop2.getMapId());
            osObjectBuilder.h1(aVar.N, Integer.valueOf(shop2.getIconRes()));
            osObjectBuilder.h1(aVar.O, Integer.valueOf(shop2.getSelectedIconRes()));
            osObjectBuilder.n1(aVar.P, shop2.getTitle());
            osObjectBuilder.p1();
            return shop;
        }
        osObjectBuilder.k1(aVar.j);
        m2 = m;
        map2 = map;
        set2 = set;
        announcements = shop2.getAnnouncements();
        if (announcements != null) {
            w11 = new W();
            while (i11 < announcements.size()) {
                announcement = announcements.get(i11);
                announcement2 = (Announcement) map2.get(announcement);
                if (announcement2 != null) {
                    w11.add(announcement2);
                } else {
                    w11.add(jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.a) m2.Y().h(Announcement.class), announcement, true, map2, set2));
                }
            }
            osObjectBuilder.m1(aVar.k, w11);
        } else {
            osObjectBuilder.m1(aVar.k, new W());
        }
        osObjectBuilder.n1(aVar.l, shop2.getSponsor());
        osObjectBuilder.n1(aVar.m, shop2.getOverview());
        tags = shop2.getTags();
        if (tags != null) {
            w10 = new W();
            while (i10 < tags.size()) {
                tag = tags.get(i10);
                tag2 = (Tag) map2.get(tag);
                if (tag2 != null) {
                    w10.add(tag2);
                } else {
                    w10.add(jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.a) m2.Y().h(Tag.class), tag, true, map2, set2));
                }
            }
            osObjectBuilder.m1(aVar.n, w10);
        } else {
            osObjectBuilder.m1(aVar.n, new W());
        }
        accessibilities = shop2.getAccessibilities();
        if (accessibilities != null) {
            w9 = new W();
            while (i9 < accessibilities.size()) {
                accessibility = accessibilities.get(i9);
                accessibility2 = (Accessibility) map2.get(accessibility);
                if (accessibility2 != null) {
                    w9.add(accessibility2);
                } else {
                    w9.add(jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.a) m2.Y().h(Accessibility.class), accessibility, true, map2, set2));
                }
            }
            osObjectBuilder.m1(aVar.o, w9);
        } else {
            osObjectBuilder.m1(aVar.o, new W());
        }
        osObjectBuilder.n1(aVar.p, shop2.getLocationCode());
        osObjectBuilder.n1(aVar.q, shop2.getLatitude());
        osObjectBuilder.n1(aVar.r, shop2.getLongitude());
        osObjectBuilder.b1(aVar.s, Boolean.valueOf(shop2.getInsideMap()));
        images = shop2.getImages();
        if (images != null) {
            w8 = new W();
            while (i4 < images.size()) {
                realmString3 = images.get(i4);
                realmString4 = (RealmString) map2.get(realmString3);
                if (realmString4 != null) {
                    w8.add(realmString4);
                } else {
                    w8.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m2.Y().h(RealmString.class), realmString3, true, map2, set2));
                }
            }
            osObjectBuilder.m1(aVar.t, w8);
        } else {
            osObjectBuilder.m1(aVar.t, new W());
        }
        osObjectBuilder.n1(aVar.u, shop2.getThumbnail());
        osObjectBuilder.b1(aVar.v, Boolean.valueOf(shop2.getSouvenirMedal()));
        osObjectBuilder.n1(aVar.w, shop2.getNote());
        filters = shop2.getFilters();
        if (filters != null) {
            w3 = new W();
            while (i3 < filters.size()) {
                realmString = filters.get(i3);
                realmString2 = (RealmString) map2.get(realmString);
                if (realmString2 != null) {
                    w3.add(realmString2);
                } else {
                    w3.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m2.Y().h(RealmString.class), realmString, true, map2, set2));
                }
            }
            osObjectBuilder.m1(aVar.x, w3);
        } else {
            osObjectBuilder.m1(aVar.x, new W());
        }
        osObjectBuilder.n1(aVar.y, shop2.getFacilityCode());
        osObjectBuilder.b1(aVar.z, shop2.getPhotoMapFlg());
        osObjectBuilder.b1(aVar.A, Boolean.valueOf(shop2.getStandbyPass()));
        osObjectBuilder.b1(aVar.B, Boolean.valueOf(shop2.getPremierAccess()));
        osObjectBuilder.b1(aVar.C, Boolean.valueOf(shop2.getEntryRequest()));
        osObjectBuilder.b1(aVar.D, Boolean.valueOf(shop2.getDummyFacility()));
        osObjectBuilder.n1(aVar.E, shop2.getOnlineReservationTypeValue());
        osObjectBuilder.n1(aVar.F, shop2.getFacilityCodeForReservation());
        osObjectBuilder.b1(aVar.G, Boolean.valueOf(shop2.getReservation()));
        categories = shop2.getCategories();
        if (categories != null) {
            w2 = new W();
            while (i2 < categories.size()) {
                shopCategory = categories.get(i2);
                shopCategory2 = (ShopCategory) map2.get(shopCategory);
                if (shopCategory2 != null) {
                    w2.add(shopCategory2);
                } else {
                    w2.add(jp_tokyodisneyresort_portalapp_domain_data_ShopCategoryRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_ShopCategoryRealmProxy.a) m2.Y().h(ShopCategory.class), shopCategory, true, map2, set2));
                }
            }
            osObjectBuilder.m1(aVar.H, w2);
        } else {
            osObjectBuilder.m1(aVar.H, new W());
        }
        products = shop2.getProducts();
        if (products != null) {
            w = new W();
            while (i < products.size()) {
                shopProduct = products.get(i);
                shopProduct2 = (ShopProduct) map2.get(shopProduct);
                if (shopProduct2 != null) {
                    w.add(shopProduct2);
                } else {
                    w.add(jp_tokyodisneyresort_portalapp_domain_data_ShopProductRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_ShopProductRealmProxy.a) m2.Y().h(ShopProduct.class), shopProduct, true, map2, set2));
                }
            }
            osObjectBuilder.m1(aVar.I, w);
        } else {
            osObjectBuilder.m1(aVar.I, new W());
        }
        parkOutArea = shop2.getParkOutArea();
        if (parkOutArea == null) {
            osObjectBuilder.k1(aVar.J);
        } else {
            parkOutArea2 = (ParkOutArea) map2.get(parkOutArea);
            if (parkOutArea2 != null) {
                osObjectBuilder.l1(aVar.J, parkOutArea2);
            } else {
                osObjectBuilder.l1(aVar.J, jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.a) m2.Y().h(ParkOutArea.class), parkOutArea, true, map2, set2));
            }
        }
        osObjectBuilder.n1(aVar.K, shop2.getAnalyticsName());
        condition = shop2.getCondition();
        if (condition == null) {
            osObjectBuilder.k1(aVar.L);
        } else {
            shopConditionV5 = (ShopConditionV5) map2.get(condition);
            if (shopConditionV5 != null) {
                osObjectBuilder.l1(aVar.L, shopConditionV5);
            } else {
                osObjectBuilder.l1(aVar.L, jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy.ln(m2, (jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy.a) m2.Y().h(ShopConditionV5.class), condition, true, map2, set2));
            }
        }
        osObjectBuilder.n1(aVar.M, shop2.getMapId());
        osObjectBuilder.h1(aVar.N, Integer.valueOf(shop2.getIconRes()));
        osObjectBuilder.h1(aVar.O, Integer.valueOf(shop2.getSelectedIconRes()));
        osObjectBuilder.n1(aVar.P, shop2.getTitle());
        osObjectBuilder.p1();
        return shop;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0183  */
    /* JADX WARN: Code duplicated, block: B:19:0x0191  */
    /* JADX WARN: Code duplicated, block: B:21:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:22:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:26:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:29:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:31:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:32:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:36:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:39:0x020b  */
    /* JADX WARN: Code duplicated, block: B:41:0x021a  */
    /* JADX WARN: Code duplicated, block: B:42:0x021e  */
    /* JADX WARN: Code duplicated, block: B:46:0x023c  */
    /* JADX WARN: Code duplicated, block: B:49:0x024a  */
    /* JADX WARN: Code duplicated, block: B:51:0x0259  */
    /* JADX WARN: Code duplicated, block: B:52:0x025d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0277  */
    /* JADX WARN: Code duplicated, block: B:59:0x0285  */
    /* JADX WARN: Code duplicated, block: B:61:0x0294  */
    /* JADX WARN: Code duplicated, block: B:62:0x0298  */
    /* JADX WARN: Code duplicated, block: B:66:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:69:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:71:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:72:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:76:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:79:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:81:0x030b  */
    /* JADX WARN: Code duplicated, block: B:82:0x030f  */
    /* JADX WARN: Code duplicated, block: B:86:0x032c  */
    /* JADX WARN: Code duplicated, block: B:87:0x0330  */
    /* JADX WARN: Code duplicated, block: B:89:0x0338  */
    /* JADX WARN: Code duplicated, block: B:90:0x033c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0356  */
    /* JADX WARN: Code duplicated, block: B:95:0x035a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0362  */
    /* JADX WARN: Code duplicated, block: B:99:0x0366  */
    public static Shop rn(M m, a aVar, Shop shop, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Set<EnumC1610u> set2;
        Map map2;
        W<Announcement> announcements;
        int i;
        W<Tag> tags;
        W<Accessibility> accessibilities;
        W<RealmString> images;
        W<RealmString> filters;
        W<ShopCategory> categories;
        W<ShopProduct> products;
        ParkOutArea parkOutArea;
        ParkOutArea parkOutArea2;
        ShopConditionV5 condition;
        ShopConditionV5 shopConditionV5;
        W<ShopProduct> products2;
        ShopProduct shopProduct;
        ShopProduct shopProduct2;
        W<ShopCategory> categories2;
        int i2;
        ShopCategory shopCategory;
        ShopCategory shopCategory2;
        W<RealmString> filters2;
        int i3;
        RealmString realmString;
        RealmString realmString2;
        W<RealmString> images2;
        int i4;
        RealmString realmString3;
        RealmString realmString4;
        W<Accessibility> accessibilities2;
        int i9;
        Accessibility accessibility;
        Accessibility accessibility2;
        W<Tag> tags2;
        int i10;
        Tag tag;
        Tag tag2;
        W<Announcement> announcements2;
        int i11;
        Announcement announcement;
        Announcement announcement2;
        io.realm.internal.o oVar = map.get(shop);
        if (oVar != null) {
            return (Shop) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(Shop.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(shop.getId()));
        osObjectBuilder.n1(aVar.f, shop.getName());
        osObjectBuilder.n1(aVar.g, shop.getNameKana());
        osObjectBuilder.i1(aVar.h, Long.valueOf(shop.getWeight()));
        osObjectBuilder.n1(aVar.i, shop.getParkTypeValue());
        osObjectBuilder.n1(aVar.l, shop.getSponsor());
        osObjectBuilder.n1(aVar.m, shop.getOverview());
        osObjectBuilder.n1(aVar.p, shop.getLocationCode());
        osObjectBuilder.n1(aVar.q, shop.getLatitude());
        osObjectBuilder.n1(aVar.r, shop.getLongitude());
        osObjectBuilder.b1(aVar.s, Boolean.valueOf(shop.getInsideMap()));
        osObjectBuilder.n1(aVar.u, shop.getThumbnail());
        osObjectBuilder.b1(aVar.v, Boolean.valueOf(shop.getSouvenirMedal()));
        osObjectBuilder.n1(aVar.w, shop.getNote());
        osObjectBuilder.n1(aVar.y, shop.getFacilityCode());
        osObjectBuilder.b1(aVar.z, shop.getPhotoMapFlg());
        osObjectBuilder.b1(aVar.A, Boolean.valueOf(shop.getStandbyPass()));
        osObjectBuilder.b1(aVar.B, Boolean.valueOf(shop.getPremierAccess()));
        osObjectBuilder.b1(aVar.C, Boolean.valueOf(shop.getEntryRequest()));
        osObjectBuilder.b1(aVar.D, Boolean.valueOf(shop.getDummyFacility()));
        osObjectBuilder.n1(aVar.E, shop.getOnlineReservationTypeValue());
        osObjectBuilder.n1(aVar.F, shop.getFacilityCodeForReservation());
        osObjectBuilder.b1(aVar.G, Boolean.valueOf(shop.getReservation()));
        osObjectBuilder.n1(aVar.K, shop.getAnalyticsName());
        osObjectBuilder.n1(aVar.M, shop.getMapId());
        osObjectBuilder.h1(aVar.N, Integer.valueOf(shop.getIconRes()));
        osObjectBuilder.h1(aVar.O, Integer.valueOf(shop.getSelectedIconRes()));
        osObjectBuilder.n1(aVar.P, shop.getTitle());
        jp_tokyodisneyresort_portalapp_domain_data_ShopRealmProxy jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxyBn = Bn(m, osObjectBuilder.o1());
        map.put(shop, jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxyBn);
        Area area = shop.getArea();
        if (area != null) {
            Area area2 = (Area) map.get(area);
            if (area2 != null) {
                jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxyBn.P(area2);
            } else {
                m2 = m;
                z2 = z;
                Map map3 = map;
                set2 = set;
                jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxyBn.P(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.a) m.Y().h(Area.class), area, z2, map3, set2));
                map2 = map3;
            }
            announcements = shop.getAnnouncements();
            if (announcements != null) {
                announcements2 = jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxyBn.getAnnouncements();
                announcements2.clear();
                for (i11 = 0; i11 < announcements.size(); i11++) {
                    announcement = announcements.get(i11);
                    announcement2 = (Announcement) map2.get(announcement);
                    if (announcement2 != null) {
                        announcements2.add(announcement2);
                    } else {
                        announcements2.add(jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.a) m2.Y().h(Announcement.class), announcement, z2, map2, set2));
                    }
                }
            }
            tags = shop.getTags();
            if (tags != null) {
                tags2 = jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxyBn.getTags();
                tags2.clear();
                for (i10 = 0; i10 < tags.size(); i10++) {
                    tag = tags.get(i10);
                    tag2 = (Tag) map2.get(tag);
                    if (tag2 != null) {
                        tags2.add(tag2);
                    } else {
                        tags2.add(jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.a) m2.Y().h(Tag.class), tag, z2, map2, set2));
                    }
                }
            }
            accessibilities = shop.getAccessibilities();
            if (accessibilities != null) {
                accessibilities2 = jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxyBn.getAccessibilities();
                accessibilities2.clear();
                for (i9 = 0; i9 < accessibilities.size(); i9++) {
                    accessibility = accessibilities.get(i9);
                    accessibility2 = (Accessibility) map2.get(accessibility);
                    if (accessibility2 != null) {
                        accessibilities2.add(accessibility2);
                    } else {
                        accessibilities2.add(jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.a) m2.Y().h(Accessibility.class), accessibility, z2, map2, set2));
                    }
                }
            }
            images = shop.getImages();
            if (images != null) {
                images2 = jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxyBn.getImages();
                images2.clear();
                for (i4 = 0; i4 < images.size(); i4++) {
                    realmString3 = images.get(i4);
                    realmString4 = (RealmString) map2.get(realmString3);
                    if (realmString4 != null) {
                        images2.add(realmString4);
                    } else {
                        images2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m2.Y().h(RealmString.class), realmString3, z2, map2, set2));
                    }
                }
            }
            filters = shop.getFilters();
            if (filters != null) {
                filters2 = jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxyBn.getFilters();
                filters2.clear();
                for (i3 = 0; i3 < filters.size(); i3++) {
                    realmString = filters.get(i3);
                    realmString2 = (RealmString) map2.get(realmString);
                    if (realmString2 != null) {
                        filters2.add(realmString2);
                    } else {
                        filters2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m2.Y().h(RealmString.class), realmString, z2, map2, set2));
                    }
                }
            }
            categories = shop.getCategories();
            if (categories != null) {
                categories2 = jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxyBn.getCategories();
                categories2.clear();
                for (i2 = 0; i2 < categories.size(); i2++) {
                    shopCategory = categories.get(i2);
                    shopCategory2 = (ShopCategory) map2.get(shopCategory);
                    if (shopCategory2 != null) {
                        categories2.add(shopCategory2);
                    } else {
                        categories2.add(jp_tokyodisneyresort_portalapp_domain_data_ShopCategoryRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_ShopCategoryRealmProxy.a) m2.Y().h(ShopCategory.class), shopCategory, z2, map2, set2));
                    }
                }
            }
            products = shop.getProducts();
            if (products != null) {
                products2 = jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxyBn.getProducts();
                products2.clear();
                for (i = 0; i < products.size(); i++) {
                    shopProduct = products.get(i);
                    shopProduct2 = (ShopProduct) map2.get(shopProduct);
                    if (shopProduct2 != null) {
                        products2.add(shopProduct2);
                    } else {
                        products2.add(jp_tokyodisneyresort_portalapp_domain_data_ShopProductRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_ShopProductRealmProxy.a) m2.Y().h(ShopProduct.class), shopProduct, z2, map2, set2));
                    }
                }
            }
            parkOutArea = shop.getParkOutArea();
            if (parkOutArea == null) {
                jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxyBn.q3(null);
            } else {
                parkOutArea2 = (ParkOutArea) map2.get(parkOutArea);
                if (parkOutArea2 != null) {
                    jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxyBn.q3(parkOutArea2);
                } else {
                    jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxyBn.q3(jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.a) m2.Y().h(ParkOutArea.class), parkOutArea, z2, map2, set2));
                }
            }
            condition = shop.getCondition();
            if (condition == null) {
                jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxyBn.Tb(null);
                return jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxyBn;
            }
            shopConditionV5 = (ShopConditionV5) map2.get(condition);
            if (shopConditionV5 != null) {
                jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxyBn.Tb(shopConditionV5);
                return jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxyBn;
            }
            jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxyBn.Tb(jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy.ln(m2, (jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy.a) m2.Y().h(ShopConditionV5.class), condition, z2, map2, set2));
            return jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxyBn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxyBn.P(null);
        m2 = m;
        z2 = z;
        map2 = map;
        set2 = set;
        announcements = shop.getAnnouncements();
        if (announcements != null) {
            announcements2 = jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxyBn.getAnnouncements();
            announcements2.clear();
            while (i11 < announcements.size()) {
                announcement = announcements.get(i11);
                announcement2 = (Announcement) map2.get(announcement);
                if (announcement2 != null) {
                    announcements2.add(announcement2);
                } else {
                    announcements2.add(jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.a) m2.Y().h(Announcement.class), announcement, z2, map2, set2));
                }
            }
        }
        tags = shop.getTags();
        if (tags != null) {
            tags2 = jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxyBn.getTags();
            tags2.clear();
            while (i10 < tags.size()) {
                tag = tags.get(i10);
                tag2 = (Tag) map2.get(tag);
                if (tag2 != null) {
                    tags2.add(tag2);
                } else {
                    tags2.add(jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.a) m2.Y().h(Tag.class), tag, z2, map2, set2));
                }
            }
        }
        accessibilities = shop.getAccessibilities();
        if (accessibilities != null) {
            accessibilities2 = jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxyBn.getAccessibilities();
            accessibilities2.clear();
            while (i9 < accessibilities.size()) {
                accessibility = accessibilities.get(i9);
                accessibility2 = (Accessibility) map2.get(accessibility);
                if (accessibility2 != null) {
                    accessibilities2.add(accessibility2);
                } else {
                    accessibilities2.add(jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.a) m2.Y().h(Accessibility.class), accessibility, z2, map2, set2));
                }
            }
        }
        images = shop.getImages();
        if (images != null) {
            images2 = jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxyBn.getImages();
            images2.clear();
            while (i4 < images.size()) {
                realmString3 = images.get(i4);
                realmString4 = (RealmString) map2.get(realmString3);
                if (realmString4 != null) {
                    images2.add(realmString4);
                } else {
                    images2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m2.Y().h(RealmString.class), realmString3, z2, map2, set2));
                }
            }
        }
        filters = shop.getFilters();
        if (filters != null) {
            filters2 = jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxyBn.getFilters();
            filters2.clear();
            while (i3 < filters.size()) {
                realmString = filters.get(i3);
                realmString2 = (RealmString) map2.get(realmString);
                if (realmString2 != null) {
                    filters2.add(realmString2);
                } else {
                    filters2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m2.Y().h(RealmString.class), realmString, z2, map2, set2));
                }
            }
        }
        categories = shop.getCategories();
        if (categories != null) {
            categories2 = jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxyBn.getCategories();
            categories2.clear();
            while (i2 < categories.size()) {
                shopCategory = categories.get(i2);
                shopCategory2 = (ShopCategory) map2.get(shopCategory);
                if (shopCategory2 != null) {
                    categories2.add(shopCategory2);
                } else {
                    categories2.add(jp_tokyodisneyresort_portalapp_domain_data_ShopCategoryRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_ShopCategoryRealmProxy.a) m2.Y().h(ShopCategory.class), shopCategory, z2, map2, set2));
                }
            }
        }
        products = shop.getProducts();
        if (products != null) {
            products2 = jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxyBn.getProducts();
            products2.clear();
            while (i < products.size()) {
                shopProduct = products.get(i);
                shopProduct2 = (ShopProduct) map2.get(shopProduct);
                if (shopProduct2 != null) {
                    products2.add(shopProduct2);
                } else {
                    products2.add(jp_tokyodisneyresort_portalapp_domain_data_ShopProductRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_ShopProductRealmProxy.a) m2.Y().h(ShopProduct.class), shopProduct, z2, map2, set2));
                }
            }
        }
        parkOutArea = shop.getParkOutArea();
        if (parkOutArea == null) {
            jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxyBn.q3(null);
        } else {
            parkOutArea2 = (ParkOutArea) map2.get(parkOutArea);
            if (parkOutArea2 != null) {
                jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxyBn.q3(parkOutArea2);
            } else {
                jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxyBn.q3(jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.a) m2.Y().h(ParkOutArea.class), parkOutArea, z2, map2, set2));
            }
        }
        condition = shop.getCondition();
        if (condition == null) {
            jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxyBn.Tb(null);
            return jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxyBn;
        }
        shopConditionV5 = (ShopConditionV5) map2.get(condition);
        if (shopConditionV5 != null) {
            jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxyBn.Tb(shopConditionV5);
            return jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxyBn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxyBn.Tb(jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy.ln(m2, (jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy.a) m2.Y().h(ShopConditionV5.class), condition, z2, map2, set2));
        return jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxyBn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Shop sn(M m, a aVar, Shop shop, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((shop instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(shop)) {
            io.realm.internal.o oVar = (io.realm.internal.o) shop;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return shop;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(shop);
        if (oVar2 != null) {
            return (Shop) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_ShopRealmProxy jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxy = null;
        if (z) {
            Table tableN1 = m.n1(Shop.class);
            long jG = tableN1.g(aVar.e, shop.getId());
            if (jG == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jG), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_ShopRealmProxy();
                    map.put(shop, jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxy);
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
        return z2 ? Cn(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_shoprealmproxy, shop, map, set) : rn(m, aVar, shop, z, map, set);
    }

    public static a tn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Shop un(Shop shop, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        Shop shop2;
        if (i > i2 || shop == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(shop);
        if (aVar == null) {
            shop2 = new Shop();
            map.put(shop, new io.realm.internal.o.a<>(i, shop2));
        } else {
            if (i >= aVar.a) {
                return (Shop) aVar.b;
            }
            Shop shop3 = (Shop) aVar.b;
            aVar.a = i;
            shop2 = shop3;
        }
        shop2.d(shop.getId());
        shop2.b(shop.getName());
        shop2.R(shop.getNameKana());
        shop2.h(shop.getWeight());
        shop2.l(shop.getParkTypeValue());
        int i3 = i + 1;
        shop2.P(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.en(shop.getArea(), i3, i2, map));
        if (i == i2) {
            shop2.D0(null);
        } else {
            W<Announcement> announcements = shop.getAnnouncements();
            W<Announcement> w = new W<>();
            shop2.D0(w);
            int size = announcements.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.dn(announcements.get(i4), i3, i2, map));
            }
        }
        shop2.X(shop.getSponsor());
        shop2.J0(shop.getOverview());
        if (i == i2) {
            shop2.z0(null);
        } else {
            W<Tag> tags = shop.getTags();
            W<Tag> w2 = new W<>();
            shop2.z0(w2);
            int size2 = tags.size();
            for (int i9 = 0; i9 < size2; i9++) {
                w2.add(jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.cn(tags.get(i9), i3, i2, map));
            }
        }
        if (i == i2) {
            shop2.L0(null);
        } else {
            W<Accessibility> accessibilities = shop.getAccessibilities();
            W<Accessibility> w3 = new W<>();
            shop2.L0(w3);
            int size3 = accessibilities.size();
            for (int i10 = 0; i10 < size3; i10++) {
                w3.add(jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.dn(accessibilities.get(i10), i3, i2, map));
            }
        }
        shop2.M0(shop.getLocationCode());
        shop2.p(shop.getLatitude());
        shop2.o(shop.getLongitude());
        shop2.t(shop.getInsideMap());
        if (i == i2) {
            shop2.U(null);
        } else {
            W<RealmString> images = shop.getImages();
            W<RealmString> w8 = new W<>();
            shop2.U(w8);
            int size4 = images.size();
            for (int i11 = 0; i11 < size4; i11++) {
                w8.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(images.get(i11), i3, i2, map));
            }
        }
        shop2.S(shop.getThumbnail());
        shop2.r0(shop.getSouvenirMedal());
        shop2.e0(shop.getNote());
        if (i == i2) {
            shop2.m0(null);
        } else {
            W<RealmString> filters = shop.getFilters();
            W<RealmString> w9 = new W<>();
            shop2.m0(w9);
            int size5 = filters.size();
            for (int i12 = 0; i12 < size5; i12++) {
                w9.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(filters.get(i12), i3, i2, map));
            }
        }
        shop2.g(shop.getFacilityCode());
        shop2.T0(shop.getPhotoMapFlg());
        shop2.S0(shop.getStandbyPass());
        shop2.I0(shop.getPremierAccess());
        shop2.b0(shop.getEntryRequest());
        shop2.y0(shop.getDummyFacility());
        shop2.B2(shop.getOnlineReservationTypeValue());
        shop2.J2(shop.getFacilityCodeForReservation());
        shop2.N2(shop.getReservation());
        if (i == i2) {
            shop2.J1(null);
        } else {
            W<ShopCategory> categories = shop.getCategories();
            W<ShopCategory> w10 = new W<>();
            shop2.J1(w10);
            int size6 = categories.size();
            for (int i13 = 0; i13 < size6; i13++) {
                w10.add(jp_tokyodisneyresort_portalapp_domain_data_ShopCategoryRealmProxy.cn(categories.get(i13), i3, i2, map));
            }
        }
        if (i == i2) {
            shop2.c6(null);
        } else {
            W<ShopProduct> products = shop.getProducts();
            W<ShopProduct> w11 = new W<>();
            shop2.c6(w11);
            int size7 = products.size();
            for (int i14 = 0; i14 < size7; i14++) {
                w11.add(jp_tokyodisneyresort_portalapp_domain_data_ShopProductRealmProxy.cn(products.get(i14), i3, i2, map));
            }
        }
        shop2.q3(jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.dn(shop.getParkOutArea(), i3, i2, map));
        shop2.q(shop.getAnalyticsName());
        shop2.Tb(jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy.nn(shop.getCondition(), i3, i2, map));
        shop2.z(shop.getMapId());
        shop2.y(shop.getIconRes());
        shop2.x(shop.getSelectedIconRes());
        shop2.i(shop.getTitle());
        return shop2;
    }

    private static OsObjectSchemaInfo vn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "Shop", false, 38, 0);
        RealmFieldType realmFieldType = RealmFieldType.INTEGER;
        bVar.b("", "id", realmFieldType, true, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.STRING;
        bVar.b("", "name", realmFieldType2, false, false, true);
        bVar.b("", "nameKana", realmFieldType2, false, false, true);
        bVar.b("", "weight", realmFieldType, false, false, true);
        bVar.b("", "parkTypeValue", realmFieldType2, false, false, true);
        RealmFieldType realmFieldType3 = RealmFieldType.OBJECT;
        bVar.a("", "area", realmFieldType3, "Area");
        RealmFieldType realmFieldType4 = RealmFieldType.LIST;
        bVar.a("", "announcements", realmFieldType4, "Announcement");
        bVar.b("", "sponsor", realmFieldType2, false, false, false);
        bVar.b("", "overview", realmFieldType2, false, false, false);
        bVar.a("", "tags", realmFieldType4, "Tag");
        bVar.a("", "accessibilities", realmFieldType4, "Accessibility");
        bVar.b("", "locationCode", realmFieldType2, false, false, false);
        bVar.b("", "latitude", realmFieldType2, false, false, false);
        bVar.b("", "longitude", realmFieldType2, false, false, false);
        RealmFieldType realmFieldType5 = RealmFieldType.BOOLEAN;
        bVar.b("", "insideMap", realmFieldType5, false, false, true);
        bVar.a("", "images", realmFieldType4, "RealmString");
        bVar.b("", "thumbnail", realmFieldType2, false, false, false);
        bVar.b("", "souvenirMedal", realmFieldType5, false, false, true);
        bVar.b("", "note", realmFieldType2, false, false, false);
        bVar.a("", "filters", realmFieldType4, "RealmString");
        bVar.b("", "facilityCode", realmFieldType2, false, false, true);
        bVar.b("", "photoMapFlg", realmFieldType5, false, false, false);
        bVar.b("", "standbyPass", realmFieldType5, false, false, true);
        bVar.b("", "premierAccess", realmFieldType5, false, false, true);
        bVar.b("", "entryRequest", realmFieldType5, false, false, true);
        bVar.b("", "dummyFacility", realmFieldType5, false, false, true);
        bVar.b("", "onlineReservationTypeValue", realmFieldType2, false, false, false);
        bVar.b("", "facilityCodeForReservation", realmFieldType2, false, false, false);
        bVar.b("", "reservation", realmFieldType5, false, false, true);
        bVar.a("", "categories", realmFieldType4, "ShopCategory");
        bVar.a("", "products", realmFieldType4, "ShopProduct");
        bVar.a("", "parkOutArea", realmFieldType3, "ParkOutArea");
        bVar.b("", "analyticsName", realmFieldType2, false, false, true);
        bVar.a("", "condition", realmFieldType3, "ShopConditionV5");
        bVar.b("", "mapId", realmFieldType2, false, false, true);
        bVar.b("", "iconRes", realmFieldType, false, false, true);
        bVar.b("", "selectedIconRes", realmFieldType, false, false, true);
        bVar.b("", "title", realmFieldType2, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo wn() {
        return V;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long xn(M m, Shop shop, Map<Z, Long> map) {
        if ((shop instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(shop)) {
            io.realm.internal.o oVar = (io.realm.internal.o) shop;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(Shop.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Shop.class);
        long j = aVar.e;
        Long lValueOf = Long.valueOf(shop.getId());
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, shop.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(shop.getId()));
        } else {
            Table.Q(lValueOf);
        }
        map.put(shop, Long.valueOf(jNativeFindFirstInt));
        String name = shop.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        }
        String nameKana = shop.getNameKana();
        if (nameKana != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
        }
        Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, shop.getWeight(), false);
        String parkTypeValue = shop.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, parkTypeValue, false);
        }
        Area area = shop.getArea();
        if (area != null) {
            Long lValueOf2 = map.get(area);
            if (lValueOf2 == null) {
                lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.hn(m, area, map));
            }
            Table.nativeSetLink(nativePtr, aVar.j, jNativeFindFirstInt, lValueOf2.longValue(), false);
        }
        W<Announcement> announcements = shop.getAnnouncements();
        if (announcements != null) {
            OsList osList = new OsList(tableN1.v(jNativeFindFirstInt), aVar.k);
            for (Announcement announcement : announcements) {
                Long lValueOf3 = map.get(announcement);
                if (lValueOf3 == null) {
                    lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.gn(m, announcement, map));
                }
                osList.k(lValueOf3.longValue());
            }
        }
        String sponsor = shop.getSponsor();
        if (sponsor != null) {
            Table.nativeSetString(nativePtr, aVar.l, jNativeFindFirstInt, sponsor, false);
        }
        String overview = shop.getOverview();
        if (overview != null) {
            Table.nativeSetString(nativePtr, aVar.m, jNativeFindFirstInt, overview, false);
        }
        W<Tag> tags = shop.getTags();
        if (tags != null) {
            OsList osList2 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.n);
            for (Tag tag : tags) {
                Long lValueOf4 = map.get(tag);
                if (lValueOf4 == null) {
                    lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.fn(m, tag, map));
                }
                osList2.k(lValueOf4.longValue());
            }
        }
        W<Accessibility> accessibilities = shop.getAccessibilities();
        if (accessibilities != null) {
            OsList osList3 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.o);
            for (Accessibility accessibility : accessibilities) {
                Long lValueOf5 = map.get(accessibility);
                if (lValueOf5 == null) {
                    lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.gn(m, accessibility, map));
                }
                osList3.k(lValueOf5.longValue());
            }
        }
        String locationCode = shop.getLocationCode();
        if (locationCode != null) {
            Table.nativeSetString(nativePtr, aVar.p, jNativeFindFirstInt, locationCode, false);
        }
        String latitude = shop.getLatitude();
        if (latitude != null) {
            Table.nativeSetString(nativePtr, aVar.q, jNativeFindFirstInt, latitude, false);
        }
        String longitude = shop.getLongitude();
        if (longitude != null) {
            Table.nativeSetString(nativePtr, aVar.r, jNativeFindFirstInt, longitude, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.s, jNativeFindFirstInt, shop.getInsideMap(), false);
        W<RealmString> images = shop.getImages();
        if (images != null) {
            OsList osList4 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.t);
            for (RealmString realmString : images) {
                Long lValueOf6 = map.get(realmString);
                if (lValueOf6 == null) {
                    lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString, map));
                }
                osList4.k(lValueOf6.longValue());
            }
        }
        String thumbnail = shop.getThumbnail();
        if (thumbnail != null) {
            Table.nativeSetString(nativePtr, aVar.u, jNativeFindFirstInt, thumbnail, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.v, jNativeFindFirstInt, shop.getSouvenirMedal(), false);
        String note = shop.getNote();
        if (note != null) {
            Table.nativeSetString(nativePtr, aVar.w, jNativeFindFirstInt, note, false);
        }
        W<RealmString> filters = shop.getFilters();
        if (filters != null) {
            OsList osList5 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.x);
            for (RealmString realmString2 : filters) {
                Long lValueOf7 = map.get(realmString2);
                if (lValueOf7 == null) {
                    lValueOf7 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString2, map));
                }
                osList5.k(lValueOf7.longValue());
            }
        }
        String facilityCode = shop.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.y, jNativeFindFirstInt, facilityCode, false);
        }
        Boolean photoMapFlg = shop.getPhotoMapFlg();
        if (photoMapFlg != null) {
            Table.nativeSetBoolean(nativePtr, aVar.z, jNativeFindFirstInt, photoMapFlg.booleanValue(), false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.A, jNativeFindFirstInt, shop.getStandbyPass(), false);
        Table.nativeSetBoolean(nativePtr, aVar.B, jNativeFindFirstInt, shop.getPremierAccess(), false);
        Table.nativeSetBoolean(nativePtr, aVar.C, jNativeFindFirstInt, shop.getEntryRequest(), false);
        Table.nativeSetBoolean(nativePtr, aVar.D, jNativeFindFirstInt, shop.getDummyFacility(), false);
        String onlineReservationTypeValue = shop.getOnlineReservationTypeValue();
        if (onlineReservationTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.E, jNativeFindFirstInt, onlineReservationTypeValue, false);
        }
        String facilityCodeForReservation = shop.getFacilityCodeForReservation();
        if (facilityCodeForReservation != null) {
            Table.nativeSetString(nativePtr, aVar.F, jNativeFindFirstInt, facilityCodeForReservation, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.G, jNativeFindFirstInt, shop.getReservation(), false);
        W<ShopCategory> categories = shop.getCategories();
        if (categories != null) {
            OsList osList6 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.H);
            for (ShopCategory shopCategory : categories) {
                Long lValueOf8 = map.get(shopCategory);
                if (lValueOf8 == null) {
                    lValueOf8 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShopCategoryRealmProxy.fn(m, shopCategory, map));
                }
                osList6.k(lValueOf8.longValue());
            }
        }
        W<ShopProduct> products = shop.getProducts();
        if (products != null) {
            OsList osList7 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.I);
            for (ShopProduct shopProduct : products) {
                Long lValueOf9 = map.get(shopProduct);
                if (lValueOf9 == null) {
                    lValueOf9 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShopProductRealmProxy.fn(m, shopProduct, map));
                }
                osList7.k(lValueOf9.longValue());
            }
        }
        ParkOutArea parkOutArea = shop.getParkOutArea();
        if (parkOutArea != null) {
            Long lValueOf10 = map.get(parkOutArea);
            if (lValueOf10 == null) {
                lValueOf10 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.gn(m, parkOutArea, map));
            }
            Table.nativeSetLink(nativePtr, aVar.J, jNativeFindFirstInt, lValueOf10.longValue(), false);
        }
        String analyticsName = shop.getAnalyticsName();
        if (analyticsName != null) {
            Table.nativeSetString(nativePtr, aVar.K, jNativeFindFirstInt, analyticsName, false);
        }
        ShopConditionV5 condition = shop.getCondition();
        if (condition != null) {
            Long lValueOf11 = map.get(condition);
            if (lValueOf11 == null) {
                lValueOf11 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy.qn(m, condition, map));
            }
            Table.nativeSetLink(nativePtr, aVar.L, jNativeFindFirstInt, lValueOf11.longValue(), false);
        }
        String mapId = shop.getMapId();
        if (mapId != null) {
            Table.nativeSetString(nativePtr, aVar.M, jNativeFindFirstInt, mapId, false);
        }
        Table.nativeSetLong(nativePtr, aVar.N, jNativeFindFirstInt, shop.getIconRes(), false);
        Table.nativeSetLong(nativePtr, aVar.O, jNativeFindFirstInt, shop.getSelectedIconRes(), false);
        String title = shop.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.P, jNativeFindFirstInt, title, false);
        }
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void yn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(Shop.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Shop.class);
        long j = aVar.e;
        while (it.hasNext()) {
            Shop shop = (Shop) it.next();
            if (!map.containsKey(shop)) {
                if ((shop instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(shop)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) shop;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(shop, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                Long lValueOf = Long.valueOf(shop.getId());
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, shop.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(shop.getId()));
                } else {
                    Table.Q(lValueOf);
                }
                map.put(shop, Long.valueOf(jNativeFindFirstInt));
                String name = shop.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                }
                String nameKana = shop.getNameKana();
                if (nameKana != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
                }
                Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, shop.getWeight(), false);
                String parkTypeValue = shop.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, parkTypeValue, false);
                }
                Area area = shop.getArea();
                if (area != null) {
                    Long lValueOf2 = map.get(area);
                    if (lValueOf2 == null) {
                        lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.hn(m, area, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.j, jNativeFindFirstInt, lValueOf2.longValue(), false);
                }
                W<Announcement> announcements = shop.getAnnouncements();
                if (announcements != null) {
                    OsList osList = new OsList(tableN1.v(jNativeFindFirstInt), aVar.k);
                    for (Announcement announcement : announcements) {
                        Long lValueOf3 = map.get(announcement);
                        if (lValueOf3 == null) {
                            lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.gn(m, announcement, map));
                        }
                        osList.k(lValueOf3.longValue());
                    }
                }
                String sponsor = shop.getSponsor();
                if (sponsor != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jNativeFindFirstInt, sponsor, false);
                }
                String overview = shop.getOverview();
                if (overview != null) {
                    Table.nativeSetString(nativePtr, aVar.m, jNativeFindFirstInt, overview, false);
                }
                W<Tag> tags = shop.getTags();
                if (tags != null) {
                    OsList osList2 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.n);
                    for (Tag tag : tags) {
                        Long lValueOf4 = map.get(tag);
                        if (lValueOf4 == null) {
                            lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.fn(m, tag, map));
                        }
                        osList2.k(lValueOf4.longValue());
                    }
                }
                W<Accessibility> accessibilities = shop.getAccessibilities();
                if (accessibilities != null) {
                    OsList osList3 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.o);
                    for (Accessibility accessibility : accessibilities) {
                        Long lValueOf5 = map.get(accessibility);
                        if (lValueOf5 == null) {
                            lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.gn(m, accessibility, map));
                        }
                        osList3.k(lValueOf5.longValue());
                    }
                }
                String locationCode = shop.getLocationCode();
                if (locationCode != null) {
                    Table.nativeSetString(nativePtr, aVar.p, jNativeFindFirstInt, locationCode, false);
                }
                String latitude = shop.getLatitude();
                if (latitude != null) {
                    Table.nativeSetString(nativePtr, aVar.q, jNativeFindFirstInt, latitude, false);
                }
                String longitude = shop.getLongitude();
                if (longitude != null) {
                    Table.nativeSetString(nativePtr, aVar.r, jNativeFindFirstInt, longitude, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.s, jNativeFindFirstInt, shop.getInsideMap(), false);
                W<RealmString> images = shop.getImages();
                if (images != null) {
                    OsList osList4 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.t);
                    for (RealmString realmString : images) {
                        Long lValueOf6 = map.get(realmString);
                        if (lValueOf6 == null) {
                            lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString, map));
                        }
                        osList4.k(lValueOf6.longValue());
                    }
                }
                String thumbnail = shop.getThumbnail();
                if (thumbnail != null) {
                    Table.nativeSetString(nativePtr, aVar.u, jNativeFindFirstInt, thumbnail, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.v, jNativeFindFirstInt, shop.getSouvenirMedal(), false);
                String note = shop.getNote();
                if (note != null) {
                    Table.nativeSetString(nativePtr, aVar.w, jNativeFindFirstInt, note, false);
                }
                W<RealmString> filters = shop.getFilters();
                if (filters != null) {
                    OsList osList5 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.x);
                    for (RealmString realmString2 : filters) {
                        Long lValueOf7 = map.get(realmString2);
                        if (lValueOf7 == null) {
                            lValueOf7 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString2, map));
                        }
                        osList5.k(lValueOf7.longValue());
                    }
                }
                String facilityCode = shop.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.y, jNativeFindFirstInt, facilityCode, false);
                }
                Boolean photoMapFlg = shop.getPhotoMapFlg();
                if (photoMapFlg != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.z, jNativeFindFirstInt, photoMapFlg.booleanValue(), false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.A, jNativeFindFirstInt, shop.getStandbyPass(), false);
                Table.nativeSetBoolean(nativePtr, aVar.B, jNativeFindFirstInt, shop.getPremierAccess(), false);
                Table.nativeSetBoolean(nativePtr, aVar.C, jNativeFindFirstInt, shop.getEntryRequest(), false);
                Table.nativeSetBoolean(nativePtr, aVar.D, jNativeFindFirstInt, shop.getDummyFacility(), false);
                String onlineReservationTypeValue = shop.getOnlineReservationTypeValue();
                if (onlineReservationTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.E, jNativeFindFirstInt, onlineReservationTypeValue, false);
                }
                String facilityCodeForReservation = shop.getFacilityCodeForReservation();
                if (facilityCodeForReservation != null) {
                    Table.nativeSetString(nativePtr, aVar.F, jNativeFindFirstInt, facilityCodeForReservation, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.G, jNativeFindFirstInt, shop.getReservation(), false);
                W<ShopCategory> categories = shop.getCategories();
                if (categories != null) {
                    OsList osList6 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.H);
                    for (ShopCategory shopCategory : categories) {
                        Long lValueOf8 = map.get(shopCategory);
                        if (lValueOf8 == null) {
                            lValueOf8 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShopCategoryRealmProxy.fn(m, shopCategory, map));
                        }
                        osList6.k(lValueOf8.longValue());
                    }
                }
                W<ShopProduct> products = shop.getProducts();
                if (products != null) {
                    OsList osList7 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.I);
                    for (ShopProduct shopProduct : products) {
                        Long lValueOf9 = map.get(shopProduct);
                        if (lValueOf9 == null) {
                            lValueOf9 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShopProductRealmProxy.fn(m, shopProduct, map));
                        }
                        osList7.k(lValueOf9.longValue());
                    }
                }
                ParkOutArea parkOutArea = shop.getParkOutArea();
                if (parkOutArea != null) {
                    Long lValueOf10 = map.get(parkOutArea);
                    if (lValueOf10 == null) {
                        lValueOf10 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.gn(m, parkOutArea, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.J, jNativeFindFirstInt, lValueOf10.longValue(), false);
                }
                String analyticsName = shop.getAnalyticsName();
                if (analyticsName != null) {
                    Table.nativeSetString(nativePtr, aVar.K, jNativeFindFirstInt, analyticsName, false);
                }
                ShopConditionV5 condition = shop.getCondition();
                if (condition != null) {
                    Long lValueOf11 = map.get(condition);
                    if (lValueOf11 == null) {
                        lValueOf11 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy.qn(m, condition, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.L, jNativeFindFirstInt, lValueOf11.longValue(), false);
                }
                String mapId = shop.getMapId();
                if (mapId != null) {
                    Table.nativeSetString(nativePtr, aVar.M, jNativeFindFirstInt, mapId, false);
                }
                Table.nativeSetLong(nativePtr, aVar.N, jNativeFindFirstInt, shop.getIconRes(), false);
                Table.nativeSetLong(nativePtr, aVar.O, jNativeFindFirstInt, shop.getSelectedIconRes(), false);
                String title = shop.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.P, jNativeFindFirstInt, title, false);
                }
                j = j2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long zn(M m, Shop shop, Map<Z, Long> map) {
        long j;
        long j2;
        long j3;
        long j4;
        long j9;
        long j10;
        long j11;
        long j12;
        long j13;
        long j14;
        if ((shop instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(shop)) {
            io.realm.internal.o oVar = (io.realm.internal.o) shop;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(Shop.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Shop.class);
        long j15 = aVar.e;
        shop.getId();
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j15, shop.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j15, Long.valueOf(shop.getId()));
        }
        map.put(shop, Long.valueOf(jNativeFindFirstInt));
        String name = shop.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
        }
        String nameKana = shop.getNameKana();
        if (nameKana != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
        }
        Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, shop.getWeight(), false);
        String parkTypeValue = shop.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, parkTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
        }
        Area area = shop.getArea();
        if (area != null) {
            Long lValueOf = map.get(area);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.jn(m, area, map));
            }
            Table.nativeSetLink(nativePtr, aVar.j, jNativeFindFirstInt, lValueOf.longValue(), false);
        } else {
            Table.nativeNullifyLink(nativePtr, aVar.j, jNativeFindFirstInt);
        }
        OsList osList = new OsList(tableN1.v(jNativeFindFirstInt), aVar.k);
        W<Announcement> announcements = shop.getAnnouncements();
        if (announcements == null || announcements.size() != osList.Y()) {
            j = nativePtr;
            osList.K();
            if (announcements != null) {
                for (Announcement announcement : announcements) {
                    Long lValueOf2 = map.get(announcement);
                    if (lValueOf2 == null) {
                        lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.in(m, announcement, map));
                    }
                    osList.k(lValueOf2.longValue());
                }
            }
        } else {
            int size = announcements.size();
            int i = 0;
            while (i < size) {
                Announcement announcement2 = announcements.get(i);
                Long lValueOf3 = map.get(announcement2);
                if (lValueOf3 == null) {
                    lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.in(m, announcement2, map));
                }
                osList.V(i, lValueOf3.longValue());
                i++;
                nativePtr = nativePtr;
            }
            j = nativePtr;
        }
        String sponsor = shop.getSponsor();
        if (sponsor != null) {
            j2 = j;
            Table.nativeSetString(j2, aVar.l, jNativeFindFirstInt, sponsor, false);
        } else {
            j2 = j;
            Table.nativeSetNull(j2, aVar.l, jNativeFindFirstInt, false);
        }
        String overview = shop.getOverview();
        if (overview != null) {
            Table.nativeSetString(j2, aVar.m, jNativeFindFirstInt, overview, false);
        } else {
            Table.nativeSetNull(j2, aVar.m, jNativeFindFirstInt, false);
        }
        OsList osList2 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.n);
        W<Tag> tags = shop.getTags();
        if (tags == null || tags.size() != osList2.Y()) {
            j3 = j2;
            osList2.K();
            if (tags != null) {
                for (Tag tag : tags) {
                    Long lValueOf4 = map.get(tag);
                    if (lValueOf4 == null) {
                        lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.hn(m, tag, map));
                    }
                    osList2.k(lValueOf4.longValue());
                }
            }
        } else {
            int size2 = tags.size();
            int i2 = 0;
            while (i2 < size2) {
                Tag tag2 = tags.get(i2);
                Long lValueOf5 = map.get(tag2);
                if (lValueOf5 == null) {
                    lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.hn(m, tag2, map));
                }
                osList2.V(i2, lValueOf5.longValue());
                i2++;
                j2 = j2;
            }
            j3 = j2;
        }
        OsList osList3 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.o);
        W<Accessibility> accessibilities = shop.getAccessibilities();
        if (accessibilities == null || accessibilities.size() != osList3.Y()) {
            osList3.K();
            if (accessibilities != null) {
                for (Accessibility accessibility : accessibilities) {
                    Long lValueOf6 = map.get(accessibility);
                    if (lValueOf6 == null) {
                        lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.in(m, accessibility, map));
                    }
                    osList3.k(lValueOf6.longValue());
                }
            }
        } else {
            int size3 = accessibilities.size();
            for (int i3 = 0; i3 < size3; i3++) {
                Accessibility accessibility2 = accessibilities.get(i3);
                Long lValueOf7 = map.get(accessibility2);
                if (lValueOf7 == null) {
                    lValueOf7 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.in(m, accessibility2, map));
                }
                osList3.V(i3, lValueOf7.longValue());
            }
        }
        String locationCode = shop.getLocationCode();
        if (locationCode != null) {
            j4 = j3;
            Table.nativeSetString(j4, aVar.p, jNativeFindFirstInt, locationCode, false);
        } else {
            j4 = j3;
            Table.nativeSetNull(j4, aVar.p, jNativeFindFirstInt, false);
        }
        String latitude = shop.getLatitude();
        if (latitude != null) {
            Table.nativeSetString(j4, aVar.q, jNativeFindFirstInt, latitude, false);
        } else {
            Table.nativeSetNull(j4, aVar.q, jNativeFindFirstInt, false);
        }
        String longitude = shop.getLongitude();
        if (longitude != null) {
            Table.nativeSetString(j4, aVar.r, jNativeFindFirstInt, longitude, false);
        } else {
            Table.nativeSetNull(j4, aVar.r, jNativeFindFirstInt, false);
        }
        Table.nativeSetBoolean(j4, aVar.s, jNativeFindFirstInt, shop.getInsideMap(), false);
        OsList osList4 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.t);
        W<RealmString> images = shop.getImages();
        if (images == null || images.size() != osList4.Y()) {
            j9 = j4;
            osList4.K();
            if (images != null) {
                for (RealmString realmString : images) {
                    Long lValueOf8 = map.get(realmString);
                    if (lValueOf8 == null) {
                        lValueOf8 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString, map));
                    }
                    osList4.k(lValueOf8.longValue());
                }
            }
        } else {
            int size4 = images.size();
            int i4 = 0;
            while (i4 < size4) {
                RealmString realmString2 = images.get(i4);
                Long lValueOf9 = map.get(realmString2);
                if (lValueOf9 == null) {
                    lValueOf9 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString2, map));
                }
                osList4.V(i4, lValueOf9.longValue());
                i4++;
                j4 = j4;
            }
            j9 = j4;
        }
        String thumbnail = shop.getThumbnail();
        if (thumbnail != null) {
            j10 = j9;
            Table.nativeSetString(j10, aVar.u, jNativeFindFirstInt, thumbnail, false);
        } else {
            j10 = j9;
            Table.nativeSetNull(j10, aVar.u, jNativeFindFirstInt, false);
        }
        Table.nativeSetBoolean(j10, aVar.v, jNativeFindFirstInt, shop.getSouvenirMedal(), false);
        String note = shop.getNote();
        if (note != null) {
            Table.nativeSetString(j10, aVar.w, jNativeFindFirstInt, note, false);
        } else {
            Table.nativeSetNull(j10, aVar.w, jNativeFindFirstInt, false);
        }
        OsList osList5 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.x);
        W<RealmString> filters = shop.getFilters();
        if (filters == null || filters.size() != osList5.Y()) {
            j11 = j10;
            osList5.K();
            if (filters != null) {
                for (RealmString realmString3 : filters) {
                    Long lValueOf10 = map.get(realmString3);
                    if (lValueOf10 == null) {
                        lValueOf10 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString3, map));
                    }
                    osList5.k(lValueOf10.longValue());
                }
            }
        } else {
            int size5 = filters.size();
            int i9 = 0;
            while (i9 < size5) {
                RealmString realmString4 = filters.get(i9);
                Long lValueOf11 = map.get(realmString4);
                if (lValueOf11 == null) {
                    lValueOf11 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString4, map));
                }
                osList5.V(i9, lValueOf11.longValue());
                i9++;
                j10 = j10;
            }
            j11 = j10;
        }
        String facilityCode = shop.getFacilityCode();
        if (facilityCode != null) {
            j12 = j11;
            Table.nativeSetString(j12, aVar.y, jNativeFindFirstInt, facilityCode, false);
        } else {
            j12 = j11;
            Table.nativeSetNull(j12, aVar.y, jNativeFindFirstInt, false);
        }
        Boolean photoMapFlg = shop.getPhotoMapFlg();
        if (photoMapFlg != null) {
            Table.nativeSetBoolean(j12, aVar.z, jNativeFindFirstInt, photoMapFlg.booleanValue(), false);
        } else {
            Table.nativeSetNull(j12, aVar.z, jNativeFindFirstInt, false);
        }
        Table.nativeSetBoolean(j12, aVar.A, jNativeFindFirstInt, shop.getStandbyPass(), false);
        Table.nativeSetBoolean(j12, aVar.B, jNativeFindFirstInt, shop.getPremierAccess(), false);
        Table.nativeSetBoolean(j12, aVar.C, jNativeFindFirstInt, shop.getEntryRequest(), false);
        Table.nativeSetBoolean(j12, aVar.D, jNativeFindFirstInt, shop.getDummyFacility(), false);
        String onlineReservationTypeValue = shop.getOnlineReservationTypeValue();
        if (onlineReservationTypeValue != null) {
            Table.nativeSetString(j12, aVar.E, jNativeFindFirstInt, onlineReservationTypeValue, false);
        } else {
            Table.nativeSetNull(j12, aVar.E, jNativeFindFirstInt, false);
        }
        String facilityCodeForReservation = shop.getFacilityCodeForReservation();
        if (facilityCodeForReservation != null) {
            Table.nativeSetString(j12, aVar.F, jNativeFindFirstInt, facilityCodeForReservation, false);
        } else {
            Table.nativeSetNull(j12, aVar.F, jNativeFindFirstInt, false);
        }
        Table.nativeSetBoolean(j12, aVar.G, jNativeFindFirstInt, shop.getReservation(), false);
        OsList osList6 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.H);
        W<ShopCategory> categories = shop.getCategories();
        if (categories == null || categories.size() != osList6.Y()) {
            j13 = j12;
            osList6.K();
            if (categories != null) {
                for (ShopCategory shopCategory : categories) {
                    Long lValueOf12 = map.get(shopCategory);
                    if (lValueOf12 == null) {
                        lValueOf12 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShopCategoryRealmProxy.hn(m, shopCategory, map));
                    }
                    osList6.k(lValueOf12.longValue());
                }
            }
        } else {
            int size6 = categories.size();
            int i10 = 0;
            while (i10 < size6) {
                ShopCategory shopCategory2 = categories.get(i10);
                Long lValueOf13 = map.get(shopCategory2);
                if (lValueOf13 == null) {
                    lValueOf13 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShopCategoryRealmProxy.hn(m, shopCategory2, map));
                }
                osList6.V(i10, lValueOf13.longValue());
                i10++;
                j12 = j12;
            }
            j13 = j12;
        }
        OsList osList7 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.I);
        W<ShopProduct> products = shop.getProducts();
        if (products == null || products.size() != osList7.Y()) {
            osList7.K();
            if (products != null) {
                for (ShopProduct shopProduct : products) {
                    Long lValueOf14 = map.get(shopProduct);
                    if (lValueOf14 == null) {
                        lValueOf14 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShopProductRealmProxy.hn(m, shopProduct, map));
                    }
                    osList7.k(lValueOf14.longValue());
                }
            }
        } else {
            int size7 = products.size();
            for (int i11 = 0; i11 < size7; i11++) {
                ShopProduct shopProduct2 = products.get(i11);
                Long lValueOf15 = map.get(shopProduct2);
                if (lValueOf15 == null) {
                    lValueOf15 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShopProductRealmProxy.hn(m, shopProduct2, map));
                }
                osList7.V(i11, lValueOf15.longValue());
            }
        }
        ParkOutArea parkOutArea = shop.getParkOutArea();
        if (parkOutArea != null) {
            Long lValueOf16 = map.get(parkOutArea);
            if (lValueOf16 == null) {
                lValueOf16 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.in(m, parkOutArea, map));
            }
            long j16 = aVar.J;
            long jLongValue = lValueOf16.longValue();
            j14 = j13;
            Table.nativeSetLink(j14, j16, jNativeFindFirstInt, jLongValue, false);
        } else {
            j14 = j13;
            Table.nativeNullifyLink(j14, aVar.J, jNativeFindFirstInt);
        }
        String analyticsName = shop.getAnalyticsName();
        if (analyticsName != null) {
            Table.nativeSetString(j14, aVar.K, jNativeFindFirstInt, analyticsName, false);
        } else {
            Table.nativeSetNull(j14, aVar.K, jNativeFindFirstInt, false);
        }
        ShopConditionV5 condition = shop.getCondition();
        if (condition != null) {
            Long lValueOf17 = map.get(condition);
            if (lValueOf17 == null) {
                lValueOf17 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxy.sn(m, condition, map));
            }
            Table.nativeSetLink(j14, aVar.L, jNativeFindFirstInt, lValueOf17.longValue(), false);
        } else {
            Table.nativeNullifyLink(j14, aVar.L, jNativeFindFirstInt);
        }
        String mapId = shop.getMapId();
        if (mapId != null) {
            Table.nativeSetString(j14, aVar.M, jNativeFindFirstInt, mapId, false);
        } else {
            Table.nativeSetNull(j14, aVar.M, jNativeFindFirstInt, false);
        }
        Table.nativeSetLong(j14, aVar.N, jNativeFindFirstInt, shop.getIconRes(), false);
        Table.nativeSetLong(j14, aVar.O, jNativeFindFirstInt, shop.getSelectedIconRes(), false);
        String title = shop.getTitle();
        if (title != null) {
            Table.nativeSetString(j14, aVar.P, jNativeFindFirstInt, title, false);
            return jNativeFindFirstInt;
        }
        Table.nativeSetNull(j14, aVar.P, jNativeFindFirstInt, false);
        return jNativeFindFirstInt;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    public void B2(String str) {
        if (!this.N.g()) {
            this.N.e().i();
            if (str == null) {
                this.N.f().n(this.M.E);
                return;
            } else {
                this.N.f().a(this.M.E, str);
                return;
            }
        }
        if (this.N.c()) {
            io.realm.internal.q qVarF = this.N.f();
            if (str == null) {
                qVarF.b().N(this.M.E, qVarF.T(), true);
            } else {
                qVarF.b().O(this.M.E, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    /* JADX INFO: renamed from: C */
    public String getMapId() {
        this.N.e().i();
        return this.N.f().O(this.M.M);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    /* JADX INFO: renamed from: C0 */
    public W<Tag> getTags() {
        this.N.e().i();
        W<Tag> w = this.P;
        if (w != null) {
            return w;
        }
        W<Tag> w2 = new W<>(Tag.class, this.N.f().G(this.M.n), this.N.e());
        this.P = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    /* JADX INFO: renamed from: D */
    public int getSelectedIconRes() {
        this.N.e().i();
        return (int) this.N.f().E(this.M.O);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    public void D0(W<Announcement> w) {
        int i = 0;
        if (this.N.g()) {
            if (!this.N.c() || this.N.d().contains("announcements")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.N.e();
                W<Announcement> w2 = new W<>();
                for (Announcement announcement : w) {
                    if (announcement == null || AbstractC1490c0.Wm(announcement)) {
                        w2.add(announcement);
                    } else {
                        w2.add((Announcement) m.b1(announcement, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.N.e().i();
        OsList osListG = this.N.f().G(this.M.k);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (Announcement) w.get(i);
                this.N.b(z);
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
            Z z2 = (Announcement) w.get(i);
            this.N.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    /* JADX INFO: renamed from: G1 */
    public ShopConditionV5 getCondition() {
        this.N.e().i();
        if (this.N.f().N(this.M.L)) {
            return null;
        }
        return (ShopConditionV5) this.N.e().Q(ShopConditionV5.class, this.N.f().q(this.M.L), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    /* JADX INFO: renamed from: H0 */
    public String getOverview() {
        this.N.e().i();
        return this.N.f().O(this.M.m);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    public void I0(boolean z) {
        if (!this.N.g()) {
            this.N.e().i();
            this.N.f().x(this.M.B, z);
        } else if (this.N.c()) {
            io.realm.internal.q qVarF = this.N.f();
            qVarF.b().I(this.M.B, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    public void J0(String str) {
        if (!this.N.g()) {
            this.N.e().i();
            if (str == null) {
                this.N.f().n(this.M.m);
                return;
            } else {
                this.N.f().a(this.M.m, str);
                return;
            }
        }
        if (this.N.c()) {
            io.realm.internal.q qVarF = this.N.f();
            if (str == null) {
                qVarF.b().N(this.M.m, qVarF.T(), true);
            } else {
                qVarF.b().O(this.M.m, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    public void J1(W<ShopCategory> w) {
        int i = 0;
        if (this.N.g()) {
            if (!this.N.c() || this.N.d().contains("categories")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.N.e();
                W<ShopCategory> w2 = new W<>();
                for (ShopCategory shopCategory : w) {
                    if (shopCategory == null || AbstractC1490c0.Wm(shopCategory)) {
                        w2.add(shopCategory);
                    } else {
                        w2.add((ShopCategory) m.b1(shopCategory, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.N.e().i();
        OsList osListG = this.N.f().G(this.M.H);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (ShopCategory) w.get(i);
                this.N.b(z);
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
            Z z2 = (ShopCategory) w.get(i);
            this.N.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    public void J2(String str) {
        if (!this.N.g()) {
            this.N.e().i();
            if (str == null) {
                this.N.f().n(this.M.F);
                return;
            } else {
                this.N.f().a(this.M.F, str);
                return;
            }
        }
        if (this.N.c()) {
            io.realm.internal.q qVarF = this.N.f();
            if (str == null) {
                qVarF.b().N(this.M.F, qVarF.T(), true);
            } else {
                qVarF.b().O(this.M.F, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.N != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.M = (a) dVar.c();
        J<Shop> j = new J<>(this);
        this.N = j;
        j.m(dVar.e());
        this.N.n(dVar.f());
        this.N.j(dVar.b());
        this.N.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    public void L0(W<Accessibility> w) {
        int i = 0;
        if (this.N.g()) {
            if (!this.N.c() || this.N.d().contains("accessibilities")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.N.e();
                W<Accessibility> w2 = new W<>();
                for (Accessibility accessibility : w) {
                    if (accessibility == null || AbstractC1490c0.Wm(accessibility)) {
                        w2.add(accessibility);
                    } else {
                        w2.add((Accessibility) m.b1(accessibility, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.N.e().i();
        OsList osListG = this.N.f().G(this.M.o);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (Accessibility) w.get(i);
                this.N.b(z);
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
            Z z2 = (Accessibility) w.get(i);
            this.N.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    /* JADX INFO: renamed from: M */
    public Area getArea() {
        this.N.e().i();
        if (this.N.f().N(this.M.j)) {
            return null;
        }
        return (Area) this.N.e().Q(Area.class, this.N.f().q(this.M.j), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    public void M0(String str) {
        if (!this.N.g()) {
            this.N.e().i();
            if (str == null) {
                this.N.f().n(this.M.p);
                return;
            } else {
                this.N.f().a(this.M.p, str);
                return;
            }
        }
        if (this.N.c()) {
            io.realm.internal.q qVarF = this.N.f();
            if (str == null) {
                qVarF.b().N(this.M.p, qVarF.T(), true);
            } else {
                qVarF.b().O(this.M.p, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    /* JADX INFO: renamed from: N0 */
    public W<Accessibility> getAccessibilities() {
        this.N.e().i();
        W<Accessibility> w = this.Q;
        if (w != null) {
            return w;
        }
        W<Accessibility> w2 = new W<>(Accessibility.class, this.N.f().G(this.M.o), this.N.e());
        this.Q = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    public void N2(boolean z) {
        if (!this.N.g()) {
            this.N.e().i();
            this.N.f().x(this.M.G, z);
        } else if (this.N.c()) {
            io.realm.internal.q qVarF = this.N.f();
            qVarF.b().I(this.M.G, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    /* JADX INFO: renamed from: O */
    public String getThumbnail() {
        this.N.e().i();
        return this.N.f().O(this.M.u);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    /* JADX INFO: renamed from: O0 */
    public Boolean getPhotoMapFlg() {
        this.N.e().i();
        if (this.N.f().k(this.M.z)) {
            return null;
        }
        return Boolean.valueOf(this.N.f().D(this.M.z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    public void P(Area area) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.N.e();
        if (!this.N.g()) {
            this.N.e().i();
            if (area == 0) {
                this.N.f().J(this.M.j);
                return;
            } else {
                this.N.b(area);
                this.N.f().i(this.M.j, ((io.realm.internal.o) area).wd().f().T());
                return;
            }
        }
        if (this.N.c()) {
            if (this.N.d().contains("area")) {
                abstractC1490c0 = area;
                return;
            }
            if (area != 0) {
                boolean zWm = AbstractC1490c0.Wm(area);
                abstractC1490c0 = area;
                if (!zWm) {
                    abstractC1490c0 = (Area) m.b1(area, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.N.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.M.j);
            } else {
                this.N.b(abstractC1490c0);
                qVarF.b().L(this.M.j, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    /* JADX INFO: renamed from: Q */
    public String getNameKana() {
        this.N.e().i();
        return this.N.f().O(this.M.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    public void R(String str) {
        if (!this.N.g()) {
            this.N.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'nameKana' to null.");
            }
            this.N.f().a(this.M.g, str);
            return;
        }
        if (this.N.c()) {
            io.realm.internal.q qVarF = this.N.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'nameKana' to null.");
            }
            qVarF.b().O(this.M.g, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    /* JADX INFO: renamed from: R0 */
    public W<Announcement> getAnnouncements() {
        this.N.e().i();
        W<Announcement> w = this.O;
        if (w != null) {
            return w;
        }
        W<Announcement> w2 = new W<>(Announcement.class, this.N.f().G(this.M.k), this.N.e());
        this.O = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    public void S(String str) {
        if (!this.N.g()) {
            this.N.e().i();
            if (str == null) {
                this.N.f().n(this.M.u);
                return;
            } else {
                this.N.f().a(this.M.u, str);
                return;
            }
        }
        if (this.N.c()) {
            io.realm.internal.q qVarF = this.N.f();
            if (str == null) {
                qVarF.b().N(this.M.u, qVarF.T(), true);
            } else {
                qVarF.b().O(this.M.u, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    public void S0(boolean z) {
        if (!this.N.g()) {
            this.N.e().i();
            this.N.f().x(this.M.A, z);
        } else if (this.N.c()) {
            io.realm.internal.q qVarF = this.N.f();
            qVarF.b().I(this.M.A, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    /* JADX INFO: renamed from: T */
    public boolean getEntryRequest() {
        this.N.e().i();
        return this.N.f().D(this.M.C);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    public void T0(Boolean bool) {
        if (!this.N.g()) {
            this.N.e().i();
            if (bool == null) {
                this.N.f().n(this.M.z);
                return;
            } else {
                this.N.f().x(this.M.z, bool.booleanValue());
                return;
            }
        }
        if (this.N.c()) {
            io.realm.internal.q qVarF = this.N.f();
            if (bool == null) {
                qVarF.b().N(this.M.z, qVarF.T(), true);
            } else {
                qVarF.b().I(this.M.z, qVarF.T(), bool.booleanValue(), true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    public void Tb(ShopConditionV5 shopConditionV5) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.N.e();
        if (!this.N.g()) {
            this.N.e().i();
            if (shopConditionV5 == 0) {
                this.N.f().J(this.M.L);
                return;
            } else {
                this.N.b(shopConditionV5);
                this.N.f().i(this.M.L, ((io.realm.internal.o) shopConditionV5).wd().f().T());
                return;
            }
        }
        if (this.N.c()) {
            if (this.N.d().contains("condition")) {
                abstractC1490c0 = shopConditionV5;
                return;
            }
            if (shopConditionV5 != 0) {
                boolean zWm = AbstractC1490c0.Wm(shopConditionV5);
                abstractC1490c0 = shopConditionV5;
                if (!zWm) {
                    abstractC1490c0 = (ShopConditionV5) m.b1(shopConditionV5, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.N.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.M.L);
            } else {
                this.N.b(abstractC1490c0);
                qVarF.b().L(this.M.L, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    public void U(W<RealmString> w) {
        int i = 0;
        if (this.N.g()) {
            if (!this.N.c() || this.N.d().contains("images")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.N.e();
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
        this.N.e().i();
        OsList osListG = this.N.f().G(this.M.t);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.N.b(z);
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
            this.N.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    /* JADX INFO: renamed from: W */
    public String getSponsor() {
        this.N.e().i();
        return this.N.f().O(this.M.l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    public void X(String str) {
        if (!this.N.g()) {
            this.N.e().i();
            if (str == null) {
                this.N.f().n(this.M.l);
                return;
            } else {
                this.N.f().a(this.M.l, str);
                return;
            }
        }
        if (this.N.c()) {
            io.realm.internal.q qVarF = this.N.f();
            if (str == null) {
                qVarF.b().N(this.M.l, qVarF.T(), true);
            } else {
                qVarF.b().O(this.M.l, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    /* JADX INFO: renamed from: Z */
    public W<RealmString> getImages() {
        this.N.e().i();
        W<RealmString> w = this.R;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.N.f().G(this.M.t), this.N.e());
        this.R = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    /* JADX INFO: renamed from: a */
    public long getId() {
        this.N.e().i();
        return this.N.f().E(this.M.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    public void b(String str) {
        if (!this.N.g()) {
            this.N.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            this.N.f().a(this.M.f, str);
            return;
        }
        if (this.N.c()) {
            io.realm.internal.q qVarF = this.N.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            qVarF.b().O(this.M.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    public void b0(boolean z) {
        if (!this.N.g()) {
            this.N.e().i();
            this.N.f().x(this.M.C, z);
        } else if (this.N.c()) {
            io.realm.internal.q qVarF = this.N.f();
            qVarF.b().I(this.M.C, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.N.e().i();
        return this.N.f().O(this.M.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    public void c6(W<ShopProduct> w) {
        int i = 0;
        if (this.N.g()) {
            if (!this.N.c() || this.N.d().contains("products")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.N.e();
                W<ShopProduct> w2 = new W<>();
                for (ShopProduct shopProduct : w) {
                    if (shopProduct == null || AbstractC1490c0.Wm(shopProduct)) {
                        w2.add(shopProduct);
                    } else {
                        w2.add((ShopProduct) m.b1(shopProduct, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.N.e().i();
        OsList osListG = this.N.f().G(this.M.I);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (ShopProduct) w.get(i);
                this.N.b(z);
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
            Z z2 = (ShopProduct) w.get(i);
            this.N.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    public void d(long j) {
        if (this.N.g()) {
            return;
        }
        this.N.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    /* JADX INFO: renamed from: e */
    public long getWeight() {
        this.N.e().i();
        return this.N.f().E(this.M.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    public void e0(String str) {
        if (!this.N.g()) {
            this.N.e().i();
            if (str == null) {
                this.N.f().n(this.M.w);
                return;
            } else {
                this.N.f().a(this.M.w, str);
                return;
            }
        }
        if (this.N.c()) {
            io.realm.internal.q qVarF = this.N.f();
            if (str == null) {
                qVarF.b().N(this.M.w, qVarF.T(), true);
            } else {
                qVarF.b().O(this.M.w, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    /* JADX INFO: renamed from: f */
    public String getFacilityCode() {
        this.N.e().i();
        return this.N.f().O(this.M.y);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    /* JADX INFO: renamed from: f0 */
    public boolean getPremierAccess() {
        this.N.e().i();
        return this.N.f().D(this.M.B);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    public void g(String str) {
        if (!this.N.g()) {
            this.N.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            this.N.f().a(this.M.y, str);
            return;
        }
        if (this.N.c()) {
            io.realm.internal.q qVarF = this.N.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            qVarF.b().O(this.M.y, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    /* JADX INFO: renamed from: g0 */
    public String getNote() {
        this.N.e().i();
        return this.N.f().O(this.M.w);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    public void h(long j) {
        if (!this.N.g()) {
            this.N.e().i();
            this.N.f().j(this.M.h, j);
        } else if (this.N.c()) {
            io.realm.internal.q qVarF = this.N.f();
            qVarF.b().M(this.M.h, qVarF.T(), j, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    public void i(String str) {
        if (!this.N.g()) {
            this.N.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            this.N.f().a(this.M.P, str);
            return;
        }
        if (this.N.c()) {
            io.realm.internal.q qVarF = this.N.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            qVarF.b().O(this.M.P, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    /* JADX INFO: renamed from: j */
    public String getTitle() {
        this.N.e().i();
        return this.N.f().O(this.M.P);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    /* JADX INFO: renamed from: k */
    public String getParkTypeValue() {
        this.N.e().i();
        return this.N.f().O(this.M.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    public void l(String str) {
        if (!this.N.g()) {
            this.N.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'parkTypeValue' to null.");
            }
            this.N.f().a(this.M.i, str);
            return;
        }
        if (this.N.c()) {
            io.realm.internal.q qVarF = this.N.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'parkTypeValue' to null.");
            }
            qVarF.b().O(this.M.i, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    /* JADX INFO: renamed from: m */
    public String getLatitude() {
        this.N.e().i();
        return this.N.f().O(this.M.q);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    public void m0(W<RealmString> w) {
        int i = 0;
        if (this.N.g()) {
            if (!this.N.c() || this.N.d().contains("filters")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.N.e();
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
        this.N.e().i();
        OsList osListG = this.N.f().G(this.M.x);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.N.b(z);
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
            this.N.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    /* JADX INFO: renamed from: n */
    public String getLongitude() {
        this.N.e().i();
        return this.N.f().O(this.M.r);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    /* JADX INFO: renamed from: n0 */
    public W<RealmString> getFilters() {
        this.N.e().i();
        W<RealmString> w = this.S;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.N.f().G(this.M.x), this.N.e());
        this.S = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    /* JADX INFO: renamed from: n2 */
    public boolean getReservation() {
        this.N.e().i();
        return this.N.f().D(this.M.G);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    public void o(String str) {
        if (!this.N.g()) {
            this.N.e().i();
            if (str == null) {
                this.N.f().n(this.M.r);
                return;
            } else {
                this.N.f().a(this.M.r, str);
                return;
            }
        }
        if (this.N.c()) {
            io.realm.internal.q qVarF = this.N.f();
            if (str == null) {
                qVarF.b().N(this.M.r, qVarF.T(), true);
            } else {
                qVarF.b().O(this.M.r, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    /* JADX INFO: renamed from: o0 */
    public boolean getStandbyPass() {
        this.N.e().i();
        return this.N.f().D(this.M.A);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    public void p(String str) {
        if (!this.N.g()) {
            this.N.e().i();
            if (str == null) {
                this.N.f().n(this.M.q);
                return;
            } else {
                this.N.f().a(this.M.q, str);
                return;
            }
        }
        if (this.N.c()) {
            io.realm.internal.q qVarF = this.N.f();
            if (str == null) {
                qVarF.b().N(this.M.q, qVarF.T(), true);
            } else {
                qVarF.b().O(this.M.q, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    public void q(String str) {
        if (!this.N.g()) {
            this.N.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'analyticsName' to null.");
            }
            this.N.f().a(this.M.K, str);
            return;
        }
        if (this.N.c()) {
            io.realm.internal.q qVarF = this.N.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'analyticsName' to null.");
            }
            qVarF.b().O(this.M.K, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    /* JADX INFO: renamed from: q0 */
    public boolean getSouvenirMedal() {
        this.N.e().i();
        return this.N.f().D(this.M.v);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    public void q3(ParkOutArea parkOutArea) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.N.e();
        if (!this.N.g()) {
            this.N.e().i();
            if (parkOutArea == 0) {
                this.N.f().J(this.M.J);
                return;
            } else {
                this.N.b(parkOutArea);
                this.N.f().i(this.M.J, ((io.realm.internal.o) parkOutArea).wd().f().T());
                return;
            }
        }
        if (this.N.c()) {
            if (this.N.d().contains("parkOutArea")) {
                abstractC1490c0 = parkOutArea;
                return;
            }
            if (parkOutArea != 0) {
                boolean zWm = AbstractC1490c0.Wm(parkOutArea);
                abstractC1490c0 = parkOutArea;
                if (!zWm) {
                    abstractC1490c0 = (ParkOutArea) m.b1(parkOutArea, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.N.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.M.J);
            } else {
                this.N.b(abstractC1490c0);
                qVarF.b().L(this.M.J, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    /* JADX INFO: renamed from: r */
    public String getAnalyticsName() {
        this.N.e().i();
        return this.N.f().O(this.M.K);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    public void r0(boolean z) {
        if (!this.N.g()) {
            this.N.e().i();
            this.N.f().x(this.M.v, z);
        } else if (this.N.c()) {
            io.realm.internal.q qVarF = this.N.f();
            qVarF.b().I(this.M.v, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    /* JADX INFO: renamed from: s */
    public boolean getInsideMap() {
        this.N.e().i();
        return this.N.f().D(this.M.s);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    public void t(boolean z) {
        if (!this.N.g()) {
            this.N.e().i();
            this.N.f().x(this.M.s, z);
        } else if (this.N.c()) {
            io.realm.internal.q qVarF = this.N.f();
            qVarF.b().I(this.M.s, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    /* JADX INFO: renamed from: u0 */
    public String getLocationCode() {
        this.N.e().i();
        return this.N.f().O(this.M.p);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    /* JADX INFO: renamed from: u2 */
    public String getOnlineReservationTypeValue() {
        this.N.e().i();
        return this.N.f().O(this.M.E);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    /* JADX INFO: renamed from: u6 */
    public W<ShopProduct> getProducts() {
        this.N.e().i();
        W<ShopProduct> w = this.U;
        if (w != null) {
            return w;
        }
        W<ShopProduct> w2 = new W<>(ShopProduct.class, this.N.f().G(this.M.I), this.N.e());
        this.U = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    /* JADX INFO: renamed from: v */
    public int getIconRes() {
        this.N.e().i();
        return (int) this.N.f().E(this.M.N);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.N;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    public void x(int i) {
        if (!this.N.g()) {
            this.N.e().i();
            this.N.f().j(this.M.O, i);
        } else if (this.N.c()) {
            io.realm.internal.q qVarF = this.N.f();
            qVarF.b().M(this.M.O, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    /* JADX INFO: renamed from: x0 */
    public boolean getDummyFacility() {
        this.N.e().i();
        return this.N.f().D(this.M.D);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    /* JADX INFO: renamed from: x3 */
    public ParkOutArea getParkOutArea() {
        this.N.e().i();
        if (this.N.f().N(this.M.J)) {
            return null;
        }
        return (ParkOutArea) this.N.e().Q(ParkOutArea.class, this.N.f().q(this.M.J), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    public void y(int i) {
        if (!this.N.g()) {
            this.N.e().i();
            this.N.f().j(this.M.N, i);
        } else if (this.N.c()) {
            io.realm.internal.q qVarF = this.N.f();
            qVarF.b().M(this.M.N, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    public void y0(boolean z) {
        if (!this.N.g()) {
            this.N.e().i();
            this.N.f().x(this.M.D, z);
        } else if (this.N.c()) {
            io.realm.internal.q qVarF = this.N.f();
            qVarF.b().I(this.M.D, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    /* JADX INFO: renamed from: y1 */
    public W<ShopCategory> getCategories() {
        this.N.e().i();
        W<ShopCategory> w = this.T;
        if (w != null) {
            return w;
        }
        W<ShopCategory> w2 = new W<>(ShopCategory.class, this.N.f().G(this.M.H), this.N.e());
        this.T = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    public void z(String str) {
        if (!this.N.g()) {
            this.N.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'mapId' to null.");
            }
            this.N.f().a(this.M.M, str);
            return;
        }
        if (this.N.c()) {
            io.realm.internal.q qVarF = this.N.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'mapId' to null.");
            }
            qVarF.b().O(this.M.M, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    public void z0(W<Tag> w) {
        int i = 0;
        if (this.N.g()) {
            if (!this.N.c() || this.N.d().contains("tags")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.N.e();
                W<Tag> w2 = new W<>();
                for (Tag tag : w) {
                    if (tag == null || AbstractC1490c0.Wm(tag)) {
                        w2.add(tag);
                    } else {
                        w2.add((Tag) m.b1(tag, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.N.e().i();
        OsList osListG = this.N.f().G(this.M.n);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (Tag) w.get(i);
                this.N.b(z);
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
            Z z2 = (Tag) w.get(i);
            this.N.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Shop, io.realm.T3
    /* JADX INFO: renamed from: z2 */
    public String getFacilityCodeForReservation() {
        this.N.e().i();
        return this.N.f().O(this.M.F);
    }
}
