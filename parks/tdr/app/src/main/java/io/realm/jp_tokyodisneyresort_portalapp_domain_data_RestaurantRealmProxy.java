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
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantCategory;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantPrice;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantType;
import jp.tokyodisneyresort.portalapp.domain.data.Tag;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_RestaurantRealmProxy extends Restaurant implements io.realm.internal.o, G3 {
    private static final OsObjectSchemaInfo Z = zn();
    private a Q;
    private J<Restaurant> R;
    private W<Announcement> S;
    private W<Tag> T;
    private W<Accessibility> U;
    private W<RealmString> V;
    private W<RealmString> W;
    private W<RestaurantCategory> X;
    private W<RestaurantPrice> Y;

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
        long Q;
        long R;
        long S;
        long T;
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
            super(42);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("Restaurant");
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
            this.E = a("type", "type", osObjectSchemaInfoB);
            this.F = a("onlineReservationTypeValue", "onlineReservationTypeValue", osObjectSchemaInfoB);
            this.G = a("facilityCodeForReservation", "facilityCodeForReservation", osObjectSchemaInfoB);
            this.H = a("prioritySeating", "prioritySeating", osObjectSchemaInfoB);
            this.I = a("reservation", "reservation", osObjectSchemaInfoB);
            this.J = a("mobileOrder", "mobileOrder", osObjectSchemaInfoB);
            this.K = a("categories", "categories", osObjectSchemaInfoB);
            this.L = a("parkOutArea", "parkOutArea", osObjectSchemaInfoB);
            this.M = a("prices", "prices", osObjectSchemaInfoB);
            this.N = a("menuUrl", "menuUrl", osObjectSchemaInfoB);
            this.O = a("analyticsName", "analyticsName", osObjectSchemaInfoB);
            this.P = a("condition", "condition", osObjectSchemaInfoB);
            this.Q = a("mapId", "mapId", osObjectSchemaInfoB);
            this.R = a("iconRes", "iconRes", osObjectSchemaInfoB);
            this.S = a("selectedIconRes", "selectedIconRes", osObjectSchemaInfoB);
            this.T = a("title", "title", osObjectSchemaInfoB);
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
            aVar2.Q = aVar.Q;
            aVar2.R = aVar.R;
            aVar2.S = aVar.S;
            aVar2.T = aVar.T;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_RestaurantRealmProxy() {
        this.R.k();
    }

    public static OsObjectSchemaInfo An() {
        return Z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Bn(M m, Restaurant restaurant, Map<Z, Long> map) {
        if ((restaurant instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restaurant)) {
            io.realm.internal.o oVar = (io.realm.internal.o) restaurant;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(Restaurant.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Restaurant.class);
        long j = aVar.e;
        Long lValueOf = Long.valueOf(restaurant.getId());
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, restaurant.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(restaurant.getId()));
        } else {
            Table.Q(lValueOf);
        }
        map.put(restaurant, Long.valueOf(jNativeFindFirstInt));
        String name = restaurant.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        }
        String nameKana = restaurant.getNameKana();
        if (nameKana != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
        }
        Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, restaurant.getWeight(), false);
        String parkTypeValue = restaurant.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, parkTypeValue, false);
        }
        Area area = restaurant.getArea();
        if (area != null) {
            Long lValueOf2 = map.get(area);
            if (lValueOf2 == null) {
                lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.hn(m, area, map));
            }
            Table.nativeSetLink(nativePtr, aVar.j, jNativeFindFirstInt, lValueOf2.longValue(), false);
        }
        W<Announcement> announcements = restaurant.getAnnouncements();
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
        String sponsor = restaurant.getSponsor();
        if (sponsor != null) {
            Table.nativeSetString(nativePtr, aVar.l, jNativeFindFirstInt, sponsor, false);
        }
        String overview = restaurant.getOverview();
        if (overview != null) {
            Table.nativeSetString(nativePtr, aVar.m, jNativeFindFirstInt, overview, false);
        }
        W<Tag> tags = restaurant.getTags();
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
        W<Accessibility> accessibilities = restaurant.getAccessibilities();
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
        String locationCode = restaurant.getLocationCode();
        if (locationCode != null) {
            Table.nativeSetString(nativePtr, aVar.p, jNativeFindFirstInt, locationCode, false);
        }
        String latitude = restaurant.getLatitude();
        if (latitude != null) {
            Table.nativeSetString(nativePtr, aVar.q, jNativeFindFirstInt, latitude, false);
        }
        String longitude = restaurant.getLongitude();
        if (longitude != null) {
            Table.nativeSetString(nativePtr, aVar.r, jNativeFindFirstInt, longitude, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.s, jNativeFindFirstInt, restaurant.getInsideMap(), false);
        W<RealmString> images = restaurant.getImages();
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
        String thumbnail = restaurant.getThumbnail();
        if (thumbnail != null) {
            Table.nativeSetString(nativePtr, aVar.u, jNativeFindFirstInt, thumbnail, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.v, jNativeFindFirstInt, restaurant.getSouvenirMedal(), false);
        String note = restaurant.getNote();
        if (note != null) {
            Table.nativeSetString(nativePtr, aVar.w, jNativeFindFirstInt, note, false);
        }
        W<RealmString> filters = restaurant.getFilters();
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
        String facilityCode = restaurant.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.y, jNativeFindFirstInt, facilityCode, false);
        }
        Boolean photoMapFlg = restaurant.getPhotoMapFlg();
        if (photoMapFlg != null) {
            Table.nativeSetBoolean(nativePtr, aVar.z, jNativeFindFirstInt, photoMapFlg.booleanValue(), false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.A, jNativeFindFirstInt, restaurant.getStandbyPass(), false);
        Table.nativeSetBoolean(nativePtr, aVar.B, jNativeFindFirstInt, restaurant.getPremierAccess(), false);
        Table.nativeSetBoolean(nativePtr, aVar.C, jNativeFindFirstInt, restaurant.getEntryRequest(), false);
        Table.nativeSetBoolean(nativePtr, aVar.D, jNativeFindFirstInt, restaurant.getDummyFacility(), false);
        RestaurantType type = restaurant.getType();
        if (type != null) {
            Long lValueOf8 = map.get(type);
            if (lValueOf8 == null) {
                lValueOf8 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantTypeRealmProxy.in(m, type, map));
            }
            Table.nativeSetLink(nativePtr, aVar.E, jNativeFindFirstInt, lValueOf8.longValue(), false);
        }
        String onlineReservationTypeValue = restaurant.getOnlineReservationTypeValue();
        if (onlineReservationTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.F, jNativeFindFirstInt, onlineReservationTypeValue, false);
        }
        String facilityCodeForReservation = restaurant.getFacilityCodeForReservation();
        if (facilityCodeForReservation != null) {
            Table.nativeSetString(nativePtr, aVar.G, jNativeFindFirstInt, facilityCodeForReservation, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.H, jNativeFindFirstInt, restaurant.getPrioritySeating(), false);
        Table.nativeSetBoolean(nativePtr, aVar.I, jNativeFindFirstInt, restaurant.getReservation(), false);
        Table.nativeSetBoolean(nativePtr, aVar.J, jNativeFindFirstInt, restaurant.getMobileOrder(), false);
        W<RestaurantCategory> categories = restaurant.getCategories();
        if (categories != null) {
            OsList osList6 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.K);
            for (RestaurantCategory restaurantCategory : categories) {
                Long lValueOf9 = map.get(restaurantCategory);
                if (lValueOf9 == null) {
                    lValueOf9 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantCategoryRealmProxy.hn(m, restaurantCategory, map));
                }
                osList6.k(lValueOf9.longValue());
            }
        }
        ParkOutArea parkOutArea = restaurant.getParkOutArea();
        if (parkOutArea != null) {
            Long lValueOf10 = map.get(parkOutArea);
            if (lValueOf10 == null) {
                lValueOf10 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.gn(m, parkOutArea, map));
            }
            Table.nativeSetLink(nativePtr, aVar.L, jNativeFindFirstInt, lValueOf10.longValue(), false);
        }
        W<RestaurantPrice> prices = restaurant.getPrices();
        if (prices != null) {
            OsList osList7 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.M);
            for (RestaurantPrice restaurantPrice : prices) {
                Long lValueOf11 = map.get(restaurantPrice);
                if (lValueOf11 == null) {
                    lValueOf11 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantPriceRealmProxy.in(m, restaurantPrice, map));
                }
                osList7.k(lValueOf11.longValue());
            }
        }
        String menuUrl = restaurant.getMenuUrl();
        if (menuUrl != null) {
            Table.nativeSetString(nativePtr, aVar.N, jNativeFindFirstInt, menuUrl, false);
        }
        String analyticsName = restaurant.getAnalyticsName();
        if (analyticsName != null) {
            Table.nativeSetString(nativePtr, aVar.O, jNativeFindFirstInt, analyticsName, false);
        }
        RestaurantConditionV5 condition = restaurant.getCondition();
        if (condition != null) {
            Long lValueOf12 = map.get(condition);
            if (lValueOf12 == null) {
                lValueOf12 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy.qn(m, condition, map));
            }
            Table.nativeSetLink(nativePtr, aVar.P, jNativeFindFirstInt, lValueOf12.longValue(), false);
        }
        String mapId = restaurant.getMapId();
        if (mapId != null) {
            Table.nativeSetString(nativePtr, aVar.Q, jNativeFindFirstInt, mapId, false);
        }
        Table.nativeSetLong(nativePtr, aVar.R, jNativeFindFirstInt, restaurant.getIconRes(), false);
        Table.nativeSetLong(nativePtr, aVar.S, jNativeFindFirstInt, restaurant.getSelectedIconRes(), false);
        String title = restaurant.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.T, jNativeFindFirstInt, title, false);
        }
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Cn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(Restaurant.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Restaurant.class);
        long j = aVar.e;
        while (it.hasNext()) {
            Restaurant restaurant = (Restaurant) it.next();
            if (!map.containsKey(restaurant)) {
                if ((restaurant instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restaurant)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) restaurant;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(restaurant, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                Long lValueOf = Long.valueOf(restaurant.getId());
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, restaurant.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(restaurant.getId()));
                } else {
                    Table.Q(lValueOf);
                }
                map.put(restaurant, Long.valueOf(jNativeFindFirstInt));
                String name = restaurant.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                }
                String nameKana = restaurant.getNameKana();
                if (nameKana != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
                }
                Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, restaurant.getWeight(), false);
                String parkTypeValue = restaurant.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, parkTypeValue, false);
                }
                Area area = restaurant.getArea();
                if (area != null) {
                    Long lValueOf2 = map.get(area);
                    if (lValueOf2 == null) {
                        lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.hn(m, area, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.j, jNativeFindFirstInt, lValueOf2.longValue(), false);
                }
                W<Announcement> announcements = restaurant.getAnnouncements();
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
                String sponsor = restaurant.getSponsor();
                if (sponsor != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jNativeFindFirstInt, sponsor, false);
                }
                String overview = restaurant.getOverview();
                if (overview != null) {
                    Table.nativeSetString(nativePtr, aVar.m, jNativeFindFirstInt, overview, false);
                }
                W<Tag> tags = restaurant.getTags();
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
                W<Accessibility> accessibilities = restaurant.getAccessibilities();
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
                String locationCode = restaurant.getLocationCode();
                if (locationCode != null) {
                    Table.nativeSetString(nativePtr, aVar.p, jNativeFindFirstInt, locationCode, false);
                }
                String latitude = restaurant.getLatitude();
                if (latitude != null) {
                    Table.nativeSetString(nativePtr, aVar.q, jNativeFindFirstInt, latitude, false);
                }
                String longitude = restaurant.getLongitude();
                if (longitude != null) {
                    Table.nativeSetString(nativePtr, aVar.r, jNativeFindFirstInt, longitude, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.s, jNativeFindFirstInt, restaurant.getInsideMap(), false);
                W<RealmString> images = restaurant.getImages();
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
                String thumbnail = restaurant.getThumbnail();
                if (thumbnail != null) {
                    Table.nativeSetString(nativePtr, aVar.u, jNativeFindFirstInt, thumbnail, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.v, jNativeFindFirstInt, restaurant.getSouvenirMedal(), false);
                String note = restaurant.getNote();
                if (note != null) {
                    Table.nativeSetString(nativePtr, aVar.w, jNativeFindFirstInt, note, false);
                }
                W<RealmString> filters = restaurant.getFilters();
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
                String facilityCode = restaurant.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.y, jNativeFindFirstInt, facilityCode, false);
                }
                Boolean photoMapFlg = restaurant.getPhotoMapFlg();
                if (photoMapFlg != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.z, jNativeFindFirstInt, photoMapFlg.booleanValue(), false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.A, jNativeFindFirstInt, restaurant.getStandbyPass(), false);
                Table.nativeSetBoolean(nativePtr, aVar.B, jNativeFindFirstInt, restaurant.getPremierAccess(), false);
                Table.nativeSetBoolean(nativePtr, aVar.C, jNativeFindFirstInt, restaurant.getEntryRequest(), false);
                Table.nativeSetBoolean(nativePtr, aVar.D, jNativeFindFirstInt, restaurant.getDummyFacility(), false);
                RestaurantType type = restaurant.getType();
                if (type != null) {
                    Long lValueOf8 = map.get(type);
                    if (lValueOf8 == null) {
                        lValueOf8 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantTypeRealmProxy.in(m, type, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.E, jNativeFindFirstInt, lValueOf8.longValue(), false);
                }
                String onlineReservationTypeValue = restaurant.getOnlineReservationTypeValue();
                if (onlineReservationTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.F, jNativeFindFirstInt, onlineReservationTypeValue, false);
                }
                String facilityCodeForReservation = restaurant.getFacilityCodeForReservation();
                if (facilityCodeForReservation != null) {
                    Table.nativeSetString(nativePtr, aVar.G, jNativeFindFirstInt, facilityCodeForReservation, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.H, jNativeFindFirstInt, restaurant.getPrioritySeating(), false);
                Table.nativeSetBoolean(nativePtr, aVar.I, jNativeFindFirstInt, restaurant.getReservation(), false);
                Table.nativeSetBoolean(nativePtr, aVar.J, jNativeFindFirstInt, restaurant.getMobileOrder(), false);
                W<RestaurantCategory> categories = restaurant.getCategories();
                if (categories != null) {
                    OsList osList6 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.K);
                    for (RestaurantCategory restaurantCategory : categories) {
                        Long lValueOf9 = map.get(restaurantCategory);
                        if (lValueOf9 == null) {
                            lValueOf9 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantCategoryRealmProxy.hn(m, restaurantCategory, map));
                        }
                        osList6.k(lValueOf9.longValue());
                    }
                }
                ParkOutArea parkOutArea = restaurant.getParkOutArea();
                if (parkOutArea != null) {
                    Long lValueOf10 = map.get(parkOutArea);
                    if (lValueOf10 == null) {
                        lValueOf10 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.gn(m, parkOutArea, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.L, jNativeFindFirstInt, lValueOf10.longValue(), false);
                }
                W<RestaurantPrice> prices = restaurant.getPrices();
                if (prices != null) {
                    OsList osList7 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.M);
                    for (RestaurantPrice restaurantPrice : prices) {
                        Long lValueOf11 = map.get(restaurantPrice);
                        if (lValueOf11 == null) {
                            lValueOf11 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantPriceRealmProxy.in(m, restaurantPrice, map));
                        }
                        osList7.k(lValueOf11.longValue());
                    }
                }
                String menuUrl = restaurant.getMenuUrl();
                if (menuUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.N, jNativeFindFirstInt, menuUrl, false);
                }
                String analyticsName = restaurant.getAnalyticsName();
                if (analyticsName != null) {
                    Table.nativeSetString(nativePtr, aVar.O, jNativeFindFirstInt, analyticsName, false);
                }
                RestaurantConditionV5 condition = restaurant.getCondition();
                if (condition != null) {
                    Long lValueOf12 = map.get(condition);
                    if (lValueOf12 == null) {
                        lValueOf12 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy.qn(m, condition, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.P, jNativeFindFirstInt, lValueOf12.longValue(), false);
                }
                String mapId = restaurant.getMapId();
                if (mapId != null) {
                    Table.nativeSetString(nativePtr, aVar.Q, jNativeFindFirstInt, mapId, false);
                }
                Table.nativeSetLong(nativePtr, aVar.R, jNativeFindFirstInt, restaurant.getIconRes(), false);
                Table.nativeSetLong(nativePtr, aVar.S, jNativeFindFirstInt, restaurant.getSelectedIconRes(), false);
                String title = restaurant.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.T, jNativeFindFirstInt, title, false);
                }
                j = j2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Dn(M m, Restaurant restaurant, Map<Z, Long> map) {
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
        if ((restaurant instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restaurant)) {
            io.realm.internal.o oVar = (io.realm.internal.o) restaurant;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(Restaurant.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Restaurant.class);
        long j17 = aVar.e;
        restaurant.getId();
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j17, restaurant.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j17, Long.valueOf(restaurant.getId()));
        }
        map.put(restaurant, Long.valueOf(jNativeFindFirstInt));
        String name = restaurant.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
        }
        String nameKana = restaurant.getNameKana();
        if (nameKana != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
        }
        Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, restaurant.getWeight(), false);
        String parkTypeValue = restaurant.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, parkTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
        }
        Area area = restaurant.getArea();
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
        W<Announcement> announcements = restaurant.getAnnouncements();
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
        String sponsor = restaurant.getSponsor();
        if (sponsor != null) {
            j2 = j;
            Table.nativeSetString(j2, aVar.l, jNativeFindFirstInt, sponsor, false);
        } else {
            j2 = j;
            Table.nativeSetNull(j2, aVar.l, jNativeFindFirstInt, false);
        }
        String overview = restaurant.getOverview();
        if (overview != null) {
            Table.nativeSetString(j2, aVar.m, jNativeFindFirstInt, overview, false);
        } else {
            Table.nativeSetNull(j2, aVar.m, jNativeFindFirstInt, false);
        }
        OsList osList2 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.n);
        W<Tag> tags = restaurant.getTags();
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
        W<Accessibility> accessibilities = restaurant.getAccessibilities();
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
        String locationCode = restaurant.getLocationCode();
        if (locationCode != null) {
            j4 = j3;
            Table.nativeSetString(j4, aVar.p, jNativeFindFirstInt, locationCode, false);
        } else {
            j4 = j3;
            Table.nativeSetNull(j4, aVar.p, jNativeFindFirstInt, false);
        }
        String latitude = restaurant.getLatitude();
        if (latitude != null) {
            Table.nativeSetString(j4, aVar.q, jNativeFindFirstInt, latitude, false);
        } else {
            Table.nativeSetNull(j4, aVar.q, jNativeFindFirstInt, false);
        }
        String longitude = restaurant.getLongitude();
        if (longitude != null) {
            Table.nativeSetString(j4, aVar.r, jNativeFindFirstInt, longitude, false);
        } else {
            Table.nativeSetNull(j4, aVar.r, jNativeFindFirstInt, false);
        }
        Table.nativeSetBoolean(j4, aVar.s, jNativeFindFirstInt, restaurant.getInsideMap(), false);
        OsList osList4 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.t);
        W<RealmString> images = restaurant.getImages();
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
        String thumbnail = restaurant.getThumbnail();
        if (thumbnail != null) {
            j10 = j9;
            Table.nativeSetString(j10, aVar.u, jNativeFindFirstInt, thumbnail, false);
        } else {
            j10 = j9;
            Table.nativeSetNull(j10, aVar.u, jNativeFindFirstInt, false);
        }
        Table.nativeSetBoolean(j10, aVar.v, jNativeFindFirstInt, restaurant.getSouvenirMedal(), false);
        String note = restaurant.getNote();
        if (note != null) {
            Table.nativeSetString(j10, aVar.w, jNativeFindFirstInt, note, false);
        } else {
            Table.nativeSetNull(j10, aVar.w, jNativeFindFirstInt, false);
        }
        OsList osList5 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.x);
        W<RealmString> filters = restaurant.getFilters();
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
        String facilityCode = restaurant.getFacilityCode();
        if (facilityCode != null) {
            j12 = j11;
            Table.nativeSetString(j12, aVar.y, jNativeFindFirstInt, facilityCode, false);
        } else {
            j12 = j11;
            Table.nativeSetNull(j12, aVar.y, jNativeFindFirstInt, false);
        }
        Boolean photoMapFlg = restaurant.getPhotoMapFlg();
        if (photoMapFlg != null) {
            Table.nativeSetBoolean(j12, aVar.z, jNativeFindFirstInt, photoMapFlg.booleanValue(), false);
        } else {
            Table.nativeSetNull(j12, aVar.z, jNativeFindFirstInt, false);
        }
        Table.nativeSetBoolean(j12, aVar.A, jNativeFindFirstInt, restaurant.getStandbyPass(), false);
        Table.nativeSetBoolean(j12, aVar.B, jNativeFindFirstInt, restaurant.getPremierAccess(), false);
        Table.nativeSetBoolean(j12, aVar.C, jNativeFindFirstInt, restaurant.getEntryRequest(), false);
        Table.nativeSetBoolean(j12, aVar.D, jNativeFindFirstInt, restaurant.getDummyFacility(), false);
        RestaurantType type = restaurant.getType();
        if (type != null) {
            Long lValueOf12 = map.get(type);
            if (lValueOf12 == null) {
                lValueOf12 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantTypeRealmProxy.kn(m, type, map));
            }
            Table.nativeSetLink(j12, aVar.E, jNativeFindFirstInt, lValueOf12.longValue(), false);
        } else {
            Table.nativeNullifyLink(j12, aVar.E, jNativeFindFirstInt);
        }
        String onlineReservationTypeValue = restaurant.getOnlineReservationTypeValue();
        if (onlineReservationTypeValue != null) {
            Table.nativeSetString(j12, aVar.F, jNativeFindFirstInt, onlineReservationTypeValue, false);
        } else {
            Table.nativeSetNull(j12, aVar.F, jNativeFindFirstInt, false);
        }
        String facilityCodeForReservation = restaurant.getFacilityCodeForReservation();
        if (facilityCodeForReservation != null) {
            Table.nativeSetString(j12, aVar.G, jNativeFindFirstInt, facilityCodeForReservation, false);
        } else {
            Table.nativeSetNull(j12, aVar.G, jNativeFindFirstInt, false);
        }
        Table.nativeSetBoolean(j12, aVar.H, jNativeFindFirstInt, restaurant.getPrioritySeating(), false);
        Table.nativeSetBoolean(j12, aVar.I, jNativeFindFirstInt, restaurant.getReservation(), false);
        Table.nativeSetBoolean(j12, aVar.J, jNativeFindFirstInt, restaurant.getMobileOrder(), false);
        OsList osList6 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.K);
        W<RestaurantCategory> categories = restaurant.getCategories();
        if (categories == null || categories.size() != osList6.Y()) {
            j13 = j12;
            osList6.K();
            if (categories != null) {
                for (RestaurantCategory restaurantCategory : categories) {
                    Long lValueOf13 = map.get(restaurantCategory);
                    if (lValueOf13 == null) {
                        lValueOf13 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantCategoryRealmProxy.jn(m, restaurantCategory, map));
                    }
                    osList6.k(lValueOf13.longValue());
                }
            }
        } else {
            int size6 = categories.size();
            int i10 = 0;
            while (i10 < size6) {
                RestaurantCategory restaurantCategory2 = categories.get(i10);
                Long lValueOf14 = map.get(restaurantCategory2);
                if (lValueOf14 == null) {
                    lValueOf14 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantCategoryRealmProxy.jn(m, restaurantCategory2, map));
                }
                osList6.V(i10, lValueOf14.longValue());
                i10++;
                j12 = j12;
            }
            j13 = j12;
        }
        ParkOutArea parkOutArea = restaurant.getParkOutArea();
        if (parkOutArea != null) {
            Long lValueOf15 = map.get(parkOutArea);
            if (lValueOf15 == null) {
                lValueOf15 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.in(m, parkOutArea, map));
            }
            j14 = j13;
            Table.nativeSetLink(j14, aVar.L, jNativeFindFirstInt, lValueOf15.longValue(), false);
        } else {
            j14 = j13;
            Table.nativeNullifyLink(j14, aVar.L, jNativeFindFirstInt);
        }
        OsList osList7 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.M);
        W<RestaurantPrice> prices = restaurant.getPrices();
        if (prices == null || prices.size() != osList7.Y()) {
            j15 = j14;
            osList7.K();
            if (prices != null) {
                for (RestaurantPrice restaurantPrice : prices) {
                    Long lValueOf16 = map.get(restaurantPrice);
                    if (lValueOf16 == null) {
                        lValueOf16 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantPriceRealmProxy.kn(m, restaurantPrice, map));
                    }
                    osList7.k(lValueOf16.longValue());
                }
            }
        } else {
            int size7 = prices.size();
            int i11 = 0;
            while (i11 < size7) {
                RestaurantPrice restaurantPrice2 = prices.get(i11);
                Long lValueOf17 = map.get(restaurantPrice2);
                if (lValueOf17 == null) {
                    lValueOf17 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantPriceRealmProxy.kn(m, restaurantPrice2, map));
                }
                osList7.V(i11, lValueOf17.longValue());
                i11++;
                prices = prices;
                j14 = j14;
            }
            j15 = j14;
        }
        String menuUrl = restaurant.getMenuUrl();
        if (menuUrl != null) {
            j16 = j15;
            Table.nativeSetString(j16, aVar.N, jNativeFindFirstInt, menuUrl, false);
        } else {
            j16 = j15;
            Table.nativeSetNull(j16, aVar.N, jNativeFindFirstInt, false);
        }
        String analyticsName = restaurant.getAnalyticsName();
        if (analyticsName != null) {
            Table.nativeSetString(j16, aVar.O, jNativeFindFirstInt, analyticsName, false);
        } else {
            Table.nativeSetNull(j16, aVar.O, jNativeFindFirstInt, false);
        }
        RestaurantConditionV5 condition = restaurant.getCondition();
        if (condition != null) {
            Long lValueOf18 = map.get(condition);
            if (lValueOf18 == null) {
                lValueOf18 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy.sn(m, condition, map));
            }
            Table.nativeSetLink(j16, aVar.P, jNativeFindFirstInt, lValueOf18.longValue(), false);
        } else {
            Table.nativeNullifyLink(j16, aVar.P, jNativeFindFirstInt);
        }
        String mapId = restaurant.getMapId();
        if (mapId != null) {
            Table.nativeSetString(j16, aVar.Q, jNativeFindFirstInt, mapId, false);
        } else {
            Table.nativeSetNull(j16, aVar.Q, jNativeFindFirstInt, false);
        }
        Table.nativeSetLong(j16, aVar.R, jNativeFindFirstInt, restaurant.getIconRes(), false);
        Table.nativeSetLong(j16, aVar.S, jNativeFindFirstInt, restaurant.getSelectedIconRes(), false);
        String title = restaurant.getTitle();
        if (title != null) {
            Table.nativeSetString(j16, aVar.T, jNativeFindFirstInt, title, false);
            return jNativeFindFirstInt;
        }
        Table.nativeSetNull(j16, aVar.T, jNativeFindFirstInt, false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void En(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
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
        long j24;
        Table table;
        long j25;
        long j26;
        long j27;
        Table tableN1 = m.n1(Restaurant.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Restaurant.class);
        long j28 = aVar.e;
        while (it.hasNext()) {
            Restaurant restaurant = (Restaurant) it.next();
            if (!map.containsKey(restaurant)) {
                if ((restaurant instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restaurant)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) restaurant;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(restaurant, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                restaurant.getId();
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j28, restaurant.getId());
                long j29 = j28;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j29, Long.valueOf(restaurant.getId()));
                }
                map.put(restaurant, Long.valueOf(jNativeFindFirstInt));
                String name = restaurant.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
                }
                String nameKana = restaurant.getNameKana();
                if (nameKana != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
                }
                Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, restaurant.getWeight(), false);
                String parkTypeValue = restaurant.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, parkTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
                }
                Area area = restaurant.getArea();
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
                W<Announcement> announcements = restaurant.getAnnouncements();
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
                String sponsor = restaurant.getSponsor();
                if (sponsor != null) {
                    j3 = j;
                    j4 = j2;
                    Table.nativeSetString(j3, aVar.l, j4, sponsor, false);
                } else {
                    j3 = j;
                    j4 = j2;
                    Table.nativeSetNull(j3, aVar.l, j4, false);
                }
                String overview = restaurant.getOverview();
                if (overview != null) {
                    Table.nativeSetString(j3, aVar.m, j4, overview, false);
                } else {
                    Table.nativeSetNull(j3, aVar.m, j4, false);
                }
                OsList osList2 = new OsList(tableN1.v(j4), aVar.n);
                W<Tag> tags = restaurant.getTags();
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
                W<Accessibility> accessibilities = restaurant.getAccessibilities();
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
                String locationCode = restaurant.getLocationCode();
                if (locationCode != null) {
                    j11 = j9;
                    j12 = j10;
                    Table.nativeSetString(j11, aVar.p, j12, locationCode, false);
                } else {
                    j11 = j9;
                    j12 = j10;
                    Table.nativeSetNull(j11, aVar.p, j12, false);
                }
                String latitude = restaurant.getLatitude();
                if (latitude != null) {
                    Table.nativeSetString(j11, aVar.q, j12, latitude, false);
                } else {
                    Table.nativeSetNull(j11, aVar.q, j12, false);
                }
                String longitude = restaurant.getLongitude();
                if (longitude != null) {
                    Table.nativeSetString(j11, aVar.r, j12, longitude, false);
                } else {
                    Table.nativeSetNull(j11, aVar.r, j12, false);
                }
                Table.nativeSetBoolean(j11, aVar.s, j12, restaurant.getInsideMap(), false);
                OsList osList4 = new OsList(tableN1.v(j12), aVar.t);
                W<RealmString> images = restaurant.getImages();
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
                String thumbnail = restaurant.getThumbnail();
                if (thumbnail != null) {
                    j15 = j13;
                    j16 = j14;
                    Table.nativeSetString(j15, aVar.u, j16, thumbnail, false);
                } else {
                    j15 = j13;
                    j16 = j14;
                    Table.nativeSetNull(j15, aVar.u, j16, false);
                }
                Table.nativeSetBoolean(j15, aVar.v, j16, restaurant.getSouvenirMedal(), false);
                String note = restaurant.getNote();
                if (note != null) {
                    Table.nativeSetString(j15, aVar.w, j16, note, false);
                } else {
                    Table.nativeSetNull(j15, aVar.w, j16, false);
                }
                OsList osList5 = new OsList(tableN1.v(j16), aVar.x);
                W<RealmString> filters = restaurant.getFilters();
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
                String facilityCode = restaurant.getFacilityCode();
                if (facilityCode != null) {
                    j19 = j17;
                    j20 = j18;
                    Table.nativeSetString(j19, aVar.y, j20, facilityCode, false);
                } else {
                    j19 = j17;
                    j20 = j18;
                    Table.nativeSetNull(j19, aVar.y, j20, false);
                }
                Boolean photoMapFlg = restaurant.getPhotoMapFlg();
                if (photoMapFlg != null) {
                    Table.nativeSetBoolean(j19, aVar.z, j20, photoMapFlg.booleanValue(), false);
                } else {
                    Table.nativeSetNull(j19, aVar.z, j20, false);
                }
                Table.nativeSetBoolean(j19, aVar.A, j20, restaurant.getStandbyPass(), false);
                Table.nativeSetBoolean(j19, aVar.B, j20, restaurant.getPremierAccess(), false);
                Table.nativeSetBoolean(j19, aVar.C, j20, restaurant.getEntryRequest(), false);
                Table.nativeSetBoolean(j19, aVar.D, j20, restaurant.getDummyFacility(), false);
                RestaurantType type = restaurant.getType();
                if (type != null) {
                    Long lValueOf12 = map.get(type);
                    if (lValueOf12 == null) {
                        lValueOf12 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantTypeRealmProxy.kn(m, type, map));
                    }
                    Table.nativeSetLink(j19, aVar.E, j20, lValueOf12.longValue(), false);
                } else {
                    Table.nativeNullifyLink(j19, aVar.E, j20);
                }
                String onlineReservationTypeValue = restaurant.getOnlineReservationTypeValue();
                if (onlineReservationTypeValue != null) {
                    Table.nativeSetString(j19, aVar.F, j20, onlineReservationTypeValue, false);
                } else {
                    Table.nativeSetNull(j19, aVar.F, j20, false);
                }
                String facilityCodeForReservation = restaurant.getFacilityCodeForReservation();
                if (facilityCodeForReservation != null) {
                    Table.nativeSetString(j19, aVar.G, j20, facilityCodeForReservation, false);
                } else {
                    Table.nativeSetNull(j19, aVar.G, j20, false);
                }
                Table.nativeSetBoolean(j19, aVar.H, j20, restaurant.getPrioritySeating(), false);
                Table.nativeSetBoolean(j19, aVar.I, j20, restaurant.getReservation(), false);
                Table.nativeSetBoolean(j19, aVar.J, j20, restaurant.getMobileOrder(), false);
                OsList osList6 = new OsList(tableN1.v(j20), aVar.K);
                W<RestaurantCategory> categories = restaurant.getCategories();
                if (categories == null || categories.size() != osList6.Y()) {
                    j21 = j19;
                    j22 = j20;
                    osList6.K();
                    if (categories != null) {
                        for (RestaurantCategory restaurantCategory : categories) {
                            Long lValueOf13 = map.get(restaurantCategory);
                            if (lValueOf13 == null) {
                                lValueOf13 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantCategoryRealmProxy.jn(m, restaurantCategory, map));
                            }
                            osList6.k(lValueOf13.longValue());
                        }
                    }
                } else {
                    int size6 = categories.size();
                    int i10 = 0;
                    while (i10 < size6) {
                        RestaurantCategory restaurantCategory2 = categories.get(i10);
                        Long lValueOf14 = map.get(restaurantCategory2);
                        if (lValueOf14 == null) {
                            lValueOf14 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantCategoryRealmProxy.jn(m, restaurantCategory2, map));
                        }
                        osList6.V(i10, lValueOf14.longValue());
                        i10++;
                        categories = categories;
                        j19 = j19;
                        j20 = j20;
                    }
                    j21 = j19;
                    j22 = j20;
                }
                ParkOutArea parkOutArea = restaurant.getParkOutArea();
                if (parkOutArea != null) {
                    Long lValueOf15 = map.get(parkOutArea);
                    if (lValueOf15 == null) {
                        lValueOf15 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.in(m, parkOutArea, map));
                    }
                    j23 = j21;
                    j24 = j22;
                    Table.nativeSetLink(j23, aVar.L, j24, lValueOf15.longValue(), false);
                } else {
                    j23 = j21;
                    j24 = j22;
                    Table.nativeNullifyLink(j23, aVar.L, j24);
                }
                OsList osList7 = new OsList(tableN1.v(j24), aVar.M);
                W<RestaurantPrice> prices = restaurant.getPrices();
                if (prices == null || prices.size() != osList7.Y()) {
                    table = tableN1;
                    j25 = j23;
                    j26 = j24;
                    osList7.K();
                    if (prices != null) {
                        for (RestaurantPrice restaurantPrice : prices) {
                            Long lValueOf16 = map.get(restaurantPrice);
                            if (lValueOf16 == null) {
                                lValueOf16 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantPriceRealmProxy.kn(m, restaurantPrice, map));
                            }
                            osList7.k(lValueOf16.longValue());
                        }
                    }
                } else {
                    int size7 = prices.size();
                    int i11 = 0;
                    while (i11 < size7) {
                        RestaurantPrice restaurantPrice2 = prices.get(i11);
                        Long lValueOf17 = map.get(restaurantPrice2);
                        if (lValueOf17 == null) {
                            lValueOf17 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantPriceRealmProxy.kn(m, restaurantPrice2, map));
                        }
                        osList7.V(i11, lValueOf17.longValue());
                        i11++;
                        prices = prices;
                        tableN1 = tableN1;
                        j23 = j23;
                        j24 = j24;
                    }
                    table = tableN1;
                    j25 = j23;
                    j26 = j24;
                }
                String menuUrl = restaurant.getMenuUrl();
                if (menuUrl != null) {
                    nativePtr = j25;
                    j27 = j26;
                    Table.nativeSetString(nativePtr, aVar.N, j27, menuUrl, false);
                } else {
                    nativePtr = j25;
                    j27 = j26;
                    Table.nativeSetNull(nativePtr, aVar.N, j27, false);
                }
                String analyticsName = restaurant.getAnalyticsName();
                if (analyticsName != null) {
                    Table.nativeSetString(nativePtr, aVar.O, j27, analyticsName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.O, j27, false);
                }
                RestaurantConditionV5 condition = restaurant.getCondition();
                if (condition != null) {
                    Long lValueOf18 = map.get(condition);
                    if (lValueOf18 == null) {
                        lValueOf18 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy.sn(m, condition, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.P, j27, lValueOf18.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.P, j27);
                }
                String mapId = restaurant.getMapId();
                if (mapId != null) {
                    Table.nativeSetString(nativePtr, aVar.Q, j27, mapId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.Q, j27, false);
                }
                Table.nativeSetLong(nativePtr, aVar.R, j27, restaurant.getIconRes(), false);
                Table.nativeSetLong(nativePtr, aVar.S, j27, restaurant.getSelectedIconRes(), false);
                String title = restaurant.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.T, j27, title, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.T, j27, false);
                }
                j28 = j29;
                tableN1 = table;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_RestaurantRealmProxy Fn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(Restaurant.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_RestaurantRealmProxy jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_RestaurantRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxy;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x038f  */
    /* JADX WARN: Code duplicated, block: B:103:0x039e  */
    /* JADX WARN: Code duplicated, block: B:104:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:107:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:110:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:111:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:113:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:114:0x03f6  */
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
    /* JADX WARN: Code duplicated, block: B:72:0x029c  */
    /* JADX WARN: Code duplicated, block: B:73:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:75:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:76:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:79:0x0306  */
    /* JADX WARN: Code duplicated, block: B:82:0x0312  */
    /* JADX WARN: Code duplicated, block: B:84:0x0321  */
    /* JADX WARN: Code duplicated, block: B:85:0x0325  */
    /* JADX WARN: Code duplicated, block: B:88:0x0343  */
    /* JADX WARN: Code duplicated, block: B:91:0x0353  */
    /* JADX WARN: Code duplicated, block: B:92:0x0359  */
    /* JADX WARN: Code duplicated, block: B:94:0x0361  */
    /* JADX WARN: Code duplicated, block: B:95:0x0367  */
    /* JADX WARN: Code duplicated, block: B:98:0x0384  */
    static Restaurant Gn(M m, a aVar, Restaurant restaurant, Restaurant restaurant2, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        W<Announcement> announcements;
        int i;
        W<Tag> tags;
        W<Accessibility> accessibilities;
        W<RealmString> images;
        W<RealmString> filters;
        RestaurantType type;
        RestaurantType restaurantType;
        W<RestaurantCategory> categories;
        ParkOutArea parkOutArea;
        ParkOutArea parkOutArea2;
        W<RestaurantPrice> prices;
        RestaurantConditionV5 condition;
        RestaurantConditionV5 restaurantConditionV5;
        W w;
        RestaurantPrice restaurantPrice;
        RestaurantPrice restaurantPrice2;
        W w2;
        int i2;
        RestaurantCategory restaurantCategory;
        RestaurantCategory restaurantCategory2;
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
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(Restaurant.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(restaurant2.getId()));
        osObjectBuilder.n1(aVar.f, restaurant2.getName());
        osObjectBuilder.n1(aVar.g, restaurant2.getNameKana());
        osObjectBuilder.i1(aVar.h, Long.valueOf(restaurant2.getWeight()));
        osObjectBuilder.n1(aVar.i, restaurant2.getParkTypeValue());
        Area area = restaurant2.getArea();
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
            announcements = restaurant2.getAnnouncements();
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
            osObjectBuilder.n1(aVar.l, restaurant2.getSponsor());
            osObjectBuilder.n1(aVar.m, restaurant2.getOverview());
            tags = restaurant2.getTags();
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
            accessibilities = restaurant2.getAccessibilities();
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
            osObjectBuilder.n1(aVar.p, restaurant2.getLocationCode());
            osObjectBuilder.n1(aVar.q, restaurant2.getLatitude());
            osObjectBuilder.n1(aVar.r, restaurant2.getLongitude());
            osObjectBuilder.b1(aVar.s, Boolean.valueOf(restaurant2.getInsideMap()));
            images = restaurant2.getImages();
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
            osObjectBuilder.n1(aVar.u, restaurant2.getThumbnail());
            osObjectBuilder.b1(aVar.v, Boolean.valueOf(restaurant2.getSouvenirMedal()));
            osObjectBuilder.n1(aVar.w, restaurant2.getNote());
            filters = restaurant2.getFilters();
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
            osObjectBuilder.n1(aVar.y, restaurant2.getFacilityCode());
            osObjectBuilder.b1(aVar.z, restaurant2.getPhotoMapFlg());
            osObjectBuilder.b1(aVar.A, Boolean.valueOf(restaurant2.getStandbyPass()));
            osObjectBuilder.b1(aVar.B, Boolean.valueOf(restaurant2.getPremierAccess()));
            osObjectBuilder.b1(aVar.C, Boolean.valueOf(restaurant2.getEntryRequest()));
            osObjectBuilder.b1(aVar.D, Boolean.valueOf(restaurant2.getDummyFacility()));
            type = restaurant2.getType();
            if (type == null) {
                osObjectBuilder.k1(aVar.E);
            } else {
                restaurantType = (RestaurantType) map2.get(type);
                if (restaurantType != null) {
                    osObjectBuilder.l1(aVar.E, restaurantType);
                } else {
                    osObjectBuilder.l1(aVar.E, jp_tokyodisneyresort_portalapp_domain_data_RestaurantTypeRealmProxy.dn(m2, (jp_tokyodisneyresort_portalapp_domain_data_RestaurantTypeRealmProxy.a) m2.Y().h(RestaurantType.class), type, true, map2, set2));
                }
            }
            osObjectBuilder.n1(aVar.F, restaurant2.getOnlineReservationTypeValue());
            osObjectBuilder.n1(aVar.G, restaurant2.getFacilityCodeForReservation());
            osObjectBuilder.b1(aVar.H, Boolean.valueOf(restaurant2.getPrioritySeating()));
            osObjectBuilder.b1(aVar.I, Boolean.valueOf(restaurant2.getReservation()));
            osObjectBuilder.b1(aVar.J, Boolean.valueOf(restaurant2.getMobileOrder()));
            categories = restaurant2.getCategories();
            if (categories != null) {
                w2 = new W();
                for (i2 = 0; i2 < categories.size(); i2++) {
                    restaurantCategory = categories.get(i2);
                    restaurantCategory2 = (RestaurantCategory) map2.get(restaurantCategory);
                    if (restaurantCategory2 != null) {
                        w2.add(restaurantCategory2);
                    } else {
                        w2.add(jp_tokyodisneyresort_portalapp_domain_data_RestaurantCategoryRealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_RestaurantCategoryRealmProxy.a) m2.Y().h(RestaurantCategory.class), restaurantCategory, true, map2, set2));
                    }
                }
                osObjectBuilder.m1(aVar.K, w2);
            } else {
                osObjectBuilder.m1(aVar.K, new W());
            }
            parkOutArea = restaurant2.getParkOutArea();
            if (parkOutArea == null) {
                osObjectBuilder.k1(aVar.L);
            } else {
                parkOutArea2 = (ParkOutArea) map2.get(parkOutArea);
                if (parkOutArea2 != null) {
                    osObjectBuilder.l1(aVar.L, parkOutArea2);
                } else {
                    osObjectBuilder.l1(aVar.L, jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.a) m2.Y().h(ParkOutArea.class), parkOutArea, true, map2, set2));
                }
            }
            prices = restaurant2.getPrices();
            if (prices != null) {
                w = new W();
                for (i = 0; i < prices.size(); i++) {
                    restaurantPrice = prices.get(i);
                    restaurantPrice2 = (RestaurantPrice) map2.get(restaurantPrice);
                    if (restaurantPrice2 != null) {
                        w.add(restaurantPrice2);
                    } else {
                        w.add(jp_tokyodisneyresort_portalapp_domain_data_RestaurantPriceRealmProxy.dn(m2, (jp_tokyodisneyresort_portalapp_domain_data_RestaurantPriceRealmProxy.a) m2.Y().h(RestaurantPrice.class), restaurantPrice, true, map2, set2));
                    }
                }
                osObjectBuilder.m1(aVar.M, w);
            } else {
                osObjectBuilder.m1(aVar.M, new W());
            }
            osObjectBuilder.n1(aVar.N, restaurant2.getMenuUrl());
            osObjectBuilder.n1(aVar.O, restaurant2.getAnalyticsName());
            condition = restaurant2.getCondition();
            if (condition == null) {
                osObjectBuilder.k1(aVar.P);
            } else {
                restaurantConditionV5 = (RestaurantConditionV5) map2.get(condition);
                if (restaurantConditionV5 != null) {
                    osObjectBuilder.l1(aVar.P, restaurantConditionV5);
                } else {
                    osObjectBuilder.l1(aVar.P, jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy.ln(m2, (jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy.a) m2.Y().h(RestaurantConditionV5.class), condition, true, map2, set2));
                }
            }
            osObjectBuilder.n1(aVar.Q, restaurant2.getMapId());
            osObjectBuilder.h1(aVar.R, Integer.valueOf(restaurant2.getIconRes()));
            osObjectBuilder.h1(aVar.S, Integer.valueOf(restaurant2.getSelectedIconRes()));
            osObjectBuilder.n1(aVar.T, restaurant2.getTitle());
            osObjectBuilder.p1();
            return restaurant;
        }
        osObjectBuilder.k1(aVar.j);
        m2 = m;
        map2 = map;
        set2 = set;
        announcements = restaurant2.getAnnouncements();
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
        osObjectBuilder.n1(aVar.l, restaurant2.getSponsor());
        osObjectBuilder.n1(aVar.m, restaurant2.getOverview());
        tags = restaurant2.getTags();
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
        accessibilities = restaurant2.getAccessibilities();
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
        osObjectBuilder.n1(aVar.p, restaurant2.getLocationCode());
        osObjectBuilder.n1(aVar.q, restaurant2.getLatitude());
        osObjectBuilder.n1(aVar.r, restaurant2.getLongitude());
        osObjectBuilder.b1(aVar.s, Boolean.valueOf(restaurant2.getInsideMap()));
        images = restaurant2.getImages();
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
        osObjectBuilder.n1(aVar.u, restaurant2.getThumbnail());
        osObjectBuilder.b1(aVar.v, Boolean.valueOf(restaurant2.getSouvenirMedal()));
        osObjectBuilder.n1(aVar.w, restaurant2.getNote());
        filters = restaurant2.getFilters();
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
        osObjectBuilder.n1(aVar.y, restaurant2.getFacilityCode());
        osObjectBuilder.b1(aVar.z, restaurant2.getPhotoMapFlg());
        osObjectBuilder.b1(aVar.A, Boolean.valueOf(restaurant2.getStandbyPass()));
        osObjectBuilder.b1(aVar.B, Boolean.valueOf(restaurant2.getPremierAccess()));
        osObjectBuilder.b1(aVar.C, Boolean.valueOf(restaurant2.getEntryRequest()));
        osObjectBuilder.b1(aVar.D, Boolean.valueOf(restaurant2.getDummyFacility()));
        type = restaurant2.getType();
        if (type == null) {
            osObjectBuilder.k1(aVar.E);
        } else {
            restaurantType = (RestaurantType) map2.get(type);
            if (restaurantType != null) {
                osObjectBuilder.l1(aVar.E, restaurantType);
            } else {
                osObjectBuilder.l1(aVar.E, jp_tokyodisneyresort_portalapp_domain_data_RestaurantTypeRealmProxy.dn(m2, (jp_tokyodisneyresort_portalapp_domain_data_RestaurantTypeRealmProxy.a) m2.Y().h(RestaurantType.class), type, true, map2, set2));
            }
        }
        osObjectBuilder.n1(aVar.F, restaurant2.getOnlineReservationTypeValue());
        osObjectBuilder.n1(aVar.G, restaurant2.getFacilityCodeForReservation());
        osObjectBuilder.b1(aVar.H, Boolean.valueOf(restaurant2.getPrioritySeating()));
        osObjectBuilder.b1(aVar.I, Boolean.valueOf(restaurant2.getReservation()));
        osObjectBuilder.b1(aVar.J, Boolean.valueOf(restaurant2.getMobileOrder()));
        categories = restaurant2.getCategories();
        if (categories != null) {
            w2 = new W();
            while (i2 < categories.size()) {
                restaurantCategory = categories.get(i2);
                restaurantCategory2 = (RestaurantCategory) map2.get(restaurantCategory);
                if (restaurantCategory2 != null) {
                    w2.add(restaurantCategory2);
                } else {
                    w2.add(jp_tokyodisneyresort_portalapp_domain_data_RestaurantCategoryRealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_RestaurantCategoryRealmProxy.a) m2.Y().h(RestaurantCategory.class), restaurantCategory, true, map2, set2));
                }
            }
            osObjectBuilder.m1(aVar.K, w2);
        } else {
            osObjectBuilder.m1(aVar.K, new W());
        }
        parkOutArea = restaurant2.getParkOutArea();
        if (parkOutArea == null) {
            osObjectBuilder.k1(aVar.L);
        } else {
            parkOutArea2 = (ParkOutArea) map2.get(parkOutArea);
            if (parkOutArea2 != null) {
                osObjectBuilder.l1(aVar.L, parkOutArea2);
            } else {
                osObjectBuilder.l1(aVar.L, jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.a) m2.Y().h(ParkOutArea.class), parkOutArea, true, map2, set2));
            }
        }
        prices = restaurant2.getPrices();
        if (prices != null) {
            w = new W();
            while (i < prices.size()) {
                restaurantPrice = prices.get(i);
                restaurantPrice2 = (RestaurantPrice) map2.get(restaurantPrice);
                if (restaurantPrice2 != null) {
                    w.add(restaurantPrice2);
                } else {
                    w.add(jp_tokyodisneyresort_portalapp_domain_data_RestaurantPriceRealmProxy.dn(m2, (jp_tokyodisneyresort_portalapp_domain_data_RestaurantPriceRealmProxy.a) m2.Y().h(RestaurantPrice.class), restaurantPrice, true, map2, set2));
                }
            }
            osObjectBuilder.m1(aVar.M, w);
        } else {
            osObjectBuilder.m1(aVar.M, new W());
        }
        osObjectBuilder.n1(aVar.N, restaurant2.getMenuUrl());
        osObjectBuilder.n1(aVar.O, restaurant2.getAnalyticsName());
        condition = restaurant2.getCondition();
        if (condition == null) {
            osObjectBuilder.k1(aVar.P);
        } else {
            restaurantConditionV5 = (RestaurantConditionV5) map2.get(condition);
            if (restaurantConditionV5 != null) {
                osObjectBuilder.l1(aVar.P, restaurantConditionV5);
            } else {
                osObjectBuilder.l1(aVar.P, jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy.ln(m2, (jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy.a) m2.Y().h(RestaurantConditionV5.class), condition, true, map2, set2));
            }
        }
        osObjectBuilder.n1(aVar.Q, restaurant2.getMapId());
        osObjectBuilder.h1(aVar.R, Integer.valueOf(restaurant2.getIconRes()));
        osObjectBuilder.h1(aVar.S, Integer.valueOf(restaurant2.getSelectedIconRes()));
        osObjectBuilder.n1(aVar.T, restaurant2.getTitle());
        osObjectBuilder.p1();
        return restaurant;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:102:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:104:0x03af  */
    /* JADX WARN: Code duplicated, block: B:106:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:16:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:19:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:21:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:22:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:26:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:29:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:31:0x0200  */
    /* JADX WARN: Code duplicated, block: B:32:0x0204  */
    /* JADX WARN: Code duplicated, block: B:36:0x0220  */
    /* JADX WARN: Code duplicated, block: B:39:0x022e  */
    /* JADX WARN: Code duplicated, block: B:41:0x023d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0241  */
    /* JADX WARN: Code duplicated, block: B:46:0x025f  */
    /* JADX WARN: Code duplicated, block: B:49:0x026d  */
    /* JADX WARN: Code duplicated, block: B:51:0x027c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0280  */
    /* JADX WARN: Code duplicated, block: B:56:0x029a  */
    /* JADX WARN: Code duplicated, block: B:59:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:61:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:62:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:66:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:67:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:69:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:70:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:73:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:76:0x030d  */
    /* JADX WARN: Code duplicated, block: B:78:0x031c  */
    /* JADX WARN: Code duplicated, block: B:79:0x0320  */
    /* JADX WARN: Code duplicated, block: B:83:0x033c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0340  */
    /* JADX WARN: Code duplicated, block: B:86:0x0348  */
    /* JADX WARN: Code duplicated, block: B:87:0x034c  */
    /* JADX WARN: Code duplicated, block: B:90:0x0366  */
    /* JADX WARN: Code duplicated, block: B:93:0x0373  */
    /* JADX WARN: Code duplicated, block: B:95:0x0382  */
    /* JADX WARN: Code duplicated, block: B:96:0x0386  */
    public static Restaurant vn(M m, a aVar, Restaurant restaurant, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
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
        RestaurantType type;
        RestaurantType restaurantType;
        W<RestaurantCategory> categories;
        ParkOutArea parkOutArea;
        ParkOutArea parkOutArea2;
        W<RestaurantPrice> prices;
        RestaurantConditionV5 condition;
        RestaurantConditionV5 restaurantConditionV5;
        W<RestaurantPrice> prices2;
        RestaurantPrice restaurantPrice;
        RestaurantPrice restaurantPrice2;
        W<RestaurantCategory> categories2;
        int i2;
        RestaurantCategory restaurantCategory;
        RestaurantCategory restaurantCategory2;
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
        io.realm.internal.o oVar = map.get(restaurant);
        if (oVar != null) {
            return (Restaurant) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(Restaurant.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(restaurant.getId()));
        osObjectBuilder.n1(aVar.f, restaurant.getName());
        osObjectBuilder.n1(aVar.g, restaurant.getNameKana());
        osObjectBuilder.i1(aVar.h, Long.valueOf(restaurant.getWeight()));
        osObjectBuilder.n1(aVar.i, restaurant.getParkTypeValue());
        osObjectBuilder.n1(aVar.l, restaurant.getSponsor());
        osObjectBuilder.n1(aVar.m, restaurant.getOverview());
        osObjectBuilder.n1(aVar.p, restaurant.getLocationCode());
        osObjectBuilder.n1(aVar.q, restaurant.getLatitude());
        osObjectBuilder.n1(aVar.r, restaurant.getLongitude());
        osObjectBuilder.b1(aVar.s, Boolean.valueOf(restaurant.getInsideMap()));
        osObjectBuilder.n1(aVar.u, restaurant.getThumbnail());
        osObjectBuilder.b1(aVar.v, Boolean.valueOf(restaurant.getSouvenirMedal()));
        osObjectBuilder.n1(aVar.w, restaurant.getNote());
        osObjectBuilder.n1(aVar.y, restaurant.getFacilityCode());
        osObjectBuilder.b1(aVar.z, restaurant.getPhotoMapFlg());
        osObjectBuilder.b1(aVar.A, Boolean.valueOf(restaurant.getStandbyPass()));
        osObjectBuilder.b1(aVar.B, Boolean.valueOf(restaurant.getPremierAccess()));
        osObjectBuilder.b1(aVar.C, Boolean.valueOf(restaurant.getEntryRequest()));
        osObjectBuilder.b1(aVar.D, Boolean.valueOf(restaurant.getDummyFacility()));
        osObjectBuilder.n1(aVar.F, restaurant.getOnlineReservationTypeValue());
        osObjectBuilder.n1(aVar.G, restaurant.getFacilityCodeForReservation());
        osObjectBuilder.b1(aVar.H, Boolean.valueOf(restaurant.getPrioritySeating()));
        osObjectBuilder.b1(aVar.I, Boolean.valueOf(restaurant.getReservation()));
        osObjectBuilder.b1(aVar.J, Boolean.valueOf(restaurant.getMobileOrder()));
        osObjectBuilder.n1(aVar.N, restaurant.getMenuUrl());
        osObjectBuilder.n1(aVar.O, restaurant.getAnalyticsName());
        osObjectBuilder.n1(aVar.Q, restaurant.getMapId());
        osObjectBuilder.h1(aVar.R, Integer.valueOf(restaurant.getIconRes()));
        osObjectBuilder.h1(aVar.S, Integer.valueOf(restaurant.getSelectedIconRes()));
        osObjectBuilder.n1(aVar.T, restaurant.getTitle());
        jp_tokyodisneyresort_portalapp_domain_data_RestaurantRealmProxy jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn = Fn(m, osObjectBuilder.o1());
        map.put(restaurant, jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn);
        Area area = restaurant.getArea();
        if (area != null) {
            Area area2 = (Area) map.get(area);
            if (area2 != null) {
                jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn.P(area2);
            } else {
                m2 = m;
                z2 = z;
                Map map3 = map;
                set2 = set;
                jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn.P(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.a) m.Y().h(Area.class), area, z2, map3, set2));
                map2 = map3;
            }
            announcements = restaurant.getAnnouncements();
            if (announcements != null) {
                announcements2 = jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn.getAnnouncements();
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
            tags = restaurant.getTags();
            if (tags != null) {
                tags2 = jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn.getTags();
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
            accessibilities = restaurant.getAccessibilities();
            if (accessibilities != null) {
                accessibilities2 = jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn.getAccessibilities();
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
            images = restaurant.getImages();
            if (images != null) {
                images2 = jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn.getImages();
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
            filters = restaurant.getFilters();
            if (filters != null) {
                filters2 = jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn.getFilters();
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
            type = restaurant.getType();
            if (type == null) {
                jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn.Ca(null);
            } else {
                restaurantType = (RestaurantType) map2.get(type);
                if (restaurantType != null) {
                    jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn.Ca(restaurantType);
                } else {
                    jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn.Ca(jp_tokyodisneyresort_portalapp_domain_data_RestaurantTypeRealmProxy.dn(m2, (jp_tokyodisneyresort_portalapp_domain_data_RestaurantTypeRealmProxy.a) m2.Y().h(RestaurantType.class), type, z2, map2, set2));
                }
            }
            categories = restaurant.getCategories();
            if (categories != null) {
                categories2 = jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn.getCategories();
                categories2.clear();
                for (i2 = 0; i2 < categories.size(); i2++) {
                    restaurantCategory = categories.get(i2);
                    restaurantCategory2 = (RestaurantCategory) map2.get(restaurantCategory);
                    if (restaurantCategory2 != null) {
                        categories2.add(restaurantCategory2);
                    } else {
                        categories2.add(jp_tokyodisneyresort_portalapp_domain_data_RestaurantCategoryRealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_RestaurantCategoryRealmProxy.a) m2.Y().h(RestaurantCategory.class), restaurantCategory, z2, map2, set2));
                    }
                }
            }
            parkOutArea = restaurant.getParkOutArea();
            if (parkOutArea == null) {
                jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn.q3(null);
            } else {
                parkOutArea2 = (ParkOutArea) map2.get(parkOutArea);
                if (parkOutArea2 != null) {
                    jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn.q3(parkOutArea2);
                } else {
                    jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn.q3(jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.a) m2.Y().h(ParkOutArea.class), parkOutArea, z2, map2, set2));
                }
            }
            prices = restaurant.getPrices();
            if (prices != null) {
                prices2 = jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn.getPrices();
                prices2.clear();
                for (i = 0; i < prices.size(); i++) {
                    restaurantPrice = prices.get(i);
                    restaurantPrice2 = (RestaurantPrice) map2.get(restaurantPrice);
                    if (restaurantPrice2 != null) {
                        prices2.add(restaurantPrice2);
                    } else {
                        prices2.add(jp_tokyodisneyresort_portalapp_domain_data_RestaurantPriceRealmProxy.dn(m2, (jp_tokyodisneyresort_portalapp_domain_data_RestaurantPriceRealmProxy.a) m2.Y().h(RestaurantPrice.class), restaurantPrice, z2, map2, set2));
                    }
                }
            }
            condition = restaurant.getCondition();
            if (condition == null) {
                jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn.s9(null);
                return jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn;
            }
            restaurantConditionV5 = (RestaurantConditionV5) map2.get(condition);
            if (restaurantConditionV5 != null) {
                jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn.s9(restaurantConditionV5);
                return jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn;
            }
            jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn.s9(jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy.ln(m2, (jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy.a) m2.Y().h(RestaurantConditionV5.class), condition, z2, map2, set2));
            return jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn.P(null);
        m2 = m;
        z2 = z;
        map2 = map;
        set2 = set;
        announcements = restaurant.getAnnouncements();
        if (announcements != null) {
            announcements2 = jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn.getAnnouncements();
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
        tags = restaurant.getTags();
        if (tags != null) {
            tags2 = jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn.getTags();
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
        accessibilities = restaurant.getAccessibilities();
        if (accessibilities != null) {
            accessibilities2 = jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn.getAccessibilities();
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
        images = restaurant.getImages();
        if (images != null) {
            images2 = jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn.getImages();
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
        filters = restaurant.getFilters();
        if (filters != null) {
            filters2 = jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn.getFilters();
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
        type = restaurant.getType();
        if (type == null) {
            jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn.Ca(null);
        } else {
            restaurantType = (RestaurantType) map2.get(type);
            if (restaurantType != null) {
                jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn.Ca(restaurantType);
            } else {
                jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn.Ca(jp_tokyodisneyresort_portalapp_domain_data_RestaurantTypeRealmProxy.dn(m2, (jp_tokyodisneyresort_portalapp_domain_data_RestaurantTypeRealmProxy.a) m2.Y().h(RestaurantType.class), type, z2, map2, set2));
            }
        }
        categories = restaurant.getCategories();
        if (categories != null) {
            categories2 = jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn.getCategories();
            categories2.clear();
            while (i2 < categories.size()) {
                restaurantCategory = categories.get(i2);
                restaurantCategory2 = (RestaurantCategory) map2.get(restaurantCategory);
                if (restaurantCategory2 != null) {
                    categories2.add(restaurantCategory2);
                } else {
                    categories2.add(jp_tokyodisneyresort_portalapp_domain_data_RestaurantCategoryRealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_RestaurantCategoryRealmProxy.a) m2.Y().h(RestaurantCategory.class), restaurantCategory, z2, map2, set2));
                }
            }
        }
        parkOutArea = restaurant.getParkOutArea();
        if (parkOutArea == null) {
            jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn.q3(null);
        } else {
            parkOutArea2 = (ParkOutArea) map2.get(parkOutArea);
            if (parkOutArea2 != null) {
                jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn.q3(parkOutArea2);
            } else {
                jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn.q3(jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.a) m2.Y().h(ParkOutArea.class), parkOutArea, z2, map2, set2));
            }
        }
        prices = restaurant.getPrices();
        if (prices != null) {
            prices2 = jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn.getPrices();
            prices2.clear();
            while (i < prices.size()) {
                restaurantPrice = prices.get(i);
                restaurantPrice2 = (RestaurantPrice) map2.get(restaurantPrice);
                if (restaurantPrice2 != null) {
                    prices2.add(restaurantPrice2);
                } else {
                    prices2.add(jp_tokyodisneyresort_portalapp_domain_data_RestaurantPriceRealmProxy.dn(m2, (jp_tokyodisneyresort_portalapp_domain_data_RestaurantPriceRealmProxy.a) m2.Y().h(RestaurantPrice.class), restaurantPrice, z2, map2, set2));
                }
            }
        }
        condition = restaurant.getCondition();
        if (condition == null) {
            jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn.s9(null);
            return jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn;
        }
        restaurantConditionV5 = (RestaurantConditionV5) map2.get(condition);
        if (restaurantConditionV5 != null) {
            jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn.s9(restaurantConditionV5);
            return jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn.s9(jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy.ln(m2, (jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy.a) m2.Y().h(RestaurantConditionV5.class), condition, z2, map2, set2));
        return jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxyFn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Restaurant wn(M m, a aVar, Restaurant restaurant, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((restaurant instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restaurant)) {
            io.realm.internal.o oVar = (io.realm.internal.o) restaurant;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return restaurant;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(restaurant);
        if (oVar2 != null) {
            return (Restaurant) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_RestaurantRealmProxy jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxy = null;
        if (z) {
            Table tableN1 = m.n1(Restaurant.class);
            long jG = tableN1.g(aVar.e, restaurant.getId());
            if (jG == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jG), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_RestaurantRealmProxy();
                    map.put(restaurant, jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxy);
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
        return z2 ? Gn(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_restaurantrealmproxy, restaurant, map, set) : vn(m, aVar, restaurant, z, map, set);
    }

    public static a xn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Restaurant yn(Restaurant restaurant, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        Restaurant restaurant2;
        if (i > i2 || restaurant == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(restaurant);
        if (aVar == null) {
            restaurant2 = new Restaurant();
            map.put(restaurant, new io.realm.internal.o.a<>(i, restaurant2));
        } else {
            if (i >= aVar.a) {
                return (Restaurant) aVar.b;
            }
            Restaurant restaurant3 = (Restaurant) aVar.b;
            aVar.a = i;
            restaurant2 = restaurant3;
        }
        restaurant2.d(restaurant.getId());
        restaurant2.b(restaurant.getName());
        restaurant2.R(restaurant.getNameKana());
        restaurant2.h(restaurant.getWeight());
        restaurant2.l(restaurant.getParkTypeValue());
        int i3 = i + 1;
        restaurant2.P(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.en(restaurant.getArea(), i3, i2, map));
        if (i == i2) {
            restaurant2.D0(null);
        } else {
            W<Announcement> announcements = restaurant.getAnnouncements();
            W<Announcement> w = new W<>();
            restaurant2.D0(w);
            int size = announcements.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.dn(announcements.get(i4), i3, i2, map));
            }
        }
        restaurant2.X(restaurant.getSponsor());
        restaurant2.J0(restaurant.getOverview());
        if (i == i2) {
            restaurant2.z0(null);
        } else {
            W<Tag> tags = restaurant.getTags();
            W<Tag> w2 = new W<>();
            restaurant2.z0(w2);
            int size2 = tags.size();
            for (int i9 = 0; i9 < size2; i9++) {
                w2.add(jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.cn(tags.get(i9), i3, i2, map));
            }
        }
        if (i == i2) {
            restaurant2.L0(null);
        } else {
            W<Accessibility> accessibilities = restaurant.getAccessibilities();
            W<Accessibility> w3 = new W<>();
            restaurant2.L0(w3);
            int size3 = accessibilities.size();
            for (int i10 = 0; i10 < size3; i10++) {
                w3.add(jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.dn(accessibilities.get(i10), i3, i2, map));
            }
        }
        restaurant2.M0(restaurant.getLocationCode());
        restaurant2.p(restaurant.getLatitude());
        restaurant2.o(restaurant.getLongitude());
        restaurant2.t(restaurant.getInsideMap());
        if (i == i2) {
            restaurant2.U(null);
        } else {
            W<RealmString> images = restaurant.getImages();
            W<RealmString> w8 = new W<>();
            restaurant2.U(w8);
            int size4 = images.size();
            for (int i11 = 0; i11 < size4; i11++) {
                w8.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(images.get(i11), i3, i2, map));
            }
        }
        restaurant2.S(restaurant.getThumbnail());
        restaurant2.r0(restaurant.getSouvenirMedal());
        restaurant2.e0(restaurant.getNote());
        if (i == i2) {
            restaurant2.m0(null);
        } else {
            W<RealmString> filters = restaurant.getFilters();
            W<RealmString> w9 = new W<>();
            restaurant2.m0(w9);
            int size5 = filters.size();
            for (int i12 = 0; i12 < size5; i12++) {
                w9.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(filters.get(i12), i3, i2, map));
            }
        }
        restaurant2.g(restaurant.getFacilityCode());
        restaurant2.T0(restaurant.getPhotoMapFlg());
        restaurant2.S0(restaurant.getStandbyPass());
        restaurant2.I0(restaurant.getPremierAccess());
        restaurant2.b0(restaurant.getEntryRequest());
        restaurant2.y0(restaurant.getDummyFacility());
        restaurant2.Ca(jp_tokyodisneyresort_portalapp_domain_data_RestaurantTypeRealmProxy.fn(restaurant.getType(), i3, i2, map));
        restaurant2.B2(restaurant.getOnlineReservationTypeValue());
        restaurant2.J2(restaurant.getFacilityCodeForReservation());
        restaurant2.Gl(restaurant.getPrioritySeating());
        restaurant2.N2(restaurant.getReservation());
        restaurant2.Pj(restaurant.getMobileOrder());
        if (i == i2) {
            restaurant2.J1(null);
        } else {
            W<RestaurantCategory> categories = restaurant.getCategories();
            W<RestaurantCategory> w10 = new W<>();
            restaurant2.J1(w10);
            int size6 = categories.size();
            for (int i13 = 0; i13 < size6; i13++) {
                w10.add(jp_tokyodisneyresort_portalapp_domain_data_RestaurantCategoryRealmProxy.en(categories.get(i13), i3, i2, map));
            }
        }
        restaurant2.q3(jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.dn(restaurant.getParkOutArea(), i3, i2, map));
        if (i == i2) {
            restaurant2.M5(null);
        } else {
            W<RestaurantPrice> prices = restaurant.getPrices();
            W<RestaurantPrice> w11 = new W<>();
            restaurant2.M5(w11);
            int size7 = prices.size();
            for (int i14 = 0; i14 < size7; i14++) {
                w11.add(jp_tokyodisneyresort_portalapp_domain_data_RestaurantPriceRealmProxy.fn(prices.get(i14), i3, i2, map));
            }
        }
        restaurant2.Fa(restaurant.getMenuUrl());
        restaurant2.q(restaurant.getAnalyticsName());
        restaurant2.s9(jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxy.nn(restaurant.getCondition(), i3, i2, map));
        restaurant2.z(restaurant.getMapId());
        restaurant2.y(restaurant.getIconRes());
        restaurant2.x(restaurant.getSelectedIconRes());
        restaurant2.i(restaurant.getTitle());
        return restaurant2;
    }

    private static OsObjectSchemaInfo zn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "Restaurant", false, 42, 0);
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
        bVar.a("", "type", realmFieldType3, "RestaurantType");
        bVar.b("", "onlineReservationTypeValue", realmFieldType2, false, false, false);
        bVar.b("", "facilityCodeForReservation", realmFieldType2, false, false, false);
        bVar.b("", "prioritySeating", realmFieldType5, false, false, true);
        bVar.b("", "reservation", realmFieldType5, false, false, true);
        bVar.b("", "mobileOrder", realmFieldType5, false, false, true);
        bVar.a("", "categories", realmFieldType4, "RestaurantCategory");
        bVar.a("", "parkOutArea", realmFieldType3, "ParkOutArea");
        bVar.a("", "prices", realmFieldType4, "RestaurantPrice");
        bVar.b("", "menuUrl", realmFieldType2, false, false, false);
        bVar.b("", "analyticsName", realmFieldType2, false, false, true);
        bVar.a("", "condition", realmFieldType3, "RestaurantConditionV5");
        bVar.b("", "mapId", realmFieldType2, false, false, true);
        bVar.b("", "iconRes", realmFieldType, false, false, true);
        bVar.b("", "selectedIconRes", realmFieldType, false, false, true);
        bVar.b("", "title", realmFieldType2, false, false, true);
        return bVar.d();
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void B2(String str) {
        if (!this.R.g()) {
            this.R.e().i();
            if (str == null) {
                this.R.f().n(this.Q.F);
                return;
            } else {
                this.R.f().a(this.Q.F, str);
                return;
            }
        }
        if (this.R.c()) {
            io.realm.internal.q qVarF = this.R.f();
            if (str == null) {
                qVarF.b().N(this.Q.F, qVarF.T(), true);
            } else {
                qVarF.b().O(this.Q.F, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: C */
    public String getMapId() {
        this.R.e().i();
        return this.R.f().O(this.Q.Q);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: C0 */
    public W<Tag> getTags() {
        this.R.e().i();
        W<Tag> w = this.T;
        if (w != null) {
            return w;
        }
        W<Tag> w2 = new W<>(Tag.class, this.R.f().G(this.Q.n), this.R.e());
        this.T = w2;
        return w2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void Ca(RestaurantType restaurantType) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.R.e();
        if (!this.R.g()) {
            this.R.e().i();
            if (restaurantType == 0) {
                this.R.f().J(this.Q.E);
                return;
            } else {
                this.R.b(restaurantType);
                this.R.f().i(this.Q.E, ((io.realm.internal.o) restaurantType).wd().f().T());
                return;
            }
        }
        if (this.R.c()) {
            if (this.R.d().contains("type")) {
                abstractC1490c0 = restaurantType;
                return;
            }
            if (restaurantType != 0) {
                boolean zWm = AbstractC1490c0.Wm(restaurantType);
                abstractC1490c0 = restaurantType;
                if (!zWm) {
                    abstractC1490c0 = (RestaurantType) m.b1(restaurantType, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.R.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.Q.E);
            } else {
                this.R.b(abstractC1490c0);
                qVarF.b().L(this.Q.E, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: D */
    public int getSelectedIconRes() {
        this.R.e().i();
        return (int) this.R.f().E(this.Q.S);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void D0(W<Announcement> w) {
        int i = 0;
        if (this.R.g()) {
            if (!this.R.c() || this.R.d().contains("announcements")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.R.e();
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
        this.R.e().i();
        OsList osListG = this.R.f().G(this.Q.k);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (Announcement) w.get(i);
                this.R.b(z);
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
            this.R.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void Fa(String str) {
        if (!this.R.g()) {
            this.R.e().i();
            if (str == null) {
                this.R.f().n(this.Q.N);
                return;
            } else {
                this.R.f().a(this.Q.N, str);
                return;
            }
        }
        if (this.R.c()) {
            io.realm.internal.q qVarF = this.R.f();
            if (str == null) {
                qVarF.b().N(this.Q.N, qVarF.T(), true);
            } else {
                qVarF.b().O(this.Q.N, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: G1 */
    public RestaurantConditionV5 getCondition() {
        this.R.e().i();
        if (this.R.f().N(this.Q.P)) {
            return null;
        }
        return (RestaurantConditionV5) this.R.e().Q(RestaurantConditionV5.class, this.R.f().q(this.Q.P), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void Gl(boolean z) {
        if (!this.R.g()) {
            this.R.e().i();
            this.R.f().x(this.Q.H, z);
        } else if (this.R.c()) {
            io.realm.internal.q qVarF = this.R.f();
            qVarF.b().I(this.Q.H, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: H0 */
    public String getOverview() {
        this.R.e().i();
        return this.R.f().O(this.Q.m);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void I0(boolean z) {
        if (!this.R.g()) {
            this.R.e().i();
            this.R.f().x(this.Q.B, z);
        } else if (this.R.c()) {
            io.realm.internal.q qVarF = this.R.f();
            qVarF.b().I(this.Q.B, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void J0(String str) {
        if (!this.R.g()) {
            this.R.e().i();
            if (str == null) {
                this.R.f().n(this.Q.m);
                return;
            } else {
                this.R.f().a(this.Q.m, str);
                return;
            }
        }
        if (this.R.c()) {
            io.realm.internal.q qVarF = this.R.f();
            if (str == null) {
                qVarF.b().N(this.Q.m, qVarF.T(), true);
            } else {
                qVarF.b().O(this.Q.m, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void J1(W<RestaurantCategory> w) {
        int i = 0;
        if (this.R.g()) {
            if (!this.R.c() || this.R.d().contains("categories")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.R.e();
                W<RestaurantCategory> w2 = new W<>();
                for (RestaurantCategory restaurantCategory : w) {
                    if (restaurantCategory == null || AbstractC1490c0.Wm(restaurantCategory)) {
                        w2.add(restaurantCategory);
                    } else {
                        w2.add((RestaurantCategory) m.b1(restaurantCategory, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.R.e().i();
        OsList osListG = this.R.f().G(this.Q.K);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RestaurantCategory) w.get(i);
                this.R.b(z);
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
            Z z2 = (RestaurantCategory) w.get(i);
            this.R.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void J2(String str) {
        if (!this.R.g()) {
            this.R.e().i();
            if (str == null) {
                this.R.f().n(this.Q.G);
                return;
            } else {
                this.R.f().a(this.Q.G, str);
                return;
            }
        }
        if (this.R.c()) {
            io.realm.internal.q qVarF = this.R.f();
            if (str == null) {
                qVarF.b().N(this.Q.G, qVarF.T(), true);
            } else {
                qVarF.b().O(this.Q.G, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.R != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.Q = (a) dVar.c();
        J<Restaurant> j = new J<>(this);
        this.R = j;
        j.m(dVar.e());
        this.R.n(dVar.f());
        this.R.j(dVar.b());
        this.R.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void L0(W<Accessibility> w) {
        int i = 0;
        if (this.R.g()) {
            if (!this.R.c() || this.R.d().contains("accessibilities")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.R.e();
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
        this.R.e().i();
        OsList osListG = this.R.f().G(this.Q.o);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (Accessibility) w.get(i);
                this.R.b(z);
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
            this.R.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: M */
    public Area getArea() {
        this.R.e().i();
        if (this.R.f().N(this.Q.j)) {
            return null;
        }
        return (Area) this.R.e().Q(Area.class, this.R.f().q(this.Q.j), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void M0(String str) {
        if (!this.R.g()) {
            this.R.e().i();
            if (str == null) {
                this.R.f().n(this.Q.p);
                return;
            } else {
                this.R.f().a(this.Q.p, str);
                return;
            }
        }
        if (this.R.c()) {
            io.realm.internal.q qVarF = this.R.f();
            if (str == null) {
                qVarF.b().N(this.Q.p, qVarF.T(), true);
            } else {
                qVarF.b().O(this.Q.p, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void M5(W<RestaurantPrice> w) {
        int i = 0;
        if (this.R.g()) {
            if (!this.R.c() || this.R.d().contains("prices")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.R.e();
                W<RestaurantPrice> w2 = new W<>();
                for (RestaurantPrice restaurantPrice : w) {
                    if (restaurantPrice == null || AbstractC1490c0.Wm(restaurantPrice)) {
                        w2.add(restaurantPrice);
                    } else {
                        w2.add((RestaurantPrice) m.Z0(restaurantPrice, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.R.e().i();
        OsList osListG = this.R.f().G(this.Q.M);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RestaurantPrice) w.get(i);
                this.R.b(z);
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
            Z z2 = (RestaurantPrice) w.get(i);
            this.R.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: N0 */
    public W<Accessibility> getAccessibilities() {
        this.R.e().i();
        W<Accessibility> w = this.U;
        if (w != null) {
            return w;
        }
        W<Accessibility> w2 = new W<>(Accessibility.class, this.R.f().G(this.Q.o), this.R.e());
        this.U = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void N2(boolean z) {
        if (!this.R.g()) {
            this.R.e().i();
            this.R.f().x(this.Q.I, z);
        } else if (this.R.c()) {
            io.realm.internal.q qVarF = this.R.f();
            qVarF.b().I(this.Q.I, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: O */
    public String getThumbnail() {
        this.R.e().i();
        return this.R.f().O(this.Q.u);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: O0 */
    public Boolean getPhotoMapFlg() {
        this.R.e().i();
        if (this.R.f().k(this.Q.z)) {
            return null;
        }
        return Boolean.valueOf(this.R.f().D(this.Q.z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void P(Area area) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.R.e();
        if (!this.R.g()) {
            this.R.e().i();
            if (area == 0) {
                this.R.f().J(this.Q.j);
                return;
            } else {
                this.R.b(area);
                this.R.f().i(this.Q.j, ((io.realm.internal.o) area).wd().f().T());
                return;
            }
        }
        if (this.R.c()) {
            if (this.R.d().contains("area")) {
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
            io.realm.internal.q qVarF = this.R.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.Q.j);
            } else {
                this.R.b(abstractC1490c0);
                qVarF.b().L(this.Q.j, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: Pc */
    public String getMenuUrl() {
        this.R.e().i();
        return this.R.f().O(this.Q.N);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void Pj(boolean z) {
        if (!this.R.g()) {
            this.R.e().i();
            this.R.f().x(this.Q.J, z);
        } else if (this.R.c()) {
            io.realm.internal.q qVarF = this.R.f();
            qVarF.b().I(this.Q.J, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: Q */
    public String getNameKana() {
        this.R.e().i();
        return this.R.f().O(this.Q.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void R(String str) {
        if (!this.R.g()) {
            this.R.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'nameKana' to null.");
            }
            this.R.f().a(this.Q.g, str);
            return;
        }
        if (this.R.c()) {
            io.realm.internal.q qVarF = this.R.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'nameKana' to null.");
            }
            qVarF.b().O(this.Q.g, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: R0 */
    public W<Announcement> getAnnouncements() {
        this.R.e().i();
        W<Announcement> w = this.S;
        if (w != null) {
            return w;
        }
        W<Announcement> w2 = new W<>(Announcement.class, this.R.f().G(this.Q.k), this.R.e());
        this.S = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void S(String str) {
        if (!this.R.g()) {
            this.R.e().i();
            if (str == null) {
                this.R.f().n(this.Q.u);
                return;
            } else {
                this.R.f().a(this.Q.u, str);
                return;
            }
        }
        if (this.R.c()) {
            io.realm.internal.q qVarF = this.R.f();
            if (str == null) {
                qVarF.b().N(this.Q.u, qVarF.T(), true);
            } else {
                qVarF.b().O(this.Q.u, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void S0(boolean z) {
        if (!this.R.g()) {
            this.R.e().i();
            this.R.f().x(this.Q.A, z);
        } else if (this.R.c()) {
            io.realm.internal.q qVarF = this.R.f();
            qVarF.b().I(this.Q.A, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: T */
    public boolean getEntryRequest() {
        this.R.e().i();
        return this.R.f().D(this.Q.C);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void T0(Boolean bool) {
        if (!this.R.g()) {
            this.R.e().i();
            if (bool == null) {
                this.R.f().n(this.Q.z);
                return;
            } else {
                this.R.f().x(this.Q.z, bool.booleanValue());
                return;
            }
        }
        if (this.R.c()) {
            io.realm.internal.q qVarF = this.R.f();
            if (bool == null) {
                qVarF.b().N(this.Q.z, qVarF.T(), true);
            } else {
                qVarF.b().I(this.Q.z, qVarF.T(), bool.booleanValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void U(W<RealmString> w) {
        int i = 0;
        if (this.R.g()) {
            if (!this.R.c() || this.R.d().contains("images")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.R.e();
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
        this.R.e().i();
        OsList osListG = this.R.f().G(this.Q.t);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.R.b(z);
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
            this.R.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: W */
    public String getSponsor() {
        this.R.e().i();
        return this.R.f().O(this.Q.l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void X(String str) {
        if (!this.R.g()) {
            this.R.e().i();
            if (str == null) {
                this.R.f().n(this.Q.l);
                return;
            } else {
                this.R.f().a(this.Q.l, str);
                return;
            }
        }
        if (this.R.c()) {
            io.realm.internal.q qVarF = this.R.f();
            if (str == null) {
                qVarF.b().N(this.Q.l, qVarF.T(), true);
            } else {
                qVarF.b().O(this.Q.l, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: Z */
    public W<RealmString> getImages() {
        this.R.e().i();
        W<RealmString> w = this.V;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.R.f().G(this.Q.t), this.R.e());
        this.V = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: a */
    public long getId() {
        this.R.e().i();
        return this.R.f().E(this.Q.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void b(String str) {
        if (!this.R.g()) {
            this.R.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            this.R.f().a(this.Q.f, str);
            return;
        }
        if (this.R.c()) {
            io.realm.internal.q qVarF = this.R.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            qVarF.b().O(this.Q.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void b0(boolean z) {
        if (!this.R.g()) {
            this.R.e().i();
            this.R.f().x(this.Q.C, z);
        } else if (this.R.c()) {
            io.realm.internal.q qVarF = this.R.f();
            qVarF.b().I(this.Q.C, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.R.e().i();
        return this.R.f().O(this.Q.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void d(long j) {
        if (this.R.g()) {
            return;
        }
        this.R.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: dg */
    public boolean getMobileOrder() {
        this.R.e().i();
        return this.R.f().D(this.Q.J);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: e */
    public long getWeight() {
        this.R.e().i();
        return this.R.f().E(this.Q.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void e0(String str) {
        if (!this.R.g()) {
            this.R.e().i();
            if (str == null) {
                this.R.f().n(this.Q.w);
                return;
            } else {
                this.R.f().a(this.Q.w, str);
                return;
            }
        }
        if (this.R.c()) {
            io.realm.internal.q qVarF = this.R.f();
            if (str == null) {
                qVarF.b().N(this.Q.w, qVarF.T(), true);
            } else {
                qVarF.b().O(this.Q.w, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: f */
    public String getFacilityCode() {
        this.R.e().i();
        return this.R.f().O(this.Q.y);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: f0 */
    public boolean getPremierAccess() {
        this.R.e().i();
        return this.R.f().D(this.Q.B);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void g(String str) {
        if (!this.R.g()) {
            this.R.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            this.R.f().a(this.Q.y, str);
            return;
        }
        if (this.R.c()) {
            io.realm.internal.q qVarF = this.R.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            qVarF.b().O(this.Q.y, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: g0 */
    public String getNote() {
        this.R.e().i();
        return this.R.f().O(this.Q.w);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void h(long j) {
        if (!this.R.g()) {
            this.R.e().i();
            this.R.f().j(this.Q.h, j);
        } else if (this.R.c()) {
            io.realm.internal.q qVarF = this.R.f();
            qVarF.b().M(this.Q.h, qVarF.T(), j, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void i(String str) {
        if (!this.R.g()) {
            this.R.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            this.R.f().a(this.Q.T, str);
            return;
        }
        if (this.R.c()) {
            io.realm.internal.q qVarF = this.R.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            qVarF.b().O(this.Q.T, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: j */
    public String getTitle() {
        this.R.e().i();
        return this.R.f().O(this.Q.T);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: k */
    public String getParkTypeValue() {
        this.R.e().i();
        return this.R.f().O(this.Q.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: k3 */
    public W<RestaurantPrice> getPrices() {
        this.R.e().i();
        W<RestaurantPrice> w = this.Y;
        if (w != null) {
            return w;
        }
        W<RestaurantPrice> w2 = new W<>(RestaurantPrice.class, this.R.f().G(this.Q.M), this.R.e());
        this.Y = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void l(String str) {
        if (!this.R.g()) {
            this.R.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'parkTypeValue' to null.");
            }
            this.R.f().a(this.Q.i, str);
            return;
        }
        if (this.R.c()) {
            io.realm.internal.q qVarF = this.R.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'parkTypeValue' to null.");
            }
            qVarF.b().O(this.Q.i, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: m */
    public String getLatitude() {
        this.R.e().i();
        return this.R.f().O(this.Q.q);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void m0(W<RealmString> w) {
        int i = 0;
        if (this.R.g()) {
            if (!this.R.c() || this.R.d().contains("filters")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.R.e();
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
        this.R.e().i();
        OsList osListG = this.R.f().G(this.Q.x);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.R.b(z);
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
            this.R.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: m3 */
    public RestaurantType getType() {
        this.R.e().i();
        if (this.R.f().N(this.Q.E)) {
            return null;
        }
        return (RestaurantType) this.R.e().Q(RestaurantType.class, this.R.f().q(this.Q.E), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: mi */
    public boolean getPrioritySeating() {
        this.R.e().i();
        return this.R.f().D(this.Q.H);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: n */
    public String getLongitude() {
        this.R.e().i();
        return this.R.f().O(this.Q.r);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: n0 */
    public W<RealmString> getFilters() {
        this.R.e().i();
        W<RealmString> w = this.W;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.R.f().G(this.Q.x), this.R.e());
        this.W = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: n2 */
    public boolean getReservation() {
        this.R.e().i();
        return this.R.f().D(this.Q.I);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void o(String str) {
        if (!this.R.g()) {
            this.R.e().i();
            if (str == null) {
                this.R.f().n(this.Q.r);
                return;
            } else {
                this.R.f().a(this.Q.r, str);
                return;
            }
        }
        if (this.R.c()) {
            io.realm.internal.q qVarF = this.R.f();
            if (str == null) {
                qVarF.b().N(this.Q.r, qVarF.T(), true);
            } else {
                qVarF.b().O(this.Q.r, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: o0 */
    public boolean getStandbyPass() {
        this.R.e().i();
        return this.R.f().D(this.Q.A);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void p(String str) {
        if (!this.R.g()) {
            this.R.e().i();
            if (str == null) {
                this.R.f().n(this.Q.q);
                return;
            } else {
                this.R.f().a(this.Q.q, str);
                return;
            }
        }
        if (this.R.c()) {
            io.realm.internal.q qVarF = this.R.f();
            if (str == null) {
                qVarF.b().N(this.Q.q, qVarF.T(), true);
            } else {
                qVarF.b().O(this.Q.q, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void q(String str) {
        if (!this.R.g()) {
            this.R.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'analyticsName' to null.");
            }
            this.R.f().a(this.Q.O, str);
            return;
        }
        if (this.R.c()) {
            io.realm.internal.q qVarF = this.R.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'analyticsName' to null.");
            }
            qVarF.b().O(this.Q.O, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: q0 */
    public boolean getSouvenirMedal() {
        this.R.e().i();
        return this.R.f().D(this.Q.v);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void q3(ParkOutArea parkOutArea) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.R.e();
        if (!this.R.g()) {
            this.R.e().i();
            if (parkOutArea == 0) {
                this.R.f().J(this.Q.L);
                return;
            } else {
                this.R.b(parkOutArea);
                this.R.f().i(this.Q.L, ((io.realm.internal.o) parkOutArea).wd().f().T());
                return;
            }
        }
        if (this.R.c()) {
            if (this.R.d().contains("parkOutArea")) {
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
            io.realm.internal.q qVarF = this.R.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.Q.L);
            } else {
                this.R.b(abstractC1490c0);
                qVarF.b().L(this.Q.L, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: r */
    public String getAnalyticsName() {
        this.R.e().i();
        return this.R.f().O(this.Q.O);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void r0(boolean z) {
        if (!this.R.g()) {
            this.R.e().i();
            this.R.f().x(this.Q.v, z);
        } else if (this.R.c()) {
            io.realm.internal.q qVarF = this.R.f();
            qVarF.b().I(this.Q.v, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: s */
    public boolean getInsideMap() {
        this.R.e().i();
        return this.R.f().D(this.Q.s);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void s9(RestaurantConditionV5 restaurantConditionV5) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.R.e();
        if (!this.R.g()) {
            this.R.e().i();
            if (restaurantConditionV5 == 0) {
                this.R.f().J(this.Q.P);
                return;
            } else {
                this.R.b(restaurantConditionV5);
                this.R.f().i(this.Q.P, ((io.realm.internal.o) restaurantConditionV5).wd().f().T());
                return;
            }
        }
        if (this.R.c()) {
            if (this.R.d().contains("condition")) {
                abstractC1490c0 = restaurantConditionV5;
                return;
            }
            if (restaurantConditionV5 != 0) {
                boolean zWm = AbstractC1490c0.Wm(restaurantConditionV5);
                abstractC1490c0 = restaurantConditionV5;
                if (!zWm) {
                    abstractC1490c0 = (RestaurantConditionV5) m.b1(restaurantConditionV5, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.R.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.Q.P);
            } else {
                this.R.b(abstractC1490c0);
                qVarF.b().L(this.Q.P, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void t(boolean z) {
        if (!this.R.g()) {
            this.R.e().i();
            this.R.f().x(this.Q.s, z);
        } else if (this.R.c()) {
            io.realm.internal.q qVarF = this.R.f();
            qVarF.b().I(this.Q.s, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: u0 */
    public String getLocationCode() {
        this.R.e().i();
        return this.R.f().O(this.Q.p);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: u2 */
    public String getOnlineReservationTypeValue() {
        this.R.e().i();
        return this.R.f().O(this.Q.F);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: v */
    public int getIconRes() {
        this.R.e().i();
        return (int) this.R.f().E(this.Q.R);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.R;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void x(int i) {
        if (!this.R.g()) {
            this.R.e().i();
            this.R.f().j(this.Q.S, i);
        } else if (this.R.c()) {
            io.realm.internal.q qVarF = this.R.f();
            qVarF.b().M(this.Q.S, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: x0 */
    public boolean getDummyFacility() {
        this.R.e().i();
        return this.R.f().D(this.Q.D);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: x3 */
    public ParkOutArea getParkOutArea() {
        this.R.e().i();
        if (this.R.f().N(this.Q.L)) {
            return null;
        }
        return (ParkOutArea) this.R.e().Q(ParkOutArea.class, this.R.f().q(this.Q.L), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void y(int i) {
        if (!this.R.g()) {
            this.R.e().i();
            this.R.f().j(this.Q.R, i);
        } else if (this.R.c()) {
            io.realm.internal.q qVarF = this.R.f();
            qVarF.b().M(this.Q.R, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void y0(boolean z) {
        if (!this.R.g()) {
            this.R.e().i();
            this.R.f().x(this.Q.D, z);
        } else if (this.R.c()) {
            io.realm.internal.q qVarF = this.R.f();
            qVarF.b().I(this.Q.D, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: y1 */
    public W<RestaurantCategory> getCategories() {
        this.R.e().i();
        W<RestaurantCategory> w = this.X;
        if (w != null) {
            return w;
        }
        W<RestaurantCategory> w2 = new W<>(RestaurantCategory.class, this.R.f().G(this.Q.K), this.R.e());
        this.X = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void z(String str) {
        if (!this.R.g()) {
            this.R.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'mapId' to null.");
            }
            this.R.f().a(this.Q.Q, str);
            return;
        }
        if (this.R.c()) {
            io.realm.internal.q qVarF = this.R.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'mapId' to null.");
            }
            qVarF.b().O(this.Q.Q, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    public void z0(W<Tag> w) {
        int i = 0;
        if (this.R.g()) {
            if (!this.R.c() || this.R.d().contains("tags")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.R.e();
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
        this.R.e().i();
        OsList osListG = this.R.f().G(this.Q.n);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (Tag) w.get(i);
                this.R.b(z);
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
            this.R.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Restaurant, io.realm.G3
    /* JADX INFO: renamed from: z2 */
    public String getFacilityCodeForReservation() {
        this.R.e().i();
        return this.R.f().O(this.Q.G);
    }
}
