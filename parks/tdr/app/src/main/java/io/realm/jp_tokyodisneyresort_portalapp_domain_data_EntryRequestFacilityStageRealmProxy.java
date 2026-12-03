package io.realm;

import io.realm.internal.OsList;
import io.realm.internal.OsObject;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Table;
import io.realm.internal.objectstore.OsObjectBuilder;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestAreaInfo;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityStageRealmProxy extends EntryRequestFacilityStage implements io.realm.internal.o, P1 {
    private static final OsObjectSchemaInfo o = on();
    private a l;
    private J<EntryRequestFacilityStage> m;
    private W<EntryRequestAreaInfo> n;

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

        a(OsSchemaInfo osSchemaInfo) {
            super(11);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("EntryRequestFacilityStage");
            this.e = a("stageId", "stageId", osObjectSchemaInfoB);
            this.f = a("areaInfos", "areaInfos", osObjectSchemaInfoB);
            this.g = a("curtainAt", "curtainAt", osObjectSchemaInfoB);
            this.h = a("offerStartAt", "offerStartAt", osObjectSchemaInfoB);
            this.i = a("offerEndAt", "offerEndAt", osObjectSchemaInfoB);
            this.j = a("openAt", "openAt", osObjectSchemaInfoB);
            this.k = a("statusMessage", "statusMessage", osObjectSchemaInfoB);
            this.l = a("announcement", "announcement", osObjectSchemaInfoB);
            this.m = a("announcementFlg", "announcementFlg", osObjectSchemaInfoB);
            this.n = a("stageEnabled", "stageEnabled", osObjectSchemaInfoB);
            this.o = a("offerEnabled", "offerEnabled", osObjectSchemaInfoB);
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
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityStageRealmProxy() {
        this.m.k();
    }

    public static EntryRequestFacilityStage kn(M m, a aVar, EntryRequestFacilityStage entryRequestFacilityStage, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(entryRequestFacilityStage);
        if (z3 != null) {
            return (EntryRequestFacilityStage) z3;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(EntryRequestFacilityStage.class), set);
        osObjectBuilder.n1(aVar.e, entryRequestFacilityStage.getStageId());
        osObjectBuilder.d1(aVar.g, entryRequestFacilityStage.getCurtainAt());
        osObjectBuilder.d1(aVar.h, entryRequestFacilityStage.getOfferStartAt());
        osObjectBuilder.d1(aVar.i, entryRequestFacilityStage.getOfferEndAt());
        osObjectBuilder.d1(aVar.j, entryRequestFacilityStage.getOpenAt());
        osObjectBuilder.n1(aVar.k, entryRequestFacilityStage.getStatusMessage());
        osObjectBuilder.n1(aVar.l, entryRequestFacilityStage.getAnnouncement());
        osObjectBuilder.b1(aVar.m, entryRequestFacilityStage.getAnnouncementFlg());
        osObjectBuilder.b1(aVar.n, entryRequestFacilityStage.getStageEnabled());
        osObjectBuilder.b1(aVar.o, entryRequestFacilityStage.getOfferEnabled());
        jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityStageRealmProxy jp_tokyodisneyresort_portalapp_domain_data_entryrequestfacilitystagerealmproxyUn = un(m, osObjectBuilder.o1());
        map.put(entryRequestFacilityStage, jp_tokyodisneyresort_portalapp_domain_data_entryrequestfacilitystagerealmproxyUn);
        W<EntryRequestAreaInfo> areaInfos = entryRequestFacilityStage.getAreaInfos();
        if (areaInfos != null) {
            W<EntryRequestAreaInfo> areaInfos2 = jp_tokyodisneyresort_portalapp_domain_data_entryrequestfacilitystagerealmproxyUn.getAreaInfos();
            areaInfos2.clear();
            int i = 0;
            while (i < areaInfos.size()) {
                EntryRequestAreaInfo entryRequestAreaInfo = areaInfos.get(i);
                EntryRequestAreaInfo entryRequestAreaInfo2 = (EntryRequestAreaInfo) map.get(entryRequestAreaInfo);
                if (entryRequestAreaInfo2 != null) {
                    areaInfos2.add(entryRequestAreaInfo2);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    areaInfos2.add(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestAreaInfoRealmProxy.dn(m2, (jp_tokyodisneyresort_portalapp_domain_data_EntryRequestAreaInfoRealmProxy.a) m.Y().h(EntryRequestAreaInfo.class), entryRequestAreaInfo, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_data_entryrequestfacilitystagerealmproxyUn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntryRequestFacilityStage ln(M m, a aVar, EntryRequestFacilityStage entryRequestFacilityStage, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((entryRequestFacilityStage instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestFacilityStage)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestFacilityStage;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return entryRequestFacilityStage;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(entryRequestFacilityStage);
        return z2 != null ? (EntryRequestFacilityStage) z2 : kn(m, aVar, entryRequestFacilityStage, z, map, set);
    }

    public static a mn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntryRequestFacilityStage nn(EntryRequestFacilityStage entryRequestFacilityStage, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        EntryRequestFacilityStage entryRequestFacilityStage2;
        if (i > i2 || entryRequestFacilityStage == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(entryRequestFacilityStage);
        if (aVar == null) {
            entryRequestFacilityStage2 = new EntryRequestFacilityStage();
            map.put(entryRequestFacilityStage, new io.realm.internal.o.a<>(i, entryRequestFacilityStage2));
        } else {
            if (i >= aVar.a) {
                return (EntryRequestFacilityStage) aVar.b;
            }
            EntryRequestFacilityStage entryRequestFacilityStage3 = (EntryRequestFacilityStage) aVar.b;
            aVar.a = i;
            entryRequestFacilityStage2 = entryRequestFacilityStage3;
        }
        entryRequestFacilityStage2.N4(entryRequestFacilityStage.getStageId());
        if (i == i2) {
            entryRequestFacilityStage2.vd(null);
        } else {
            W<EntryRequestAreaInfo> areaInfos = entryRequestFacilityStage.getAreaInfos();
            W<EntryRequestAreaInfo> w = new W<>();
            entryRequestFacilityStage2.vd(w);
            int i3 = i + 1;
            int size = areaInfos.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestAreaInfoRealmProxy.fn(areaInfos.get(i4), i3, i2, map));
            }
        }
        entryRequestFacilityStage2.i6(entryRequestFacilityStage.getCurtainAt());
        entryRequestFacilityStage2.sl(entryRequestFacilityStage.getOfferStartAt());
        entryRequestFacilityStage2.wg(entryRequestFacilityStage.getOfferEndAt());
        entryRequestFacilityStage2.u5(entryRequestFacilityStage.getOpenAt());
        entryRequestFacilityStage2.Zk(entryRequestFacilityStage.getStatusMessage());
        entryRequestFacilityStage2.Od(entryRequestFacilityStage.getAnnouncement());
        entryRequestFacilityStage2.Bb(entryRequestFacilityStage.getAnnouncementFlg());
        entryRequestFacilityStage2.K7(entryRequestFacilityStage.getStageEnabled());
        entryRequestFacilityStage2.P9(entryRequestFacilityStage.getOfferEnabled());
        return entryRequestFacilityStage2;
    }

    private static OsObjectSchemaInfo on() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "EntryRequestFacilityStage", false, 11, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "stageId", realmFieldType, false, false, true);
        bVar.a("", "areaInfos", RealmFieldType.LIST, "EntryRequestAreaInfo");
        RealmFieldType realmFieldType2 = RealmFieldType.DATE;
        bVar.b("", "curtainAt", realmFieldType2, false, false, false);
        bVar.b("", "offerStartAt", realmFieldType2, false, false, false);
        bVar.b("", "offerEndAt", realmFieldType2, false, false, false);
        bVar.b("", "openAt", realmFieldType2, false, false, false);
        bVar.b("", "statusMessage", realmFieldType, false, false, false);
        bVar.b("", "announcement", realmFieldType, false, false, false);
        RealmFieldType realmFieldType3 = RealmFieldType.BOOLEAN;
        bVar.b("", "announcementFlg", realmFieldType3, false, false, false);
        bVar.b("", "stageEnabled", realmFieldType3, false, false, false);
        bVar.b("", "offerEnabled", realmFieldType3, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo pn() {
        return o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long qn(M m, EntryRequestFacilityStage entryRequestFacilityStage, Map<Z, Long> map) {
        if ((entryRequestFacilityStage instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestFacilityStage)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestFacilityStage;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EntryRequestFacilityStage.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestFacilityStage.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(entryRequestFacilityStage, Long.valueOf(jCreateRow));
        String stageId = entryRequestFacilityStage.getStageId();
        if (stageId != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, stageId, false);
        }
        W<EntryRequestAreaInfo> areaInfos = entryRequestFacilityStage.getAreaInfos();
        if (areaInfos != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.f);
            for (EntryRequestAreaInfo entryRequestAreaInfo : areaInfos) {
                Long lValueOf = map.get(entryRequestAreaInfo);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestAreaInfoRealmProxy.in(m, entryRequestAreaInfo, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        Date curtainAt = entryRequestFacilityStage.getCurtainAt();
        if (curtainAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.g, jCreateRow, curtainAt.getTime(), false);
        }
        Date offerStartAt = entryRequestFacilityStage.getOfferStartAt();
        if (offerStartAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, offerStartAt.getTime(), false);
        }
        Date offerEndAt = entryRequestFacilityStage.getOfferEndAt();
        if (offerEndAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.i, jCreateRow, offerEndAt.getTime(), false);
        }
        Date openAt = entryRequestFacilityStage.getOpenAt();
        if (openAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.j, jCreateRow, openAt.getTime(), false);
        }
        String statusMessage = entryRequestFacilityStage.getStatusMessage();
        if (statusMessage != null) {
            Table.nativeSetString(nativePtr, aVar.k, jCreateRow, statusMessage, false);
        }
        String announcement = entryRequestFacilityStage.getAnnouncement();
        if (announcement != null) {
            Table.nativeSetString(nativePtr, aVar.l, jCreateRow, announcement, false);
        }
        Boolean announcementFlg = entryRequestFacilityStage.getAnnouncementFlg();
        if (announcementFlg != null) {
            Table.nativeSetBoolean(nativePtr, aVar.m, jCreateRow, announcementFlg.booleanValue(), false);
        }
        Boolean stageEnabled = entryRequestFacilityStage.getStageEnabled();
        if (stageEnabled != null) {
            Table.nativeSetBoolean(nativePtr, aVar.n, jCreateRow, stageEnabled.booleanValue(), false);
        }
        Boolean offerEnabled = entryRequestFacilityStage.getOfferEnabled();
        if (offerEnabled != null) {
            Table.nativeSetBoolean(nativePtr, aVar.o, jCreateRow, offerEnabled.booleanValue(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void rn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(EntryRequestFacilityStage.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestFacilityStage.class);
        while (it.hasNext()) {
            EntryRequestFacilityStage entryRequestFacilityStage = (EntryRequestFacilityStage) it.next();
            if (!map.containsKey(entryRequestFacilityStage)) {
                if ((entryRequestFacilityStage instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestFacilityStage)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entryRequestFacilityStage;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(entryRequestFacilityStage, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(entryRequestFacilityStage, Long.valueOf(jCreateRow));
                String stageId = entryRequestFacilityStage.getStageId();
                if (stageId != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, stageId, false);
                }
                W<EntryRequestAreaInfo> areaInfos = entryRequestFacilityStage.getAreaInfos();
                if (areaInfos != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.f);
                    for (EntryRequestAreaInfo entryRequestAreaInfo : areaInfos) {
                        Long lValueOf = map.get(entryRequestAreaInfo);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestAreaInfoRealmProxy.in(m, entryRequestAreaInfo, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
                Date curtainAt = entryRequestFacilityStage.getCurtainAt();
                if (curtainAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.g, jCreateRow, curtainAt.getTime(), false);
                }
                Date offerStartAt = entryRequestFacilityStage.getOfferStartAt();
                if (offerStartAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, offerStartAt.getTime(), false);
                }
                Date offerEndAt = entryRequestFacilityStage.getOfferEndAt();
                if (offerEndAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.i, jCreateRow, offerEndAt.getTime(), false);
                }
                Date openAt = entryRequestFacilityStage.getOpenAt();
                if (openAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.j, jCreateRow, openAt.getTime(), false);
                }
                String statusMessage = entryRequestFacilityStage.getStatusMessage();
                if (statusMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.k, jCreateRow, statusMessage, false);
                }
                String announcement = entryRequestFacilityStage.getAnnouncement();
                if (announcement != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jCreateRow, announcement, false);
                }
                Boolean announcementFlg = entryRequestFacilityStage.getAnnouncementFlg();
                if (announcementFlg != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.m, jCreateRow, announcementFlg.booleanValue(), false);
                }
                Boolean stageEnabled = entryRequestFacilityStage.getStageEnabled();
                if (stageEnabled != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.n, jCreateRow, stageEnabled.booleanValue(), false);
                }
                Boolean offerEnabled = entryRequestFacilityStage.getOfferEnabled();
                if (offerEnabled != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.o, jCreateRow, offerEnabled.booleanValue(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long sn(M m, EntryRequestFacilityStage entryRequestFacilityStage, Map<Z, Long> map) {
        if ((entryRequestFacilityStage instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestFacilityStage)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestFacilityStage;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EntryRequestFacilityStage.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestFacilityStage.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(entryRequestFacilityStage, Long.valueOf(jCreateRow));
        String stageId = entryRequestFacilityStage.getStageId();
        if (stageId != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, stageId, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.f);
        W<EntryRequestAreaInfo> areaInfos = entryRequestFacilityStage.getAreaInfos();
        if (areaInfos == null || areaInfos.size() != osList.Y()) {
            osList.K();
            if (areaInfos != null) {
                for (EntryRequestAreaInfo entryRequestAreaInfo : areaInfos) {
                    Long lValueOf = map.get(entryRequestAreaInfo);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestAreaInfoRealmProxy.kn(m, entryRequestAreaInfo, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = areaInfos.size();
            for (int i = 0; i < size; i++) {
                EntryRequestAreaInfo entryRequestAreaInfo2 = areaInfos.get(i);
                Long lValueOf2 = map.get(entryRequestAreaInfo2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestAreaInfoRealmProxy.kn(m, entryRequestAreaInfo2, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        Date curtainAt = entryRequestFacilityStage.getCurtainAt();
        if (curtainAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.g, jCreateRow, curtainAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        Date offerStartAt = entryRequestFacilityStage.getOfferStartAt();
        if (offerStartAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, offerStartAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        Date offerEndAt = entryRequestFacilityStage.getOfferEndAt();
        if (offerEndAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.i, jCreateRow, offerEndAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        }
        Date openAt = entryRequestFacilityStage.getOpenAt();
        if (openAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.j, jCreateRow, openAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
        }
        String statusMessage = entryRequestFacilityStage.getStatusMessage();
        if (statusMessage != null) {
            Table.nativeSetString(nativePtr, aVar.k, jCreateRow, statusMessage, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
        }
        String announcement = entryRequestFacilityStage.getAnnouncement();
        if (announcement != null) {
            Table.nativeSetString(nativePtr, aVar.l, jCreateRow, announcement, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.l, jCreateRow, false);
        }
        Boolean announcementFlg = entryRequestFacilityStage.getAnnouncementFlg();
        if (announcementFlg != null) {
            Table.nativeSetBoolean(nativePtr, aVar.m, jCreateRow, announcementFlg.booleanValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.m, jCreateRow, false);
        }
        Boolean stageEnabled = entryRequestFacilityStage.getStageEnabled();
        if (stageEnabled != null) {
            Table.nativeSetBoolean(nativePtr, aVar.n, jCreateRow, stageEnabled.booleanValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.n, jCreateRow, false);
        }
        Boolean offerEnabled = entryRequestFacilityStage.getOfferEnabled();
        if (offerEnabled != null) {
            Table.nativeSetBoolean(nativePtr, aVar.o, jCreateRow, offerEnabled.booleanValue(), false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.o, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void tn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table table;
        long j;
        long j2;
        long j3;
        Table tableN1 = m.n1(EntryRequestFacilityStage.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestFacilityStage.class);
        while (it.hasNext()) {
            EntryRequestFacilityStage entryRequestFacilityStage = (EntryRequestFacilityStage) it.next();
            if (!map.containsKey(entryRequestFacilityStage)) {
                if ((entryRequestFacilityStage instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestFacilityStage)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entryRequestFacilityStage;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(entryRequestFacilityStage, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(entryRequestFacilityStage, Long.valueOf(jCreateRow));
                String stageId = entryRequestFacilityStage.getStageId();
                if (stageId != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, stageId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.f);
                W<EntryRequestAreaInfo> areaInfos = entryRequestFacilityStage.getAreaInfos();
                if (areaInfos == null || areaInfos.size() != osList.Y()) {
                    table = tableN1;
                    j = nativePtr;
                    j2 = jCreateRow;
                    osList.K();
                    if (areaInfos != null) {
                        for (EntryRequestAreaInfo entryRequestAreaInfo : areaInfos) {
                            Long lValueOf = map.get(entryRequestAreaInfo);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestAreaInfoRealmProxy.kn(m, entryRequestAreaInfo, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = areaInfos.size();
                    int i = 0;
                    while (i < size) {
                        EntryRequestAreaInfo entryRequestAreaInfo2 = areaInfos.get(i);
                        Long lValueOf2 = map.get(entryRequestAreaInfo2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestAreaInfoRealmProxy.kn(m, entryRequestAreaInfo2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                        i++;
                        areaInfos = areaInfos;
                        tableN1 = tableN1;
                        nativePtr = nativePtr;
                        jCreateRow = jCreateRow;
                    }
                    table = tableN1;
                    j = nativePtr;
                    j2 = jCreateRow;
                }
                Date curtainAt = entryRequestFacilityStage.getCurtainAt();
                if (curtainAt != null) {
                    nativePtr = j;
                    j3 = j2;
                    Table.nativeSetTimestamp(nativePtr, aVar.g, j3, curtainAt.getTime(), false);
                } else {
                    nativePtr = j;
                    j3 = j2;
                    Table.nativeSetNull(nativePtr, aVar.g, j3, false);
                }
                Date offerStartAt = entryRequestFacilityStage.getOfferStartAt();
                if (offerStartAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.h, j3, offerStartAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, j3, false);
                }
                Date offerEndAt = entryRequestFacilityStage.getOfferEndAt();
                if (offerEndAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.i, j3, offerEndAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, j3, false);
                }
                Date openAt = entryRequestFacilityStage.getOpenAt();
                if (openAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.j, j3, openAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, j3, false);
                }
                String statusMessage = entryRequestFacilityStage.getStatusMessage();
                if (statusMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.k, j3, statusMessage, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.k, j3, false);
                }
                String announcement = entryRequestFacilityStage.getAnnouncement();
                if (announcement != null) {
                    Table.nativeSetString(nativePtr, aVar.l, j3, announcement, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.l, j3, false);
                }
                Boolean announcementFlg = entryRequestFacilityStage.getAnnouncementFlg();
                if (announcementFlg != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.m, j3, announcementFlg.booleanValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.m, j3, false);
                }
                Boolean stageEnabled = entryRequestFacilityStage.getStageEnabled();
                if (stageEnabled != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.n, j3, stageEnabled.booleanValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.n, j3, false);
                }
                Boolean offerEnabled = entryRequestFacilityStage.getOfferEnabled();
                if (offerEnabled != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.o, j3, offerEnabled.booleanValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.o, j3, false);
                }
                tableN1 = table;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityStageRealmProxy un(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(EntryRequestFacilityStage.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityStageRealmProxy jp_tokyodisneyresort_portalapp_domain_data_entryrequestfacilitystagerealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityStageRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_entryrequestfacilitystagerealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage, io.realm.P1
    /* JADX INFO: renamed from: B7 */
    public Date getOfferEndAt() {
        this.m.e().i();
        if (this.m.f().k(this.l.i)) {
            return null;
        }
        return this.m.f().H(this.l.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage, io.realm.P1
    public void Bb(Boolean bool) {
        if (!this.m.g()) {
            this.m.e().i();
            if (bool == null) {
                this.m.f().n(this.l.m);
                return;
            } else {
                this.m.f().x(this.l.m, bool.booleanValue());
                return;
            }
        }
        if (this.m.c()) {
            io.realm.internal.q qVarF = this.m.f();
            if (bool == null) {
                qVarF.b().N(this.l.m, qVarF.T(), true);
            } else {
                qVarF.b().I(this.l.m, qVarF.T(), bool.booleanValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage, io.realm.P1
    /* JADX INFO: renamed from: H5 */
    public Date getCurtainAt() {
        this.m.e().i();
        if (this.m.f().k(this.l.g)) {
            return null;
        }
        return this.m.f().H(this.l.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage, io.realm.P1
    public void K7(Boolean bool) {
        if (!this.m.g()) {
            this.m.e().i();
            if (bool == null) {
                this.m.f().n(this.l.n);
                return;
            } else {
                this.m.f().x(this.l.n, bool.booleanValue());
                return;
            }
        }
        if (this.m.c()) {
            io.realm.internal.q qVarF = this.m.f();
            if (bool == null) {
                qVarF.b().N(this.l.n, qVarF.T(), true);
            } else {
                qVarF.b().I(this.l.n, qVarF.T(), bool.booleanValue(), true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.m != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.l = (a) dVar.c();
        J<EntryRequestFacilityStage> j = new J<>(this);
        this.m = j;
        j.m(dVar.e());
        this.m.n(dVar.f());
        this.m.j(dVar.b());
        this.m.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage, io.realm.P1
    public void N4(String str) {
        if (!this.m.g()) {
            this.m.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'stageId' to null.");
            }
            this.m.f().a(this.l.e, str);
            return;
        }
        if (this.m.c()) {
            io.realm.internal.q qVarF = this.m.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'stageId' to null.");
            }
            qVarF.b().O(this.l.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage, io.realm.P1
    public void Od(String str) {
        if (!this.m.g()) {
            this.m.e().i();
            if (str == null) {
                this.m.f().n(this.l.l);
                return;
            } else {
                this.m.f().a(this.l.l, str);
                return;
            }
        }
        if (this.m.c()) {
            io.realm.internal.q qVarF = this.m.f();
            if (str == null) {
                qVarF.b().N(this.l.l, qVarF.T(), true);
            } else {
                qVarF.b().O(this.l.l, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage, io.realm.P1
    public void P9(Boolean bool) {
        if (!this.m.g()) {
            this.m.e().i();
            if (bool == null) {
                this.m.f().n(this.l.o);
                return;
            } else {
                this.m.f().x(this.l.o, bool.booleanValue());
                return;
            }
        }
        if (this.m.c()) {
            io.realm.internal.q qVarF = this.m.f();
            if (bool == null) {
                qVarF.b().N(this.l.o, qVarF.T(), true);
            } else {
                qVarF.b().I(this.l.o, qVarF.T(), bool.booleanValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage, io.realm.P1
    /* JADX INFO: renamed from: Sa */
    public W<EntryRequestAreaInfo> getAreaInfos() {
        this.m.e().i();
        W<EntryRequestAreaInfo> w = this.n;
        if (w != null) {
            return w;
        }
        W<EntryRequestAreaInfo> w2 = new W<>(EntryRequestAreaInfo.class, this.m.f().G(this.l.f), this.m.e());
        this.n = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage, io.realm.P1
    /* JADX INFO: renamed from: Sd */
    public String getStatusMessage() {
        this.m.e().i();
        return this.m.f().O(this.l.k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage, io.realm.P1
    /* JADX INFO: renamed from: Th */
    public Date getOfferStartAt() {
        this.m.e().i();
        if (this.m.f().k(this.l.h)) {
            return null;
        }
        return this.m.f().H(this.l.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage, io.realm.P1
    public void Zk(String str) {
        if (!this.m.g()) {
            this.m.e().i();
            if (str == null) {
                this.m.f().n(this.l.k);
                return;
            } else {
                this.m.f().a(this.l.k, str);
                return;
            }
        }
        if (this.m.c()) {
            io.realm.internal.q qVarF = this.m.f();
            if (str == null) {
                qVarF.b().N(this.l.k, qVarF.T(), true);
            } else {
                qVarF.b().O(this.l.k, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage, io.realm.P1
    /* JADX INFO: renamed from: dj */
    public Boolean getOfferEnabled() {
        this.m.e().i();
        if (this.m.f().k(this.l.o)) {
            return null;
        }
        return Boolean.valueOf(this.m.f().D(this.l.o));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage, io.realm.P1
    public void i6(Date date) {
        if (!this.m.g()) {
            this.m.e().i();
            if (date == null) {
                this.m.f().n(this.l.g);
                return;
            } else {
                this.m.f().t(this.l.g, date);
                return;
            }
        }
        if (this.m.c()) {
            io.realm.internal.q qVarF = this.m.f();
            if (date == null) {
                qVarF.b().N(this.l.g, qVarF.T(), true);
            } else {
                qVarF.b().J(this.l.g, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage, io.realm.P1
    /* JADX INFO: renamed from: k4 */
    public Date getOpenAt() {
        this.m.e().i();
        if (this.m.f().k(this.l.j)) {
            return null;
        }
        return this.m.f().H(this.l.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage, io.realm.P1
    /* JADX INFO: renamed from: n4 */
    public String getStageId() {
        this.m.e().i();
        return this.m.f().O(this.l.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage, io.realm.P1
    /* JADX INFO: renamed from: qd */
    public String getAnnouncement() {
        this.m.e().i();
        return this.m.f().O(this.l.l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage, io.realm.P1
    public void sl(Date date) {
        if (!this.m.g()) {
            this.m.e().i();
            if (date == null) {
                this.m.f().n(this.l.h);
                return;
            } else {
                this.m.f().t(this.l.h, date);
                return;
            }
        }
        if (this.m.c()) {
            io.realm.internal.q qVarF = this.m.f();
            if (date == null) {
                qVarF.b().N(this.l.h, qVarF.T(), true);
            } else {
                qVarF.b().J(this.l.h, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage, io.realm.P1
    public void u5(Date date) {
        if (!this.m.g()) {
            this.m.e().i();
            if (date == null) {
                this.m.f().n(this.l.j);
                return;
            } else {
                this.m.f().t(this.l.j, date);
                return;
            }
        }
        if (this.m.c()) {
            io.realm.internal.q qVarF = this.m.f();
            if (date == null) {
                qVarF.b().N(this.l.j, qVarF.T(), true);
            } else {
                qVarF.b().J(this.l.j, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage, io.realm.P1
    /* JADX INFO: renamed from: ue */
    public Boolean getStageEnabled() {
        this.m.e().i();
        if (this.m.f().k(this.l.n)) {
            return null;
        }
        return Boolean.valueOf(this.m.f().D(this.l.n));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage, io.realm.P1
    public void vd(W<EntryRequestAreaInfo> w) {
        int i = 0;
        if (this.m.g()) {
            if (!this.m.c() || this.m.d().contains("areaInfos")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.m.e();
                W<EntryRequestAreaInfo> w2 = new W<>();
                for (EntryRequestAreaInfo entryRequestAreaInfo : w) {
                    if (entryRequestAreaInfo == null || AbstractC1490c0.Wm(entryRequestAreaInfo)) {
                        w2.add(entryRequestAreaInfo);
                    } else {
                        w2.add((EntryRequestAreaInfo) m.Z0(entryRequestAreaInfo, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.m.e().i();
        OsList osListG = this.m.f().G(this.l.f);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (EntryRequestAreaInfo) w.get(i);
                this.m.b(z);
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
            Z z2 = (EntryRequestAreaInfo) w.get(i);
            this.m.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage, io.realm.P1
    /* JADX INFO: renamed from: wb */
    public Boolean getAnnouncementFlg() {
        this.m.e().i();
        if (this.m.f().k(this.l.m)) {
            return null;
        }
        return Boolean.valueOf(this.m.f().D(this.l.m));
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.m;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage, io.realm.P1
    public void wg(Date date) {
        if (!this.m.g()) {
            this.m.e().i();
            if (date == null) {
                this.m.f().n(this.l.i);
                return;
            } else {
                this.m.f().t(this.l.i, date);
                return;
            }
        }
        if (this.m.c()) {
            io.realm.internal.q qVarF = this.m.f();
            if (date == null) {
                qVarF.b().N(this.l.i, qVarF.T(), true);
            } else {
                qVarF.b().J(this.l.i, qVarF.T(), date, true);
            }
        }
    }
}
