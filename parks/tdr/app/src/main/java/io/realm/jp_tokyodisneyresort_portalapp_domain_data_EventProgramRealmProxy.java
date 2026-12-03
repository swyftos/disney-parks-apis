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
import jp.tokyodisneyresort.portalapp.domain.data.Area;
import jp.tokyodisneyresort.portalapp.domain.data.EventProgram;
import jp.tokyodisneyresort.portalapp.domain.data.EventProgramType;
import jp.tokyodisneyresort.portalapp.domain.data.MeetingPlace;
import jp.tokyodisneyresort.portalapp.domain.data.Venue;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxy extends EventProgram implements io.realm.internal.o, Y1 {
    private static final OsObjectSchemaInfo p = hn();
    private a m;
    private J<EventProgram> n;
    private W<RealmString> o;

    static final class a extends io.realm.internal.c {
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

        a(OsSchemaInfo osSchemaInfo) {
            super(12);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("EventProgram");
            this.e = a("id", "id", osObjectSchemaInfoB);
            this.f = a("name", "name", osObjectSchemaInfoB);
            this.g = a("nameKana", "nameKana", osObjectSchemaInfoB);
            this.h = a("parkTypeValue", "parkTypeValue", osObjectSchemaInfoB);
            this.i = a("area", "area", osObjectSchemaInfoB);
            this.j = a("sponsor", "sponsor", osObjectSchemaInfoB);
            this.k = a("insideMap", "insideMap", osObjectSchemaInfoB);
            this.l = a("images", "images", osObjectSchemaInfoB);
            this.m = a("thumbnail", "thumbnail", osObjectSchemaInfoB);
            this.n = a("type", "type", osObjectSchemaInfoB);
            this.o = a("venue", "venue", osObjectSchemaInfoB);
            this.p = a("meetingPlace", "meetingPlace", osObjectSchemaInfoB);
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
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxy() {
        this.n.k();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:19:0x00af  */
    /* JADX WARN: Code duplicated, block: B:21:0x00be  */
    /* JADX WARN: Code duplicated, block: B:22:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:26:0x00df  */
    /* JADX WARN: Code duplicated, block: B:27:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:29:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:33:0x0109  */
    /* JADX WARN: Code duplicated, block: B:34:0x010d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0115  */
    /* JADX WARN: Code duplicated, block: B:37:0x0119  */
    /* JADX WARN: Code duplicated, block: B:40:0x0133  */
    /* JADX WARN: Code duplicated, block: B:42:0x0137  */
    /* JADX WARN: Code duplicated, block: B:44:0x013f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0143  */
    public static EventProgram dn(M m, a aVar, EventProgram eventProgram, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Set<EnumC1610u> set2;
        Map map2;
        W<RealmString> images;
        EventProgramType type;
        EventProgramType eventProgramType;
        Venue venue;
        Venue venue2;
        MeetingPlace meetingPlace;
        MeetingPlace meetingPlace2;
        W<RealmString> images2;
        int i;
        RealmString realmString;
        RealmString realmString2;
        io.realm.internal.o oVar = map.get(eventProgram);
        if (oVar != null) {
            return (EventProgram) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(EventProgram.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(eventProgram.getId()));
        osObjectBuilder.n1(aVar.f, eventProgram.getName());
        osObjectBuilder.n1(aVar.g, eventProgram.getNameKana());
        osObjectBuilder.n1(aVar.h, eventProgram.getParkTypeValue());
        osObjectBuilder.n1(aVar.j, eventProgram.getSponsor());
        osObjectBuilder.b1(aVar.k, Boolean.valueOf(eventProgram.getInsideMap()));
        osObjectBuilder.n1(aVar.m, eventProgram.getThumbnail());
        jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxy jp_tokyodisneyresort_portalapp_domain_data_eventprogramrealmproxyNn = nn(m, osObjectBuilder.o1());
        map.put(eventProgram, jp_tokyodisneyresort_portalapp_domain_data_eventprogramrealmproxyNn);
        Area area = eventProgram.getArea();
        if (area != null) {
            Area area2 = (Area) map.get(area);
            if (area2 != null) {
                jp_tokyodisneyresort_portalapp_domain_data_eventprogramrealmproxyNn.P(area2);
            } else {
                m2 = m;
                z2 = z;
                Map map3 = map;
                set2 = set;
                jp_tokyodisneyresort_portalapp_domain_data_eventprogramrealmproxyNn.P(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.a) m.Y().h(Area.class), area, z2, map3, set2));
                map2 = map3;
            }
            images = eventProgram.getImages();
            if (images != null) {
                images2 = jp_tokyodisneyresort_portalapp_domain_data_eventprogramrealmproxyNn.getImages();
                images2.clear();
                for (i = 0; i < images.size(); i++) {
                    realmString = images.get(i);
                    realmString2 = (RealmString) map2.get(realmString);
                    if (realmString2 != null) {
                        images2.add(realmString2);
                    } else {
                        images2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m2.Y().h(RealmString.class), realmString, z2, map2, set2));
                    }
                }
            }
            type = eventProgram.getType();
            if (type == null) {
                jp_tokyodisneyresort_portalapp_domain_data_eventprogramrealmproxyNn.qf(null);
            } else {
                eventProgramType = (EventProgramType) map2.get(type);
                if (eventProgramType != null) {
                    jp_tokyodisneyresort_portalapp_domain_data_eventprogramrealmproxyNn.qf(eventProgramType);
                } else {
                    jp_tokyodisneyresort_portalapp_domain_data_eventprogramrealmproxyNn.qf(jp_tokyodisneyresort_portalapp_domain_data_EventProgramTypeRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_EventProgramTypeRealmProxy.a) m2.Y().h(EventProgramType.class), type, z2, map2, set2));
                }
            }
            venue = eventProgram.getVenue();
            if (venue == null) {
                jp_tokyodisneyresort_portalapp_domain_data_eventprogramrealmproxyNn.m7(null);
            } else {
                venue2 = (Venue) map2.get(venue);
                if (venue2 != null) {
                    jp_tokyodisneyresort_portalapp_domain_data_eventprogramrealmproxyNn.m7(venue2);
                } else {
                    jp_tokyodisneyresort_portalapp_domain_data_eventprogramrealmproxyNn.m7(jp_tokyodisneyresort_portalapp_domain_data_VenueRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_VenueRealmProxy.a) m2.Y().h(Venue.class), venue, z2, map2, set2));
                }
            }
            meetingPlace = eventProgram.getMeetingPlace();
            if (meetingPlace == null) {
                jp_tokyodisneyresort_portalapp_domain_data_eventprogramrealmproxyNn.Eb(null);
                return jp_tokyodisneyresort_portalapp_domain_data_eventprogramrealmproxyNn;
            }
            meetingPlace2 = (MeetingPlace) map2.get(meetingPlace);
            if (meetingPlace2 != null) {
                jp_tokyodisneyresort_portalapp_domain_data_eventprogramrealmproxyNn.Eb(meetingPlace2);
                return jp_tokyodisneyresort_portalapp_domain_data_eventprogramrealmproxyNn;
            }
            jp_tokyodisneyresort_portalapp_domain_data_eventprogramrealmproxyNn.Eb(jp_tokyodisneyresort_portalapp_domain_data_MeetingPlaceRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_MeetingPlaceRealmProxy.a) m2.Y().h(MeetingPlace.class), meetingPlace, z2, map2, set2));
            return jp_tokyodisneyresort_portalapp_domain_data_eventprogramrealmproxyNn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_eventprogramrealmproxyNn.P(null);
        m2 = m;
        z2 = z;
        map2 = map;
        set2 = set;
        images = eventProgram.getImages();
        if (images != null) {
            images2 = jp_tokyodisneyresort_portalapp_domain_data_eventprogramrealmproxyNn.getImages();
            images2.clear();
            while (i < images.size()) {
                realmString = images.get(i);
                realmString2 = (RealmString) map2.get(realmString);
                if (realmString2 != null) {
                    images2.add(realmString2);
                } else {
                    images2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m2.Y().h(RealmString.class), realmString, z2, map2, set2));
                }
            }
        }
        type = eventProgram.getType();
        if (type == null) {
            jp_tokyodisneyresort_portalapp_domain_data_eventprogramrealmproxyNn.qf(null);
        } else {
            eventProgramType = (EventProgramType) map2.get(type);
            if (eventProgramType != null) {
                jp_tokyodisneyresort_portalapp_domain_data_eventprogramrealmproxyNn.qf(eventProgramType);
            } else {
                jp_tokyodisneyresort_portalapp_domain_data_eventprogramrealmproxyNn.qf(jp_tokyodisneyresort_portalapp_domain_data_EventProgramTypeRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_EventProgramTypeRealmProxy.a) m2.Y().h(EventProgramType.class), type, z2, map2, set2));
            }
        }
        venue = eventProgram.getVenue();
        if (venue == null) {
            jp_tokyodisneyresort_portalapp_domain_data_eventprogramrealmproxyNn.m7(null);
        } else {
            venue2 = (Venue) map2.get(venue);
            if (venue2 != null) {
                jp_tokyodisneyresort_portalapp_domain_data_eventprogramrealmproxyNn.m7(venue2);
            } else {
                jp_tokyodisneyresort_portalapp_domain_data_eventprogramrealmproxyNn.m7(jp_tokyodisneyresort_portalapp_domain_data_VenueRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_VenueRealmProxy.a) m2.Y().h(Venue.class), venue, z2, map2, set2));
            }
        }
        meetingPlace = eventProgram.getMeetingPlace();
        if (meetingPlace == null) {
            jp_tokyodisneyresort_portalapp_domain_data_eventprogramrealmproxyNn.Eb(null);
            return jp_tokyodisneyresort_portalapp_domain_data_eventprogramrealmproxyNn;
        }
        meetingPlace2 = (MeetingPlace) map2.get(meetingPlace);
        if (meetingPlace2 != null) {
            jp_tokyodisneyresort_portalapp_domain_data_eventprogramrealmproxyNn.Eb(meetingPlace2);
            return jp_tokyodisneyresort_portalapp_domain_data_eventprogramrealmproxyNn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_eventprogramrealmproxyNn.Eb(jp_tokyodisneyresort_portalapp_domain_data_MeetingPlaceRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_MeetingPlaceRealmProxy.a) m2.Y().h(MeetingPlace.class), meetingPlace, z2, map2, set2));
        return jp_tokyodisneyresort_portalapp_domain_data_eventprogramrealmproxyNn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EventProgram en(M m, a aVar, EventProgram eventProgram, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((eventProgram instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(eventProgram)) {
            io.realm.internal.o oVar = (io.realm.internal.o) eventProgram;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return eventProgram;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(eventProgram);
        if (oVar2 != null) {
            return (EventProgram) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxy jp_tokyodisneyresort_portalapp_domain_data_eventprogramrealmproxy = null;
        if (z) {
            Table tableN1 = m.n1(EventProgram.class);
            long jG = tableN1.g(aVar.e, eventProgram.getId());
            if (jG == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jG), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_eventprogramrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxy();
                    map.put(eventProgram, jp_tokyodisneyresort_portalapp_domain_data_eventprogramrealmproxy);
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
        return z2 ? on(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_eventprogramrealmproxy, eventProgram, map, set) : dn(m, aVar, eventProgram, z, map, set);
    }

    public static a fn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EventProgram gn(EventProgram eventProgram, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        EventProgram eventProgram2;
        if (i > i2 || eventProgram == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(eventProgram);
        if (aVar == null) {
            eventProgram2 = new EventProgram();
            map.put(eventProgram, new io.realm.internal.o.a<>(i, eventProgram2));
        } else {
            if (i >= aVar.a) {
                return (EventProgram) aVar.b;
            }
            EventProgram eventProgram3 = (EventProgram) aVar.b;
            aVar.a = i;
            eventProgram2 = eventProgram3;
        }
        eventProgram2.d(eventProgram.getId());
        eventProgram2.b(eventProgram.getName());
        eventProgram2.R(eventProgram.getNameKana());
        eventProgram2.l(eventProgram.getParkTypeValue());
        int i3 = i + 1;
        eventProgram2.P(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.en(eventProgram.getArea(), i3, i2, map));
        eventProgram2.X(eventProgram.getSponsor());
        eventProgram2.t(eventProgram.getInsideMap());
        if (i == i2) {
            eventProgram2.U(null);
        } else {
            W<RealmString> images = eventProgram.getImages();
            W<RealmString> w = new W<>();
            eventProgram2.U(w);
            int size = images.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(images.get(i4), i3, i2, map));
            }
        }
        eventProgram2.S(eventProgram.getThumbnail());
        eventProgram2.qf(jp_tokyodisneyresort_portalapp_domain_data_EventProgramTypeRealmProxy.dn(eventProgram.getType(), i3, i2, map));
        eventProgram2.m7(jp_tokyodisneyresort_portalapp_domain_data_VenueRealmProxy.cn(eventProgram.getVenue(), i3, i2, map));
        eventProgram2.Eb(jp_tokyodisneyresort_portalapp_domain_data_MeetingPlaceRealmProxy.cn(eventProgram.getMeetingPlace(), i3, i2, map));
        return eventProgram2;
    }

    private static OsObjectSchemaInfo hn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "EventProgram", false, 12, 0);
        bVar.b("", "id", RealmFieldType.INTEGER, true, false, true);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "name", realmFieldType, false, false, true);
        bVar.b("", "nameKana", realmFieldType, false, false, true);
        bVar.b("", "parkTypeValue", realmFieldType, false, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.OBJECT;
        bVar.a("", "area", realmFieldType2, "Area");
        bVar.b("", "sponsor", realmFieldType, false, false, false);
        bVar.b("", "insideMap", RealmFieldType.BOOLEAN, false, false, true);
        bVar.a("", "images", RealmFieldType.LIST, "RealmString");
        bVar.b("", "thumbnail", realmFieldType, false, false, false);
        bVar.a("", "type", realmFieldType2, "EventProgramType");
        bVar.a("", "venue", realmFieldType2, "Venue");
        bVar.a("", "meetingPlace", realmFieldType2, "MeetingPlace");
        return bVar.d();
    }

    public static OsObjectSchemaInfo in() {
        return p;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, EventProgram eventProgram, Map<Z, Long> map) {
        if ((eventProgram instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(eventProgram)) {
            io.realm.internal.o oVar = (io.realm.internal.o) eventProgram;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EventProgram.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EventProgram.class);
        long j = aVar.e;
        Long lValueOf = Long.valueOf(eventProgram.getId());
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, eventProgram.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(eventProgram.getId()));
        } else {
            Table.Q(lValueOf);
        }
        map.put(eventProgram, Long.valueOf(jNativeFindFirstInt));
        String name = eventProgram.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        }
        String nameKana = eventProgram.getNameKana();
        if (nameKana != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
        }
        String parkTypeValue = eventProgram.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, parkTypeValue, false);
        }
        Area area = eventProgram.getArea();
        if (area != null) {
            Long lValueOf2 = map.get(area);
            if (lValueOf2 == null) {
                lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.hn(m, area, map));
            }
            Table.nativeSetLink(nativePtr, aVar.i, jNativeFindFirstInt, lValueOf2.longValue(), false);
        }
        String sponsor = eventProgram.getSponsor();
        if (sponsor != null) {
            Table.nativeSetString(nativePtr, aVar.j, jNativeFindFirstInt, sponsor, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.k, jNativeFindFirstInt, eventProgram.getInsideMap(), false);
        W<RealmString> images = eventProgram.getImages();
        if (images != null) {
            OsList osList = new OsList(tableN1.v(jNativeFindFirstInt), aVar.l);
            for (RealmString realmString : images) {
                Long lValueOf3 = map.get(realmString);
                if (lValueOf3 == null) {
                    lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString, map));
                }
                osList.k(lValueOf3.longValue());
            }
        }
        String thumbnail = eventProgram.getThumbnail();
        if (thumbnail != null) {
            Table.nativeSetString(nativePtr, aVar.m, jNativeFindFirstInt, thumbnail, false);
        }
        EventProgramType type = eventProgram.getType();
        if (type != null) {
            Long lValueOf4 = map.get(type);
            if (lValueOf4 == null) {
                lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EventProgramTypeRealmProxy.gn(m, type, map));
            }
            Table.nativeSetLink(nativePtr, aVar.n, jNativeFindFirstInt, lValueOf4.longValue(), false);
        }
        Venue venue = eventProgram.getVenue();
        if (venue != null) {
            Long lValueOf5 = map.get(venue);
            if (lValueOf5 == null) {
                lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_VenueRealmProxy.fn(m, venue, map));
            }
            Table.nativeSetLink(nativePtr, aVar.o, jNativeFindFirstInt, lValueOf5.longValue(), false);
        }
        MeetingPlace meetingPlace = eventProgram.getMeetingPlace();
        if (meetingPlace != null) {
            Long lValueOf6 = map.get(meetingPlace);
            if (lValueOf6 == null) {
                lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_MeetingPlaceRealmProxy.fn(m, meetingPlace, map));
            }
            Table.nativeSetLink(nativePtr, aVar.p, jNativeFindFirstInt, lValueOf6.longValue(), false);
        }
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(EventProgram.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EventProgram.class);
        long j = aVar.e;
        while (it.hasNext()) {
            EventProgram eventProgram = (EventProgram) it.next();
            if (!map.containsKey(eventProgram)) {
                if ((eventProgram instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(eventProgram)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) eventProgram;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(eventProgram, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                Long lValueOf = Long.valueOf(eventProgram.getId());
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, eventProgram.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(eventProgram.getId()));
                } else {
                    Table.Q(lValueOf);
                }
                map.put(eventProgram, Long.valueOf(jNativeFindFirstInt));
                String name = eventProgram.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                }
                String nameKana = eventProgram.getNameKana();
                if (nameKana != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
                }
                String parkTypeValue = eventProgram.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, parkTypeValue, false);
                }
                Area area = eventProgram.getArea();
                if (area != null) {
                    Long lValueOf2 = map.get(area);
                    if (lValueOf2 == null) {
                        lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.hn(m, area, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.i, jNativeFindFirstInt, lValueOf2.longValue(), false);
                }
                String sponsor = eventProgram.getSponsor();
                if (sponsor != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jNativeFindFirstInt, sponsor, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.k, jNativeFindFirstInt, eventProgram.getInsideMap(), false);
                W<RealmString> images = eventProgram.getImages();
                if (images != null) {
                    OsList osList = new OsList(tableN1.v(jNativeFindFirstInt), aVar.l);
                    for (RealmString realmString : images) {
                        Long lValueOf3 = map.get(realmString);
                        if (lValueOf3 == null) {
                            lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString, map));
                        }
                        osList.k(lValueOf3.longValue());
                    }
                }
                String thumbnail = eventProgram.getThumbnail();
                if (thumbnail != null) {
                    Table.nativeSetString(nativePtr, aVar.m, jNativeFindFirstInt, thumbnail, false);
                }
                EventProgramType type = eventProgram.getType();
                if (type != null) {
                    Long lValueOf4 = map.get(type);
                    if (lValueOf4 == null) {
                        lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EventProgramTypeRealmProxy.gn(m, type, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.n, jNativeFindFirstInt, lValueOf4.longValue(), false);
                }
                Venue venue = eventProgram.getVenue();
                if (venue != null) {
                    Long lValueOf5 = map.get(venue);
                    if (lValueOf5 == null) {
                        lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_VenueRealmProxy.fn(m, venue, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.o, jNativeFindFirstInt, lValueOf5.longValue(), false);
                }
                MeetingPlace meetingPlace = eventProgram.getMeetingPlace();
                if (meetingPlace != null) {
                    Long lValueOf6 = map.get(meetingPlace);
                    if (lValueOf6 == null) {
                        lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_MeetingPlaceRealmProxy.fn(m, meetingPlace, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.p, jNativeFindFirstInt, lValueOf6.longValue(), false);
                }
                j = j2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long ln(M m, EventProgram eventProgram, Map<Z, Long> map) {
        if ((eventProgram instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(eventProgram)) {
            io.realm.internal.o oVar = (io.realm.internal.o) eventProgram;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EventProgram.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EventProgram.class);
        long j = aVar.e;
        eventProgram.getId();
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, eventProgram.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(eventProgram.getId()));
        }
        map.put(eventProgram, Long.valueOf(jNativeFindFirstInt));
        String name = eventProgram.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
        }
        String nameKana = eventProgram.getNameKana();
        if (nameKana != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
        }
        String parkTypeValue = eventProgram.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, parkTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jNativeFindFirstInt, false);
        }
        Area area = eventProgram.getArea();
        if (area != null) {
            Long lValueOf = map.get(area);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.jn(m, area, map));
            }
            Table.nativeSetLink(nativePtr, aVar.i, jNativeFindFirstInt, lValueOf.longValue(), false);
        } else {
            Table.nativeNullifyLink(nativePtr, aVar.i, jNativeFindFirstInt);
        }
        String sponsor = eventProgram.getSponsor();
        if (sponsor != null) {
            Table.nativeSetString(nativePtr, aVar.j, jNativeFindFirstInt, sponsor, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.j, jNativeFindFirstInt, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.k, jNativeFindFirstInt, eventProgram.getInsideMap(), false);
        OsList osList = new OsList(tableN1.v(jNativeFindFirstInt), aVar.l);
        W<RealmString> images = eventProgram.getImages();
        if (images == null || images.size() != osList.Y()) {
            osList.K();
            if (images != null) {
                for (RealmString realmString : images) {
                    Long lValueOf2 = map.get(realmString);
                    if (lValueOf2 == null) {
                        lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString, map));
                    }
                    osList.k(lValueOf2.longValue());
                }
            }
        } else {
            int size = images.size();
            for (int i = 0; i < size; i++) {
                RealmString realmString2 = images.get(i);
                Long lValueOf3 = map.get(realmString2);
                if (lValueOf3 == null) {
                    lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString2, map));
                }
                osList.V(i, lValueOf3.longValue());
            }
        }
        String thumbnail = eventProgram.getThumbnail();
        if (thumbnail != null) {
            Table.nativeSetString(nativePtr, aVar.m, jNativeFindFirstInt, thumbnail, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.m, jNativeFindFirstInt, false);
        }
        EventProgramType type = eventProgram.getType();
        if (type != null) {
            Long lValueOf4 = map.get(type);
            if (lValueOf4 == null) {
                lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EventProgramTypeRealmProxy.in(m, type, map));
            }
            Table.nativeSetLink(nativePtr, aVar.n, jNativeFindFirstInt, lValueOf4.longValue(), false);
        } else {
            Table.nativeNullifyLink(nativePtr, aVar.n, jNativeFindFirstInt);
        }
        Venue venue = eventProgram.getVenue();
        if (venue != null) {
            Long lValueOf5 = map.get(venue);
            if (lValueOf5 == null) {
                lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_VenueRealmProxy.hn(m, venue, map));
            }
            Table.nativeSetLink(nativePtr, aVar.o, jNativeFindFirstInt, lValueOf5.longValue(), false);
        } else {
            Table.nativeNullifyLink(nativePtr, aVar.o, jNativeFindFirstInt);
        }
        MeetingPlace meetingPlace = eventProgram.getMeetingPlace();
        if (meetingPlace == null) {
            Table.nativeNullifyLink(nativePtr, aVar.p, jNativeFindFirstInt);
            return jNativeFindFirstInt;
        }
        Long lValueOf6 = map.get(meetingPlace);
        if (lValueOf6 == null) {
            lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_MeetingPlaceRealmProxy.hn(m, meetingPlace, map));
        }
        Table.nativeSetLink(nativePtr, aVar.p, jNativeFindFirstInt, lValueOf6.longValue(), false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void mn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table table;
        long j;
        long j2;
        long j3;
        Table tableN1 = m.n1(EventProgram.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EventProgram.class);
        long j4 = aVar.e;
        while (it.hasNext()) {
            EventProgram eventProgram = (EventProgram) it.next();
            if (!map.containsKey(eventProgram)) {
                if ((eventProgram instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(eventProgram)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) eventProgram;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(eventProgram, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                eventProgram.getId();
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j4, eventProgram.getId());
                long j9 = j4;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j9, Long.valueOf(eventProgram.getId()));
                }
                map.put(eventProgram, Long.valueOf(jNativeFindFirstInt));
                String name = eventProgram.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
                }
                String nameKana = eventProgram.getNameKana();
                if (nameKana != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
                }
                String parkTypeValue = eventProgram.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, parkTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jNativeFindFirstInt, false);
                }
                Area area = eventProgram.getArea();
                if (area != null) {
                    Long lValueOf = map.get(area);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.jn(m, area, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.i, jNativeFindFirstInt, lValueOf.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.i, jNativeFindFirstInt);
                }
                String sponsor = eventProgram.getSponsor();
                if (sponsor != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jNativeFindFirstInt, sponsor, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, jNativeFindFirstInt, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.k, jNativeFindFirstInt, eventProgram.getInsideMap(), false);
                OsList osList = new OsList(tableN1.v(jNativeFindFirstInt), aVar.l);
                W<RealmString> images = eventProgram.getImages();
                if (images == null || images.size() != osList.Y()) {
                    table = tableN1;
                    j = nativePtr;
                    j2 = jNativeFindFirstInt;
                    osList.K();
                    if (images != null) {
                        for (RealmString realmString : images) {
                            Long lValueOf2 = map.get(realmString);
                            if (lValueOf2 == null) {
                                lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString, map));
                            }
                            osList.k(lValueOf2.longValue());
                        }
                    }
                } else {
                    int size = images.size();
                    int i = 0;
                    while (i < size) {
                        RealmString realmString2 = images.get(i);
                        Long lValueOf3 = map.get(realmString2);
                        if (lValueOf3 == null) {
                            lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString2, map));
                        }
                        osList.V(i, lValueOf3.longValue());
                        i++;
                        images = images;
                        tableN1 = tableN1;
                        nativePtr = nativePtr;
                        jNativeFindFirstInt = jNativeFindFirstInt;
                    }
                    table = tableN1;
                    j = nativePtr;
                    j2 = jNativeFindFirstInt;
                }
                String thumbnail = eventProgram.getThumbnail();
                if (thumbnail != null) {
                    nativePtr = j;
                    j3 = j2;
                    Table.nativeSetString(nativePtr, aVar.m, j3, thumbnail, false);
                } else {
                    nativePtr = j;
                    j3 = j2;
                    Table.nativeSetNull(nativePtr, aVar.m, j3, false);
                }
                EventProgramType type = eventProgram.getType();
                if (type != null) {
                    Long lValueOf4 = map.get(type);
                    if (lValueOf4 == null) {
                        lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EventProgramTypeRealmProxy.in(m, type, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.n, j3, lValueOf4.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.n, j3);
                }
                Venue venue = eventProgram.getVenue();
                if (venue != null) {
                    Long lValueOf5 = map.get(venue);
                    if (lValueOf5 == null) {
                        lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_VenueRealmProxy.hn(m, venue, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.o, j3, lValueOf5.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.o, j3);
                }
                MeetingPlace meetingPlace = eventProgram.getMeetingPlace();
                if (meetingPlace != null) {
                    Long lValueOf6 = map.get(meetingPlace);
                    if (lValueOf6 == null) {
                        lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_MeetingPlaceRealmProxy.hn(m, meetingPlace, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.p, j3, lValueOf6.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.p, j3);
                }
                j4 = j9;
                tableN1 = table;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxy nn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(EventProgram.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxy jp_tokyodisneyresort_portalapp_domain_data_eventprogramrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_eventprogramrealmproxy;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0086  */
    /* JADX WARN: Code duplicated, block: B:15:0x0092  */
    /* JADX WARN: Code duplicated, block: B:17:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:18:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:21:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:24:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:25:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:28:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:31:0x010d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0113  */
    /* JADX WARN: Code duplicated, block: B:34:0x011b  */
    /* JADX WARN: Code duplicated, block: B:35:0x0121  */
    /* JADX WARN: Code duplicated, block: B:38:0x013e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0144  */
    /* JADX WARN: Code duplicated, block: B:41:0x014c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0152  */
    static EventProgram on(M m, a aVar, EventProgram eventProgram, EventProgram eventProgram2, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        W<RealmString> images;
        EventProgramType type;
        EventProgramType eventProgramType;
        Venue venue;
        Venue venue2;
        MeetingPlace meetingPlace;
        MeetingPlace meetingPlace2;
        W w;
        int i;
        RealmString realmString;
        RealmString realmString2;
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(EventProgram.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(eventProgram2.getId()));
        osObjectBuilder.n1(aVar.f, eventProgram2.getName());
        osObjectBuilder.n1(aVar.g, eventProgram2.getNameKana());
        osObjectBuilder.n1(aVar.h, eventProgram2.getParkTypeValue());
        Area area = eventProgram2.getArea();
        if (area != null) {
            Area area2 = (Area) map.get(area);
            if (area2 != null) {
                osObjectBuilder.l1(aVar.i, area2);
            } else {
                m2 = m;
                map2 = map;
                set2 = set;
                osObjectBuilder.l1(aVar.i, jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.a) m.Y().h(Area.class), area, true, map2, set2));
            }
            osObjectBuilder.n1(aVar.j, eventProgram2.getSponsor());
            osObjectBuilder.b1(aVar.k, Boolean.valueOf(eventProgram2.getInsideMap()));
            images = eventProgram2.getImages();
            if (images != null) {
                w = new W();
                for (i = 0; i < images.size(); i++) {
                    realmString = images.get(i);
                    realmString2 = (RealmString) map2.get(realmString);
                    if (realmString2 != null) {
                        w.add(realmString2);
                    } else {
                        w.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m2.Y().h(RealmString.class), realmString, true, map2, set2));
                    }
                }
                osObjectBuilder.m1(aVar.l, w);
            } else {
                osObjectBuilder.m1(aVar.l, new W());
            }
            osObjectBuilder.n1(aVar.m, eventProgram2.getThumbnail());
            type = eventProgram2.getType();
            if (type == null) {
                osObjectBuilder.k1(aVar.n);
            } else {
                eventProgramType = (EventProgramType) map2.get(type);
                if (eventProgramType != null) {
                    osObjectBuilder.l1(aVar.n, eventProgramType);
                } else {
                    osObjectBuilder.l1(aVar.n, jp_tokyodisneyresort_portalapp_domain_data_EventProgramTypeRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_EventProgramTypeRealmProxy.a) m2.Y().h(EventProgramType.class), type, true, map2, set2));
                }
            }
            venue = eventProgram2.getVenue();
            if (venue == null) {
                osObjectBuilder.k1(aVar.o);
            } else {
                venue2 = (Venue) map2.get(venue);
                if (venue2 != null) {
                    osObjectBuilder.l1(aVar.o, venue2);
                } else {
                    osObjectBuilder.l1(aVar.o, jp_tokyodisneyresort_portalapp_domain_data_VenueRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_VenueRealmProxy.a) m2.Y().h(Venue.class), venue, true, map2, set2));
                }
            }
            meetingPlace = eventProgram2.getMeetingPlace();
            if (meetingPlace == null) {
                osObjectBuilder.k1(aVar.p);
            } else {
                meetingPlace2 = (MeetingPlace) map2.get(meetingPlace);
                if (meetingPlace2 != null) {
                    osObjectBuilder.l1(aVar.p, meetingPlace2);
                } else {
                    osObjectBuilder.l1(aVar.p, jp_tokyodisneyresort_portalapp_domain_data_MeetingPlaceRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_MeetingPlaceRealmProxy.a) m2.Y().h(MeetingPlace.class), meetingPlace, true, map2, set2));
                }
            }
            osObjectBuilder.p1();
            return eventProgram;
        }
        osObjectBuilder.k1(aVar.i);
        m2 = m;
        map2 = map;
        set2 = set;
        osObjectBuilder.n1(aVar.j, eventProgram2.getSponsor());
        osObjectBuilder.b1(aVar.k, Boolean.valueOf(eventProgram2.getInsideMap()));
        images = eventProgram2.getImages();
        if (images != null) {
            w = new W();
            while (i < images.size()) {
                realmString = images.get(i);
                realmString2 = (RealmString) map2.get(realmString);
                if (realmString2 != null) {
                    w.add(realmString2);
                } else {
                    w.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m2.Y().h(RealmString.class), realmString, true, map2, set2));
                }
            }
            osObjectBuilder.m1(aVar.l, w);
        } else {
            osObjectBuilder.m1(aVar.l, new W());
        }
        osObjectBuilder.n1(aVar.m, eventProgram2.getThumbnail());
        type = eventProgram2.getType();
        if (type == null) {
            osObjectBuilder.k1(aVar.n);
        } else {
            eventProgramType = (EventProgramType) map2.get(type);
            if (eventProgramType != null) {
                osObjectBuilder.l1(aVar.n, eventProgramType);
            } else {
                osObjectBuilder.l1(aVar.n, jp_tokyodisneyresort_portalapp_domain_data_EventProgramTypeRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_EventProgramTypeRealmProxy.a) m2.Y().h(EventProgramType.class), type, true, map2, set2));
            }
        }
        venue = eventProgram2.getVenue();
        if (venue == null) {
            osObjectBuilder.k1(aVar.o);
        } else {
            venue2 = (Venue) map2.get(venue);
            if (venue2 != null) {
                osObjectBuilder.l1(aVar.o, venue2);
            } else {
                osObjectBuilder.l1(aVar.o, jp_tokyodisneyresort_portalapp_domain_data_VenueRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_VenueRealmProxy.a) m2.Y().h(Venue.class), venue, true, map2, set2));
            }
        }
        meetingPlace = eventProgram2.getMeetingPlace();
        if (meetingPlace == null) {
            osObjectBuilder.k1(aVar.p);
        } else {
            meetingPlace2 = (MeetingPlace) map2.get(meetingPlace);
            if (meetingPlace2 != null) {
                osObjectBuilder.l1(aVar.p, meetingPlace2);
            } else {
                osObjectBuilder.l1(aVar.p, jp_tokyodisneyresort_portalapp_domain_data_MeetingPlaceRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_MeetingPlaceRealmProxy.a) m2.Y().h(MeetingPlace.class), meetingPlace, true, map2, set2));
            }
        }
        osObjectBuilder.p1();
        return eventProgram;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EventProgram, io.realm.Y1
    /* JADX INFO: renamed from: Df */
    public MeetingPlace getMeetingPlace() {
        this.n.e().i();
        if (this.n.f().N(this.m.p)) {
            return null;
        }
        return (MeetingPlace) this.n.e().Q(MeetingPlace.class, this.n.f().q(this.m.p), false, Collections.EMPTY_LIST);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.EventProgram, io.realm.Y1
    public void Eb(MeetingPlace meetingPlace) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.n.e();
        if (!this.n.g()) {
            this.n.e().i();
            if (meetingPlace == 0) {
                this.n.f().J(this.m.p);
                return;
            } else {
                this.n.b(meetingPlace);
                this.n.f().i(this.m.p, ((io.realm.internal.o) meetingPlace).wd().f().T());
                return;
            }
        }
        if (this.n.c()) {
            if (this.n.d().contains("meetingPlace")) {
                abstractC1490c0 = meetingPlace;
                return;
            }
            if (meetingPlace != 0) {
                boolean zWm = AbstractC1490c0.Wm(meetingPlace);
                abstractC1490c0 = meetingPlace;
                if (!zWm) {
                    abstractC1490c0 = (MeetingPlace) m.Z0(meetingPlace, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.n.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.m.p);
            } else {
                this.n.b(abstractC1490c0);
                qVarF.b().L(this.m.p, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.n != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.m = (a) dVar.c();
        J<EventProgram> j = new J<>(this);
        this.n = j;
        j.m(dVar.e());
        this.n.n(dVar.f());
        this.n.j(dVar.b());
        this.n.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EventProgram, io.realm.Y1
    /* JADX INFO: renamed from: M */
    public Area getArea() {
        this.n.e().i();
        if (this.n.f().N(this.m.i)) {
            return null;
        }
        return (Area) this.n.e().Q(Area.class, this.n.f().q(this.m.i), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EventProgram, io.realm.Y1
    /* JADX INFO: renamed from: O */
    public String getThumbnail() {
        this.n.e().i();
        return this.n.f().O(this.m.m);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EventProgram, io.realm.Y1
    /* JADX INFO: renamed from: O2 */
    public Venue getVenue() {
        this.n.e().i();
        if (this.n.f().N(this.m.o)) {
            return null;
        }
        return (Venue) this.n.e().Q(Venue.class, this.n.f().q(this.m.o), false, Collections.EMPTY_LIST);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.EventProgram, io.realm.Y1
    public void P(Area area) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.n.e();
        if (!this.n.g()) {
            this.n.e().i();
            if (area == 0) {
                this.n.f().J(this.m.i);
                return;
            } else {
                this.n.b(area);
                this.n.f().i(this.m.i, ((io.realm.internal.o) area).wd().f().T());
                return;
            }
        }
        if (this.n.c()) {
            if (this.n.d().contains("area")) {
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
            io.realm.internal.q qVarF = this.n.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.m.i);
            } else {
                this.n.b(abstractC1490c0);
                qVarF.b().L(this.m.i, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EventProgram, io.realm.Y1
    /* JADX INFO: renamed from: Q */
    public String getNameKana() {
        this.n.e().i();
        return this.n.f().O(this.m.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EventProgram, io.realm.Y1
    public void R(String str) {
        if (!this.n.g()) {
            this.n.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'nameKana' to null.");
            }
            this.n.f().a(this.m.g, str);
            return;
        }
        if (this.n.c()) {
            io.realm.internal.q qVarF = this.n.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'nameKana' to null.");
            }
            qVarF.b().O(this.m.g, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EventProgram, io.realm.Y1
    public void S(String str) {
        if (!this.n.g()) {
            this.n.e().i();
            if (str == null) {
                this.n.f().n(this.m.m);
                return;
            } else {
                this.n.f().a(this.m.m, str);
                return;
            }
        }
        if (this.n.c()) {
            io.realm.internal.q qVarF = this.n.f();
            if (str == null) {
                qVarF.b().N(this.m.m, qVarF.T(), true);
            } else {
                qVarF.b().O(this.m.m, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EventProgram, io.realm.Y1
    public void U(W<RealmString> w) {
        int i = 0;
        if (this.n.g()) {
            if (!this.n.c() || this.n.d().contains("images")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.n.e();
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
        this.n.e().i();
        OsList osListG = this.n.f().G(this.m.l);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.n.b(z);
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
            this.n.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EventProgram, io.realm.Y1
    /* JADX INFO: renamed from: W */
    public String getSponsor() {
        this.n.e().i();
        return this.n.f().O(this.m.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EventProgram, io.realm.Y1
    public void X(String str) {
        if (!this.n.g()) {
            this.n.e().i();
            if (str == null) {
                this.n.f().n(this.m.j);
                return;
            } else {
                this.n.f().a(this.m.j, str);
                return;
            }
        }
        if (this.n.c()) {
            io.realm.internal.q qVarF = this.n.f();
            if (str == null) {
                qVarF.b().N(this.m.j, qVarF.T(), true);
            } else {
                qVarF.b().O(this.m.j, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EventProgram, io.realm.Y1
    /* JADX INFO: renamed from: Z */
    public W<RealmString> getImages() {
        this.n.e().i();
        W<RealmString> w = this.o;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.n.f().G(this.m.l), this.n.e());
        this.o = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EventProgram, io.realm.Y1
    /* JADX INFO: renamed from: a */
    public long getId() {
        this.n.e().i();
        return this.n.f().E(this.m.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EventProgram, io.realm.Y1
    public void b(String str) {
        if (!this.n.g()) {
            this.n.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            this.n.f().a(this.m.f, str);
            return;
        }
        if (this.n.c()) {
            io.realm.internal.q qVarF = this.n.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            qVarF.b().O(this.m.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EventProgram, io.realm.Y1
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.n.e().i();
        return this.n.f().O(this.m.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EventProgram, io.realm.Y1
    public void d(long j) {
        if (this.n.g()) {
            return;
        }
        this.n.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EventProgram, io.realm.Y1
    /* JADX INFO: renamed from: k */
    public String getParkTypeValue() {
        this.n.e().i();
        return this.n.f().O(this.m.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EventProgram, io.realm.Y1
    public void l(String str) {
        if (!this.n.g()) {
            this.n.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'parkTypeValue' to null.");
            }
            this.n.f().a(this.m.h, str);
            return;
        }
        if (this.n.c()) {
            io.realm.internal.q qVarF = this.n.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'parkTypeValue' to null.");
            }
            qVarF.b().O(this.m.h, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EventProgram, io.realm.Y1
    /* JADX INFO: renamed from: m3 */
    public EventProgramType getType() {
        this.n.e().i();
        if (this.n.f().N(this.m.n)) {
            return null;
        }
        return (EventProgramType) this.n.e().Q(EventProgramType.class, this.n.f().q(this.m.n), false, Collections.EMPTY_LIST);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.EventProgram, io.realm.Y1
    public void m7(Venue venue) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.n.e();
        if (!this.n.g()) {
            this.n.e().i();
            if (venue == 0) {
                this.n.f().J(this.m.o);
                return;
            } else {
                this.n.b(venue);
                this.n.f().i(this.m.o, ((io.realm.internal.o) venue).wd().f().T());
                return;
            }
        }
        if (this.n.c()) {
            if (this.n.d().contains("venue")) {
                abstractC1490c0 = venue;
                return;
            }
            if (venue != 0) {
                boolean zWm = AbstractC1490c0.Wm(venue);
                abstractC1490c0 = venue;
                if (!zWm) {
                    abstractC1490c0 = (Venue) m.Z0(venue, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.n.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.m.o);
            } else {
                this.n.b(abstractC1490c0);
                qVarF.b().L(this.m.o, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.EventProgram, io.realm.Y1
    public void qf(EventProgramType eventProgramType) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.n.e();
        if (!this.n.g()) {
            this.n.e().i();
            if (eventProgramType == 0) {
                this.n.f().J(this.m.n);
                return;
            } else {
                this.n.b(eventProgramType);
                this.n.f().i(this.m.n, ((io.realm.internal.o) eventProgramType).wd().f().T());
                return;
            }
        }
        if (this.n.c()) {
            if (this.n.d().contains("type")) {
                abstractC1490c0 = eventProgramType;
                return;
            }
            if (eventProgramType != 0) {
                boolean zWm = AbstractC1490c0.Wm(eventProgramType);
                abstractC1490c0 = eventProgramType;
                if (!zWm) {
                    abstractC1490c0 = (EventProgramType) m.b1(eventProgramType, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.n.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.m.n);
            } else {
                this.n.b(abstractC1490c0);
                qVarF.b().L(this.m.n, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EventProgram, io.realm.Y1
    /* JADX INFO: renamed from: s */
    public boolean getInsideMap() {
        this.n.e().i();
        return this.n.f().D(this.m.k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EventProgram, io.realm.Y1
    public void t(boolean z) {
        if (!this.n.g()) {
            this.n.e().i();
            this.n.f().x(this.m.k, z);
        } else if (this.n.c()) {
            io.realm.internal.q qVarF = this.n.f();
            qVarF.b().I(this.m.k, qVarF.T(), z, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.n;
    }
}
