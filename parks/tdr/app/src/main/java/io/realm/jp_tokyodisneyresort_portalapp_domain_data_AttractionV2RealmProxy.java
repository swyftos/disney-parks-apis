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
import jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionEffect;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionType;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.Restriction;
import jp.tokyodisneyresort.portalapp.domain.data.Tag;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_AttractionV2RealmProxy extends AttractionV2 implements io.realm.internal.o, InterfaceC1632y1 {
    private static final OsObjectSchemaInfo W = tn();
    private a N;
    private J<AttractionV2> O;
    private W<Announcement> P;
    private W<Tag> Q;
    private W<Accessibility> R;
    private W<RealmString> S;
    private W<RealmString> T;
    private W<Restriction> U;
    private W<AttractionEffect> V;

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
            super(39);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("AttractionV2");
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
            this.E = a("attractionType", "attractionType", osObjectSchemaInfoB);
            this.F = a("restrictions", "restrictions", osObjectSchemaInfoB);
            this.G = a("effects", "effects", osObjectSchemaInfoB);
            this.H = a("showPlaceName", "showPlaceName", osObjectSchemaInfoB);
            this.I = a("showRunningTime", "showRunningTime", osObjectSchemaInfoB);
            this.J = a("analyticsName", "analyticsName", osObjectSchemaInfoB);
            this.K = a("priorityPass", "priorityPass", osObjectSchemaInfoB);
            this.L = a("autoRidePhotoLink", "autoRidePhotoLink", osObjectSchemaInfoB);
            this.M = a("condition", "condition", osObjectSchemaInfoB);
            this.N = a("mapId", "mapId", osObjectSchemaInfoB);
            this.O = a("iconRes", "iconRes", osObjectSchemaInfoB);
            this.P = a("selectedIconRes", "selectedIconRes", osObjectSchemaInfoB);
            this.Q = a("title", "title", osObjectSchemaInfoB);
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
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_AttractionV2RealmProxy() {
        this.O.k();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0356  */
    /* JADX WARN: Code duplicated, block: B:103:0x039b  */
    /* JADX WARN: Code duplicated, block: B:104:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:106:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:107:0x03af  */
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
    /* JADX WARN: Code duplicated, block: B:91:0x031a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0325  */
    /* JADX WARN: Code duplicated, block: B:96:0x0334  */
    /* JADX WARN: Code duplicated, block: B:97:0x0338  */
    static AttractionV2 An(M m, a aVar, AttractionV2 attractionV2, AttractionV2 attractionV3, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        W<Announcement> announcements;
        int i;
        W<Tag> tags;
        W<Accessibility> accessibilities;
        W<RealmString> images;
        W<RealmString> filters;
        AttractionType attractionType;
        AttractionType attractionType2;
        W<Restriction> restrictions;
        W<AttractionEffect> effects;
        AttractionConditionV7 condition;
        AttractionConditionV7 attractionConditionV7;
        W w;
        AttractionEffect attractionEffect;
        AttractionEffect attractionEffect2;
        W w2;
        int i2;
        Restriction restriction;
        Restriction restriction2;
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
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(AttractionV2.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(attractionV3.getId()));
        osObjectBuilder.n1(aVar.f, attractionV3.getName());
        osObjectBuilder.n1(aVar.g, attractionV3.getNameKana());
        osObjectBuilder.i1(aVar.h, Long.valueOf(attractionV3.getWeight()));
        osObjectBuilder.n1(aVar.i, attractionV3.getParkTypeValue());
        Area area = attractionV3.getArea();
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
            announcements = attractionV3.getAnnouncements();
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
            osObjectBuilder.n1(aVar.l, attractionV3.getSponsor());
            osObjectBuilder.n1(aVar.m, attractionV3.getOverview());
            tags = attractionV3.getTags();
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
            accessibilities = attractionV3.getAccessibilities();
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
            osObjectBuilder.n1(aVar.p, attractionV3.getLocationCode());
            osObjectBuilder.n1(aVar.q, attractionV3.getLatitude());
            osObjectBuilder.n1(aVar.r, attractionV3.getLongitude());
            osObjectBuilder.b1(aVar.s, Boolean.valueOf(attractionV3.getInsideMap()));
            images = attractionV3.getImages();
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
            osObjectBuilder.n1(aVar.u, attractionV3.getThumbnail());
            osObjectBuilder.b1(aVar.v, Boolean.valueOf(attractionV3.getSouvenirMedal()));
            osObjectBuilder.n1(aVar.w, attractionV3.getNote());
            filters = attractionV3.getFilters();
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
            osObjectBuilder.n1(aVar.y, attractionV3.getFacilityCode());
            osObjectBuilder.b1(aVar.z, attractionV3.getPhotoMapFlg());
            osObjectBuilder.b1(aVar.A, Boolean.valueOf(attractionV3.getStandbyPass()));
            osObjectBuilder.b1(aVar.B, Boolean.valueOf(attractionV3.getPremierAccess()));
            osObjectBuilder.b1(aVar.C, Boolean.valueOf(attractionV3.getEntryRequest()));
            osObjectBuilder.b1(aVar.D, Boolean.valueOf(attractionV3.getDummyFacility()));
            attractionType = attractionV3.getAttractionType();
            if (attractionType == null) {
                osObjectBuilder.k1(aVar.E);
            } else {
                attractionType2 = (AttractionType) map2.get(attractionType);
                if (attractionType2 != null) {
                    osObjectBuilder.l1(aVar.E, attractionType2);
                } else {
                    osObjectBuilder.l1(aVar.E, jp_tokyodisneyresort_portalapp_domain_data_AttractionTypeRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_AttractionTypeRealmProxy.a) m2.Y().h(AttractionType.class), attractionType, true, map2, set2));
                }
            }
            restrictions = attractionV3.getRestrictions();
            if (restrictions != null) {
                w2 = new W();
                for (i2 = 0; i2 < restrictions.size(); i2++) {
                    restriction = restrictions.get(i2);
                    restriction2 = (Restriction) map2.get(restriction);
                    if (restriction2 != null) {
                        w2.add(restriction2);
                    } else {
                        w2.add(jp_tokyodisneyresort_portalapp_domain_data_RestrictionRealmProxy.dn(m2, (jp_tokyodisneyresort_portalapp_domain_data_RestrictionRealmProxy.a) m2.Y().h(Restriction.class), restriction, true, map2, set2));
                    }
                }
                osObjectBuilder.m1(aVar.F, w2);
            } else {
                osObjectBuilder.m1(aVar.F, new W());
            }
            effects = attractionV3.getEffects();
            if (effects != null) {
                w = new W();
                for (i = 0; i < effects.size(); i++) {
                    attractionEffect = effects.get(i);
                    attractionEffect2 = (AttractionEffect) map2.get(attractionEffect);
                    if (attractionEffect2 != null) {
                        w.add(attractionEffect2);
                    } else {
                        w.add(jp_tokyodisneyresort_portalapp_domain_data_AttractionEffectRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_AttractionEffectRealmProxy.a) m2.Y().h(AttractionEffect.class), attractionEffect, true, map2, set2));
                    }
                }
                osObjectBuilder.m1(aVar.G, w);
            } else {
                osObjectBuilder.m1(aVar.G, new W());
            }
            osObjectBuilder.n1(aVar.H, attractionV3.getShowPlaceName());
            osObjectBuilder.h1(aVar.I, attractionV3.getShowRunningTime());
            osObjectBuilder.n1(aVar.J, attractionV3.getAnalyticsName());
            osObjectBuilder.b1(aVar.K, Boolean.valueOf(attractionV3.getPriorityPass()));
            osObjectBuilder.b1(aVar.L, Boolean.valueOf(attractionV3.getAutoRidePhotoLink()));
            condition = attractionV3.getCondition();
            if (condition == null) {
                osObjectBuilder.k1(aVar.M);
            } else {
                attractionConditionV7 = (AttractionConditionV7) map2.get(condition);
                if (attractionConditionV7 != null) {
                    osObjectBuilder.l1(aVar.M, attractionConditionV7);
                } else {
                    osObjectBuilder.l1(aVar.M, jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy.qn(m2, (jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy.a) m2.Y().h(AttractionConditionV7.class), condition, true, map2, set2));
                }
            }
            osObjectBuilder.n1(aVar.N, attractionV3.getMapId());
            osObjectBuilder.h1(aVar.O, Integer.valueOf(attractionV3.getIconRes()));
            osObjectBuilder.h1(aVar.P, Integer.valueOf(attractionV3.getSelectedIconRes()));
            osObjectBuilder.n1(aVar.Q, attractionV3.getTitle());
            osObjectBuilder.p1();
            return attractionV2;
        }
        osObjectBuilder.k1(aVar.j);
        m2 = m;
        map2 = map;
        set2 = set;
        announcements = attractionV3.getAnnouncements();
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
        osObjectBuilder.n1(aVar.l, attractionV3.getSponsor());
        osObjectBuilder.n1(aVar.m, attractionV3.getOverview());
        tags = attractionV3.getTags();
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
        accessibilities = attractionV3.getAccessibilities();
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
        osObjectBuilder.n1(aVar.p, attractionV3.getLocationCode());
        osObjectBuilder.n1(aVar.q, attractionV3.getLatitude());
        osObjectBuilder.n1(aVar.r, attractionV3.getLongitude());
        osObjectBuilder.b1(aVar.s, Boolean.valueOf(attractionV3.getInsideMap()));
        images = attractionV3.getImages();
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
        osObjectBuilder.n1(aVar.u, attractionV3.getThumbnail());
        osObjectBuilder.b1(aVar.v, Boolean.valueOf(attractionV3.getSouvenirMedal()));
        osObjectBuilder.n1(aVar.w, attractionV3.getNote());
        filters = attractionV3.getFilters();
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
        osObjectBuilder.n1(aVar.y, attractionV3.getFacilityCode());
        osObjectBuilder.b1(aVar.z, attractionV3.getPhotoMapFlg());
        osObjectBuilder.b1(aVar.A, Boolean.valueOf(attractionV3.getStandbyPass()));
        osObjectBuilder.b1(aVar.B, Boolean.valueOf(attractionV3.getPremierAccess()));
        osObjectBuilder.b1(aVar.C, Boolean.valueOf(attractionV3.getEntryRequest()));
        osObjectBuilder.b1(aVar.D, Boolean.valueOf(attractionV3.getDummyFacility()));
        attractionType = attractionV3.getAttractionType();
        if (attractionType == null) {
            osObjectBuilder.k1(aVar.E);
        } else {
            attractionType2 = (AttractionType) map2.get(attractionType);
            if (attractionType2 != null) {
                osObjectBuilder.l1(aVar.E, attractionType2);
            } else {
                osObjectBuilder.l1(aVar.E, jp_tokyodisneyresort_portalapp_domain_data_AttractionTypeRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_AttractionTypeRealmProxy.a) m2.Y().h(AttractionType.class), attractionType, true, map2, set2));
            }
        }
        restrictions = attractionV3.getRestrictions();
        if (restrictions != null) {
            w2 = new W();
            while (i2 < restrictions.size()) {
                restriction = restrictions.get(i2);
                restriction2 = (Restriction) map2.get(restriction);
                if (restriction2 != null) {
                    w2.add(restriction2);
                } else {
                    w2.add(jp_tokyodisneyresort_portalapp_domain_data_RestrictionRealmProxy.dn(m2, (jp_tokyodisneyresort_portalapp_domain_data_RestrictionRealmProxy.a) m2.Y().h(Restriction.class), restriction, true, map2, set2));
                }
            }
            osObjectBuilder.m1(aVar.F, w2);
        } else {
            osObjectBuilder.m1(aVar.F, new W());
        }
        effects = attractionV3.getEffects();
        if (effects != null) {
            w = new W();
            while (i < effects.size()) {
                attractionEffect = effects.get(i);
                attractionEffect2 = (AttractionEffect) map2.get(attractionEffect);
                if (attractionEffect2 != null) {
                    w.add(attractionEffect2);
                } else {
                    w.add(jp_tokyodisneyresort_portalapp_domain_data_AttractionEffectRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_AttractionEffectRealmProxy.a) m2.Y().h(AttractionEffect.class), attractionEffect, true, map2, set2));
                }
            }
            osObjectBuilder.m1(aVar.G, w);
        } else {
            osObjectBuilder.m1(aVar.G, new W());
        }
        osObjectBuilder.n1(aVar.H, attractionV3.getShowPlaceName());
        osObjectBuilder.h1(aVar.I, attractionV3.getShowRunningTime());
        osObjectBuilder.n1(aVar.J, attractionV3.getAnalyticsName());
        osObjectBuilder.b1(aVar.K, Boolean.valueOf(attractionV3.getPriorityPass()));
        osObjectBuilder.b1(aVar.L, Boolean.valueOf(attractionV3.getAutoRidePhotoLink()));
        condition = attractionV3.getCondition();
        if (condition == null) {
            osObjectBuilder.k1(aVar.M);
        } else {
            attractionConditionV7 = (AttractionConditionV7) map2.get(condition);
            if (attractionConditionV7 != null) {
                osObjectBuilder.l1(aVar.M, attractionConditionV7);
            } else {
                osObjectBuilder.l1(aVar.M, jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy.qn(m2, (jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy.a) m2.Y().h(AttractionConditionV7.class), condition, true, map2, set2));
            }
        }
        osObjectBuilder.n1(aVar.N, attractionV3.getMapId());
        osObjectBuilder.h1(aVar.O, Integer.valueOf(attractionV3.getIconRes()));
        osObjectBuilder.h1(aVar.P, Integer.valueOf(attractionV3.getSelectedIconRes()));
        osObjectBuilder.n1(aVar.Q, attractionV3.getTitle());
        osObjectBuilder.p1();
        return attractionV2;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0190  */
    /* JADX WARN: Code duplicated, block: B:19:0x019e  */
    /* JADX WARN: Code duplicated, block: B:21:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:22:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:26:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:29:0x01db  */
    /* JADX WARN: Code duplicated, block: B:31:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:32:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:36:0x020a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0218  */
    /* JADX WARN: Code duplicated, block: B:41:0x0227  */
    /* JADX WARN: Code duplicated, block: B:42:0x022b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0249  */
    /* JADX WARN: Code duplicated, block: B:49:0x0257  */
    /* JADX WARN: Code duplicated, block: B:51:0x0266  */
    /* JADX WARN: Code duplicated, block: B:52:0x026a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0284  */
    /* JADX WARN: Code duplicated, block: B:59:0x0292  */
    /* JADX WARN: Code duplicated, block: B:61:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:62:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:66:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:67:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:69:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:70:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:73:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:76:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:78:0x0306  */
    /* JADX WARN: Code duplicated, block: B:79:0x030a  */
    /* JADX WARN: Code duplicated, block: B:83:0x0326  */
    /* JADX WARN: Code duplicated, block: B:86:0x0333  */
    /* JADX WARN: Code duplicated, block: B:88:0x0342  */
    /* JADX WARN: Code duplicated, block: B:89:0x0346  */
    /* JADX WARN: Code duplicated, block: B:93:0x0363  */
    /* JADX WARN: Code duplicated, block: B:95:0x0367  */
    /* JADX WARN: Code duplicated, block: B:97:0x036f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0373  */
    public static AttractionV2 pn(M m, a aVar, AttractionV2 attractionV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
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
        AttractionType attractionType;
        AttractionType attractionType2;
        W<Restriction> restrictions;
        W<AttractionEffect> effects;
        AttractionConditionV7 condition;
        AttractionConditionV7 attractionConditionV7;
        W<AttractionEffect> effects2;
        AttractionEffect attractionEffect;
        AttractionEffect attractionEffect2;
        W<Restriction> restrictions2;
        int i2;
        Restriction restriction;
        Restriction restriction2;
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
        io.realm.internal.o oVar = map.get(attractionV2);
        if (oVar != null) {
            return (AttractionV2) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(AttractionV2.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(attractionV2.getId()));
        osObjectBuilder.n1(aVar.f, attractionV2.getName());
        osObjectBuilder.n1(aVar.g, attractionV2.getNameKana());
        osObjectBuilder.i1(aVar.h, Long.valueOf(attractionV2.getWeight()));
        osObjectBuilder.n1(aVar.i, attractionV2.getParkTypeValue());
        osObjectBuilder.n1(aVar.l, attractionV2.getSponsor());
        osObjectBuilder.n1(aVar.m, attractionV2.getOverview());
        osObjectBuilder.n1(aVar.p, attractionV2.getLocationCode());
        osObjectBuilder.n1(aVar.q, attractionV2.getLatitude());
        osObjectBuilder.n1(aVar.r, attractionV2.getLongitude());
        osObjectBuilder.b1(aVar.s, Boolean.valueOf(attractionV2.getInsideMap()));
        osObjectBuilder.n1(aVar.u, attractionV2.getThumbnail());
        osObjectBuilder.b1(aVar.v, Boolean.valueOf(attractionV2.getSouvenirMedal()));
        osObjectBuilder.n1(aVar.w, attractionV2.getNote());
        osObjectBuilder.n1(aVar.y, attractionV2.getFacilityCode());
        osObjectBuilder.b1(aVar.z, attractionV2.getPhotoMapFlg());
        osObjectBuilder.b1(aVar.A, Boolean.valueOf(attractionV2.getStandbyPass()));
        osObjectBuilder.b1(aVar.B, Boolean.valueOf(attractionV2.getPremierAccess()));
        osObjectBuilder.b1(aVar.C, Boolean.valueOf(attractionV2.getEntryRequest()));
        osObjectBuilder.b1(aVar.D, Boolean.valueOf(attractionV2.getDummyFacility()));
        osObjectBuilder.n1(aVar.H, attractionV2.getShowPlaceName());
        osObjectBuilder.h1(aVar.I, attractionV2.getShowRunningTime());
        osObjectBuilder.n1(aVar.J, attractionV2.getAnalyticsName());
        osObjectBuilder.b1(aVar.K, Boolean.valueOf(attractionV2.getPriorityPass()));
        osObjectBuilder.b1(aVar.L, Boolean.valueOf(attractionV2.getAutoRidePhotoLink()));
        osObjectBuilder.n1(aVar.N, attractionV2.getMapId());
        osObjectBuilder.h1(aVar.O, Integer.valueOf(attractionV2.getIconRes()));
        osObjectBuilder.h1(aVar.P, Integer.valueOf(attractionV2.getSelectedIconRes()));
        osObjectBuilder.n1(aVar.Q, attractionV2.getTitle());
        jp_tokyodisneyresort_portalapp_domain_data_AttractionV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxyZn = zn(m, osObjectBuilder.o1());
        map.put(attractionV2, jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxyZn);
        Area area = attractionV2.getArea();
        if (area != null) {
            Area area2 = (Area) map.get(area);
            if (area2 != null) {
                jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxyZn.P(area2);
            } else {
                m2 = m;
                z2 = z;
                Map map3 = map;
                set2 = set;
                jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxyZn.P(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.a) m.Y().h(Area.class), area, z2, map3, set2));
                map2 = map3;
            }
            announcements = attractionV2.getAnnouncements();
            if (announcements != null) {
                announcements2 = jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxyZn.getAnnouncements();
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
            tags = attractionV2.getTags();
            if (tags != null) {
                tags2 = jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxyZn.getTags();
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
            accessibilities = attractionV2.getAccessibilities();
            if (accessibilities != null) {
                accessibilities2 = jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxyZn.getAccessibilities();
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
            images = attractionV2.getImages();
            if (images != null) {
                images2 = jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxyZn.getImages();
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
            filters = attractionV2.getFilters();
            if (filters != null) {
                filters2 = jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxyZn.getFilters();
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
            attractionType = attractionV2.getAttractionType();
            if (attractionType == null) {
                jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxyZn.ja(null);
            } else {
                attractionType2 = (AttractionType) map2.get(attractionType);
                if (attractionType2 != null) {
                    jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxyZn.ja(attractionType2);
                } else {
                    jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxyZn.ja(jp_tokyodisneyresort_portalapp_domain_data_AttractionTypeRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_AttractionTypeRealmProxy.a) m2.Y().h(AttractionType.class), attractionType, z2, map2, set2));
                }
            }
            restrictions = attractionV2.getRestrictions();
            if (restrictions != null) {
                restrictions2 = jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxyZn.getRestrictions();
                restrictions2.clear();
                for (i2 = 0; i2 < restrictions.size(); i2++) {
                    restriction = restrictions.get(i2);
                    restriction2 = (Restriction) map2.get(restriction);
                    if (restriction2 != null) {
                        restrictions2.add(restriction2);
                    } else {
                        restrictions2.add(jp_tokyodisneyresort_portalapp_domain_data_RestrictionRealmProxy.dn(m2, (jp_tokyodisneyresort_portalapp_domain_data_RestrictionRealmProxy.a) m2.Y().h(Restriction.class), restriction, z2, map2, set2));
                    }
                }
            }
            effects = attractionV2.getEffects();
            if (effects != null) {
                effects2 = jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxyZn.getEffects();
                effects2.clear();
                for (i = 0; i < effects.size(); i++) {
                    attractionEffect = effects.get(i);
                    attractionEffect2 = (AttractionEffect) map2.get(attractionEffect);
                    if (attractionEffect2 != null) {
                        effects2.add(attractionEffect2);
                    } else {
                        effects2.add(jp_tokyodisneyresort_portalapp_domain_data_AttractionEffectRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_AttractionEffectRealmProxy.a) m2.Y().h(AttractionEffect.class), attractionEffect, z2, map2, set2));
                    }
                }
            }
            condition = attractionV2.getCondition();
            if (condition == null) {
                jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxyZn.Hi(null);
                return jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxyZn;
            }
            attractionConditionV7 = (AttractionConditionV7) map2.get(condition);
            if (attractionConditionV7 != null) {
                jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxyZn.Hi(attractionConditionV7);
                return jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxyZn;
            }
            jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxyZn.Hi(jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy.qn(m2, (jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy.a) m2.Y().h(AttractionConditionV7.class), condition, z2, map2, set2));
            return jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxyZn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxyZn.P(null);
        m2 = m;
        z2 = z;
        map2 = map;
        set2 = set;
        announcements = attractionV2.getAnnouncements();
        if (announcements != null) {
            announcements2 = jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxyZn.getAnnouncements();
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
        tags = attractionV2.getTags();
        if (tags != null) {
            tags2 = jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxyZn.getTags();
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
        accessibilities = attractionV2.getAccessibilities();
        if (accessibilities != null) {
            accessibilities2 = jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxyZn.getAccessibilities();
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
        images = attractionV2.getImages();
        if (images != null) {
            images2 = jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxyZn.getImages();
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
        filters = attractionV2.getFilters();
        if (filters != null) {
            filters2 = jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxyZn.getFilters();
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
        attractionType = attractionV2.getAttractionType();
        if (attractionType == null) {
            jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxyZn.ja(null);
        } else {
            attractionType2 = (AttractionType) map2.get(attractionType);
            if (attractionType2 != null) {
                jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxyZn.ja(attractionType2);
            } else {
                jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxyZn.ja(jp_tokyodisneyresort_portalapp_domain_data_AttractionTypeRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_AttractionTypeRealmProxy.a) m2.Y().h(AttractionType.class), attractionType, z2, map2, set2));
            }
        }
        restrictions = attractionV2.getRestrictions();
        if (restrictions != null) {
            restrictions2 = jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxyZn.getRestrictions();
            restrictions2.clear();
            while (i2 < restrictions.size()) {
                restriction = restrictions.get(i2);
                restriction2 = (Restriction) map2.get(restriction);
                if (restriction2 != null) {
                    restrictions2.add(restriction2);
                } else {
                    restrictions2.add(jp_tokyodisneyresort_portalapp_domain_data_RestrictionRealmProxy.dn(m2, (jp_tokyodisneyresort_portalapp_domain_data_RestrictionRealmProxy.a) m2.Y().h(Restriction.class), restriction, z2, map2, set2));
                }
            }
        }
        effects = attractionV2.getEffects();
        if (effects != null) {
            effects2 = jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxyZn.getEffects();
            effects2.clear();
            while (i < effects.size()) {
                attractionEffect = effects.get(i);
                attractionEffect2 = (AttractionEffect) map2.get(attractionEffect);
                if (attractionEffect2 != null) {
                    effects2.add(attractionEffect2);
                } else {
                    effects2.add(jp_tokyodisneyresort_portalapp_domain_data_AttractionEffectRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_AttractionEffectRealmProxy.a) m2.Y().h(AttractionEffect.class), attractionEffect, z2, map2, set2));
                }
            }
        }
        condition = attractionV2.getCondition();
        if (condition == null) {
            jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxyZn.Hi(null);
            return jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxyZn;
        }
        attractionConditionV7 = (AttractionConditionV7) map2.get(condition);
        if (attractionConditionV7 != null) {
            jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxyZn.Hi(attractionConditionV7);
            return jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxyZn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxyZn.Hi(jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy.qn(m2, (jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy.a) m2.Y().h(AttractionConditionV7.class), condition, z2, map2, set2));
        return jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxyZn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AttractionV2 qn(M m, a aVar, AttractionV2 attractionV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((attractionV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(attractionV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) attractionV2;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return attractionV2;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(attractionV2);
        if (oVar2 != null) {
            return (AttractionV2) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_AttractionV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxy = null;
        if (z) {
            Table tableN1 = m.n1(AttractionV2.class);
            long jG = tableN1.g(aVar.e, attractionV2.getId());
            if (jG == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jG), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_AttractionV2RealmProxy();
                    map.put(attractionV2, jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxy);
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
        return z2 ? An(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxy, attractionV2, map, set) : pn(m, aVar, attractionV2, z, map, set);
    }

    public static a rn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AttractionV2 sn(AttractionV2 attractionV2, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        AttractionV2 attractionV3;
        if (i > i2 || attractionV2 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(attractionV2);
        if (aVar == null) {
            attractionV3 = new AttractionV2();
            map.put(attractionV2, new io.realm.internal.o.a<>(i, attractionV3));
        } else {
            if (i >= aVar.a) {
                return (AttractionV2) aVar.b;
            }
            AttractionV2 attractionV4 = (AttractionV2) aVar.b;
            aVar.a = i;
            attractionV3 = attractionV4;
        }
        attractionV3.d(attractionV2.getId());
        attractionV3.b(attractionV2.getName());
        attractionV3.R(attractionV2.getNameKana());
        attractionV3.h(attractionV2.getWeight());
        attractionV3.l(attractionV2.getParkTypeValue());
        int i3 = i + 1;
        attractionV3.P(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.en(attractionV2.getArea(), i3, i2, map));
        if (i == i2) {
            attractionV3.D0(null);
        } else {
            W<Announcement> announcements = attractionV2.getAnnouncements();
            W<Announcement> w = new W<>();
            attractionV3.D0(w);
            int size = announcements.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.dn(announcements.get(i4), i3, i2, map));
            }
        }
        attractionV3.X(attractionV2.getSponsor());
        attractionV3.J0(attractionV2.getOverview());
        if (i == i2) {
            attractionV3.z0(null);
        } else {
            W<Tag> tags = attractionV2.getTags();
            W<Tag> w2 = new W<>();
            attractionV3.z0(w2);
            int size2 = tags.size();
            for (int i9 = 0; i9 < size2; i9++) {
                w2.add(jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.cn(tags.get(i9), i3, i2, map));
            }
        }
        if (i == i2) {
            attractionV3.L0(null);
        } else {
            W<Accessibility> accessibilities = attractionV2.getAccessibilities();
            W<Accessibility> w3 = new W<>();
            attractionV3.L0(w3);
            int size3 = accessibilities.size();
            for (int i10 = 0; i10 < size3; i10++) {
                w3.add(jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.dn(accessibilities.get(i10), i3, i2, map));
            }
        }
        attractionV3.M0(attractionV2.getLocationCode());
        attractionV3.p(attractionV2.getLatitude());
        attractionV3.o(attractionV2.getLongitude());
        attractionV3.t(attractionV2.getInsideMap());
        if (i == i2) {
            attractionV3.U(null);
        } else {
            W<RealmString> images = attractionV2.getImages();
            W<RealmString> w8 = new W<>();
            attractionV3.U(w8);
            int size4 = images.size();
            for (int i11 = 0; i11 < size4; i11++) {
                w8.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(images.get(i11), i3, i2, map));
            }
        }
        attractionV3.S(attractionV2.getThumbnail());
        attractionV3.r0(attractionV2.getSouvenirMedal());
        attractionV3.e0(attractionV2.getNote());
        if (i == i2) {
            attractionV3.m0(null);
        } else {
            W<RealmString> filters = attractionV2.getFilters();
            W<RealmString> w9 = new W<>();
            attractionV3.m0(w9);
            int size5 = filters.size();
            for (int i12 = 0; i12 < size5; i12++) {
                w9.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(filters.get(i12), i3, i2, map));
            }
        }
        attractionV3.g(attractionV2.getFacilityCode());
        attractionV3.T0(attractionV2.getPhotoMapFlg());
        attractionV3.S0(attractionV2.getStandbyPass());
        attractionV3.I0(attractionV2.getPremierAccess());
        attractionV3.b0(attractionV2.getEntryRequest());
        attractionV3.y0(attractionV2.getDummyFacility());
        attractionV3.ja(jp_tokyodisneyresort_portalapp_domain_data_AttractionTypeRealmProxy.cn(attractionV2.getAttractionType(), i3, i2, map));
        if (i == i2) {
            attractionV3.b8(null);
        } else {
            W<Restriction> restrictions = attractionV2.getRestrictions();
            W<Restriction> w10 = new W<>();
            attractionV3.b8(w10);
            int size6 = restrictions.size();
            for (int i13 = 0; i13 < size6; i13++) {
                w10.add(jp_tokyodisneyresort_portalapp_domain_data_RestrictionRealmProxy.fn(restrictions.get(i13), i3, i2, map));
            }
        }
        if (i == i2) {
            attractionV3.L6(null);
        } else {
            W<AttractionEffect> effects = attractionV2.getEffects();
            W<AttractionEffect> w11 = new W<>();
            attractionV3.L6(w11);
            int size7 = effects.size();
            for (int i14 = 0; i14 < size7; i14++) {
                w11.add(jp_tokyodisneyresort_portalapp_domain_data_AttractionEffectRealmProxy.cn(effects.get(i14), i3, i2, map));
            }
        }
        attractionV3.Yg(attractionV2.getShowPlaceName());
        attractionV3.a5(attractionV2.getShowRunningTime());
        attractionV3.q(attractionV2.getAnalyticsName());
        attractionV3.U7(attractionV2.getPriorityPass());
        attractionV3.th(attractionV2.getAutoRidePhotoLink());
        attractionV3.Hi(jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy.sn(attractionV2.getCondition(), i3, i2, map));
        attractionV3.z(attractionV2.getMapId());
        attractionV3.y(attractionV2.getIconRes());
        attractionV3.x(attractionV2.getSelectedIconRes());
        attractionV3.i(attractionV2.getTitle());
        return attractionV3;
    }

    private static OsObjectSchemaInfo tn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "AttractionV2", false, 39, 0);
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
        bVar.a("", "attractionType", realmFieldType3, "AttractionType");
        bVar.a("", "restrictions", realmFieldType4, "Restriction");
        bVar.a("", "effects", realmFieldType4, "AttractionEffect");
        bVar.b("", "showPlaceName", realmFieldType2, false, false, false);
        bVar.b("", "showRunningTime", realmFieldType, false, false, false);
        bVar.b("", "analyticsName", realmFieldType2, false, false, true);
        bVar.b("", "priorityPass", realmFieldType5, false, false, true);
        bVar.b("", "autoRidePhotoLink", realmFieldType5, false, false, true);
        bVar.a("", "condition", realmFieldType3, "AttractionConditionV7");
        bVar.b("", "mapId", realmFieldType2, false, false, true);
        bVar.b("", "iconRes", realmFieldType, false, false, true);
        bVar.b("", "selectedIconRes", realmFieldType, false, false, true);
        bVar.b("", "title", realmFieldType2, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo un() {
        return W;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long vn(M m, AttractionV2 attractionV2, Map<Z, Long> map) {
        if ((attractionV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(attractionV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) attractionV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(AttractionV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(AttractionV2.class);
        long j = aVar.e;
        Long lValueOf = Long.valueOf(attractionV2.getId());
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, attractionV2.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(attractionV2.getId()));
        } else {
            Table.Q(lValueOf);
        }
        map.put(attractionV2, Long.valueOf(jNativeFindFirstInt));
        String name = attractionV2.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        }
        String nameKana = attractionV2.getNameKana();
        if (nameKana != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
        }
        Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, attractionV2.getWeight(), false);
        String parkTypeValue = attractionV2.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, parkTypeValue, false);
        }
        Area area = attractionV2.getArea();
        if (area != null) {
            Long lValueOf2 = map.get(area);
            if (lValueOf2 == null) {
                lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.hn(m, area, map));
            }
            Table.nativeSetLink(nativePtr, aVar.j, jNativeFindFirstInt, lValueOf2.longValue(), false);
        }
        W<Announcement> announcements = attractionV2.getAnnouncements();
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
        String sponsor = attractionV2.getSponsor();
        if (sponsor != null) {
            Table.nativeSetString(nativePtr, aVar.l, jNativeFindFirstInt, sponsor, false);
        }
        String overview = attractionV2.getOverview();
        if (overview != null) {
            Table.nativeSetString(nativePtr, aVar.m, jNativeFindFirstInt, overview, false);
        }
        W<Tag> tags = attractionV2.getTags();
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
        W<Accessibility> accessibilities = attractionV2.getAccessibilities();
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
        String locationCode = attractionV2.getLocationCode();
        if (locationCode != null) {
            Table.nativeSetString(nativePtr, aVar.p, jNativeFindFirstInt, locationCode, false);
        }
        String latitude = attractionV2.getLatitude();
        if (latitude != null) {
            Table.nativeSetString(nativePtr, aVar.q, jNativeFindFirstInt, latitude, false);
        }
        String longitude = attractionV2.getLongitude();
        if (longitude != null) {
            Table.nativeSetString(nativePtr, aVar.r, jNativeFindFirstInt, longitude, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.s, jNativeFindFirstInt, attractionV2.getInsideMap(), false);
        W<RealmString> images = attractionV2.getImages();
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
        String thumbnail = attractionV2.getThumbnail();
        if (thumbnail != null) {
            Table.nativeSetString(nativePtr, aVar.u, jNativeFindFirstInt, thumbnail, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.v, jNativeFindFirstInt, attractionV2.getSouvenirMedal(), false);
        String note = attractionV2.getNote();
        if (note != null) {
            Table.nativeSetString(nativePtr, aVar.w, jNativeFindFirstInt, note, false);
        }
        W<RealmString> filters = attractionV2.getFilters();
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
        String facilityCode = attractionV2.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.y, jNativeFindFirstInt, facilityCode, false);
        }
        Boolean photoMapFlg = attractionV2.getPhotoMapFlg();
        if (photoMapFlg != null) {
            Table.nativeSetBoolean(nativePtr, aVar.z, jNativeFindFirstInt, photoMapFlg.booleanValue(), false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.A, jNativeFindFirstInt, attractionV2.getStandbyPass(), false);
        Table.nativeSetBoolean(nativePtr, aVar.B, jNativeFindFirstInt, attractionV2.getPremierAccess(), false);
        Table.nativeSetBoolean(nativePtr, aVar.C, jNativeFindFirstInt, attractionV2.getEntryRequest(), false);
        Table.nativeSetBoolean(nativePtr, aVar.D, jNativeFindFirstInt, attractionV2.getDummyFacility(), false);
        AttractionType attractionType = attractionV2.getAttractionType();
        if (attractionType != null) {
            Long lValueOf8 = map.get(attractionType);
            if (lValueOf8 == null) {
                lValueOf8 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AttractionTypeRealmProxy.fn(m, attractionType, map));
            }
            Table.nativeSetLink(nativePtr, aVar.E, jNativeFindFirstInt, lValueOf8.longValue(), false);
        }
        W<Restriction> restrictions = attractionV2.getRestrictions();
        if (restrictions != null) {
            OsList osList6 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.F);
            for (Restriction restriction : restrictions) {
                Long lValueOf9 = map.get(restriction);
                if (lValueOf9 == null) {
                    lValueOf9 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestrictionRealmProxy.in(m, restriction, map));
                }
                osList6.k(lValueOf9.longValue());
            }
        }
        W<AttractionEffect> effects = attractionV2.getEffects();
        if (effects != null) {
            OsList osList7 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.G);
            for (AttractionEffect attractionEffect : effects) {
                Long lValueOf10 = map.get(attractionEffect);
                if (lValueOf10 == null) {
                    lValueOf10 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AttractionEffectRealmProxy.fn(m, attractionEffect, map));
                }
                osList7.k(lValueOf10.longValue());
            }
        }
        String showPlaceName = attractionV2.getShowPlaceName();
        if (showPlaceName != null) {
            Table.nativeSetString(nativePtr, aVar.H, jNativeFindFirstInt, showPlaceName, false);
        }
        Integer showRunningTime = attractionV2.getShowRunningTime();
        if (showRunningTime != null) {
            Table.nativeSetLong(nativePtr, aVar.I, jNativeFindFirstInt, showRunningTime.longValue(), false);
        }
        String analyticsName = attractionV2.getAnalyticsName();
        if (analyticsName != null) {
            Table.nativeSetString(nativePtr, aVar.J, jNativeFindFirstInt, analyticsName, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.K, jNativeFindFirstInt, attractionV2.getPriorityPass(), false);
        Table.nativeSetBoolean(nativePtr, aVar.L, jNativeFindFirstInt, attractionV2.getAutoRidePhotoLink(), false);
        AttractionConditionV7 condition = attractionV2.getCondition();
        if (condition != null) {
            Long lValueOf11 = map.get(condition);
            if (lValueOf11 == null) {
                lValueOf11 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy.vn(m, condition, map));
            }
            Table.nativeSetLink(nativePtr, aVar.M, jNativeFindFirstInt, lValueOf11.longValue(), false);
        }
        String mapId = attractionV2.getMapId();
        if (mapId != null) {
            Table.nativeSetString(nativePtr, aVar.N, jNativeFindFirstInt, mapId, false);
        }
        Table.nativeSetLong(nativePtr, aVar.O, jNativeFindFirstInt, attractionV2.getIconRes(), false);
        Table.nativeSetLong(nativePtr, aVar.P, jNativeFindFirstInt, attractionV2.getSelectedIconRes(), false);
        String title = attractionV2.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.Q, jNativeFindFirstInt, title, false);
        }
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void wn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(AttractionV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(AttractionV2.class);
        long j = aVar.e;
        while (it.hasNext()) {
            AttractionV2 attractionV2 = (AttractionV2) it.next();
            if (!map.containsKey(attractionV2)) {
                if ((attractionV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(attractionV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) attractionV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(attractionV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                Long lValueOf = Long.valueOf(attractionV2.getId());
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, attractionV2.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(attractionV2.getId()));
                } else {
                    Table.Q(lValueOf);
                }
                map.put(attractionV2, Long.valueOf(jNativeFindFirstInt));
                String name = attractionV2.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                }
                String nameKana = attractionV2.getNameKana();
                if (nameKana != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
                }
                Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, attractionV2.getWeight(), false);
                String parkTypeValue = attractionV2.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, parkTypeValue, false);
                }
                Area area = attractionV2.getArea();
                if (area != null) {
                    Long lValueOf2 = map.get(area);
                    if (lValueOf2 == null) {
                        lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.hn(m, area, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.j, jNativeFindFirstInt, lValueOf2.longValue(), false);
                }
                W<Announcement> announcements = attractionV2.getAnnouncements();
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
                String sponsor = attractionV2.getSponsor();
                if (sponsor != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jNativeFindFirstInt, sponsor, false);
                }
                String overview = attractionV2.getOverview();
                if (overview != null) {
                    Table.nativeSetString(nativePtr, aVar.m, jNativeFindFirstInt, overview, false);
                }
                W<Tag> tags = attractionV2.getTags();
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
                W<Accessibility> accessibilities = attractionV2.getAccessibilities();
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
                String locationCode = attractionV2.getLocationCode();
                if (locationCode != null) {
                    Table.nativeSetString(nativePtr, aVar.p, jNativeFindFirstInt, locationCode, false);
                }
                String latitude = attractionV2.getLatitude();
                if (latitude != null) {
                    Table.nativeSetString(nativePtr, aVar.q, jNativeFindFirstInt, latitude, false);
                }
                String longitude = attractionV2.getLongitude();
                if (longitude != null) {
                    Table.nativeSetString(nativePtr, aVar.r, jNativeFindFirstInt, longitude, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.s, jNativeFindFirstInt, attractionV2.getInsideMap(), false);
                W<RealmString> images = attractionV2.getImages();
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
                String thumbnail = attractionV2.getThumbnail();
                if (thumbnail != null) {
                    Table.nativeSetString(nativePtr, aVar.u, jNativeFindFirstInt, thumbnail, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.v, jNativeFindFirstInt, attractionV2.getSouvenirMedal(), false);
                String note = attractionV2.getNote();
                if (note != null) {
                    Table.nativeSetString(nativePtr, aVar.w, jNativeFindFirstInt, note, false);
                }
                W<RealmString> filters = attractionV2.getFilters();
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
                String facilityCode = attractionV2.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.y, jNativeFindFirstInt, facilityCode, false);
                }
                Boolean photoMapFlg = attractionV2.getPhotoMapFlg();
                if (photoMapFlg != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.z, jNativeFindFirstInt, photoMapFlg.booleanValue(), false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.A, jNativeFindFirstInt, attractionV2.getStandbyPass(), false);
                Table.nativeSetBoolean(nativePtr, aVar.B, jNativeFindFirstInt, attractionV2.getPremierAccess(), false);
                Table.nativeSetBoolean(nativePtr, aVar.C, jNativeFindFirstInt, attractionV2.getEntryRequest(), false);
                Table.nativeSetBoolean(nativePtr, aVar.D, jNativeFindFirstInt, attractionV2.getDummyFacility(), false);
                AttractionType attractionType = attractionV2.getAttractionType();
                if (attractionType != null) {
                    Long lValueOf8 = map.get(attractionType);
                    if (lValueOf8 == null) {
                        lValueOf8 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AttractionTypeRealmProxy.fn(m, attractionType, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.E, jNativeFindFirstInt, lValueOf8.longValue(), false);
                }
                W<Restriction> restrictions = attractionV2.getRestrictions();
                if (restrictions != null) {
                    OsList osList6 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.F);
                    for (Restriction restriction : restrictions) {
                        Long lValueOf9 = map.get(restriction);
                        if (lValueOf9 == null) {
                            lValueOf9 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestrictionRealmProxy.in(m, restriction, map));
                        }
                        osList6.k(lValueOf9.longValue());
                    }
                }
                W<AttractionEffect> effects = attractionV2.getEffects();
                if (effects != null) {
                    OsList osList7 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.G);
                    for (AttractionEffect attractionEffect : effects) {
                        Long lValueOf10 = map.get(attractionEffect);
                        if (lValueOf10 == null) {
                            lValueOf10 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AttractionEffectRealmProxy.fn(m, attractionEffect, map));
                        }
                        osList7.k(lValueOf10.longValue());
                    }
                }
                String showPlaceName = attractionV2.getShowPlaceName();
                if (showPlaceName != null) {
                    Table.nativeSetString(nativePtr, aVar.H, jNativeFindFirstInt, showPlaceName, false);
                }
                Integer showRunningTime = attractionV2.getShowRunningTime();
                if (showRunningTime != null) {
                    Table.nativeSetLong(nativePtr, aVar.I, jNativeFindFirstInt, showRunningTime.longValue(), false);
                }
                String analyticsName = attractionV2.getAnalyticsName();
                if (analyticsName != null) {
                    Table.nativeSetString(nativePtr, aVar.J, jNativeFindFirstInt, analyticsName, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.K, jNativeFindFirstInt, attractionV2.getPriorityPass(), false);
                Table.nativeSetBoolean(nativePtr, aVar.L, jNativeFindFirstInt, attractionV2.getAutoRidePhotoLink(), false);
                AttractionConditionV7 condition = attractionV2.getCondition();
                if (condition != null) {
                    Long lValueOf11 = map.get(condition);
                    if (lValueOf11 == null) {
                        lValueOf11 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy.vn(m, condition, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.M, jNativeFindFirstInt, lValueOf11.longValue(), false);
                }
                String mapId = attractionV2.getMapId();
                if (mapId != null) {
                    Table.nativeSetString(nativePtr, aVar.N, jNativeFindFirstInt, mapId, false);
                }
                Table.nativeSetLong(nativePtr, aVar.O, jNativeFindFirstInt, attractionV2.getIconRes(), false);
                Table.nativeSetLong(nativePtr, aVar.P, jNativeFindFirstInt, attractionV2.getSelectedIconRes(), false);
                String title = attractionV2.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.Q, jNativeFindFirstInt, title, false);
                }
                j = j2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long xn(M m, AttractionV2 attractionV2, Map<Z, Long> map) {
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
        if ((attractionV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(attractionV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) attractionV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(AttractionV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(AttractionV2.class);
        long j15 = aVar.e;
        attractionV2.getId();
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j15, attractionV2.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j15, Long.valueOf(attractionV2.getId()));
        }
        map.put(attractionV2, Long.valueOf(jNativeFindFirstInt));
        String name = attractionV2.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
        }
        String nameKana = attractionV2.getNameKana();
        if (nameKana != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
        }
        Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, attractionV2.getWeight(), false);
        String parkTypeValue = attractionV2.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, parkTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
        }
        Area area = attractionV2.getArea();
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
        W<Announcement> announcements = attractionV2.getAnnouncements();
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
        String sponsor = attractionV2.getSponsor();
        if (sponsor != null) {
            j2 = j;
            Table.nativeSetString(j2, aVar.l, jNativeFindFirstInt, sponsor, false);
        } else {
            j2 = j;
            Table.nativeSetNull(j2, aVar.l, jNativeFindFirstInt, false);
        }
        String overview = attractionV2.getOverview();
        if (overview != null) {
            Table.nativeSetString(j2, aVar.m, jNativeFindFirstInt, overview, false);
        } else {
            Table.nativeSetNull(j2, aVar.m, jNativeFindFirstInt, false);
        }
        OsList osList2 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.n);
        W<Tag> tags = attractionV2.getTags();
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
        W<Accessibility> accessibilities = attractionV2.getAccessibilities();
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
        String locationCode = attractionV2.getLocationCode();
        if (locationCode != null) {
            j4 = j3;
            Table.nativeSetString(j4, aVar.p, jNativeFindFirstInt, locationCode, false);
        } else {
            j4 = j3;
            Table.nativeSetNull(j4, aVar.p, jNativeFindFirstInt, false);
        }
        String latitude = attractionV2.getLatitude();
        if (latitude != null) {
            Table.nativeSetString(j4, aVar.q, jNativeFindFirstInt, latitude, false);
        } else {
            Table.nativeSetNull(j4, aVar.q, jNativeFindFirstInt, false);
        }
        String longitude = attractionV2.getLongitude();
        if (longitude != null) {
            Table.nativeSetString(j4, aVar.r, jNativeFindFirstInt, longitude, false);
        } else {
            Table.nativeSetNull(j4, aVar.r, jNativeFindFirstInt, false);
        }
        Table.nativeSetBoolean(j4, aVar.s, jNativeFindFirstInt, attractionV2.getInsideMap(), false);
        OsList osList4 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.t);
        W<RealmString> images = attractionV2.getImages();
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
        String thumbnail = attractionV2.getThumbnail();
        if (thumbnail != null) {
            j10 = j9;
            Table.nativeSetString(j10, aVar.u, jNativeFindFirstInt, thumbnail, false);
        } else {
            j10 = j9;
            Table.nativeSetNull(j10, aVar.u, jNativeFindFirstInt, false);
        }
        Table.nativeSetBoolean(j10, aVar.v, jNativeFindFirstInt, attractionV2.getSouvenirMedal(), false);
        String note = attractionV2.getNote();
        if (note != null) {
            Table.nativeSetString(j10, aVar.w, jNativeFindFirstInt, note, false);
        } else {
            Table.nativeSetNull(j10, aVar.w, jNativeFindFirstInt, false);
        }
        OsList osList5 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.x);
        W<RealmString> filters = attractionV2.getFilters();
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
        String facilityCode = attractionV2.getFacilityCode();
        if (facilityCode != null) {
            j12 = j11;
            Table.nativeSetString(j12, aVar.y, jNativeFindFirstInt, facilityCode, false);
        } else {
            j12 = j11;
            Table.nativeSetNull(j12, aVar.y, jNativeFindFirstInt, false);
        }
        Boolean photoMapFlg = attractionV2.getPhotoMapFlg();
        if (photoMapFlg != null) {
            Table.nativeSetBoolean(j12, aVar.z, jNativeFindFirstInt, photoMapFlg.booleanValue(), false);
        } else {
            Table.nativeSetNull(j12, aVar.z, jNativeFindFirstInt, false);
        }
        Table.nativeSetBoolean(j12, aVar.A, jNativeFindFirstInt, attractionV2.getStandbyPass(), false);
        Table.nativeSetBoolean(j12, aVar.B, jNativeFindFirstInt, attractionV2.getPremierAccess(), false);
        Table.nativeSetBoolean(j12, aVar.C, jNativeFindFirstInt, attractionV2.getEntryRequest(), false);
        Table.nativeSetBoolean(j12, aVar.D, jNativeFindFirstInt, attractionV2.getDummyFacility(), false);
        AttractionType attractionType = attractionV2.getAttractionType();
        if (attractionType != null) {
            Long lValueOf12 = map.get(attractionType);
            if (lValueOf12 == null) {
                lValueOf12 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AttractionTypeRealmProxy.hn(m, attractionType, map));
            }
            Table.nativeSetLink(j12, aVar.E, jNativeFindFirstInt, lValueOf12.longValue(), false);
        } else {
            Table.nativeNullifyLink(j12, aVar.E, jNativeFindFirstInt);
        }
        OsList osList6 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.F);
        W<Restriction> restrictions = attractionV2.getRestrictions();
        if (restrictions == null || restrictions.size() != osList6.Y()) {
            j13 = j12;
            osList6.K();
            if (restrictions != null) {
                for (Restriction restriction : restrictions) {
                    Long lValueOf13 = map.get(restriction);
                    if (lValueOf13 == null) {
                        lValueOf13 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestrictionRealmProxy.kn(m, restriction, map));
                    }
                    osList6.k(lValueOf13.longValue());
                }
            }
        } else {
            int size6 = restrictions.size();
            int i10 = 0;
            while (i10 < size6) {
                Restriction restriction2 = restrictions.get(i10);
                Long lValueOf14 = map.get(restriction2);
                if (lValueOf14 == null) {
                    lValueOf14 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestrictionRealmProxy.kn(m, restriction2, map));
                }
                osList6.V(i10, lValueOf14.longValue());
                i10++;
                j12 = j12;
            }
            j13 = j12;
        }
        OsList osList7 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.G);
        W<AttractionEffect> effects = attractionV2.getEffects();
        if (effects == null || effects.size() != osList7.Y()) {
            osList7.K();
            if (effects != null) {
                for (AttractionEffect attractionEffect : effects) {
                    Long lValueOf15 = map.get(attractionEffect);
                    if (lValueOf15 == null) {
                        lValueOf15 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AttractionEffectRealmProxy.hn(m, attractionEffect, map));
                    }
                    osList7.k(lValueOf15.longValue());
                }
            }
        } else {
            int size7 = effects.size();
            for (int i11 = 0; i11 < size7; i11++) {
                AttractionEffect attractionEffect2 = effects.get(i11);
                Long lValueOf16 = map.get(attractionEffect2);
                if (lValueOf16 == null) {
                    lValueOf16 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AttractionEffectRealmProxy.hn(m, attractionEffect2, map));
                }
                osList7.V(i11, lValueOf16.longValue());
            }
        }
        String showPlaceName = attractionV2.getShowPlaceName();
        if (showPlaceName != null) {
            j14 = j13;
            Table.nativeSetString(j14, aVar.H, jNativeFindFirstInt, showPlaceName, false);
        } else {
            j14 = j13;
            Table.nativeSetNull(j14, aVar.H, jNativeFindFirstInt, false);
        }
        Integer showRunningTime = attractionV2.getShowRunningTime();
        if (showRunningTime != null) {
            Table.nativeSetLong(j14, aVar.I, jNativeFindFirstInt, showRunningTime.longValue(), false);
        } else {
            Table.nativeSetNull(j14, aVar.I, jNativeFindFirstInt, false);
        }
        String analyticsName = attractionV2.getAnalyticsName();
        if (analyticsName != null) {
            Table.nativeSetString(j14, aVar.J, jNativeFindFirstInt, analyticsName, false);
        } else {
            Table.nativeSetNull(j14, aVar.J, jNativeFindFirstInt, false);
        }
        Table.nativeSetBoolean(j14, aVar.K, jNativeFindFirstInt, attractionV2.getPriorityPass(), false);
        Table.nativeSetBoolean(j14, aVar.L, jNativeFindFirstInt, attractionV2.getAutoRidePhotoLink(), false);
        AttractionConditionV7 condition = attractionV2.getCondition();
        if (condition != null) {
            Long lValueOf17 = map.get(condition);
            if (lValueOf17 == null) {
                lValueOf17 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy.xn(m, condition, map));
            }
            Table.nativeSetLink(j14, aVar.M, jNativeFindFirstInt, lValueOf17.longValue(), false);
        } else {
            Table.nativeNullifyLink(j14, aVar.M, jNativeFindFirstInt);
        }
        String mapId = attractionV2.getMapId();
        if (mapId != null) {
            Table.nativeSetString(j14, aVar.N, jNativeFindFirstInt, mapId, false);
        } else {
            Table.nativeSetNull(j14, aVar.N, jNativeFindFirstInt, false);
        }
        Table.nativeSetLong(j14, aVar.O, jNativeFindFirstInt, attractionV2.getIconRes(), false);
        Table.nativeSetLong(j14, aVar.P, jNativeFindFirstInt, attractionV2.getSelectedIconRes(), false);
        String title = attractionV2.getTitle();
        if (title != null) {
            Table.nativeSetString(j14, aVar.Q, jNativeFindFirstInt, title, false);
            return jNativeFindFirstInt;
        }
        Table.nativeSetNull(j14, aVar.Q, jNativeFindFirstInt, false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void yn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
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
        Table tableN1 = m.n1(AttractionV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(AttractionV2.class);
        long j24 = aVar.e;
        while (it.hasNext()) {
            AttractionV2 attractionV2 = (AttractionV2) it.next();
            if (!map.containsKey(attractionV2)) {
                if ((attractionV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(attractionV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) attractionV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(attractionV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                attractionV2.getId();
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j24, attractionV2.getId());
                long j25 = j24;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j25, Long.valueOf(attractionV2.getId()));
                }
                map.put(attractionV2, Long.valueOf(jNativeFindFirstInt));
                String name = attractionV2.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
                }
                String nameKana = attractionV2.getNameKana();
                if (nameKana != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
                }
                Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, attractionV2.getWeight(), false);
                String parkTypeValue = attractionV2.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, parkTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
                }
                Area area = attractionV2.getArea();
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
                W<Announcement> announcements = attractionV2.getAnnouncements();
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
                String sponsor = attractionV2.getSponsor();
                if (sponsor != null) {
                    j3 = j;
                    j4 = j2;
                    Table.nativeSetString(j3, aVar.l, j4, sponsor, false);
                } else {
                    j3 = j;
                    j4 = j2;
                    Table.nativeSetNull(j3, aVar.l, j4, false);
                }
                String overview = attractionV2.getOverview();
                if (overview != null) {
                    Table.nativeSetString(j3, aVar.m, j4, overview, false);
                } else {
                    Table.nativeSetNull(j3, aVar.m, j4, false);
                }
                OsList osList2 = new OsList(tableN1.v(j4), aVar.n);
                W<Tag> tags = attractionV2.getTags();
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
                W<Accessibility> accessibilities = attractionV2.getAccessibilities();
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
                String locationCode = attractionV2.getLocationCode();
                if (locationCode != null) {
                    j11 = j9;
                    j12 = j10;
                    Table.nativeSetString(j11, aVar.p, j12, locationCode, false);
                } else {
                    j11 = j9;
                    j12 = j10;
                    Table.nativeSetNull(j11, aVar.p, j12, false);
                }
                String latitude = attractionV2.getLatitude();
                if (latitude != null) {
                    Table.nativeSetString(j11, aVar.q, j12, latitude, false);
                } else {
                    Table.nativeSetNull(j11, aVar.q, j12, false);
                }
                String longitude = attractionV2.getLongitude();
                if (longitude != null) {
                    Table.nativeSetString(j11, aVar.r, j12, longitude, false);
                } else {
                    Table.nativeSetNull(j11, aVar.r, j12, false);
                }
                Table.nativeSetBoolean(j11, aVar.s, j12, attractionV2.getInsideMap(), false);
                OsList osList4 = new OsList(tableN1.v(j12), aVar.t);
                W<RealmString> images = attractionV2.getImages();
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
                String thumbnail = attractionV2.getThumbnail();
                if (thumbnail != null) {
                    j15 = j13;
                    j16 = j14;
                    Table.nativeSetString(j15, aVar.u, j16, thumbnail, false);
                } else {
                    j15 = j13;
                    j16 = j14;
                    Table.nativeSetNull(j15, aVar.u, j16, false);
                }
                Table.nativeSetBoolean(j15, aVar.v, j16, attractionV2.getSouvenirMedal(), false);
                String note = attractionV2.getNote();
                if (note != null) {
                    Table.nativeSetString(j15, aVar.w, j16, note, false);
                } else {
                    Table.nativeSetNull(j15, aVar.w, j16, false);
                }
                OsList osList5 = new OsList(tableN1.v(j16), aVar.x);
                W<RealmString> filters = attractionV2.getFilters();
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
                String facilityCode = attractionV2.getFacilityCode();
                if (facilityCode != null) {
                    j19 = j17;
                    j20 = j18;
                    Table.nativeSetString(j19, aVar.y, j20, facilityCode, false);
                } else {
                    j19 = j17;
                    j20 = j18;
                    Table.nativeSetNull(j19, aVar.y, j20, false);
                }
                Boolean photoMapFlg = attractionV2.getPhotoMapFlg();
                if (photoMapFlg != null) {
                    Table.nativeSetBoolean(j19, aVar.z, j20, photoMapFlg.booleanValue(), false);
                } else {
                    Table.nativeSetNull(j19, aVar.z, j20, false);
                }
                Table.nativeSetBoolean(j19, aVar.A, j20, attractionV2.getStandbyPass(), false);
                Table.nativeSetBoolean(j19, aVar.B, j20, attractionV2.getPremierAccess(), false);
                Table.nativeSetBoolean(j19, aVar.C, j20, attractionV2.getEntryRequest(), false);
                Table.nativeSetBoolean(j19, aVar.D, j20, attractionV2.getDummyFacility(), false);
                AttractionType attractionType = attractionV2.getAttractionType();
                if (attractionType != null) {
                    Long lValueOf12 = map.get(attractionType);
                    if (lValueOf12 == null) {
                        lValueOf12 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AttractionTypeRealmProxy.hn(m, attractionType, map));
                    }
                    Table.nativeSetLink(j19, aVar.E, j20, lValueOf12.longValue(), false);
                } else {
                    Table.nativeNullifyLink(j19, aVar.E, j20);
                }
                OsList osList6 = new OsList(tableN1.v(j20), aVar.F);
                W<Restriction> restrictions = attractionV2.getRestrictions();
                if (restrictions == null || restrictions.size() != osList6.Y()) {
                    j21 = j19;
                    osList6.K();
                    if (restrictions != null) {
                        for (Restriction restriction : restrictions) {
                            Long lValueOf13 = map.get(restriction);
                            if (lValueOf13 == null) {
                                lValueOf13 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestrictionRealmProxy.kn(m, restriction, map));
                            }
                            osList6.k(lValueOf13.longValue());
                        }
                    }
                } else {
                    int size6 = restrictions.size();
                    int i10 = 0;
                    while (i10 < size6) {
                        Restriction restriction2 = restrictions.get(i10);
                        Long lValueOf14 = map.get(restriction2);
                        if (lValueOf14 == null) {
                            lValueOf14 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestrictionRealmProxy.kn(m, restriction2, map));
                        }
                        osList6.V(i10, lValueOf14.longValue());
                        i10++;
                        size6 = size6;
                        j19 = j19;
                    }
                    j21 = j19;
                }
                OsList osList7 = new OsList(tableN1.v(j20), aVar.G);
                W<AttractionEffect> effects = attractionV2.getEffects();
                if (effects == null || effects.size() != osList7.Y()) {
                    j22 = j20;
                    osList7.K();
                    if (effects != null) {
                        for (AttractionEffect attractionEffect : effects) {
                            Long lValueOf15 = map.get(attractionEffect);
                            if (lValueOf15 == null) {
                                lValueOf15 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AttractionEffectRealmProxy.hn(m, attractionEffect, map));
                            }
                            osList7.k(lValueOf15.longValue());
                        }
                    }
                } else {
                    int size7 = effects.size();
                    int i11 = 0;
                    while (i11 < size7) {
                        AttractionEffect attractionEffect2 = effects.get(i11);
                        Long lValueOf16 = map.get(attractionEffect2);
                        if (lValueOf16 == null) {
                            lValueOf16 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AttractionEffectRealmProxy.hn(m, attractionEffect2, map));
                        }
                        osList7.V(i11, lValueOf16.longValue());
                        i11++;
                        effects = effects;
                        size7 = size7;
                        j20 = j20;
                    }
                    j22 = j20;
                }
                String showPlaceName = attractionV2.getShowPlaceName();
                if (showPlaceName != null) {
                    nativePtr = j21;
                    j23 = j22;
                    Table.nativeSetString(nativePtr, aVar.H, j23, showPlaceName, false);
                } else {
                    nativePtr = j21;
                    j23 = j22;
                    Table.nativeSetNull(nativePtr, aVar.H, j23, false);
                }
                Integer showRunningTime = attractionV2.getShowRunningTime();
                if (showRunningTime != null) {
                    Table.nativeSetLong(nativePtr, aVar.I, j23, showRunningTime.longValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.I, j23, false);
                }
                String analyticsName = attractionV2.getAnalyticsName();
                if (analyticsName != null) {
                    Table.nativeSetString(nativePtr, aVar.J, j23, analyticsName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.J, j23, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.K, j23, attractionV2.getPriorityPass(), false);
                Table.nativeSetBoolean(nativePtr, aVar.L, j23, attractionV2.getAutoRidePhotoLink(), false);
                AttractionConditionV7 condition = attractionV2.getCondition();
                if (condition != null) {
                    Long lValueOf17 = map.get(condition);
                    if (lValueOf17 == null) {
                        lValueOf17 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxy.xn(m, condition, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.M, j23, lValueOf17.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.M, j23);
                }
                String mapId = attractionV2.getMapId();
                if (mapId != null) {
                    Table.nativeSetString(nativePtr, aVar.N, j23, mapId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.N, j23, false);
                }
                Table.nativeSetLong(nativePtr, aVar.O, j23, attractionV2.getIconRes(), false);
                Table.nativeSetLong(nativePtr, aVar.P, j23, attractionV2.getSelectedIconRes(), false);
                String title = attractionV2.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.Q, j23, title, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.Q, j23, false);
                }
                j24 = j25;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_AttractionV2RealmProxy zn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(AttractionV2.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_AttractionV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_AttractionV2RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_attractionv2realmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    /* JADX INFO: renamed from: Ba */
    public AttractionType getAttractionType() {
        this.O.e().i();
        if (this.O.f().N(this.N.E)) {
            return null;
        }
        return (AttractionType) this.O.e().Q(AttractionType.class, this.O.f().q(this.N.E), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    /* JADX INFO: renamed from: C */
    public String getMapId() {
        this.O.e().i();
        return this.O.f().O(this.N.N);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    /* JADX INFO: renamed from: C0 */
    public W<Tag> getTags() {
        this.O.e().i();
        W<Tag> w = this.Q;
        if (w != null) {
            return w;
        }
        W<Tag> w2 = new W<>(Tag.class, this.O.f().G(this.N.n), this.O.e());
        this.Q = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    /* JADX INFO: renamed from: D */
    public int getSelectedIconRes() {
        this.O.e().i();
        return (int) this.O.f().E(this.N.P);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    public void D0(W<Announcement> w) {
        int i = 0;
        if (this.O.g()) {
            if (!this.O.c() || this.O.d().contains("announcements")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.O.e();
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
        this.O.e().i();
        OsList osListG = this.O.f().G(this.N.k);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (Announcement) w.get(i);
                this.O.b(z);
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
            this.O.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    /* JADX INFO: renamed from: E8 */
    public String getShowPlaceName() {
        this.O.e().i();
        return this.O.f().O(this.N.H);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    /* JADX INFO: renamed from: G1 */
    public AttractionConditionV7 getCondition() {
        this.O.e().i();
        if (this.O.f().N(this.N.M)) {
            return null;
        }
        return (AttractionConditionV7) this.O.e().Q(AttractionConditionV7.class, this.O.f().q(this.N.M), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    /* JADX INFO: renamed from: H0 */
    public String getOverview() {
        this.O.e().i();
        return this.O.f().O(this.N.m);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    public void Hi(AttractionConditionV7 attractionConditionV7) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.O.e();
        if (!this.O.g()) {
            this.O.e().i();
            if (attractionConditionV7 == 0) {
                this.O.f().J(this.N.M);
                return;
            } else {
                this.O.b(attractionConditionV7);
                this.O.f().i(this.N.M, ((io.realm.internal.o) attractionConditionV7).wd().f().T());
                return;
            }
        }
        if (this.O.c()) {
            if (this.O.d().contains("condition")) {
                abstractC1490c0 = attractionConditionV7;
                return;
            }
            if (attractionConditionV7 != 0) {
                boolean zWm = AbstractC1490c0.Wm(attractionConditionV7);
                abstractC1490c0 = attractionConditionV7;
                if (!zWm) {
                    abstractC1490c0 = (AttractionConditionV7) m.b1(attractionConditionV7, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.O.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.N.M);
            } else {
                this.O.b(abstractC1490c0);
                qVarF.b().L(this.N.M, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    public void I0(boolean z) {
        if (!this.O.g()) {
            this.O.e().i();
            this.O.f().x(this.N.B, z);
        } else if (this.O.c()) {
            io.realm.internal.q qVarF = this.O.f();
            qVarF.b().I(this.N.B, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    public void J0(String str) {
        if (!this.O.g()) {
            this.O.e().i();
            if (str == null) {
                this.O.f().n(this.N.m);
                return;
            } else {
                this.O.f().a(this.N.m, str);
                return;
            }
        }
        if (this.O.c()) {
            io.realm.internal.q qVarF = this.O.f();
            if (str == null) {
                qVarF.b().N(this.N.m, qVarF.T(), true);
            } else {
                qVarF.b().O(this.N.m, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.O != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.N = (a) dVar.c();
        J<AttractionV2> j = new J<>(this);
        this.O = j;
        j.m(dVar.e());
        this.O.n(dVar.f());
        this.O.j(dVar.b());
        this.O.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    public void L0(W<Accessibility> w) {
        int i = 0;
        if (this.O.g()) {
            if (!this.O.c() || this.O.d().contains("accessibilities")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.O.e();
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
        this.O.e().i();
        OsList osListG = this.O.f().G(this.N.o);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (Accessibility) w.get(i);
                this.O.b(z);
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
            this.O.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    public void L6(W<AttractionEffect> w) {
        int i = 0;
        if (this.O.g()) {
            if (!this.O.c() || this.O.d().contains("effects")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.O.e();
                W<AttractionEffect> w2 = new W<>();
                for (AttractionEffect attractionEffect : w) {
                    if (attractionEffect == null || AbstractC1490c0.Wm(attractionEffect)) {
                        w2.add(attractionEffect);
                    } else {
                        w2.add((AttractionEffect) m.b1(attractionEffect, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.O.e().i();
        OsList osListG = this.O.f().G(this.N.G);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (AttractionEffect) w.get(i);
                this.O.b(z);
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
            Z z2 = (AttractionEffect) w.get(i);
            this.O.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    /* JADX INFO: renamed from: M */
    public Area getArea() {
        this.O.e().i();
        if (this.O.f().N(this.N.j)) {
            return null;
        }
        return (Area) this.O.e().Q(Area.class, this.O.f().q(this.N.j), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    public void M0(String str) {
        if (!this.O.g()) {
            this.O.e().i();
            if (str == null) {
                this.O.f().n(this.N.p);
                return;
            } else {
                this.O.f().a(this.N.p, str);
                return;
            }
        }
        if (this.O.c()) {
            io.realm.internal.q qVarF = this.O.f();
            if (str == null) {
                qVarF.b().N(this.N.p, qVarF.T(), true);
            } else {
                qVarF.b().O(this.N.p, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    /* JADX INFO: renamed from: N0 */
    public W<Accessibility> getAccessibilities() {
        this.O.e().i();
        W<Accessibility> w = this.R;
        if (w != null) {
            return w;
        }
        W<Accessibility> w2 = new W<>(Accessibility.class, this.O.f().G(this.N.o), this.O.e());
        this.R = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    /* JADX INFO: renamed from: Nh */
    public boolean getAutoRidePhotoLink() {
        this.O.e().i();
        return this.O.f().D(this.N.L);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    /* JADX INFO: renamed from: O */
    public String getThumbnail() {
        this.O.e().i();
        return this.O.f().O(this.N.u);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    /* JADX INFO: renamed from: O0 */
    public Boolean getPhotoMapFlg() {
        this.O.e().i();
        if (this.O.f().k(this.N.z)) {
            return null;
        }
        return Boolean.valueOf(this.O.f().D(this.N.z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    public void P(Area area) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.O.e();
        if (!this.O.g()) {
            this.O.e().i();
            if (area == 0) {
                this.O.f().J(this.N.j);
                return;
            } else {
                this.O.b(area);
                this.O.f().i(this.N.j, ((io.realm.internal.o) area).wd().f().T());
                return;
            }
        }
        if (this.O.c()) {
            if (this.O.d().contains("area")) {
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
            io.realm.internal.q qVarF = this.O.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.N.j);
            } else {
                this.O.b(abstractC1490c0);
                qVarF.b().L(this.N.j, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    /* JADX INFO: renamed from: Q */
    public String getNameKana() {
        this.O.e().i();
        return this.O.f().O(this.N.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    public void R(String str) {
        if (!this.O.g()) {
            this.O.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'nameKana' to null.");
            }
            this.O.f().a(this.N.g, str);
            return;
        }
        if (this.O.c()) {
            io.realm.internal.q qVarF = this.O.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'nameKana' to null.");
            }
            qVarF.b().O(this.N.g, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    /* JADX INFO: renamed from: R0 */
    public W<Announcement> getAnnouncements() {
        this.O.e().i();
        W<Announcement> w = this.P;
        if (w != null) {
            return w;
        }
        W<Announcement> w2 = new W<>(Announcement.class, this.O.f().G(this.N.k), this.O.e());
        this.P = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    /* JADX INFO: renamed from: Rm */
    public W<Restriction> getRestrictions() {
        this.O.e().i();
        W<Restriction> w = this.U;
        if (w != null) {
            return w;
        }
        W<Restriction> w2 = new W<>(Restriction.class, this.O.f().G(this.N.F), this.O.e());
        this.U = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    public void S(String str) {
        if (!this.O.g()) {
            this.O.e().i();
            if (str == null) {
                this.O.f().n(this.N.u);
                return;
            } else {
                this.O.f().a(this.N.u, str);
                return;
            }
        }
        if (this.O.c()) {
            io.realm.internal.q qVarF = this.O.f();
            if (str == null) {
                qVarF.b().N(this.N.u, qVarF.T(), true);
            } else {
                qVarF.b().O(this.N.u, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    public void S0(boolean z) {
        if (!this.O.g()) {
            this.O.e().i();
            this.O.f().x(this.N.A, z);
        } else if (this.O.c()) {
            io.realm.internal.q qVarF = this.O.f();
            qVarF.b().I(this.N.A, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    /* JADX INFO: renamed from: T */
    public boolean getEntryRequest() {
        this.O.e().i();
        return this.O.f().D(this.N.C);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    public void T0(Boolean bool) {
        if (!this.O.g()) {
            this.O.e().i();
            if (bool == null) {
                this.O.f().n(this.N.z);
                return;
            } else {
                this.O.f().x(this.N.z, bool.booleanValue());
                return;
            }
        }
        if (this.O.c()) {
            io.realm.internal.q qVarF = this.O.f();
            if (bool == null) {
                qVarF.b().N(this.N.z, qVarF.T(), true);
            } else {
                qVarF.b().I(this.N.z, qVarF.T(), bool.booleanValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    public void U(W<RealmString> w) {
        int i = 0;
        if (this.O.g()) {
            if (!this.O.c() || this.O.d().contains("images")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.O.e();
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
        this.O.e().i();
        OsList osListG = this.O.f().G(this.N.t);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.O.b(z);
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
            this.O.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    public void U7(boolean z) {
        if (!this.O.g()) {
            this.O.e().i();
            this.O.f().x(this.N.K, z);
        } else if (this.O.c()) {
            io.realm.internal.q qVarF = this.O.f();
            qVarF.b().I(this.N.K, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    /* JADX INFO: renamed from: W */
    public String getSponsor() {
        this.O.e().i();
        return this.O.f().O(this.N.l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    public void X(String str) {
        if (!this.O.g()) {
            this.O.e().i();
            if (str == null) {
                this.O.f().n(this.N.l);
                return;
            } else {
                this.O.f().a(this.N.l, str);
                return;
            }
        }
        if (this.O.c()) {
            io.realm.internal.q qVarF = this.O.f();
            if (str == null) {
                qVarF.b().N(this.N.l, qVarF.T(), true);
            } else {
                qVarF.b().O(this.N.l, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    /* JADX INFO: renamed from: X4 */
    public Integer getShowRunningTime() {
        this.O.e().i();
        if (this.O.f().k(this.N.I)) {
            return null;
        }
        return Integer.valueOf((int) this.O.f().E(this.N.I));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    public void Yg(String str) {
        if (!this.O.g()) {
            this.O.e().i();
            if (str == null) {
                this.O.f().n(this.N.H);
                return;
            } else {
                this.O.f().a(this.N.H, str);
                return;
            }
        }
        if (this.O.c()) {
            io.realm.internal.q qVarF = this.O.f();
            if (str == null) {
                qVarF.b().N(this.N.H, qVarF.T(), true);
            } else {
                qVarF.b().O(this.N.H, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    /* JADX INFO: renamed from: Z */
    public W<RealmString> getImages() {
        this.O.e().i();
        W<RealmString> w = this.S;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.O.f().G(this.N.t), this.O.e());
        this.S = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    /* JADX INFO: renamed from: a */
    public long getId() {
        this.O.e().i();
        return this.O.f().E(this.N.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    public void a5(Integer num) {
        if (!this.O.g()) {
            this.O.e().i();
            if (num == null) {
                this.O.f().n(this.N.I);
                return;
            } else {
                this.O.f().j(this.N.I, num.intValue());
                return;
            }
        }
        if (this.O.c()) {
            io.realm.internal.q qVarF = this.O.f();
            if (num == null) {
                qVarF.b().N(this.N.I, qVarF.T(), true);
            } else {
                qVarF.b().M(this.N.I, qVarF.T(), num.intValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    public void b(String str) {
        if (!this.O.g()) {
            this.O.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            this.O.f().a(this.N.f, str);
            return;
        }
        if (this.O.c()) {
            io.realm.internal.q qVarF = this.O.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            qVarF.b().O(this.N.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    public void b0(boolean z) {
        if (!this.O.g()) {
            this.O.e().i();
            this.O.f().x(this.N.C, z);
        } else if (this.O.c()) {
            io.realm.internal.q qVarF = this.O.f();
            qVarF.b().I(this.N.C, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    public void b8(W<Restriction> w) {
        int i = 0;
        if (this.O.g()) {
            if (!this.O.c() || this.O.d().contains("restrictions")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.O.e();
                W<Restriction> w2 = new W<>();
                for (Restriction restriction : w) {
                    if (restriction == null || AbstractC1490c0.Wm(restriction)) {
                        w2.add(restriction);
                    } else {
                        w2.add((Restriction) m.b1(restriction, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.O.e().i();
        OsList osListG = this.O.f().G(this.N.F);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (Restriction) w.get(i);
                this.O.b(z);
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
            Z z2 = (Restriction) w.get(i);
            this.O.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.O.e().i();
        return this.O.f().O(this.N.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    public void d(long j) {
        if (this.O.g()) {
            return;
        }
        this.O.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    /* JADX INFO: renamed from: e */
    public long getWeight() {
        this.O.e().i();
        return this.O.f().E(this.N.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    public void e0(String str) {
        if (!this.O.g()) {
            this.O.e().i();
            if (str == null) {
                this.O.f().n(this.N.w);
                return;
            } else {
                this.O.f().a(this.N.w, str);
                return;
            }
        }
        if (this.O.c()) {
            io.realm.internal.q qVarF = this.O.f();
            if (str == null) {
                qVarF.b().N(this.N.w, qVarF.T(), true);
            } else {
                qVarF.b().O(this.N.w, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    /* JADX INFO: renamed from: f */
    public String getFacilityCode() {
        this.O.e().i();
        return this.O.f().O(this.N.y);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    /* JADX INFO: renamed from: f0 */
    public boolean getPremierAccess() {
        this.O.e().i();
        return this.O.f().D(this.N.B);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    public void g(String str) {
        if (!this.O.g()) {
            this.O.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            this.O.f().a(this.N.y, str);
            return;
        }
        if (this.O.c()) {
            io.realm.internal.q qVarF = this.O.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            qVarF.b().O(this.N.y, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    /* JADX INFO: renamed from: g0 */
    public String getNote() {
        this.O.e().i();
        return this.O.f().O(this.N.w);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    public void h(long j) {
        if (!this.O.g()) {
            this.O.e().i();
            this.O.f().j(this.N.h, j);
        } else if (this.O.c()) {
            io.realm.internal.q qVarF = this.O.f();
            qVarF.b().M(this.N.h, qVarF.T(), j, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    public void i(String str) {
        if (!this.O.g()) {
            this.O.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            this.O.f().a(this.N.Q, str);
            return;
        }
        if (this.O.c()) {
            io.realm.internal.q qVarF = this.O.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            qVarF.b().O(this.N.Q, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    /* JADX INFO: renamed from: j */
    public String getTitle() {
        this.O.e().i();
        return this.O.f().O(this.N.Q);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    public void ja(AttractionType attractionType) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.O.e();
        if (!this.O.g()) {
            this.O.e().i();
            if (attractionType == 0) {
                this.O.f().J(this.N.E);
                return;
            } else {
                this.O.b(attractionType);
                this.O.f().i(this.N.E, ((io.realm.internal.o) attractionType).wd().f().T());
                return;
            }
        }
        if (this.O.c()) {
            if (this.O.d().contains("attractionType")) {
                abstractC1490c0 = attractionType;
                return;
            }
            if (attractionType != 0) {
                boolean zWm = AbstractC1490c0.Wm(attractionType);
                abstractC1490c0 = attractionType;
                if (!zWm) {
                    abstractC1490c0 = (AttractionType) m.b1(attractionType, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.O.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.N.E);
            } else {
                this.O.b(abstractC1490c0);
                qVarF.b().L(this.N.E, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    /* JADX INFO: renamed from: k */
    public String getParkTypeValue() {
        this.O.e().i();
        return this.O.f().O(this.N.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    public void l(String str) {
        if (!this.O.g()) {
            this.O.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'parkTypeValue' to null.");
            }
            this.O.f().a(this.N.i, str);
            return;
        }
        if (this.O.c()) {
            io.realm.internal.q qVarF = this.O.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'parkTypeValue' to null.");
            }
            qVarF.b().O(this.N.i, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    /* JADX INFO: renamed from: m */
    public String getLatitude() {
        this.O.e().i();
        return this.O.f().O(this.N.q);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    public void m0(W<RealmString> w) {
        int i = 0;
        if (this.O.g()) {
            if (!this.O.c() || this.O.d().contains("filters")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.O.e();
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
        this.O.e().i();
        OsList osListG = this.O.f().G(this.N.x);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.O.b(z);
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
            this.O.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    /* JADX INFO: renamed from: n */
    public String getLongitude() {
        this.O.e().i();
        return this.O.f().O(this.N.r);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    /* JADX INFO: renamed from: n0 */
    public W<RealmString> getFilters() {
        this.O.e().i();
        W<RealmString> w = this.T;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.O.f().G(this.N.x), this.O.e());
        this.T = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    public void o(String str) {
        if (!this.O.g()) {
            this.O.e().i();
            if (str == null) {
                this.O.f().n(this.N.r);
                return;
            } else {
                this.O.f().a(this.N.r, str);
                return;
            }
        }
        if (this.O.c()) {
            io.realm.internal.q qVarF = this.O.f();
            if (str == null) {
                qVarF.b().N(this.N.r, qVarF.T(), true);
            } else {
                qVarF.b().O(this.N.r, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    /* JADX INFO: renamed from: o0 */
    public boolean getStandbyPass() {
        this.O.e().i();
        return this.O.f().D(this.N.A);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    public void p(String str) {
        if (!this.O.g()) {
            this.O.e().i();
            if (str == null) {
                this.O.f().n(this.N.q);
                return;
            } else {
                this.O.f().a(this.N.q, str);
                return;
            }
        }
        if (this.O.c()) {
            io.realm.internal.q qVarF = this.O.f();
            if (str == null) {
                qVarF.b().N(this.N.q, qVarF.T(), true);
            } else {
                qVarF.b().O(this.N.q, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    public void q(String str) {
        if (!this.O.g()) {
            this.O.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'analyticsName' to null.");
            }
            this.O.f().a(this.N.J, str);
            return;
        }
        if (this.O.c()) {
            io.realm.internal.q qVarF = this.O.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'analyticsName' to null.");
            }
            qVarF.b().O(this.N.J, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    /* JADX INFO: renamed from: q0 */
    public boolean getSouvenirMedal() {
        this.O.e().i();
        return this.O.f().D(this.N.v);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    /* JADX INFO: renamed from: r */
    public String getAnalyticsName() {
        this.O.e().i();
        return this.O.f().O(this.N.J);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    public void r0(boolean z) {
        if (!this.O.g()) {
            this.O.e().i();
            this.O.f().x(this.N.v, z);
        } else if (this.O.c()) {
            io.realm.internal.q qVarF = this.O.f();
            qVarF.b().I(this.N.v, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    /* JADX INFO: renamed from: s */
    public boolean getInsideMap() {
        this.O.e().i();
        return this.O.f().D(this.N.s);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    /* JADX INFO: renamed from: s4 */
    public boolean getPriorityPass() {
        this.O.e().i();
        return this.O.f().D(this.N.K);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    public void t(boolean z) {
        if (!this.O.g()) {
            this.O.e().i();
            this.O.f().x(this.N.s, z);
        } else if (this.O.c()) {
            io.realm.internal.q qVarF = this.O.f();
            qVarF.b().I(this.N.s, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    public void th(boolean z) {
        if (!this.O.g()) {
            this.O.e().i();
            this.O.f().x(this.N.L, z);
        } else if (this.O.c()) {
            io.realm.internal.q qVarF = this.O.f();
            qVarF.b().I(this.N.L, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    /* JADX INFO: renamed from: u0 */
    public String getLocationCode() {
        this.O.e().i();
        return this.O.f().O(this.N.p);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    /* JADX INFO: renamed from: v */
    public int getIconRes() {
        this.O.e().i();
        return (int) this.O.f().E(this.N.O);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    /* JADX INFO: renamed from: w6 */
    public W<AttractionEffect> getEffects() {
        this.O.e().i();
        W<AttractionEffect> w = this.V;
        if (w != null) {
            return w;
        }
        W<AttractionEffect> w2 = new W<>(AttractionEffect.class, this.O.f().G(this.N.G), this.O.e());
        this.V = w2;
        return w2;
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.O;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    public void x(int i) {
        if (!this.O.g()) {
            this.O.e().i();
            this.O.f().j(this.N.P, i);
        } else if (this.O.c()) {
            io.realm.internal.q qVarF = this.O.f();
            qVarF.b().M(this.N.P, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    /* JADX INFO: renamed from: x0 */
    public boolean getDummyFacility() {
        this.O.e().i();
        return this.O.f().D(this.N.D);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    public void y(int i) {
        if (!this.O.g()) {
            this.O.e().i();
            this.O.f().j(this.N.O, i);
        } else if (this.O.c()) {
            io.realm.internal.q qVarF = this.O.f();
            qVarF.b().M(this.N.O, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    public void y0(boolean z) {
        if (!this.O.g()) {
            this.O.e().i();
            this.O.f().x(this.N.D, z);
        } else if (this.O.c()) {
            io.realm.internal.q qVarF = this.O.f();
            qVarF.b().I(this.N.D, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    public void z(String str) {
        if (!this.O.g()) {
            this.O.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'mapId' to null.");
            }
            this.O.f().a(this.N.N, str);
            return;
        }
        if (this.O.c()) {
            io.realm.internal.q qVarF = this.O.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'mapId' to null.");
            }
            qVarF.b().O(this.N.N, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionV2, io.realm.InterfaceC1632y1
    public void z0(W<Tag> w) {
        int i = 0;
        if (this.O.g()) {
            if (!this.O.c() || this.O.d().contains("tags")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.O.e();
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
        this.O.e().i();
        OsList osListG = this.O.f().G(this.N.n);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (Tag) w.get(i);
                this.O.b(z);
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
            this.O.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }
}
