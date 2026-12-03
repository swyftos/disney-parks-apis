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
import jp.tokyodisneyresort.portalapp.domain.data.Station;
import jp.tokyodisneyresort.portalapp.domain.data.Tag;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_StationRealmProxy extends Station implements io.realm.internal.o, InterfaceC1561k4 {
    private static final OsObjectSchemaInfo N = nn();
    private a G;
    private J<Station> H;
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
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("Station");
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
            this.E = a("stationTypeValue", "stationTypeValue", osObjectSchemaInfoB);
            this.F = a("facilityLabelImageUrl", "facilityLabelImageUrl", osObjectSchemaInfoB);
            this.G = a("mapId", "mapId", osObjectSchemaInfoB);
            this.H = a("iconRes", "iconRes", osObjectSchemaInfoB);
            this.I = a("selectedIconRes", "selectedIconRes", osObjectSchemaInfoB);
            this.J = a("title", "title", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_StationRealmProxy() {
        this.H.k();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x016d  */
    /* JADX WARN: Code duplicated, block: B:19:0x017b  */
    /* JADX WARN: Code duplicated, block: B:21:0x018a  */
    /* JADX WARN: Code duplicated, block: B:22:0x018e  */
    /* JADX WARN: Code duplicated, block: B:26:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:29:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:31:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:32:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:36:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:39:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:41:0x0204  */
    /* JADX WARN: Code duplicated, block: B:42:0x0208  */
    /* JADX WARN: Code duplicated, block: B:46:0x0226  */
    /* JADX WARN: Code duplicated, block: B:49:0x0234  */
    /* JADX WARN: Code duplicated, block: B:51:0x0243  */
    /* JADX WARN: Code duplicated, block: B:52:0x0247  */
    /* JADX WARN: Code duplicated, block: B:56:0x0261  */
    /* JADX WARN: Code duplicated, block: B:59:0x026e  */
    /* JADX WARN: Code duplicated, block: B:61:0x027d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0281  */
    public static Station jn(M m, a aVar, Station station, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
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
        io.realm.internal.o oVar = map.get(station);
        if (oVar != null) {
            return (Station) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(Station.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(station.getId()));
        osObjectBuilder.n1(aVar.f, station.getName());
        osObjectBuilder.n1(aVar.g, station.getNameKana());
        osObjectBuilder.i1(aVar.h, Long.valueOf(station.getWeight()));
        osObjectBuilder.n1(aVar.i, station.getParkTypeValue());
        osObjectBuilder.n1(aVar.l, station.getSponsor());
        osObjectBuilder.n1(aVar.m, station.getOverview());
        osObjectBuilder.n1(aVar.p, station.getLocationCode());
        osObjectBuilder.n1(aVar.q, station.getLatitude());
        osObjectBuilder.n1(aVar.r, station.getLongitude());
        osObjectBuilder.b1(aVar.s, Boolean.valueOf(station.getInsideMap()));
        osObjectBuilder.n1(aVar.u, station.getThumbnail());
        osObjectBuilder.b1(aVar.v, Boolean.valueOf(station.getSouvenirMedal()));
        osObjectBuilder.n1(aVar.w, station.getNote());
        osObjectBuilder.n1(aVar.y, station.getFacilityCode());
        osObjectBuilder.b1(aVar.z, station.getPhotoMapFlg());
        osObjectBuilder.b1(aVar.A, Boolean.valueOf(station.getStandbyPass()));
        osObjectBuilder.b1(aVar.B, Boolean.valueOf(station.getPremierAccess()));
        osObjectBuilder.b1(aVar.C, Boolean.valueOf(station.getEntryRequest()));
        osObjectBuilder.b1(aVar.D, Boolean.valueOf(station.getDummyFacility()));
        osObjectBuilder.n1(aVar.E, station.getStationTypeValue());
        osObjectBuilder.n1(aVar.F, station.getFacilityLabelImageUrl());
        osObjectBuilder.n1(aVar.G, station.getMapId());
        osObjectBuilder.h1(aVar.H, Integer.valueOf(station.getIconRes()));
        osObjectBuilder.h1(aVar.I, Integer.valueOf(station.getSelectedIconRes()));
        osObjectBuilder.n1(aVar.J, station.getTitle());
        jp_tokyodisneyresort_portalapp_domain_data_StationRealmProxy jp_tokyodisneyresort_portalapp_domain_data_stationrealmproxyTn = tn(m, osObjectBuilder.o1());
        map.put(station, jp_tokyodisneyresort_portalapp_domain_data_stationrealmproxyTn);
        Area area = station.getArea();
        if (area != null) {
            Area area2 = (Area) map.get(area);
            if (area2 != null) {
                jp_tokyodisneyresort_portalapp_domain_data_stationrealmproxyTn.P(area2);
            } else {
                m2 = m;
                z2 = z;
                Map map3 = map;
                set2 = set;
                jp_tokyodisneyresort_portalapp_domain_data_stationrealmproxyTn.P(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.a) m.Y().h(Area.class), area, z2, map3, set2));
                map2 = map3;
            }
            announcements = station.getAnnouncements();
            if (announcements != null) {
                announcements2 = jp_tokyodisneyresort_portalapp_domain_data_stationrealmproxyTn.getAnnouncements();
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
            tags = station.getTags();
            if (tags != null) {
                tags2 = jp_tokyodisneyresort_portalapp_domain_data_stationrealmproxyTn.getTags();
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
            accessibilities = station.getAccessibilities();
            if (accessibilities != null) {
                accessibilities2 = jp_tokyodisneyresort_portalapp_domain_data_stationrealmproxyTn.getAccessibilities();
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
            images = station.getImages();
            if (images != null) {
                images2 = jp_tokyodisneyresort_portalapp_domain_data_stationrealmproxyTn.getImages();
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
            filters = station.getFilters();
            if (filters != null) {
                filters2 = jp_tokyodisneyresort_portalapp_domain_data_stationrealmproxyTn.getFilters();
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
            return jp_tokyodisneyresort_portalapp_domain_data_stationrealmproxyTn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_stationrealmproxyTn.P(null);
        m2 = m;
        z2 = z;
        map2 = map;
        set2 = set;
        announcements = station.getAnnouncements();
        if (announcements != null) {
            announcements2 = jp_tokyodisneyresort_portalapp_domain_data_stationrealmproxyTn.getAnnouncements();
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
        tags = station.getTags();
        if (tags != null) {
            tags2 = jp_tokyodisneyresort_portalapp_domain_data_stationrealmproxyTn.getTags();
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
        accessibilities = station.getAccessibilities();
        if (accessibilities != null) {
            accessibilities2 = jp_tokyodisneyresort_portalapp_domain_data_stationrealmproxyTn.getAccessibilities();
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
        images = station.getImages();
        if (images != null) {
            images2 = jp_tokyodisneyresort_portalapp_domain_data_stationrealmproxyTn.getImages();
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
        filters = station.getFilters();
        if (filters != null) {
            filters2 = jp_tokyodisneyresort_portalapp_domain_data_stationrealmproxyTn.getFilters();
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
        return jp_tokyodisneyresort_portalapp_domain_data_stationrealmproxyTn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Station kn(M m, a aVar, Station station, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((station instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(station)) {
            io.realm.internal.o oVar = (io.realm.internal.o) station;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return station;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(station);
        if (oVar2 != null) {
            return (Station) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_StationRealmProxy jp_tokyodisneyresort_portalapp_domain_data_stationrealmproxy = null;
        if (z) {
            Table tableN1 = m.n1(Station.class);
            long jG = tableN1.g(aVar.e, station.getId());
            if (jG == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jG), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_stationrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_StationRealmProxy();
                    map.put(station, jp_tokyodisneyresort_portalapp_domain_data_stationrealmproxy);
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
        return z2 ? un(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_stationrealmproxy, station, map, set) : jn(m, aVar, station, z, map, set);
    }

    public static a ln(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Station mn(Station station, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        Station station2;
        if (i > i2 || station == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(station);
        if (aVar == null) {
            station2 = new Station();
            map.put(station, new io.realm.internal.o.a<>(i, station2));
        } else {
            if (i >= aVar.a) {
                return (Station) aVar.b;
            }
            Station station3 = (Station) aVar.b;
            aVar.a = i;
            station2 = station3;
        }
        station2.d(station.getId());
        station2.b(station.getName());
        station2.R(station.getNameKana());
        station2.h(station.getWeight());
        station2.l(station.getParkTypeValue());
        int i3 = i + 1;
        station2.P(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.en(station.getArea(), i3, i2, map));
        if (i == i2) {
            station2.D0(null);
        } else {
            W<Announcement> announcements = station.getAnnouncements();
            W<Announcement> w = new W<>();
            station2.D0(w);
            int size = announcements.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy.dn(announcements.get(i4), i3, i2, map));
            }
        }
        station2.X(station.getSponsor());
        station2.J0(station.getOverview());
        if (i == i2) {
            station2.z0(null);
        } else {
            W<Tag> tags = station.getTags();
            W<Tag> w2 = new W<>();
            station2.z0(w2);
            int size2 = tags.size();
            for (int i9 = 0; i9 < size2; i9++) {
                w2.add(jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy.cn(tags.get(i9), i3, i2, map));
            }
        }
        if (i == i2) {
            station2.L0(null);
        } else {
            W<Accessibility> accessibilities = station.getAccessibilities();
            W<Accessibility> w3 = new W<>();
            station2.L0(w3);
            int size3 = accessibilities.size();
            for (int i10 = 0; i10 < size3; i10++) {
                w3.add(jp_tokyodisneyresort_portalapp_domain_data_AccessibilityRealmProxy.dn(accessibilities.get(i10), i3, i2, map));
            }
        }
        station2.M0(station.getLocationCode());
        station2.p(station.getLatitude());
        station2.o(station.getLongitude());
        station2.t(station.getInsideMap());
        if (i == i2) {
            station2.U(null);
        } else {
            W<RealmString> images = station.getImages();
            W<RealmString> w8 = new W<>();
            station2.U(w8);
            int size4 = images.size();
            for (int i11 = 0; i11 < size4; i11++) {
                w8.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(images.get(i11), i3, i2, map));
            }
        }
        station2.S(station.getThumbnail());
        station2.r0(station.getSouvenirMedal());
        station2.e0(station.getNote());
        if (i == i2) {
            station2.m0(null);
        } else {
            W<RealmString> filters = station.getFilters();
            W<RealmString> w9 = new W<>();
            station2.m0(w9);
            int size5 = filters.size();
            for (int i12 = 0; i12 < size5; i12++) {
                w9.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(filters.get(i12), i3, i2, map));
            }
        }
        station2.g(station.getFacilityCode());
        station2.T0(station.getPhotoMapFlg());
        station2.S0(station.getStandbyPass());
        station2.I0(station.getPremierAccess());
        station2.b0(station.getEntryRequest());
        station2.y0(station.getDummyFacility());
        station2.ka(station.getStationTypeValue());
        station2.p6(station.getFacilityLabelImageUrl());
        station2.z(station.getMapId());
        station2.y(station.getIconRes());
        station2.x(station.getSelectedIconRes());
        station2.i(station.getTitle());
        return station2;
    }

    private static OsObjectSchemaInfo nn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "Station", false, 32, 0);
        RealmFieldType realmFieldType = RealmFieldType.INTEGER;
        bVar.b("", "id", realmFieldType, true, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.STRING;
        bVar.b("", "name", realmFieldType2, false, false, true);
        bVar.b("", "nameKana", realmFieldType2, false, false, true);
        bVar.b("", "weight", realmFieldType, false, false, true);
        bVar.b("", "parkTypeValue", realmFieldType2, false, false, true);
        bVar.a("", "area", RealmFieldType.OBJECT, "Area");
        RealmFieldType realmFieldType3 = RealmFieldType.LIST;
        bVar.a("", "announcements", realmFieldType3, "Announcement");
        bVar.b("", "sponsor", realmFieldType2, false, false, false);
        bVar.b("", "overview", realmFieldType2, false, false, false);
        bVar.a("", "tags", realmFieldType3, "Tag");
        bVar.a("", "accessibilities", realmFieldType3, "Accessibility");
        bVar.b("", "locationCode", realmFieldType2, false, false, false);
        bVar.b("", "latitude", realmFieldType2, false, false, false);
        bVar.b("", "longitude", realmFieldType2, false, false, false);
        RealmFieldType realmFieldType4 = RealmFieldType.BOOLEAN;
        bVar.b("", "insideMap", realmFieldType4, false, false, true);
        bVar.a("", "images", realmFieldType3, "RealmString");
        bVar.b("", "thumbnail", realmFieldType2, false, false, false);
        bVar.b("", "souvenirMedal", realmFieldType4, false, false, true);
        bVar.b("", "note", realmFieldType2, false, false, false);
        bVar.a("", "filters", realmFieldType3, "RealmString");
        bVar.b("", "facilityCode", realmFieldType2, false, false, true);
        bVar.b("", "photoMapFlg", realmFieldType4, false, false, false);
        bVar.b("", "standbyPass", realmFieldType4, false, false, true);
        bVar.b("", "premierAccess", realmFieldType4, false, false, true);
        bVar.b("", "entryRequest", realmFieldType4, false, false, true);
        bVar.b("", "dummyFacility", realmFieldType4, false, false, true);
        bVar.b("", "stationTypeValue", realmFieldType2, false, false, false);
        bVar.b("", "facilityLabelImageUrl", realmFieldType2, false, false, false);
        bVar.b("", "mapId", realmFieldType2, false, false, true);
        bVar.b("", "iconRes", realmFieldType, false, false, true);
        bVar.b("", "selectedIconRes", realmFieldType, false, false, true);
        bVar.b("", "title", realmFieldType2, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo on() {
        return N;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long pn(M m, Station station, Map<Z, Long> map) {
        if ((station instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(station)) {
            io.realm.internal.o oVar = (io.realm.internal.o) station;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(Station.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Station.class);
        long j = aVar.e;
        Long lValueOf = Long.valueOf(station.getId());
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, station.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(station.getId()));
        } else {
            Table.Q(lValueOf);
        }
        map.put(station, Long.valueOf(jNativeFindFirstInt));
        String name = station.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        }
        String nameKana = station.getNameKana();
        if (nameKana != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
        }
        Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, station.getWeight(), false);
        String parkTypeValue = station.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, parkTypeValue, false);
        }
        Area area = station.getArea();
        if (area != null) {
            Long lValueOf2 = map.get(area);
            if (lValueOf2 == null) {
                lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.hn(m, area, map));
            }
            Table.nativeSetLink(nativePtr, aVar.j, jNativeFindFirstInt, lValueOf2.longValue(), false);
        }
        W<Announcement> announcements = station.getAnnouncements();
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
        String sponsor = station.getSponsor();
        if (sponsor != null) {
            Table.nativeSetString(nativePtr, aVar.l, jNativeFindFirstInt, sponsor, false);
        }
        String overview = station.getOverview();
        if (overview != null) {
            Table.nativeSetString(nativePtr, aVar.m, jNativeFindFirstInt, overview, false);
        }
        W<Tag> tags = station.getTags();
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
        W<Accessibility> accessibilities = station.getAccessibilities();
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
        String locationCode = station.getLocationCode();
        if (locationCode != null) {
            Table.nativeSetString(nativePtr, aVar.p, jNativeFindFirstInt, locationCode, false);
        }
        String latitude = station.getLatitude();
        if (latitude != null) {
            Table.nativeSetString(nativePtr, aVar.q, jNativeFindFirstInt, latitude, false);
        }
        String longitude = station.getLongitude();
        if (longitude != null) {
            Table.nativeSetString(nativePtr, aVar.r, jNativeFindFirstInt, longitude, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.s, jNativeFindFirstInt, station.getInsideMap(), false);
        W<RealmString> images = station.getImages();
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
        String thumbnail = station.getThumbnail();
        if (thumbnail != null) {
            Table.nativeSetString(nativePtr, aVar.u, jNativeFindFirstInt, thumbnail, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.v, jNativeFindFirstInt, station.getSouvenirMedal(), false);
        String note = station.getNote();
        if (note != null) {
            Table.nativeSetString(nativePtr, aVar.w, jNativeFindFirstInt, note, false);
        }
        W<RealmString> filters = station.getFilters();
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
        String facilityCode = station.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.y, jNativeFindFirstInt, facilityCode, false);
        }
        Boolean photoMapFlg = station.getPhotoMapFlg();
        if (photoMapFlg != null) {
            Table.nativeSetBoolean(nativePtr, aVar.z, jNativeFindFirstInt, photoMapFlg.booleanValue(), false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.A, jNativeFindFirstInt, station.getStandbyPass(), false);
        Table.nativeSetBoolean(nativePtr, aVar.B, jNativeFindFirstInt, station.getPremierAccess(), false);
        Table.nativeSetBoolean(nativePtr, aVar.C, jNativeFindFirstInt, station.getEntryRequest(), false);
        Table.nativeSetBoolean(nativePtr, aVar.D, jNativeFindFirstInt, station.getDummyFacility(), false);
        String stationTypeValue = station.getStationTypeValue();
        if (stationTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.E, jNativeFindFirstInt, stationTypeValue, false);
        }
        String facilityLabelImageUrl = station.getFacilityLabelImageUrl();
        if (facilityLabelImageUrl != null) {
            Table.nativeSetString(nativePtr, aVar.F, jNativeFindFirstInt, facilityLabelImageUrl, false);
        }
        String mapId = station.getMapId();
        if (mapId != null) {
            Table.nativeSetString(nativePtr, aVar.G, jNativeFindFirstInt, mapId, false);
        }
        Table.nativeSetLong(nativePtr, aVar.H, jNativeFindFirstInt, station.getIconRes(), false);
        Table.nativeSetLong(nativePtr, aVar.I, jNativeFindFirstInt, station.getSelectedIconRes(), false);
        String title = station.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.J, jNativeFindFirstInt, title, false);
        }
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void qn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(Station.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Station.class);
        long j = aVar.e;
        while (it.hasNext()) {
            Station station = (Station) it.next();
            if (!map.containsKey(station)) {
                if ((station instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(station)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) station;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(station, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                Long lValueOf = Long.valueOf(station.getId());
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, station.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(station.getId()));
                } else {
                    Table.Q(lValueOf);
                }
                map.put(station, Long.valueOf(jNativeFindFirstInt));
                String name = station.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                }
                String nameKana = station.getNameKana();
                if (nameKana != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
                }
                Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, station.getWeight(), false);
                String parkTypeValue = station.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, parkTypeValue, false);
                }
                Area area = station.getArea();
                if (area != null) {
                    Long lValueOf2 = map.get(area);
                    if (lValueOf2 == null) {
                        lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.hn(m, area, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.j, jNativeFindFirstInt, lValueOf2.longValue(), false);
                }
                W<Announcement> announcements = station.getAnnouncements();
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
                String sponsor = station.getSponsor();
                if (sponsor != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jNativeFindFirstInt, sponsor, false);
                }
                String overview = station.getOverview();
                if (overview != null) {
                    Table.nativeSetString(nativePtr, aVar.m, jNativeFindFirstInt, overview, false);
                }
                W<Tag> tags = station.getTags();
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
                W<Accessibility> accessibilities = station.getAccessibilities();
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
                String locationCode = station.getLocationCode();
                if (locationCode != null) {
                    Table.nativeSetString(nativePtr, aVar.p, jNativeFindFirstInt, locationCode, false);
                }
                String latitude = station.getLatitude();
                if (latitude != null) {
                    Table.nativeSetString(nativePtr, aVar.q, jNativeFindFirstInt, latitude, false);
                }
                String longitude = station.getLongitude();
                if (longitude != null) {
                    Table.nativeSetString(nativePtr, aVar.r, jNativeFindFirstInt, longitude, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.s, jNativeFindFirstInt, station.getInsideMap(), false);
                W<RealmString> images = station.getImages();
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
                String thumbnail = station.getThumbnail();
                if (thumbnail != null) {
                    Table.nativeSetString(nativePtr, aVar.u, jNativeFindFirstInt, thumbnail, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.v, jNativeFindFirstInt, station.getSouvenirMedal(), false);
                String note = station.getNote();
                if (note != null) {
                    Table.nativeSetString(nativePtr, aVar.w, jNativeFindFirstInt, note, false);
                }
                W<RealmString> filters = station.getFilters();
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
                String facilityCode = station.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.y, jNativeFindFirstInt, facilityCode, false);
                }
                Boolean photoMapFlg = station.getPhotoMapFlg();
                if (photoMapFlg != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.z, jNativeFindFirstInt, photoMapFlg.booleanValue(), false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.A, jNativeFindFirstInt, station.getStandbyPass(), false);
                Table.nativeSetBoolean(nativePtr, aVar.B, jNativeFindFirstInt, station.getPremierAccess(), false);
                Table.nativeSetBoolean(nativePtr, aVar.C, jNativeFindFirstInt, station.getEntryRequest(), false);
                Table.nativeSetBoolean(nativePtr, aVar.D, jNativeFindFirstInt, station.getDummyFacility(), false);
                String stationTypeValue = station.getStationTypeValue();
                if (stationTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.E, jNativeFindFirstInt, stationTypeValue, false);
                }
                String facilityLabelImageUrl = station.getFacilityLabelImageUrl();
                if (facilityLabelImageUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.F, jNativeFindFirstInt, facilityLabelImageUrl, false);
                }
                String mapId = station.getMapId();
                if (mapId != null) {
                    Table.nativeSetString(nativePtr, aVar.G, jNativeFindFirstInt, mapId, false);
                }
                Table.nativeSetLong(nativePtr, aVar.H, jNativeFindFirstInt, station.getIconRes(), false);
                Table.nativeSetLong(nativePtr, aVar.I, jNativeFindFirstInt, station.getSelectedIconRes(), false);
                String title = station.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.J, jNativeFindFirstInt, title, false);
                }
                j = j2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long rn(M m, Station station, Map<Z, Long> map) {
        long j;
        long j2;
        long j3;
        long j4;
        long j9;
        long j10;
        if ((station instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(station)) {
            io.realm.internal.o oVar = (io.realm.internal.o) station;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(Station.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Station.class);
        long j11 = aVar.e;
        station.getId();
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j11, station.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j11, Long.valueOf(station.getId()));
        }
        map.put(station, Long.valueOf(jNativeFindFirstInt));
        String name = station.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
        }
        String nameKana = station.getNameKana();
        if (nameKana != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
        }
        Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, station.getWeight(), false);
        String parkTypeValue = station.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, parkTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
        }
        Area area = station.getArea();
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
        W<Announcement> announcements = station.getAnnouncements();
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
        String sponsor = station.getSponsor();
        if (sponsor != null) {
            j2 = j;
            Table.nativeSetString(j2, aVar.l, jNativeFindFirstInt, sponsor, false);
        } else {
            j2 = j;
            Table.nativeSetNull(j2, aVar.l, jNativeFindFirstInt, false);
        }
        String overview = station.getOverview();
        if (overview != null) {
            Table.nativeSetString(j2, aVar.m, jNativeFindFirstInt, overview, false);
        } else {
            Table.nativeSetNull(j2, aVar.m, jNativeFindFirstInt, false);
        }
        OsList osList2 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.n);
        W<Tag> tags = station.getTags();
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
        W<Accessibility> accessibilities = station.getAccessibilities();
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
        String locationCode = station.getLocationCode();
        if (locationCode != null) {
            j4 = j3;
            Table.nativeSetString(j4, aVar.p, jNativeFindFirstInt, locationCode, false);
        } else {
            j4 = j3;
            Table.nativeSetNull(j4, aVar.p, jNativeFindFirstInt, false);
        }
        String latitude = station.getLatitude();
        if (latitude != null) {
            Table.nativeSetString(j4, aVar.q, jNativeFindFirstInt, latitude, false);
        } else {
            Table.nativeSetNull(j4, aVar.q, jNativeFindFirstInt, false);
        }
        String longitude = station.getLongitude();
        if (longitude != null) {
            Table.nativeSetString(j4, aVar.r, jNativeFindFirstInt, longitude, false);
        } else {
            Table.nativeSetNull(j4, aVar.r, jNativeFindFirstInt, false);
        }
        Table.nativeSetBoolean(j4, aVar.s, jNativeFindFirstInt, station.getInsideMap(), false);
        OsList osList4 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.t);
        W<RealmString> images = station.getImages();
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
        String thumbnail = station.getThumbnail();
        if (thumbnail != null) {
            j10 = j9;
            Table.nativeSetString(j10, aVar.u, jNativeFindFirstInt, thumbnail, false);
        } else {
            j10 = j9;
            Table.nativeSetNull(j10, aVar.u, jNativeFindFirstInt, false);
        }
        Table.nativeSetBoolean(j10, aVar.v, jNativeFindFirstInt, station.getSouvenirMedal(), false);
        String note = station.getNote();
        if (note != null) {
            Table.nativeSetString(j10, aVar.w, jNativeFindFirstInt, note, false);
        } else {
            Table.nativeSetNull(j10, aVar.w, jNativeFindFirstInt, false);
        }
        OsList osList5 = new OsList(tableN1.v(jNativeFindFirstInt), aVar.x);
        W<RealmString> filters = station.getFilters();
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
        String facilityCode = station.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(j10, aVar.y, jNativeFindFirstInt, facilityCode, false);
        } else {
            Table.nativeSetNull(j10, aVar.y, jNativeFindFirstInt, false);
        }
        Boolean photoMapFlg = station.getPhotoMapFlg();
        if (photoMapFlg != null) {
            Table.nativeSetBoolean(j10, aVar.z, jNativeFindFirstInt, photoMapFlg.booleanValue(), false);
        } else {
            Table.nativeSetNull(j10, aVar.z, jNativeFindFirstInt, false);
        }
        Table.nativeSetBoolean(j10, aVar.A, jNativeFindFirstInt, station.getStandbyPass(), false);
        Table.nativeSetBoolean(j10, aVar.B, jNativeFindFirstInt, station.getPremierAccess(), false);
        Table.nativeSetBoolean(j10, aVar.C, jNativeFindFirstInt, station.getEntryRequest(), false);
        Table.nativeSetBoolean(j10, aVar.D, jNativeFindFirstInt, station.getDummyFacility(), false);
        String stationTypeValue = station.getStationTypeValue();
        if (stationTypeValue != null) {
            Table.nativeSetString(j10, aVar.E, jNativeFindFirstInt, stationTypeValue, false);
        } else {
            Table.nativeSetNull(j10, aVar.E, jNativeFindFirstInt, false);
        }
        String facilityLabelImageUrl = station.getFacilityLabelImageUrl();
        if (facilityLabelImageUrl != null) {
            Table.nativeSetString(j10, aVar.F, jNativeFindFirstInt, facilityLabelImageUrl, false);
        } else {
            Table.nativeSetNull(j10, aVar.F, jNativeFindFirstInt, false);
        }
        String mapId = station.getMapId();
        if (mapId != null) {
            Table.nativeSetString(j10, aVar.G, jNativeFindFirstInt, mapId, false);
        } else {
            Table.nativeSetNull(j10, aVar.G, jNativeFindFirstInt, false);
        }
        Table.nativeSetLong(j10, aVar.H, jNativeFindFirstInt, station.getIconRes(), false);
        Table.nativeSetLong(j10, aVar.I, jNativeFindFirstInt, station.getSelectedIconRes(), false);
        String title = station.getTitle();
        if (title != null) {
            Table.nativeSetString(j10, aVar.J, jNativeFindFirstInt, title, false);
            return jNativeFindFirstInt;
        }
        Table.nativeSetNull(j10, aVar.J, jNativeFindFirstInt, false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void sn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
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
        Table tableN1 = m.n1(Station.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Station.class);
        long j20 = aVar.e;
        while (it.hasNext()) {
            Station station = (Station) it.next();
            if (!map.containsKey(station)) {
                if ((station instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(station)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) station;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(station, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                station.getId();
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j20, station.getId());
                long j21 = j20;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j21, Long.valueOf(station.getId()));
                }
                map.put(station, Long.valueOf(jNativeFindFirstInt));
                String name = station.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
                }
                String nameKana = station.getNameKana();
                if (nameKana != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
                }
                Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, station.getWeight(), false);
                String parkTypeValue = station.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, parkTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
                }
                Area area = station.getArea();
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
                W<Announcement> announcements = station.getAnnouncements();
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
                String sponsor = station.getSponsor();
                if (sponsor != null) {
                    j3 = j;
                    j4 = j2;
                    Table.nativeSetString(j3, aVar.l, j4, sponsor, false);
                } else {
                    j3 = j;
                    j4 = j2;
                    Table.nativeSetNull(j3, aVar.l, j4, false);
                }
                String overview = station.getOverview();
                if (overview != null) {
                    Table.nativeSetString(j3, aVar.m, j4, overview, false);
                } else {
                    Table.nativeSetNull(j3, aVar.m, j4, false);
                }
                OsList osList2 = new OsList(tableN1.v(j4), aVar.n);
                W<Tag> tags = station.getTags();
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
                W<Accessibility> accessibilities = station.getAccessibilities();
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
                String locationCode = station.getLocationCode();
                if (locationCode != null) {
                    j11 = j9;
                    j12 = j10;
                    Table.nativeSetString(j11, aVar.p, j12, locationCode, false);
                } else {
                    j11 = j9;
                    j12 = j10;
                    Table.nativeSetNull(j11, aVar.p, j12, false);
                }
                String latitude = station.getLatitude();
                if (latitude != null) {
                    Table.nativeSetString(j11, aVar.q, j12, latitude, false);
                } else {
                    Table.nativeSetNull(j11, aVar.q, j12, false);
                }
                String longitude = station.getLongitude();
                if (longitude != null) {
                    Table.nativeSetString(j11, aVar.r, j12, longitude, false);
                } else {
                    Table.nativeSetNull(j11, aVar.r, j12, false);
                }
                Table.nativeSetBoolean(j11, aVar.s, j12, station.getInsideMap(), false);
                OsList osList4 = new OsList(tableN1.v(j12), aVar.t);
                W<RealmString> images = station.getImages();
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
                String thumbnail = station.getThumbnail();
                if (thumbnail != null) {
                    j15 = j13;
                    j16 = j14;
                    Table.nativeSetString(j15, aVar.u, j16, thumbnail, false);
                } else {
                    j15 = j13;
                    j16 = j14;
                    Table.nativeSetNull(j15, aVar.u, j16, false);
                }
                Table.nativeSetBoolean(j15, aVar.v, j16, station.getSouvenirMedal(), false);
                String note = station.getNote();
                if (note != null) {
                    Table.nativeSetString(j15, aVar.w, j16, note, false);
                } else {
                    Table.nativeSetNull(j15, aVar.w, j16, false);
                }
                OsList osList5 = new OsList(tableN1.v(j16), aVar.x);
                W<RealmString> filters = station.getFilters();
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
                String facilityCode = station.getFacilityCode();
                if (facilityCode != null) {
                    nativePtr = j17;
                    j19 = j18;
                    Table.nativeSetString(nativePtr, aVar.y, j19, facilityCode, false);
                } else {
                    nativePtr = j17;
                    j19 = j18;
                    Table.nativeSetNull(nativePtr, aVar.y, j19, false);
                }
                Boolean photoMapFlg = station.getPhotoMapFlg();
                if (photoMapFlg != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.z, j19, photoMapFlg.booleanValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.z, j19, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.A, j19, station.getStandbyPass(), false);
                Table.nativeSetBoolean(nativePtr, aVar.B, j19, station.getPremierAccess(), false);
                Table.nativeSetBoolean(nativePtr, aVar.C, j19, station.getEntryRequest(), false);
                Table.nativeSetBoolean(nativePtr, aVar.D, j19, station.getDummyFacility(), false);
                String stationTypeValue = station.getStationTypeValue();
                if (stationTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.E, j19, stationTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.E, j19, false);
                }
                String facilityLabelImageUrl = station.getFacilityLabelImageUrl();
                if (facilityLabelImageUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.F, j19, facilityLabelImageUrl, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.F, j19, false);
                }
                String mapId = station.getMapId();
                if (mapId != null) {
                    Table.nativeSetString(nativePtr, aVar.G, j19, mapId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.G, j19, false);
                }
                Table.nativeSetLong(nativePtr, aVar.H, j19, station.getIconRes(), false);
                Table.nativeSetLong(nativePtr, aVar.I, j19, station.getSelectedIconRes(), false);
                String title = station.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.J, j19, title, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.J, j19, false);
                }
                j20 = j21;
                tableN1 = table;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_StationRealmProxy tn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(Station.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_StationRealmProxy jp_tokyodisneyresort_portalapp_domain_data_stationrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_StationRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_stationrealmproxy;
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
    static Station un(M m, a aVar, Station station, Station station2, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        W<Announcement> announcements;
        int i;
        W<Tag> tags;
        W<Accessibility> accessibilities;
        W<RealmString> images;
        W<RealmString> filters;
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
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(Station.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(station2.getId()));
        osObjectBuilder.n1(aVar.f, station2.getName());
        osObjectBuilder.n1(aVar.g, station2.getNameKana());
        osObjectBuilder.i1(aVar.h, Long.valueOf(station2.getWeight()));
        osObjectBuilder.n1(aVar.i, station2.getParkTypeValue());
        Area area = station2.getArea();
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
            announcements = station2.getAnnouncements();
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
            osObjectBuilder.n1(aVar.l, station2.getSponsor());
            osObjectBuilder.n1(aVar.m, station2.getOverview());
            tags = station2.getTags();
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
            accessibilities = station2.getAccessibilities();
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
            osObjectBuilder.n1(aVar.p, station2.getLocationCode());
            osObjectBuilder.n1(aVar.q, station2.getLatitude());
            osObjectBuilder.n1(aVar.r, station2.getLongitude());
            osObjectBuilder.b1(aVar.s, Boolean.valueOf(station2.getInsideMap()));
            images = station2.getImages();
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
            osObjectBuilder.n1(aVar.u, station2.getThumbnail());
            osObjectBuilder.b1(aVar.v, Boolean.valueOf(station2.getSouvenirMedal()));
            osObjectBuilder.n1(aVar.w, station2.getNote());
            filters = station2.getFilters();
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
            osObjectBuilder.n1(aVar.y, station2.getFacilityCode());
            osObjectBuilder.b1(aVar.z, station2.getPhotoMapFlg());
            osObjectBuilder.b1(aVar.A, Boolean.valueOf(station2.getStandbyPass()));
            osObjectBuilder.b1(aVar.B, Boolean.valueOf(station2.getPremierAccess()));
            osObjectBuilder.b1(aVar.C, Boolean.valueOf(station2.getEntryRequest()));
            osObjectBuilder.b1(aVar.D, Boolean.valueOf(station2.getDummyFacility()));
            osObjectBuilder.n1(aVar.E, station2.getStationTypeValue());
            osObjectBuilder.n1(aVar.F, station2.getFacilityLabelImageUrl());
            osObjectBuilder.n1(aVar.G, station2.getMapId());
            osObjectBuilder.h1(aVar.H, Integer.valueOf(station2.getIconRes()));
            osObjectBuilder.h1(aVar.I, Integer.valueOf(station2.getSelectedIconRes()));
            osObjectBuilder.n1(aVar.J, station2.getTitle());
            osObjectBuilder.p1();
            return station;
        }
        osObjectBuilder.k1(aVar.j);
        m2 = m;
        map2 = map;
        set2 = set;
        announcements = station2.getAnnouncements();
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
        osObjectBuilder.n1(aVar.l, station2.getSponsor());
        osObjectBuilder.n1(aVar.m, station2.getOverview());
        tags = station2.getTags();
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
        accessibilities = station2.getAccessibilities();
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
        osObjectBuilder.n1(aVar.p, station2.getLocationCode());
        osObjectBuilder.n1(aVar.q, station2.getLatitude());
        osObjectBuilder.n1(aVar.r, station2.getLongitude());
        osObjectBuilder.b1(aVar.s, Boolean.valueOf(station2.getInsideMap()));
        images = station2.getImages();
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
        osObjectBuilder.n1(aVar.u, station2.getThumbnail());
        osObjectBuilder.b1(aVar.v, Boolean.valueOf(station2.getSouvenirMedal()));
        osObjectBuilder.n1(aVar.w, station2.getNote());
        filters = station2.getFilters();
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
        osObjectBuilder.n1(aVar.y, station2.getFacilityCode());
        osObjectBuilder.b1(aVar.z, station2.getPhotoMapFlg());
        osObjectBuilder.b1(aVar.A, Boolean.valueOf(station2.getStandbyPass()));
        osObjectBuilder.b1(aVar.B, Boolean.valueOf(station2.getPremierAccess()));
        osObjectBuilder.b1(aVar.C, Boolean.valueOf(station2.getEntryRequest()));
        osObjectBuilder.b1(aVar.D, Boolean.valueOf(station2.getDummyFacility()));
        osObjectBuilder.n1(aVar.E, station2.getStationTypeValue());
        osObjectBuilder.n1(aVar.F, station2.getFacilityLabelImageUrl());
        osObjectBuilder.n1(aVar.G, station2.getMapId());
        osObjectBuilder.h1(aVar.H, Integer.valueOf(station2.getIconRes()));
        osObjectBuilder.h1(aVar.I, Integer.valueOf(station2.getSelectedIconRes()));
        osObjectBuilder.n1(aVar.J, station2.getTitle());
        osObjectBuilder.p1();
        return station;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    /* JADX INFO: renamed from: C */
    public String getMapId() {
        this.H.e().i();
        return this.H.f().O(this.G.G);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    /* JADX INFO: renamed from: D */
    public int getSelectedIconRes() {
        this.H.e().i();
        return (int) this.H.f().E(this.G.I);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    /* JADX INFO: renamed from: H0 */
    public String getOverview() {
        this.H.e().i();
        return this.H.f().O(this.G.m);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    public void I0(boolean z) {
        if (!this.H.g()) {
            this.H.e().i();
            this.H.f().x(this.G.B, z);
        } else if (this.H.c()) {
            io.realm.internal.q qVarF = this.H.f();
            qVarF.b().I(this.G.B, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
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
        J<Station> j = new J<>(this);
        this.H = j;
        j.m(dVar.e());
        this.H.n(dVar.f());
        this.H.j(dVar.b());
        this.H.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    /* JADX INFO: renamed from: M */
    public Area getArea() {
        this.H.e().i();
        if (this.H.f().N(this.G.j)) {
            return null;
        }
        return (Area) this.H.e().Q(Area.class, this.H.f().q(this.G.j), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    /* JADX INFO: renamed from: O */
    public String getThumbnail() {
        this.H.e().i();
        return this.H.f().O(this.G.u);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    /* JADX INFO: renamed from: O0 */
    public Boolean getPhotoMapFlg() {
        this.H.e().i();
        if (this.H.f().k(this.G.z)) {
            return null;
        }
        return Boolean.valueOf(this.H.f().D(this.G.z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    /* JADX INFO: renamed from: Q */
    public String getNameKana() {
        this.H.e().i();
        return this.H.f().O(this.G.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    public void S0(boolean z) {
        if (!this.H.g()) {
            this.H.e().i();
            this.H.f().x(this.G.A, z);
        } else if (this.H.c()) {
            io.realm.internal.q qVarF = this.H.f();
            qVarF.b().I(this.G.A, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    /* JADX INFO: renamed from: T */
    public boolean getEntryRequest() {
        this.H.e().i();
        return this.H.f().D(this.G.C);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    /* JADX INFO: renamed from: W */
    public String getSponsor() {
        this.H.e().i();
        return this.H.f().O(this.G.l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    /* JADX INFO: renamed from: Xe */
    public String getStationTypeValue() {
        this.H.e().i();
        return this.H.f().O(this.G.E);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    /* JADX INFO: renamed from: a */
    public long getId() {
        this.H.e().i();
        return this.H.f().E(this.G.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    public void b0(boolean z) {
        if (!this.H.g()) {
            this.H.e().i();
            this.H.f().x(this.G.C, z);
        } else if (this.H.c()) {
            io.realm.internal.q qVarF = this.H.f();
            qVarF.b().I(this.G.C, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.H.e().i();
        return this.H.f().O(this.G.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    public void d(long j) {
        if (this.H.g()) {
            return;
        }
        this.H.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    /* JADX INFO: renamed from: e */
    public long getWeight() {
        this.H.e().i();
        return this.H.f().E(this.G.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    /* JADX INFO: renamed from: f */
    public String getFacilityCode() {
        this.H.e().i();
        return this.H.f().O(this.G.y);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    /* JADX INFO: renamed from: f0 */
    public boolean getPremierAccess() {
        this.H.e().i();
        return this.H.f().D(this.G.B);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    /* JADX INFO: renamed from: g0 */
    public String getNote() {
        this.H.e().i();
        return this.H.f().O(this.G.w);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    /* JADX INFO: renamed from: g6 */
    public String getFacilityLabelImageUrl() {
        this.H.e().i();
        return this.H.f().O(this.G.F);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    public void h(long j) {
        if (!this.H.g()) {
            this.H.e().i();
            this.H.f().j(this.G.h, j);
        } else if (this.H.c()) {
            io.realm.internal.q qVarF = this.H.f();
            qVarF.b().M(this.G.h, qVarF.T(), j, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    public void i(String str) {
        if (!this.H.g()) {
            this.H.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            this.H.f().a(this.G.J, str);
            return;
        }
        if (this.H.c()) {
            io.realm.internal.q qVarF = this.H.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            qVarF.b().O(this.G.J, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    /* JADX INFO: renamed from: j */
    public String getTitle() {
        this.H.e().i();
        return this.H.f().O(this.G.J);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    /* JADX INFO: renamed from: k */
    public String getParkTypeValue() {
        this.H.e().i();
        return this.H.f().O(this.G.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    public void ka(String str) {
        if (!this.H.g()) {
            this.H.e().i();
            if (str == null) {
                this.H.f().n(this.G.E);
                return;
            } else {
                this.H.f().a(this.G.E, str);
                return;
            }
        }
        if (this.H.c()) {
            io.realm.internal.q qVarF = this.H.f();
            if (str == null) {
                qVarF.b().N(this.G.E, qVarF.T(), true);
            } else {
                qVarF.b().O(this.G.E, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    /* JADX INFO: renamed from: m */
    public String getLatitude() {
        this.H.e().i();
        return this.H.f().O(this.G.q);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    /* JADX INFO: renamed from: n */
    public String getLongitude() {
        this.H.e().i();
        return this.H.f().O(this.G.r);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    /* JADX INFO: renamed from: o0 */
    public boolean getStandbyPass() {
        this.H.e().i();
        return this.H.f().D(this.G.A);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    public void p6(String str) {
        if (!this.H.g()) {
            this.H.e().i();
            if (str == null) {
                this.H.f().n(this.G.F);
                return;
            } else {
                this.H.f().a(this.G.F, str);
                return;
            }
        }
        if (this.H.c()) {
            io.realm.internal.q qVarF = this.H.f();
            if (str == null) {
                qVarF.b().N(this.G.F, qVarF.T(), true);
            } else {
                qVarF.b().O(this.G.F, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    /* JADX INFO: renamed from: q0 */
    public boolean getSouvenirMedal() {
        this.H.e().i();
        return this.H.f().D(this.G.v);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    public void r0(boolean z) {
        if (!this.H.g()) {
            this.H.e().i();
            this.H.f().x(this.G.v, z);
        } else if (this.H.c()) {
            io.realm.internal.q qVarF = this.H.f();
            qVarF.b().I(this.G.v, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    /* JADX INFO: renamed from: s */
    public boolean getInsideMap() {
        this.H.e().i();
        return this.H.f().D(this.G.s);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    public void t(boolean z) {
        if (!this.H.g()) {
            this.H.e().i();
            this.H.f().x(this.G.s, z);
        } else if (this.H.c()) {
            io.realm.internal.q qVarF = this.H.f();
            qVarF.b().I(this.G.s, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    /* JADX INFO: renamed from: u0 */
    public String getLocationCode() {
        this.H.e().i();
        return this.H.f().O(this.G.p);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    /* JADX INFO: renamed from: v */
    public int getIconRes() {
        this.H.e().i();
        return (int) this.H.f().E(this.G.H);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.H;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    public void x(int i) {
        if (!this.H.g()) {
            this.H.e().i();
            this.H.f().j(this.G.I, i);
        } else if (this.H.c()) {
            io.realm.internal.q qVarF = this.H.f();
            qVarF.b().M(this.G.I, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    /* JADX INFO: renamed from: x0 */
    public boolean getDummyFacility() {
        this.H.e().i();
        return this.H.f().D(this.G.D);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    public void y(int i) {
        if (!this.H.g()) {
            this.H.e().i();
            this.H.f().j(this.G.H, i);
        } else if (this.H.c()) {
            io.realm.internal.q qVarF = this.H.f();
            qVarF.b().M(this.G.H, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
    public void y0(boolean z) {
        if (!this.H.g()) {
            this.H.e().i();
            this.H.f().x(this.G.D, z);
        } else if (this.H.c()) {
            io.realm.internal.q qVarF = this.H.f();
            qVarF.b().I(this.G.D, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Station, io.realm.InterfaceC1561k4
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
