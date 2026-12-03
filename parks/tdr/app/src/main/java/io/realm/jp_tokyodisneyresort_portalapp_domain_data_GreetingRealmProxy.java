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
import jp.tokyodisneyresort.portalapp.domain.data.CharacterSpecify;
import jp.tokyodisneyresort.portalapp.domain.data.Greeting;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingSchedule;
import jp.tokyodisneyresort.portalapp.domain.data.Tag;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_GreetingRealmProxy extends Greeting implements io.realm.internal.o, InterfaceC1598r2 {
    private static final OsObjectSchemaInfo P = rn();
    private a I;
    private J<Greeting> J;
    private W<Announcement> K;
    private W<Tag> L;
    private W<Accessibility> M;
    private W<RealmString> N;
    private W<RealmString> O;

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
            super(34);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("Greeting");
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
            this.E = a("characterSpecify", "characterSpecify", osObjectSchemaInfoB);
            this.F = a("analyticsName", "analyticsName", osObjectSchemaInfoB);
            this.G = a("condition", "condition", osObjectSchemaInfoB);
            this.H = a("schedule", "schedule", osObjectSchemaInfoB);
            this.I = a("mapId", "mapId", osObjectSchemaInfoB);
            this.J = a("iconRes", "iconRes", osObjectSchemaInfoB);
            this.K = a("selectedIconRes", "selectedIconRes", osObjectSchemaInfoB);
            this.L = a("title", "title", osObjectSchemaInfoB);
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
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_GreetingRealmProxy() {
        this.J.k();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0164  */
    /* JADX WARN: Code duplicated, block: B:19:0x0172  */
    /* JADX WARN: Code duplicated, block: B:21:0x0181  */
    /* JADX WARN: Code duplicated, block: B:22:0x0185  */
    /* JADX WARN: Code duplicated, block: B:26:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:29:0x01af  */
    /* JADX WARN: Code duplicated, block: B:31:0x01be  */
    /* JADX WARN: Code duplicated, block: B:32:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:36:0x01de  */
    /* JADX WARN: Code duplicated, block: B:39:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:41:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:42:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:46:0x021d  */
    /* JADX WARN: Code duplicated, block: B:49:0x022b  */
    /* JADX WARN: Code duplicated, block: B:51:0x023a  */
    /* JADX WARN: Code duplicated, block: B:52:0x023e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0258  */
    /* JADX WARN: Code duplicated, block: B:59:0x0265  */
    /* JADX WARN: Code duplicated, block: B:61:0x0274  */
    /* JADX WARN: Code duplicated, block: B:62:0x0278  */
    /* JADX WARN: Code duplicated, block: B:66:0x0292  */
    /* JADX WARN: Code duplicated, block: B:67:0x0296  */
    /* JADX WARN: Code duplicated, block: B:69:0x029e  */
    /* JADX WARN: Code duplicated, block: B:70:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:73:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:74:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:76:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:77:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:80:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:82:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:84:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:86:0x02f6  */
    public static Greeting nn(M m, a aVar, Greeting greeting, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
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
        CharacterSpecify characterSpecify;
        CharacterSpecify characterSpecify2;
        GreetingConditionV5 condition;
        GreetingConditionV5 greetingConditionV5;
        GreetingSchedule schedule;
        GreetingSchedule greetingSchedule;
        W<RealmString> filters2;
        RealmString realmString;
        RealmString realmString2;
        W<RealmString> images2;
        int i2;
        RealmString realmString3;
        RealmString realmString4;
        W<Accessibility> accessibilities2;
        int i3;
        Accessibility accessibility;
        Accessibility accessibility2;
        W<Tag> tags2;
        int i4;
        Tag tag;
        Tag tag2;
        W<Announcement> announcements2;
        int i9;
        Announcement announcement;
        Announcement announcement2;
        io.realm.internal.o oVar = map.get(greeting);
        if (oVar != null) {
            return (Greeting) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(Greeting.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(greeting.getId()));
        osObjectBuilder.n1(aVar.f, greeting.getName());
        osObjectBuilder.n1(aVar.g, greeting.getNameKana());
        osObjectBuilder.i1(aVar.h, Long.valueOf(greeting.getWeight()));
        osObjectBuilder.n1(aVar.i, greeting.getParkTypeValue());
        osObjectBuilder.n1(aVar.l, greeting.getSponsor());
        osObjectBuilder.n1(aVar.m, greeting.getOverview());
        osObjectBuilder.n1(aVar.p, greeting.getLocationCode());
        osObjectBuilder.n1(aVar.q, greeting.getLatitude());
        osObjectBuilder.n1(aVar.r, greeting.getLongitude());
        osObjectBuilder.b1(aVar.s, Boolean.valueOf(greeting.getInsideMap()));
        osObjectBuilder.n1(aVar.u, greeting.getThumbnail());
        osObjectBuilder.b1(aVar.v, Boolean.valueOf(greeting.getSouvenirMedal()));
        osObjectBuilder.n1(aVar.w, greeting.getNote());
        osObjectBuilder.n1(aVar.y, greeting.getFacilityCode());
        osObjectBuilder.b1(aVar.z, greeting.getPhotoMapFlg());
        osObjectBuilder.b1(aVar.A, Boolean.valueOf(greeting.getStandbyPass()));
        osObjectBuilder.b1(aVar.B, Boolean.valueOf(greeting.getPremierAccess()));
        osObjectBuilder.b1(aVar.C, Boolean.valueOf(greeting.getEntryRequest()));
        osObjectBuilder.b1(aVar.D, Boolean.valueOf(greeting.getDummyFacility()));
        osObjectBuilder.n1(aVar.F, greeting.getAnalyticsName());
        osObjectBuilder.n1(aVar.I, greeting.getMapId());
        osObjectBuilder.h1(aVar.J, Integer.valueOf(greeting.getIconRes()));
        osObjectBuilder.h1(aVar.K, Integer.valueOf(greeting.getSelectedIconRes()));
        osObjectBuilder.n1(aVar.L, greeting.getTitle());
        jp_tokyodisneyresort_portalapp_domain_data_GreetingRealmProxy jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxyXn = xn(m, osObjectBuilder.o1());
        map.put(greeting, jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxyXn);
        Area area = greeting.getArea();
        if (area != null) {
            Area area2 = (Area) map.get(area);
            if (area2 != null) {
                jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxyXn.P(area2);
            } else {
                m2 = m;
                z2 = z;
                Map map3 = map;
                set2 = set;
                jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxyXn.P(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.a) m.Y().h(Area.class), area, z2, map3, set2));
                map2 = map3;
            }
            announcements = greeting.getAnnouncements();
            if (announcements != null) {
                announcements2 = jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxyXn.getAnnouncements();
                announcements2.clear();
                for (i9 = 0; i9 < announcements.size(); i9++) {
                    announcement = announcements.get(i9);
                    announcement2 = (Announcement) map2.get(announcement);
                    if (announcement2 != null) {
                        announcements2.add(announcement2);
                    } else {
                        announcements2.add(jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.a) m2.Y().h(Announcement.class), announcement, z2, map2, set2));
                    }
                }
            }
            tags = greeting.getTags();
            if (tags != null) {
                tags2 = jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxyXn.getTags();
                tags2.clear();
                for (i4 = 0; i4 < tags.size(); i4++) {
                    tag = tags.get(i4);
                    tag2 = (Tag) map2.get(tag);
                    if (tag2 != null) {
                        tags2.add(tag2);
                    } else {
                        tags2.add(jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.a) m2.Y().h(Tag.class), tag, z2, map2, set2));
                    }
                }
            }
            accessibilities = greeting.getAccessibilities();
            if (accessibilities != null) {
                accessibilities2 = jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxyXn.getAccessibilities();
                accessibilities2.clear();
                for (i3 = 0; i3 < accessibilities.size(); i3++) {
                    accessibility = accessibilities.get(i3);
                    accessibility2 = (Accessibility) map2.get(accessibility);
                    if (accessibility2 != null) {
                        accessibilities2.add(accessibility2);
                    } else {
                        accessibilities2.add(jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.a) m2.Y().h(Accessibility.class), accessibility, z2, map2, set2));
                    }
                }
            }
            images = greeting.getImages();
            if (images != null) {
                images2 = jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxyXn.getImages();
                images2.clear();
                for (i2 = 0; i2 < images.size(); i2++) {
                    realmString3 = images.get(i2);
                    realmString4 = (RealmString) map2.get(realmString3);
                    if (realmString4 != null) {
                        images2.add(realmString4);
                    } else {
                        images2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m2.Y().h(RealmString.class), realmString3, z2, map2, set2));
                    }
                }
            }
            filters = greeting.getFilters();
            if (filters != null) {
                filters2 = jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxyXn.getFilters();
                filters2.clear();
                for (i = 0; i < filters.size(); i++) {
                    realmString = filters.get(i);
                    realmString2 = (RealmString) map2.get(realmString);
                    if (realmString2 != null) {
                        filters2.add(realmString2);
                    } else {
                        filters2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m2.Y().h(RealmString.class), realmString, z2, map2, set2));
                    }
                }
            }
            characterSpecify = greeting.getCharacterSpecify();
            if (characterSpecify == null) {
                jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxyXn.Kg(null);
            } else {
                characterSpecify2 = (CharacterSpecify) map2.get(characterSpecify);
                if (characterSpecify2 != null) {
                    jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxyXn.Kg(characterSpecify2);
                } else {
                    jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxyXn.Kg(jp_tokyodisneyresort_portalapp_domain_data_CharacterSpecifyRealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_CharacterSpecifyRealmProxy.a) m2.Y().h(CharacterSpecify.class), characterSpecify, z2, map2, set2));
                }
            }
            condition = greeting.getCondition();
            if (condition == null) {
                jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxyXn.Z6(null);
            } else {
                greetingConditionV5 = (GreetingConditionV5) map2.get(condition);
                if (greetingConditionV5 != null) {
                    jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxyXn.Z6(greetingConditionV5);
                } else {
                    jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxyXn.Z6(jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy.kn(m2, (jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy.a) m2.Y().h(GreetingConditionV5.class), condition, z2, map2, set2));
                }
            }
            schedule = greeting.getSchedule();
            if (schedule == null) {
                jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxyXn.Pm(null);
                return jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxyXn;
            }
            greetingSchedule = (GreetingSchedule) map2.get(schedule);
            if (greetingSchedule != null) {
                jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxyXn.Pm(greetingSchedule);
                return jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxyXn;
            }
            jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxyXn.Pm(jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy.en(m2, (jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy.a) m2.Y().h(GreetingSchedule.class), schedule, z2, map2, set2));
            return jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxyXn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxyXn.P(null);
        m2 = m;
        z2 = z;
        map2 = map;
        set2 = set;
        announcements = greeting.getAnnouncements();
        if (announcements != null) {
            announcements2 = jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxyXn.getAnnouncements();
            announcements2.clear();
            while (i9 < announcements.size()) {
                announcement = announcements.get(i9);
                announcement2 = (Announcement) map2.get(announcement);
                if (announcement2 != null) {
                    announcements2.add(announcement2);
                } else {
                    announcements2.add(jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.a) m2.Y().h(Announcement.class), announcement, z2, map2, set2));
                }
            }
        }
        tags = greeting.getTags();
        if (tags != null) {
            tags2 = jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxyXn.getTags();
            tags2.clear();
            while (i4 < tags.size()) {
                tag = tags.get(i4);
                tag2 = (Tag) map2.get(tag);
                if (tag2 != null) {
                    tags2.add(tag2);
                } else {
                    tags2.add(jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.a) m2.Y().h(Tag.class), tag, z2, map2, set2));
                }
            }
        }
        accessibilities = greeting.getAccessibilities();
        if (accessibilities != null) {
            accessibilities2 = jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxyXn.getAccessibilities();
            accessibilities2.clear();
            while (i3 < accessibilities.size()) {
                accessibility = accessibilities.get(i3);
                accessibility2 = (Accessibility) map2.get(accessibility);
                if (accessibility2 != null) {
                    accessibilities2.add(accessibility2);
                } else {
                    accessibilities2.add(jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.a) m2.Y().h(Accessibility.class), accessibility, z2, map2, set2));
                }
            }
        }
        images = greeting.getImages();
        if (images != null) {
            images2 = jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxyXn.getImages();
            images2.clear();
            while (i2 < images.size()) {
                realmString3 = images.get(i2);
                realmString4 = (RealmString) map2.get(realmString3);
                if (realmString4 != null) {
                    images2.add(realmString4);
                } else {
                    images2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m2.Y().h(RealmString.class), realmString3, z2, map2, set2));
                }
            }
        }
        filters = greeting.getFilters();
        if (filters != null) {
            filters2 = jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxyXn.getFilters();
            filters2.clear();
            while (i < filters.size()) {
                realmString = filters.get(i);
                realmString2 = (RealmString) map2.get(realmString);
                if (realmString2 != null) {
                    filters2.add(realmString2);
                } else {
                    filters2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m2.Y().h(RealmString.class), realmString, z2, map2, set2));
                }
            }
        }
        characterSpecify = greeting.getCharacterSpecify();
        if (characterSpecify == null) {
            jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxyXn.Kg(null);
        } else {
            characterSpecify2 = (CharacterSpecify) map2.get(characterSpecify);
            if (characterSpecify2 != null) {
                jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxyXn.Kg(characterSpecify2);
            } else {
                jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxyXn.Kg(jp_tokyodisneyresort_portalapp_domain_data_CharacterSpecifyRealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_CharacterSpecifyRealmProxy.a) m2.Y().h(CharacterSpecify.class), characterSpecify, z2, map2, set2));
            }
        }
        condition = greeting.getCondition();
        if (condition == null) {
            jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxyXn.Z6(null);
        } else {
            greetingConditionV5 = (GreetingConditionV5) map2.get(condition);
            if (greetingConditionV5 != null) {
                jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxyXn.Z6(greetingConditionV5);
            } else {
                jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxyXn.Z6(jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy.kn(m2, (jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy.a) m2.Y().h(GreetingConditionV5.class), condition, z2, map2, set2));
            }
        }
        schedule = greeting.getSchedule();
        if (schedule == null) {
            jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxyXn.Pm(null);
            return jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxyXn;
        }
        greetingSchedule = (GreetingSchedule) map2.get(schedule);
        if (greetingSchedule != null) {
            jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxyXn.Pm(greetingSchedule);
            return jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxyXn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxyXn.Pm(jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy.en(m2, (jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy.a) m2.Y().h(GreetingSchedule.class), schedule, z2, map2, set2));
        return jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxyXn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Greeting on(M m, a aVar, Greeting greeting, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((greeting instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(greeting)) {
            io.realm.internal.o oVar = (io.realm.internal.o) greeting;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return greeting;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(greeting);
        if (oVar2 != null) {
            return (Greeting) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_GreetingRealmProxy jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxy = null;
        if (z) {
            Table tableN1 = m.n1(Greeting.class);
            long jG = tableN1.g(aVar.e, greeting.getId());
            if (jG == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jG), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_GreetingRealmProxy();
                    map.put(greeting, jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxy);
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
        return z2 ? yn(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxy, greeting, map, set) : nn(m, aVar, greeting, z, map, set);
    }

    public static a pn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Greeting qn(Greeting greeting, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        Greeting greeting2;
        if (i > i2 || greeting == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(greeting);
        if (aVar == null) {
            greeting2 = new Greeting();
            map.put(greeting, new io.realm.internal.o.a<>(i, greeting2));
        } else {
            if (i >= aVar.a) {
                return (Greeting) aVar.b;
            }
            Greeting greeting3 = (Greeting) aVar.b;
            aVar.a = i;
            greeting2 = greeting3;
        }
        greeting2.d(greeting.getId());
        greeting2.b(greeting.getName());
        greeting2.R(greeting.getNameKana());
        greeting2.h(greeting.getWeight());
        greeting2.l(greeting.getParkTypeValue());
        int i3 = i + 1;
        greeting2.P(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.en(greeting.getArea(), i3, i2, map));
        if (i == i2) {
            greeting2.D0(null);
        } else {
            W<Announcement> announcements = greeting.getAnnouncements();
            W<Announcement> w = new W<>();
            greeting2.D0(w);
            int size = announcements.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.dn(announcements.get(i4), i3, i2, map));
            }
        }
        greeting2.X(greeting.getSponsor());
        greeting2.J0(greeting.getOverview());
        if (i == i2) {
            greeting2.z0(null);
        } else {
            W<Tag> tags = greeting.getTags();
            W<Tag> w2 = new W<>();
            greeting2.z0(w2);
            int size2 = tags.size();
            for (int i9 = 0; i9 < size2; i9++) {
                w2.add(jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.cn(tags.get(i9), i3, i2, map));
            }
        }
        if (i == i2) {
            greeting2.L0(null);
        } else {
            W<Accessibility> accessibilities = greeting.getAccessibilities();
            W<Accessibility> w3 = new W<>();
            greeting2.L0(w3);
            int size3 = accessibilities.size();
            for (int i10 = 0; i10 < size3; i10++) {
                w3.add(jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.dn(accessibilities.get(i10), i3, i2, map));
            }
        }
        greeting2.M0(greeting.getLocationCode());
        greeting2.p(greeting.getLatitude());
        greeting2.o(greeting.getLongitude());
        greeting2.t(greeting.getInsideMap());
        if (i == i2) {
            greeting2.U(null);
        } else {
            W<RealmString> images = greeting.getImages();
            W<RealmString> w8 = new W<>();
            greeting2.U(w8);
            int size4 = images.size();
            for (int i11 = 0; i11 < size4; i11++) {
                w8.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(images.get(i11), i3, i2, map));
            }
        }
        greeting2.S(greeting.getThumbnail());
        greeting2.r0(greeting.getSouvenirMedal());
        greeting2.e0(greeting.getNote());
        if (i == i2) {
            greeting2.m0(null);
        } else {
            W<RealmString> filters = greeting.getFilters();
            W<RealmString> w9 = new W<>();
            greeting2.m0(w9);
            int size5 = filters.size();
            for (int i12 = 0; i12 < size5; i12++) {
                w9.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(filters.get(i12), i3, i2, map));
            }
        }
        greeting2.g(greeting.getFacilityCode());
        greeting2.T0(greeting.getPhotoMapFlg());
        greeting2.S0(greeting.getStandbyPass());
        greeting2.I0(greeting.getPremierAccess());
        greeting2.b0(greeting.getEntryRequest());
        greeting2.y0(greeting.getDummyFacility());
        greeting2.Kg(jp_tokyodisneyresort_portalapp_domain_data_CharacterSpecifyRealmProxy.en(greeting.getCharacterSpecify(), i3, i2, map));
        greeting2.q(greeting.getAnalyticsName());
        greeting2.Z6(jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy.mn(greeting.getCondition(), i3, i2, map));
        greeting2.Pm(jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy.gn(greeting.getSchedule(), i3, i2, map));
        greeting2.z(greeting.getMapId());
        greeting2.y(greeting.getIconRes());
        greeting2.x(greeting.getSelectedIconRes());
        greeting2.i(greeting.getTitle());
        return greeting2;
    }

    private static OsObjectSchemaInfo rn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "Greeting", false, 34, 0);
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
        bVar.a("", "characterSpecify", realmFieldType3, "CharacterSpecify");
        bVar.b("", "analyticsName", realmFieldType2, false, false, true);
        bVar.a("", "condition", realmFieldType3, "GreetingConditionV5");
        bVar.a("", "schedule", realmFieldType3, "GreetingSchedule");
        bVar.b("", "mapId", realmFieldType2, false, false, true);
        bVar.b("", "iconRes", realmFieldType, false, false, true);
        bVar.b("", "selectedIconRes", realmFieldType, false, false, true);
        bVar.b("", "title", realmFieldType2, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo sn() {
        return P;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long tn(M m, Greeting greeting, Map<Z, Long> map) {
        if ((greeting instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(greeting)) {
            io.realm.internal.o oVar = (io.realm.internal.o) greeting;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(Greeting.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Greeting.class);
        long j = aVar.e;
        Long lValueOf = Long.valueOf(greeting.getId());
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, greeting.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(greeting.getId()));
        } else {
            Table.Q(lValueOf);
        }
        map.put(greeting, Long.valueOf(jNativeFindFirstInt));
        String name = greeting.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        }
        String nameKana = greeting.getNameKana();
        if (nameKana != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
        }
        Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, greeting.getWeight(), false);
        String parkTypeValue = greeting.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, parkTypeValue, false);
        }
        Area area = greeting.getArea();
        if (area != null) {
            Long lValueOf2 = map.get(area);
            if (lValueOf2 == null) {
                lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.hn(m, area, map));
            }
            Table.nativeSetLink(nativePtr, aVar.j, jNativeFindFirstInt, lValueOf2.longValue(), false);
        }
        W<Announcement> announcements = greeting.getAnnouncements();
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
        String sponsor = greeting.getSponsor();
        if (sponsor != null) {
            Table.nativeSetString(nativePtr, aVar.l, jNativeFindFirstInt, sponsor, false);
        }
        String overview = greeting.getOverview();
        if (overview != null) {
            Table.nativeSetString(nativePtr, aVar.m, jNativeFindFirstInt, overview, false);
        }
        W<Tag> tags = greeting.getTags();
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
        W<Accessibility> accessibilities = greeting.getAccessibilities();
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
        String locationCode = greeting.getLocationCode();
        if (locationCode != null) {
            Table.nativeSetString(nativePtr, aVar.p, jNativeFindFirstInt, locationCode, false);
        }
        String latitude = greeting.getLatitude();
        if (latitude != null) {
            Table.nativeSetString(nativePtr, aVar.q, jNativeFindFirstInt, latitude, false);
        }
        String longitude = greeting.getLongitude();
        if (longitude != null) {
            Table.nativeSetString(nativePtr, aVar.r, jNativeFindFirstInt, longitude, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.s, jNativeFindFirstInt, greeting.getInsideMap(), false);
        W<RealmString> images = greeting.getImages();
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
        String thumbnail = greeting.getThumbnail();
        if (thumbnail != null) {
            Table.nativeSetString(nativePtr, aVar.u, jNativeFindFirstInt, thumbnail, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.v, jNativeFindFirstInt, greeting.getSouvenirMedal(), false);
        String note = greeting.getNote();
        if (note != null) {
            Table.nativeSetString(nativePtr, aVar.w, jNativeFindFirstInt, note, false);
        }
        W<RealmString> filters = greeting.getFilters();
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
        String facilityCode = greeting.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.y, jNativeFindFirstInt, facilityCode, false);
        }
        Boolean photoMapFlg = greeting.getPhotoMapFlg();
        if (photoMapFlg != null) {
            Table.nativeSetBoolean(nativePtr, aVar.z, jNativeFindFirstInt, photoMapFlg.booleanValue(), false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.A, jNativeFindFirstInt, greeting.getStandbyPass(), false);
        Table.nativeSetBoolean(nativePtr, aVar.B, jNativeFindFirstInt, greeting.getPremierAccess(), false);
        Table.nativeSetBoolean(nativePtr, aVar.C, jNativeFindFirstInt, greeting.getEntryRequest(), false);
        Table.nativeSetBoolean(nativePtr, aVar.D, jNativeFindFirstInt, greeting.getDummyFacility(), false);
        CharacterSpecify characterSpecify = greeting.getCharacterSpecify();
        if (characterSpecify != null) {
            Long lValueOf8 = map.get(characterSpecify);
            if (lValueOf8 == null) {
                lValueOf8 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_CharacterSpecifyRealmProxy.hn(m, characterSpecify, map));
            }
            Table.nativeSetLink(nativePtr, aVar.E, jNativeFindFirstInt, lValueOf8.longValue(), false);
        }
        String analyticsName = greeting.getAnalyticsName();
        if (analyticsName != null) {
            Table.nativeSetString(nativePtr, aVar.F, jNativeFindFirstInt, analyticsName, false);
        }
        GreetingConditionV5 condition = greeting.getCondition();
        if (condition != null) {
            Long lValueOf9 = map.get(condition);
            if (lValueOf9 == null) {
                lValueOf9 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy.pn(m, condition, map));
            }
            Table.nativeSetLink(nativePtr, aVar.G, jNativeFindFirstInt, lValueOf9.longValue(), false);
        }
        GreetingSchedule schedule = greeting.getSchedule();
        if (schedule != null) {
            Long lValueOf10 = map.get(schedule);
            if (lValueOf10 == null) {
                lValueOf10 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy.jn(m, schedule, map));
            }
            Table.nativeSetLink(nativePtr, aVar.H, jNativeFindFirstInt, lValueOf10.longValue(), false);
        }
        String mapId = greeting.getMapId();
        if (mapId != null) {
            Table.nativeSetString(nativePtr, aVar.I, jNativeFindFirstInt, mapId, false);
        }
        Table.nativeSetLong(nativePtr, aVar.J, jNativeFindFirstInt, greeting.getIconRes(), false);
        Table.nativeSetLong(nativePtr, aVar.K, jNativeFindFirstInt, greeting.getSelectedIconRes(), false);
        String title = greeting.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.L, jNativeFindFirstInt, title, false);
        }
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void un(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(Greeting.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Greeting.class);
        long j = aVar.e;
        while (it.hasNext()) {
            Greeting greeting = (Greeting) it.next();
            if (!map.containsKey(greeting)) {
                if ((greeting instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(greeting)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) greeting;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(greeting, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                Long lValueOf = Long.valueOf(greeting.getId());
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, greeting.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(greeting.getId()));
                } else {
                    Table.Q(lValueOf);
                }
                map.put(greeting, Long.valueOf(jNativeFindFirstInt));
                String name = greeting.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                }
                String nameKana = greeting.getNameKana();
                if (nameKana != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
                }
                Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, greeting.getWeight(), false);
                String parkTypeValue = greeting.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, parkTypeValue, false);
                }
                Area area = greeting.getArea();
                if (area != null) {
                    Long lValueOf2 = map.get(area);
                    if (lValueOf2 == null) {
                        lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.hn(m, area, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.j, jNativeFindFirstInt, lValueOf2.longValue(), false);
                }
                W<Announcement> announcements = greeting.getAnnouncements();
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
                String sponsor = greeting.getSponsor();
                if (sponsor != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jNativeFindFirstInt, sponsor, false);
                }
                String overview = greeting.getOverview();
                if (overview != null) {
                    Table.nativeSetString(nativePtr, aVar.m, jNativeFindFirstInt, overview, false);
                }
                W<Tag> tags = greeting.getTags();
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
                W<Accessibility> accessibilities = greeting.getAccessibilities();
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
                String locationCode = greeting.getLocationCode();
                if (locationCode != null) {
                    Table.nativeSetString(nativePtr, aVar.p, jNativeFindFirstInt, locationCode, false);
                }
                String latitude = greeting.getLatitude();
                if (latitude != null) {
                    Table.nativeSetString(nativePtr, aVar.q, jNativeFindFirstInt, latitude, false);
                }
                String longitude = greeting.getLongitude();
                if (longitude != null) {
                    Table.nativeSetString(nativePtr, aVar.r, jNativeFindFirstInt, longitude, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.s, jNativeFindFirstInt, greeting.getInsideMap(), false);
                W<RealmString> images = greeting.getImages();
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
                String thumbnail = greeting.getThumbnail();
                if (thumbnail != null) {
                    Table.nativeSetString(nativePtr, aVar.u, jNativeFindFirstInt, thumbnail, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.v, jNativeFindFirstInt, greeting.getSouvenirMedal(), false);
                String note = greeting.getNote();
                if (note != null) {
                    Table.nativeSetString(nativePtr, aVar.w, jNativeFindFirstInt, note, false);
                }
                W<RealmString> filters = greeting.getFilters();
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
                String facilityCode = greeting.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.y, jNativeFindFirstInt, facilityCode, false);
                }
                Boolean photoMapFlg = greeting.getPhotoMapFlg();
                if (photoMapFlg != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.z, jNativeFindFirstInt, photoMapFlg.booleanValue(), false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.A, jNativeFindFirstInt, greeting.getStandbyPass(), false);
                Table.nativeSetBoolean(nativePtr, aVar.B, jNativeFindFirstInt, greeting.getPremierAccess(), false);
                Table.nativeSetBoolean(nativePtr, aVar.C, jNativeFindFirstInt, greeting.getEntryRequest(), false);
                Table.nativeSetBoolean(nativePtr, aVar.D, jNativeFindFirstInt, greeting.getDummyFacility(), false);
                CharacterSpecify characterSpecify = greeting.getCharacterSpecify();
                if (characterSpecify != null) {
                    Long lValueOf8 = map.get(characterSpecify);
                    if (lValueOf8 == null) {
                        lValueOf8 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_CharacterSpecifyRealmProxy.hn(m, characterSpecify, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.E, jNativeFindFirstInt, lValueOf8.longValue(), false);
                }
                String analyticsName = greeting.getAnalyticsName();
                if (analyticsName != null) {
                    Table.nativeSetString(nativePtr, aVar.F, jNativeFindFirstInt, analyticsName, false);
                }
                GreetingConditionV5 condition = greeting.getCondition();
                if (condition != null) {
                    Long lValueOf9 = map.get(condition);
                    if (lValueOf9 == null) {
                        lValueOf9 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy.pn(m, condition, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.G, jNativeFindFirstInt, lValueOf9.longValue(), false);
                }
                GreetingSchedule schedule = greeting.getSchedule();
                if (schedule != null) {
                    Long lValueOf10 = map.get(schedule);
                    if (lValueOf10 == null) {
                        lValueOf10 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy.jn(m, schedule, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.H, jNativeFindFirstInt, lValueOf10.longValue(), false);
                }
                String mapId = greeting.getMapId();
                if (mapId != null) {
                    Table.nativeSetString(nativePtr, aVar.I, jNativeFindFirstInt, mapId, false);
                }
                Table.nativeSetLong(nativePtr, aVar.J, jNativeFindFirstInt, greeting.getIconRes(), false);
                Table.nativeSetLong(nativePtr, aVar.K, jNativeFindFirstInt, greeting.getSelectedIconRes(), false);
                String title = greeting.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.L, jNativeFindFirstInt, title, false);
                }
                j = j2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long vn(M m, Greeting greeting, Map<Z, Long> map) {
        long j;
        long j2;
        long j3;
        long j4;
        long j9;
        long j10;
        if ((greeting instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(greeting)) {
            io.realm.internal.o oVar = (io.realm.internal.o) greeting;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(Greeting.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Greeting.class);
        long j11 = aVar.e;
        greeting.getId();
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j11, greeting.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j11, Long.valueOf(greeting.getId()));
        }
        map.put(greeting, Long.valueOf(jNativeFindFirstInt));
        String name = greeting.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
        }
        String nameKana = greeting.getNameKana();
        if (nameKana != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
        }
        Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, greeting.getWeight(), false);
        String parkTypeValue = greeting.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, parkTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
        }
        Area area = greeting.getArea();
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
        W<Announcement> announcements = greeting.getAnnouncements();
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
        String sponsor = greeting.getSponsor();
        if (sponsor != null) {
            j2 = j;
            Table.nativeSetString(j2, aVar.l, jNativeFindFirstInt, sponsor, false);
        } else {
            j2 = j;
            Table.nativeSetNull(j2, aVar.l, jNativeFindFirstInt, false);
        }
        String overview = greeting.getOverview();
        if (overview != null) {
            Table.nativeSetString(j2, aVar.m, jNativeFindFirstInt, overview, false);
        } else {
            Table.nativeSetNull(j2, aVar.m, jNativeFindFirstInt, false);
        }
        OsList osList2 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.n);
        W<Tag> tags = greeting.getTags();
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
        W<Accessibility> accessibilities = greeting.getAccessibilities();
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
        String locationCode = greeting.getLocationCode();
        if (locationCode != null) {
            j4 = j3;
            Table.nativeSetString(j4, aVar.p, jNativeFindFirstInt, locationCode, false);
        } else {
            j4 = j3;
            Table.nativeSetNull(j4, aVar.p, jNativeFindFirstInt, false);
        }
        String latitude = greeting.getLatitude();
        if (latitude != null) {
            Table.nativeSetString(j4, aVar.q, jNativeFindFirstInt, latitude, false);
        } else {
            Table.nativeSetNull(j4, aVar.q, jNativeFindFirstInt, false);
        }
        String longitude = greeting.getLongitude();
        if (longitude != null) {
            Table.nativeSetString(j4, aVar.r, jNativeFindFirstInt, longitude, false);
        } else {
            Table.nativeSetNull(j4, aVar.r, jNativeFindFirstInt, false);
        }
        Table.nativeSetBoolean(j4, aVar.s, jNativeFindFirstInt, greeting.getInsideMap(), false);
        OsList osList4 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.t);
        W<RealmString> images = greeting.getImages();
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
        String thumbnail = greeting.getThumbnail();
        if (thumbnail != null) {
            j10 = j9;
            Table.nativeSetString(j10, aVar.u, jNativeFindFirstInt, thumbnail, false);
        } else {
            j10 = j9;
            Table.nativeSetNull(j10, aVar.u, jNativeFindFirstInt, false);
        }
        Table.nativeSetBoolean(j10, aVar.v, jNativeFindFirstInt, greeting.getSouvenirMedal(), false);
        String note = greeting.getNote();
        if (note != null) {
            Table.nativeSetString(j10, aVar.w, jNativeFindFirstInt, note, false);
        } else {
            Table.nativeSetNull(j10, aVar.w, jNativeFindFirstInt, false);
        }
        OsList osList5 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.x);
        W<RealmString> filters = greeting.getFilters();
        if (filters == null || filters.size() != osList5.Y()) {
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
            for (int i9 = 0; i9 < size5; i9++) {
                RealmString realmString4 = filters.get(i9);
                Long lValueOf11 = map.get(realmString4);
                if (lValueOf11 == null) {
                    lValueOf11 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString4, map));
                }
                osList5.V(i9, lValueOf11.longValue());
            }
        }
        String facilityCode = greeting.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(j10, aVar.y, jNativeFindFirstInt, facilityCode, false);
        } else {
            Table.nativeSetNull(j10, aVar.y, jNativeFindFirstInt, false);
        }
        Boolean photoMapFlg = greeting.getPhotoMapFlg();
        if (photoMapFlg != null) {
            Table.nativeSetBoolean(j10, aVar.z, jNativeFindFirstInt, photoMapFlg.booleanValue(), false);
        } else {
            Table.nativeSetNull(j10, aVar.z, jNativeFindFirstInt, false);
        }
        Table.nativeSetBoolean(j10, aVar.A, jNativeFindFirstInt, greeting.getStandbyPass(), false);
        Table.nativeSetBoolean(j10, aVar.B, jNativeFindFirstInt, greeting.getPremierAccess(), false);
        Table.nativeSetBoolean(j10, aVar.C, jNativeFindFirstInt, greeting.getEntryRequest(), false);
        Table.nativeSetBoolean(j10, aVar.D, jNativeFindFirstInt, greeting.getDummyFacility(), false);
        CharacterSpecify characterSpecify = greeting.getCharacterSpecify();
        if (characterSpecify != null) {
            Long lValueOf12 = map.get(characterSpecify);
            if (lValueOf12 == null) {
                lValueOf12 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_CharacterSpecifyRealmProxy.jn(m, characterSpecify, map));
            }
            Table.nativeSetLink(j10, aVar.E, jNativeFindFirstInt, lValueOf12.longValue(), false);
        } else {
            Table.nativeNullifyLink(j10, aVar.E, jNativeFindFirstInt);
        }
        String analyticsName = greeting.getAnalyticsName();
        if (analyticsName != null) {
            Table.nativeSetString(j10, aVar.F, jNativeFindFirstInt, analyticsName, false);
        } else {
            Table.nativeSetNull(j10, aVar.F, jNativeFindFirstInt, false);
        }
        GreetingConditionV5 condition = greeting.getCondition();
        if (condition != null) {
            Long lValueOf13 = map.get(condition);
            if (lValueOf13 == null) {
                lValueOf13 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy.rn(m, condition, map));
            }
            Table.nativeSetLink(j10, aVar.G, jNativeFindFirstInt, lValueOf13.longValue(), false);
        } else {
            Table.nativeNullifyLink(j10, aVar.G, jNativeFindFirstInt);
        }
        GreetingSchedule schedule = greeting.getSchedule();
        if (schedule != null) {
            Long lValueOf14 = map.get(schedule);
            if (lValueOf14 == null) {
                lValueOf14 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy.ln(m, schedule, map));
            }
            Table.nativeSetLink(j10, aVar.H, jNativeFindFirstInt, lValueOf14.longValue(), false);
        } else {
            Table.nativeNullifyLink(j10, aVar.H, jNativeFindFirstInt);
        }
        String mapId = greeting.getMapId();
        if (mapId != null) {
            Table.nativeSetString(j10, aVar.I, jNativeFindFirstInt, mapId, false);
        } else {
            Table.nativeSetNull(j10, aVar.I, jNativeFindFirstInt, false);
        }
        Table.nativeSetLong(j10, aVar.J, jNativeFindFirstInt, greeting.getIconRes(), false);
        Table.nativeSetLong(j10, aVar.K, jNativeFindFirstInt, greeting.getSelectedIconRes(), false);
        String title = greeting.getTitle();
        if (title != null) {
            Table.nativeSetString(j10, aVar.L, jNativeFindFirstInt, title, false);
            return jNativeFindFirstInt;
        }
        Table.nativeSetNull(j10, aVar.L, jNativeFindFirstInt, false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void wn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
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
        Table table;
        long j17;
        long j18;
        long j19;
        Table tableN1 = m.n1(Greeting.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Greeting.class);
        long j20 = aVar.e;
        while (it.hasNext()) {
            Greeting greeting = (Greeting) it.next();
            if (!map.containsKey(greeting)) {
                if ((greeting instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(greeting)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) greeting;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(greeting, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                greeting.getId();
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j20, greeting.getId());
                long j21 = j20;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j21, Long.valueOf(greeting.getId()));
                }
                map.put(greeting, Long.valueOf(jNativeFindFirstInt));
                String name = greeting.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
                }
                String nameKana = greeting.getNameKana();
                if (nameKana != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
                }
                Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, greeting.getWeight(), false);
                String parkTypeValue = greeting.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, parkTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
                }
                Area area = greeting.getArea();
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
                W<Announcement> announcements = greeting.getAnnouncements();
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
                String sponsor = greeting.getSponsor();
                if (sponsor != null) {
                    j3 = j;
                    j4 = j2;
                    Table.nativeSetString(j3, aVar.l, j4, sponsor, false);
                } else {
                    j3 = j;
                    j4 = j2;
                    Table.nativeSetNull(j3, aVar.l, j4, false);
                }
                String overview = greeting.getOverview();
                if (overview != null) {
                    Table.nativeSetString(j3, aVar.m, j4, overview, false);
                } else {
                    Table.nativeSetNull(j3, aVar.m, j4, false);
                }
                OsList osList2 = new OsList(tableN1.v(j4), aVar.n);
                W<Tag> tags = greeting.getTags();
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
                W<Accessibility> accessibilities = greeting.getAccessibilities();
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
                String locationCode = greeting.getLocationCode();
                if (locationCode != null) {
                    j11 = j9;
                    j12 = j10;
                    Table.nativeSetString(j11, aVar.p, j12, locationCode, false);
                } else {
                    j11 = j9;
                    j12 = j10;
                    Table.nativeSetNull(j11, aVar.p, j12, false);
                }
                String latitude = greeting.getLatitude();
                if (latitude != null) {
                    Table.nativeSetString(j11, aVar.q, j12, latitude, false);
                } else {
                    Table.nativeSetNull(j11, aVar.q, j12, false);
                }
                String longitude = greeting.getLongitude();
                if (longitude != null) {
                    Table.nativeSetString(j11, aVar.r, j12, longitude, false);
                } else {
                    Table.nativeSetNull(j11, aVar.r, j12, false);
                }
                Table.nativeSetBoolean(j11, aVar.s, j12, greeting.getInsideMap(), false);
                OsList osList4 = new OsList(tableN1.v(j12), aVar.t);
                W<RealmString> images = greeting.getImages();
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
                String thumbnail = greeting.getThumbnail();
                if (thumbnail != null) {
                    j15 = j13;
                    j16 = j14;
                    Table.nativeSetString(j15, aVar.u, j16, thumbnail, false);
                } else {
                    j15 = j13;
                    j16 = j14;
                    Table.nativeSetNull(j15, aVar.u, j16, false);
                }
                Table.nativeSetBoolean(j15, aVar.v, j16, greeting.getSouvenirMedal(), false);
                String note = greeting.getNote();
                if (note != null) {
                    Table.nativeSetString(j15, aVar.w, j16, note, false);
                } else {
                    Table.nativeSetNull(j15, aVar.w, j16, false);
                }
                OsList osList5 = new OsList(tableN1.v(j16), aVar.x);
                W<RealmString> filters = greeting.getFilters();
                if (filters == null || filters.size() != osList5.Y()) {
                    table = tableN1;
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
                        tableN1 = tableN1;
                        j15 = j15;
                        j16 = j16;
                    }
                    table = tableN1;
                    j17 = j15;
                    j18 = j16;
                }
                String facilityCode = greeting.getFacilityCode();
                if (facilityCode != null) {
                    nativePtr = j17;
                    j19 = j18;
                    Table.nativeSetString(nativePtr, aVar.y, j19, facilityCode, false);
                } else {
                    nativePtr = j17;
                    j19 = j18;
                    Table.nativeSetNull(nativePtr, aVar.y, j19, false);
                }
                Boolean photoMapFlg = greeting.getPhotoMapFlg();
                if (photoMapFlg != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.z, j19, photoMapFlg.booleanValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.z, j19, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.A, j19, greeting.getStandbyPass(), false);
                Table.nativeSetBoolean(nativePtr, aVar.B, j19, greeting.getPremierAccess(), false);
                Table.nativeSetBoolean(nativePtr, aVar.C, j19, greeting.getEntryRequest(), false);
                Table.nativeSetBoolean(nativePtr, aVar.D, j19, greeting.getDummyFacility(), false);
                CharacterSpecify characterSpecify = greeting.getCharacterSpecify();
                if (characterSpecify != null) {
                    Long lValueOf12 = map.get(characterSpecify);
                    if (lValueOf12 == null) {
                        lValueOf12 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_CharacterSpecifyRealmProxy.jn(m, characterSpecify, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.E, j19, lValueOf12.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.E, j19);
                }
                String analyticsName = greeting.getAnalyticsName();
                if (analyticsName != null) {
                    Table.nativeSetString(nativePtr, aVar.F, j19, analyticsName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.F, j19, false);
                }
                GreetingConditionV5 condition = greeting.getCondition();
                if (condition != null) {
                    Long lValueOf13 = map.get(condition);
                    if (lValueOf13 == null) {
                        lValueOf13 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy.rn(m, condition, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.G, j19, lValueOf13.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.G, j19);
                }
                GreetingSchedule schedule = greeting.getSchedule();
                if (schedule != null) {
                    Long lValueOf14 = map.get(schedule);
                    if (lValueOf14 == null) {
                        lValueOf14 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy.ln(m, schedule, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.H, j19, lValueOf14.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.H, j19);
                }
                String mapId = greeting.getMapId();
                if (mapId != null) {
                    Table.nativeSetString(nativePtr, aVar.I, j19, mapId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.I, j19, false);
                }
                Table.nativeSetLong(nativePtr, aVar.J, j19, greeting.getIconRes(), false);
                Table.nativeSetLong(nativePtr, aVar.K, j19, greeting.getSelectedIconRes(), false);
                String title = greeting.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.L, j19, title, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.L, j19, false);
                }
                j20 = j21;
                tableN1 = table;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_GreetingRealmProxy xn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(Greeting.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_GreetingRealmProxy jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_GreetingRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_greetingrealmproxy;
    }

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
    /* JADX WARN: Code duplicated, block: B:63:0x0216  */
    /* JADX WARN: Code duplicated, block: B:65:0x0225  */
    /* JADX WARN: Code duplicated, block: B:66:0x0229  */
    /* JADX WARN: Code duplicated, block: B:69:0x0245  */
    /* JADX WARN: Code duplicated, block: B:72:0x029b  */
    /* JADX WARN: Code duplicated, block: B:73:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:75:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:76:0x02af  */
    /* JADX WARN: Code duplicated, block: B:79:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:80:0x02db  */
    /* JADX WARN: Code duplicated, block: B:82:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:83:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:86:0x0306  */
    /* JADX WARN: Code duplicated, block: B:87:0x030c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0314  */
    /* JADX WARN: Code duplicated, block: B:90:0x031a  */
    static Greeting yn(M m, a aVar, Greeting greeting, Greeting greeting2, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        W<Announcement> announcements;
        int i;
        W<Tag> tags;
        W<Accessibility> accessibilities;
        W<RealmString> images;
        W<RealmString> filters;
        CharacterSpecify characterSpecify;
        CharacterSpecify characterSpecify2;
        GreetingConditionV5 condition;
        GreetingConditionV5 greetingConditionV5;
        GreetingSchedule schedule;
        GreetingSchedule greetingSchedule;
        W w;
        RealmString realmString;
        RealmString realmString2;
        W w2;
        int i2;
        RealmString realmString3;
        RealmString realmString4;
        W w3;
        int i3;
        Accessibility accessibility;
        Accessibility accessibility2;
        W w8;
        int i4;
        Tag tag;
        Tag tag2;
        W w9;
        int i9;
        Announcement announcement;
        Announcement announcement2;
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(Greeting.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(greeting2.getId()));
        osObjectBuilder.n1(aVar.f, greeting2.getName());
        osObjectBuilder.n1(aVar.g, greeting2.getNameKana());
        osObjectBuilder.i1(aVar.h, Long.valueOf(greeting2.getWeight()));
        osObjectBuilder.n1(aVar.i, greeting2.getParkTypeValue());
        Area area = greeting2.getArea();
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
            announcements = greeting2.getAnnouncements();
            if (announcements != null) {
                w9 = new W();
                for (i9 = 0; i9 < announcements.size(); i9++) {
                    announcement = announcements.get(i9);
                    announcement2 = (Announcement) map2.get(announcement);
                    if (announcement2 != null) {
                        w9.add(announcement2);
                    } else {
                        w9.add(jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.a) m2.Y().h(Announcement.class), announcement, true, map2, set2));
                    }
                }
                osObjectBuilder.m1(aVar.k, w9);
            } else {
                osObjectBuilder.m1(aVar.k, new W());
            }
            osObjectBuilder.n1(aVar.l, greeting2.getSponsor());
            osObjectBuilder.n1(aVar.m, greeting2.getOverview());
            tags = greeting2.getTags();
            if (tags != null) {
                w8 = new W();
                for (i4 = 0; i4 < tags.size(); i4++) {
                    tag = tags.get(i4);
                    tag2 = (Tag) map2.get(tag);
                    if (tag2 != null) {
                        w8.add(tag2);
                    } else {
                        w8.add(jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.a) m2.Y().h(Tag.class), tag, true, map2, set2));
                    }
                }
                osObjectBuilder.m1(aVar.n, w8);
            } else {
                osObjectBuilder.m1(aVar.n, new W());
            }
            accessibilities = greeting2.getAccessibilities();
            if (accessibilities != null) {
                w3 = new W();
                for (i3 = 0; i3 < accessibilities.size(); i3++) {
                    accessibility = accessibilities.get(i3);
                    accessibility2 = (Accessibility) map2.get(accessibility);
                    if (accessibility2 != null) {
                        w3.add(accessibility2);
                    } else {
                        w3.add(jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.a) m2.Y().h(Accessibility.class), accessibility, true, map2, set2));
                    }
                }
                osObjectBuilder.m1(aVar.o, w3);
            } else {
                osObjectBuilder.m1(aVar.o, new W());
            }
            osObjectBuilder.n1(aVar.p, greeting2.getLocationCode());
            osObjectBuilder.n1(aVar.q, greeting2.getLatitude());
            osObjectBuilder.n1(aVar.r, greeting2.getLongitude());
            osObjectBuilder.b1(aVar.s, Boolean.valueOf(greeting2.getInsideMap()));
            images = greeting2.getImages();
            if (images != null) {
                w2 = new W();
                for (i2 = 0; i2 < images.size(); i2++) {
                    realmString3 = images.get(i2);
                    realmString4 = (RealmString) map2.get(realmString3);
                    if (realmString4 != null) {
                        w2.add(realmString4);
                    } else {
                        w2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m2.Y().h(RealmString.class), realmString3, true, map2, set2));
                    }
                }
                osObjectBuilder.m1(aVar.t, w2);
            } else {
                osObjectBuilder.m1(aVar.t, new W());
            }
            osObjectBuilder.n1(aVar.u, greeting2.getThumbnail());
            osObjectBuilder.b1(aVar.v, Boolean.valueOf(greeting2.getSouvenirMedal()));
            osObjectBuilder.n1(aVar.w, greeting2.getNote());
            filters = greeting2.getFilters();
            if (filters != null) {
                w = new W();
                for (i = 0; i < filters.size(); i++) {
                    realmString = filters.get(i);
                    realmString2 = (RealmString) map2.get(realmString);
                    if (realmString2 != null) {
                        w.add(realmString2);
                    } else {
                        w.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m2.Y().h(RealmString.class), realmString, true, map2, set2));
                    }
                }
                osObjectBuilder.m1(aVar.x, w);
            } else {
                osObjectBuilder.m1(aVar.x, new W());
            }
            osObjectBuilder.n1(aVar.y, greeting2.getFacilityCode());
            osObjectBuilder.b1(aVar.z, greeting2.getPhotoMapFlg());
            osObjectBuilder.b1(aVar.A, Boolean.valueOf(greeting2.getStandbyPass()));
            osObjectBuilder.b1(aVar.B, Boolean.valueOf(greeting2.getPremierAccess()));
            osObjectBuilder.b1(aVar.C, Boolean.valueOf(greeting2.getEntryRequest()));
            osObjectBuilder.b1(aVar.D, Boolean.valueOf(greeting2.getDummyFacility()));
            characterSpecify = greeting2.getCharacterSpecify();
            if (characterSpecify == null) {
                osObjectBuilder.k1(aVar.E);
            } else {
                characterSpecify2 = (CharacterSpecify) map2.get(characterSpecify);
                if (characterSpecify2 != null) {
                    osObjectBuilder.l1(aVar.E, characterSpecify2);
                } else {
                    osObjectBuilder.l1(aVar.E, jp_tokyodisneyresort_portalapp_domain_data_CharacterSpecifyRealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_CharacterSpecifyRealmProxy.a) m2.Y().h(CharacterSpecify.class), characterSpecify, true, map2, set2));
                }
            }
            osObjectBuilder.n1(aVar.F, greeting2.getAnalyticsName());
            condition = greeting2.getCondition();
            if (condition == null) {
                osObjectBuilder.k1(aVar.G);
            } else {
                greetingConditionV5 = (GreetingConditionV5) map2.get(condition);
                if (greetingConditionV5 != null) {
                    osObjectBuilder.l1(aVar.G, greetingConditionV5);
                } else {
                    osObjectBuilder.l1(aVar.G, jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy.kn(m2, (jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy.a) m2.Y().h(GreetingConditionV5.class), condition, true, map2, set2));
                }
            }
            schedule = greeting2.getSchedule();
            if (schedule == null) {
                osObjectBuilder.k1(aVar.H);
            } else {
                greetingSchedule = (GreetingSchedule) map2.get(schedule);
                if (greetingSchedule != null) {
                    osObjectBuilder.l1(aVar.H, greetingSchedule);
                } else {
                    osObjectBuilder.l1(aVar.H, jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy.en(m2, (jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy.a) m2.Y().h(GreetingSchedule.class), schedule, true, map2, set2));
                }
            }
            osObjectBuilder.n1(aVar.I, greeting2.getMapId());
            osObjectBuilder.h1(aVar.J, Integer.valueOf(greeting2.getIconRes()));
            osObjectBuilder.h1(aVar.K, Integer.valueOf(greeting2.getSelectedIconRes()));
            osObjectBuilder.n1(aVar.L, greeting2.getTitle());
            osObjectBuilder.p1();
            return greeting;
        }
        osObjectBuilder.k1(aVar.j);
        m2 = m;
        map2 = map;
        set2 = set;
        announcements = greeting2.getAnnouncements();
        if (announcements != null) {
            w9 = new W();
            while (i9 < announcements.size()) {
                announcement = announcements.get(i9);
                announcement2 = (Announcement) map2.get(announcement);
                if (announcement2 != null) {
                    w9.add(announcement2);
                } else {
                    w9.add(jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.a) m2.Y().h(Announcement.class), announcement, true, map2, set2));
                }
            }
            osObjectBuilder.m1(aVar.k, w9);
        } else {
            osObjectBuilder.m1(aVar.k, new W());
        }
        osObjectBuilder.n1(aVar.l, greeting2.getSponsor());
        osObjectBuilder.n1(aVar.m, greeting2.getOverview());
        tags = greeting2.getTags();
        if (tags != null) {
            w8 = new W();
            while (i4 < tags.size()) {
                tag = tags.get(i4);
                tag2 = (Tag) map2.get(tag);
                if (tag2 != null) {
                    w8.add(tag2);
                } else {
                    w8.add(jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.a) m2.Y().h(Tag.class), tag, true, map2, set2));
                }
            }
            osObjectBuilder.m1(aVar.n, w8);
        } else {
            osObjectBuilder.m1(aVar.n, new W());
        }
        accessibilities = greeting2.getAccessibilities();
        if (accessibilities != null) {
            w3 = new W();
            while (i3 < accessibilities.size()) {
                accessibility = accessibilities.get(i3);
                accessibility2 = (Accessibility) map2.get(accessibility);
                if (accessibility2 != null) {
                    w3.add(accessibility2);
                } else {
                    w3.add(jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.a) m2.Y().h(Accessibility.class), accessibility, true, map2, set2));
                }
            }
            osObjectBuilder.m1(aVar.o, w3);
        } else {
            osObjectBuilder.m1(aVar.o, new W());
        }
        osObjectBuilder.n1(aVar.p, greeting2.getLocationCode());
        osObjectBuilder.n1(aVar.q, greeting2.getLatitude());
        osObjectBuilder.n1(aVar.r, greeting2.getLongitude());
        osObjectBuilder.b1(aVar.s, Boolean.valueOf(greeting2.getInsideMap()));
        images = greeting2.getImages();
        if (images != null) {
            w2 = new W();
            while (i2 < images.size()) {
                realmString3 = images.get(i2);
                realmString4 = (RealmString) map2.get(realmString3);
                if (realmString4 != null) {
                    w2.add(realmString4);
                } else {
                    w2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m2.Y().h(RealmString.class), realmString3, true, map2, set2));
                }
            }
            osObjectBuilder.m1(aVar.t, w2);
        } else {
            osObjectBuilder.m1(aVar.t, new W());
        }
        osObjectBuilder.n1(aVar.u, greeting2.getThumbnail());
        osObjectBuilder.b1(aVar.v, Boolean.valueOf(greeting2.getSouvenirMedal()));
        osObjectBuilder.n1(aVar.w, greeting2.getNote());
        filters = greeting2.getFilters();
        if (filters != null) {
            w = new W();
            while (i < filters.size()) {
                realmString = filters.get(i);
                realmString2 = (RealmString) map2.get(realmString);
                if (realmString2 != null) {
                    w.add(realmString2);
                } else {
                    w.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m2.Y().h(RealmString.class), realmString, true, map2, set2));
                }
            }
            osObjectBuilder.m1(aVar.x, w);
        } else {
            osObjectBuilder.m1(aVar.x, new W());
        }
        osObjectBuilder.n1(aVar.y, greeting2.getFacilityCode());
        osObjectBuilder.b1(aVar.z, greeting2.getPhotoMapFlg());
        osObjectBuilder.b1(aVar.A, Boolean.valueOf(greeting2.getStandbyPass()));
        osObjectBuilder.b1(aVar.B, Boolean.valueOf(greeting2.getPremierAccess()));
        osObjectBuilder.b1(aVar.C, Boolean.valueOf(greeting2.getEntryRequest()));
        osObjectBuilder.b1(aVar.D, Boolean.valueOf(greeting2.getDummyFacility()));
        characterSpecify = greeting2.getCharacterSpecify();
        if (characterSpecify == null) {
            osObjectBuilder.k1(aVar.E);
        } else {
            characterSpecify2 = (CharacterSpecify) map2.get(characterSpecify);
            if (characterSpecify2 != null) {
                osObjectBuilder.l1(aVar.E, characterSpecify2);
            } else {
                osObjectBuilder.l1(aVar.E, jp_tokyodisneyresort_portalapp_domain_data_CharacterSpecifyRealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_CharacterSpecifyRealmProxy.a) m2.Y().h(CharacterSpecify.class), characterSpecify, true, map2, set2));
            }
        }
        osObjectBuilder.n1(aVar.F, greeting2.getAnalyticsName());
        condition = greeting2.getCondition();
        if (condition == null) {
            osObjectBuilder.k1(aVar.G);
        } else {
            greetingConditionV5 = (GreetingConditionV5) map2.get(condition);
            if (greetingConditionV5 != null) {
                osObjectBuilder.l1(aVar.G, greetingConditionV5);
            } else {
                osObjectBuilder.l1(aVar.G, jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy.kn(m2, (jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxy.a) m2.Y().h(GreetingConditionV5.class), condition, true, map2, set2));
            }
        }
        schedule = greeting2.getSchedule();
        if (schedule == null) {
            osObjectBuilder.k1(aVar.H);
        } else {
            greetingSchedule = (GreetingSchedule) map2.get(schedule);
            if (greetingSchedule != null) {
                osObjectBuilder.l1(aVar.H, greetingSchedule);
            } else {
                osObjectBuilder.l1(aVar.H, jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy.en(m2, (jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy.a) m2.Y().h(GreetingSchedule.class), schedule, true, map2, set2));
            }
        }
        osObjectBuilder.n1(aVar.I, greeting2.getMapId());
        osObjectBuilder.h1(aVar.J, Integer.valueOf(greeting2.getIconRes()));
        osObjectBuilder.h1(aVar.K, Integer.valueOf(greeting2.getSelectedIconRes()));
        osObjectBuilder.n1(aVar.L, greeting2.getTitle());
        osObjectBuilder.p1();
        return greeting;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    /* JADX INFO: renamed from: B6 */
    public GreetingSchedule getSchedule() {
        this.J.e().i();
        if (this.J.f().N(this.I.H)) {
            return null;
        }
        return (GreetingSchedule) this.J.e().Q(GreetingSchedule.class, this.J.f().q(this.I.H), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    /* JADX INFO: renamed from: C */
    public String getMapId() {
        this.J.e().i();
        return this.J.f().O(this.I.I);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    /* JADX INFO: renamed from: C0 */
    public W<Tag> getTags() {
        this.J.e().i();
        W<Tag> w = this.L;
        if (w != null) {
            return w;
        }
        W<Tag> w2 = new W<>(Tag.class, this.J.f().G(this.I.n), this.J.e());
        this.L = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    /* JADX INFO: renamed from: D */
    public int getSelectedIconRes() {
        this.J.e().i();
        return (int) this.J.f().E(this.I.K);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    public void D0(W<Announcement> w) {
        int i = 0;
        if (this.J.g()) {
            if (!this.J.c() || this.J.d().contains("announcements")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.J.e();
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
        this.J.e().i();
        OsList osListG = this.J.f().G(this.I.k);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (Announcement) w.get(i);
                this.J.b(z);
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
            this.J.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    /* JADX INFO: renamed from: G1 */
    public GreetingConditionV5 getCondition() {
        this.J.e().i();
        if (this.J.f().N(this.I.G)) {
            return null;
        }
        return (GreetingConditionV5) this.J.e().Q(GreetingConditionV5.class, this.J.f().q(this.I.G), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    /* JADX INFO: renamed from: H0 */
    public String getOverview() {
        this.J.e().i();
        return this.J.f().O(this.I.m);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    public void I0(boolean z) {
        if (!this.J.g()) {
            this.J.e().i();
            this.J.f().x(this.I.B, z);
        } else if (this.J.c()) {
            io.realm.internal.q qVarF = this.J.f();
            qVarF.b().I(this.I.B, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    public void J0(String str) {
        if (!this.J.g()) {
            this.J.e().i();
            if (str == null) {
                this.J.f().n(this.I.m);
                return;
            } else {
                this.J.f().a(this.I.m, str);
                return;
            }
        }
        if (this.J.c()) {
            io.realm.internal.q qVarF = this.J.f();
            if (str == null) {
                qVarF.b().N(this.I.m, qVarF.T(), true);
            } else {
                qVarF.b().O(this.I.m, qVarF.T(), str, true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    public void Kg(CharacterSpecify characterSpecify) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.J.e();
        if (!this.J.g()) {
            this.J.e().i();
            if (characterSpecify == 0) {
                this.J.f().J(this.I.E);
                return;
            } else {
                this.J.b(characterSpecify);
                this.J.f().i(this.I.E, ((io.realm.internal.o) characterSpecify).wd().f().T());
                return;
            }
        }
        if (this.J.c()) {
            if (this.J.d().contains("characterSpecify")) {
                abstractC1490c0 = characterSpecify;
                return;
            }
            if (characterSpecify != 0) {
                boolean zWm = AbstractC1490c0.Wm(characterSpecify);
                abstractC1490c0 = characterSpecify;
                if (!zWm) {
                    abstractC1490c0 = (CharacterSpecify) m.Z0(characterSpecify, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.J.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.I.E);
            } else {
                this.J.b(abstractC1490c0);
                qVarF.b().L(this.I.E, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.J != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.I = (a) dVar.c();
        J<Greeting> j = new J<>(this);
        this.J = j;
        j.m(dVar.e());
        this.J.n(dVar.f());
        this.J.j(dVar.b());
        this.J.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    public void L0(W<Accessibility> w) {
        int i = 0;
        if (this.J.g()) {
            if (!this.J.c() || this.J.d().contains("accessibilities")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.J.e();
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
        this.J.e().i();
        OsList osListG = this.J.f().G(this.I.o);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (Accessibility) w.get(i);
                this.J.b(z);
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
            this.J.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    /* JADX INFO: renamed from: Lg */
    public CharacterSpecify getCharacterSpecify() {
        this.J.e().i();
        if (this.J.f().N(this.I.E)) {
            return null;
        }
        return (CharacterSpecify) this.J.e().Q(CharacterSpecify.class, this.J.f().q(this.I.E), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    /* JADX INFO: renamed from: M */
    public Area getArea() {
        this.J.e().i();
        if (this.J.f().N(this.I.j)) {
            return null;
        }
        return (Area) this.J.e().Q(Area.class, this.J.f().q(this.I.j), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    public void M0(String str) {
        if (!this.J.g()) {
            this.J.e().i();
            if (str == null) {
                this.J.f().n(this.I.p);
                return;
            } else {
                this.J.f().a(this.I.p, str);
                return;
            }
        }
        if (this.J.c()) {
            io.realm.internal.q qVarF = this.J.f();
            if (str == null) {
                qVarF.b().N(this.I.p, qVarF.T(), true);
            } else {
                qVarF.b().O(this.I.p, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    /* JADX INFO: renamed from: N0 */
    public W<Accessibility> getAccessibilities() {
        this.J.e().i();
        W<Accessibility> w = this.M;
        if (w != null) {
            return w;
        }
        W<Accessibility> w2 = new W<>(Accessibility.class, this.J.f().G(this.I.o), this.J.e());
        this.M = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    /* JADX INFO: renamed from: O */
    public String getThumbnail() {
        this.J.e().i();
        return this.J.f().O(this.I.u);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    /* JADX INFO: renamed from: O0 */
    public Boolean getPhotoMapFlg() {
        this.J.e().i();
        if (this.J.f().k(this.I.z)) {
            return null;
        }
        return Boolean.valueOf(this.J.f().D(this.I.z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    public void P(Area area) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.J.e();
        if (!this.J.g()) {
            this.J.e().i();
            if (area == 0) {
                this.J.f().J(this.I.j);
                return;
            } else {
                this.J.b(area);
                this.J.f().i(this.I.j, ((io.realm.internal.o) area).wd().f().T());
                return;
            }
        }
        if (this.J.c()) {
            if (this.J.d().contains("area")) {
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
            io.realm.internal.q qVarF = this.J.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.I.j);
            } else {
                this.J.b(abstractC1490c0);
                qVarF.b().L(this.I.j, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    public void Pm(GreetingSchedule greetingSchedule) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.J.e();
        if (!this.J.g()) {
            this.J.e().i();
            if (greetingSchedule == 0) {
                this.J.f().J(this.I.H);
                return;
            } else {
                this.J.b(greetingSchedule);
                this.J.f().i(this.I.H, ((io.realm.internal.o) greetingSchedule).wd().f().T());
                return;
            }
        }
        if (this.J.c()) {
            if (this.J.d().contains("schedule")) {
                abstractC1490c0 = greetingSchedule;
                return;
            }
            if (greetingSchedule != 0) {
                boolean zWm = AbstractC1490c0.Wm(greetingSchedule);
                abstractC1490c0 = greetingSchedule;
                if (!zWm) {
                    abstractC1490c0 = (GreetingSchedule) m.b1(greetingSchedule, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.J.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.I.H);
            } else {
                this.J.b(abstractC1490c0);
                qVarF.b().L(this.I.H, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    /* JADX INFO: renamed from: Q */
    public String getNameKana() {
        this.J.e().i();
        return this.J.f().O(this.I.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    public void R(String str) {
        if (!this.J.g()) {
            this.J.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'nameKana' to null.");
            }
            this.J.f().a(this.I.g, str);
            return;
        }
        if (this.J.c()) {
            io.realm.internal.q qVarF = this.J.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'nameKana' to null.");
            }
            qVarF.b().O(this.I.g, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    /* JADX INFO: renamed from: R0 */
    public W<Announcement> getAnnouncements() {
        this.J.e().i();
        W<Announcement> w = this.K;
        if (w != null) {
            return w;
        }
        W<Announcement> w2 = new W<>(Announcement.class, this.J.f().G(this.I.k), this.J.e());
        this.K = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    public void S(String str) {
        if (!this.J.g()) {
            this.J.e().i();
            if (str == null) {
                this.J.f().n(this.I.u);
                return;
            } else {
                this.J.f().a(this.I.u, str);
                return;
            }
        }
        if (this.J.c()) {
            io.realm.internal.q qVarF = this.J.f();
            if (str == null) {
                qVarF.b().N(this.I.u, qVarF.T(), true);
            } else {
                qVarF.b().O(this.I.u, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    public void S0(boolean z) {
        if (!this.J.g()) {
            this.J.e().i();
            this.J.f().x(this.I.A, z);
        } else if (this.J.c()) {
            io.realm.internal.q qVarF = this.J.f();
            qVarF.b().I(this.I.A, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    /* JADX INFO: renamed from: T */
    public boolean getEntryRequest() {
        this.J.e().i();
        return this.J.f().D(this.I.C);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    public void T0(Boolean bool) {
        if (!this.J.g()) {
            this.J.e().i();
            if (bool == null) {
                this.J.f().n(this.I.z);
                return;
            } else {
                this.J.f().x(this.I.z, bool.booleanValue());
                return;
            }
        }
        if (this.J.c()) {
            io.realm.internal.q qVarF = this.J.f();
            if (bool == null) {
                qVarF.b().N(this.I.z, qVarF.T(), true);
            } else {
                qVarF.b().I(this.I.z, qVarF.T(), bool.booleanValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    public void U(W<RealmString> w) {
        int i = 0;
        if (this.J.g()) {
            if (!this.J.c() || this.J.d().contains("images")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.J.e();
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
        this.J.e().i();
        OsList osListG = this.J.f().G(this.I.t);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.J.b(z);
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
            this.J.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    /* JADX INFO: renamed from: W */
    public String getSponsor() {
        this.J.e().i();
        return this.J.f().O(this.I.l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    public void X(String str) {
        if (!this.J.g()) {
            this.J.e().i();
            if (str == null) {
                this.J.f().n(this.I.l);
                return;
            } else {
                this.J.f().a(this.I.l, str);
                return;
            }
        }
        if (this.J.c()) {
            io.realm.internal.q qVarF = this.J.f();
            if (str == null) {
                qVarF.b().N(this.I.l, qVarF.T(), true);
            } else {
                qVarF.b().O(this.I.l, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    /* JADX INFO: renamed from: Z */
    public W<RealmString> getImages() {
        this.J.e().i();
        W<RealmString> w = this.N;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.J.f().G(this.I.t), this.J.e());
        this.N = w2;
        return w2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    public void Z6(GreetingConditionV5 greetingConditionV5) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.J.e();
        if (!this.J.g()) {
            this.J.e().i();
            if (greetingConditionV5 == 0) {
                this.J.f().J(this.I.G);
                return;
            } else {
                this.J.b(greetingConditionV5);
                this.J.f().i(this.I.G, ((io.realm.internal.o) greetingConditionV5).wd().f().T());
                return;
            }
        }
        if (this.J.c()) {
            if (this.J.d().contains("condition")) {
                abstractC1490c0 = greetingConditionV5;
                return;
            }
            if (greetingConditionV5 != 0) {
                boolean zWm = AbstractC1490c0.Wm(greetingConditionV5);
                abstractC1490c0 = greetingConditionV5;
                if (!zWm) {
                    abstractC1490c0 = (GreetingConditionV5) m.b1(greetingConditionV5, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.J.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.I.G);
            } else {
                this.J.b(abstractC1490c0);
                qVarF.b().L(this.I.G, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    /* JADX INFO: renamed from: a */
    public long getId() {
        this.J.e().i();
        return this.J.f().E(this.I.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    public void b(String str) {
        if (!this.J.g()) {
            this.J.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            this.J.f().a(this.I.f, str);
            return;
        }
        if (this.J.c()) {
            io.realm.internal.q qVarF = this.J.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            qVarF.b().O(this.I.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    public void b0(boolean z) {
        if (!this.J.g()) {
            this.J.e().i();
            this.J.f().x(this.I.C, z);
        } else if (this.J.c()) {
            io.realm.internal.q qVarF = this.J.f();
            qVarF.b().I(this.I.C, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.J.e().i();
        return this.J.f().O(this.I.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    public void d(long j) {
        if (this.J.g()) {
            return;
        }
        this.J.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    /* JADX INFO: renamed from: e */
    public long getWeight() {
        this.J.e().i();
        return this.J.f().E(this.I.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    public void e0(String str) {
        if (!this.J.g()) {
            this.J.e().i();
            if (str == null) {
                this.J.f().n(this.I.w);
                return;
            } else {
                this.J.f().a(this.I.w, str);
                return;
            }
        }
        if (this.J.c()) {
            io.realm.internal.q qVarF = this.J.f();
            if (str == null) {
                qVarF.b().N(this.I.w, qVarF.T(), true);
            } else {
                qVarF.b().O(this.I.w, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    /* JADX INFO: renamed from: f */
    public String getFacilityCode() {
        this.J.e().i();
        return this.J.f().O(this.I.y);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    /* JADX INFO: renamed from: f0 */
    public boolean getPremierAccess() {
        this.J.e().i();
        return this.J.f().D(this.I.B);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    public void g(String str) {
        if (!this.J.g()) {
            this.J.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            this.J.f().a(this.I.y, str);
            return;
        }
        if (this.J.c()) {
            io.realm.internal.q qVarF = this.J.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            qVarF.b().O(this.I.y, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    /* JADX INFO: renamed from: g0 */
    public String getNote() {
        this.J.e().i();
        return this.J.f().O(this.I.w);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    public void h(long j) {
        if (!this.J.g()) {
            this.J.e().i();
            this.J.f().j(this.I.h, j);
        } else if (this.J.c()) {
            io.realm.internal.q qVarF = this.J.f();
            qVarF.b().M(this.I.h, qVarF.T(), j, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    public void i(String str) {
        if (!this.J.g()) {
            this.J.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            this.J.f().a(this.I.L, str);
            return;
        }
        if (this.J.c()) {
            io.realm.internal.q qVarF = this.J.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            qVarF.b().O(this.I.L, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    /* JADX INFO: renamed from: j */
    public String getTitle() {
        this.J.e().i();
        return this.J.f().O(this.I.L);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    /* JADX INFO: renamed from: k */
    public String getParkTypeValue() {
        this.J.e().i();
        return this.J.f().O(this.I.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    public void l(String str) {
        if (!this.J.g()) {
            this.J.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'parkTypeValue' to null.");
            }
            this.J.f().a(this.I.i, str);
            return;
        }
        if (this.J.c()) {
            io.realm.internal.q qVarF = this.J.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'parkTypeValue' to null.");
            }
            qVarF.b().O(this.I.i, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    /* JADX INFO: renamed from: m */
    public String getLatitude() {
        this.J.e().i();
        return this.J.f().O(this.I.q);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    public void m0(W<RealmString> w) {
        int i = 0;
        if (this.J.g()) {
            if (!this.J.c() || this.J.d().contains("filters")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.J.e();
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
        this.J.e().i();
        OsList osListG = this.J.f().G(this.I.x);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.J.b(z);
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
            this.J.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    /* JADX INFO: renamed from: n */
    public String getLongitude() {
        this.J.e().i();
        return this.J.f().O(this.I.r);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    /* JADX INFO: renamed from: n0 */
    public W<RealmString> getFilters() {
        this.J.e().i();
        W<RealmString> w = this.O;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.J.f().G(this.I.x), this.J.e());
        this.O = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    public void o(String str) {
        if (!this.J.g()) {
            this.J.e().i();
            if (str == null) {
                this.J.f().n(this.I.r);
                return;
            } else {
                this.J.f().a(this.I.r, str);
                return;
            }
        }
        if (this.J.c()) {
            io.realm.internal.q qVarF = this.J.f();
            if (str == null) {
                qVarF.b().N(this.I.r, qVarF.T(), true);
            } else {
                qVarF.b().O(this.I.r, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    /* JADX INFO: renamed from: o0 */
    public boolean getStandbyPass() {
        this.J.e().i();
        return this.J.f().D(this.I.A);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    public void p(String str) {
        if (!this.J.g()) {
            this.J.e().i();
            if (str == null) {
                this.J.f().n(this.I.q);
                return;
            } else {
                this.J.f().a(this.I.q, str);
                return;
            }
        }
        if (this.J.c()) {
            io.realm.internal.q qVarF = this.J.f();
            if (str == null) {
                qVarF.b().N(this.I.q, qVarF.T(), true);
            } else {
                qVarF.b().O(this.I.q, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    public void q(String str) {
        if (!this.J.g()) {
            this.J.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'analyticsName' to null.");
            }
            this.J.f().a(this.I.F, str);
            return;
        }
        if (this.J.c()) {
            io.realm.internal.q qVarF = this.J.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'analyticsName' to null.");
            }
            qVarF.b().O(this.I.F, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    /* JADX INFO: renamed from: q0 */
    public boolean getSouvenirMedal() {
        this.J.e().i();
        return this.J.f().D(this.I.v);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    /* JADX INFO: renamed from: r */
    public String getAnalyticsName() {
        this.J.e().i();
        return this.J.f().O(this.I.F);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    public void r0(boolean z) {
        if (!this.J.g()) {
            this.J.e().i();
            this.J.f().x(this.I.v, z);
        } else if (this.J.c()) {
            io.realm.internal.q qVarF = this.J.f();
            qVarF.b().I(this.I.v, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    /* JADX INFO: renamed from: s */
    public boolean getInsideMap() {
        this.J.e().i();
        return this.J.f().D(this.I.s);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    public void t(boolean z) {
        if (!this.J.g()) {
            this.J.e().i();
            this.J.f().x(this.I.s, z);
        } else if (this.J.c()) {
            io.realm.internal.q qVarF = this.J.f();
            qVarF.b().I(this.I.s, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    /* JADX INFO: renamed from: u0 */
    public String getLocationCode() {
        this.J.e().i();
        return this.J.f().O(this.I.p);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    /* JADX INFO: renamed from: v */
    public int getIconRes() {
        this.J.e().i();
        return (int) this.J.f().E(this.I.J);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.J;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    public void x(int i) {
        if (!this.J.g()) {
            this.J.e().i();
            this.J.f().j(this.I.K, i);
        } else if (this.J.c()) {
            io.realm.internal.q qVarF = this.J.f();
            qVarF.b().M(this.I.K, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    /* JADX INFO: renamed from: x0 */
    public boolean getDummyFacility() {
        this.J.e().i();
        return this.J.f().D(this.I.D);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    public void y(int i) {
        if (!this.J.g()) {
            this.J.e().i();
            this.J.f().j(this.I.J, i);
        } else if (this.J.c()) {
            io.realm.internal.q qVarF = this.J.f();
            qVarF.b().M(this.I.J, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    public void y0(boolean z) {
        if (!this.J.g()) {
            this.J.e().i();
            this.J.f().x(this.I.D, z);
        } else if (this.J.c()) {
            io.realm.internal.q qVarF = this.J.f();
            qVarF.b().I(this.I.D, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    public void z(String str) {
        if (!this.J.g()) {
            this.J.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'mapId' to null.");
            }
            this.J.f().a(this.I.I, str);
            return;
        }
        if (this.J.c()) {
            io.realm.internal.q qVarF = this.J.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'mapId' to null.");
            }
            qVarF.b().O(this.I.I, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Greeting, io.realm.InterfaceC1598r2
    public void z0(W<Tag> w) {
        int i = 0;
        if (this.J.g()) {
            if (!this.J.c() || this.J.d().contains("tags")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.J.e();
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
        this.J.e().i();
        OsList osListG = this.J.f().G(this.I.n);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (Tag) w.get(i);
                this.J.b(z);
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
            this.J.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }
}
