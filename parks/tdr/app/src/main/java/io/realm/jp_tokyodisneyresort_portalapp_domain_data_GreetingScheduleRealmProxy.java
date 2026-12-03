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
import jp.tokyodisneyresort.portalapp.domain.data.FacilityScheduleAnnotaion;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingHour;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingSchedule;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy extends GreetingSchedule implements io.realm.internal.o, InterfaceC1608t2 {
    private static final OsObjectSchemaInfo l = hn();
    private a h;
    private J<GreetingSchedule> i;
    private W<FacilityScheduleAnnotaion> j;
    private W<GreetingOperatingHour> k;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;
        long k;

        a(OsSchemaInfo osSchemaInfo) {
            super(7);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("GreetingSchedule");
            this.e = a("id", "id", osObjectSchemaInfoB);
            this.f = a("facilityCode", "facilityCode", osObjectSchemaInfoB);
            this.g = a("parkTypeValue", "parkTypeValue", osObjectSchemaInfoB);
            this.h = a("name", "name", osObjectSchemaInfoB);
            this.i = a("area", "area", osObjectSchemaInfoB);
            this.j = a("annotations", "annotations", osObjectSchemaInfoB);
            this.k = a("operatingHours", "operatingHours", osObjectSchemaInfoB);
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
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy() {
        this.i.k();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x007f  */
    /* JADX WARN: Code duplicated, block: B:19:0x008d  */
    /* JADX WARN: Code duplicated, block: B:21:0x009c  */
    /* JADX WARN: Code duplicated, block: B:22:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:26:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:32:0x00dc  */
    public static GreetingSchedule dn(M m, a aVar, GreetingSchedule greetingSchedule, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Set<EnumC1610u> set2;
        Map map2;
        W<FacilityScheduleAnnotaion> annotations;
        int i;
        W<GreetingOperatingHour> operatingHours;
        W<GreetingOperatingHour> operatingHours2;
        GreetingOperatingHour greetingOperatingHour;
        GreetingOperatingHour greetingOperatingHour2;
        W<FacilityScheduleAnnotaion> annotations2;
        int i2;
        FacilityScheduleAnnotaion facilityScheduleAnnotaion;
        FacilityScheduleAnnotaion facilityScheduleAnnotaion2;
        io.realm.internal.o oVar = map.get(greetingSchedule);
        if (oVar != null) {
            return (GreetingSchedule) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(GreetingSchedule.class), set);
        osObjectBuilder.i1(aVar.e, greetingSchedule.getId());
        osObjectBuilder.n1(aVar.f, greetingSchedule.getFacilityCode());
        osObjectBuilder.n1(aVar.g, greetingSchedule.getParkTypeValue());
        osObjectBuilder.n1(aVar.h, greetingSchedule.getName());
        jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy jp_tokyodisneyresort_portalapp_domain_data_greetingschedulerealmproxyNn = nn(m, osObjectBuilder.o1());
        map.put(greetingSchedule, jp_tokyodisneyresort_portalapp_domain_data_greetingschedulerealmproxyNn);
        Area area = greetingSchedule.getArea();
        if (area != null) {
            Area area2 = (Area) map.get(area);
            if (area2 != null) {
                jp_tokyodisneyresort_portalapp_domain_data_greetingschedulerealmproxyNn.P(area2);
            } else {
                m2 = m;
                z2 = z;
                Map map3 = map;
                set2 = set;
                jp_tokyodisneyresort_portalapp_domain_data_greetingschedulerealmproxyNn.P(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.a) m.Y().h(Area.class), area, z2, map3, set2));
                map2 = map3;
            }
            annotations = greetingSchedule.getAnnotations();
            if (annotations != null) {
                annotations2 = jp_tokyodisneyresort_portalapp_domain_data_greetingschedulerealmproxyNn.getAnnotations();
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
            operatingHours = greetingSchedule.getOperatingHours();
            if (operatingHours != null) {
                operatingHours2 = jp_tokyodisneyresort_portalapp_domain_data_greetingschedulerealmproxyNn.getOperatingHours();
                operatingHours2.clear();
                for (i = 0; i < operatingHours.size(); i++) {
                    greetingOperatingHour = operatingHours.get(i);
                    greetingOperatingHour2 = (GreetingOperatingHour) map2.get(greetingOperatingHour);
                    if (greetingOperatingHour2 != null) {
                        operatingHours2.add(greetingOperatingHour2);
                    } else {
                        operatingHours2.add(jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingHourRealmProxy.fn(m2, (jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingHourRealmProxy.a) m2.Y().h(GreetingOperatingHour.class), greetingOperatingHour, z2, map2, set2));
                    }
                }
            }
            return jp_tokyodisneyresort_portalapp_domain_data_greetingschedulerealmproxyNn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_greetingschedulerealmproxyNn.P(null);
        m2 = m;
        z2 = z;
        map2 = map;
        set2 = set;
        annotations = greetingSchedule.getAnnotations();
        if (annotations != null) {
            annotations2 = jp_tokyodisneyresort_portalapp_domain_data_greetingschedulerealmproxyNn.getAnnotations();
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
        operatingHours = greetingSchedule.getOperatingHours();
        if (operatingHours != null) {
            operatingHours2 = jp_tokyodisneyresort_portalapp_domain_data_greetingschedulerealmproxyNn.getOperatingHours();
            operatingHours2.clear();
            while (i < operatingHours.size()) {
                greetingOperatingHour = operatingHours.get(i);
                greetingOperatingHour2 = (GreetingOperatingHour) map2.get(greetingOperatingHour);
                if (greetingOperatingHour2 != null) {
                    operatingHours2.add(greetingOperatingHour2);
                } else {
                    operatingHours2.add(jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingHourRealmProxy.fn(m2, (jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingHourRealmProxy.a) m2.Y().h(GreetingOperatingHour.class), greetingOperatingHour, z2, map2, set2));
                }
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_data_greetingschedulerealmproxyNn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static GreetingSchedule en(M m, a aVar, GreetingSchedule greetingSchedule, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((greetingSchedule instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(greetingSchedule)) {
            io.realm.internal.o oVar = (io.realm.internal.o) greetingSchedule;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return greetingSchedule;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(greetingSchedule);
        if (oVar2 != null) {
            return (GreetingSchedule) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy jp_tokyodisneyresort_portalapp_domain_data_greetingschedulerealmproxy = null;
        if (z) {
            Table tableN1 = m.n1(GreetingSchedule.class);
            long j = aVar.e;
            Long id = greetingSchedule.getId();
            long jH = id == null ? tableN1.h(j) : tableN1.g(j, id.longValue());
            if (jH == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jH), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_greetingschedulerealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy();
                    map.put(greetingSchedule, jp_tokyodisneyresort_portalapp_domain_data_greetingschedulerealmproxy);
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
        return z2 ? on(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_greetingschedulerealmproxy, greetingSchedule, map, set) : dn(m, aVar, greetingSchedule, z, map, set);
    }

    public static a fn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static GreetingSchedule gn(GreetingSchedule greetingSchedule, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        GreetingSchedule greetingSchedule2;
        if (i > i2 || greetingSchedule == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(greetingSchedule);
        if (aVar == null) {
            greetingSchedule2 = new GreetingSchedule();
            map.put(greetingSchedule, new io.realm.internal.o.a<>(i, greetingSchedule2));
        } else {
            if (i >= aVar.a) {
                return (GreetingSchedule) aVar.b;
            }
            GreetingSchedule greetingSchedule3 = (GreetingSchedule) aVar.b;
            aVar.a = i;
            greetingSchedule2 = greetingSchedule3;
        }
        greetingSchedule2.n5(greetingSchedule.getId());
        greetingSchedule2.g(greetingSchedule.getFacilityCode());
        greetingSchedule2.l(greetingSchedule.getParkTypeValue());
        greetingSchedule2.b(greetingSchedule.getName());
        int i3 = i + 1;
        greetingSchedule2.P(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.en(greetingSchedule.getArea(), i3, i2, map));
        if (i == i2) {
            greetingSchedule2.h3(null);
        } else {
            W<FacilityScheduleAnnotaion> annotations = greetingSchedule.getAnnotations();
            W<FacilityScheduleAnnotaion> w = new W<>();
            greetingSchedule2.h3(w);
            int size = annotations.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy.dn(annotations.get(i4), i3, i2, map));
            }
        }
        if (i == i2) {
            greetingSchedule2.C6(null);
            return greetingSchedule2;
        }
        W<GreetingOperatingHour> operatingHours = greetingSchedule.getOperatingHours();
        W<GreetingOperatingHour> w2 = new W<>();
        greetingSchedule2.C6(w2);
        int size2 = operatingHours.size();
        for (int i9 = 0; i9 < size2; i9++) {
            w2.add(jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingHourRealmProxy.hn(operatingHours.get(i9), i3, i2, map));
        }
        return greetingSchedule2;
    }

    private static OsObjectSchemaInfo hn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "GreetingSchedule", false, 7, 0);
        bVar.b("", "id", RealmFieldType.INTEGER, true, false, false);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "facilityCode", realmFieldType, false, false, false);
        bVar.b("", "parkTypeValue", realmFieldType, false, false, false);
        bVar.b("", "name", realmFieldType, false, false, false);
        bVar.a("", "area", RealmFieldType.OBJECT, "Area");
        RealmFieldType realmFieldType2 = RealmFieldType.LIST;
        bVar.a("", "annotations", realmFieldType2, "FacilityScheduleAnnotaion");
        bVar.a("", "operatingHours", realmFieldType2, "GreetingOperatingHour");
        return bVar.d();
    }

    public static OsObjectSchemaInfo in() {
        return l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, GreetingSchedule greetingSchedule, Map<Z, Long> map) {
        if ((greetingSchedule instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(greetingSchedule)) {
            io.realm.internal.o oVar = (io.realm.internal.o) greetingSchedule;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(GreetingSchedule.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(GreetingSchedule.class);
        long j = aVar.e;
        Long id = greetingSchedule.getId();
        long jNativeFindFirstNull = id == null ? Table.nativeFindFirstNull(nativePtr, j) : Table.nativeFindFirstInt(nativePtr, j, greetingSchedule.getId().longValue());
        if (jNativeFindFirstNull == -1) {
            jNativeFindFirstNull = OsObject.createRowWithPrimaryKey(tableN1, j, greetingSchedule.getId());
        } else {
            Table.Q(id);
        }
        map.put(greetingSchedule, Long.valueOf(jNativeFindFirstNull));
        String facilityCode = greetingSchedule.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstNull, facilityCode, false);
        }
        String parkTypeValue = greetingSchedule.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstNull, parkTypeValue, false);
        }
        String name = greetingSchedule.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstNull, name, false);
        }
        Area area = greetingSchedule.getArea();
        if (area != null) {
            Long lValueOf = map.get(area);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.hn(m, area, map));
            }
            Table.nativeSetLink(nativePtr, aVar.i, jNativeFindFirstNull, lValueOf.longValue(), false);
        }
        W<FacilityScheduleAnnotaion> annotations = greetingSchedule.getAnnotations();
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
        W<GreetingOperatingHour> operatingHours = greetingSchedule.getOperatingHours();
        if (operatingHours != null) {
            OsList osList2 = new OsList(tableN1.v(jNativeFindFirstNull), aVar.k);
            for (GreetingOperatingHour greetingOperatingHour : operatingHours) {
                Long lValueOf3 = map.get(greetingOperatingHour);
                if (lValueOf3 == null) {
                    lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingHourRealmProxy.kn(m, greetingOperatingHour, map));
                }
                osList2.k(lValueOf3.longValue());
            }
        }
        return jNativeFindFirstNull;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(GreetingSchedule.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(GreetingSchedule.class);
        long j = aVar.e;
        while (it.hasNext()) {
            GreetingSchedule greetingSchedule = (GreetingSchedule) it.next();
            if (!map.containsKey(greetingSchedule)) {
                if ((greetingSchedule instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(greetingSchedule)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) greetingSchedule;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(greetingSchedule, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                Long id = greetingSchedule.getId();
                long jNativeFindFirstNull = id == null ? Table.nativeFindFirstNull(nativePtr, j) : Table.nativeFindFirstInt(nativePtr, j, greetingSchedule.getId().longValue());
                long j2 = j;
                if (jNativeFindFirstNull == -1) {
                    jNativeFindFirstNull = OsObject.createRowWithPrimaryKey(tableN1, j2, greetingSchedule.getId());
                } else {
                    Table.Q(id);
                }
                map.put(greetingSchedule, Long.valueOf(jNativeFindFirstNull));
                String facilityCode = greetingSchedule.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstNull, facilityCode, false);
                }
                String parkTypeValue = greetingSchedule.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstNull, parkTypeValue, false);
                }
                String name = greetingSchedule.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstNull, name, false);
                }
                Area area = greetingSchedule.getArea();
                if (area != null) {
                    Long lValueOf = map.get(area);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AreaRealmProxy.hn(m, area, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.i, jNativeFindFirstNull, lValueOf.longValue(), false);
                }
                W<FacilityScheduleAnnotaion> annotations = greetingSchedule.getAnnotations();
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
                W<GreetingOperatingHour> operatingHours = greetingSchedule.getOperatingHours();
                if (operatingHours != null) {
                    OsList osList2 = new OsList(tableN1.v(jNativeFindFirstNull), aVar.k);
                    for (GreetingOperatingHour greetingOperatingHour : operatingHours) {
                        Long lValueOf3 = map.get(greetingOperatingHour);
                        if (lValueOf3 == null) {
                            lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingHourRealmProxy.kn(m, greetingOperatingHour, map));
                        }
                        osList2.k(lValueOf3.longValue());
                    }
                }
                j = j2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long ln(M m, GreetingSchedule greetingSchedule, Map<Z, Long> map) {
        if ((greetingSchedule instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(greetingSchedule)) {
            io.realm.internal.o oVar = (io.realm.internal.o) greetingSchedule;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(GreetingSchedule.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(GreetingSchedule.class);
        long j = aVar.e;
        long jNativeFindFirstNull = greetingSchedule.getId() == null ? Table.nativeFindFirstNull(nativePtr, j) : Table.nativeFindFirstInt(nativePtr, j, greetingSchedule.getId().longValue());
        if (jNativeFindFirstNull == -1) {
            jNativeFindFirstNull = OsObject.createRowWithPrimaryKey(tableN1, j, greetingSchedule.getId());
        }
        map.put(greetingSchedule, Long.valueOf(jNativeFindFirstNull));
        String facilityCode = greetingSchedule.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstNull, facilityCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstNull, false);
        }
        String parkTypeValue = greetingSchedule.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstNull, parkTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstNull, false);
        }
        String name = greetingSchedule.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstNull, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jNativeFindFirstNull, false);
        }
        Area area = greetingSchedule.getArea();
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
        W<FacilityScheduleAnnotaion> annotations = greetingSchedule.getAnnotations();
        if (annotations == null || annotations.size() != osList.Y()) {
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
            for (int i = 0; i < size; i++) {
                FacilityScheduleAnnotaion facilityScheduleAnnotaion2 = annotations.get(i);
                Long lValueOf3 = map.get(facilityScheduleAnnotaion2);
                if (lValueOf3 == null) {
                    lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy.in(m, facilityScheduleAnnotaion2, map));
                }
                osList.V(i, lValueOf3.longValue());
            }
        }
        OsList osList2 = new OsList(tableN1.v(jNativeFindFirstNull), aVar.k);
        W<GreetingOperatingHour> operatingHours = greetingSchedule.getOperatingHours();
        if (operatingHours == null || operatingHours.size() != osList2.Y()) {
            osList2.K();
            if (operatingHours != null) {
                for (GreetingOperatingHour greetingOperatingHour : operatingHours) {
                    Long lValueOf4 = map.get(greetingOperatingHour);
                    if (lValueOf4 == null) {
                        lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingHourRealmProxy.mn(m, greetingOperatingHour, map));
                    }
                    osList2.k(lValueOf4.longValue());
                }
            }
        } else {
            int size2 = operatingHours.size();
            for (int i2 = 0; i2 < size2; i2++) {
                GreetingOperatingHour greetingOperatingHour2 = operatingHours.get(i2);
                Long lValueOf5 = map.get(greetingOperatingHour2);
                if (lValueOf5 == null) {
                    lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingHourRealmProxy.mn(m, greetingOperatingHour2, map));
                }
                osList2.V(i2, lValueOf5.longValue());
            }
        }
        return jNativeFindFirstNull;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void mn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        long j;
        Table tableN1 = m.n1(GreetingSchedule.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(GreetingSchedule.class);
        long j2 = aVar.e;
        while (it.hasNext()) {
            GreetingSchedule greetingSchedule = (GreetingSchedule) it.next();
            if (!map.containsKey(greetingSchedule)) {
                if ((greetingSchedule instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(greetingSchedule)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) greetingSchedule;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(greetingSchedule, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jNativeFindFirstNull = greetingSchedule.getId() == null ? Table.nativeFindFirstNull(nativePtr, j2) : Table.nativeFindFirstInt(nativePtr, j2, greetingSchedule.getId().longValue());
                long j3 = j2;
                if (jNativeFindFirstNull == -1) {
                    jNativeFindFirstNull = OsObject.createRowWithPrimaryKey(tableN1, j3, greetingSchedule.getId());
                }
                map.put(greetingSchedule, Long.valueOf(jNativeFindFirstNull));
                String facilityCode = greetingSchedule.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstNull, facilityCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstNull, false);
                }
                String parkTypeValue = greetingSchedule.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstNull, parkTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstNull, false);
                }
                String name = greetingSchedule.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstNull, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jNativeFindFirstNull, false);
                }
                Area area = greetingSchedule.getArea();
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
                W<FacilityScheduleAnnotaion> annotations = greetingSchedule.getAnnotations();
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
                    int i = 0;
                    for (int size = annotations.size(); i < size; size = size) {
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
                OsList osList2 = new OsList(tableN1.v(jNativeFindFirstNull), aVar.k);
                W<GreetingOperatingHour> operatingHours = greetingSchedule.getOperatingHours();
                if (operatingHours == null || operatingHours.size() != osList2.Y()) {
                    osList2.K();
                    if (operatingHours != null) {
                        for (GreetingOperatingHour greetingOperatingHour : operatingHours) {
                            Long lValueOf4 = map.get(greetingOperatingHour);
                            if (lValueOf4 == null) {
                                lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingHourRealmProxy.mn(m, greetingOperatingHour, map));
                            }
                            osList2.k(lValueOf4.longValue());
                        }
                    }
                } else {
                    int size2 = operatingHours.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        GreetingOperatingHour greetingOperatingHour2 = operatingHours.get(i2);
                        Long lValueOf5 = map.get(greetingOperatingHour2);
                        if (lValueOf5 == null) {
                            lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingHourRealmProxy.mn(m, greetingOperatingHour2, map));
                        }
                        osList2.V(i2, lValueOf5.longValue());
                    }
                }
                j2 = j3;
                nativePtr = j;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy nn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(GreetingSchedule.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy jp_tokyodisneyresort_portalapp_domain_data_greetingschedulerealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_greetingschedulerealmproxy;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x006d  */
    /* JADX WARN: Code duplicated, block: B:15:0x0079  */
    /* JADX WARN: Code duplicated, block: B:17:0x0088  */
    /* JADX WARN: Code duplicated, block: B:18:0x008c  */
    /* JADX WARN: Code duplicated, block: B:21:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:24:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:33:0x00f6  */
    static GreetingSchedule on(M m, a aVar, GreetingSchedule greetingSchedule, GreetingSchedule greetingSchedule2, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        W<FacilityScheduleAnnotaion> annotations;
        int i;
        W<GreetingOperatingHour> operatingHours;
        W w;
        GreetingOperatingHour greetingOperatingHour;
        GreetingOperatingHour greetingOperatingHour2;
        W w2;
        int i2;
        FacilityScheduleAnnotaion facilityScheduleAnnotaion;
        FacilityScheduleAnnotaion facilityScheduleAnnotaion2;
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(GreetingSchedule.class), set);
        osObjectBuilder.i1(aVar.e, greetingSchedule2.getId());
        osObjectBuilder.n1(aVar.f, greetingSchedule2.getFacilityCode());
        osObjectBuilder.n1(aVar.g, greetingSchedule2.getParkTypeValue());
        osObjectBuilder.n1(aVar.h, greetingSchedule2.getName());
        Area area = greetingSchedule2.getArea();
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
            annotations = greetingSchedule2.getAnnotations();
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
            operatingHours = greetingSchedule2.getOperatingHours();
            if (operatingHours != null) {
                w = new W();
                for (i = 0; i < operatingHours.size(); i++) {
                    greetingOperatingHour = operatingHours.get(i);
                    greetingOperatingHour2 = (GreetingOperatingHour) map2.get(greetingOperatingHour);
                    if (greetingOperatingHour2 != null) {
                        w.add(greetingOperatingHour2);
                    } else {
                        w.add(jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingHourRealmProxy.fn(m2, (jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingHourRealmProxy.a) m2.Y().h(GreetingOperatingHour.class), greetingOperatingHour, true, map2, set2));
                    }
                }
                osObjectBuilder.m1(aVar.k, w);
            } else {
                osObjectBuilder.m1(aVar.k, new W());
            }
            osObjectBuilder.p1();
            return greetingSchedule;
        }
        osObjectBuilder.k1(aVar.i);
        m2 = m;
        map2 = map;
        set2 = set;
        annotations = greetingSchedule2.getAnnotations();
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
        operatingHours = greetingSchedule2.getOperatingHours();
        if (operatingHours != null) {
            w = new W();
            while (i < operatingHours.size()) {
                greetingOperatingHour = operatingHours.get(i);
                greetingOperatingHour2 = (GreetingOperatingHour) map2.get(greetingOperatingHour);
                if (greetingOperatingHour2 != null) {
                    w.add(greetingOperatingHour2);
                } else {
                    w.add(jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingHourRealmProxy.fn(m2, (jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingHourRealmProxy.a) m2.Y().h(GreetingOperatingHour.class), greetingOperatingHour, true, map2, set2));
                }
            }
            osObjectBuilder.m1(aVar.k, w);
        } else {
            osObjectBuilder.m1(aVar.k, new W());
        }
        osObjectBuilder.p1();
        return greetingSchedule;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingSchedule, io.realm.InterfaceC1608t2
    public void C6(W<GreetingOperatingHour> w) {
        int i = 0;
        if (this.i.g()) {
            if (!this.i.c() || this.i.d().contains("operatingHours")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.i.e();
                W<GreetingOperatingHour> w2 = new W<>();
                for (GreetingOperatingHour greetingOperatingHour : w) {
                    if (greetingOperatingHour == null || AbstractC1490c0.Wm(greetingOperatingHour)) {
                        w2.add(greetingOperatingHour);
                    } else {
                        w2.add((GreetingOperatingHour) m.Z0(greetingOperatingHour, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.i.e().i();
        OsList osListG = this.i.f().G(this.h.k);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (GreetingOperatingHour) w.get(i);
                this.i.b(z);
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
            Z z2 = (GreetingOperatingHour) w.get(i);
            this.i.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingSchedule, io.realm.InterfaceC1608t2
    /* JADX INFO: renamed from: G5 */
    public W<GreetingOperatingHour> getOperatingHours() {
        this.i.e().i();
        W<GreetingOperatingHour> w = this.k;
        if (w != null) {
            return w;
        }
        W<GreetingOperatingHour> w2 = new W<>(GreetingOperatingHour.class, this.i.f().G(this.h.k), this.i.e());
        this.k = w2;
        return w2;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.i != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.h = (a) dVar.c();
        J<GreetingSchedule> j = new J<>(this);
        this.i = j;
        j.m(dVar.e());
        this.i.n(dVar.f());
        this.i.j(dVar.b());
        this.i.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingSchedule, io.realm.InterfaceC1608t2
    /* JADX INFO: renamed from: M */
    public Area getArea() {
        this.i.e().i();
        if (this.i.f().N(this.h.i)) {
            return null;
        }
        return (Area) this.i.e().Q(Area.class, this.i.f().q(this.h.i), false, Collections.EMPTY_LIST);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingSchedule, io.realm.InterfaceC1608t2
    public void P(Area area) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.i.e();
        if (!this.i.g()) {
            this.i.e().i();
            if (area == 0) {
                this.i.f().J(this.h.i);
                return;
            } else {
                this.i.b(area);
                this.i.f().i(this.h.i, ((io.realm.internal.o) area).wd().f().T());
                return;
            }
        }
        if (this.i.c()) {
            if (this.i.d().contains("area")) {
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
            io.realm.internal.q qVarF = this.i.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.h.i);
            } else {
                this.i.b(abstractC1490c0);
                qVarF.b().L(this.h.i, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingSchedule, io.realm.InterfaceC1608t2
    /* JADX INFO: renamed from: Z3 */
    public W<FacilityScheduleAnnotaion> getAnnotations() {
        this.i.e().i();
        W<FacilityScheduleAnnotaion> w = this.j;
        if (w != null) {
            return w;
        }
        W<FacilityScheduleAnnotaion> w2 = new W<>(FacilityScheduleAnnotaion.class, this.i.f().G(this.h.j), this.i.e());
        this.j = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingSchedule, io.realm.InterfaceC1608t2
    /* JADX INFO: renamed from: a */
    public Long getId() {
        this.i.e().i();
        if (this.i.f().k(this.h.e)) {
            return null;
        }
        return Long.valueOf(this.i.f().E(this.h.e));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingSchedule, io.realm.InterfaceC1608t2
    public void b(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                this.i.f().n(this.h.h);
                return;
            } else {
                this.i.f().a(this.h.h, str);
                return;
            }
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                qVarF.b().N(this.h.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.h.h, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingSchedule, io.realm.InterfaceC1608t2
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.i.e().i();
        return this.i.f().O(this.h.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingSchedule, io.realm.InterfaceC1608t2
    /* JADX INFO: renamed from: f */
    public String getFacilityCode() {
        this.i.e().i();
        return this.i.f().O(this.h.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingSchedule, io.realm.InterfaceC1608t2
    public void g(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                this.i.f().n(this.h.f);
                return;
            } else {
                this.i.f().a(this.h.f, str);
                return;
            }
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                qVarF.b().N(this.h.f, qVarF.T(), true);
            } else {
                qVarF.b().O(this.h.f, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingSchedule, io.realm.InterfaceC1608t2
    public void h3(W<FacilityScheduleAnnotaion> w) {
        int i = 0;
        if (this.i.g()) {
            if (!this.i.c() || this.i.d().contains("annotations")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.i.e();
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
        this.i.e().i();
        OsList osListG = this.i.f().G(this.h.j);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (FacilityScheduleAnnotaion) w.get(i);
                this.i.b(z);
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
            this.i.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingSchedule, io.realm.InterfaceC1608t2
    /* JADX INFO: renamed from: k */
    public String getParkTypeValue() {
        this.i.e().i();
        return this.i.f().O(this.h.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingSchedule, io.realm.InterfaceC1608t2
    public void l(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                this.i.f().n(this.h.g);
                return;
            } else {
                this.i.f().a(this.h.g, str);
                return;
            }
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                qVarF.b().N(this.h.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.h.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingSchedule, io.realm.InterfaceC1608t2
    public void n5(Long l2) {
        if (this.i.g()) {
            return;
        }
        this.i.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.i;
    }
}
