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
import jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto;
import jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.Tag;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoRealmProxy extends SnapPhoto implements io.realm.internal.o, Y3 {
    private static final OsObjectSchemaInfo N = on();
    private a G;
    private J<SnapPhoto> H;
    private W<Announcement> I;
    private W<Tag> J;
    private W<Accessibility> K;
    private W<RealmString> L;
    private W<RealmString> M;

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
            super(32);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("SnapPhoto");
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
            this.E = a("analyticsName", "analyticsName", osObjectSchemaInfoB);
            this.F = a("condition", "condition", osObjectSchemaInfoB);
            this.G = a("mapId", "mapId", osObjectSchemaInfoB);
            this.H = a("title", "title", osObjectSchemaInfoB);
            this.I = a("iconRes", "iconRes", osObjectSchemaInfoB);
            this.J = a("selectedIconRes", "selectedIconRes", osObjectSchemaInfoB);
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
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoRealmProxy() {
        this.H.k();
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
    /* JADX WARN: Code duplicated, block: B:68:0x0296  */
    /* JADX WARN: Code duplicated, block: B:70:0x029e  */
    /* JADX WARN: Code duplicated, block: B:72:0x02a2  */
    public static SnapPhoto kn(M m, a aVar, SnapPhoto snapPhoto, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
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
        SnapPhotoConditionV5 condition;
        SnapPhotoConditionV5 snapPhotoConditionV5;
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
        io.realm.internal.o oVar = map.get(snapPhoto);
        if (oVar != null) {
            return (SnapPhoto) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(SnapPhoto.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(snapPhoto.getId()));
        osObjectBuilder.n1(aVar.f, snapPhoto.getName());
        osObjectBuilder.n1(aVar.g, snapPhoto.getNameKana());
        osObjectBuilder.i1(aVar.h, Long.valueOf(snapPhoto.getWeight()));
        osObjectBuilder.n1(aVar.i, snapPhoto.getParkTypeValue());
        osObjectBuilder.n1(aVar.l, snapPhoto.getSponsor());
        osObjectBuilder.n1(aVar.m, snapPhoto.getOverview());
        osObjectBuilder.n1(aVar.p, snapPhoto.getLocationCode());
        osObjectBuilder.n1(aVar.q, snapPhoto.getLatitude());
        osObjectBuilder.n1(aVar.r, snapPhoto.getLongitude());
        osObjectBuilder.b1(aVar.s, Boolean.valueOf(snapPhoto.getInsideMap()));
        osObjectBuilder.n1(aVar.u, snapPhoto.getThumbnail());
        osObjectBuilder.b1(aVar.v, Boolean.valueOf(snapPhoto.getSouvenirMedal()));
        osObjectBuilder.n1(aVar.w, snapPhoto.getNote());
        osObjectBuilder.n1(aVar.y, snapPhoto.getFacilityCode());
        osObjectBuilder.b1(aVar.z, snapPhoto.getPhotoMapFlg());
        osObjectBuilder.b1(aVar.A, Boolean.valueOf(snapPhoto.getStandbyPass()));
        osObjectBuilder.b1(aVar.B, Boolean.valueOf(snapPhoto.getPremierAccess()));
        osObjectBuilder.b1(aVar.C, Boolean.valueOf(snapPhoto.getEntryRequest()));
        osObjectBuilder.b1(aVar.D, Boolean.valueOf(snapPhoto.getDummyFacility()));
        osObjectBuilder.n1(aVar.E, snapPhoto.getAnalyticsName());
        osObjectBuilder.n1(aVar.G, snapPhoto.getMapId());
        osObjectBuilder.n1(aVar.H, snapPhoto.getTitle());
        osObjectBuilder.h1(aVar.I, Integer.valueOf(snapPhoto.getIconRes()));
        osObjectBuilder.h1(aVar.J, Integer.valueOf(snapPhoto.getSelectedIconRes()));
        jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoRealmProxy jp_tokyodisneyresort_portalapp_domain_data_snapphotorealmproxyUn = un(m, osObjectBuilder.o1());
        map.put(snapPhoto, jp_tokyodisneyresort_portalapp_domain_data_snapphotorealmproxyUn);
        Area area = snapPhoto.getArea();
        if (area != null) {
            Area area2 = (Area) map.get(area);
            if (area2 != null) {
                jp_tokyodisneyresort_portalapp_domain_data_snapphotorealmproxyUn.P(area2);
            } else {
                m2 = m;
                z2 = z;
                Map map3 = map;
                set2 = set;
                jp_tokyodisneyresort_portalapp_domain_data_snapphotorealmproxyUn.P(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.a) m.Y().h(Area.class), area, z2, map3, set2));
                map2 = map3;
            }
            announcements = snapPhoto.getAnnouncements();
            if (announcements != null) {
                announcements2 = jp_tokyodisneyresort_portalapp_domain_data_snapphotorealmproxyUn.getAnnouncements();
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
            tags = snapPhoto.getTags();
            if (tags != null) {
                tags2 = jp_tokyodisneyresort_portalapp_domain_data_snapphotorealmproxyUn.getTags();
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
            accessibilities = snapPhoto.getAccessibilities();
            if (accessibilities != null) {
                accessibilities2 = jp_tokyodisneyresort_portalapp_domain_data_snapphotorealmproxyUn.getAccessibilities();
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
            images = snapPhoto.getImages();
            if (images != null) {
                images2 = jp_tokyodisneyresort_portalapp_domain_data_snapphotorealmproxyUn.getImages();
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
            filters = snapPhoto.getFilters();
            if (filters != null) {
                filters2 = jp_tokyodisneyresort_portalapp_domain_data_snapphotorealmproxyUn.getFilters();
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
            condition = snapPhoto.getCondition();
            if (condition == null) {
                jp_tokyodisneyresort_portalapp_domain_data_snapphotorealmproxyUn.we(null);
                return jp_tokyodisneyresort_portalapp_domain_data_snapphotorealmproxyUn;
            }
            snapPhotoConditionV5 = (SnapPhotoConditionV5) map2.get(condition);
            if (snapPhotoConditionV5 != null) {
                jp_tokyodisneyresort_portalapp_domain_data_snapphotorealmproxyUn.we(snapPhotoConditionV5);
                return jp_tokyodisneyresort_portalapp_domain_data_snapphotorealmproxyUn;
            }
            jp_tokyodisneyresort_portalapp_domain_data_snapphotorealmproxyUn.we(jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy.in(m2, (jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy.a) m2.Y().h(SnapPhotoConditionV5.class), condition, z2, map2, set2));
            return jp_tokyodisneyresort_portalapp_domain_data_snapphotorealmproxyUn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_snapphotorealmproxyUn.P(null);
        m2 = m;
        z2 = z;
        map2 = map;
        set2 = set;
        announcements = snapPhoto.getAnnouncements();
        if (announcements != null) {
            announcements2 = jp_tokyodisneyresort_portalapp_domain_data_snapphotorealmproxyUn.getAnnouncements();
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
        tags = snapPhoto.getTags();
        if (tags != null) {
            tags2 = jp_tokyodisneyresort_portalapp_domain_data_snapphotorealmproxyUn.getTags();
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
        accessibilities = snapPhoto.getAccessibilities();
        if (accessibilities != null) {
            accessibilities2 = jp_tokyodisneyresort_portalapp_domain_data_snapphotorealmproxyUn.getAccessibilities();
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
        images = snapPhoto.getImages();
        if (images != null) {
            images2 = jp_tokyodisneyresort_portalapp_domain_data_snapphotorealmproxyUn.getImages();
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
        filters = snapPhoto.getFilters();
        if (filters != null) {
            filters2 = jp_tokyodisneyresort_portalapp_domain_data_snapphotorealmproxyUn.getFilters();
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
        condition = snapPhoto.getCondition();
        if (condition == null) {
            jp_tokyodisneyresort_portalapp_domain_data_snapphotorealmproxyUn.we(null);
            return jp_tokyodisneyresort_portalapp_domain_data_snapphotorealmproxyUn;
        }
        snapPhotoConditionV5 = (SnapPhotoConditionV5) map2.get(condition);
        if (snapPhotoConditionV5 != null) {
            jp_tokyodisneyresort_portalapp_domain_data_snapphotorealmproxyUn.we(snapPhotoConditionV5);
            return jp_tokyodisneyresort_portalapp_domain_data_snapphotorealmproxyUn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_snapphotorealmproxyUn.we(jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy.in(m2, (jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy.a) m2.Y().h(SnapPhotoConditionV5.class), condition, z2, map2, set2));
        return jp_tokyodisneyresort_portalapp_domain_data_snapphotorealmproxyUn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SnapPhoto ln(M m, a aVar, SnapPhoto snapPhoto, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((snapPhoto instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(snapPhoto)) {
            io.realm.internal.o oVar = (io.realm.internal.o) snapPhoto;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return snapPhoto;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(snapPhoto);
        if (oVar2 != null) {
            return (SnapPhoto) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoRealmProxy jp_tokyodisneyresort_portalapp_domain_data_snapphotorealmproxy = null;
        if (z) {
            Table tableN1 = m.n1(SnapPhoto.class);
            long jG = tableN1.g(aVar.e, snapPhoto.getId());
            if (jG == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jG), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_snapphotorealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoRealmProxy();
                    map.put(snapPhoto, jp_tokyodisneyresort_portalapp_domain_data_snapphotorealmproxy);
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
        return z2 ? vn(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_snapphotorealmproxy, snapPhoto, map, set) : kn(m, aVar, snapPhoto, z, map, set);
    }

    public static a mn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SnapPhoto nn(SnapPhoto snapPhoto, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        SnapPhoto snapPhoto2;
        if (i > i2 || snapPhoto == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(snapPhoto);
        if (aVar == null) {
            snapPhoto2 = new SnapPhoto();
            map.put(snapPhoto, new io.realm.internal.o.a<>(i, snapPhoto2));
        } else {
            if (i >= aVar.a) {
                return (SnapPhoto) aVar.b;
            }
            SnapPhoto snapPhoto3 = (SnapPhoto) aVar.b;
            aVar.a = i;
            snapPhoto2 = snapPhoto3;
        }
        snapPhoto2.d(snapPhoto.getId());
        snapPhoto2.b(snapPhoto.getName());
        snapPhoto2.R(snapPhoto.getNameKana());
        snapPhoto2.h(snapPhoto.getWeight());
        snapPhoto2.l(snapPhoto.getParkTypeValue());
        int i3 = i + 1;
        snapPhoto2.P(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.en(snapPhoto.getArea(), i3, i2, map));
        if (i == i2) {
            snapPhoto2.D0(null);
        } else {
            W<Announcement> announcements = snapPhoto.getAnnouncements();
            W<Announcement> w = new W<>();
            snapPhoto2.D0(w);
            int size = announcements.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.dn(announcements.get(i4), i3, i2, map));
            }
        }
        snapPhoto2.X(snapPhoto.getSponsor());
        snapPhoto2.J0(snapPhoto.getOverview());
        if (i == i2) {
            snapPhoto2.z0(null);
        } else {
            W<Tag> tags = snapPhoto.getTags();
            W<Tag> w2 = new W<>();
            snapPhoto2.z0(w2);
            int size2 = tags.size();
            for (int i9 = 0; i9 < size2; i9++) {
                w2.add(jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.cn(tags.get(i9), i3, i2, map));
            }
        }
        if (i == i2) {
            snapPhoto2.L0(null);
        } else {
            W<Accessibility> accessibilities = snapPhoto.getAccessibilities();
            W<Accessibility> w3 = new W<>();
            snapPhoto2.L0(w3);
            int size3 = accessibilities.size();
            for (int i10 = 0; i10 < size3; i10++) {
                w3.add(jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.dn(accessibilities.get(i10), i3, i2, map));
            }
        }
        snapPhoto2.M0(snapPhoto.getLocationCode());
        snapPhoto2.p(snapPhoto.getLatitude());
        snapPhoto2.o(snapPhoto.getLongitude());
        snapPhoto2.t(snapPhoto.getInsideMap());
        if (i == i2) {
            snapPhoto2.U(null);
        } else {
            W<RealmString> images = snapPhoto.getImages();
            W<RealmString> w8 = new W<>();
            snapPhoto2.U(w8);
            int size4 = images.size();
            for (int i11 = 0; i11 < size4; i11++) {
                w8.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(images.get(i11), i3, i2, map));
            }
        }
        snapPhoto2.S(snapPhoto.getThumbnail());
        snapPhoto2.r0(snapPhoto.getSouvenirMedal());
        snapPhoto2.e0(snapPhoto.getNote());
        if (i == i2) {
            snapPhoto2.m0(null);
        } else {
            W<RealmString> filters = snapPhoto.getFilters();
            W<RealmString> w9 = new W<>();
            snapPhoto2.m0(w9);
            int size5 = filters.size();
            for (int i12 = 0; i12 < size5; i12++) {
                w9.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(filters.get(i12), i3, i2, map));
            }
        }
        snapPhoto2.g(snapPhoto.getFacilityCode());
        snapPhoto2.T0(snapPhoto.getPhotoMapFlg());
        snapPhoto2.S0(snapPhoto.getStandbyPass());
        snapPhoto2.I0(snapPhoto.getPremierAccess());
        snapPhoto2.b0(snapPhoto.getEntryRequest());
        snapPhoto2.y0(snapPhoto.getDummyFacility());
        snapPhoto2.q(snapPhoto.getAnalyticsName());
        snapPhoto2.we(jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy.kn(snapPhoto.getCondition(), i3, i2, map));
        snapPhoto2.z(snapPhoto.getMapId());
        snapPhoto2.i(snapPhoto.getTitle());
        snapPhoto2.y(snapPhoto.getIconRes());
        snapPhoto2.x(snapPhoto.getSelectedIconRes());
        return snapPhoto2;
    }

    private static OsObjectSchemaInfo on() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "SnapPhoto", false, 32, 0);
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
        bVar.b("", "analyticsName", realmFieldType2, false, false, true);
        bVar.a("", "condition", realmFieldType3, "SnapPhotoConditionV5");
        bVar.b("", "mapId", realmFieldType2, false, false, true);
        bVar.b("", "title", realmFieldType2, false, false, true);
        bVar.b("", "iconRes", realmFieldType, false, false, true);
        bVar.b("", "selectedIconRes", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo pn() {
        return N;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long qn(M m, SnapPhoto snapPhoto, Map<Z, Long> map) {
        if ((snapPhoto instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(snapPhoto)) {
            io.realm.internal.o oVar = (io.realm.internal.o) snapPhoto;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(SnapPhoto.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SnapPhoto.class);
        long j = aVar.e;
        Long lValueOf = Long.valueOf(snapPhoto.getId());
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, snapPhoto.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(snapPhoto.getId()));
        } else {
            Table.Q(lValueOf);
        }
        map.put(snapPhoto, Long.valueOf(jNativeFindFirstInt));
        String name = snapPhoto.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        }
        String nameKana = snapPhoto.getNameKana();
        if (nameKana != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
        }
        Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, snapPhoto.getWeight(), false);
        String parkTypeValue = snapPhoto.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, parkTypeValue, false);
        }
        Area area = snapPhoto.getArea();
        if (area != null) {
            Long lValueOf2 = map.get(area);
            if (lValueOf2 == null) {
                lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.hn(m, area, map));
            }
            Table.nativeSetLink(nativePtr, aVar.j, jNativeFindFirstInt, lValueOf2.longValue(), false);
        }
        W<Announcement> announcements = snapPhoto.getAnnouncements();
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
        String sponsor = snapPhoto.getSponsor();
        if (sponsor != null) {
            Table.nativeSetString(nativePtr, aVar.l, jNativeFindFirstInt, sponsor, false);
        }
        String overview = snapPhoto.getOverview();
        if (overview != null) {
            Table.nativeSetString(nativePtr, aVar.m, jNativeFindFirstInt, overview, false);
        }
        W<Tag> tags = snapPhoto.getTags();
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
        W<Accessibility> accessibilities = snapPhoto.getAccessibilities();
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
        String locationCode = snapPhoto.getLocationCode();
        if (locationCode != null) {
            Table.nativeSetString(nativePtr, aVar.p, jNativeFindFirstInt, locationCode, false);
        }
        String latitude = snapPhoto.getLatitude();
        if (latitude != null) {
            Table.nativeSetString(nativePtr, aVar.q, jNativeFindFirstInt, latitude, false);
        }
        String longitude = snapPhoto.getLongitude();
        if (longitude != null) {
            Table.nativeSetString(nativePtr, aVar.r, jNativeFindFirstInt, longitude, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.s, jNativeFindFirstInt, snapPhoto.getInsideMap(), false);
        W<RealmString> images = snapPhoto.getImages();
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
        String thumbnail = snapPhoto.getThumbnail();
        if (thumbnail != null) {
            Table.nativeSetString(nativePtr, aVar.u, jNativeFindFirstInt, thumbnail, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.v, jNativeFindFirstInt, snapPhoto.getSouvenirMedal(), false);
        String note = snapPhoto.getNote();
        if (note != null) {
            Table.nativeSetString(nativePtr, aVar.w, jNativeFindFirstInt, note, false);
        }
        W<RealmString> filters = snapPhoto.getFilters();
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
        String facilityCode = snapPhoto.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.y, jNativeFindFirstInt, facilityCode, false);
        }
        Boolean photoMapFlg = snapPhoto.getPhotoMapFlg();
        if (photoMapFlg != null) {
            Table.nativeSetBoolean(nativePtr, aVar.z, jNativeFindFirstInt, photoMapFlg.booleanValue(), false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.A, jNativeFindFirstInt, snapPhoto.getStandbyPass(), false);
        Table.nativeSetBoolean(nativePtr, aVar.B, jNativeFindFirstInt, snapPhoto.getPremierAccess(), false);
        Table.nativeSetBoolean(nativePtr, aVar.C, jNativeFindFirstInt, snapPhoto.getEntryRequest(), false);
        Table.nativeSetBoolean(nativePtr, aVar.D, jNativeFindFirstInt, snapPhoto.getDummyFacility(), false);
        String analyticsName = snapPhoto.getAnalyticsName();
        if (analyticsName != null) {
            Table.nativeSetString(nativePtr, aVar.E, jNativeFindFirstInt, analyticsName, false);
        }
        SnapPhotoConditionV5 condition = snapPhoto.getCondition();
        if (condition != null) {
            Long lValueOf8 = map.get(condition);
            if (lValueOf8 == null) {
                lValueOf8 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy.nn(m, condition, map));
            }
            Table.nativeSetLink(nativePtr, aVar.F, jNativeFindFirstInt, lValueOf8.longValue(), false);
        }
        String mapId = snapPhoto.getMapId();
        if (mapId != null) {
            Table.nativeSetString(nativePtr, aVar.G, jNativeFindFirstInt, mapId, false);
        }
        String title = snapPhoto.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.H, jNativeFindFirstInt, title, false);
        }
        Table.nativeSetLong(nativePtr, aVar.I, jNativeFindFirstInt, snapPhoto.getIconRes(), false);
        Table.nativeSetLong(nativePtr, aVar.J, jNativeFindFirstInt, snapPhoto.getSelectedIconRes(), false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void rn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(SnapPhoto.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SnapPhoto.class);
        long j = aVar.e;
        while (it.hasNext()) {
            SnapPhoto snapPhoto = (SnapPhoto) it.next();
            if (!map.containsKey(snapPhoto)) {
                if ((snapPhoto instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(snapPhoto)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) snapPhoto;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(snapPhoto, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                Long lValueOf = Long.valueOf(snapPhoto.getId());
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, snapPhoto.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(snapPhoto.getId()));
                } else {
                    Table.Q(lValueOf);
                }
                map.put(snapPhoto, Long.valueOf(jNativeFindFirstInt));
                String name = snapPhoto.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                }
                String nameKana = snapPhoto.getNameKana();
                if (nameKana != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
                }
                Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, snapPhoto.getWeight(), false);
                String parkTypeValue = snapPhoto.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, parkTypeValue, false);
                }
                Area area = snapPhoto.getArea();
                if (area != null) {
                    Long lValueOf2 = map.get(area);
                    if (lValueOf2 == null) {
                        lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.hn(m, area, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.j, jNativeFindFirstInt, lValueOf2.longValue(), false);
                }
                W<Announcement> announcements = snapPhoto.getAnnouncements();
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
                String sponsor = snapPhoto.getSponsor();
                if (sponsor != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jNativeFindFirstInt, sponsor, false);
                }
                String overview = snapPhoto.getOverview();
                if (overview != null) {
                    Table.nativeSetString(nativePtr, aVar.m, jNativeFindFirstInt, overview, false);
                }
                W<Tag> tags = snapPhoto.getTags();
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
                W<Accessibility> accessibilities = snapPhoto.getAccessibilities();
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
                String locationCode = snapPhoto.getLocationCode();
                if (locationCode != null) {
                    Table.nativeSetString(nativePtr, aVar.p, jNativeFindFirstInt, locationCode, false);
                }
                String latitude = snapPhoto.getLatitude();
                if (latitude != null) {
                    Table.nativeSetString(nativePtr, aVar.q, jNativeFindFirstInt, latitude, false);
                }
                String longitude = snapPhoto.getLongitude();
                if (longitude != null) {
                    Table.nativeSetString(nativePtr, aVar.r, jNativeFindFirstInt, longitude, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.s, jNativeFindFirstInt, snapPhoto.getInsideMap(), false);
                W<RealmString> images = snapPhoto.getImages();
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
                String thumbnail = snapPhoto.getThumbnail();
                if (thumbnail != null) {
                    Table.nativeSetString(nativePtr, aVar.u, jNativeFindFirstInt, thumbnail, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.v, jNativeFindFirstInt, snapPhoto.getSouvenirMedal(), false);
                String note = snapPhoto.getNote();
                if (note != null) {
                    Table.nativeSetString(nativePtr, aVar.w, jNativeFindFirstInt, note, false);
                }
                W<RealmString> filters = snapPhoto.getFilters();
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
                String facilityCode = snapPhoto.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.y, jNativeFindFirstInt, facilityCode, false);
                }
                Boolean photoMapFlg = snapPhoto.getPhotoMapFlg();
                if (photoMapFlg != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.z, jNativeFindFirstInt, photoMapFlg.booleanValue(), false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.A, jNativeFindFirstInt, snapPhoto.getStandbyPass(), false);
                Table.nativeSetBoolean(nativePtr, aVar.B, jNativeFindFirstInt, snapPhoto.getPremierAccess(), false);
                Table.nativeSetBoolean(nativePtr, aVar.C, jNativeFindFirstInt, snapPhoto.getEntryRequest(), false);
                Table.nativeSetBoolean(nativePtr, aVar.D, jNativeFindFirstInt, snapPhoto.getDummyFacility(), false);
                String analyticsName = snapPhoto.getAnalyticsName();
                if (analyticsName != null) {
                    Table.nativeSetString(nativePtr, aVar.E, jNativeFindFirstInt, analyticsName, false);
                }
                SnapPhotoConditionV5 condition = snapPhoto.getCondition();
                if (condition != null) {
                    Long lValueOf8 = map.get(condition);
                    if (lValueOf8 == null) {
                        lValueOf8 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy.nn(m, condition, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.F, jNativeFindFirstInt, lValueOf8.longValue(), false);
                }
                String mapId = snapPhoto.getMapId();
                if (mapId != null) {
                    Table.nativeSetString(nativePtr, aVar.G, jNativeFindFirstInt, mapId, false);
                }
                String title = snapPhoto.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.H, jNativeFindFirstInt, title, false);
                }
                Table.nativeSetLong(nativePtr, aVar.I, jNativeFindFirstInt, snapPhoto.getIconRes(), false);
                Table.nativeSetLong(nativePtr, aVar.J, jNativeFindFirstInt, snapPhoto.getSelectedIconRes(), false);
                j = j2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long sn(M m, SnapPhoto snapPhoto, Map<Z, Long> map) {
        long j;
        long j2;
        long j3;
        long j4;
        long j9;
        long j10;
        if ((snapPhoto instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(snapPhoto)) {
            io.realm.internal.o oVar = (io.realm.internal.o) snapPhoto;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(SnapPhoto.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SnapPhoto.class);
        long j11 = aVar.e;
        snapPhoto.getId();
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j11, snapPhoto.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j11, Long.valueOf(snapPhoto.getId()));
        }
        map.put(snapPhoto, Long.valueOf(jNativeFindFirstInt));
        String name = snapPhoto.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
        }
        String nameKana = snapPhoto.getNameKana();
        if (nameKana != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
        }
        Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, snapPhoto.getWeight(), false);
        String parkTypeValue = snapPhoto.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, parkTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
        }
        Area area = snapPhoto.getArea();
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
        W<Announcement> announcements = snapPhoto.getAnnouncements();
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
        String sponsor = snapPhoto.getSponsor();
        if (sponsor != null) {
            j2 = j;
            Table.nativeSetString(j2, aVar.l, jNativeFindFirstInt, sponsor, false);
        } else {
            j2 = j;
            Table.nativeSetNull(j2, aVar.l, jNativeFindFirstInt, false);
        }
        String overview = snapPhoto.getOverview();
        if (overview != null) {
            Table.nativeSetString(j2, aVar.m, jNativeFindFirstInt, overview, false);
        } else {
            Table.nativeSetNull(j2, aVar.m, jNativeFindFirstInt, false);
        }
        OsList osList2 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.n);
        W<Tag> tags = snapPhoto.getTags();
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
        W<Accessibility> accessibilities = snapPhoto.getAccessibilities();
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
        String locationCode = snapPhoto.getLocationCode();
        if (locationCode != null) {
            j4 = j3;
            Table.nativeSetString(j4, aVar.p, jNativeFindFirstInt, locationCode, false);
        } else {
            j4 = j3;
            Table.nativeSetNull(j4, aVar.p, jNativeFindFirstInt, false);
        }
        String latitude = snapPhoto.getLatitude();
        if (latitude != null) {
            Table.nativeSetString(j4, aVar.q, jNativeFindFirstInt, latitude, false);
        } else {
            Table.nativeSetNull(j4, aVar.q, jNativeFindFirstInt, false);
        }
        String longitude = snapPhoto.getLongitude();
        if (longitude != null) {
            Table.nativeSetString(j4, aVar.r, jNativeFindFirstInt, longitude, false);
        } else {
            Table.nativeSetNull(j4, aVar.r, jNativeFindFirstInt, false);
        }
        Table.nativeSetBoolean(j4, aVar.s, jNativeFindFirstInt, snapPhoto.getInsideMap(), false);
        OsList osList4 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.t);
        W<RealmString> images = snapPhoto.getImages();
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
        String thumbnail = snapPhoto.getThumbnail();
        if (thumbnail != null) {
            j10 = j9;
            Table.nativeSetString(j10, aVar.u, jNativeFindFirstInt, thumbnail, false);
        } else {
            j10 = j9;
            Table.nativeSetNull(j10, aVar.u, jNativeFindFirstInt, false);
        }
        Table.nativeSetBoolean(j10, aVar.v, jNativeFindFirstInt, snapPhoto.getSouvenirMedal(), false);
        String note = snapPhoto.getNote();
        if (note != null) {
            Table.nativeSetString(j10, aVar.w, jNativeFindFirstInt, note, false);
        } else {
            Table.nativeSetNull(j10, aVar.w, jNativeFindFirstInt, false);
        }
        OsList osList5 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.x);
        W<RealmString> filters = snapPhoto.getFilters();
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
        String facilityCode = snapPhoto.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(j10, aVar.y, jNativeFindFirstInt, facilityCode, false);
        } else {
            Table.nativeSetNull(j10, aVar.y, jNativeFindFirstInt, false);
        }
        Boolean photoMapFlg = snapPhoto.getPhotoMapFlg();
        if (photoMapFlg != null) {
            Table.nativeSetBoolean(j10, aVar.z, jNativeFindFirstInt, photoMapFlg.booleanValue(), false);
        } else {
            Table.nativeSetNull(j10, aVar.z, jNativeFindFirstInt, false);
        }
        Table.nativeSetBoolean(j10, aVar.A, jNativeFindFirstInt, snapPhoto.getStandbyPass(), false);
        Table.nativeSetBoolean(j10, aVar.B, jNativeFindFirstInt, snapPhoto.getPremierAccess(), false);
        Table.nativeSetBoolean(j10, aVar.C, jNativeFindFirstInt, snapPhoto.getEntryRequest(), false);
        Table.nativeSetBoolean(j10, aVar.D, jNativeFindFirstInt, snapPhoto.getDummyFacility(), false);
        String analyticsName = snapPhoto.getAnalyticsName();
        if (analyticsName != null) {
            Table.nativeSetString(j10, aVar.E, jNativeFindFirstInt, analyticsName, false);
        } else {
            Table.nativeSetNull(j10, aVar.E, jNativeFindFirstInt, false);
        }
        SnapPhotoConditionV5 condition = snapPhoto.getCondition();
        if (condition != null) {
            Long lValueOf12 = map.get(condition);
            if (lValueOf12 == null) {
                lValueOf12 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy.pn(m, condition, map));
            }
            Table.nativeSetLink(j10, aVar.F, jNativeFindFirstInt, lValueOf12.longValue(), false);
        } else {
            Table.nativeNullifyLink(j10, aVar.F, jNativeFindFirstInt);
        }
        String mapId = snapPhoto.getMapId();
        if (mapId != null) {
            Table.nativeSetString(j10, aVar.G, jNativeFindFirstInt, mapId, false);
        } else {
            Table.nativeSetNull(j10, aVar.G, jNativeFindFirstInt, false);
        }
        String title = snapPhoto.getTitle();
        if (title != null) {
            Table.nativeSetString(j10, aVar.H, jNativeFindFirstInt, title, false);
        } else {
            Table.nativeSetNull(j10, aVar.H, jNativeFindFirstInt, false);
        }
        Table.nativeSetLong(j10, aVar.I, jNativeFindFirstInt, snapPhoto.getIconRes(), false);
        Table.nativeSetLong(j10, aVar.J, jNativeFindFirstInt, snapPhoto.getSelectedIconRes(), false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void tn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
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
        Table tableN1 = m.n1(SnapPhoto.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SnapPhoto.class);
        long j20 = aVar.e;
        while (it.hasNext()) {
            SnapPhoto snapPhoto = (SnapPhoto) it.next();
            if (!map.containsKey(snapPhoto)) {
                if ((snapPhoto instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(snapPhoto)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) snapPhoto;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(snapPhoto, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                snapPhoto.getId();
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j20, snapPhoto.getId());
                long j21 = j20;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j21, Long.valueOf(snapPhoto.getId()));
                }
                map.put(snapPhoto, Long.valueOf(jNativeFindFirstInt));
                String name = snapPhoto.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
                }
                String nameKana = snapPhoto.getNameKana();
                if (nameKana != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
                }
                Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, snapPhoto.getWeight(), false);
                String parkTypeValue = snapPhoto.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, parkTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
                }
                Area area = snapPhoto.getArea();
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
                W<Announcement> announcements = snapPhoto.getAnnouncements();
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
                String sponsor = snapPhoto.getSponsor();
                if (sponsor != null) {
                    j3 = j;
                    j4 = j2;
                    Table.nativeSetString(j3, aVar.l, j4, sponsor, false);
                } else {
                    j3 = j;
                    j4 = j2;
                    Table.nativeSetNull(j3, aVar.l, j4, false);
                }
                String overview = snapPhoto.getOverview();
                if (overview != null) {
                    Table.nativeSetString(j3, aVar.m, j4, overview, false);
                } else {
                    Table.nativeSetNull(j3, aVar.m, j4, false);
                }
                OsList osList2 = new OsList(tableN1.v(j4), aVar.n);
                W<Tag> tags = snapPhoto.getTags();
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
                W<Accessibility> accessibilities = snapPhoto.getAccessibilities();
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
                String locationCode = snapPhoto.getLocationCode();
                if (locationCode != null) {
                    j11 = j9;
                    j12 = j10;
                    Table.nativeSetString(j11, aVar.p, j12, locationCode, false);
                } else {
                    j11 = j9;
                    j12 = j10;
                    Table.nativeSetNull(j11, aVar.p, j12, false);
                }
                String latitude = snapPhoto.getLatitude();
                if (latitude != null) {
                    Table.nativeSetString(j11, aVar.q, j12, latitude, false);
                } else {
                    Table.nativeSetNull(j11, aVar.q, j12, false);
                }
                String longitude = snapPhoto.getLongitude();
                if (longitude != null) {
                    Table.nativeSetString(j11, aVar.r, j12, longitude, false);
                } else {
                    Table.nativeSetNull(j11, aVar.r, j12, false);
                }
                Table.nativeSetBoolean(j11, aVar.s, j12, snapPhoto.getInsideMap(), false);
                OsList osList4 = new OsList(tableN1.v(j12), aVar.t);
                W<RealmString> images = snapPhoto.getImages();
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
                String thumbnail = snapPhoto.getThumbnail();
                if (thumbnail != null) {
                    j15 = j13;
                    j16 = j14;
                    Table.nativeSetString(j15, aVar.u, j16, thumbnail, false);
                } else {
                    j15 = j13;
                    j16 = j14;
                    Table.nativeSetNull(j15, aVar.u, j16, false);
                }
                Table.nativeSetBoolean(j15, aVar.v, j16, snapPhoto.getSouvenirMedal(), false);
                String note = snapPhoto.getNote();
                if (note != null) {
                    Table.nativeSetString(j15, aVar.w, j16, note, false);
                } else {
                    Table.nativeSetNull(j15, aVar.w, j16, false);
                }
                OsList osList5 = new OsList(tableN1.v(j16), aVar.x);
                W<RealmString> filters = snapPhoto.getFilters();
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
                String facilityCode = snapPhoto.getFacilityCode();
                if (facilityCode != null) {
                    nativePtr = j17;
                    j19 = j18;
                    Table.nativeSetString(nativePtr, aVar.y, j19, facilityCode, false);
                } else {
                    nativePtr = j17;
                    j19 = j18;
                    Table.nativeSetNull(nativePtr, aVar.y, j19, false);
                }
                Boolean photoMapFlg = snapPhoto.getPhotoMapFlg();
                if (photoMapFlg != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.z, j19, photoMapFlg.booleanValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.z, j19, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.A, j19, snapPhoto.getStandbyPass(), false);
                Table.nativeSetBoolean(nativePtr, aVar.B, j19, snapPhoto.getPremierAccess(), false);
                Table.nativeSetBoolean(nativePtr, aVar.C, j19, snapPhoto.getEntryRequest(), false);
                Table.nativeSetBoolean(nativePtr, aVar.D, j19, snapPhoto.getDummyFacility(), false);
                String analyticsName = snapPhoto.getAnalyticsName();
                if (analyticsName != null) {
                    Table.nativeSetString(nativePtr, aVar.E, j19, analyticsName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.E, j19, false);
                }
                SnapPhotoConditionV5 condition = snapPhoto.getCondition();
                if (condition != null) {
                    Long lValueOf12 = map.get(condition);
                    if (lValueOf12 == null) {
                        lValueOf12 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy.pn(m, condition, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.F, j19, lValueOf12.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.F, j19);
                }
                String mapId = snapPhoto.getMapId();
                if (mapId != null) {
                    Table.nativeSetString(nativePtr, aVar.G, j19, mapId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.G, j19, false);
                }
                String title = snapPhoto.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.H, j19, title, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.H, j19, false);
                }
                Table.nativeSetLong(nativePtr, aVar.I, j19, snapPhoto.getIconRes(), false);
                Table.nativeSetLong(nativePtr, aVar.J, j19, snapPhoto.getSelectedIconRes(), false);
                j20 = j21;
                tableN1 = table;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoRealmProxy un(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(SnapPhoto.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoRealmProxy jp_tokyodisneyresort_portalapp_domain_data_snapphotorealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_snapphotorealmproxy;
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
    /* JADX WARN: Code duplicated, block: B:72:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:73:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:75:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:76:0x02b8  */
    static SnapPhoto vn(M m, a aVar, SnapPhoto snapPhoto, SnapPhoto snapPhoto2, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        W<Announcement> announcements;
        int i;
        W<Tag> tags;
        W<Accessibility> accessibilities;
        W<RealmString> images;
        W<RealmString> filters;
        SnapPhotoConditionV5 condition;
        SnapPhotoConditionV5 snapPhotoConditionV5;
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
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(SnapPhoto.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(snapPhoto2.getId()));
        osObjectBuilder.n1(aVar.f, snapPhoto2.getName());
        osObjectBuilder.n1(aVar.g, snapPhoto2.getNameKana());
        osObjectBuilder.i1(aVar.h, Long.valueOf(snapPhoto2.getWeight()));
        osObjectBuilder.n1(aVar.i, snapPhoto2.getParkTypeValue());
        Area area = snapPhoto2.getArea();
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
            announcements = snapPhoto2.getAnnouncements();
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
            osObjectBuilder.n1(aVar.l, snapPhoto2.getSponsor());
            osObjectBuilder.n1(aVar.m, snapPhoto2.getOverview());
            tags = snapPhoto2.getTags();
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
            accessibilities = snapPhoto2.getAccessibilities();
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
            osObjectBuilder.n1(aVar.p, snapPhoto2.getLocationCode());
            osObjectBuilder.n1(aVar.q, snapPhoto2.getLatitude());
            osObjectBuilder.n1(aVar.r, snapPhoto2.getLongitude());
            osObjectBuilder.b1(aVar.s, Boolean.valueOf(snapPhoto2.getInsideMap()));
            images = snapPhoto2.getImages();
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
            osObjectBuilder.n1(aVar.u, snapPhoto2.getThumbnail());
            osObjectBuilder.b1(aVar.v, Boolean.valueOf(snapPhoto2.getSouvenirMedal()));
            osObjectBuilder.n1(aVar.w, snapPhoto2.getNote());
            filters = snapPhoto2.getFilters();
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
            osObjectBuilder.n1(aVar.y, snapPhoto2.getFacilityCode());
            osObjectBuilder.b1(aVar.z, snapPhoto2.getPhotoMapFlg());
            osObjectBuilder.b1(aVar.A, Boolean.valueOf(snapPhoto2.getStandbyPass()));
            osObjectBuilder.b1(aVar.B, Boolean.valueOf(snapPhoto2.getPremierAccess()));
            osObjectBuilder.b1(aVar.C, Boolean.valueOf(snapPhoto2.getEntryRequest()));
            osObjectBuilder.b1(aVar.D, Boolean.valueOf(snapPhoto2.getDummyFacility()));
            osObjectBuilder.n1(aVar.E, snapPhoto2.getAnalyticsName());
            condition = snapPhoto2.getCondition();
            if (condition == null) {
                osObjectBuilder.k1(aVar.F);
            } else {
                snapPhotoConditionV5 = (SnapPhotoConditionV5) map2.get(condition);
                if (snapPhotoConditionV5 != null) {
                    osObjectBuilder.l1(aVar.F, snapPhotoConditionV5);
                } else {
                    osObjectBuilder.l1(aVar.F, jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy.in(m2, (jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy.a) m2.Y().h(SnapPhotoConditionV5.class), condition, true, map2, set2));
                }
            }
            osObjectBuilder.n1(aVar.G, snapPhoto2.getMapId());
            osObjectBuilder.n1(aVar.H, snapPhoto2.getTitle());
            osObjectBuilder.h1(aVar.I, Integer.valueOf(snapPhoto2.getIconRes()));
            osObjectBuilder.h1(aVar.J, Integer.valueOf(snapPhoto2.getSelectedIconRes()));
            osObjectBuilder.p1();
            return snapPhoto;
        }
        osObjectBuilder.k1(aVar.j);
        m2 = m;
        map2 = map;
        set2 = set;
        announcements = snapPhoto2.getAnnouncements();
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
        osObjectBuilder.n1(aVar.l, snapPhoto2.getSponsor());
        osObjectBuilder.n1(aVar.m, snapPhoto2.getOverview());
        tags = snapPhoto2.getTags();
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
        accessibilities = snapPhoto2.getAccessibilities();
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
        osObjectBuilder.n1(aVar.p, snapPhoto2.getLocationCode());
        osObjectBuilder.n1(aVar.q, snapPhoto2.getLatitude());
        osObjectBuilder.n1(aVar.r, snapPhoto2.getLongitude());
        osObjectBuilder.b1(aVar.s, Boolean.valueOf(snapPhoto2.getInsideMap()));
        images = snapPhoto2.getImages();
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
        osObjectBuilder.n1(aVar.u, snapPhoto2.getThumbnail());
        osObjectBuilder.b1(aVar.v, Boolean.valueOf(snapPhoto2.getSouvenirMedal()));
        osObjectBuilder.n1(aVar.w, snapPhoto2.getNote());
        filters = snapPhoto2.getFilters();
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
        osObjectBuilder.n1(aVar.y, snapPhoto2.getFacilityCode());
        osObjectBuilder.b1(aVar.z, snapPhoto2.getPhotoMapFlg());
        osObjectBuilder.b1(aVar.A, Boolean.valueOf(snapPhoto2.getStandbyPass()));
        osObjectBuilder.b1(aVar.B, Boolean.valueOf(snapPhoto2.getPremierAccess()));
        osObjectBuilder.b1(aVar.C, Boolean.valueOf(snapPhoto2.getEntryRequest()));
        osObjectBuilder.b1(aVar.D, Boolean.valueOf(snapPhoto2.getDummyFacility()));
        osObjectBuilder.n1(aVar.E, snapPhoto2.getAnalyticsName());
        condition = snapPhoto2.getCondition();
        if (condition == null) {
            osObjectBuilder.k1(aVar.F);
        } else {
            snapPhotoConditionV5 = (SnapPhotoConditionV5) map2.get(condition);
            if (snapPhotoConditionV5 != null) {
                osObjectBuilder.l1(aVar.F, snapPhotoConditionV5);
            } else {
                osObjectBuilder.l1(aVar.F, jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy.in(m2, (jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxy.a) m2.Y().h(SnapPhotoConditionV5.class), condition, true, map2, set2));
            }
        }
        osObjectBuilder.n1(aVar.G, snapPhoto2.getMapId());
        osObjectBuilder.n1(aVar.H, snapPhoto2.getTitle());
        osObjectBuilder.h1(aVar.I, Integer.valueOf(snapPhoto2.getIconRes()));
        osObjectBuilder.h1(aVar.J, Integer.valueOf(snapPhoto2.getSelectedIconRes()));
        osObjectBuilder.p1();
        return snapPhoto;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    /* JADX INFO: renamed from: C */
    public String getMapId() {
        this.H.e().i();
        return this.H.f().O(this.G.G);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    /* JADX INFO: renamed from: C0 */
    public W<Tag> getTags() {
        this.H.e().i();
        W<Tag> w = this.J;
        if (w != null) {
            return w;
        }
        W<Tag> w2 = new W<>(Tag.class, this.H.f().G(this.G.n), this.H.e());
        this.J = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    /* JADX INFO: renamed from: D */
    public int getSelectedIconRes() {
        this.H.e().i();
        return (int) this.H.f().E(this.G.J);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    public void D0(W<Announcement> w) {
        int i = 0;
        if (this.H.g()) {
            if (!this.H.c() || this.H.d().contains("announcements")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.H.e();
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
        this.H.e().i();
        OsList osListG = this.H.f().G(this.G.k);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (Announcement) w.get(i);
                this.H.b(z);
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
            this.H.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    /* JADX INFO: renamed from: G1 */
    public SnapPhotoConditionV5 getCondition() {
        this.H.e().i();
        if (this.H.f().N(this.G.F)) {
            return null;
        }
        return (SnapPhotoConditionV5) this.H.e().Q(SnapPhotoConditionV5.class, this.H.f().q(this.G.F), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    /* JADX INFO: renamed from: H0 */
    public String getOverview() {
        this.H.e().i();
        return this.H.f().O(this.G.m);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    public void I0(boolean z) {
        if (!this.H.g()) {
            this.H.e().i();
            this.H.f().x(this.G.B, z);
        } else if (this.H.c()) {
            io.realm.internal.q qVarF = this.H.f();
            qVarF.b().I(this.G.B, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    public void J0(String str) {
        if (!this.H.g()) {
            this.H.e().i();
            if (str == null) {
                this.H.f().n(this.G.m);
                return;
            } else {
                this.H.f().a(this.G.m, str);
                return;
            }
        }
        if (this.H.c()) {
            io.realm.internal.q qVarF = this.H.f();
            if (str == null) {
                qVarF.b().N(this.G.m, qVarF.T(), true);
            } else {
                qVarF.b().O(this.G.m, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.H != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.G = (a) dVar.c();
        J<SnapPhoto> j = new J<>(this);
        this.H = j;
        j.m(dVar.e());
        this.H.n(dVar.f());
        this.H.j(dVar.b());
        this.H.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    public void L0(W<Accessibility> w) {
        int i = 0;
        if (this.H.g()) {
            if (!this.H.c() || this.H.d().contains("accessibilities")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.H.e();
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
        this.H.e().i();
        OsList osListG = this.H.f().G(this.G.o);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (Accessibility) w.get(i);
                this.H.b(z);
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
            this.H.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    /* JADX INFO: renamed from: M */
    public Area getArea() {
        this.H.e().i();
        if (this.H.f().N(this.G.j)) {
            return null;
        }
        return (Area) this.H.e().Q(Area.class, this.H.f().q(this.G.j), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    public void M0(String str) {
        if (!this.H.g()) {
            this.H.e().i();
            if (str == null) {
                this.H.f().n(this.G.p);
                return;
            } else {
                this.H.f().a(this.G.p, str);
                return;
            }
        }
        if (this.H.c()) {
            io.realm.internal.q qVarF = this.H.f();
            if (str == null) {
                qVarF.b().N(this.G.p, qVarF.T(), true);
            } else {
                qVarF.b().O(this.G.p, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    /* JADX INFO: renamed from: N0 */
    public W<Accessibility> getAccessibilities() {
        this.H.e().i();
        W<Accessibility> w = this.K;
        if (w != null) {
            return w;
        }
        W<Accessibility> w2 = new W<>(Accessibility.class, this.H.f().G(this.G.o), this.H.e());
        this.K = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    /* JADX INFO: renamed from: O */
    public String getThumbnail() {
        this.H.e().i();
        return this.H.f().O(this.G.u);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    /* JADX INFO: renamed from: O0 */
    public Boolean getPhotoMapFlg() {
        this.H.e().i();
        if (this.H.f().k(this.G.z)) {
            return null;
        }
        return Boolean.valueOf(this.H.f().D(this.G.z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    public void P(Area area) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.H.e();
        if (!this.H.g()) {
            this.H.e().i();
            if (area == 0) {
                this.H.f().J(this.G.j);
                return;
            } else {
                this.H.b(area);
                this.H.f().i(this.G.j, ((io.realm.internal.o) area).wd().f().T());
                return;
            }
        }
        if (this.H.c()) {
            if (this.H.d().contains("area")) {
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
            io.realm.internal.q qVarF = this.H.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.G.j);
            } else {
                this.H.b(abstractC1490c0);
                qVarF.b().L(this.G.j, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    /* JADX INFO: renamed from: Q */
    public String getNameKana() {
        this.H.e().i();
        return this.H.f().O(this.G.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    public void R(String str) {
        if (!this.H.g()) {
            this.H.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'nameKana' to null.");
            }
            this.H.f().a(this.G.g, str);
            return;
        }
        if (this.H.c()) {
            io.realm.internal.q qVarF = this.H.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'nameKana' to null.");
            }
            qVarF.b().O(this.G.g, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    /* JADX INFO: renamed from: R0 */
    public W<Announcement> getAnnouncements() {
        this.H.e().i();
        W<Announcement> w = this.I;
        if (w != null) {
            return w;
        }
        W<Announcement> w2 = new W<>(Announcement.class, this.H.f().G(this.G.k), this.H.e());
        this.I = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    public void S(String str) {
        if (!this.H.g()) {
            this.H.e().i();
            if (str == null) {
                this.H.f().n(this.G.u);
                return;
            } else {
                this.H.f().a(this.G.u, str);
                return;
            }
        }
        if (this.H.c()) {
            io.realm.internal.q qVarF = this.H.f();
            if (str == null) {
                qVarF.b().N(this.G.u, qVarF.T(), true);
            } else {
                qVarF.b().O(this.G.u, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    public void S0(boolean z) {
        if (!this.H.g()) {
            this.H.e().i();
            this.H.f().x(this.G.A, z);
        } else if (this.H.c()) {
            io.realm.internal.q qVarF = this.H.f();
            qVarF.b().I(this.G.A, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    /* JADX INFO: renamed from: T */
    public boolean getEntryRequest() {
        this.H.e().i();
        return this.H.f().D(this.G.C);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    public void T0(Boolean bool) {
        if (!this.H.g()) {
            this.H.e().i();
            if (bool == null) {
                this.H.f().n(this.G.z);
                return;
            } else {
                this.H.f().x(this.G.z, bool.booleanValue());
                return;
            }
        }
        if (this.H.c()) {
            io.realm.internal.q qVarF = this.H.f();
            if (bool == null) {
                qVarF.b().N(this.G.z, qVarF.T(), true);
            } else {
                qVarF.b().I(this.G.z, qVarF.T(), bool.booleanValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    public void U(W<RealmString> w) {
        int i = 0;
        if (this.H.g()) {
            if (!this.H.c() || this.H.d().contains("images")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.H.e();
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
        this.H.e().i();
        OsList osListG = this.H.f().G(this.G.t);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.H.b(z);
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
            this.H.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    /* JADX INFO: renamed from: W */
    public String getSponsor() {
        this.H.e().i();
        return this.H.f().O(this.G.l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    public void X(String str) {
        if (!this.H.g()) {
            this.H.e().i();
            if (str == null) {
                this.H.f().n(this.G.l);
                return;
            } else {
                this.H.f().a(this.G.l, str);
                return;
            }
        }
        if (this.H.c()) {
            io.realm.internal.q qVarF = this.H.f();
            if (str == null) {
                qVarF.b().N(this.G.l, qVarF.T(), true);
            } else {
                qVarF.b().O(this.G.l, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    /* JADX INFO: renamed from: Z */
    public W<RealmString> getImages() {
        this.H.e().i();
        W<RealmString> w = this.L;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.H.f().G(this.G.t), this.H.e());
        this.L = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    /* JADX INFO: renamed from: a */
    public long getId() {
        this.H.e().i();
        return this.H.f().E(this.G.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    public void b(String str) {
        if (!this.H.g()) {
            this.H.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            this.H.f().a(this.G.f, str);
            return;
        }
        if (this.H.c()) {
            io.realm.internal.q qVarF = this.H.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            qVarF.b().O(this.G.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    public void b0(boolean z) {
        if (!this.H.g()) {
            this.H.e().i();
            this.H.f().x(this.G.C, z);
        } else if (this.H.c()) {
            io.realm.internal.q qVarF = this.H.f();
            qVarF.b().I(this.G.C, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.H.e().i();
        return this.H.f().O(this.G.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    public void d(long j) {
        if (this.H.g()) {
            return;
        }
        this.H.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    /* JADX INFO: renamed from: e */
    public long getWeight() {
        this.H.e().i();
        return this.H.f().E(this.G.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    public void e0(String str) {
        if (!this.H.g()) {
            this.H.e().i();
            if (str == null) {
                this.H.f().n(this.G.w);
                return;
            } else {
                this.H.f().a(this.G.w, str);
                return;
            }
        }
        if (this.H.c()) {
            io.realm.internal.q qVarF = this.H.f();
            if (str == null) {
                qVarF.b().N(this.G.w, qVarF.T(), true);
            } else {
                qVarF.b().O(this.G.w, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    /* JADX INFO: renamed from: f */
    public String getFacilityCode() {
        this.H.e().i();
        return this.H.f().O(this.G.y);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    /* JADX INFO: renamed from: f0 */
    public boolean getPremierAccess() {
        this.H.e().i();
        return this.H.f().D(this.G.B);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    public void g(String str) {
        if (!this.H.g()) {
            this.H.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            this.H.f().a(this.G.y, str);
            return;
        }
        if (this.H.c()) {
            io.realm.internal.q qVarF = this.H.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            qVarF.b().O(this.G.y, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    /* JADX INFO: renamed from: g0 */
    public String getNote() {
        this.H.e().i();
        return this.H.f().O(this.G.w);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    public void h(long j) {
        if (!this.H.g()) {
            this.H.e().i();
            this.H.f().j(this.G.h, j);
        } else if (this.H.c()) {
            io.realm.internal.q qVarF = this.H.f();
            qVarF.b().M(this.G.h, qVarF.T(), j, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    public void i(String str) {
        if (!this.H.g()) {
            this.H.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            this.H.f().a(this.G.H, str);
            return;
        }
        if (this.H.c()) {
            io.realm.internal.q qVarF = this.H.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            qVarF.b().O(this.G.H, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    /* JADX INFO: renamed from: j */
    public String getTitle() {
        this.H.e().i();
        return this.H.f().O(this.G.H);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    /* JADX INFO: renamed from: k */
    public String getParkTypeValue() {
        this.H.e().i();
        return this.H.f().O(this.G.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    public void l(String str) {
        if (!this.H.g()) {
            this.H.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'parkTypeValue' to null.");
            }
            this.H.f().a(this.G.i, str);
            return;
        }
        if (this.H.c()) {
            io.realm.internal.q qVarF = this.H.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'parkTypeValue' to null.");
            }
            qVarF.b().O(this.G.i, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    /* JADX INFO: renamed from: m */
    public String getLatitude() {
        this.H.e().i();
        return this.H.f().O(this.G.q);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    public void m0(W<RealmString> w) {
        int i = 0;
        if (this.H.g()) {
            if (!this.H.c() || this.H.d().contains("filters")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.H.e();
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
        this.H.e().i();
        OsList osListG = this.H.f().G(this.G.x);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.H.b(z);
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
            this.H.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    /* JADX INFO: renamed from: n */
    public String getLongitude() {
        this.H.e().i();
        return this.H.f().O(this.G.r);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    /* JADX INFO: renamed from: n0 */
    public W<RealmString> getFilters() {
        this.H.e().i();
        W<RealmString> w = this.M;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.H.f().G(this.G.x), this.H.e());
        this.M = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    public void o(String str) {
        if (!this.H.g()) {
            this.H.e().i();
            if (str == null) {
                this.H.f().n(this.G.r);
                return;
            } else {
                this.H.f().a(this.G.r, str);
                return;
            }
        }
        if (this.H.c()) {
            io.realm.internal.q qVarF = this.H.f();
            if (str == null) {
                qVarF.b().N(this.G.r, qVarF.T(), true);
            } else {
                qVarF.b().O(this.G.r, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    /* JADX INFO: renamed from: o0 */
    public boolean getStandbyPass() {
        this.H.e().i();
        return this.H.f().D(this.G.A);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    public void p(String str) {
        if (!this.H.g()) {
            this.H.e().i();
            if (str == null) {
                this.H.f().n(this.G.q);
                return;
            } else {
                this.H.f().a(this.G.q, str);
                return;
            }
        }
        if (this.H.c()) {
            io.realm.internal.q qVarF = this.H.f();
            if (str == null) {
                qVarF.b().N(this.G.q, qVarF.T(), true);
            } else {
                qVarF.b().O(this.G.q, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    public void q(String str) {
        if (!this.H.g()) {
            this.H.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'analyticsName' to null.");
            }
            this.H.f().a(this.G.E, str);
            return;
        }
        if (this.H.c()) {
            io.realm.internal.q qVarF = this.H.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'analyticsName' to null.");
            }
            qVarF.b().O(this.G.E, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    /* JADX INFO: renamed from: q0 */
    public boolean getSouvenirMedal() {
        this.H.e().i();
        return this.H.f().D(this.G.v);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    /* JADX INFO: renamed from: r */
    public String getAnalyticsName() {
        this.H.e().i();
        return this.H.f().O(this.G.E);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    public void r0(boolean z) {
        if (!this.H.g()) {
            this.H.e().i();
            this.H.f().x(this.G.v, z);
        } else if (this.H.c()) {
            io.realm.internal.q qVarF = this.H.f();
            qVarF.b().I(this.G.v, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    /* JADX INFO: renamed from: s */
    public boolean getInsideMap() {
        this.H.e().i();
        return this.H.f().D(this.G.s);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    public void t(boolean z) {
        if (!this.H.g()) {
            this.H.e().i();
            this.H.f().x(this.G.s, z);
        } else if (this.H.c()) {
            io.realm.internal.q qVarF = this.H.f();
            qVarF.b().I(this.G.s, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    /* JADX INFO: renamed from: u0 */
    public String getLocationCode() {
        this.H.e().i();
        return this.H.f().O(this.G.p);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    /* JADX INFO: renamed from: v */
    public int getIconRes() {
        this.H.e().i();
        return (int) this.H.f().E(this.G.I);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.H;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    public void we(SnapPhotoConditionV5 snapPhotoConditionV5) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.H.e();
        if (!this.H.g()) {
            this.H.e().i();
            if (snapPhotoConditionV5 == 0) {
                this.H.f().J(this.G.F);
                return;
            } else {
                this.H.b(snapPhotoConditionV5);
                this.H.f().i(this.G.F, ((io.realm.internal.o) snapPhotoConditionV5).wd().f().T());
                return;
            }
        }
        if (this.H.c()) {
            if (this.H.d().contains("condition")) {
                abstractC1490c0 = snapPhotoConditionV5;
                return;
            }
            if (snapPhotoConditionV5 != 0) {
                boolean zWm = AbstractC1490c0.Wm(snapPhotoConditionV5);
                abstractC1490c0 = snapPhotoConditionV5;
                if (!zWm) {
                    abstractC1490c0 = (SnapPhotoConditionV5) m.b1(snapPhotoConditionV5, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.H.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.G.F);
            } else {
                this.H.b(abstractC1490c0);
                qVarF.b().L(this.G.F, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    public void x(int i) {
        if (!this.H.g()) {
            this.H.e().i();
            this.H.f().j(this.G.J, i);
        } else if (this.H.c()) {
            io.realm.internal.q qVarF = this.H.f();
            qVarF.b().M(this.G.J, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    /* JADX INFO: renamed from: x0 */
    public boolean getDummyFacility() {
        this.H.e().i();
        return this.H.f().D(this.G.D);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    public void y(int i) {
        if (!this.H.g()) {
            this.H.e().i();
            this.H.f().j(this.G.I, i);
        } else if (this.H.c()) {
            io.realm.internal.q qVarF = this.H.f();
            qVarF.b().M(this.G.I, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    public void y0(boolean z) {
        if (!this.H.g()) {
            this.H.e().i();
            this.H.f().x(this.G.D, z);
        } else if (this.H.c()) {
            io.realm.internal.q qVarF = this.H.f();
            qVarF.b().I(this.G.D, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    public void z(String str) {
        if (!this.H.g()) {
            this.H.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'mapId' to null.");
            }
            this.H.f().a(this.G.G, str);
            return;
        }
        if (this.H.c()) {
            io.realm.internal.q qVarF = this.H.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'mapId' to null.");
            }
            qVarF.b().O(this.G.G, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto, io.realm.Y3
    public void z0(W<Tag> w) {
        int i = 0;
        if (this.H.g()) {
            if (!this.H.c() || this.H.d().contains("tags")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.H.e();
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
        this.H.e().i();
        OsList osListG = this.H.f().G(this.G.n);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (Tag) w.get(i);
                this.H.b(z);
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
            this.H.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }
}
