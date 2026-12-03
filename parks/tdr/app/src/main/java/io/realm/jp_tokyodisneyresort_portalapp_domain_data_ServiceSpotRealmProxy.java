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
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpotType;
import jp.tokyodisneyresort.portalapp.domain.data.Tag;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy extends ServiceSpot implements io.realm.internal.o, N3 {
    private static final OsObjectSchemaInfo R = rn();
    private a K;
    private J<ServiceSpot> L;
    private W<Announcement> M;
    private W<Tag> N;
    private W<Accessibility> O;
    private W<RealmString> P;
    private W<RealmString> Q;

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
            super(36);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("ServiceSpot");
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
            this.H = a("serviceSpotType", "serviceSpotType", osObjectSchemaInfoB);
            this.I = a("parkOutArea", "parkOutArea", osObjectSchemaInfoB);
            this.J = a("analyticsName", "analyticsName", osObjectSchemaInfoB);
            this.K = a("mapId", "mapId", osObjectSchemaInfoB);
            this.L = a("iconRes", "iconRes", osObjectSchemaInfoB);
            this.M = a("selectedIconRes", "selectedIconRes", osObjectSchemaInfoB);
            this.N = a("title", "title", osObjectSchemaInfoB);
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
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy() {
        this.L.k();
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
    /* JADX WARN: Code duplicated, block: B:59:0x0284  */
    /* JADX WARN: Code duplicated, block: B:61:0x0293  */
    /* JADX WARN: Code duplicated, block: B:62:0x0297  */
    /* JADX WARN: Code duplicated, block: B:66:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:67:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:69:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:70:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:73:0x02db  */
    /* JADX WARN: Code duplicated, block: B:75:0x02df  */
    /* JADX WARN: Code duplicated, block: B:77:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:79:0x02eb  */
    public static ServiceSpot nn(M m, a aVar, ServiceSpot serviceSpot, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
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
        ServiceSpotType serviceSpotType;
        ServiceSpotType serviceSpotType2;
        ParkOutArea parkOutArea;
        ParkOutArea parkOutArea2;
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
        io.realm.internal.o oVar = map.get(serviceSpot);
        if (oVar != null) {
            return (ServiceSpot) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(ServiceSpot.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(serviceSpot.getId()));
        osObjectBuilder.n1(aVar.f, serviceSpot.getName());
        osObjectBuilder.n1(aVar.g, serviceSpot.getNameKana());
        osObjectBuilder.i1(aVar.h, Long.valueOf(serviceSpot.getWeight()));
        osObjectBuilder.n1(aVar.i, serviceSpot.getParkTypeValue());
        osObjectBuilder.n1(aVar.l, serviceSpot.getSponsor());
        osObjectBuilder.n1(aVar.m, serviceSpot.getOverview());
        osObjectBuilder.n1(aVar.p, serviceSpot.getLocationCode());
        osObjectBuilder.n1(aVar.q, serviceSpot.getLatitude());
        osObjectBuilder.n1(aVar.r, serviceSpot.getLongitude());
        osObjectBuilder.b1(aVar.s, Boolean.valueOf(serviceSpot.getInsideMap()));
        osObjectBuilder.n1(aVar.u, serviceSpot.getThumbnail());
        osObjectBuilder.b1(aVar.v, Boolean.valueOf(serviceSpot.getSouvenirMedal()));
        osObjectBuilder.n1(aVar.w, serviceSpot.getNote());
        osObjectBuilder.n1(aVar.y, serviceSpot.getFacilityCode());
        osObjectBuilder.b1(aVar.z, serviceSpot.getPhotoMapFlg());
        osObjectBuilder.b1(aVar.A, Boolean.valueOf(serviceSpot.getStandbyPass()));
        osObjectBuilder.b1(aVar.B, Boolean.valueOf(serviceSpot.getPremierAccess()));
        osObjectBuilder.b1(aVar.C, Boolean.valueOf(serviceSpot.getEntryRequest()));
        osObjectBuilder.b1(aVar.D, Boolean.valueOf(serviceSpot.getDummyFacility()));
        osObjectBuilder.n1(aVar.E, serviceSpot.getOnlineReservationTypeValue());
        osObjectBuilder.n1(aVar.F, serviceSpot.getFacilityCodeForReservation());
        osObjectBuilder.b1(aVar.G, Boolean.valueOf(serviceSpot.getReservation()));
        osObjectBuilder.n1(aVar.J, serviceSpot.getAnalyticsName());
        osObjectBuilder.n1(aVar.K, serviceSpot.getMapId());
        osObjectBuilder.h1(aVar.L, Integer.valueOf(serviceSpot.getIconRes()));
        osObjectBuilder.h1(aVar.M, Integer.valueOf(serviceSpot.getSelectedIconRes()));
        osObjectBuilder.n1(aVar.N, serviceSpot.getTitle());
        jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy jp_tokyodisneyresort_portalapp_domain_data_servicespotrealmproxyXn = xn(m, osObjectBuilder.o1());
        map.put(serviceSpot, jp_tokyodisneyresort_portalapp_domain_data_servicespotrealmproxyXn);
        Area area = serviceSpot.getArea();
        if (area != null) {
            Area area2 = (Area) map.get(area);
            if (area2 != null) {
                jp_tokyodisneyresort_portalapp_domain_data_servicespotrealmproxyXn.P(area2);
            } else {
                m2 = m;
                z2 = z;
                Map map3 = map;
                set2 = set;
                jp_tokyodisneyresort_portalapp_domain_data_servicespotrealmproxyXn.P(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.a) m.Y().h(Area.class), area, z2, map3, set2));
                map2 = map3;
            }
            announcements = serviceSpot.getAnnouncements();
            if (announcements != null) {
                announcements2 = jp_tokyodisneyresort_portalapp_domain_data_servicespotrealmproxyXn.getAnnouncements();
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
            tags = serviceSpot.getTags();
            if (tags != null) {
                tags2 = jp_tokyodisneyresort_portalapp_domain_data_servicespotrealmproxyXn.getTags();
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
            accessibilities = serviceSpot.getAccessibilities();
            if (accessibilities != null) {
                accessibilities2 = jp_tokyodisneyresort_portalapp_domain_data_servicespotrealmproxyXn.getAccessibilities();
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
            images = serviceSpot.getImages();
            if (images != null) {
                images2 = jp_tokyodisneyresort_portalapp_domain_data_servicespotrealmproxyXn.getImages();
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
            filters = serviceSpot.getFilters();
            if (filters != null) {
                filters2 = jp_tokyodisneyresort_portalapp_domain_data_servicespotrealmproxyXn.getFilters();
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
            serviceSpotType = serviceSpot.getServiceSpotType();
            if (serviceSpotType == null) {
                jp_tokyodisneyresort_portalapp_domain_data_servicespotrealmproxyXn.Ef(null);
            } else {
                serviceSpotType2 = (ServiceSpotType) map2.get(serviceSpotType);
                if (serviceSpotType2 != null) {
                    jp_tokyodisneyresort_portalapp_domain_data_servicespotrealmproxyXn.Ef(serviceSpotType2);
                } else {
                    jp_tokyodisneyresort_portalapp_domain_data_servicespotrealmproxyXn.Ef(jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotTypeRealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotTypeRealmProxy.a) m2.Y().h(ServiceSpotType.class), serviceSpotType, z2, map2, set2));
                }
            }
            parkOutArea = serviceSpot.getParkOutArea();
            if (parkOutArea == null) {
                jp_tokyodisneyresort_portalapp_domain_data_servicespotrealmproxyXn.q3(null);
                return jp_tokyodisneyresort_portalapp_domain_data_servicespotrealmproxyXn;
            }
            parkOutArea2 = (ParkOutArea) map2.get(parkOutArea);
            if (parkOutArea2 != null) {
                jp_tokyodisneyresort_portalapp_domain_data_servicespotrealmproxyXn.q3(parkOutArea2);
                return jp_tokyodisneyresort_portalapp_domain_data_servicespotrealmproxyXn;
            }
            jp_tokyodisneyresort_portalapp_domain_data_servicespotrealmproxyXn.q3(jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.a) m2.Y().h(ParkOutArea.class), parkOutArea, z2, map2, set2));
            return jp_tokyodisneyresort_portalapp_domain_data_servicespotrealmproxyXn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_servicespotrealmproxyXn.P(null);
        m2 = m;
        z2 = z;
        map2 = map;
        set2 = set;
        announcements = serviceSpot.getAnnouncements();
        if (announcements != null) {
            announcements2 = jp_tokyodisneyresort_portalapp_domain_data_servicespotrealmproxyXn.getAnnouncements();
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
        tags = serviceSpot.getTags();
        if (tags != null) {
            tags2 = jp_tokyodisneyresort_portalapp_domain_data_servicespotrealmproxyXn.getTags();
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
        accessibilities = serviceSpot.getAccessibilities();
        if (accessibilities != null) {
            accessibilities2 = jp_tokyodisneyresort_portalapp_domain_data_servicespotrealmproxyXn.getAccessibilities();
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
        images = serviceSpot.getImages();
        if (images != null) {
            images2 = jp_tokyodisneyresort_portalapp_domain_data_servicespotrealmproxyXn.getImages();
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
        filters = serviceSpot.getFilters();
        if (filters != null) {
            filters2 = jp_tokyodisneyresort_portalapp_domain_data_servicespotrealmproxyXn.getFilters();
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
        serviceSpotType = serviceSpot.getServiceSpotType();
        if (serviceSpotType == null) {
            jp_tokyodisneyresort_portalapp_domain_data_servicespotrealmproxyXn.Ef(null);
        } else {
            serviceSpotType2 = (ServiceSpotType) map2.get(serviceSpotType);
            if (serviceSpotType2 != null) {
                jp_tokyodisneyresort_portalapp_domain_data_servicespotrealmproxyXn.Ef(serviceSpotType2);
            } else {
                jp_tokyodisneyresort_portalapp_domain_data_servicespotrealmproxyXn.Ef(jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotTypeRealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotTypeRealmProxy.a) m2.Y().h(ServiceSpotType.class), serviceSpotType, z2, map2, set2));
            }
        }
        parkOutArea = serviceSpot.getParkOutArea();
        if (parkOutArea == null) {
            jp_tokyodisneyresort_portalapp_domain_data_servicespotrealmproxyXn.q3(null);
            return jp_tokyodisneyresort_portalapp_domain_data_servicespotrealmproxyXn;
        }
        parkOutArea2 = (ParkOutArea) map2.get(parkOutArea);
        if (parkOutArea2 != null) {
            jp_tokyodisneyresort_portalapp_domain_data_servicespotrealmproxyXn.q3(parkOutArea2);
            return jp_tokyodisneyresort_portalapp_domain_data_servicespotrealmproxyXn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_servicespotrealmproxyXn.q3(jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.a) m2.Y().h(ParkOutArea.class), parkOutArea, z2, map2, set2));
        return jp_tokyodisneyresort_portalapp_domain_data_servicespotrealmproxyXn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ServiceSpot on(M m, a aVar, ServiceSpot serviceSpot, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((serviceSpot instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(serviceSpot)) {
            io.realm.internal.o oVar = (io.realm.internal.o) serviceSpot;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return serviceSpot;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(serviceSpot);
        if (oVar2 != null) {
            return (ServiceSpot) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy jp_tokyodisneyresort_portalapp_domain_data_servicespotrealmproxy = null;
        if (z) {
            Table tableN1 = m.n1(ServiceSpot.class);
            long jG = tableN1.g(aVar.e, serviceSpot.getId());
            if (jG == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jG), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_servicespotrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy();
                    map.put(serviceSpot, jp_tokyodisneyresort_portalapp_domain_data_servicespotrealmproxy);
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
        return z2 ? yn(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_servicespotrealmproxy, serviceSpot, map, set) : nn(m, aVar, serviceSpot, z, map, set);
    }

    public static a pn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ServiceSpot qn(ServiceSpot serviceSpot, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        ServiceSpot serviceSpot2;
        if (i > i2 || serviceSpot == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(serviceSpot);
        if (aVar == null) {
            serviceSpot2 = new ServiceSpot();
            map.put(serviceSpot, new io.realm.internal.o.a<>(i, serviceSpot2));
        } else {
            if (i >= aVar.a) {
                return (ServiceSpot) aVar.b;
            }
            ServiceSpot serviceSpot3 = (ServiceSpot) aVar.b;
            aVar.a = i;
            serviceSpot2 = serviceSpot3;
        }
        serviceSpot2.d(serviceSpot.getId());
        serviceSpot2.b(serviceSpot.getName());
        serviceSpot2.R(serviceSpot.getNameKana());
        serviceSpot2.h(serviceSpot.getWeight());
        serviceSpot2.l(serviceSpot.getParkTypeValue());
        int i3 = i + 1;
        serviceSpot2.P(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.en(serviceSpot.getArea(), i3, i2, map));
        if (i == i2) {
            serviceSpot2.D0(null);
        } else {
            W<Announcement> announcements = serviceSpot.getAnnouncements();
            W<Announcement> w = new W<>();
            serviceSpot2.D0(w);
            int size = announcements.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.dn(announcements.get(i4), i3, i2, map));
            }
        }
        serviceSpot2.X(serviceSpot.getSponsor());
        serviceSpot2.J0(serviceSpot.getOverview());
        if (i == i2) {
            serviceSpot2.z0(null);
        } else {
            W<Tag> tags = serviceSpot.getTags();
            W<Tag> w2 = new W<>();
            serviceSpot2.z0(w2);
            int size2 = tags.size();
            for (int i9 = 0; i9 < size2; i9++) {
                w2.add(jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.cn(tags.get(i9), i3, i2, map));
            }
        }
        if (i == i2) {
            serviceSpot2.L0(null);
        } else {
            W<Accessibility> accessibilities = serviceSpot.getAccessibilities();
            W<Accessibility> w3 = new W<>();
            serviceSpot2.L0(w3);
            int size3 = accessibilities.size();
            for (int i10 = 0; i10 < size3; i10++) {
                w3.add(jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.dn(accessibilities.get(i10), i3, i2, map));
            }
        }
        serviceSpot2.M0(serviceSpot.getLocationCode());
        serviceSpot2.p(serviceSpot.getLatitude());
        serviceSpot2.o(serviceSpot.getLongitude());
        serviceSpot2.t(serviceSpot.getInsideMap());
        if (i == i2) {
            serviceSpot2.U(null);
        } else {
            W<RealmString> images = serviceSpot.getImages();
            W<RealmString> w8 = new W<>();
            serviceSpot2.U(w8);
            int size4 = images.size();
            for (int i11 = 0; i11 < size4; i11++) {
                w8.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(images.get(i11), i3, i2, map));
            }
        }
        serviceSpot2.S(serviceSpot.getThumbnail());
        serviceSpot2.r0(serviceSpot.getSouvenirMedal());
        serviceSpot2.e0(serviceSpot.getNote());
        if (i == i2) {
            serviceSpot2.m0(null);
        } else {
            W<RealmString> filters = serviceSpot.getFilters();
            W<RealmString> w9 = new W<>();
            serviceSpot2.m0(w9);
            int size5 = filters.size();
            for (int i12 = 0; i12 < size5; i12++) {
                w9.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(filters.get(i12), i3, i2, map));
            }
        }
        serviceSpot2.g(serviceSpot.getFacilityCode());
        serviceSpot2.T0(serviceSpot.getPhotoMapFlg());
        serviceSpot2.S0(serviceSpot.getStandbyPass());
        serviceSpot2.I0(serviceSpot.getPremierAccess());
        serviceSpot2.b0(serviceSpot.getEntryRequest());
        serviceSpot2.y0(serviceSpot.getDummyFacility());
        serviceSpot2.B2(serviceSpot.getOnlineReservationTypeValue());
        serviceSpot2.J2(serviceSpot.getFacilityCodeForReservation());
        serviceSpot2.N2(serviceSpot.getReservation());
        serviceSpot2.Ef(jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotTypeRealmProxy.en(serviceSpot.getServiceSpotType(), i3, i2, map));
        serviceSpot2.q3(jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.dn(serviceSpot.getParkOutArea(), i3, i2, map));
        serviceSpot2.q(serviceSpot.getAnalyticsName());
        serviceSpot2.z(serviceSpot.getMapId());
        serviceSpot2.y(serviceSpot.getIconRes());
        serviceSpot2.x(serviceSpot.getSelectedIconRes());
        serviceSpot2.i(serviceSpot.getTitle());
        return serviceSpot2;
    }

    private static OsObjectSchemaInfo rn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "ServiceSpot", false, 36, 0);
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
        bVar.a("", "serviceSpotType", realmFieldType3, "ServiceSpotType");
        bVar.a("", "parkOutArea", realmFieldType3, "ParkOutArea");
        bVar.b("", "analyticsName", realmFieldType2, false, false, true);
        bVar.b("", "mapId", realmFieldType2, false, false, true);
        bVar.b("", "iconRes", realmFieldType, false, false, true);
        bVar.b("", "selectedIconRes", realmFieldType, false, false, true);
        bVar.b("", "title", realmFieldType2, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo sn() {
        return R;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long tn(M m, ServiceSpot serviceSpot, Map<Z, Long> map) {
        if ((serviceSpot instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(serviceSpot)) {
            io.realm.internal.o oVar = (io.realm.internal.o) serviceSpot;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(ServiceSpot.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ServiceSpot.class);
        long j = aVar.e;
        Long lValueOf = Long.valueOf(serviceSpot.getId());
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, serviceSpot.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(serviceSpot.getId()));
        } else {
            Table.Q(lValueOf);
        }
        map.put(serviceSpot, Long.valueOf(jNativeFindFirstInt));
        String name = serviceSpot.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        }
        String nameKana = serviceSpot.getNameKana();
        if (nameKana != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
        }
        Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, serviceSpot.getWeight(), false);
        String parkTypeValue = serviceSpot.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, parkTypeValue, false);
        }
        Area area = serviceSpot.getArea();
        if (area != null) {
            Long lValueOf2 = map.get(area);
            if (lValueOf2 == null) {
                lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.hn(m, area, map));
            }
            Table.nativeSetLink(nativePtr, aVar.j, jNativeFindFirstInt, lValueOf2.longValue(), false);
        }
        W<Announcement> announcements = serviceSpot.getAnnouncements();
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
        String sponsor = serviceSpot.getSponsor();
        if (sponsor != null) {
            Table.nativeSetString(nativePtr, aVar.l, jNativeFindFirstInt, sponsor, false);
        }
        String overview = serviceSpot.getOverview();
        if (overview != null) {
            Table.nativeSetString(nativePtr, aVar.m, jNativeFindFirstInt, overview, false);
        }
        W<Tag> tags = serviceSpot.getTags();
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
        W<Accessibility> accessibilities = serviceSpot.getAccessibilities();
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
        String locationCode = serviceSpot.getLocationCode();
        if (locationCode != null) {
            Table.nativeSetString(nativePtr, aVar.p, jNativeFindFirstInt, locationCode, false);
        }
        String latitude = serviceSpot.getLatitude();
        if (latitude != null) {
            Table.nativeSetString(nativePtr, aVar.q, jNativeFindFirstInt, latitude, false);
        }
        String longitude = serviceSpot.getLongitude();
        if (longitude != null) {
            Table.nativeSetString(nativePtr, aVar.r, jNativeFindFirstInt, longitude, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.s, jNativeFindFirstInt, serviceSpot.getInsideMap(), false);
        W<RealmString> images = serviceSpot.getImages();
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
        String thumbnail = serviceSpot.getThumbnail();
        if (thumbnail != null) {
            Table.nativeSetString(nativePtr, aVar.u, jNativeFindFirstInt, thumbnail, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.v, jNativeFindFirstInt, serviceSpot.getSouvenirMedal(), false);
        String note = serviceSpot.getNote();
        if (note != null) {
            Table.nativeSetString(nativePtr, aVar.w, jNativeFindFirstInt, note, false);
        }
        W<RealmString> filters = serviceSpot.getFilters();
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
        String facilityCode = serviceSpot.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.y, jNativeFindFirstInt, facilityCode, false);
        }
        Boolean photoMapFlg = serviceSpot.getPhotoMapFlg();
        if (photoMapFlg != null) {
            Table.nativeSetBoolean(nativePtr, aVar.z, jNativeFindFirstInt, photoMapFlg.booleanValue(), false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.A, jNativeFindFirstInt, serviceSpot.getStandbyPass(), false);
        Table.nativeSetBoolean(nativePtr, aVar.B, jNativeFindFirstInt, serviceSpot.getPremierAccess(), false);
        Table.nativeSetBoolean(nativePtr, aVar.C, jNativeFindFirstInt, serviceSpot.getEntryRequest(), false);
        Table.nativeSetBoolean(nativePtr, aVar.D, jNativeFindFirstInt, serviceSpot.getDummyFacility(), false);
        String onlineReservationTypeValue = serviceSpot.getOnlineReservationTypeValue();
        if (onlineReservationTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.E, jNativeFindFirstInt, onlineReservationTypeValue, false);
        }
        String facilityCodeForReservation = serviceSpot.getFacilityCodeForReservation();
        if (facilityCodeForReservation != null) {
            Table.nativeSetString(nativePtr, aVar.F, jNativeFindFirstInt, facilityCodeForReservation, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.G, jNativeFindFirstInt, serviceSpot.getReservation(), false);
        ServiceSpotType serviceSpotType = serviceSpot.getServiceSpotType();
        if (serviceSpotType != null) {
            Long lValueOf8 = map.get(serviceSpotType);
            if (lValueOf8 == null) {
                lValueOf8 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotTypeRealmProxy.hn(m, serviceSpotType, map));
            }
            Table.nativeSetLink(nativePtr, aVar.H, jNativeFindFirstInt, lValueOf8.longValue(), false);
        }
        ParkOutArea parkOutArea = serviceSpot.getParkOutArea();
        if (parkOutArea != null) {
            Long lValueOf9 = map.get(parkOutArea);
            if (lValueOf9 == null) {
                lValueOf9 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.gn(m, parkOutArea, map));
            }
            Table.nativeSetLink(nativePtr, aVar.I, jNativeFindFirstInt, lValueOf9.longValue(), false);
        }
        String analyticsName = serviceSpot.getAnalyticsName();
        if (analyticsName != null) {
            Table.nativeSetString(nativePtr, aVar.J, jNativeFindFirstInt, analyticsName, false);
        }
        String mapId = serviceSpot.getMapId();
        if (mapId != null) {
            Table.nativeSetString(nativePtr, aVar.K, jNativeFindFirstInt, mapId, false);
        }
        Table.nativeSetLong(nativePtr, aVar.L, jNativeFindFirstInt, serviceSpot.getIconRes(), false);
        Table.nativeSetLong(nativePtr, aVar.M, jNativeFindFirstInt, serviceSpot.getSelectedIconRes(), false);
        String title = serviceSpot.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.N, jNativeFindFirstInt, title, false);
        }
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void un(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(ServiceSpot.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ServiceSpot.class);
        long j = aVar.e;
        while (it.hasNext()) {
            ServiceSpot serviceSpot = (ServiceSpot) it.next();
            if (!map.containsKey(serviceSpot)) {
                if ((serviceSpot instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(serviceSpot)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) serviceSpot;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(serviceSpot, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                Long lValueOf = Long.valueOf(serviceSpot.getId());
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, serviceSpot.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(serviceSpot.getId()));
                } else {
                    Table.Q(lValueOf);
                }
                map.put(serviceSpot, Long.valueOf(jNativeFindFirstInt));
                String name = serviceSpot.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                }
                String nameKana = serviceSpot.getNameKana();
                if (nameKana != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
                }
                Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, serviceSpot.getWeight(), false);
                String parkTypeValue = serviceSpot.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, parkTypeValue, false);
                }
                Area area = serviceSpot.getArea();
                if (area != null) {
                    Long lValueOf2 = map.get(area);
                    if (lValueOf2 == null) {
                        lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.hn(m, area, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.j, jNativeFindFirstInt, lValueOf2.longValue(), false);
                }
                W<Announcement> announcements = serviceSpot.getAnnouncements();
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
                String sponsor = serviceSpot.getSponsor();
                if (sponsor != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jNativeFindFirstInt, sponsor, false);
                }
                String overview = serviceSpot.getOverview();
                if (overview != null) {
                    Table.nativeSetString(nativePtr, aVar.m, jNativeFindFirstInt, overview, false);
                }
                W<Tag> tags = serviceSpot.getTags();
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
                W<Accessibility> accessibilities = serviceSpot.getAccessibilities();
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
                String locationCode = serviceSpot.getLocationCode();
                if (locationCode != null) {
                    Table.nativeSetString(nativePtr, aVar.p, jNativeFindFirstInt, locationCode, false);
                }
                String latitude = serviceSpot.getLatitude();
                if (latitude != null) {
                    Table.nativeSetString(nativePtr, aVar.q, jNativeFindFirstInt, latitude, false);
                }
                String longitude = serviceSpot.getLongitude();
                if (longitude != null) {
                    Table.nativeSetString(nativePtr, aVar.r, jNativeFindFirstInt, longitude, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.s, jNativeFindFirstInt, serviceSpot.getInsideMap(), false);
                W<RealmString> images = serviceSpot.getImages();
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
                String thumbnail = serviceSpot.getThumbnail();
                if (thumbnail != null) {
                    Table.nativeSetString(nativePtr, aVar.u, jNativeFindFirstInt, thumbnail, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.v, jNativeFindFirstInt, serviceSpot.getSouvenirMedal(), false);
                String note = serviceSpot.getNote();
                if (note != null) {
                    Table.nativeSetString(nativePtr, aVar.w, jNativeFindFirstInt, note, false);
                }
                W<RealmString> filters = serviceSpot.getFilters();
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
                String facilityCode = serviceSpot.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.y, jNativeFindFirstInt, facilityCode, false);
                }
                Boolean photoMapFlg = serviceSpot.getPhotoMapFlg();
                if (photoMapFlg != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.z, jNativeFindFirstInt, photoMapFlg.booleanValue(), false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.A, jNativeFindFirstInt, serviceSpot.getStandbyPass(), false);
                Table.nativeSetBoolean(nativePtr, aVar.B, jNativeFindFirstInt, serviceSpot.getPremierAccess(), false);
                Table.nativeSetBoolean(nativePtr, aVar.C, jNativeFindFirstInt, serviceSpot.getEntryRequest(), false);
                Table.nativeSetBoolean(nativePtr, aVar.D, jNativeFindFirstInt, serviceSpot.getDummyFacility(), false);
                String onlineReservationTypeValue = serviceSpot.getOnlineReservationTypeValue();
                if (onlineReservationTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.E, jNativeFindFirstInt, onlineReservationTypeValue, false);
                }
                String facilityCodeForReservation = serviceSpot.getFacilityCodeForReservation();
                if (facilityCodeForReservation != null) {
                    Table.nativeSetString(nativePtr, aVar.F, jNativeFindFirstInt, facilityCodeForReservation, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.G, jNativeFindFirstInt, serviceSpot.getReservation(), false);
                ServiceSpotType serviceSpotType = serviceSpot.getServiceSpotType();
                if (serviceSpotType != null) {
                    Long lValueOf8 = map.get(serviceSpotType);
                    if (lValueOf8 == null) {
                        lValueOf8 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotTypeRealmProxy.hn(m, serviceSpotType, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.H, jNativeFindFirstInt, lValueOf8.longValue(), false);
                }
                ParkOutArea parkOutArea = serviceSpot.getParkOutArea();
                if (parkOutArea != null) {
                    Long lValueOf9 = map.get(parkOutArea);
                    if (lValueOf9 == null) {
                        lValueOf9 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.gn(m, parkOutArea, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.I, jNativeFindFirstInt, lValueOf9.longValue(), false);
                }
                String analyticsName = serviceSpot.getAnalyticsName();
                if (analyticsName != null) {
                    Table.nativeSetString(nativePtr, aVar.J, jNativeFindFirstInt, analyticsName, false);
                }
                String mapId = serviceSpot.getMapId();
                if (mapId != null) {
                    Table.nativeSetString(nativePtr, aVar.K, jNativeFindFirstInt, mapId, false);
                }
                Table.nativeSetLong(nativePtr, aVar.L, jNativeFindFirstInt, serviceSpot.getIconRes(), false);
                Table.nativeSetLong(nativePtr, aVar.M, jNativeFindFirstInt, serviceSpot.getSelectedIconRes(), false);
                String title = serviceSpot.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.N, jNativeFindFirstInt, title, false);
                }
                j = j2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long vn(M m, ServiceSpot serviceSpot, Map<Z, Long> map) {
        long j;
        long j2;
        long j3;
        long j4;
        long j9;
        long j10;
        if ((serviceSpot instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(serviceSpot)) {
            io.realm.internal.o oVar = (io.realm.internal.o) serviceSpot;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(ServiceSpot.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ServiceSpot.class);
        long j11 = aVar.e;
        serviceSpot.getId();
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j11, serviceSpot.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j11, Long.valueOf(serviceSpot.getId()));
        }
        map.put(serviceSpot, Long.valueOf(jNativeFindFirstInt));
        String name = serviceSpot.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
        }
        String nameKana = serviceSpot.getNameKana();
        if (nameKana != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
        }
        Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, serviceSpot.getWeight(), false);
        String parkTypeValue = serviceSpot.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, parkTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
        }
        Area area = serviceSpot.getArea();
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
        W<Announcement> announcements = serviceSpot.getAnnouncements();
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
        String sponsor = serviceSpot.getSponsor();
        if (sponsor != null) {
            j2 = j;
            Table.nativeSetString(j2, aVar.l, jNativeFindFirstInt, sponsor, false);
        } else {
            j2 = j;
            Table.nativeSetNull(j2, aVar.l, jNativeFindFirstInt, false);
        }
        String overview = serviceSpot.getOverview();
        if (overview != null) {
            Table.nativeSetString(j2, aVar.m, jNativeFindFirstInt, overview, false);
        } else {
            Table.nativeSetNull(j2, aVar.m, jNativeFindFirstInt, false);
        }
        OsList osList2 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.n);
        W<Tag> tags = serviceSpot.getTags();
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
        W<Accessibility> accessibilities = serviceSpot.getAccessibilities();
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
        String locationCode = serviceSpot.getLocationCode();
        if (locationCode != null) {
            j4 = j3;
            Table.nativeSetString(j4, aVar.p, jNativeFindFirstInt, locationCode, false);
        } else {
            j4 = j3;
            Table.nativeSetNull(j4, aVar.p, jNativeFindFirstInt, false);
        }
        String latitude = serviceSpot.getLatitude();
        if (latitude != null) {
            Table.nativeSetString(j4, aVar.q, jNativeFindFirstInt, latitude, false);
        } else {
            Table.nativeSetNull(j4, aVar.q, jNativeFindFirstInt, false);
        }
        String longitude = serviceSpot.getLongitude();
        if (longitude != null) {
            Table.nativeSetString(j4, aVar.r, jNativeFindFirstInt, longitude, false);
        } else {
            Table.nativeSetNull(j4, aVar.r, jNativeFindFirstInt, false);
        }
        Table.nativeSetBoolean(j4, aVar.s, jNativeFindFirstInt, serviceSpot.getInsideMap(), false);
        OsList osList4 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.t);
        W<RealmString> images = serviceSpot.getImages();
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
        String thumbnail = serviceSpot.getThumbnail();
        if (thumbnail != null) {
            j10 = j9;
            Table.nativeSetString(j10, aVar.u, jNativeFindFirstInt, thumbnail, false);
        } else {
            j10 = j9;
            Table.nativeSetNull(j10, aVar.u, jNativeFindFirstInt, false);
        }
        Table.nativeSetBoolean(j10, aVar.v, jNativeFindFirstInt, serviceSpot.getSouvenirMedal(), false);
        String note = serviceSpot.getNote();
        if (note != null) {
            Table.nativeSetString(j10, aVar.w, jNativeFindFirstInt, note, false);
        } else {
            Table.nativeSetNull(j10, aVar.w, jNativeFindFirstInt, false);
        }
        OsList osList5 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.x);
        W<RealmString> filters = serviceSpot.getFilters();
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
        String facilityCode = serviceSpot.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(j10, aVar.y, jNativeFindFirstInt, facilityCode, false);
        } else {
            Table.nativeSetNull(j10, aVar.y, jNativeFindFirstInt, false);
        }
        Boolean photoMapFlg = serviceSpot.getPhotoMapFlg();
        if (photoMapFlg != null) {
            Table.nativeSetBoolean(j10, aVar.z, jNativeFindFirstInt, photoMapFlg.booleanValue(), false);
        } else {
            Table.nativeSetNull(j10, aVar.z, jNativeFindFirstInt, false);
        }
        Table.nativeSetBoolean(j10, aVar.A, jNativeFindFirstInt, serviceSpot.getStandbyPass(), false);
        Table.nativeSetBoolean(j10, aVar.B, jNativeFindFirstInt, serviceSpot.getPremierAccess(), false);
        Table.nativeSetBoolean(j10, aVar.C, jNativeFindFirstInt, serviceSpot.getEntryRequest(), false);
        Table.nativeSetBoolean(j10, aVar.D, jNativeFindFirstInt, serviceSpot.getDummyFacility(), false);
        String onlineReservationTypeValue = serviceSpot.getOnlineReservationTypeValue();
        if (onlineReservationTypeValue != null) {
            Table.nativeSetString(j10, aVar.E, jNativeFindFirstInt, onlineReservationTypeValue, false);
        } else {
            Table.nativeSetNull(j10, aVar.E, jNativeFindFirstInt, false);
        }
        String facilityCodeForReservation = serviceSpot.getFacilityCodeForReservation();
        if (facilityCodeForReservation != null) {
            Table.nativeSetString(j10, aVar.F, jNativeFindFirstInt, facilityCodeForReservation, false);
        } else {
            Table.nativeSetNull(j10, aVar.F, jNativeFindFirstInt, false);
        }
        Table.nativeSetBoolean(j10, aVar.G, jNativeFindFirstInt, serviceSpot.getReservation(), false);
        ServiceSpotType serviceSpotType = serviceSpot.getServiceSpotType();
        if (serviceSpotType != null) {
            Long lValueOf12 = map.get(serviceSpotType);
            if (lValueOf12 == null) {
                lValueOf12 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotTypeRealmProxy.jn(m, serviceSpotType, map));
            }
            Table.nativeSetLink(j10, aVar.H, jNativeFindFirstInt, lValueOf12.longValue(), false);
        } else {
            Table.nativeNullifyLink(j10, aVar.H, jNativeFindFirstInt);
        }
        ParkOutArea parkOutArea = serviceSpot.getParkOutArea();
        if (parkOutArea != null) {
            Long lValueOf13 = map.get(parkOutArea);
            if (lValueOf13 == null) {
                lValueOf13 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.in(m, parkOutArea, map));
            }
            Table.nativeSetLink(j10, aVar.I, jNativeFindFirstInt, lValueOf13.longValue(), false);
        } else {
            Table.nativeNullifyLink(j10, aVar.I, jNativeFindFirstInt);
        }
        String analyticsName = serviceSpot.getAnalyticsName();
        if (analyticsName != null) {
            Table.nativeSetString(j10, aVar.J, jNativeFindFirstInt, analyticsName, false);
        } else {
            Table.nativeSetNull(j10, aVar.J, jNativeFindFirstInt, false);
        }
        String mapId = serviceSpot.getMapId();
        if (mapId != null) {
            Table.nativeSetString(j10, aVar.K, jNativeFindFirstInt, mapId, false);
        } else {
            Table.nativeSetNull(j10, aVar.K, jNativeFindFirstInt, false);
        }
        Table.nativeSetLong(j10, aVar.L, jNativeFindFirstInt, serviceSpot.getIconRes(), false);
        Table.nativeSetLong(j10, aVar.M, jNativeFindFirstInt, serviceSpot.getSelectedIconRes(), false);
        String title = serviceSpot.getTitle();
        if (title != null) {
            Table.nativeSetString(j10, aVar.N, jNativeFindFirstInt, title, false);
            return jNativeFindFirstInt;
        }
        Table.nativeSetNull(j10, aVar.N, jNativeFindFirstInt, false);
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
        Table tableN1 = m.n1(ServiceSpot.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ServiceSpot.class);
        long j20 = aVar.e;
        while (it.hasNext()) {
            ServiceSpot serviceSpot = (ServiceSpot) it.next();
            if (!map.containsKey(serviceSpot)) {
                if ((serviceSpot instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(serviceSpot)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) serviceSpot;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(serviceSpot, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                serviceSpot.getId();
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j20, serviceSpot.getId());
                long j21 = j20;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j21, Long.valueOf(serviceSpot.getId()));
                }
                map.put(serviceSpot, Long.valueOf(jNativeFindFirstInt));
                String name = serviceSpot.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
                }
                String nameKana = serviceSpot.getNameKana();
                if (nameKana != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
                }
                Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, serviceSpot.getWeight(), false);
                String parkTypeValue = serviceSpot.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, parkTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
                }
                Area area = serviceSpot.getArea();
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
                W<Announcement> announcements = serviceSpot.getAnnouncements();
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
                String sponsor = serviceSpot.getSponsor();
                if (sponsor != null) {
                    j3 = j;
                    j4 = j2;
                    Table.nativeSetString(j3, aVar.l, j4, sponsor, false);
                } else {
                    j3 = j;
                    j4 = j2;
                    Table.nativeSetNull(j3, aVar.l, j4, false);
                }
                String overview = serviceSpot.getOverview();
                if (overview != null) {
                    Table.nativeSetString(j3, aVar.m, j4, overview, false);
                } else {
                    Table.nativeSetNull(j3, aVar.m, j4, false);
                }
                OsList osList2 = new OsList(tableN1.v(j4), aVar.n);
                W<Tag> tags = serviceSpot.getTags();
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
                W<Accessibility> accessibilities = serviceSpot.getAccessibilities();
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
                String locationCode = serviceSpot.getLocationCode();
                if (locationCode != null) {
                    j11 = j9;
                    j12 = j10;
                    Table.nativeSetString(j11, aVar.p, j12, locationCode, false);
                } else {
                    j11 = j9;
                    j12 = j10;
                    Table.nativeSetNull(j11, aVar.p, j12, false);
                }
                String latitude = serviceSpot.getLatitude();
                if (latitude != null) {
                    Table.nativeSetString(j11, aVar.q, j12, latitude, false);
                } else {
                    Table.nativeSetNull(j11, aVar.q, j12, false);
                }
                String longitude = serviceSpot.getLongitude();
                if (longitude != null) {
                    Table.nativeSetString(j11, aVar.r, j12, longitude, false);
                } else {
                    Table.nativeSetNull(j11, aVar.r, j12, false);
                }
                Table.nativeSetBoolean(j11, aVar.s, j12, serviceSpot.getInsideMap(), false);
                OsList osList4 = new OsList(tableN1.v(j12), aVar.t);
                W<RealmString> images = serviceSpot.getImages();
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
                String thumbnail = serviceSpot.getThumbnail();
                if (thumbnail != null) {
                    j15 = j13;
                    j16 = j14;
                    Table.nativeSetString(j15, aVar.u, j16, thumbnail, false);
                } else {
                    j15 = j13;
                    j16 = j14;
                    Table.nativeSetNull(j15, aVar.u, j16, false);
                }
                Table.nativeSetBoolean(j15, aVar.v, j16, serviceSpot.getSouvenirMedal(), false);
                String note = serviceSpot.getNote();
                if (note != null) {
                    Table.nativeSetString(j15, aVar.w, j16, note, false);
                } else {
                    Table.nativeSetNull(j15, aVar.w, j16, false);
                }
                OsList osList5 = new OsList(tableN1.v(j16), aVar.x);
                W<RealmString> filters = serviceSpot.getFilters();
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
                String facilityCode = serviceSpot.getFacilityCode();
                if (facilityCode != null) {
                    nativePtr = j17;
                    j19 = j18;
                    Table.nativeSetString(nativePtr, aVar.y, j19, facilityCode, false);
                } else {
                    nativePtr = j17;
                    j19 = j18;
                    Table.nativeSetNull(nativePtr, aVar.y, j19, false);
                }
                Boolean photoMapFlg = serviceSpot.getPhotoMapFlg();
                if (photoMapFlg != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.z, j19, photoMapFlg.booleanValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.z, j19, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.A, j19, serviceSpot.getStandbyPass(), false);
                Table.nativeSetBoolean(nativePtr, aVar.B, j19, serviceSpot.getPremierAccess(), false);
                Table.nativeSetBoolean(nativePtr, aVar.C, j19, serviceSpot.getEntryRequest(), false);
                Table.nativeSetBoolean(nativePtr, aVar.D, j19, serviceSpot.getDummyFacility(), false);
                String onlineReservationTypeValue = serviceSpot.getOnlineReservationTypeValue();
                if (onlineReservationTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.E, j19, onlineReservationTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.E, j19, false);
                }
                String facilityCodeForReservation = serviceSpot.getFacilityCodeForReservation();
                if (facilityCodeForReservation != null) {
                    Table.nativeSetString(nativePtr, aVar.F, j19, facilityCodeForReservation, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.F, j19, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.G, j19, serviceSpot.getReservation(), false);
                ServiceSpotType serviceSpotType = serviceSpot.getServiceSpotType();
                if (serviceSpotType != null) {
                    Long lValueOf12 = map.get(serviceSpotType);
                    if (lValueOf12 == null) {
                        lValueOf12 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotTypeRealmProxy.jn(m, serviceSpotType, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.H, j19, lValueOf12.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.H, j19);
                }
                ParkOutArea parkOutArea = serviceSpot.getParkOutArea();
                if (parkOutArea != null) {
                    Long lValueOf13 = map.get(parkOutArea);
                    if (lValueOf13 == null) {
                        lValueOf13 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.in(m, parkOutArea, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.I, j19, lValueOf13.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.I, j19);
                }
                String analyticsName = serviceSpot.getAnalyticsName();
                if (analyticsName != null) {
                    Table.nativeSetString(nativePtr, aVar.J, j19, analyticsName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.J, j19, false);
                }
                String mapId = serviceSpot.getMapId();
                if (mapId != null) {
                    Table.nativeSetString(nativePtr, aVar.K, j19, mapId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.K, j19, false);
                }
                Table.nativeSetLong(nativePtr, aVar.L, j19, serviceSpot.getIconRes(), false);
                Table.nativeSetLong(nativePtr, aVar.M, j19, serviceSpot.getSelectedIconRes(), false);
                String title = serviceSpot.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.N, j19, title, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.N, j19, false);
                }
                j20 = j21;
                tableN1 = table;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy xn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(ServiceSpot.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy jp_tokyodisneyresort_portalapp_domain_data_servicespotrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_servicespotrealmproxy;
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
    /* JADX WARN: Code duplicated, block: B:72:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:73:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:75:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:76:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:79:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:80:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:82:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:83:0x02ff  */
    static ServiceSpot yn(M m, a aVar, ServiceSpot serviceSpot, ServiceSpot serviceSpot2, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        W<Announcement> announcements;
        int i;
        W<Tag> tags;
        W<Accessibility> accessibilities;
        W<RealmString> images;
        W<RealmString> filters;
        ServiceSpotType serviceSpotType;
        ServiceSpotType serviceSpotType2;
        ParkOutArea parkOutArea;
        ParkOutArea parkOutArea2;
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
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(ServiceSpot.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(serviceSpot2.getId()));
        osObjectBuilder.n1(aVar.f, serviceSpot2.getName());
        osObjectBuilder.n1(aVar.g, serviceSpot2.getNameKana());
        osObjectBuilder.i1(aVar.h, Long.valueOf(serviceSpot2.getWeight()));
        osObjectBuilder.n1(aVar.i, serviceSpot2.getParkTypeValue());
        Area area = serviceSpot2.getArea();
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
            announcements = serviceSpot2.getAnnouncements();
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
            osObjectBuilder.n1(aVar.l, serviceSpot2.getSponsor());
            osObjectBuilder.n1(aVar.m, serviceSpot2.getOverview());
            tags = serviceSpot2.getTags();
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
            accessibilities = serviceSpot2.getAccessibilities();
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
            osObjectBuilder.n1(aVar.p, serviceSpot2.getLocationCode());
            osObjectBuilder.n1(aVar.q, serviceSpot2.getLatitude());
            osObjectBuilder.n1(aVar.r, serviceSpot2.getLongitude());
            osObjectBuilder.b1(aVar.s, Boolean.valueOf(serviceSpot2.getInsideMap()));
            images = serviceSpot2.getImages();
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
            osObjectBuilder.n1(aVar.u, serviceSpot2.getThumbnail());
            osObjectBuilder.b1(aVar.v, Boolean.valueOf(serviceSpot2.getSouvenirMedal()));
            osObjectBuilder.n1(aVar.w, serviceSpot2.getNote());
            filters = serviceSpot2.getFilters();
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
            osObjectBuilder.n1(aVar.y, serviceSpot2.getFacilityCode());
            osObjectBuilder.b1(aVar.z, serviceSpot2.getPhotoMapFlg());
            osObjectBuilder.b1(aVar.A, Boolean.valueOf(serviceSpot2.getStandbyPass()));
            osObjectBuilder.b1(aVar.B, Boolean.valueOf(serviceSpot2.getPremierAccess()));
            osObjectBuilder.b1(aVar.C, Boolean.valueOf(serviceSpot2.getEntryRequest()));
            osObjectBuilder.b1(aVar.D, Boolean.valueOf(serviceSpot2.getDummyFacility()));
            osObjectBuilder.n1(aVar.E, serviceSpot2.getOnlineReservationTypeValue());
            osObjectBuilder.n1(aVar.F, serviceSpot2.getFacilityCodeForReservation());
            osObjectBuilder.b1(aVar.G, Boolean.valueOf(serviceSpot2.getReservation()));
            serviceSpotType = serviceSpot2.getServiceSpotType();
            if (serviceSpotType == null) {
                osObjectBuilder.k1(aVar.H);
            } else {
                serviceSpotType2 = (ServiceSpotType) map2.get(serviceSpotType);
                if (serviceSpotType2 != null) {
                    osObjectBuilder.l1(aVar.H, serviceSpotType2);
                } else {
                    osObjectBuilder.l1(aVar.H, jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotTypeRealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotTypeRealmProxy.a) m2.Y().h(ServiceSpotType.class), serviceSpotType, true, map2, set2));
                }
            }
            parkOutArea = serviceSpot2.getParkOutArea();
            if (parkOutArea == null) {
                osObjectBuilder.k1(aVar.I);
            } else {
                parkOutArea2 = (ParkOutArea) map2.get(parkOutArea);
                if (parkOutArea2 != null) {
                    osObjectBuilder.l1(aVar.I, parkOutArea2);
                } else {
                    osObjectBuilder.l1(aVar.I, jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.a) m2.Y().h(ParkOutArea.class), parkOutArea, true, map2, set2));
                }
            }
            osObjectBuilder.n1(aVar.J, serviceSpot2.getAnalyticsName());
            osObjectBuilder.n1(aVar.K, serviceSpot2.getMapId());
            osObjectBuilder.h1(aVar.L, Integer.valueOf(serviceSpot2.getIconRes()));
            osObjectBuilder.h1(aVar.M, Integer.valueOf(serviceSpot2.getSelectedIconRes()));
            osObjectBuilder.n1(aVar.N, serviceSpot2.getTitle());
            osObjectBuilder.p1();
            return serviceSpot;
        }
        osObjectBuilder.k1(aVar.j);
        m2 = m;
        map2 = map;
        set2 = set;
        announcements = serviceSpot2.getAnnouncements();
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
        osObjectBuilder.n1(aVar.l, serviceSpot2.getSponsor());
        osObjectBuilder.n1(aVar.m, serviceSpot2.getOverview());
        tags = serviceSpot2.getTags();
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
        accessibilities = serviceSpot2.getAccessibilities();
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
        osObjectBuilder.n1(aVar.p, serviceSpot2.getLocationCode());
        osObjectBuilder.n1(aVar.q, serviceSpot2.getLatitude());
        osObjectBuilder.n1(aVar.r, serviceSpot2.getLongitude());
        osObjectBuilder.b1(aVar.s, Boolean.valueOf(serviceSpot2.getInsideMap()));
        images = serviceSpot2.getImages();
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
        osObjectBuilder.n1(aVar.u, serviceSpot2.getThumbnail());
        osObjectBuilder.b1(aVar.v, Boolean.valueOf(serviceSpot2.getSouvenirMedal()));
        osObjectBuilder.n1(aVar.w, serviceSpot2.getNote());
        filters = serviceSpot2.getFilters();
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
        osObjectBuilder.n1(aVar.y, serviceSpot2.getFacilityCode());
        osObjectBuilder.b1(aVar.z, serviceSpot2.getPhotoMapFlg());
        osObjectBuilder.b1(aVar.A, Boolean.valueOf(serviceSpot2.getStandbyPass()));
        osObjectBuilder.b1(aVar.B, Boolean.valueOf(serviceSpot2.getPremierAccess()));
        osObjectBuilder.b1(aVar.C, Boolean.valueOf(serviceSpot2.getEntryRequest()));
        osObjectBuilder.b1(aVar.D, Boolean.valueOf(serviceSpot2.getDummyFacility()));
        osObjectBuilder.n1(aVar.E, serviceSpot2.getOnlineReservationTypeValue());
        osObjectBuilder.n1(aVar.F, serviceSpot2.getFacilityCodeForReservation());
        osObjectBuilder.b1(aVar.G, Boolean.valueOf(serviceSpot2.getReservation()));
        serviceSpotType = serviceSpot2.getServiceSpotType();
        if (serviceSpotType == null) {
            osObjectBuilder.k1(aVar.H);
        } else {
            serviceSpotType2 = (ServiceSpotType) map2.get(serviceSpotType);
            if (serviceSpotType2 != null) {
                osObjectBuilder.l1(aVar.H, serviceSpotType2);
            } else {
                osObjectBuilder.l1(aVar.H, jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotTypeRealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotTypeRealmProxy.a) m2.Y().h(ServiceSpotType.class), serviceSpotType, true, map2, set2));
            }
        }
        parkOutArea = serviceSpot2.getParkOutArea();
        if (parkOutArea == null) {
            osObjectBuilder.k1(aVar.I);
        } else {
            parkOutArea2 = (ParkOutArea) map2.get(parkOutArea);
            if (parkOutArea2 != null) {
                osObjectBuilder.l1(aVar.I, parkOutArea2);
            } else {
                osObjectBuilder.l1(aVar.I, jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_ParkOutAreaRealmProxy.a) m2.Y().h(ParkOutArea.class), parkOutArea, true, map2, set2));
            }
        }
        osObjectBuilder.n1(aVar.J, serviceSpot2.getAnalyticsName());
        osObjectBuilder.n1(aVar.K, serviceSpot2.getMapId());
        osObjectBuilder.h1(aVar.L, Integer.valueOf(serviceSpot2.getIconRes()));
        osObjectBuilder.h1(aVar.M, Integer.valueOf(serviceSpot2.getSelectedIconRes()));
        osObjectBuilder.n1(aVar.N, serviceSpot2.getTitle());
        osObjectBuilder.p1();
        return serviceSpot;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    public void B2(String str) {
        if (!this.L.g()) {
            this.L.e().i();
            if (str == null) {
                this.L.f().n(this.K.E);
                return;
            } else {
                this.L.f().a(this.K.E, str);
                return;
            }
        }
        if (this.L.c()) {
            io.realm.internal.q qVarF = this.L.f();
            if (str == null) {
                qVarF.b().N(this.K.E, qVarF.T(), true);
            } else {
                qVarF.b().O(this.K.E, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    /* JADX INFO: renamed from: C */
    public String getMapId() {
        this.L.e().i();
        return this.L.f().O(this.K.K);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    /* JADX INFO: renamed from: C0 */
    public W<Tag> getTags() {
        this.L.e().i();
        W<Tag> w = this.N;
        if (w != null) {
            return w;
        }
        W<Tag> w2 = new W<>(Tag.class, this.L.f().G(this.K.n), this.L.e());
        this.N = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    /* JADX INFO: renamed from: D */
    public int getSelectedIconRes() {
        this.L.e().i();
        return (int) this.L.f().E(this.K.M);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    public void D0(W<Announcement> w) {
        int i = 0;
        if (this.L.g()) {
            if (!this.L.c() || this.L.d().contains("announcements")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.L.e();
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
        this.L.e().i();
        OsList osListG = this.L.f().G(this.K.k);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (Announcement) w.get(i);
                this.L.b(z);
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
            this.L.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    /* JADX INFO: renamed from: De */
    public ServiceSpotType getServiceSpotType() {
        this.L.e().i();
        if (this.L.f().N(this.K.H)) {
            return null;
        }
        return (ServiceSpotType) this.L.e().Q(ServiceSpotType.class, this.L.f().q(this.K.H), false, Collections.EMPTY_LIST);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    public void Ef(ServiceSpotType serviceSpotType) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.L.e();
        if (!this.L.g()) {
            this.L.e().i();
            if (serviceSpotType == 0) {
                this.L.f().J(this.K.H);
                return;
            } else {
                this.L.b(serviceSpotType);
                this.L.f().i(this.K.H, ((io.realm.internal.o) serviceSpotType).wd().f().T());
                return;
            }
        }
        if (this.L.c()) {
            if (this.L.d().contains("serviceSpotType")) {
                abstractC1490c0 = serviceSpotType;
                return;
            }
            if (serviceSpotType != 0) {
                boolean zWm = AbstractC1490c0.Wm(serviceSpotType);
                abstractC1490c0 = serviceSpotType;
                if (!zWm) {
                    abstractC1490c0 = (ServiceSpotType) m.b1(serviceSpotType, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.L.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.K.H);
            } else {
                this.L.b(abstractC1490c0);
                qVarF.b().L(this.K.H, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    /* JADX INFO: renamed from: H0 */
    public String getOverview() {
        this.L.e().i();
        return this.L.f().O(this.K.m);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    public void I0(boolean z) {
        if (!this.L.g()) {
            this.L.e().i();
            this.L.f().x(this.K.B, z);
        } else if (this.L.c()) {
            io.realm.internal.q qVarF = this.L.f();
            qVarF.b().I(this.K.B, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    public void J0(String str) {
        if (!this.L.g()) {
            this.L.e().i();
            if (str == null) {
                this.L.f().n(this.K.m);
                return;
            } else {
                this.L.f().a(this.K.m, str);
                return;
            }
        }
        if (this.L.c()) {
            io.realm.internal.q qVarF = this.L.f();
            if (str == null) {
                qVarF.b().N(this.K.m, qVarF.T(), true);
            } else {
                qVarF.b().O(this.K.m, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    public void J2(String str) {
        if (!this.L.g()) {
            this.L.e().i();
            if (str == null) {
                this.L.f().n(this.K.F);
                return;
            } else {
                this.L.f().a(this.K.F, str);
                return;
            }
        }
        if (this.L.c()) {
            io.realm.internal.q qVarF = this.L.f();
            if (str == null) {
                qVarF.b().N(this.K.F, qVarF.T(), true);
            } else {
                qVarF.b().O(this.K.F, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.L != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.K = (a) dVar.c();
        J<ServiceSpot> j = new J<>(this);
        this.L = j;
        j.m(dVar.e());
        this.L.n(dVar.f());
        this.L.j(dVar.b());
        this.L.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    public void L0(W<Accessibility> w) {
        int i = 0;
        if (this.L.g()) {
            if (!this.L.c() || this.L.d().contains("accessibilities")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.L.e();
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
        this.L.e().i();
        OsList osListG = this.L.f().G(this.K.o);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (Accessibility) w.get(i);
                this.L.b(z);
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
            this.L.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    /* JADX INFO: renamed from: M */
    public Area getArea() {
        this.L.e().i();
        if (this.L.f().N(this.K.j)) {
            return null;
        }
        return (Area) this.L.e().Q(Area.class, this.L.f().q(this.K.j), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    public void M0(String str) {
        if (!this.L.g()) {
            this.L.e().i();
            if (str == null) {
                this.L.f().n(this.K.p);
                return;
            } else {
                this.L.f().a(this.K.p, str);
                return;
            }
        }
        if (this.L.c()) {
            io.realm.internal.q qVarF = this.L.f();
            if (str == null) {
                qVarF.b().N(this.K.p, qVarF.T(), true);
            } else {
                qVarF.b().O(this.K.p, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    /* JADX INFO: renamed from: N0 */
    public W<Accessibility> getAccessibilities() {
        this.L.e().i();
        W<Accessibility> w = this.O;
        if (w != null) {
            return w;
        }
        W<Accessibility> w2 = new W<>(Accessibility.class, this.L.f().G(this.K.o), this.L.e());
        this.O = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    public void N2(boolean z) {
        if (!this.L.g()) {
            this.L.e().i();
            this.L.f().x(this.K.G, z);
        } else if (this.L.c()) {
            io.realm.internal.q qVarF = this.L.f();
            qVarF.b().I(this.K.G, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    /* JADX INFO: renamed from: O */
    public String getThumbnail() {
        this.L.e().i();
        return this.L.f().O(this.K.u);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    /* JADX INFO: renamed from: O0 */
    public Boolean getPhotoMapFlg() {
        this.L.e().i();
        if (this.L.f().k(this.K.z)) {
            return null;
        }
        return Boolean.valueOf(this.L.f().D(this.K.z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    public void P(Area area) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.L.e();
        if (!this.L.g()) {
            this.L.e().i();
            if (area == 0) {
                this.L.f().J(this.K.j);
                return;
            } else {
                this.L.b(area);
                this.L.f().i(this.K.j, ((io.realm.internal.o) area).wd().f().T());
                return;
            }
        }
        if (this.L.c()) {
            if (this.L.d().contains("area")) {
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
            io.realm.internal.q qVarF = this.L.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.K.j);
            } else {
                this.L.b(abstractC1490c0);
                qVarF.b().L(this.K.j, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    /* JADX INFO: renamed from: Q */
    public String getNameKana() {
        this.L.e().i();
        return this.L.f().O(this.K.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    public void R(String str) {
        if (!this.L.g()) {
            this.L.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'nameKana' to null.");
            }
            this.L.f().a(this.K.g, str);
            return;
        }
        if (this.L.c()) {
            io.realm.internal.q qVarF = this.L.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'nameKana' to null.");
            }
            qVarF.b().O(this.K.g, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    /* JADX INFO: renamed from: R0 */
    public W<Announcement> getAnnouncements() {
        this.L.e().i();
        W<Announcement> w = this.M;
        if (w != null) {
            return w;
        }
        W<Announcement> w2 = new W<>(Announcement.class, this.L.f().G(this.K.k), this.L.e());
        this.M = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    public void S(String str) {
        if (!this.L.g()) {
            this.L.e().i();
            if (str == null) {
                this.L.f().n(this.K.u);
                return;
            } else {
                this.L.f().a(this.K.u, str);
                return;
            }
        }
        if (this.L.c()) {
            io.realm.internal.q qVarF = this.L.f();
            if (str == null) {
                qVarF.b().N(this.K.u, qVarF.T(), true);
            } else {
                qVarF.b().O(this.K.u, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    public void S0(boolean z) {
        if (!this.L.g()) {
            this.L.e().i();
            this.L.f().x(this.K.A, z);
        } else if (this.L.c()) {
            io.realm.internal.q qVarF = this.L.f();
            qVarF.b().I(this.K.A, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    /* JADX INFO: renamed from: T */
    public boolean getEntryRequest() {
        this.L.e().i();
        return this.L.f().D(this.K.C);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    public void T0(Boolean bool) {
        if (!this.L.g()) {
            this.L.e().i();
            if (bool == null) {
                this.L.f().n(this.K.z);
                return;
            } else {
                this.L.f().x(this.K.z, bool.booleanValue());
                return;
            }
        }
        if (this.L.c()) {
            io.realm.internal.q qVarF = this.L.f();
            if (bool == null) {
                qVarF.b().N(this.K.z, qVarF.T(), true);
            } else {
                qVarF.b().I(this.K.z, qVarF.T(), bool.booleanValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    public void U(W<RealmString> w) {
        int i = 0;
        if (this.L.g()) {
            if (!this.L.c() || this.L.d().contains("images")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.L.e();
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
        this.L.e().i();
        OsList osListG = this.L.f().G(this.K.t);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.L.b(z);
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
            this.L.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    /* JADX INFO: renamed from: W */
    public String getSponsor() {
        this.L.e().i();
        return this.L.f().O(this.K.l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    public void X(String str) {
        if (!this.L.g()) {
            this.L.e().i();
            if (str == null) {
                this.L.f().n(this.K.l);
                return;
            } else {
                this.L.f().a(this.K.l, str);
                return;
            }
        }
        if (this.L.c()) {
            io.realm.internal.q qVarF = this.L.f();
            if (str == null) {
                qVarF.b().N(this.K.l, qVarF.T(), true);
            } else {
                qVarF.b().O(this.K.l, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    /* JADX INFO: renamed from: Z */
    public W<RealmString> getImages() {
        this.L.e().i();
        W<RealmString> w = this.P;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.L.f().G(this.K.t), this.L.e());
        this.P = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    /* JADX INFO: renamed from: a */
    public long getId() {
        this.L.e().i();
        return this.L.f().E(this.K.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    public void b(String str) {
        if (!this.L.g()) {
            this.L.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            this.L.f().a(this.K.f, str);
            return;
        }
        if (this.L.c()) {
            io.realm.internal.q qVarF = this.L.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            qVarF.b().O(this.K.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    public void b0(boolean z) {
        if (!this.L.g()) {
            this.L.e().i();
            this.L.f().x(this.K.C, z);
        } else if (this.L.c()) {
            io.realm.internal.q qVarF = this.L.f();
            qVarF.b().I(this.K.C, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.L.e().i();
        return this.L.f().O(this.K.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    public void d(long j) {
        if (this.L.g()) {
            return;
        }
        this.L.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    /* JADX INFO: renamed from: e */
    public long getWeight() {
        this.L.e().i();
        return this.L.f().E(this.K.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    public void e0(String str) {
        if (!this.L.g()) {
            this.L.e().i();
            if (str == null) {
                this.L.f().n(this.K.w);
                return;
            } else {
                this.L.f().a(this.K.w, str);
                return;
            }
        }
        if (this.L.c()) {
            io.realm.internal.q qVarF = this.L.f();
            if (str == null) {
                qVarF.b().N(this.K.w, qVarF.T(), true);
            } else {
                qVarF.b().O(this.K.w, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    /* JADX INFO: renamed from: f */
    public String getFacilityCode() {
        this.L.e().i();
        return this.L.f().O(this.K.y);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    /* JADX INFO: renamed from: f0 */
    public boolean getPremierAccess() {
        this.L.e().i();
        return this.L.f().D(this.K.B);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    public void g(String str) {
        if (!this.L.g()) {
            this.L.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            this.L.f().a(this.K.y, str);
            return;
        }
        if (this.L.c()) {
            io.realm.internal.q qVarF = this.L.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            qVarF.b().O(this.K.y, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    /* JADX INFO: renamed from: g0 */
    public String getNote() {
        this.L.e().i();
        return this.L.f().O(this.K.w);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    public void h(long j) {
        if (!this.L.g()) {
            this.L.e().i();
            this.L.f().j(this.K.h, j);
        } else if (this.L.c()) {
            io.realm.internal.q qVarF = this.L.f();
            qVarF.b().M(this.K.h, qVarF.T(), j, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    public void i(String str) {
        if (!this.L.g()) {
            this.L.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            this.L.f().a(this.K.N, str);
            return;
        }
        if (this.L.c()) {
            io.realm.internal.q qVarF = this.L.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            qVarF.b().O(this.K.N, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    /* JADX INFO: renamed from: j */
    public String getTitle() {
        this.L.e().i();
        return this.L.f().O(this.K.N);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    /* JADX INFO: renamed from: k */
    public String getParkTypeValue() {
        this.L.e().i();
        return this.L.f().O(this.K.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    public void l(String str) {
        if (!this.L.g()) {
            this.L.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'parkTypeValue' to null.");
            }
            this.L.f().a(this.K.i, str);
            return;
        }
        if (this.L.c()) {
            io.realm.internal.q qVarF = this.L.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'parkTypeValue' to null.");
            }
            qVarF.b().O(this.K.i, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    /* JADX INFO: renamed from: m */
    public String getLatitude() {
        this.L.e().i();
        return this.L.f().O(this.K.q);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    public void m0(W<RealmString> w) {
        int i = 0;
        if (this.L.g()) {
            if (!this.L.c() || this.L.d().contains("filters")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.L.e();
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
        this.L.e().i();
        OsList osListG = this.L.f().G(this.K.x);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.L.b(z);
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
            this.L.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    /* JADX INFO: renamed from: n */
    public String getLongitude() {
        this.L.e().i();
        return this.L.f().O(this.K.r);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    /* JADX INFO: renamed from: n0 */
    public W<RealmString> getFilters() {
        this.L.e().i();
        W<RealmString> w = this.Q;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.L.f().G(this.K.x), this.L.e());
        this.Q = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    /* JADX INFO: renamed from: n2 */
    public boolean getReservation() {
        this.L.e().i();
        return this.L.f().D(this.K.G);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    public void o(String str) {
        if (!this.L.g()) {
            this.L.e().i();
            if (str == null) {
                this.L.f().n(this.K.r);
                return;
            } else {
                this.L.f().a(this.K.r, str);
                return;
            }
        }
        if (this.L.c()) {
            io.realm.internal.q qVarF = this.L.f();
            if (str == null) {
                qVarF.b().N(this.K.r, qVarF.T(), true);
            } else {
                qVarF.b().O(this.K.r, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    /* JADX INFO: renamed from: o0 */
    public boolean getStandbyPass() {
        this.L.e().i();
        return this.L.f().D(this.K.A);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    public void p(String str) {
        if (!this.L.g()) {
            this.L.e().i();
            if (str == null) {
                this.L.f().n(this.K.q);
                return;
            } else {
                this.L.f().a(this.K.q, str);
                return;
            }
        }
        if (this.L.c()) {
            io.realm.internal.q qVarF = this.L.f();
            if (str == null) {
                qVarF.b().N(this.K.q, qVarF.T(), true);
            } else {
                qVarF.b().O(this.K.q, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    public void q(String str) {
        if (!this.L.g()) {
            this.L.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'analyticsName' to null.");
            }
            this.L.f().a(this.K.J, str);
            return;
        }
        if (this.L.c()) {
            io.realm.internal.q qVarF = this.L.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'analyticsName' to null.");
            }
            qVarF.b().O(this.K.J, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    /* JADX INFO: renamed from: q0 */
    public boolean getSouvenirMedal() {
        this.L.e().i();
        return this.L.f().D(this.K.v);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    public void q3(ParkOutArea parkOutArea) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.L.e();
        if (!this.L.g()) {
            this.L.e().i();
            if (parkOutArea == 0) {
                this.L.f().J(this.K.I);
                return;
            } else {
                this.L.b(parkOutArea);
                this.L.f().i(this.K.I, ((io.realm.internal.o) parkOutArea).wd().f().T());
                return;
            }
        }
        if (this.L.c()) {
            if (this.L.d().contains("parkOutArea")) {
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
            io.realm.internal.q qVarF = this.L.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.K.I);
            } else {
                this.L.b(abstractC1490c0);
                qVarF.b().L(this.K.I, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    /* JADX INFO: renamed from: r */
    public String getAnalyticsName() {
        this.L.e().i();
        return this.L.f().O(this.K.J);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    public void r0(boolean z) {
        if (!this.L.g()) {
            this.L.e().i();
            this.L.f().x(this.K.v, z);
        } else if (this.L.c()) {
            io.realm.internal.q qVarF = this.L.f();
            qVarF.b().I(this.K.v, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    /* JADX INFO: renamed from: s */
    public boolean getInsideMap() {
        this.L.e().i();
        return this.L.f().D(this.K.s);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    public void t(boolean z) {
        if (!this.L.g()) {
            this.L.e().i();
            this.L.f().x(this.K.s, z);
        } else if (this.L.c()) {
            io.realm.internal.q qVarF = this.L.f();
            qVarF.b().I(this.K.s, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    /* JADX INFO: renamed from: u0 */
    public String getLocationCode() {
        this.L.e().i();
        return this.L.f().O(this.K.p);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    /* JADX INFO: renamed from: u2 */
    public String getOnlineReservationTypeValue() {
        this.L.e().i();
        return this.L.f().O(this.K.E);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    /* JADX INFO: renamed from: v */
    public int getIconRes() {
        this.L.e().i();
        return (int) this.L.f().E(this.K.L);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.L;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    public void x(int i) {
        if (!this.L.g()) {
            this.L.e().i();
            this.L.f().j(this.K.M, i);
        } else if (this.L.c()) {
            io.realm.internal.q qVarF = this.L.f();
            qVarF.b().M(this.K.M, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    /* JADX INFO: renamed from: x0 */
    public boolean getDummyFacility() {
        this.L.e().i();
        return this.L.f().D(this.K.D);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    /* JADX INFO: renamed from: x3 */
    public ParkOutArea getParkOutArea() {
        this.L.e().i();
        if (this.L.f().N(this.K.I)) {
            return null;
        }
        return (ParkOutArea) this.L.e().Q(ParkOutArea.class, this.L.f().q(this.K.I), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    public void y(int i) {
        if (!this.L.g()) {
            this.L.e().i();
            this.L.f().j(this.K.L, i);
        } else if (this.L.c()) {
            io.realm.internal.q qVarF = this.L.f();
            qVarF.b().M(this.K.L, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    public void y0(boolean z) {
        if (!this.L.g()) {
            this.L.e().i();
            this.L.f().x(this.K.D, z);
        } else if (this.L.c()) {
            io.realm.internal.q qVarF = this.L.f();
            qVarF.b().I(this.K.D, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    public void z(String str) {
        if (!this.L.g()) {
            this.L.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'mapId' to null.");
            }
            this.L.f().a(this.K.K, str);
            return;
        }
        if (this.L.c()) {
            io.realm.internal.q qVarF = this.L.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'mapId' to null.");
            }
            qVarF.b().O(this.K.K, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    public void z0(W<Tag> w) {
        int i = 0;
        if (this.L.g()) {
            if (!this.L.c() || this.L.d().contains("tags")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.L.e();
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
        this.L.e().i();
        OsList osListG = this.L.f().G(this.K.n);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (Tag) w.get(i);
                this.L.b(z);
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
            this.L.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot, io.realm.N3
    /* JADX INFO: renamed from: z2 */
    public String getFacilityCodeForReservation() {
        this.L.e().i();
        return this.L.f().O(this.K.F);
    }
}
