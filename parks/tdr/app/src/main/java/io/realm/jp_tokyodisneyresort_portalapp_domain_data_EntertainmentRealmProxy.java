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
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentConditionV7;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentEffect;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentSchedule;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentType;
import jp.tokyodisneyresort.portalapp.domain.data.Tag;
import jp.tokyodisneyresort.portalapp.domain.data.ViewingLocation;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy extends Entertainment implements io.realm.internal.o, K1 {
    private static final OsObjectSchemaInfo Y = yn();
    private a P;
    private J<Entertainment> Q;
    private W<Announcement> R;
    private W<Tag> S;
    private W<Accessibility> T;
    private W<RealmString> U;
    private W<RealmString> V;
    private W<EntertainmentEffect> W;
    private W<ViewingLocation> X;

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
            super(41);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("Entertainment");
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
            this.E = a("entertainmentType", "entertainmentType", osObjectSchemaInfoB);
            this.F = a("effects", "effects", osObjectSchemaInfoB);
            this.G = a("reservation", "reservation", osObjectSchemaInfoB);
            this.H = a("onlineReservationTypeValue", "onlineReservationTypeValue", osObjectSchemaInfoB);
            this.I = a("facilityCodeForReservation", "facilityCodeForReservation", osObjectSchemaInfoB);
            this.J = a("viewingLocations", "viewingLocations", osObjectSchemaInfoB);
            this.K = a("specialEvent", "specialEvent", osObjectSchemaInfoB);
            this.L = a("showRunningTime", "showRunningTime", osObjectSchemaInfoB);
            this.M = a("analyticsName", "analyticsName", osObjectSchemaInfoB);
            this.N = a("condition", "condition", osObjectSchemaInfoB);
            this.O = a("schedule", "schedule", osObjectSchemaInfoB);
            this.P = a("mapId", "mapId", osObjectSchemaInfoB);
            this.Q = a("iconRes", "iconRes", osObjectSchemaInfoB);
            this.R = a("selectedIconRes", "selectedIconRes", osObjectSchemaInfoB);
            this.S = a("title", "title", osObjectSchemaInfoB);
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
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy() {
        this.Q.k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long An(M m, Entertainment entertainment, Map<Z, Long> map) {
        if ((entertainment instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entertainment)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entertainment;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(Entertainment.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Entertainment.class);
        long j = aVar.e;
        Long lValueOf = Long.valueOf(entertainment.getId());
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, entertainment.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(entertainment.getId()));
        } else {
            Table.Q(lValueOf);
        }
        map.put(entertainment, Long.valueOf(jNativeFindFirstInt));
        String name = entertainment.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        }
        String nameKana = entertainment.getNameKana();
        if (nameKana != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
        }
        Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, entertainment.getWeight(), false);
        String parkTypeValue = entertainment.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, parkTypeValue, false);
        }
        Area area = entertainment.getArea();
        if (area != null) {
            Long lValueOf2 = map.get(area);
            if (lValueOf2 == null) {
                lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.hn(m, area, map));
            }
            Table.nativeSetLink(nativePtr, aVar.j, jNativeFindFirstInt, lValueOf2.longValue(), false);
        }
        W<Announcement> announcements = entertainment.getAnnouncements();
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
        String sponsor = entertainment.getSponsor();
        if (sponsor != null) {
            Table.nativeSetString(nativePtr, aVar.l, jNativeFindFirstInt, sponsor, false);
        }
        String overview = entertainment.getOverview();
        if (overview != null) {
            Table.nativeSetString(nativePtr, aVar.m, jNativeFindFirstInt, overview, false);
        }
        W<Tag> tags = entertainment.getTags();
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
        W<Accessibility> accessibilities = entertainment.getAccessibilities();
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
        String locationCode = entertainment.getLocationCode();
        if (locationCode != null) {
            Table.nativeSetString(nativePtr, aVar.p, jNativeFindFirstInt, locationCode, false);
        }
        String latitude = entertainment.getLatitude();
        if (latitude != null) {
            Table.nativeSetString(nativePtr, aVar.q, jNativeFindFirstInt, latitude, false);
        }
        String longitude = entertainment.getLongitude();
        if (longitude != null) {
            Table.nativeSetString(nativePtr, aVar.r, jNativeFindFirstInt, longitude, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.s, jNativeFindFirstInt, entertainment.getInsideMap(), false);
        W<RealmString> images = entertainment.getImages();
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
        String thumbnail = entertainment.getThumbnail();
        if (thumbnail != null) {
            Table.nativeSetString(nativePtr, aVar.u, jNativeFindFirstInt, thumbnail, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.v, jNativeFindFirstInt, entertainment.getSouvenirMedal(), false);
        String note = entertainment.getNote();
        if (note != null) {
            Table.nativeSetString(nativePtr, aVar.w, jNativeFindFirstInt, note, false);
        }
        W<RealmString> filters = entertainment.getFilters();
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
        String facilityCode = entertainment.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.y, jNativeFindFirstInt, facilityCode, false);
        }
        Boolean photoMapFlg = entertainment.getPhotoMapFlg();
        if (photoMapFlg != null) {
            Table.nativeSetBoolean(nativePtr, aVar.z, jNativeFindFirstInt, photoMapFlg.booleanValue(), false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.A, jNativeFindFirstInt, entertainment.getStandbyPass(), false);
        Table.nativeSetBoolean(nativePtr, aVar.B, jNativeFindFirstInt, entertainment.getPremierAccess(), false);
        Table.nativeSetBoolean(nativePtr, aVar.C, jNativeFindFirstInt, entertainment.getEntryRequest(), false);
        Table.nativeSetBoolean(nativePtr, aVar.D, jNativeFindFirstInt, entertainment.getDummyFacility(), false);
        EntertainmentType entertainmentType = entertainment.getEntertainmentType();
        if (entertainmentType != null) {
            Long lValueOf8 = map.get(entertainmentType);
            if (lValueOf8 == null) {
                lValueOf8 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentTypeRealmProxy.hn(m, entertainmentType, map));
            }
            Table.nativeSetLink(nativePtr, aVar.E, jNativeFindFirstInt, lValueOf8.longValue(), false);
        }
        W<EntertainmentEffect> effects = entertainment.getEffects();
        if (effects != null) {
            OsList osList6 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.F);
            for (EntertainmentEffect entertainmentEffect : effects) {
                Long lValueOf9 = map.get(entertainmentEffect);
                if (lValueOf9 == null) {
                    lValueOf9 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentEffectRealmProxy.fn(m, entertainmentEffect, map));
                }
                osList6.k(lValueOf9.longValue());
            }
        }
        Table.nativeSetBoolean(nativePtr, aVar.G, jNativeFindFirstInt, entertainment.getReservation(), false);
        String onlineReservationTypeValue = entertainment.getOnlineReservationTypeValue();
        if (onlineReservationTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.H, jNativeFindFirstInt, onlineReservationTypeValue, false);
        }
        String facilityCodeForReservation = entertainment.getFacilityCodeForReservation();
        if (facilityCodeForReservation != null) {
            Table.nativeSetString(nativePtr, aVar.I, jNativeFindFirstInt, facilityCodeForReservation, false);
        }
        W<ViewingLocation> viewingLocations = entertainment.getViewingLocations();
        if (viewingLocations != null) {
            OsList osList7 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.J);
            for (ViewingLocation viewingLocation : viewingLocations) {
                Long lValueOf10 = map.get(viewingLocation);
                if (lValueOf10 == null) {
                    lValueOf10 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ViewingLocationRealmProxy.fn(m, viewingLocation, map));
                }
                osList7.k(lValueOf10.longValue());
            }
        }
        Table.nativeSetBoolean(nativePtr, aVar.K, jNativeFindFirstInt, entertainment.getSpecialEvent(), false);
        Integer showRunningTime = entertainment.getShowRunningTime();
        if (showRunningTime != null) {
            Table.nativeSetLong(nativePtr, aVar.L, jNativeFindFirstInt, showRunningTime.longValue(), false);
        }
        String analyticsName = entertainment.getAnalyticsName();
        if (analyticsName != null) {
            Table.nativeSetString(nativePtr, aVar.M, jNativeFindFirstInt, analyticsName, false);
        }
        EntertainmentConditionV7 condition = entertainment.getCondition();
        if (condition != null) {
            Long lValueOf11 = map.get(condition);
            if (lValueOf11 == null) {
                lValueOf11 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy.ln(m, condition, map));
            }
            Table.nativeSetLink(nativePtr, aVar.N, jNativeFindFirstInt, lValueOf11.longValue(), false);
        }
        EntertainmentSchedule schedule = entertainment.getSchedule();
        if (schedule != null) {
            Long lValueOf12 = map.get(schedule);
            if (lValueOf12 == null) {
                lValueOf12 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy.mn(m, schedule, map));
            }
            Table.nativeSetLink(nativePtr, aVar.O, jNativeFindFirstInt, lValueOf12.longValue(), false);
        }
        String mapId = entertainment.getMapId();
        if (mapId != null) {
            Table.nativeSetString(nativePtr, aVar.P, jNativeFindFirstInt, mapId, false);
        }
        Table.nativeSetLong(nativePtr, aVar.Q, jNativeFindFirstInt, entertainment.getIconRes(), false);
        Table.nativeSetLong(nativePtr, aVar.R, jNativeFindFirstInt, entertainment.getSelectedIconRes(), false);
        String title = entertainment.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.S, jNativeFindFirstInt, title, false);
        }
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Bn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(Entertainment.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Entertainment.class);
        long j = aVar.e;
        while (it.hasNext()) {
            Entertainment entertainment = (Entertainment) it.next();
            if (!map.containsKey(entertainment)) {
                if ((entertainment instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entertainment)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entertainment;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(entertainment, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                Long lValueOf = Long.valueOf(entertainment.getId());
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, entertainment.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(entertainment.getId()));
                } else {
                    Table.Q(lValueOf);
                }
                map.put(entertainment, Long.valueOf(jNativeFindFirstInt));
                String name = entertainment.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                }
                String nameKana = entertainment.getNameKana();
                if (nameKana != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
                }
                Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, entertainment.getWeight(), false);
                String parkTypeValue = entertainment.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, parkTypeValue, false);
                }
                Area area = entertainment.getArea();
                if (area != null) {
                    Long lValueOf2 = map.get(area);
                    if (lValueOf2 == null) {
                        lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.hn(m, area, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.j, jNativeFindFirstInt, lValueOf2.longValue(), false);
                }
                W<Announcement> announcements = entertainment.getAnnouncements();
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
                String sponsor = entertainment.getSponsor();
                if (sponsor != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jNativeFindFirstInt, sponsor, false);
                }
                String overview = entertainment.getOverview();
                if (overview != null) {
                    Table.nativeSetString(nativePtr, aVar.m, jNativeFindFirstInt, overview, false);
                }
                W<Tag> tags = entertainment.getTags();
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
                W<Accessibility> accessibilities = entertainment.getAccessibilities();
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
                String locationCode = entertainment.getLocationCode();
                if (locationCode != null) {
                    Table.nativeSetString(nativePtr, aVar.p, jNativeFindFirstInt, locationCode, false);
                }
                String latitude = entertainment.getLatitude();
                if (latitude != null) {
                    Table.nativeSetString(nativePtr, aVar.q, jNativeFindFirstInt, latitude, false);
                }
                String longitude = entertainment.getLongitude();
                if (longitude != null) {
                    Table.nativeSetString(nativePtr, aVar.r, jNativeFindFirstInt, longitude, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.s, jNativeFindFirstInt, entertainment.getInsideMap(), false);
                W<RealmString> images = entertainment.getImages();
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
                String thumbnail = entertainment.getThumbnail();
                if (thumbnail != null) {
                    Table.nativeSetString(nativePtr, aVar.u, jNativeFindFirstInt, thumbnail, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.v, jNativeFindFirstInt, entertainment.getSouvenirMedal(), false);
                String note = entertainment.getNote();
                if (note != null) {
                    Table.nativeSetString(nativePtr, aVar.w, jNativeFindFirstInt, note, false);
                }
                W<RealmString> filters = entertainment.getFilters();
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
                String facilityCode = entertainment.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.y, jNativeFindFirstInt, facilityCode, false);
                }
                Boolean photoMapFlg = entertainment.getPhotoMapFlg();
                if (photoMapFlg != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.z, jNativeFindFirstInt, photoMapFlg.booleanValue(), false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.A, jNativeFindFirstInt, entertainment.getStandbyPass(), false);
                Table.nativeSetBoolean(nativePtr, aVar.B, jNativeFindFirstInt, entertainment.getPremierAccess(), false);
                Table.nativeSetBoolean(nativePtr, aVar.C, jNativeFindFirstInt, entertainment.getEntryRequest(), false);
                Table.nativeSetBoolean(nativePtr, aVar.D, jNativeFindFirstInt, entertainment.getDummyFacility(), false);
                EntertainmentType entertainmentType = entertainment.getEntertainmentType();
                if (entertainmentType != null) {
                    Long lValueOf8 = map.get(entertainmentType);
                    if (lValueOf8 == null) {
                        lValueOf8 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentTypeRealmProxy.hn(m, entertainmentType, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.E, jNativeFindFirstInt, lValueOf8.longValue(), false);
                }
                W<EntertainmentEffect> effects = entertainment.getEffects();
                if (effects != null) {
                    OsList osList6 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.F);
                    for (EntertainmentEffect entertainmentEffect : effects) {
                        Long lValueOf9 = map.get(entertainmentEffect);
                        if (lValueOf9 == null) {
                            lValueOf9 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentEffectRealmProxy.fn(m, entertainmentEffect, map));
                        }
                        osList6.k(lValueOf9.longValue());
                    }
                }
                Table.nativeSetBoolean(nativePtr, aVar.G, jNativeFindFirstInt, entertainment.getReservation(), false);
                String onlineReservationTypeValue = entertainment.getOnlineReservationTypeValue();
                if (onlineReservationTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.H, jNativeFindFirstInt, onlineReservationTypeValue, false);
                }
                String facilityCodeForReservation = entertainment.getFacilityCodeForReservation();
                if (facilityCodeForReservation != null) {
                    Table.nativeSetString(nativePtr, aVar.I, jNativeFindFirstInt, facilityCodeForReservation, false);
                }
                W<ViewingLocation> viewingLocations = entertainment.getViewingLocations();
                if (viewingLocations != null) {
                    OsList osList7 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.J);
                    for (ViewingLocation viewingLocation : viewingLocations) {
                        Long lValueOf10 = map.get(viewingLocation);
                        if (lValueOf10 == null) {
                            lValueOf10 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ViewingLocationRealmProxy.fn(m, viewingLocation, map));
                        }
                        osList7.k(lValueOf10.longValue());
                    }
                }
                Table.nativeSetBoolean(nativePtr, aVar.K, jNativeFindFirstInt, entertainment.getSpecialEvent(), false);
                Integer showRunningTime = entertainment.getShowRunningTime();
                if (showRunningTime != null) {
                    Table.nativeSetLong(nativePtr, aVar.L, jNativeFindFirstInt, showRunningTime.longValue(), false);
                }
                String analyticsName = entertainment.getAnalyticsName();
                if (analyticsName != null) {
                    Table.nativeSetString(nativePtr, aVar.M, jNativeFindFirstInt, analyticsName, false);
                }
                EntertainmentConditionV7 condition = entertainment.getCondition();
                if (condition != null) {
                    Long lValueOf11 = map.get(condition);
                    if (lValueOf11 == null) {
                        lValueOf11 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy.ln(m, condition, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.N, jNativeFindFirstInt, lValueOf11.longValue(), false);
                }
                EntertainmentSchedule schedule = entertainment.getSchedule();
                if (schedule != null) {
                    Long lValueOf12 = map.get(schedule);
                    if (lValueOf12 == null) {
                        lValueOf12 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy.mn(m, schedule, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.O, jNativeFindFirstInt, lValueOf12.longValue(), false);
                }
                String mapId = entertainment.getMapId();
                if (mapId != null) {
                    Table.nativeSetString(nativePtr, aVar.P, jNativeFindFirstInt, mapId, false);
                }
                Table.nativeSetLong(nativePtr, aVar.Q, jNativeFindFirstInt, entertainment.getIconRes(), false);
                Table.nativeSetLong(nativePtr, aVar.R, jNativeFindFirstInt, entertainment.getSelectedIconRes(), false);
                String title = entertainment.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.S, jNativeFindFirstInt, title, false);
                }
                j = j2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Cn(M m, Entertainment entertainment, Map<Z, Long> map) {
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
        if ((entertainment instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entertainment)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entertainment;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(Entertainment.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Entertainment.class);
        long j15 = aVar.e;
        entertainment.getId();
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j15, entertainment.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j15, Long.valueOf(entertainment.getId()));
        }
        map.put(entertainment, Long.valueOf(jNativeFindFirstInt));
        String name = entertainment.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
        }
        String nameKana = entertainment.getNameKana();
        if (nameKana != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
        }
        Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, entertainment.getWeight(), false);
        String parkTypeValue = entertainment.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, parkTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
        }
        Area area = entertainment.getArea();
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
        W<Announcement> announcements = entertainment.getAnnouncements();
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
        String sponsor = entertainment.getSponsor();
        if (sponsor != null) {
            j2 = j;
            Table.nativeSetString(j2, aVar.l, jNativeFindFirstInt, sponsor, false);
        } else {
            j2 = j;
            Table.nativeSetNull(j2, aVar.l, jNativeFindFirstInt, false);
        }
        String overview = entertainment.getOverview();
        if (overview != null) {
            Table.nativeSetString(j2, aVar.m, jNativeFindFirstInt, overview, false);
        } else {
            Table.nativeSetNull(j2, aVar.m, jNativeFindFirstInt, false);
        }
        OsList osList2 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.n);
        W<Tag> tags = entertainment.getTags();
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
        W<Accessibility> accessibilities = entertainment.getAccessibilities();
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
        String locationCode = entertainment.getLocationCode();
        if (locationCode != null) {
            j4 = j3;
            Table.nativeSetString(j4, aVar.p, jNativeFindFirstInt, locationCode, false);
        } else {
            j4 = j3;
            Table.nativeSetNull(j4, aVar.p, jNativeFindFirstInt, false);
        }
        String latitude = entertainment.getLatitude();
        if (latitude != null) {
            Table.nativeSetString(j4, aVar.q, jNativeFindFirstInt, latitude, false);
        } else {
            Table.nativeSetNull(j4, aVar.q, jNativeFindFirstInt, false);
        }
        String longitude = entertainment.getLongitude();
        if (longitude != null) {
            Table.nativeSetString(j4, aVar.r, jNativeFindFirstInt, longitude, false);
        } else {
            Table.nativeSetNull(j4, aVar.r, jNativeFindFirstInt, false);
        }
        Table.nativeSetBoolean(j4, aVar.s, jNativeFindFirstInt, entertainment.getInsideMap(), false);
        OsList osList4 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.t);
        W<RealmString> images = entertainment.getImages();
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
        String thumbnail = entertainment.getThumbnail();
        if (thumbnail != null) {
            j10 = j9;
            Table.nativeSetString(j10, aVar.u, jNativeFindFirstInt, thumbnail, false);
        } else {
            j10 = j9;
            Table.nativeSetNull(j10, aVar.u, jNativeFindFirstInt, false);
        }
        Table.nativeSetBoolean(j10, aVar.v, jNativeFindFirstInt, entertainment.getSouvenirMedal(), false);
        String note = entertainment.getNote();
        if (note != null) {
            Table.nativeSetString(j10, aVar.w, jNativeFindFirstInt, note, false);
        } else {
            Table.nativeSetNull(j10, aVar.w, jNativeFindFirstInt, false);
        }
        OsList osList5 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.x);
        W<RealmString> filters = entertainment.getFilters();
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
        String facilityCode = entertainment.getFacilityCode();
        if (facilityCode != null) {
            j12 = j11;
            Table.nativeSetString(j12, aVar.y, jNativeFindFirstInt, facilityCode, false);
        } else {
            j12 = j11;
            Table.nativeSetNull(j12, aVar.y, jNativeFindFirstInt, false);
        }
        Boolean photoMapFlg = entertainment.getPhotoMapFlg();
        if (photoMapFlg != null) {
            Table.nativeSetBoolean(j12, aVar.z, jNativeFindFirstInt, photoMapFlg.booleanValue(), false);
        } else {
            Table.nativeSetNull(j12, aVar.z, jNativeFindFirstInt, false);
        }
        Table.nativeSetBoolean(j12, aVar.A, jNativeFindFirstInt, entertainment.getStandbyPass(), false);
        Table.nativeSetBoolean(j12, aVar.B, jNativeFindFirstInt, entertainment.getPremierAccess(), false);
        Table.nativeSetBoolean(j12, aVar.C, jNativeFindFirstInt, entertainment.getEntryRequest(), false);
        Table.nativeSetBoolean(j12, aVar.D, jNativeFindFirstInt, entertainment.getDummyFacility(), false);
        EntertainmentType entertainmentType = entertainment.getEntertainmentType();
        if (entertainmentType != null) {
            Long lValueOf12 = map.get(entertainmentType);
            if (lValueOf12 == null) {
                lValueOf12 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentTypeRealmProxy.jn(m, entertainmentType, map));
            }
            Table.nativeSetLink(j12, aVar.E, jNativeFindFirstInt, lValueOf12.longValue(), false);
        } else {
            Table.nativeNullifyLink(j12, aVar.E, jNativeFindFirstInt);
        }
        OsList osList6 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.F);
        W<EntertainmentEffect> effects = entertainment.getEffects();
        if (effects == null || effects.size() != osList6.Y()) {
            j13 = j12;
            osList6.K();
            if (effects != null) {
                for (EntertainmentEffect entertainmentEffect : effects) {
                    Long lValueOf13 = map.get(entertainmentEffect);
                    if (lValueOf13 == null) {
                        lValueOf13 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentEffectRealmProxy.hn(m, entertainmentEffect, map));
                    }
                    osList6.k(lValueOf13.longValue());
                }
            }
        } else {
            int size6 = effects.size();
            int i10 = 0;
            while (i10 < size6) {
                EntertainmentEffect entertainmentEffect2 = effects.get(i10);
                Long lValueOf14 = map.get(entertainmentEffect2);
                if (lValueOf14 == null) {
                    lValueOf14 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentEffectRealmProxy.hn(m, entertainmentEffect2, map));
                }
                osList6.V(i10, lValueOf14.longValue());
                i10++;
                j12 = j12;
            }
            j13 = j12;
        }
        long j16 = j13;
        Table.nativeSetBoolean(j16, aVar.G, jNativeFindFirstInt, entertainment.getReservation(), false);
        String onlineReservationTypeValue = entertainment.getOnlineReservationTypeValue();
        if (onlineReservationTypeValue != null) {
            Table.nativeSetString(j16, aVar.H, jNativeFindFirstInt, onlineReservationTypeValue, false);
        } else {
            Table.nativeSetNull(j16, aVar.H, jNativeFindFirstInt, false);
        }
        String facilityCodeForReservation = entertainment.getFacilityCodeForReservation();
        if (facilityCodeForReservation != null) {
            Table.nativeSetString(j16, aVar.I, jNativeFindFirstInt, facilityCodeForReservation, false);
        } else {
            Table.nativeSetNull(j16, aVar.I, jNativeFindFirstInt, false);
        }
        OsList osList7 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.J);
        W<ViewingLocation> viewingLocations = entertainment.getViewingLocations();
        if (viewingLocations == null || viewingLocations.size() != osList7.Y()) {
            j14 = j16;
            osList7.K();
            if (viewingLocations != null) {
                for (ViewingLocation viewingLocation : viewingLocations) {
                    Long lValueOf15 = map.get(viewingLocation);
                    if (lValueOf15 == null) {
                        lValueOf15 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ViewingLocationRealmProxy.hn(m, viewingLocation, map));
                    }
                    osList7.k(lValueOf15.longValue());
                }
            }
        } else {
            int size7 = viewingLocations.size();
            int i11 = 0;
            while (i11 < size7) {
                ViewingLocation viewingLocation2 = viewingLocations.get(i11);
                Long lValueOf16 = map.get(viewingLocation2);
                if (lValueOf16 == null) {
                    lValueOf16 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ViewingLocationRealmProxy.hn(m, viewingLocation2, map));
                }
                osList7.V(i11, lValueOf16.longValue());
                i11++;
                viewingLocations = viewingLocations;
                j16 = j16;
            }
            j14 = j16;
        }
        long j17 = j14;
        Table.nativeSetBoolean(j17, aVar.K, jNativeFindFirstInt, entertainment.getSpecialEvent(), false);
        Integer showRunningTime = entertainment.getShowRunningTime();
        if (showRunningTime != null) {
            Table.nativeSetLong(j17, aVar.L, jNativeFindFirstInt, showRunningTime.longValue(), false);
        } else {
            Table.nativeSetNull(j17, aVar.L, jNativeFindFirstInt, false);
        }
        String analyticsName = entertainment.getAnalyticsName();
        if (analyticsName != null) {
            Table.nativeSetString(j17, aVar.M, jNativeFindFirstInt, analyticsName, false);
        } else {
            Table.nativeSetNull(j17, aVar.M, jNativeFindFirstInt, false);
        }
        EntertainmentConditionV7 condition = entertainment.getCondition();
        if (condition != null) {
            Long lValueOf17 = map.get(condition);
            if (lValueOf17 == null) {
                lValueOf17 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy.nn(m, condition, map));
            }
            Table.nativeSetLink(j17, aVar.N, jNativeFindFirstInt, lValueOf17.longValue(), false);
        } else {
            Table.nativeNullifyLink(j17, aVar.N, jNativeFindFirstInt);
        }
        EntertainmentSchedule schedule = entertainment.getSchedule();
        if (schedule != null) {
            Long lValueOf18 = map.get(schedule);
            if (lValueOf18 == null) {
                lValueOf18 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy.on(m, schedule, map));
            }
            Table.nativeSetLink(j17, aVar.O, jNativeFindFirstInt, lValueOf18.longValue(), false);
        } else {
            Table.nativeNullifyLink(j17, aVar.O, jNativeFindFirstInt);
        }
        String mapId = entertainment.getMapId();
        if (mapId != null) {
            Table.nativeSetString(j17, aVar.P, jNativeFindFirstInt, mapId, false);
        } else {
            Table.nativeSetNull(j17, aVar.P, jNativeFindFirstInt, false);
        }
        Table.nativeSetLong(j17, aVar.Q, jNativeFindFirstInt, entertainment.getIconRes(), false);
        Table.nativeSetLong(j17, aVar.R, jNativeFindFirstInt, entertainment.getSelectedIconRes(), false);
        String title = entertainment.getTitle();
        if (title != null) {
            Table.nativeSetString(j17, aVar.S, jNativeFindFirstInt, title, false);
            return jNativeFindFirstInt;
        }
        Table.nativeSetNull(j17, aVar.S, jNativeFindFirstInt, false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Dn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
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
        Table table;
        long j23;
        long j24;
        Table tableN1 = m.n1(Entertainment.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Entertainment.class);
        long j25 = aVar.e;
        while (it.hasNext()) {
            Entertainment entertainment = (Entertainment) it.next();
            if (!map.containsKey(entertainment)) {
                if ((entertainment instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entertainment)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entertainment;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(entertainment, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                entertainment.getId();
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j25, entertainment.getId());
                long j26 = j25;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j26, Long.valueOf(entertainment.getId()));
                }
                map.put(entertainment, Long.valueOf(jNativeFindFirstInt));
                String name = entertainment.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
                }
                String nameKana = entertainment.getNameKana();
                if (nameKana != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
                }
                Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, entertainment.getWeight(), false);
                String parkTypeValue = entertainment.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, parkTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
                }
                Area area = entertainment.getArea();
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
                W<Announcement> announcements = entertainment.getAnnouncements();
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
                String sponsor = entertainment.getSponsor();
                if (sponsor != null) {
                    j3 = j;
                    j4 = j2;
                    Table.nativeSetString(j3, aVar.l, j4, sponsor, false);
                } else {
                    j3 = j;
                    j4 = j2;
                    Table.nativeSetNull(j3, aVar.l, j4, false);
                }
                String overview = entertainment.getOverview();
                if (overview != null) {
                    Table.nativeSetString(j3, aVar.m, j4, overview, false);
                } else {
                    Table.nativeSetNull(j3, aVar.m, j4, false);
                }
                OsList osList2 = new OsList(tableN1.v(j4), aVar.n);
                W<Tag> tags = entertainment.getTags();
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
                W<Accessibility> accessibilities = entertainment.getAccessibilities();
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
                String locationCode = entertainment.getLocationCode();
                if (locationCode != null) {
                    j11 = j9;
                    j12 = j10;
                    Table.nativeSetString(j11, aVar.p, j12, locationCode, false);
                } else {
                    j11 = j9;
                    j12 = j10;
                    Table.nativeSetNull(j11, aVar.p, j12, false);
                }
                String latitude = entertainment.getLatitude();
                if (latitude != null) {
                    Table.nativeSetString(j11, aVar.q, j12, latitude, false);
                } else {
                    Table.nativeSetNull(j11, aVar.q, j12, false);
                }
                String longitude = entertainment.getLongitude();
                if (longitude != null) {
                    Table.nativeSetString(j11, aVar.r, j12, longitude, false);
                } else {
                    Table.nativeSetNull(j11, aVar.r, j12, false);
                }
                Table.nativeSetBoolean(j11, aVar.s, j12, entertainment.getInsideMap(), false);
                OsList osList4 = new OsList(tableN1.v(j12), aVar.t);
                W<RealmString> images = entertainment.getImages();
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
                String thumbnail = entertainment.getThumbnail();
                if (thumbnail != null) {
                    j15 = j13;
                    j16 = j14;
                    Table.nativeSetString(j15, aVar.u, j16, thumbnail, false);
                } else {
                    j15 = j13;
                    j16 = j14;
                    Table.nativeSetNull(j15, aVar.u, j16, false);
                }
                Table.nativeSetBoolean(j15, aVar.v, j16, entertainment.getSouvenirMedal(), false);
                String note = entertainment.getNote();
                if (note != null) {
                    Table.nativeSetString(j15, aVar.w, j16, note, false);
                } else {
                    Table.nativeSetNull(j15, aVar.w, j16, false);
                }
                OsList osList5 = new OsList(tableN1.v(j16), aVar.x);
                W<RealmString> filters = entertainment.getFilters();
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
                String facilityCode = entertainment.getFacilityCode();
                if (facilityCode != null) {
                    j19 = j17;
                    j20 = j18;
                    Table.nativeSetString(j19, aVar.y, j20, facilityCode, false);
                } else {
                    j19 = j17;
                    j20 = j18;
                    Table.nativeSetNull(j19, aVar.y, j20, false);
                }
                Boolean photoMapFlg = entertainment.getPhotoMapFlg();
                if (photoMapFlg != null) {
                    Table.nativeSetBoolean(j19, aVar.z, j20, photoMapFlg.booleanValue(), false);
                } else {
                    Table.nativeSetNull(j19, aVar.z, j20, false);
                }
                Table.nativeSetBoolean(j19, aVar.A, j20, entertainment.getStandbyPass(), false);
                Table.nativeSetBoolean(j19, aVar.B, j20, entertainment.getPremierAccess(), false);
                Table.nativeSetBoolean(j19, aVar.C, j20, entertainment.getEntryRequest(), false);
                Table.nativeSetBoolean(j19, aVar.D, j20, entertainment.getDummyFacility(), false);
                EntertainmentType entertainmentType = entertainment.getEntertainmentType();
                if (entertainmentType != null) {
                    Long lValueOf12 = map.get(entertainmentType);
                    if (lValueOf12 == null) {
                        lValueOf12 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentTypeRealmProxy.jn(m, entertainmentType, map));
                    }
                    Table.nativeSetLink(j19, aVar.E, j20, lValueOf12.longValue(), false);
                } else {
                    Table.nativeNullifyLink(j19, aVar.E, j20);
                }
                OsList osList6 = new OsList(tableN1.v(j20), aVar.F);
                W<EntertainmentEffect> effects = entertainment.getEffects();
                if (effects == null || effects.size() != osList6.Y()) {
                    j21 = j19;
                    j22 = j20;
                    osList6.K();
                    if (effects != null) {
                        for (EntertainmentEffect entertainmentEffect : effects) {
                            Long lValueOf13 = map.get(entertainmentEffect);
                            if (lValueOf13 == null) {
                                lValueOf13 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentEffectRealmProxy.hn(m, entertainmentEffect, map));
                            }
                            osList6.k(lValueOf13.longValue());
                        }
                    }
                } else {
                    int size6 = effects.size();
                    int i10 = 0;
                    while (i10 < size6) {
                        EntertainmentEffect entertainmentEffect2 = effects.get(i10);
                        Long lValueOf14 = map.get(entertainmentEffect2);
                        if (lValueOf14 == null) {
                            lValueOf14 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentEffectRealmProxy.hn(m, entertainmentEffect2, map));
                        }
                        osList6.V(i10, lValueOf14.longValue());
                        i10++;
                        effects = effects;
                        j19 = j19;
                        j20 = j20;
                    }
                    j21 = j19;
                    j22 = j20;
                }
                long j27 = j21;
                long j28 = j22;
                Table.nativeSetBoolean(j27, aVar.G, j28, entertainment.getReservation(), false);
                String onlineReservationTypeValue = entertainment.getOnlineReservationTypeValue();
                if (onlineReservationTypeValue != null) {
                    Table.nativeSetString(j27, aVar.H, j28, onlineReservationTypeValue, false);
                } else {
                    Table.nativeSetNull(j27, aVar.H, j28, false);
                }
                String facilityCodeForReservation = entertainment.getFacilityCodeForReservation();
                if (facilityCodeForReservation != null) {
                    Table.nativeSetString(j27, aVar.I, j28, facilityCodeForReservation, false);
                } else {
                    Table.nativeSetNull(j27, aVar.I, j28, false);
                }
                OsList osList7 = new OsList(tableN1.v(j28), aVar.J);
                W<ViewingLocation> viewingLocations = entertainment.getViewingLocations();
                if (viewingLocations == null || viewingLocations.size() != osList7.Y()) {
                    table = tableN1;
                    j23 = j27;
                    j24 = j28;
                    osList7.K();
                    if (viewingLocations != null) {
                        for (ViewingLocation viewingLocation : viewingLocations) {
                            Long lValueOf15 = map.get(viewingLocation);
                            if (lValueOf15 == null) {
                                lValueOf15 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ViewingLocationRealmProxy.hn(m, viewingLocation, map));
                            }
                            osList7.k(lValueOf15.longValue());
                        }
                    }
                } else {
                    int size7 = viewingLocations.size();
                    int i11 = 0;
                    while (i11 < size7) {
                        ViewingLocation viewingLocation2 = viewingLocations.get(i11);
                        Long lValueOf16 = map.get(viewingLocation2);
                        if (lValueOf16 == null) {
                            lValueOf16 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ViewingLocationRealmProxy.hn(m, viewingLocation2, map));
                        }
                        osList7.V(i11, lValueOf16.longValue());
                        i11++;
                        viewingLocations = viewingLocations;
                        tableN1 = tableN1;
                        j27 = j27;
                        j28 = j28;
                    }
                    table = tableN1;
                    j23 = j27;
                    j24 = j28;
                }
                nativePtr = j23;
                long j29 = j24;
                Table.nativeSetBoolean(nativePtr, aVar.K, j29, entertainment.getSpecialEvent(), false);
                Integer showRunningTime = entertainment.getShowRunningTime();
                if (showRunningTime != null) {
                    Table.nativeSetLong(nativePtr, aVar.L, j29, showRunningTime.longValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.L, j29, false);
                }
                String analyticsName = entertainment.getAnalyticsName();
                if (analyticsName != null) {
                    Table.nativeSetString(nativePtr, aVar.M, j29, analyticsName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.M, j29, false);
                }
                EntertainmentConditionV7 condition = entertainment.getCondition();
                if (condition != null) {
                    Long lValueOf17 = map.get(condition);
                    if (lValueOf17 == null) {
                        lValueOf17 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy.nn(m, condition, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.N, j29, lValueOf17.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.N, j29);
                }
                EntertainmentSchedule schedule = entertainment.getSchedule();
                if (schedule != null) {
                    Long lValueOf18 = map.get(schedule);
                    if (lValueOf18 == null) {
                        lValueOf18 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy.on(m, schedule, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.O, j29, lValueOf18.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.O, j29);
                }
                String mapId = entertainment.getMapId();
                if (mapId != null) {
                    Table.nativeSetString(nativePtr, aVar.P, j29, mapId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.P, j29, false);
                }
                Table.nativeSetLong(nativePtr, aVar.Q, j29, entertainment.getIconRes(), false);
                Table.nativeSetLong(nativePtr, aVar.R, j29, entertainment.getSelectedIconRes(), false);
                String title = entertainment.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.S, j29, title, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.S, j29, false);
                }
                j25 = j26;
                tableN1 = table;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy En(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(Entertainment.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxy;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0375  */
    /* JADX WARN: Code duplicated, block: B:103:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:104:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:106:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:107:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:110:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:111:0x03db  */
    /* JADX WARN: Code duplicated, block: B:113:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:114:0x03e9  */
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
    /* JADX WARN: Code duplicated, block: B:79:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:82:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:84:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:85:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:88:0x030a  */
    /* JADX WARN: Code duplicated, block: B:91:0x0339  */
    /* JADX WARN: Code duplicated, block: B:94:0x0344  */
    /* JADX WARN: Code duplicated, block: B:96:0x0353  */
    /* JADX WARN: Code duplicated, block: B:97:0x0357  */
    static Entertainment Fn(M m, a aVar, Entertainment entertainment, Entertainment entertainment2, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        W<Announcement> announcements;
        int i;
        W<Tag> tags;
        W<Accessibility> accessibilities;
        W<RealmString> images;
        W<RealmString> filters;
        EntertainmentType entertainmentType;
        EntertainmentType entertainmentType2;
        W<EntertainmentEffect> effects;
        W<ViewingLocation> viewingLocations;
        EntertainmentConditionV7 condition;
        EntertainmentConditionV7 entertainmentConditionV7;
        EntertainmentSchedule schedule;
        EntertainmentSchedule entertainmentSchedule;
        W w;
        ViewingLocation viewingLocation;
        ViewingLocation viewingLocation2;
        W w2;
        int i2;
        EntertainmentEffect entertainmentEffect;
        EntertainmentEffect entertainmentEffect2;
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
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(Entertainment.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(entertainment2.getId()));
        osObjectBuilder.n1(aVar.f, entertainment2.getName());
        osObjectBuilder.n1(aVar.g, entertainment2.getNameKana());
        osObjectBuilder.i1(aVar.h, Long.valueOf(entertainment2.getWeight()));
        osObjectBuilder.n1(aVar.i, entertainment2.getParkTypeValue());
        Area area = entertainment2.getArea();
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
            announcements = entertainment2.getAnnouncements();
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
            osObjectBuilder.n1(aVar.l, entertainment2.getSponsor());
            osObjectBuilder.n1(aVar.m, entertainment2.getOverview());
            tags = entertainment2.getTags();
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
            accessibilities = entertainment2.getAccessibilities();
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
            osObjectBuilder.n1(aVar.p, entertainment2.getLocationCode());
            osObjectBuilder.n1(aVar.q, entertainment2.getLatitude());
            osObjectBuilder.n1(aVar.r, entertainment2.getLongitude());
            osObjectBuilder.b1(aVar.s, Boolean.valueOf(entertainment2.getInsideMap()));
            images = entertainment2.getImages();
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
            osObjectBuilder.n1(aVar.u, entertainment2.getThumbnail());
            osObjectBuilder.b1(aVar.v, Boolean.valueOf(entertainment2.getSouvenirMedal()));
            osObjectBuilder.n1(aVar.w, entertainment2.getNote());
            filters = entertainment2.getFilters();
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
            osObjectBuilder.n1(aVar.y, entertainment2.getFacilityCode());
            osObjectBuilder.b1(aVar.z, entertainment2.getPhotoMapFlg());
            osObjectBuilder.b1(aVar.A, Boolean.valueOf(entertainment2.getStandbyPass()));
            osObjectBuilder.b1(aVar.B, Boolean.valueOf(entertainment2.getPremierAccess()));
            osObjectBuilder.b1(aVar.C, Boolean.valueOf(entertainment2.getEntryRequest()));
            osObjectBuilder.b1(aVar.D, Boolean.valueOf(entertainment2.getDummyFacility()));
            entertainmentType = entertainment2.getEntertainmentType();
            if (entertainmentType == null) {
                osObjectBuilder.k1(aVar.E);
            } else {
                entertainmentType2 = (EntertainmentType) map2.get(entertainmentType);
                if (entertainmentType2 != null) {
                    osObjectBuilder.l1(aVar.E, entertainmentType2);
                } else {
                    osObjectBuilder.l1(aVar.E, jp_tokyodisneyresort_portalapp_domain_data_EntertainmentTypeRealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_EntertainmentTypeRealmProxy.a) m2.Y().h(EntertainmentType.class), entertainmentType, true, map2, set2));
                }
            }
            effects = entertainment2.getEffects();
            if (effects != null) {
                w2 = new W();
                for (i2 = 0; i2 < effects.size(); i2++) {
                    entertainmentEffect = effects.get(i2);
                    entertainmentEffect2 = (EntertainmentEffect) map2.get(entertainmentEffect);
                    if (entertainmentEffect2 != null) {
                        w2.add(entertainmentEffect2);
                    } else {
                        w2.add(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentEffectRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_EntertainmentEffectRealmProxy.a) m2.Y().h(EntertainmentEffect.class), entertainmentEffect, true, map2, set2));
                    }
                }
                osObjectBuilder.m1(aVar.F, w2);
            } else {
                osObjectBuilder.m1(aVar.F, new W());
            }
            osObjectBuilder.b1(aVar.G, Boolean.valueOf(entertainment2.getReservation()));
            osObjectBuilder.n1(aVar.H, entertainment2.getOnlineReservationTypeValue());
            osObjectBuilder.n1(aVar.I, entertainment2.getFacilityCodeForReservation());
            viewingLocations = entertainment2.getViewingLocations();
            if (viewingLocations != null) {
                w = new W();
                for (i = 0; i < viewingLocations.size(); i++) {
                    viewingLocation = viewingLocations.get(i);
                    viewingLocation2 = (ViewingLocation) map2.get(viewingLocation);
                    if (viewingLocation2 != null) {
                        w.add(viewingLocation2);
                    } else {
                        w.add(jp_tokyodisneyresort_portalapp_domain_data_ViewingLocationRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_ViewingLocationRealmProxy.a) m2.Y().h(ViewingLocation.class), viewingLocation, true, map2, set2));
                    }
                }
                osObjectBuilder.m1(aVar.J, w);
            } else {
                osObjectBuilder.m1(aVar.J, new W());
            }
            osObjectBuilder.b1(aVar.K, Boolean.valueOf(entertainment2.getSpecialEvent()));
            osObjectBuilder.h1(aVar.L, entertainment2.getShowRunningTime());
            osObjectBuilder.n1(aVar.M, entertainment2.getAnalyticsName());
            condition = entertainment2.getCondition();
            if (condition == null) {
                osObjectBuilder.k1(aVar.N);
            } else {
                entertainmentConditionV7 = (EntertainmentConditionV7) map2.get(condition);
                if (entertainmentConditionV7 != null) {
                    osObjectBuilder.l1(aVar.N, entertainmentConditionV7);
                } else {
                    osObjectBuilder.l1(aVar.N, jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy.gn(m2, (jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy.a) m2.Y().h(EntertainmentConditionV7.class), condition, true, map2, set2));
                }
            }
            schedule = entertainment2.getSchedule();
            if (schedule == null) {
                osObjectBuilder.k1(aVar.O);
            } else {
                entertainmentSchedule = (EntertainmentSchedule) map2.get(schedule);
                if (entertainmentSchedule != null) {
                    osObjectBuilder.l1(aVar.O, entertainmentSchedule);
                } else {
                    osObjectBuilder.l1(aVar.O, jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy.hn(m2, (jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy.a) m2.Y().h(EntertainmentSchedule.class), schedule, true, map2, set2));
                }
            }
            osObjectBuilder.n1(aVar.P, entertainment2.getMapId());
            osObjectBuilder.h1(aVar.Q, Integer.valueOf(entertainment2.getIconRes()));
            osObjectBuilder.h1(aVar.R, Integer.valueOf(entertainment2.getSelectedIconRes()));
            osObjectBuilder.n1(aVar.S, entertainment2.getTitle());
            osObjectBuilder.p1();
            return entertainment;
        }
        osObjectBuilder.k1(aVar.j);
        m2 = m;
        map2 = map;
        set2 = set;
        announcements = entertainment2.getAnnouncements();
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
        osObjectBuilder.n1(aVar.l, entertainment2.getSponsor());
        osObjectBuilder.n1(aVar.m, entertainment2.getOverview());
        tags = entertainment2.getTags();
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
        accessibilities = entertainment2.getAccessibilities();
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
        osObjectBuilder.n1(aVar.p, entertainment2.getLocationCode());
        osObjectBuilder.n1(aVar.q, entertainment2.getLatitude());
        osObjectBuilder.n1(aVar.r, entertainment2.getLongitude());
        osObjectBuilder.b1(aVar.s, Boolean.valueOf(entertainment2.getInsideMap()));
        images = entertainment2.getImages();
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
        osObjectBuilder.n1(aVar.u, entertainment2.getThumbnail());
        osObjectBuilder.b1(aVar.v, Boolean.valueOf(entertainment2.getSouvenirMedal()));
        osObjectBuilder.n1(aVar.w, entertainment2.getNote());
        filters = entertainment2.getFilters();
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
        osObjectBuilder.n1(aVar.y, entertainment2.getFacilityCode());
        osObjectBuilder.b1(aVar.z, entertainment2.getPhotoMapFlg());
        osObjectBuilder.b1(aVar.A, Boolean.valueOf(entertainment2.getStandbyPass()));
        osObjectBuilder.b1(aVar.B, Boolean.valueOf(entertainment2.getPremierAccess()));
        osObjectBuilder.b1(aVar.C, Boolean.valueOf(entertainment2.getEntryRequest()));
        osObjectBuilder.b1(aVar.D, Boolean.valueOf(entertainment2.getDummyFacility()));
        entertainmentType = entertainment2.getEntertainmentType();
        if (entertainmentType == null) {
            osObjectBuilder.k1(aVar.E);
        } else {
            entertainmentType2 = (EntertainmentType) map2.get(entertainmentType);
            if (entertainmentType2 != null) {
                osObjectBuilder.l1(aVar.E, entertainmentType2);
            } else {
                osObjectBuilder.l1(aVar.E, jp_tokyodisneyresort_portalapp_domain_data_EntertainmentTypeRealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_EntertainmentTypeRealmProxy.a) m2.Y().h(EntertainmentType.class), entertainmentType, true, map2, set2));
            }
        }
        effects = entertainment2.getEffects();
        if (effects != null) {
            w2 = new W();
            while (i2 < effects.size()) {
                entertainmentEffect = effects.get(i2);
                entertainmentEffect2 = (EntertainmentEffect) map2.get(entertainmentEffect);
                if (entertainmentEffect2 != null) {
                    w2.add(entertainmentEffect2);
                } else {
                    w2.add(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentEffectRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_EntertainmentEffectRealmProxy.a) m2.Y().h(EntertainmentEffect.class), entertainmentEffect, true, map2, set2));
                }
            }
            osObjectBuilder.m1(aVar.F, w2);
        } else {
            osObjectBuilder.m1(aVar.F, new W());
        }
        osObjectBuilder.b1(aVar.G, Boolean.valueOf(entertainment2.getReservation()));
        osObjectBuilder.n1(aVar.H, entertainment2.getOnlineReservationTypeValue());
        osObjectBuilder.n1(aVar.I, entertainment2.getFacilityCodeForReservation());
        viewingLocations = entertainment2.getViewingLocations();
        if (viewingLocations != null) {
            w = new W();
            while (i < viewingLocations.size()) {
                viewingLocation = viewingLocations.get(i);
                viewingLocation2 = (ViewingLocation) map2.get(viewingLocation);
                if (viewingLocation2 != null) {
                    w.add(viewingLocation2);
                } else {
                    w.add(jp_tokyodisneyresort_portalapp_domain_data_ViewingLocationRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_ViewingLocationRealmProxy.a) m2.Y().h(ViewingLocation.class), viewingLocation, true, map2, set2));
                }
            }
            osObjectBuilder.m1(aVar.J, w);
        } else {
            osObjectBuilder.m1(aVar.J, new W());
        }
        osObjectBuilder.b1(aVar.K, Boolean.valueOf(entertainment2.getSpecialEvent()));
        osObjectBuilder.h1(aVar.L, entertainment2.getShowRunningTime());
        osObjectBuilder.n1(aVar.M, entertainment2.getAnalyticsName());
        condition = entertainment2.getCondition();
        if (condition == null) {
            osObjectBuilder.k1(aVar.N);
        } else {
            entertainmentConditionV7 = (EntertainmentConditionV7) map2.get(condition);
            if (entertainmentConditionV7 != null) {
                osObjectBuilder.l1(aVar.N, entertainmentConditionV7);
            } else {
                osObjectBuilder.l1(aVar.N, jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy.gn(m2, (jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy.a) m2.Y().h(EntertainmentConditionV7.class), condition, true, map2, set2));
            }
        }
        schedule = entertainment2.getSchedule();
        if (schedule == null) {
            osObjectBuilder.k1(aVar.O);
        } else {
            entertainmentSchedule = (EntertainmentSchedule) map2.get(schedule);
            if (entertainmentSchedule != null) {
                osObjectBuilder.l1(aVar.O, entertainmentSchedule);
            } else {
                osObjectBuilder.l1(aVar.O, jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy.hn(m2, (jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy.a) m2.Y().h(EntertainmentSchedule.class), schedule, true, map2, set2));
            }
        }
        osObjectBuilder.n1(aVar.P, entertainment2.getMapId());
        osObjectBuilder.h1(aVar.Q, Integer.valueOf(entertainment2.getIconRes()));
        osObjectBuilder.h1(aVar.R, Integer.valueOf(entertainment2.getSelectedIconRes()));
        osObjectBuilder.n1(aVar.S, entertainment2.getTitle());
        osObjectBuilder.p1();
        return entertainment;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0396  */
    /* JADX WARN: Code duplicated, block: B:102:0x039a  */
    /* JADX WARN: Code duplicated, block: B:104:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:106:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:16:0x0199  */
    /* JADX WARN: Code duplicated, block: B:19:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:21:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:22:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:26:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:29:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:31:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:32:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:36:0x0213  */
    /* JADX WARN: Code duplicated, block: B:39:0x0221  */
    /* JADX WARN: Code duplicated, block: B:41:0x0230  */
    /* JADX WARN: Code duplicated, block: B:42:0x0234  */
    /* JADX WARN: Code duplicated, block: B:46:0x0252  */
    /* JADX WARN: Code duplicated, block: B:49:0x0260  */
    /* JADX WARN: Code duplicated, block: B:51:0x026f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0273  */
    /* JADX WARN: Code duplicated, block: B:56:0x028d  */
    /* JADX WARN: Code duplicated, block: B:59:0x029b  */
    /* JADX WARN: Code duplicated, block: B:61:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:62:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:66:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:67:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:69:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:70:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:73:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:76:0x0300  */
    /* JADX WARN: Code duplicated, block: B:78:0x030f  */
    /* JADX WARN: Code duplicated, block: B:79:0x0313  */
    /* JADX WARN: Code duplicated, block: B:83:0x032f  */
    /* JADX WARN: Code duplicated, block: B:86:0x033c  */
    /* JADX WARN: Code duplicated, block: B:88:0x034b  */
    /* JADX WARN: Code duplicated, block: B:89:0x034f  */
    /* JADX WARN: Code duplicated, block: B:93:0x036c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0370  */
    /* JADX WARN: Code duplicated, block: B:96:0x0378  */
    /* JADX WARN: Code duplicated, block: B:97:0x037c  */
    public static Entertainment un(M m, a aVar, Entertainment entertainment, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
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
        EntertainmentType entertainmentType;
        EntertainmentType entertainmentType2;
        W<EntertainmentEffect> effects;
        W<ViewingLocation> viewingLocations;
        EntertainmentConditionV7 condition;
        EntertainmentConditionV7 entertainmentConditionV7;
        EntertainmentSchedule schedule;
        EntertainmentSchedule entertainmentSchedule;
        W<ViewingLocation> viewingLocations2;
        ViewingLocation viewingLocation;
        ViewingLocation viewingLocation2;
        W<EntertainmentEffect> effects2;
        int i2;
        EntertainmentEffect entertainmentEffect;
        EntertainmentEffect entertainmentEffect2;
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
        io.realm.internal.o oVar = map.get(entertainment);
        if (oVar != null) {
            return (Entertainment) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(Entertainment.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(entertainment.getId()));
        osObjectBuilder.n1(aVar.f, entertainment.getName());
        osObjectBuilder.n1(aVar.g, entertainment.getNameKana());
        osObjectBuilder.i1(aVar.h, Long.valueOf(entertainment.getWeight()));
        osObjectBuilder.n1(aVar.i, entertainment.getParkTypeValue());
        osObjectBuilder.n1(aVar.l, entertainment.getSponsor());
        osObjectBuilder.n1(aVar.m, entertainment.getOverview());
        osObjectBuilder.n1(aVar.p, entertainment.getLocationCode());
        osObjectBuilder.n1(aVar.q, entertainment.getLatitude());
        osObjectBuilder.n1(aVar.r, entertainment.getLongitude());
        osObjectBuilder.b1(aVar.s, Boolean.valueOf(entertainment.getInsideMap()));
        osObjectBuilder.n1(aVar.u, entertainment.getThumbnail());
        osObjectBuilder.b1(aVar.v, Boolean.valueOf(entertainment.getSouvenirMedal()));
        osObjectBuilder.n1(aVar.w, entertainment.getNote());
        osObjectBuilder.n1(aVar.y, entertainment.getFacilityCode());
        osObjectBuilder.b1(aVar.z, entertainment.getPhotoMapFlg());
        osObjectBuilder.b1(aVar.A, Boolean.valueOf(entertainment.getStandbyPass()));
        osObjectBuilder.b1(aVar.B, Boolean.valueOf(entertainment.getPremierAccess()));
        osObjectBuilder.b1(aVar.C, Boolean.valueOf(entertainment.getEntryRequest()));
        osObjectBuilder.b1(aVar.D, Boolean.valueOf(entertainment.getDummyFacility()));
        osObjectBuilder.b1(aVar.G, Boolean.valueOf(entertainment.getReservation()));
        osObjectBuilder.n1(aVar.H, entertainment.getOnlineReservationTypeValue());
        osObjectBuilder.n1(aVar.I, entertainment.getFacilityCodeForReservation());
        osObjectBuilder.b1(aVar.K, Boolean.valueOf(entertainment.getSpecialEvent()));
        osObjectBuilder.h1(aVar.L, entertainment.getShowRunningTime());
        osObjectBuilder.n1(aVar.M, entertainment.getAnalyticsName());
        osObjectBuilder.n1(aVar.P, entertainment.getMapId());
        osObjectBuilder.h1(aVar.Q, Integer.valueOf(entertainment.getIconRes()));
        osObjectBuilder.h1(aVar.R, Integer.valueOf(entertainment.getSelectedIconRes()));
        osObjectBuilder.n1(aVar.S, entertainment.getTitle());
        jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn = En(m, osObjectBuilder.o1());
        map.put(entertainment, jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn);
        Area area = entertainment.getArea();
        if (area != null) {
            Area area2 = (Area) map.get(area);
            if (area2 != null) {
                jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn.P(area2);
            } else {
                m2 = m;
                z2 = z;
                Map map3 = map;
                set2 = set;
                jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn.P(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.a) m.Y().h(Area.class), area, z2, map3, set2));
                map2 = map3;
            }
            announcements = entertainment.getAnnouncements();
            if (announcements != null) {
                announcements2 = jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn.getAnnouncements();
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
            tags = entertainment.getTags();
            if (tags != null) {
                tags2 = jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn.getTags();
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
            accessibilities = entertainment.getAccessibilities();
            if (accessibilities != null) {
                accessibilities2 = jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn.getAccessibilities();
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
            images = entertainment.getImages();
            if (images != null) {
                images2 = jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn.getImages();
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
            filters = entertainment.getFilters();
            if (filters != null) {
                filters2 = jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn.getFilters();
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
            entertainmentType = entertainment.getEntertainmentType();
            if (entertainmentType == null) {
                jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn.yd(null);
            } else {
                entertainmentType2 = (EntertainmentType) map2.get(entertainmentType);
                if (entertainmentType2 != null) {
                    jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn.yd(entertainmentType2);
                } else {
                    jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn.yd(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentTypeRealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_EntertainmentTypeRealmProxy.a) m2.Y().h(EntertainmentType.class), entertainmentType, z2, map2, set2));
                }
            }
            effects = entertainment.getEffects();
            if (effects != null) {
                effects2 = jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn.getEffects();
                effects2.clear();
                for (i2 = 0; i2 < effects.size(); i2++) {
                    entertainmentEffect = effects.get(i2);
                    entertainmentEffect2 = (EntertainmentEffect) map2.get(entertainmentEffect);
                    if (entertainmentEffect2 != null) {
                        effects2.add(entertainmentEffect2);
                    } else {
                        effects2.add(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentEffectRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_EntertainmentEffectRealmProxy.a) m2.Y().h(EntertainmentEffect.class), entertainmentEffect, z2, map2, set2));
                    }
                }
            }
            viewingLocations = entertainment.getViewingLocations();
            if (viewingLocations != null) {
                viewingLocations2 = jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn.getViewingLocations();
                viewingLocations2.clear();
                for (i = 0; i < viewingLocations.size(); i++) {
                    viewingLocation = viewingLocations.get(i);
                    viewingLocation2 = (ViewingLocation) map2.get(viewingLocation);
                    if (viewingLocation2 != null) {
                        viewingLocations2.add(viewingLocation2);
                    } else {
                        viewingLocations2.add(jp_tokyodisneyresort_portalapp_domain_data_ViewingLocationRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_ViewingLocationRealmProxy.a) m2.Y().h(ViewingLocation.class), viewingLocation, z2, map2, set2));
                    }
                }
            }
            condition = entertainment.getCondition();
            if (condition == null) {
                jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn.Vi(null);
            } else {
                entertainmentConditionV7 = (EntertainmentConditionV7) map2.get(condition);
                if (entertainmentConditionV7 != null) {
                    jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn.Vi(entertainmentConditionV7);
                } else {
                    jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn.Vi(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy.gn(m2, (jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy.a) m2.Y().h(EntertainmentConditionV7.class), condition, z2, map2, set2));
                }
            }
            schedule = entertainment.getSchedule();
            if (schedule == null) {
                jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn.Jj(null);
                return jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn;
            }
            entertainmentSchedule = (EntertainmentSchedule) map2.get(schedule);
            if (entertainmentSchedule != null) {
                jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn.Jj(entertainmentSchedule);
                return jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn;
            }
            jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn.Jj(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy.hn(m2, (jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy.a) m2.Y().h(EntertainmentSchedule.class), schedule, z2, map2, set2));
            return jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn.P(null);
        m2 = m;
        z2 = z;
        map2 = map;
        set2 = set;
        announcements = entertainment.getAnnouncements();
        if (announcements != null) {
            announcements2 = jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn.getAnnouncements();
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
        tags = entertainment.getTags();
        if (tags != null) {
            tags2 = jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn.getTags();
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
        accessibilities = entertainment.getAccessibilities();
        if (accessibilities != null) {
            accessibilities2 = jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn.getAccessibilities();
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
        images = entertainment.getImages();
        if (images != null) {
            images2 = jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn.getImages();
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
        filters = entertainment.getFilters();
        if (filters != null) {
            filters2 = jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn.getFilters();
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
        entertainmentType = entertainment.getEntertainmentType();
        if (entertainmentType == null) {
            jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn.yd(null);
        } else {
            entertainmentType2 = (EntertainmentType) map2.get(entertainmentType);
            if (entertainmentType2 != null) {
                jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn.yd(entertainmentType2);
            } else {
                jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn.yd(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentTypeRealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_EntertainmentTypeRealmProxy.a) m2.Y().h(EntertainmentType.class), entertainmentType, z2, map2, set2));
            }
        }
        effects = entertainment.getEffects();
        if (effects != null) {
            effects2 = jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn.getEffects();
            effects2.clear();
            while (i2 < effects.size()) {
                entertainmentEffect = effects.get(i2);
                entertainmentEffect2 = (EntertainmentEffect) map2.get(entertainmentEffect);
                if (entertainmentEffect2 != null) {
                    effects2.add(entertainmentEffect2);
                } else {
                    effects2.add(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentEffectRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_EntertainmentEffectRealmProxy.a) m2.Y().h(EntertainmentEffect.class), entertainmentEffect, z2, map2, set2));
                }
            }
        }
        viewingLocations = entertainment.getViewingLocations();
        if (viewingLocations != null) {
            viewingLocations2 = jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn.getViewingLocations();
            viewingLocations2.clear();
            while (i < viewingLocations.size()) {
                viewingLocation = viewingLocations.get(i);
                viewingLocation2 = (ViewingLocation) map2.get(viewingLocation);
                if (viewingLocation2 != null) {
                    viewingLocations2.add(viewingLocation2);
                } else {
                    viewingLocations2.add(jp_tokyodisneyresort_portalapp_domain_data_ViewingLocationRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_ViewingLocationRealmProxy.a) m2.Y().h(ViewingLocation.class), viewingLocation, z2, map2, set2));
                }
            }
        }
        condition = entertainment.getCondition();
        if (condition == null) {
            jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn.Vi(null);
        } else {
            entertainmentConditionV7 = (EntertainmentConditionV7) map2.get(condition);
            if (entertainmentConditionV7 != null) {
                jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn.Vi(entertainmentConditionV7);
            } else {
                jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn.Vi(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy.gn(m2, (jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy.a) m2.Y().h(EntertainmentConditionV7.class), condition, z2, map2, set2));
            }
        }
        schedule = entertainment.getSchedule();
        if (schedule == null) {
            jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn.Jj(null);
            return jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn;
        }
        entertainmentSchedule = (EntertainmentSchedule) map2.get(schedule);
        if (entertainmentSchedule != null) {
            jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn.Jj(entertainmentSchedule);
            return jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn.Jj(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy.hn(m2, (jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy.a) m2.Y().h(EntertainmentSchedule.class), schedule, z2, map2, set2));
        return jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxyEn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Entertainment vn(M m, a aVar, Entertainment entertainment, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((entertainment instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entertainment)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entertainment;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return entertainment;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(entertainment);
        if (oVar2 != null) {
            return (Entertainment) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxy = null;
        if (z) {
            Table tableN1 = m.n1(Entertainment.class);
            long jG = tableN1.g(aVar.e, entertainment.getId());
            if (jG == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jG), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy();
                    map.put(entertainment, jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxy);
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
        return z2 ? Fn(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_entertainmentrealmproxy, entertainment, map, set) : un(m, aVar, entertainment, z, map, set);
    }

    public static a wn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Entertainment xn(Entertainment entertainment, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        Entertainment entertainment2;
        if (i > i2 || entertainment == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(entertainment);
        if (aVar == null) {
            entertainment2 = new Entertainment();
            map.put(entertainment, new io.realm.internal.o.a<>(i, entertainment2));
        } else {
            if (i >= aVar.a) {
                return (Entertainment) aVar.b;
            }
            Entertainment entertainment3 = (Entertainment) aVar.b;
            aVar.a = i;
            entertainment2 = entertainment3;
        }
        entertainment2.d(entertainment.getId());
        entertainment2.b(entertainment.getName());
        entertainment2.R(entertainment.getNameKana());
        entertainment2.h(entertainment.getWeight());
        entertainment2.l(entertainment.getParkTypeValue());
        int i3 = i + 1;
        entertainment2.P(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.en(entertainment.getArea(), i3, i2, map));
        if (i == i2) {
            entertainment2.D0(null);
        } else {
            W<Announcement> announcements = entertainment.getAnnouncements();
            W<Announcement> w = new W<>();
            entertainment2.D0(w);
            int size = announcements.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.dn(announcements.get(i4), i3, i2, map));
            }
        }
        entertainment2.X(entertainment.getSponsor());
        entertainment2.J0(entertainment.getOverview());
        if (i == i2) {
            entertainment2.z0(null);
        } else {
            W<Tag> tags = entertainment.getTags();
            W<Tag> w2 = new W<>();
            entertainment2.z0(w2);
            int size2 = tags.size();
            for (int i9 = 0; i9 < size2; i9++) {
                w2.add(jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.cn(tags.get(i9), i3, i2, map));
            }
        }
        if (i == i2) {
            entertainment2.L0(null);
        } else {
            W<Accessibility> accessibilities = entertainment.getAccessibilities();
            W<Accessibility> w3 = new W<>();
            entertainment2.L0(w3);
            int size3 = accessibilities.size();
            for (int i10 = 0; i10 < size3; i10++) {
                w3.add(jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.dn(accessibilities.get(i10), i3, i2, map));
            }
        }
        entertainment2.M0(entertainment.getLocationCode());
        entertainment2.p(entertainment.getLatitude());
        entertainment2.o(entertainment.getLongitude());
        entertainment2.t(entertainment.getInsideMap());
        if (i == i2) {
            entertainment2.U(null);
        } else {
            W<RealmString> images = entertainment.getImages();
            W<RealmString> w8 = new W<>();
            entertainment2.U(w8);
            int size4 = images.size();
            for (int i11 = 0; i11 < size4; i11++) {
                w8.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(images.get(i11), i3, i2, map));
            }
        }
        entertainment2.S(entertainment.getThumbnail());
        entertainment2.r0(entertainment.getSouvenirMedal());
        entertainment2.e0(entertainment.getNote());
        if (i == i2) {
            entertainment2.m0(null);
        } else {
            W<RealmString> filters = entertainment.getFilters();
            W<RealmString> w9 = new W<>();
            entertainment2.m0(w9);
            int size5 = filters.size();
            for (int i12 = 0; i12 < size5; i12++) {
                w9.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(filters.get(i12), i3, i2, map));
            }
        }
        entertainment2.g(entertainment.getFacilityCode());
        entertainment2.T0(entertainment.getPhotoMapFlg());
        entertainment2.S0(entertainment.getStandbyPass());
        entertainment2.I0(entertainment.getPremierAccess());
        entertainment2.b0(entertainment.getEntryRequest());
        entertainment2.y0(entertainment.getDummyFacility());
        entertainment2.yd(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentTypeRealmProxy.en(entertainment.getEntertainmentType(), i3, i2, map));
        if (i == i2) {
            entertainment2.L6(null);
        } else {
            W<EntertainmentEffect> effects = entertainment.getEffects();
            W<EntertainmentEffect> w10 = new W<>();
            entertainment2.L6(w10);
            int size6 = effects.size();
            for (int i13 = 0; i13 < size6; i13++) {
                w10.add(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentEffectRealmProxy.cn(effects.get(i13), i3, i2, map));
            }
        }
        entertainment2.N2(entertainment.getReservation());
        entertainment2.B2(entertainment.getOnlineReservationTypeValue());
        entertainment2.J2(entertainment.getFacilityCodeForReservation());
        if (i == i2) {
            entertainment2.Cm(null);
        } else {
            W<ViewingLocation> viewingLocations = entertainment.getViewingLocations();
            W<ViewingLocation> w11 = new W<>();
            entertainment2.Cm(w11);
            int size7 = viewingLocations.size();
            for (int i14 = 0; i14 < size7; i14++) {
                w11.add(jp_tokyodisneyresort_portalapp_domain_data_ViewingLocationRealmProxy.cn(viewingLocations.get(i14), i3, i2, map));
            }
        }
        entertainment2.Sm(entertainment.getSpecialEvent());
        entertainment2.a5(entertainment.getShowRunningTime());
        entertainment2.q(entertainment.getAnalyticsName());
        entertainment2.Vi(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxy.in(entertainment.getCondition(), i3, i2, map));
        entertainment2.Jj(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy.jn(entertainment.getSchedule(), i3, i2, map));
        entertainment2.z(entertainment.getMapId());
        entertainment2.y(entertainment.getIconRes());
        entertainment2.x(entertainment.getSelectedIconRes());
        entertainment2.i(entertainment.getTitle());
        return entertainment2;
    }

    private static OsObjectSchemaInfo yn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "Entertainment", false, 41, 0);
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
        bVar.a("", "entertainmentType", realmFieldType3, "EntertainmentType");
        bVar.a("", "effects", realmFieldType4, "EntertainmentEffect");
        bVar.b("", "reservation", realmFieldType5, false, false, true);
        bVar.b("", "onlineReservationTypeValue", realmFieldType2, false, false, false);
        bVar.b("", "facilityCodeForReservation", realmFieldType2, false, false, false);
        bVar.a("", "viewingLocations", realmFieldType4, "ViewingLocation");
        bVar.b("", "specialEvent", realmFieldType5, false, false, true);
        bVar.b("", "showRunningTime", realmFieldType, false, false, false);
        bVar.b("", "analyticsName", realmFieldType2, false, false, true);
        bVar.a("", "condition", realmFieldType3, "EntertainmentConditionV7");
        bVar.a("", "schedule", realmFieldType3, "EntertainmentSchedule");
        bVar.b("", "mapId", realmFieldType2, false, false, true);
        bVar.b("", "iconRes", realmFieldType, false, false, true);
        bVar.b("", "selectedIconRes", realmFieldType, false, false, true);
        bVar.b("", "title", realmFieldType2, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo zn() {
        return Y;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void B2(String str) {
        if (!this.Q.g()) {
            this.Q.e().i();
            if (str == null) {
                this.Q.f().n(this.P.H);
                return;
            } else {
                this.Q.f().a(this.P.H, str);
                return;
            }
        }
        if (this.Q.c()) {
            io.realm.internal.q qVarF = this.Q.f();
            if (str == null) {
                qVarF.b().N(this.P.H, qVarF.T(), true);
            } else {
                qVarF.b().O(this.P.H, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: B6 */
    public EntertainmentSchedule getSchedule() {
        this.Q.e().i();
        if (this.Q.f().N(this.P.O)) {
            return null;
        }
        return (EntertainmentSchedule) this.Q.e().Q(EntertainmentSchedule.class, this.Q.f().q(this.P.O), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: Be */
    public boolean getSpecialEvent() {
        this.Q.e().i();
        return this.Q.f().D(this.P.K);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: C */
    public String getMapId() {
        this.Q.e().i();
        return this.Q.f().O(this.P.P);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: C0 */
    public W<Tag> getTags() {
        this.Q.e().i();
        W<Tag> w = this.S;
        if (w != null) {
            return w;
        }
        W<Tag> w2 = new W<>(Tag.class, this.Q.f().G(this.P.n), this.Q.e());
        this.S = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void Cm(W<ViewingLocation> w) {
        int i = 0;
        if (this.Q.g()) {
            if (!this.Q.c() || this.Q.d().contains("viewingLocations")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.Q.e();
                W<ViewingLocation> w2 = new W<>();
                for (ViewingLocation viewingLocation : w) {
                    if (viewingLocation == null || AbstractC1490c0.Wm(viewingLocation)) {
                        w2.add(viewingLocation);
                    } else {
                        w2.add((ViewingLocation) m.Z0(viewingLocation, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.Q.e().i();
        OsList osListG = this.Q.f().G(this.P.J);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (ViewingLocation) w.get(i);
                this.Q.b(z);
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
            Z z2 = (ViewingLocation) w.get(i);
            this.Q.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: D */
    public int getSelectedIconRes() {
        this.Q.e().i();
        return (int) this.Q.f().E(this.P.R);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void D0(W<Announcement> w) {
        int i = 0;
        if (this.Q.g()) {
            if (!this.Q.c() || this.Q.d().contains("announcements")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.Q.e();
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
        this.Q.e().i();
        OsList osListG = this.Q.f().G(this.P.k);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (Announcement) w.get(i);
                this.Q.b(z);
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
            this.Q.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: G1 */
    public EntertainmentConditionV7 getCondition() {
        this.Q.e().i();
        if (this.Q.f().N(this.P.N)) {
            return null;
        }
        return (EntertainmentConditionV7) this.Q.e().Q(EntertainmentConditionV7.class, this.Q.f().q(this.P.N), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: H0 */
    public String getOverview() {
        this.Q.e().i();
        return this.Q.f().O(this.P.m);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void I0(boolean z) {
        if (!this.Q.g()) {
            this.Q.e().i();
            this.Q.f().x(this.P.B, z);
        } else if (this.Q.c()) {
            io.realm.internal.q qVarF = this.Q.f();
            qVarF.b().I(this.P.B, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void J0(String str) {
        if (!this.Q.g()) {
            this.Q.e().i();
            if (str == null) {
                this.Q.f().n(this.P.m);
                return;
            } else {
                this.Q.f().a(this.P.m, str);
                return;
            }
        }
        if (this.Q.c()) {
            io.realm.internal.q qVarF = this.Q.f();
            if (str == null) {
                qVarF.b().N(this.P.m, qVarF.T(), true);
            } else {
                qVarF.b().O(this.P.m, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void J2(String str) {
        if (!this.Q.g()) {
            this.Q.e().i();
            if (str == null) {
                this.Q.f().n(this.P.I);
                return;
            } else {
                this.Q.f().a(this.P.I, str);
                return;
            }
        }
        if (this.Q.c()) {
            io.realm.internal.q qVarF = this.Q.f();
            if (str == null) {
                qVarF.b().N(this.P.I, qVarF.T(), true);
            } else {
                qVarF.b().O(this.P.I, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: Jg */
    public W<ViewingLocation> getViewingLocations() {
        this.Q.e().i();
        W<ViewingLocation> w = this.X;
        if (w != null) {
            return w;
        }
        W<ViewingLocation> w2 = new W<>(ViewingLocation.class, this.Q.f().G(this.P.J), this.Q.e());
        this.X = w2;
        return w2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void Jj(EntertainmentSchedule entertainmentSchedule) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.Q.e();
        if (!this.Q.g()) {
            this.Q.e().i();
            if (entertainmentSchedule == 0) {
                this.Q.f().J(this.P.O);
                return;
            } else {
                this.Q.b(entertainmentSchedule);
                this.Q.f().i(this.P.O, ((io.realm.internal.o) entertainmentSchedule).wd().f().T());
                return;
            }
        }
        if (this.Q.c()) {
            if (this.Q.d().contains("schedule")) {
                abstractC1490c0 = entertainmentSchedule;
                return;
            }
            if (entertainmentSchedule != 0) {
                boolean zWm = AbstractC1490c0.Wm(entertainmentSchedule);
                abstractC1490c0 = entertainmentSchedule;
                if (!zWm) {
                    abstractC1490c0 = (EntertainmentSchedule) m.b1(entertainmentSchedule, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.Q.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.P.O);
            } else {
                this.Q.b(abstractC1490c0);
                qVarF.b().L(this.P.O, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.Q != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.P = (a) dVar.c();
        J<Entertainment> j = new J<>(this);
        this.Q = j;
        j.m(dVar.e());
        this.Q.n(dVar.f());
        this.Q.j(dVar.b());
        this.Q.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void L0(W<Accessibility> w) {
        int i = 0;
        if (this.Q.g()) {
            if (!this.Q.c() || this.Q.d().contains("accessibilities")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.Q.e();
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
        this.Q.e().i();
        OsList osListG = this.Q.f().G(this.P.o);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (Accessibility) w.get(i);
                this.Q.b(z);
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
            this.Q.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void L6(W<EntertainmentEffect> w) {
        int i = 0;
        if (this.Q.g()) {
            if (!this.Q.c() || this.Q.d().contains("effects")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.Q.e();
                W<EntertainmentEffect> w2 = new W<>();
                for (EntertainmentEffect entertainmentEffect : w) {
                    if (entertainmentEffect == null || AbstractC1490c0.Wm(entertainmentEffect)) {
                        w2.add(entertainmentEffect);
                    } else {
                        w2.add((EntertainmentEffect) m.b1(entertainmentEffect, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.Q.e().i();
        OsList osListG = this.Q.f().G(this.P.F);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (EntertainmentEffect) w.get(i);
                this.Q.b(z);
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
            Z z2 = (EntertainmentEffect) w.get(i);
            this.Q.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: M */
    public Area getArea() {
        this.Q.e().i();
        if (this.Q.f().N(this.P.j)) {
            return null;
        }
        return (Area) this.Q.e().Q(Area.class, this.Q.f().q(this.P.j), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void M0(String str) {
        if (!this.Q.g()) {
            this.Q.e().i();
            if (str == null) {
                this.Q.f().n(this.P.p);
                return;
            } else {
                this.Q.f().a(this.P.p, str);
                return;
            }
        }
        if (this.Q.c()) {
            io.realm.internal.q qVarF = this.Q.f();
            if (str == null) {
                qVarF.b().N(this.P.p, qVarF.T(), true);
            } else {
                qVarF.b().O(this.P.p, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: N0 */
    public W<Accessibility> getAccessibilities() {
        this.Q.e().i();
        W<Accessibility> w = this.T;
        if (w != null) {
            return w;
        }
        W<Accessibility> w2 = new W<>(Accessibility.class, this.Q.f().G(this.P.o), this.Q.e());
        this.T = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void N2(boolean z) {
        if (!this.Q.g()) {
            this.Q.e().i();
            this.Q.f().x(this.P.G, z);
        } else if (this.Q.c()) {
            io.realm.internal.q qVarF = this.Q.f();
            qVarF.b().I(this.P.G, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: O */
    public String getThumbnail() {
        this.Q.e().i();
        return this.Q.f().O(this.P.u);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: O0 */
    public Boolean getPhotoMapFlg() {
        this.Q.e().i();
        if (this.Q.f().k(this.P.z)) {
            return null;
        }
        return Boolean.valueOf(this.Q.f().D(this.P.z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void P(Area area) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.Q.e();
        if (!this.Q.g()) {
            this.Q.e().i();
            if (area == 0) {
                this.Q.f().J(this.P.j);
                return;
            } else {
                this.Q.b(area);
                this.Q.f().i(this.P.j, ((io.realm.internal.o) area).wd().f().T());
                return;
            }
        }
        if (this.Q.c()) {
            if (this.Q.d().contains("area")) {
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
            io.realm.internal.q qVarF = this.Q.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.P.j);
            } else {
                this.Q.b(abstractC1490c0);
                qVarF.b().L(this.P.j, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: Q */
    public String getNameKana() {
        this.Q.e().i();
        return this.Q.f().O(this.P.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void R(String str) {
        if (!this.Q.g()) {
            this.Q.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'nameKana' to null.");
            }
            this.Q.f().a(this.P.g, str);
            return;
        }
        if (this.Q.c()) {
            io.realm.internal.q qVarF = this.Q.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'nameKana' to null.");
            }
            qVarF.b().O(this.P.g, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: R0 */
    public W<Announcement> getAnnouncements() {
        this.Q.e().i();
        W<Announcement> w = this.R;
        if (w != null) {
            return w;
        }
        W<Announcement> w2 = new W<>(Announcement.class, this.Q.f().G(this.P.k), this.Q.e());
        this.R = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void S(String str) {
        if (!this.Q.g()) {
            this.Q.e().i();
            if (str == null) {
                this.Q.f().n(this.P.u);
                return;
            } else {
                this.Q.f().a(this.P.u, str);
                return;
            }
        }
        if (this.Q.c()) {
            io.realm.internal.q qVarF = this.Q.f();
            if (str == null) {
                qVarF.b().N(this.P.u, qVarF.T(), true);
            } else {
                qVarF.b().O(this.P.u, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void S0(boolean z) {
        if (!this.Q.g()) {
            this.Q.e().i();
            this.Q.f().x(this.P.A, z);
        } else if (this.Q.c()) {
            io.realm.internal.q qVarF = this.Q.f();
            qVarF.b().I(this.P.A, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void Sm(boolean z) {
        if (!this.Q.g()) {
            this.Q.e().i();
            this.Q.f().x(this.P.K, z);
        } else if (this.Q.c()) {
            io.realm.internal.q qVarF = this.Q.f();
            qVarF.b().I(this.P.K, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: T */
    public boolean getEntryRequest() {
        this.Q.e().i();
        return this.Q.f().D(this.P.C);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void T0(Boolean bool) {
        if (!this.Q.g()) {
            this.Q.e().i();
            if (bool == null) {
                this.Q.f().n(this.P.z);
                return;
            } else {
                this.Q.f().x(this.P.z, bool.booleanValue());
                return;
            }
        }
        if (this.Q.c()) {
            io.realm.internal.q qVarF = this.Q.f();
            if (bool == null) {
                qVarF.b().N(this.P.z, qVarF.T(), true);
            } else {
                qVarF.b().I(this.P.z, qVarF.T(), bool.booleanValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void U(W<RealmString> w) {
        int i = 0;
        if (this.Q.g()) {
            if (!this.Q.c() || this.Q.d().contains("images")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.Q.e();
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
        this.Q.e().i();
        OsList osListG = this.Q.f().G(this.P.t);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.Q.b(z);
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
            this.Q.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void Vi(EntertainmentConditionV7 entertainmentConditionV7) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.Q.e();
        if (!this.Q.g()) {
            this.Q.e().i();
            if (entertainmentConditionV7 == 0) {
                this.Q.f().J(this.P.N);
                return;
            } else {
                this.Q.b(entertainmentConditionV7);
                this.Q.f().i(this.P.N, ((io.realm.internal.o) entertainmentConditionV7).wd().f().T());
                return;
            }
        }
        if (this.Q.c()) {
            if (this.Q.d().contains("condition")) {
                abstractC1490c0 = entertainmentConditionV7;
                return;
            }
            if (entertainmentConditionV7 != 0) {
                boolean zWm = AbstractC1490c0.Wm(entertainmentConditionV7);
                abstractC1490c0 = entertainmentConditionV7;
                if (!zWm) {
                    abstractC1490c0 = (EntertainmentConditionV7) m.b1(entertainmentConditionV7, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.Q.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.P.N);
            } else {
                this.Q.b(abstractC1490c0);
                qVarF.b().L(this.P.N, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: W */
    public String getSponsor() {
        this.Q.e().i();
        return this.Q.f().O(this.P.l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void X(String str) {
        if (!this.Q.g()) {
            this.Q.e().i();
            if (str == null) {
                this.Q.f().n(this.P.l);
                return;
            } else {
                this.Q.f().a(this.P.l, str);
                return;
            }
        }
        if (this.Q.c()) {
            io.realm.internal.q qVarF = this.Q.f();
            if (str == null) {
                qVarF.b().N(this.P.l, qVarF.T(), true);
            } else {
                qVarF.b().O(this.P.l, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: X4 */
    public Integer getShowRunningTime() {
        this.Q.e().i();
        if (this.Q.f().k(this.P.L)) {
            return null;
        }
        return Integer.valueOf((int) this.Q.f().E(this.P.L));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: Z */
    public W<RealmString> getImages() {
        this.Q.e().i();
        W<RealmString> w = this.U;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.Q.f().G(this.P.t), this.Q.e());
        this.U = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: a */
    public long getId() {
        this.Q.e().i();
        return this.Q.f().E(this.P.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void a5(Integer num) {
        if (!this.Q.g()) {
            this.Q.e().i();
            if (num == null) {
                this.Q.f().n(this.P.L);
                return;
            } else {
                this.Q.f().j(this.P.L, num.intValue());
                return;
            }
        }
        if (this.Q.c()) {
            io.realm.internal.q qVarF = this.Q.f();
            if (num == null) {
                qVarF.b().N(this.P.L, qVarF.T(), true);
            } else {
                qVarF.b().M(this.P.L, qVarF.T(), num.intValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void b(String str) {
        if (!this.Q.g()) {
            this.Q.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            this.Q.f().a(this.P.f, str);
            return;
        }
        if (this.Q.c()) {
            io.realm.internal.q qVarF = this.Q.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            qVarF.b().O(this.P.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void b0(boolean z) {
        if (!this.Q.g()) {
            this.Q.e().i();
            this.Q.f().x(this.P.C, z);
        } else if (this.Q.c()) {
            io.realm.internal.q qVarF = this.Q.f();
            qVarF.b().I(this.P.C, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.Q.e().i();
        return this.Q.f().O(this.P.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void d(long j) {
        if (this.Q.g()) {
            return;
        }
        this.Q.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: e */
    public long getWeight() {
        this.Q.e().i();
        return this.Q.f().E(this.P.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void e0(String str) {
        if (!this.Q.g()) {
            this.Q.e().i();
            if (str == null) {
                this.Q.f().n(this.P.w);
                return;
            } else {
                this.Q.f().a(this.P.w, str);
                return;
            }
        }
        if (this.Q.c()) {
            io.realm.internal.q qVarF = this.Q.f();
            if (str == null) {
                qVarF.b().N(this.P.w, qVarF.T(), true);
            } else {
                qVarF.b().O(this.P.w, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: f */
    public String getFacilityCode() {
        this.Q.e().i();
        return this.Q.f().O(this.P.y);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: f0 */
    public boolean getPremierAccess() {
        this.Q.e().i();
        return this.Q.f().D(this.P.B);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void g(String str) {
        if (!this.Q.g()) {
            this.Q.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            this.Q.f().a(this.P.y, str);
            return;
        }
        if (this.Q.c()) {
            io.realm.internal.q qVarF = this.Q.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            qVarF.b().O(this.P.y, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: g0 */
    public String getNote() {
        this.Q.e().i();
        return this.Q.f().O(this.P.w);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void h(long j) {
        if (!this.Q.g()) {
            this.Q.e().i();
            this.Q.f().j(this.P.h, j);
        } else if (this.Q.c()) {
            io.realm.internal.q qVarF = this.Q.f();
            qVarF.b().M(this.P.h, qVarF.T(), j, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void i(String str) {
        if (!this.Q.g()) {
            this.Q.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            this.Q.f().a(this.P.S, str);
            return;
        }
        if (this.Q.c()) {
            io.realm.internal.q qVarF = this.Q.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            qVarF.b().O(this.P.S, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: j */
    public String getTitle() {
        this.Q.e().i();
        return this.Q.f().O(this.P.S);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: k */
    public String getParkTypeValue() {
        this.Q.e().i();
        return this.Q.f().O(this.P.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void l(String str) {
        if (!this.Q.g()) {
            this.Q.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'parkTypeValue' to null.");
            }
            this.Q.f().a(this.P.i, str);
            return;
        }
        if (this.Q.c()) {
            io.realm.internal.q qVarF = this.Q.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'parkTypeValue' to null.");
            }
            qVarF.b().O(this.P.i, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: m */
    public String getLatitude() {
        this.Q.e().i();
        return this.Q.f().O(this.P.q);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void m0(W<RealmString> w) {
        int i = 0;
        if (this.Q.g()) {
            if (!this.Q.c() || this.Q.d().contains("filters")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.Q.e();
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
        this.Q.e().i();
        OsList osListG = this.Q.f().G(this.P.x);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.Q.b(z);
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
            this.Q.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: n */
    public String getLongitude() {
        this.Q.e().i();
        return this.Q.f().O(this.P.r);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: n0 */
    public W<RealmString> getFilters() {
        this.Q.e().i();
        W<RealmString> w = this.V;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.Q.f().G(this.P.x), this.Q.e());
        this.V = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: n2 */
    public boolean getReservation() {
        this.Q.e().i();
        return this.Q.f().D(this.P.G);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void o(String str) {
        if (!this.Q.g()) {
            this.Q.e().i();
            if (str == null) {
                this.Q.f().n(this.P.r);
                return;
            } else {
                this.Q.f().a(this.P.r, str);
                return;
            }
        }
        if (this.Q.c()) {
            io.realm.internal.q qVarF = this.Q.f();
            if (str == null) {
                qVarF.b().N(this.P.r, qVarF.T(), true);
            } else {
                qVarF.b().O(this.P.r, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: o0 */
    public boolean getStandbyPass() {
        this.Q.e().i();
        return this.Q.f().D(this.P.A);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void p(String str) {
        if (!this.Q.g()) {
            this.Q.e().i();
            if (str == null) {
                this.Q.f().n(this.P.q);
                return;
            } else {
                this.Q.f().a(this.P.q, str);
                return;
            }
        }
        if (this.Q.c()) {
            io.realm.internal.q qVarF = this.Q.f();
            if (str == null) {
                qVarF.b().N(this.P.q, qVarF.T(), true);
            } else {
                qVarF.b().O(this.P.q, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: pi */
    public EntertainmentType getEntertainmentType() {
        this.Q.e().i();
        if (this.Q.f().N(this.P.E)) {
            return null;
        }
        return (EntertainmentType) this.Q.e().Q(EntertainmentType.class, this.Q.f().q(this.P.E), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void q(String str) {
        if (!this.Q.g()) {
            this.Q.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'analyticsName' to null.");
            }
            this.Q.f().a(this.P.M, str);
            return;
        }
        if (this.Q.c()) {
            io.realm.internal.q qVarF = this.Q.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'analyticsName' to null.");
            }
            qVarF.b().O(this.P.M, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: q0 */
    public boolean getSouvenirMedal() {
        this.Q.e().i();
        return this.Q.f().D(this.P.v);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: r */
    public String getAnalyticsName() {
        this.Q.e().i();
        return this.Q.f().O(this.P.M);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void r0(boolean z) {
        if (!this.Q.g()) {
            this.Q.e().i();
            this.Q.f().x(this.P.v, z);
        } else if (this.Q.c()) {
            io.realm.internal.q qVarF = this.Q.f();
            qVarF.b().I(this.P.v, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: s */
    public boolean getInsideMap() {
        this.Q.e().i();
        return this.Q.f().D(this.P.s);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void t(boolean z) {
        if (!this.Q.g()) {
            this.Q.e().i();
            this.Q.f().x(this.P.s, z);
        } else if (this.Q.c()) {
            io.realm.internal.q qVarF = this.Q.f();
            qVarF.b().I(this.P.s, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: u0 */
    public String getLocationCode() {
        this.Q.e().i();
        return this.Q.f().O(this.P.p);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: u2 */
    public String getOnlineReservationTypeValue() {
        this.Q.e().i();
        return this.Q.f().O(this.P.H);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: v */
    public int getIconRes() {
        this.Q.e().i();
        return (int) this.Q.f().E(this.P.Q);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: w6 */
    public W<EntertainmentEffect> getEffects() {
        this.Q.e().i();
        W<EntertainmentEffect> w = this.W;
        if (w != null) {
            return w;
        }
        W<EntertainmentEffect> w2 = new W<>(EntertainmentEffect.class, this.Q.f().G(this.P.F), this.Q.e());
        this.W = w2;
        return w2;
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.Q;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void x(int i) {
        if (!this.Q.g()) {
            this.Q.e().i();
            this.Q.f().j(this.P.R, i);
        } else if (this.Q.c()) {
            io.realm.internal.q qVarF = this.Q.f();
            qVarF.b().M(this.P.R, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: x0 */
    public boolean getDummyFacility() {
        this.Q.e().i();
        return this.Q.f().D(this.P.D);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void y(int i) {
        if (!this.Q.g()) {
            this.Q.e().i();
            this.Q.f().j(this.P.Q, i);
        } else if (this.Q.c()) {
            io.realm.internal.q qVarF = this.Q.f();
            qVarF.b().M(this.P.Q, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void y0(boolean z) {
        if (!this.Q.g()) {
            this.Q.e().i();
            this.Q.f().x(this.P.D, z);
        } else if (this.Q.c()) {
            io.realm.internal.q qVarF = this.Q.f();
            qVarF.b().I(this.P.D, qVarF.T(), z, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void yd(EntertainmentType entertainmentType) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.Q.e();
        if (!this.Q.g()) {
            this.Q.e().i();
            if (entertainmentType == 0) {
                this.Q.f().J(this.P.E);
                return;
            } else {
                this.Q.b(entertainmentType);
                this.Q.f().i(this.P.E, ((io.realm.internal.o) entertainmentType).wd().f().T());
                return;
            }
        }
        if (this.Q.c()) {
            if (this.Q.d().contains("entertainmentType")) {
                abstractC1490c0 = entertainmentType;
                return;
            }
            if (entertainmentType != 0) {
                boolean zWm = AbstractC1490c0.Wm(entertainmentType);
                abstractC1490c0 = entertainmentType;
                if (!zWm) {
                    abstractC1490c0 = (EntertainmentType) m.b1(entertainmentType, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.Q.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.P.E);
            } else {
                this.Q.b(abstractC1490c0);
                qVarF.b().L(this.P.E, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void z(String str) {
        if (!this.Q.g()) {
            this.Q.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'mapId' to null.");
            }
            this.Q.f().a(this.P.P, str);
            return;
        }
        if (this.Q.c()) {
            io.realm.internal.q qVarF = this.Q.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'mapId' to null.");
            }
            qVarF.b().O(this.P.P, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    public void z0(W<Tag> w) {
        int i = 0;
        if (this.Q.g()) {
            if (!this.Q.c() || this.Q.d().contains("tags")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.Q.e();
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
        this.Q.e().i();
        OsList osListG = this.Q.f().G(this.P.n);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (Tag) w.get(i);
                this.Q.b(z);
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
            this.Q.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Entertainment, io.realm.K1
    /* JADX INFO: renamed from: z2 */
    public String getFacilityCodeForReservation() {
        this.Q.e().i();
        return this.Q.f().O(this.P.I);
    }
}
