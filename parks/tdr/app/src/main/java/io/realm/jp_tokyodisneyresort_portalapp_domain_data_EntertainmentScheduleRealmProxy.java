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
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingHour;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentSchedule;
import jp.tokyodisneyresort.portalapp.domain.data.FacilityScheduleAnnotaion;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy extends EntertainmentSchedule implements io.realm.internal.o, L1 {
    private static final OsObjectSchemaInfo o = kn();
    private a k;
    private J<EntertainmentSchedule> l;
    private W<FacilityScheduleAnnotaion> m;
    private W<EntertainmentOperatingHour> n;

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

        a(OsSchemaInfo osSchemaInfo) {
            super(10);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("EntertainmentSchedule");
            this.e = a("id", "id", osObjectSchemaInfoB);
            this.f = a("facilityCode", "facilityCode", osObjectSchemaInfoB);
            this.g = a("parkTypeValue", "parkTypeValue", osObjectSchemaInfoB);
            this.h = a("name", "name", osObjectSchemaInfoB);
            this.i = a("area", "area", osObjectSchemaInfoB);
            this.j = a("annotations", "annotations", osObjectSchemaInfoB);
            this.k = a("isShowRestaurant", "isShowRestaurant", osObjectSchemaInfoB);
            this.l = a("showRestaurantMessage", "showRestaurantMessage", osObjectSchemaInfoB);
            this.m = a("operatingHours", "operatingHours", osObjectSchemaInfoB);
            this.n = a("entryRequestStatusValue", "entryRequestStatusValue", osObjectSchemaInfoB);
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
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy() {
        this.l.k();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x009e  */
    /* JADX WARN: Code duplicated, block: B:19:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:21:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:22:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:26:0x00db  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:31:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:32:0x00fb  */
    public static EntertainmentSchedule gn(M m, a aVar, EntertainmentSchedule entertainmentSchedule, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Set<EnumC1610u> set2;
        Map map2;
        W<FacilityScheduleAnnotaion> annotations;
        int i;
        W<EntertainmentOperatingHour> operatingHours;
        W<EntertainmentOperatingHour> operatingHours2;
        EntertainmentOperatingHour entertainmentOperatingHour;
        EntertainmentOperatingHour entertainmentOperatingHour2;
        W<FacilityScheduleAnnotaion> annotations2;
        int i2;
        FacilityScheduleAnnotaion facilityScheduleAnnotaion;
        FacilityScheduleAnnotaion facilityScheduleAnnotaion2;
        io.realm.internal.o oVar = map.get(entertainmentSchedule);
        if (oVar != null) {
            return (EntertainmentSchedule) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(EntertainmentSchedule.class), set);
        osObjectBuilder.i1(aVar.e, entertainmentSchedule.getId());
        osObjectBuilder.n1(aVar.f, entertainmentSchedule.getFacilityCode());
        osObjectBuilder.n1(aVar.g, entertainmentSchedule.getParkTypeValue());
        osObjectBuilder.n1(aVar.h, entertainmentSchedule.getName());
        osObjectBuilder.b1(aVar.k, Boolean.valueOf(entertainmentSchedule.getIsShowRestaurant()));
        osObjectBuilder.n1(aVar.l, entertainmentSchedule.getShowRestaurantMessage());
        osObjectBuilder.n1(aVar.n, entertainmentSchedule.getEntryRequestStatusValue());
        jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy jp_tokyodisneyresort_portalapp_domain_data_entertainmentschedulerealmproxyQn = qn(m, osObjectBuilder.o1());
        map.put(entertainmentSchedule, jp_tokyodisneyresort_portalapp_domain_data_entertainmentschedulerealmproxyQn);
        Area area = entertainmentSchedule.getArea();
        if (area != null) {
            Area area2 = (Area) map.get(area);
            if (area2 != null) {
                jp_tokyodisneyresort_portalapp_domain_data_entertainmentschedulerealmproxyQn.P(area2);
            } else {
                m2 = m;
                z2 = z;
                Map map3 = map;
                set2 = set;
                jp_tokyodisneyresort_portalapp_domain_data_entertainmentschedulerealmproxyQn.P(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.a) m.Y().h(Area.class), area, z2, map3, set2));
                map2 = map3;
            }
            annotations = entertainmentSchedule.getAnnotations();
            if (annotations != null) {
                annotations2 = jp_tokyodisneyresort_portalapp_domain_data_entertainmentschedulerealmproxyQn.getAnnotations();
                annotations2.clear();
                for (i2 = 0; i2 < annotations.size(); i2++) {
                    facilityScheduleAnnotaion = annotations.get(i2);
                    facilityScheduleAnnotaion2 = (FacilityScheduleAnnotaion) map2.get(facilityScheduleAnnotaion);
                    if (facilityScheduleAnnotaion2 != null) {
                        annotations2.add(facilityScheduleAnnotaion2);
                    } else {
                        annotations2.add(jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy.a) m2.Y().h(FacilityScheduleAnnotaion.class), facilityScheduleAnnotaion, z2, map2, set2));
                    }
                }
            }
            operatingHours = entertainmentSchedule.getOperatingHours();
            if (operatingHours != null) {
                operatingHours2 = jp_tokyodisneyresort_portalapp_domain_data_entertainmentschedulerealmproxyQn.getOperatingHours();
                operatingHours2.clear();
                for (i = 0; i < operatingHours.size(); i++) {
                    entertainmentOperatingHour = operatingHours.get(i);
                    entertainmentOperatingHour2 = (EntertainmentOperatingHour) map2.get(entertainmentOperatingHour);
                    if (entertainmentOperatingHour2 != null) {
                        operatingHours2.add(entertainmentOperatingHour2);
                    } else {
                        operatingHours2.add(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingHourRealmProxy.en(m2, (jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingHourRealmProxy.a) m2.Y().h(EntertainmentOperatingHour.class), entertainmentOperatingHour, z2, map2, set2));
                    }
                }
            }
            return jp_tokyodisneyresort_portalapp_domain_data_entertainmentschedulerealmproxyQn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_entertainmentschedulerealmproxyQn.P(null);
        m2 = m;
        z2 = z;
        map2 = map;
        set2 = set;
        annotations = entertainmentSchedule.getAnnotations();
        if (annotations != null) {
            annotations2 = jp_tokyodisneyresort_portalapp_domain_data_entertainmentschedulerealmproxyQn.getAnnotations();
            annotations2.clear();
            while (i2 < annotations.size()) {
                facilityScheduleAnnotaion = annotations.get(i2);
                facilityScheduleAnnotaion2 = (FacilityScheduleAnnotaion) map2.get(facilityScheduleAnnotaion);
                if (facilityScheduleAnnotaion2 != null) {
                    annotations2.add(facilityScheduleAnnotaion2);
                } else {
                    annotations2.add(jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy.a) m2.Y().h(FacilityScheduleAnnotaion.class), facilityScheduleAnnotaion, z2, map2, set2));
                }
            }
        }
        operatingHours = entertainmentSchedule.getOperatingHours();
        if (operatingHours != null) {
            operatingHours2 = jp_tokyodisneyresort_portalapp_domain_data_entertainmentschedulerealmproxyQn.getOperatingHours();
            operatingHours2.clear();
            while (i < operatingHours.size()) {
                entertainmentOperatingHour = operatingHours.get(i);
                entertainmentOperatingHour2 = (EntertainmentOperatingHour) map2.get(entertainmentOperatingHour);
                if (entertainmentOperatingHour2 != null) {
                    operatingHours2.add(entertainmentOperatingHour2);
                } else {
                    operatingHours2.add(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingHourRealmProxy.en(m2, (jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingHourRealmProxy.a) m2.Y().h(EntertainmentOperatingHour.class), entertainmentOperatingHour, z2, map2, set2));
                }
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_data_entertainmentschedulerealmproxyQn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntertainmentSchedule hn(M m, a aVar, EntertainmentSchedule entertainmentSchedule, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((entertainmentSchedule instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entertainmentSchedule)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entertainmentSchedule;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return entertainmentSchedule;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(entertainmentSchedule);
        if (oVar2 != null) {
            return (EntertainmentSchedule) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy jp_tokyodisneyresort_portalapp_domain_data_entertainmentschedulerealmproxy = null;
        if (z) {
            Table tableN1 = m.n1(EntertainmentSchedule.class);
            long j = aVar.e;
            Long id = entertainmentSchedule.getId();
            long jH = id == null ? tableN1.h(j) : tableN1.g(j, id.longValue());
            if (jH == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jH), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_entertainmentschedulerealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy();
                    map.put(entertainmentSchedule, jp_tokyodisneyresort_portalapp_domain_data_entertainmentschedulerealmproxy);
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
        return z2 ? rn(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_entertainmentschedulerealmproxy, entertainmentSchedule, map, set) : gn(m, aVar, entertainmentSchedule, z, map, set);
    }

    public static a in(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntertainmentSchedule jn(EntertainmentSchedule entertainmentSchedule, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        EntertainmentSchedule entertainmentSchedule2;
        if (i > i2 || entertainmentSchedule == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(entertainmentSchedule);
        if (aVar == null) {
            entertainmentSchedule2 = new EntertainmentSchedule();
            map.put(entertainmentSchedule, new io.realm.internal.o.a<>(i, entertainmentSchedule2));
        } else {
            if (i >= aVar.a) {
                return (EntertainmentSchedule) aVar.b;
            }
            EntertainmentSchedule entertainmentSchedule3 = (EntertainmentSchedule) aVar.b;
            aVar.a = i;
            entertainmentSchedule2 = entertainmentSchedule3;
        }
        entertainmentSchedule2.n5(entertainmentSchedule.getId());
        entertainmentSchedule2.g(entertainmentSchedule.getFacilityCode());
        entertainmentSchedule2.l(entertainmentSchedule.getParkTypeValue());
        entertainmentSchedule2.b(entertainmentSchedule.getName());
        int i3 = i + 1;
        entertainmentSchedule2.P(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.en(entertainmentSchedule.getArea(), i3, i2, map));
        if (i == i2) {
            entertainmentSchedule2.h3(null);
        } else {
            W<FacilityScheduleAnnotaion> annotations = entertainmentSchedule.getAnnotations();
            W<FacilityScheduleAnnotaion> w = new W<>();
            entertainmentSchedule2.h3(w);
            int size = annotations.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy.dn(annotations.get(i4), i3, i2, map));
            }
        }
        entertainmentSchedule2.ma(entertainmentSchedule.getIsShowRestaurant());
        entertainmentSchedule2.ql(entertainmentSchedule.getShowRestaurantMessage());
        if (i == i2) {
            entertainmentSchedule2.C6(null);
        } else {
            W<EntertainmentOperatingHour> operatingHours = entertainmentSchedule.getOperatingHours();
            W<EntertainmentOperatingHour> w2 = new W<>();
            entertainmentSchedule2.C6(w2);
            int size2 = operatingHours.size();
            for (int i9 = 0; i9 < size2; i9++) {
                w2.add(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingHourRealmProxy.gn(operatingHours.get(i9), i3, i2, map));
            }
        }
        entertainmentSchedule2.Yi(entertainmentSchedule.getEntryRequestStatusValue());
        return entertainmentSchedule2;
    }

    private static OsObjectSchemaInfo kn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "EntertainmentSchedule", false, 10, 0);
        bVar.b("", "id", RealmFieldType.INTEGER, true, false, false);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "facilityCode", realmFieldType, false, false, false);
        bVar.b("", "parkTypeValue", realmFieldType, false, false, false);
        bVar.b("", "name", realmFieldType, false, false, false);
        bVar.a("", "area", RealmFieldType.OBJECT, "Area");
        RealmFieldType realmFieldType2 = RealmFieldType.LIST;
        bVar.a("", "annotations", realmFieldType2, "FacilityScheduleAnnotaion");
        bVar.b("", "isShowRestaurant", RealmFieldType.BOOLEAN, false, false, true);
        bVar.b("", "showRestaurantMessage", realmFieldType, false, false, false);
        bVar.a("", "operatingHours", realmFieldType2, "EntertainmentOperatingHour");
        bVar.b("", "entryRequestStatusValue", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo ln() {
        return o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long mn(M m, EntertainmentSchedule entertainmentSchedule, Map<Z, Long> map) {
        if ((entertainmentSchedule instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entertainmentSchedule)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entertainmentSchedule;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EntertainmentSchedule.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntertainmentSchedule.class);
        long j = aVar.e;
        Long id = entertainmentSchedule.getId();
        long jNativeFindFirstNull = id == null ? Table.nativeFindFirstNull(nativePtr, j) : Table.nativeFindFirstInt(nativePtr, j, entertainmentSchedule.getId().longValue());
        if (jNativeFindFirstNull == -1) {
            jNativeFindFirstNull = OsObject.createRowWithPrimaryKey(tableN1, j, entertainmentSchedule.getId());
        } else {
            Table.Q(id);
        }
        map.put(entertainmentSchedule, Long.valueOf(jNativeFindFirstNull));
        String facilityCode = entertainmentSchedule.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstNull, facilityCode, false);
        }
        String parkTypeValue = entertainmentSchedule.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstNull, parkTypeValue, false);
        }
        String name = entertainmentSchedule.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstNull, name, false);
        }
        Area area = entertainmentSchedule.getArea();
        if (area != null) {
            Long lValueOf = map.get(area);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.hn(m, area, map));
            }
            Table.nativeSetLink(nativePtr, aVar.i, jNativeFindFirstNull, lValueOf.longValue(), false);
        }
        W<FacilityScheduleAnnotaion> annotations = entertainmentSchedule.getAnnotations();
        if (annotations != null) {
            OsList osList = new OsList(tableN1.v(jNativeFindFirstNull), aVar.j);
            for (FacilityScheduleAnnotaion facilityScheduleAnnotaion : annotations) {
                Long lValueOf2 = map.get(facilityScheduleAnnotaion);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy.gn(m, facilityScheduleAnnotaion, map));
                }
                osList.k(lValueOf2.longValue());
            }
        }
        Table.nativeSetBoolean(nativePtr, aVar.k, jNativeFindFirstNull, entertainmentSchedule.getIsShowRestaurant(), false);
        String showRestaurantMessage = entertainmentSchedule.getShowRestaurantMessage();
        if (showRestaurantMessage != null) {
            Table.nativeSetString(nativePtr, aVar.l, jNativeFindFirstNull, showRestaurantMessage, false);
        }
        W<EntertainmentOperatingHour> operatingHours = entertainmentSchedule.getOperatingHours();
        if (operatingHours != null) {
            OsList osList2 = new OsList(tableN1.v(jNativeFindFirstNull), aVar.m);
            for (EntertainmentOperatingHour entertainmentOperatingHour : operatingHours) {
                Long lValueOf3 = map.get(entertainmentOperatingHour);
                if (lValueOf3 == null) {
                    lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingHourRealmProxy.jn(m, entertainmentOperatingHour, map));
                }
                osList2.k(lValueOf3.longValue());
            }
        }
        String entryRequestStatusValue = entertainmentSchedule.getEntryRequestStatusValue();
        if (entryRequestStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.n, jNativeFindFirstNull, entryRequestStatusValue, false);
        }
        return jNativeFindFirstNull;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void nn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(EntertainmentSchedule.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntertainmentSchedule.class);
        long j = aVar.e;
        while (it.hasNext()) {
            EntertainmentSchedule entertainmentSchedule = (EntertainmentSchedule) it.next();
            if (!map.containsKey(entertainmentSchedule)) {
                if ((entertainmentSchedule instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entertainmentSchedule)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entertainmentSchedule;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(entertainmentSchedule, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                Long id = entertainmentSchedule.getId();
                long jNativeFindFirstNull = id == null ? Table.nativeFindFirstNull(nativePtr, j) : Table.nativeFindFirstInt(nativePtr, j, entertainmentSchedule.getId().longValue());
                long j2 = j;
                if (jNativeFindFirstNull == -1) {
                    jNativeFindFirstNull = OsObject.createRowWithPrimaryKey(tableN1, j2, entertainmentSchedule.getId());
                } else {
                    Table.Q(id);
                }
                map.put(entertainmentSchedule, Long.valueOf(jNativeFindFirstNull));
                String facilityCode = entertainmentSchedule.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstNull, facilityCode, false);
                }
                String parkTypeValue = entertainmentSchedule.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstNull, parkTypeValue, false);
                }
                String name = entertainmentSchedule.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstNull, name, false);
                }
                Area area = entertainmentSchedule.getArea();
                if (area != null) {
                    Long lValueOf = map.get(area);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.hn(m, area, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.i, jNativeFindFirstNull, lValueOf.longValue(), false);
                }
                W<FacilityScheduleAnnotaion> annotations = entertainmentSchedule.getAnnotations();
                if (annotations != null) {
                    OsList osList = new OsList(tableN1.v(jNativeFindFirstNull), aVar.j);
                    for (FacilityScheduleAnnotaion facilityScheduleAnnotaion : annotations) {
                        Long lValueOf2 = map.get(facilityScheduleAnnotaion);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy.gn(m, facilityScheduleAnnotaion, map));
                        }
                        osList.k(lValueOf2.longValue());
                    }
                }
                Table.nativeSetBoolean(nativePtr, aVar.k, jNativeFindFirstNull, entertainmentSchedule.getIsShowRestaurant(), false);
                String showRestaurantMessage = entertainmentSchedule.getShowRestaurantMessage();
                if (showRestaurantMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jNativeFindFirstNull, showRestaurantMessage, false);
                }
                W<EntertainmentOperatingHour> operatingHours = entertainmentSchedule.getOperatingHours();
                if (operatingHours != null) {
                    OsList osList2 = new OsList(tableN1.v(jNativeFindFirstNull), aVar.m);
                    for (EntertainmentOperatingHour entertainmentOperatingHour : operatingHours) {
                        Long lValueOf3 = map.get(entertainmentOperatingHour);
                        if (lValueOf3 == null) {
                            lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingHourRealmProxy.jn(m, entertainmentOperatingHour, map));
                        }
                        osList2.k(lValueOf3.longValue());
                    }
                }
                String entryRequestStatusValue = entertainmentSchedule.getEntryRequestStatusValue();
                if (entryRequestStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.n, jNativeFindFirstNull, entryRequestStatusValue, false);
                }
                j = j2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long on(M m, EntertainmentSchedule entertainmentSchedule, Map<Z, Long> map) {
        long j;
        if ((entertainmentSchedule instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entertainmentSchedule)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entertainmentSchedule;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EntertainmentSchedule.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntertainmentSchedule.class);
        long j2 = aVar.e;
        long jNativeFindFirstNull = entertainmentSchedule.getId() == null ? Table.nativeFindFirstNull(nativePtr, j2) : Table.nativeFindFirstInt(nativePtr, j2, entertainmentSchedule.getId().longValue());
        if (jNativeFindFirstNull == -1) {
            jNativeFindFirstNull = OsObject.createRowWithPrimaryKey(tableN1, j2, entertainmentSchedule.getId());
        }
        map.put(entertainmentSchedule, Long.valueOf(jNativeFindFirstNull));
        String facilityCode = entertainmentSchedule.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstNull, facilityCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstNull, false);
        }
        String parkTypeValue = entertainmentSchedule.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstNull, parkTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstNull, false);
        }
        String name = entertainmentSchedule.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstNull, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jNativeFindFirstNull, false);
        }
        Area area = entertainmentSchedule.getArea();
        if (area != null) {
            Long lValueOf = map.get(area);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.jn(m, area, map));
            }
            Table.nativeSetLink(nativePtr, aVar.i, jNativeFindFirstNull, lValueOf.longValue(), false);
        } else {
            Table.nativeNullifyLink(nativePtr, aVar.i, jNativeFindFirstNull);
        }
        OsList osList = new OsList(tableN1.v(jNativeFindFirstNull), aVar.j);
        W<FacilityScheduleAnnotaion> annotations = entertainmentSchedule.getAnnotations();
        if (annotations == null || annotations.size() != osList.Y()) {
            j = nativePtr;
            osList.K();
            if (annotations != null) {
                for (FacilityScheduleAnnotaion facilityScheduleAnnotaion : annotations) {
                    Long lValueOf2 = map.get(facilityScheduleAnnotaion);
                    if (lValueOf2 == null) {
                        lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy.in(m, facilityScheduleAnnotaion, map));
                    }
                    osList.k(lValueOf2.longValue());
                }
            }
        } else {
            int size = annotations.size();
            int i = 0;
            while (i < size) {
                FacilityScheduleAnnotaion facilityScheduleAnnotaion2 = annotations.get(i);
                Long lValueOf3 = map.get(facilityScheduleAnnotaion2);
                if (lValueOf3 == null) {
                    lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy.in(m, facilityScheduleAnnotaion2, map));
                }
                osList.V(i, lValueOf3.longValue());
                i++;
                nativePtr = nativePtr;
            }
            j = nativePtr;
        }
        long j3 = j;
        Table.nativeSetBoolean(j3, aVar.k, jNativeFindFirstNull, entertainmentSchedule.getIsShowRestaurant(), false);
        String showRestaurantMessage = entertainmentSchedule.getShowRestaurantMessage();
        if (showRestaurantMessage != null) {
            Table.nativeSetString(j3, aVar.l, jNativeFindFirstNull, showRestaurantMessage, false);
        } else {
            Table.nativeSetNull(j3, aVar.l, jNativeFindFirstNull, false);
        }
        OsList osList2 = new OsList(tableN1.v(jNativeFindFirstNull), aVar.m);
        W<EntertainmentOperatingHour> operatingHours = entertainmentSchedule.getOperatingHours();
        if (operatingHours == null || operatingHours.size() != osList2.Y()) {
            osList2.K();
            if (operatingHours != null) {
                for (EntertainmentOperatingHour entertainmentOperatingHour : operatingHours) {
                    Long lValueOf4 = map.get(entertainmentOperatingHour);
                    if (lValueOf4 == null) {
                        lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingHourRealmProxy.ln(m, entertainmentOperatingHour, map));
                    }
                    osList2.k(lValueOf4.longValue());
                }
            }
        } else {
            int size2 = operatingHours.size();
            for (int i2 = 0; i2 < size2; i2++) {
                EntertainmentOperatingHour entertainmentOperatingHour2 = operatingHours.get(i2);
                Long lValueOf5 = map.get(entertainmentOperatingHour2);
                if (lValueOf5 == null) {
                    lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingHourRealmProxy.ln(m, entertainmentOperatingHour2, map));
                }
                osList2.V(i2, lValueOf5.longValue());
            }
        }
        String entryRequestStatusValue = entertainmentSchedule.getEntryRequestStatusValue();
        if (entryRequestStatusValue != null) {
            Table.nativeSetString(j3, aVar.n, jNativeFindFirstNull, entryRequestStatusValue, false);
            return jNativeFindFirstNull;
        }
        Table.nativeSetNull(j3, aVar.n, jNativeFindFirstNull, false);
        return jNativeFindFirstNull;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void pn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        long j;
        long j2;
        Table table;
        long j3;
        long j4;
        Table tableN1 = m.n1(EntertainmentSchedule.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntertainmentSchedule.class);
        long j9 = aVar.e;
        while (it.hasNext()) {
            EntertainmentSchedule entertainmentSchedule = (EntertainmentSchedule) it.next();
            if (!map.containsKey(entertainmentSchedule)) {
                if ((entertainmentSchedule instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entertainmentSchedule)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entertainmentSchedule;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(entertainmentSchedule, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jNativeFindFirstNull = entertainmentSchedule.getId() == null ? Table.nativeFindFirstNull(nativePtr, j9) : Table.nativeFindFirstInt(nativePtr, j9, entertainmentSchedule.getId().longValue());
                long j10 = j9;
                if (jNativeFindFirstNull == -1) {
                    jNativeFindFirstNull = OsObject.createRowWithPrimaryKey(tableN1, j10, entertainmentSchedule.getId());
                }
                map.put(entertainmentSchedule, Long.valueOf(jNativeFindFirstNull));
                String facilityCode = entertainmentSchedule.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstNull, facilityCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstNull, false);
                }
                String parkTypeValue = entertainmentSchedule.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstNull, parkTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstNull, false);
                }
                String name = entertainmentSchedule.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstNull, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jNativeFindFirstNull, false);
                }
                Area area = entertainmentSchedule.getArea();
                if (area != null) {
                    Long lValueOf = map.get(area);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.jn(m, area, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.i, jNativeFindFirstNull, lValueOf.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.i, jNativeFindFirstNull);
                }
                OsList osList = new OsList(tableN1.v(jNativeFindFirstNull), aVar.j);
                W<FacilityScheduleAnnotaion> annotations = entertainmentSchedule.getAnnotations();
                if (annotations == null || annotations.size() != osList.Y()) {
                    j = nativePtr;
                    j2 = jNativeFindFirstNull;
                    osList.K();
                    if (annotations != null) {
                        for (FacilityScheduleAnnotaion facilityScheduleAnnotaion : annotations) {
                            Long lValueOf2 = map.get(facilityScheduleAnnotaion);
                            if (lValueOf2 == null) {
                                lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy.in(m, facilityScheduleAnnotaion, map));
                            }
                            osList.k(lValueOf2.longValue());
                        }
                    }
                } else {
                    int size = annotations.size();
                    int i = 0;
                    while (i < size) {
                        FacilityScheduleAnnotaion facilityScheduleAnnotaion2 = annotations.get(i);
                        Long lValueOf3 = map.get(facilityScheduleAnnotaion2);
                        if (lValueOf3 == null) {
                            lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy.in(m, facilityScheduleAnnotaion2, map));
                        }
                        osList.V(i, lValueOf3.longValue());
                        i++;
                        annotations = annotations;
                        nativePtr = nativePtr;
                        jNativeFindFirstNull = jNativeFindFirstNull;
                    }
                    j = nativePtr;
                    j2 = jNativeFindFirstNull;
                }
                long j11 = j;
                long j12 = j2;
                Table.nativeSetBoolean(j11, aVar.k, j12, entertainmentSchedule.getIsShowRestaurant(), false);
                String showRestaurantMessage = entertainmentSchedule.getShowRestaurantMessage();
                if (showRestaurantMessage != null) {
                    Table.nativeSetString(j11, aVar.l, j12, showRestaurantMessage, false);
                } else {
                    Table.nativeSetNull(j11, aVar.l, j12, false);
                }
                OsList osList2 = new OsList(tableN1.v(j12), aVar.m);
                W<EntertainmentOperatingHour> operatingHours = entertainmentSchedule.getOperatingHours();
                if (operatingHours == null || operatingHours.size() != osList2.Y()) {
                    table = tableN1;
                    j3 = j11;
                    j4 = j12;
                    osList2.K();
                    if (operatingHours != null) {
                        for (EntertainmentOperatingHour entertainmentOperatingHour : operatingHours) {
                            Long lValueOf4 = map.get(entertainmentOperatingHour);
                            if (lValueOf4 == null) {
                                lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingHourRealmProxy.ln(m, entertainmentOperatingHour, map));
                            }
                            osList2.k(lValueOf4.longValue());
                        }
                    }
                } else {
                    int size2 = operatingHours.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        EntertainmentOperatingHour entertainmentOperatingHour2 = operatingHours.get(i2);
                        Long lValueOf5 = map.get(entertainmentOperatingHour2);
                        if (lValueOf5 == null) {
                            lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingHourRealmProxy.ln(m, entertainmentOperatingHour2, map));
                        }
                        osList2.V(i2, lValueOf5.longValue());
                        i2++;
                        operatingHours = operatingHours;
                        tableN1 = tableN1;
                        j11 = j11;
                        j12 = j12;
                    }
                    table = tableN1;
                    j3 = j11;
                    j4 = j12;
                }
                String entryRequestStatusValue = entertainmentSchedule.getEntryRequestStatusValue();
                if (entryRequestStatusValue != null) {
                    nativePtr = j3;
                    Table.nativeSetString(nativePtr, aVar.n, j4, entryRequestStatusValue, false);
                } else {
                    nativePtr = j3;
                    Table.nativeSetNull(nativePtr, aVar.n, j4, false);
                }
                j9 = j10;
                tableN1 = table;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy qn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(EntertainmentSchedule.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy jp_tokyodisneyresort_portalapp_domain_data_entertainmentschedulerealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_entertainmentschedulerealmproxy;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x006d  */
    /* JADX WARN: Code duplicated, block: B:15:0x0079  */
    /* JADX WARN: Code duplicated, block: B:17:0x0088  */
    /* JADX WARN: Code duplicated, block: B:18:0x008c  */
    /* JADX WARN: Code duplicated, block: B:21:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:24:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:27:0x00db  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:33:0x010c  */
    static EntertainmentSchedule rn(M m, a aVar, EntertainmentSchedule entertainmentSchedule, EntertainmentSchedule entertainmentSchedule2, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        W<FacilityScheduleAnnotaion> annotations;
        int i;
        W<EntertainmentOperatingHour> operatingHours;
        W w;
        EntertainmentOperatingHour entertainmentOperatingHour;
        EntertainmentOperatingHour entertainmentOperatingHour2;
        W w2;
        int i2;
        FacilityScheduleAnnotaion facilityScheduleAnnotaion;
        FacilityScheduleAnnotaion facilityScheduleAnnotaion2;
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(EntertainmentSchedule.class), set);
        osObjectBuilder.i1(aVar.e, entertainmentSchedule2.getId());
        osObjectBuilder.n1(aVar.f, entertainmentSchedule2.getFacilityCode());
        osObjectBuilder.n1(aVar.g, entertainmentSchedule2.getParkTypeValue());
        osObjectBuilder.n1(aVar.h, entertainmentSchedule2.getName());
        Area area = entertainmentSchedule2.getArea();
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
            annotations = entertainmentSchedule2.getAnnotations();
            if (annotations != null) {
                w2 = new W();
                for (i2 = 0; i2 < annotations.size(); i2++) {
                    facilityScheduleAnnotaion = annotations.get(i2);
                    facilityScheduleAnnotaion2 = (FacilityScheduleAnnotaion) map2.get(facilityScheduleAnnotaion);
                    if (facilityScheduleAnnotaion2 != null) {
                        w2.add(facilityScheduleAnnotaion2);
                    } else {
                        w2.add(jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy.a) m2.Y().h(FacilityScheduleAnnotaion.class), facilityScheduleAnnotaion, true, map2, set2));
                    }
                }
                osObjectBuilder.m1(aVar.j, w2);
            } else {
                osObjectBuilder.m1(aVar.j, new W());
            }
            osObjectBuilder.b1(aVar.k, Boolean.valueOf(entertainmentSchedule2.getIsShowRestaurant()));
            osObjectBuilder.n1(aVar.l, entertainmentSchedule2.getShowRestaurantMessage());
            operatingHours = entertainmentSchedule2.getOperatingHours();
            if (operatingHours != null) {
                w = new W();
                for (i = 0; i < operatingHours.size(); i++) {
                    entertainmentOperatingHour = operatingHours.get(i);
                    entertainmentOperatingHour2 = (EntertainmentOperatingHour) map2.get(entertainmentOperatingHour);
                    if (entertainmentOperatingHour2 != null) {
                        w.add(entertainmentOperatingHour2);
                    } else {
                        w.add(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingHourRealmProxy.en(m2, (jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingHourRealmProxy.a) m2.Y().h(EntertainmentOperatingHour.class), entertainmentOperatingHour, true, map2, set2));
                    }
                }
                osObjectBuilder.m1(aVar.m, w);
            } else {
                osObjectBuilder.m1(aVar.m, new W());
            }
            osObjectBuilder.n1(aVar.n, entertainmentSchedule2.getEntryRequestStatusValue());
            osObjectBuilder.p1();
            return entertainmentSchedule;
        }
        osObjectBuilder.k1(aVar.i);
        m2 = m;
        map2 = map;
        set2 = set;
        annotations = entertainmentSchedule2.getAnnotations();
        if (annotations != null) {
            w2 = new W();
            while (i2 < annotations.size()) {
                facilityScheduleAnnotaion = annotations.get(i2);
                facilityScheduleAnnotaion2 = (FacilityScheduleAnnotaion) map2.get(facilityScheduleAnnotaion);
                if (facilityScheduleAnnotaion2 != null) {
                    w2.add(facilityScheduleAnnotaion2);
                } else {
                    w2.add(jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy.a) m2.Y().h(FacilityScheduleAnnotaion.class), facilityScheduleAnnotaion, true, map2, set2));
                }
            }
            osObjectBuilder.m1(aVar.j, w2);
        } else {
            osObjectBuilder.m1(aVar.j, new W());
        }
        osObjectBuilder.b1(aVar.k, Boolean.valueOf(entertainmentSchedule2.getIsShowRestaurant()));
        osObjectBuilder.n1(aVar.l, entertainmentSchedule2.getShowRestaurantMessage());
        operatingHours = entertainmentSchedule2.getOperatingHours();
        if (operatingHours != null) {
            w = new W();
            while (i < operatingHours.size()) {
                entertainmentOperatingHour = operatingHours.get(i);
                entertainmentOperatingHour2 = (EntertainmentOperatingHour) map2.get(entertainmentOperatingHour);
                if (entertainmentOperatingHour2 != null) {
                    w.add(entertainmentOperatingHour2);
                } else {
                    w.add(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingHourRealmProxy.en(m2, (jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingHourRealmProxy.a) m2.Y().h(EntertainmentOperatingHour.class), entertainmentOperatingHour, true, map2, set2));
                }
            }
            osObjectBuilder.m1(aVar.m, w);
        } else {
            osObjectBuilder.m1(aVar.m, new W());
        }
        osObjectBuilder.n1(aVar.n, entertainmentSchedule2.getEntryRequestStatusValue());
        osObjectBuilder.p1();
        return entertainmentSchedule;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentSchedule, io.realm.L1
    public void C6(W<EntertainmentOperatingHour> w) {
        int i = 0;
        if (this.l.g()) {
            if (!this.l.c() || this.l.d().contains("operatingHours")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.l.e();
                W<EntertainmentOperatingHour> w2 = new W<>();
                for (EntertainmentOperatingHour entertainmentOperatingHour : w) {
                    if (entertainmentOperatingHour == null || AbstractC1490c0.Wm(entertainmentOperatingHour)) {
                        w2.add(entertainmentOperatingHour);
                    } else {
                        w2.add((EntertainmentOperatingHour) m.Z0(entertainmentOperatingHour, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.l.e().i();
        OsList osListG = this.l.f().G(this.k.m);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (EntertainmentOperatingHour) w.get(i);
                this.l.b(z);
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
            Z z2 = (EntertainmentOperatingHour) w.get(i);
            this.l.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentSchedule, io.realm.L1
    /* JADX INFO: renamed from: G5 */
    public W<EntertainmentOperatingHour> getOperatingHours() {
        this.l.e().i();
        W<EntertainmentOperatingHour> w = this.n;
        if (w != null) {
            return w;
        }
        W<EntertainmentOperatingHour> w2 = new W<>(EntertainmentOperatingHour.class, this.l.f().G(this.k.m), this.l.e());
        this.n = w2;
        return w2;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.l != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.k = (a) dVar.c();
        J<EntertainmentSchedule> j = new J<>(this);
        this.l = j;
        j.m(dVar.e());
        this.l.n(dVar.f());
        this.l.j(dVar.b());
        this.l.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentSchedule, io.realm.L1
    /* JADX INFO: renamed from: M */
    public Area getArea() {
        this.l.e().i();
        if (this.l.f().N(this.k.i)) {
            return null;
        }
        return (Area) this.l.e().Q(Area.class, this.l.f().q(this.k.i), false, Collections.EMPTY_LIST);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentSchedule, io.realm.L1
    public void P(Area area) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.l.e();
        if (!this.l.g()) {
            this.l.e().i();
            if (area == 0) {
                this.l.f().J(this.k.i);
                return;
            } else {
                this.l.b(area);
                this.l.f().i(this.k.i, ((io.realm.internal.o) area).wd().f().T());
                return;
            }
        }
        if (this.l.c()) {
            if (this.l.d().contains("area")) {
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
            io.realm.internal.q qVarF = this.l.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.k.i);
            } else {
                this.l.b(abstractC1490c0);
                qVarF.b().L(this.k.i, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentSchedule, io.realm.L1
    /* JADX INFO: renamed from: Xk */
    public String getEntryRequestStatusValue() {
        this.l.e().i();
        return this.l.f().O(this.k.n);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentSchedule, io.realm.L1
    public void Yi(String str) {
        if (!this.l.g()) {
            this.l.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'entryRequestStatusValue' to null.");
            }
            this.l.f().a(this.k.n, str);
            return;
        }
        if (this.l.c()) {
            io.realm.internal.q qVarF = this.l.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'entryRequestStatusValue' to null.");
            }
            qVarF.b().O(this.k.n, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentSchedule, io.realm.L1
    /* JADX INFO: renamed from: Z3 */
    public W<FacilityScheduleAnnotaion> getAnnotations() {
        this.l.e().i();
        W<FacilityScheduleAnnotaion> w = this.m;
        if (w != null) {
            return w;
        }
        W<FacilityScheduleAnnotaion> w2 = new W<>(FacilityScheduleAnnotaion.class, this.l.f().G(this.k.j), this.l.e());
        this.m = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentSchedule, io.realm.L1
    /* JADX INFO: renamed from: a */
    public Long getId() {
        this.l.e().i();
        if (this.l.f().k(this.k.e)) {
            return null;
        }
        return Long.valueOf(this.l.f().E(this.k.e));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentSchedule, io.realm.L1
    public void b(String str) {
        if (!this.l.g()) {
            this.l.e().i();
            if (str == null) {
                this.l.f().n(this.k.h);
                return;
            } else {
                this.l.f().a(this.k.h, str);
                return;
            }
        }
        if (this.l.c()) {
            io.realm.internal.q qVarF = this.l.f();
            if (str == null) {
                qVarF.b().N(this.k.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.k.h, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentSchedule, io.realm.L1
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.l.e().i();
        return this.l.f().O(this.k.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentSchedule, io.realm.L1
    /* JADX INFO: renamed from: f */
    public String getFacilityCode() {
        this.l.e().i();
        return this.l.f().O(this.k.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentSchedule, io.realm.L1
    public void g(String str) {
        if (!this.l.g()) {
            this.l.e().i();
            if (str == null) {
                this.l.f().n(this.k.f);
                return;
            } else {
                this.l.f().a(this.k.f, str);
                return;
            }
        }
        if (this.l.c()) {
            io.realm.internal.q qVarF = this.l.f();
            if (str == null) {
                qVarF.b().N(this.k.f, qVarF.T(), true);
            } else {
                qVarF.b().O(this.k.f, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentSchedule, io.realm.L1
    public void h3(W<FacilityScheduleAnnotaion> w) {
        int i = 0;
        if (this.l.g()) {
            if (!this.l.c() || this.l.d().contains("annotations")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.l.e();
                W<FacilityScheduleAnnotaion> w2 = new W<>();
                for (FacilityScheduleAnnotaion facilityScheduleAnnotaion : w) {
                    if (facilityScheduleAnnotaion == null || AbstractC1490c0.Wm(facilityScheduleAnnotaion)) {
                        w2.add(facilityScheduleAnnotaion);
                    } else {
                        w2.add((FacilityScheduleAnnotaion) m.Z0(facilityScheduleAnnotaion, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.l.e().i();
        OsList osListG = this.l.f().G(this.k.j);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (FacilityScheduleAnnotaion) w.get(i);
                this.l.b(z);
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
            Z z2 = (FacilityScheduleAnnotaion) w.get(i);
            this.l.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentSchedule, io.realm.L1
    /* JADX INFO: renamed from: jb */
    public String getShowRestaurantMessage() {
        this.l.e().i();
        return this.l.f().O(this.k.l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentSchedule, io.realm.L1
    /* JADX INFO: renamed from: k */
    public String getParkTypeValue() {
        this.l.e().i();
        return this.l.f().O(this.k.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentSchedule, io.realm.L1
    public void l(String str) {
        if (!this.l.g()) {
            this.l.e().i();
            if (str == null) {
                this.l.f().n(this.k.g);
                return;
            } else {
                this.l.f().a(this.k.g, str);
                return;
            }
        }
        if (this.l.c()) {
            io.realm.internal.q qVarF = this.l.f();
            if (str == null) {
                qVarF.b().N(this.k.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.k.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentSchedule, io.realm.L1
    public void ma(boolean z) {
        if (!this.l.g()) {
            this.l.e().i();
            this.l.f().x(this.k.k, z);
        } else if (this.l.c()) {
            io.realm.internal.q qVarF = this.l.f();
            qVarF.b().I(this.k.k, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentSchedule, io.realm.L1
    public void n5(Long l) {
        if (this.l.g()) {
            return;
        }
        this.l.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentSchedule, io.realm.L1
    /* JADX INFO: renamed from: p7 */
    public boolean getIsShowRestaurant() {
        this.l.e().i();
        return this.l.f().D(this.k.k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentSchedule, io.realm.L1
    public void ql(String str) {
        if (!this.l.g()) {
            this.l.e().i();
            if (str == null) {
                this.l.f().n(this.k.l);
                return;
            } else {
                this.l.f().a(this.k.l, str);
                return;
            }
        }
        if (this.l.c()) {
            io.realm.internal.q qVarF = this.l.f();
            if (str == null) {
                qVarF.b().N(this.k.l, qVarF.T(), true);
            } else {
                qVarF.b().O(this.k.l, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.l;
    }
}
