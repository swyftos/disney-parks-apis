package io.realm;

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
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestSeatTypeInfo;
import jp.tokyodisneyresort.portalapp.domain.data.SeatImage;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityMasterRealmProxy extends EntryRequestFacilityMaster implements io.realm.internal.o, O1 {
    private static final OsObjectSchemaInfo x = Hn();
    private a t;
    private J<EntryRequestFacilityMaster> u;
    private W<SeatImage> v;
    private W<EntryRequestSeatTypeInfo> w;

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
        long q;
        long r;
        long s;
        long t;
        long u;
        long v;
        long w;

        a(OsSchemaInfo osSchemaInfo) {
            super(19);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("EntryRequestFacilityMaster");
            this.e = a("showId", "showId", osObjectSchemaInfoB);
            this.f = a("showName", "showName", osObjectSchemaInfoB);
            this.g = a("parkTypeValue", "parkTypeValue", osObjectSchemaInfoB);
            this.h = a("seatImages", "seatImages", osObjectSchemaInfoB);
            this.i = a("description", "description", osObjectSchemaInfoB);
            this.j = a("performanceTime", "performanceTime", osObjectSchemaInfoB);
            this.k = a("seatTypeInfos", "seatTypeInfos", osObjectSchemaInfoB);
            this.l = a("caution", "caution", osObjectSchemaInfoB);
            this.m = a("winningNote", "winningNote", osObjectSchemaInfoB);
            this.n = a("displayText1", "displayText1", osObjectSchemaInfoB);
            this.o = a("displayText2", "displayText2", osObjectSchemaInfoB);
            this.p = a("displayText3", "displayText3", osObjectSchemaInfoB);
            this.q = a("displayText4", "displayText4", osObjectSchemaInfoB);
            this.r = a("displayText5", "displayText5", osObjectSchemaInfoB);
            this.s = a("showVenue", "showVenue", osObjectSchemaInfoB);
            this.t = a("tip", "tip", osObjectSchemaInfoB);
            this.u = a("entertainment", "entertainment", osObjectSchemaInfoB);
            this.v = a("entryRequestVenue", "entryRequestVenue", osObjectSchemaInfoB);
            this.w = a("weight", "weight", osObjectSchemaInfoB);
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
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityMasterRealmProxy() {
        this.u.k();
    }

    public static EntryRequestFacilityMaster Dn(M m, a aVar, EntryRequestFacilityMaster entryRequestFacilityMaster, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(entryRequestFacilityMaster);
        if (oVar != null) {
            return (EntryRequestFacilityMaster) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(EntryRequestFacilityMaster.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(entryRequestFacilityMaster.getShowId()));
        osObjectBuilder.n1(aVar.f, entryRequestFacilityMaster.getShowName());
        osObjectBuilder.n1(aVar.g, entryRequestFacilityMaster.getParkTypeValue());
        osObjectBuilder.n1(aVar.i, entryRequestFacilityMaster.getDescription());
        osObjectBuilder.n1(aVar.j, entryRequestFacilityMaster.getPerformanceTime());
        osObjectBuilder.n1(aVar.l, entryRequestFacilityMaster.getCaution());
        osObjectBuilder.n1(aVar.m, entryRequestFacilityMaster.getWinningNote());
        osObjectBuilder.n1(aVar.n, entryRequestFacilityMaster.getDisplayText1());
        osObjectBuilder.n1(aVar.o, entryRequestFacilityMaster.getDisplayText2());
        osObjectBuilder.n1(aVar.p, entryRequestFacilityMaster.getDisplayText3());
        osObjectBuilder.n1(aVar.q, entryRequestFacilityMaster.getDisplayText4());
        osObjectBuilder.n1(aVar.r, entryRequestFacilityMaster.getDisplayText5());
        osObjectBuilder.n1(aVar.s, entryRequestFacilityMaster.getShowVenue());
        osObjectBuilder.n1(aVar.t, entryRequestFacilityMaster.getTip());
        osObjectBuilder.i1(aVar.w, Long.valueOf(entryRequestFacilityMaster.getWeight()));
        jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityMasterRealmProxy jp_tokyodisneyresort_portalapp_domain_data_entryrequestfacilitymasterrealmproxyNn = Nn(m, osObjectBuilder.o1());
        map.put(entryRequestFacilityMaster, jp_tokyodisneyresort_portalapp_domain_data_entryrequestfacilitymasterrealmproxyNn);
        W<SeatImage> seatImages = entryRequestFacilityMaster.getSeatImages();
        if (seatImages != null) {
            W<SeatImage> seatImages2 = jp_tokyodisneyresort_portalapp_domain_data_entryrequestfacilitymasterrealmproxyNn.getSeatImages();
            seatImages2.clear();
            for (int i = 0; i < seatImages.size(); i++) {
                SeatImage seatImage = seatImages.get(i);
                SeatImage seatImage2 = (SeatImage) map.get(seatImage);
                if (seatImage2 != null) {
                    seatImages2.add(seatImage2);
                } else {
                    seatImages2.add(jp_tokyodisneyresort_portalapp_domain_data_SeatImageRealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_data_SeatImageRealmProxy.a) m.Y().h(SeatImage.class), seatImage, z, map, set));
                }
            }
        }
        W<EntryRequestSeatTypeInfo> seatTypeInfos = entryRequestFacilityMaster.getSeatTypeInfos();
        if (seatTypeInfos != null) {
            W<EntryRequestSeatTypeInfo> seatTypeInfos2 = jp_tokyodisneyresort_portalapp_domain_data_entryrequestfacilitymasterrealmproxyNn.getSeatTypeInfos();
            seatTypeInfos2.clear();
            for (int i2 = 0; i2 < seatTypeInfos.size(); i2++) {
                EntryRequestSeatTypeInfo entryRequestSeatTypeInfo = seatTypeInfos.get(i2);
                EntryRequestSeatTypeInfo entryRequestSeatTypeInfo2 = (EntryRequestSeatTypeInfo) map.get(entryRequestSeatTypeInfo);
                if (entryRequestSeatTypeInfo2 != null) {
                    seatTypeInfos2.add(entryRequestSeatTypeInfo2);
                } else {
                    seatTypeInfos2.add(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestSeatTypeInfoRealmProxy.hn(m, (jp_tokyodisneyresort_portalapp_domain_data_EntryRequestSeatTypeInfoRealmProxy.a) m.Y().h(EntryRequestSeatTypeInfo.class), entryRequestSeatTypeInfo, z, map, set));
                }
            }
        }
        Entertainment entertainment = entryRequestFacilityMaster.getEntertainment();
        if (entertainment == null) {
            jp_tokyodisneyresort_portalapp_domain_data_entryrequestfacilitymasterrealmproxyNn.W2(null);
        } else {
            Entertainment entertainment2 = (Entertainment) map.get(entertainment);
            if (entertainment2 != null) {
                jp_tokyodisneyresort_portalapp_domain_data_entryrequestfacilitymasterrealmproxyNn.W2(entertainment2);
            } else {
                jp_tokyodisneyresort_portalapp_domain_data_entryrequestfacilitymasterrealmproxyNn.W2(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.vn(m, (jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.a) m.Y().h(Entertainment.class), entertainment, z, map, set));
            }
        }
        ServiceSpot entryRequestVenue = entryRequestFacilityMaster.getEntryRequestVenue();
        if (entryRequestVenue == null) {
            jp_tokyodisneyresort_portalapp_domain_data_entryrequestfacilitymasterrealmproxyNn.M6(null);
            return jp_tokyodisneyresort_portalapp_domain_data_entryrequestfacilitymasterrealmproxyNn;
        }
        ServiceSpot serviceSpot = (ServiceSpot) map.get(entryRequestVenue);
        if (serviceSpot != null) {
            jp_tokyodisneyresort_portalapp_domain_data_entryrequestfacilitymasterrealmproxyNn.M6(serviceSpot);
            return jp_tokyodisneyresort_portalapp_domain_data_entryrequestfacilitymasterrealmproxyNn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_entryrequestfacilitymasterrealmproxyNn.M6(jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy.on(m, (jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy.a) m.Y().h(ServiceSpot.class), entryRequestVenue, z, map, set));
        return jp_tokyodisneyresort_portalapp_domain_data_entryrequestfacilitymasterrealmproxyNn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntryRequestFacilityMaster En(M m, a aVar, EntryRequestFacilityMaster entryRequestFacilityMaster, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((entryRequestFacilityMaster instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestFacilityMaster)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestFacilityMaster;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return entryRequestFacilityMaster;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(entryRequestFacilityMaster);
        return z2 != null ? (EntryRequestFacilityMaster) z2 : Dn(m, aVar, entryRequestFacilityMaster, z, map, set);
    }

    public static a Fn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntryRequestFacilityMaster Gn(EntryRequestFacilityMaster entryRequestFacilityMaster, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        EntryRequestFacilityMaster entryRequestFacilityMaster2;
        if (i > i2 || entryRequestFacilityMaster == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(entryRequestFacilityMaster);
        if (aVar == null) {
            entryRequestFacilityMaster2 = new EntryRequestFacilityMaster();
            map.put(entryRequestFacilityMaster, new io.realm.internal.o.a<>(i, entryRequestFacilityMaster2));
        } else {
            if (i >= aVar.a) {
                return (EntryRequestFacilityMaster) aVar.b;
            }
            EntryRequestFacilityMaster entryRequestFacilityMaster3 = (EntryRequestFacilityMaster) aVar.b;
            aVar.a = i;
            entryRequestFacilityMaster2 = entryRequestFacilityMaster3;
        }
        entryRequestFacilityMaster2.Y3(entryRequestFacilityMaster.getShowId());
        entryRequestFacilityMaster2.i3(entryRequestFacilityMaster.getShowName());
        entryRequestFacilityMaster2.l(entryRequestFacilityMaster.getParkTypeValue());
        if (i == i2) {
            entryRequestFacilityMaster2.c5(null);
        } else {
            W<SeatImage> seatImages = entryRequestFacilityMaster.getSeatImages();
            W<SeatImage> w = new W<>();
            entryRequestFacilityMaster2.c5(w);
            int i3 = i + 1;
            int size = seatImages.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_data_SeatImageRealmProxy.en(seatImages.get(i4), i3, i2, map));
            }
        }
        entryRequestFacilityMaster2.M3(entryRequestFacilityMaster.getDescription());
        entryRequestFacilityMaster2.p5(entryRequestFacilityMaster.getPerformanceTime());
        if (i == i2) {
            entryRequestFacilityMaster2.G6(null);
        } else {
            W<EntryRequestSeatTypeInfo> seatTypeInfos = entryRequestFacilityMaster.getSeatTypeInfos();
            W<EntryRequestSeatTypeInfo> w2 = new W<>();
            entryRequestFacilityMaster2.G6(w2);
            int i9 = i + 1;
            int size2 = seatTypeInfos.size();
            for (int i10 = 0; i10 < size2; i10++) {
                w2.add(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestSeatTypeInfoRealmProxy.jn(seatTypeInfos.get(i10), i9, i2, map));
            }
        }
        entryRequestFacilityMaster2.G(entryRequestFacilityMaster.getCaution());
        entryRequestFacilityMaster2.C5(entryRequestFacilityMaster.getWinningNote());
        entryRequestFacilityMaster2.q6(entryRequestFacilityMaster.getDisplayText1());
        entryRequestFacilityMaster2.x6(entryRequestFacilityMaster.getDisplayText2());
        entryRequestFacilityMaster2.Q5(entryRequestFacilityMaster.getDisplayText3());
        entryRequestFacilityMaster2.b6(entryRequestFacilityMaster.getDisplayText4());
        entryRequestFacilityMaster2.I5(entryRequestFacilityMaster.getDisplayText5());
        entryRequestFacilityMaster2.h6(entryRequestFacilityMaster.getShowVenue());
        entryRequestFacilityMaster2.r6(entryRequestFacilityMaster.getTip());
        int i11 = i + 1;
        entryRequestFacilityMaster2.W2(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.xn(entryRequestFacilityMaster.getEntertainment(), i11, i2, map));
        entryRequestFacilityMaster2.M6(jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy.qn(entryRequestFacilityMaster.getEntryRequestVenue(), i11, i2, map));
        entryRequestFacilityMaster2.h(entryRequestFacilityMaster.getWeight());
        return entryRequestFacilityMaster2;
    }

    private static OsObjectSchemaInfo Hn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "EntryRequestFacilityMaster", false, 19, 0);
        RealmFieldType realmFieldType = RealmFieldType.INTEGER;
        bVar.b("", "showId", realmFieldType, false, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.STRING;
        bVar.b("", "showName", realmFieldType2, false, false, false);
        bVar.b("", "parkTypeValue", realmFieldType2, false, false, false);
        RealmFieldType realmFieldType3 = RealmFieldType.LIST;
        bVar.a("", "seatImages", realmFieldType3, "SeatImage");
        bVar.b("", "description", realmFieldType2, false, false, false);
        bVar.b("", "performanceTime", realmFieldType2, false, false, false);
        bVar.a("", "seatTypeInfos", realmFieldType3, "EntryRequestSeatTypeInfo");
        bVar.b("", "caution", realmFieldType2, false, false, false);
        bVar.b("", "winningNote", realmFieldType2, false, false, false);
        bVar.b("", "displayText1", realmFieldType2, false, false, false);
        bVar.b("", "displayText2", realmFieldType2, false, false, false);
        bVar.b("", "displayText3", realmFieldType2, false, false, false);
        bVar.b("", "displayText4", realmFieldType2, false, false, false);
        bVar.b("", "displayText5", realmFieldType2, false, false, false);
        bVar.b("", "showVenue", realmFieldType2, false, false, false);
        bVar.b("", "tip", realmFieldType2, false, false, false);
        RealmFieldType realmFieldType4 = RealmFieldType.OBJECT;
        bVar.a("", "entertainment", realmFieldType4, "Entertainment");
        bVar.a("", "entryRequestVenue", realmFieldType4, "ServiceSpot");
        bVar.b("", "weight", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo In() {
        return x;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Jn(M m, EntryRequestFacilityMaster entryRequestFacilityMaster, Map<Z, Long> map) {
        if ((entryRequestFacilityMaster instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestFacilityMaster)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestFacilityMaster;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EntryRequestFacilityMaster.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestFacilityMaster.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(entryRequestFacilityMaster, Long.valueOf(jCreateRow));
        Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, entryRequestFacilityMaster.getShowId(), false);
        String showName = entryRequestFacilityMaster.getShowName();
        if (showName != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, showName, false);
        }
        String parkTypeValue = entryRequestFacilityMaster.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, parkTypeValue, false);
        }
        W<SeatImage> seatImages = entryRequestFacilityMaster.getSeatImages();
        if (seatImages != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.h);
            for (SeatImage seatImage : seatImages) {
                Long lValueOf = map.get(seatImage);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SeatImageRealmProxy.hn(m, seatImage, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        String description = entryRequestFacilityMaster.getDescription();
        if (description != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, description, false);
        }
        String performanceTime = entryRequestFacilityMaster.getPerformanceTime();
        if (performanceTime != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, performanceTime, false);
        }
        W<EntryRequestSeatTypeInfo> seatTypeInfos = entryRequestFacilityMaster.getSeatTypeInfos();
        if (seatTypeInfos != null) {
            OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.k);
            for (EntryRequestSeatTypeInfo entryRequestSeatTypeInfo : seatTypeInfos) {
                Long lValueOf2 = map.get(entryRequestSeatTypeInfo);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestSeatTypeInfoRealmProxy.mn(m, entryRequestSeatTypeInfo, map));
                }
                osList2.k(lValueOf2.longValue());
            }
        }
        String caution = entryRequestFacilityMaster.getCaution();
        if (caution != null) {
            Table.nativeSetString(nativePtr, aVar.l, jCreateRow, caution, false);
        }
        String winningNote = entryRequestFacilityMaster.getWinningNote();
        if (winningNote != null) {
            Table.nativeSetString(nativePtr, aVar.m, jCreateRow, winningNote, false);
        }
        String displayText1 = entryRequestFacilityMaster.getDisplayText1();
        if (displayText1 != null) {
            Table.nativeSetString(nativePtr, aVar.n, jCreateRow, displayText1, false);
        }
        String displayText2 = entryRequestFacilityMaster.getDisplayText2();
        if (displayText2 != null) {
            Table.nativeSetString(nativePtr, aVar.o, jCreateRow, displayText2, false);
        }
        String displayText3 = entryRequestFacilityMaster.getDisplayText3();
        if (displayText3 != null) {
            Table.nativeSetString(nativePtr, aVar.p, jCreateRow, displayText3, false);
        }
        String displayText4 = entryRequestFacilityMaster.getDisplayText4();
        if (displayText4 != null) {
            Table.nativeSetString(nativePtr, aVar.q, jCreateRow, displayText4, false);
        }
        String displayText5 = entryRequestFacilityMaster.getDisplayText5();
        if (displayText5 != null) {
            Table.nativeSetString(nativePtr, aVar.r, jCreateRow, displayText5, false);
        }
        String showVenue = entryRequestFacilityMaster.getShowVenue();
        if (showVenue != null) {
            Table.nativeSetString(nativePtr, aVar.s, jCreateRow, showVenue, false);
        }
        String tip = entryRequestFacilityMaster.getTip();
        if (tip != null) {
            Table.nativeSetString(nativePtr, aVar.t, jCreateRow, tip, false);
        }
        Entertainment entertainment = entryRequestFacilityMaster.getEntertainment();
        if (entertainment != null) {
            Long lValueOf3 = map.get(entertainment);
            if (lValueOf3 == null) {
                lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.An(m, entertainment, map));
            }
            Table.nativeSetLink(nativePtr, aVar.u, jCreateRow, lValueOf3.longValue(), false);
        }
        ServiceSpot entryRequestVenue = entryRequestFacilityMaster.getEntryRequestVenue();
        if (entryRequestVenue != null) {
            Long lValueOf4 = map.get(entryRequestVenue);
            if (lValueOf4 == null) {
                lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy.tn(m, entryRequestVenue, map));
            }
            Table.nativeSetLink(nativePtr, aVar.v, jCreateRow, lValueOf4.longValue(), false);
        }
        Table.nativeSetLong(nativePtr, aVar.w, jCreateRow, entryRequestFacilityMaster.getWeight(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(EntryRequestFacilityMaster.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestFacilityMaster.class);
        while (it.hasNext()) {
            EntryRequestFacilityMaster entryRequestFacilityMaster = (EntryRequestFacilityMaster) it.next();
            if (!map.containsKey(entryRequestFacilityMaster)) {
                if ((entryRequestFacilityMaster instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestFacilityMaster)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entryRequestFacilityMaster;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(entryRequestFacilityMaster, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(entryRequestFacilityMaster, Long.valueOf(jCreateRow));
                Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, entryRequestFacilityMaster.getShowId(), false);
                String showName = entryRequestFacilityMaster.getShowName();
                if (showName != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, showName, false);
                }
                String parkTypeValue = entryRequestFacilityMaster.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, parkTypeValue, false);
                }
                W<SeatImage> seatImages = entryRequestFacilityMaster.getSeatImages();
                if (seatImages != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.h);
                    for (SeatImage seatImage : seatImages) {
                        Long lValueOf = map.get(seatImage);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SeatImageRealmProxy.hn(m, seatImage, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
                String description = entryRequestFacilityMaster.getDescription();
                if (description != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, description, false);
                }
                String performanceTime = entryRequestFacilityMaster.getPerformanceTime();
                if (performanceTime != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, performanceTime, false);
                }
                W<EntryRequestSeatTypeInfo> seatTypeInfos = entryRequestFacilityMaster.getSeatTypeInfos();
                if (seatTypeInfos != null) {
                    OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.k);
                    for (EntryRequestSeatTypeInfo entryRequestSeatTypeInfo : seatTypeInfos) {
                        Long lValueOf2 = map.get(entryRequestSeatTypeInfo);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestSeatTypeInfoRealmProxy.mn(m, entryRequestSeatTypeInfo, map));
                        }
                        osList2.k(lValueOf2.longValue());
                    }
                }
                String caution = entryRequestFacilityMaster.getCaution();
                if (caution != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jCreateRow, caution, false);
                }
                String winningNote = entryRequestFacilityMaster.getWinningNote();
                if (winningNote != null) {
                    Table.nativeSetString(nativePtr, aVar.m, jCreateRow, winningNote, false);
                }
                String displayText1 = entryRequestFacilityMaster.getDisplayText1();
                if (displayText1 != null) {
                    Table.nativeSetString(nativePtr, aVar.n, jCreateRow, displayText1, false);
                }
                String displayText2 = entryRequestFacilityMaster.getDisplayText2();
                if (displayText2 != null) {
                    Table.nativeSetString(nativePtr, aVar.o, jCreateRow, displayText2, false);
                }
                String displayText3 = entryRequestFacilityMaster.getDisplayText3();
                if (displayText3 != null) {
                    Table.nativeSetString(nativePtr, aVar.p, jCreateRow, displayText3, false);
                }
                String displayText4 = entryRequestFacilityMaster.getDisplayText4();
                if (displayText4 != null) {
                    Table.nativeSetString(nativePtr, aVar.q, jCreateRow, displayText4, false);
                }
                String displayText5 = entryRequestFacilityMaster.getDisplayText5();
                if (displayText5 != null) {
                    Table.nativeSetString(nativePtr, aVar.r, jCreateRow, displayText5, false);
                }
                String showVenue = entryRequestFacilityMaster.getShowVenue();
                if (showVenue != null) {
                    Table.nativeSetString(nativePtr, aVar.s, jCreateRow, showVenue, false);
                }
                String tip = entryRequestFacilityMaster.getTip();
                if (tip != null) {
                    Table.nativeSetString(nativePtr, aVar.t, jCreateRow, tip, false);
                }
                Entertainment entertainment = entryRequestFacilityMaster.getEntertainment();
                if (entertainment != null) {
                    Long lValueOf3 = map.get(entertainment);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.An(m, entertainment, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.u, jCreateRow, lValueOf3.longValue(), false);
                }
                ServiceSpot entryRequestVenue = entryRequestFacilityMaster.getEntryRequestVenue();
                if (entryRequestVenue != null) {
                    Long lValueOf4 = map.get(entryRequestVenue);
                    if (lValueOf4 == null) {
                        lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy.tn(m, entryRequestVenue, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.v, jCreateRow, lValueOf4.longValue(), false);
                }
                Table.nativeSetLong(nativePtr, aVar.w, jCreateRow, entryRequestFacilityMaster.getWeight(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Ln(M m, EntryRequestFacilityMaster entryRequestFacilityMaster, Map<Z, Long> map) {
        long j;
        long j2;
        if ((entryRequestFacilityMaster instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestFacilityMaster)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestFacilityMaster;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EntryRequestFacilityMaster.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestFacilityMaster.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(entryRequestFacilityMaster, Long.valueOf(jCreateRow));
        Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, entryRequestFacilityMaster.getShowId(), false);
        String showName = entryRequestFacilityMaster.getShowName();
        if (showName != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, showName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String parkTypeValue = entryRequestFacilityMaster.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, parkTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.h);
        W<SeatImage> seatImages = entryRequestFacilityMaster.getSeatImages();
        if (seatImages == null || seatImages.size() != osList.Y()) {
            j = nativePtr;
            osList.K();
            if (seatImages != null) {
                for (SeatImage seatImage : seatImages) {
                    Long lValueOf = map.get(seatImage);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SeatImageRealmProxy.jn(m, seatImage, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = seatImages.size();
            int i = 0;
            while (i < size) {
                SeatImage seatImage2 = seatImages.get(i);
                Long lValueOf2 = map.get(seatImage2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SeatImageRealmProxy.jn(m, seatImage2, map));
                }
                osList.V(i, lValueOf2.longValue());
                i++;
                nativePtr = nativePtr;
            }
            j = nativePtr;
        }
        String description = entryRequestFacilityMaster.getDescription();
        if (description != null) {
            j2 = j;
            Table.nativeSetString(j2, aVar.i, jCreateRow, description, false);
        } else {
            j2 = j;
            Table.nativeSetNull(j2, aVar.i, jCreateRow, false);
        }
        String performanceTime = entryRequestFacilityMaster.getPerformanceTime();
        if (performanceTime != null) {
            Table.nativeSetString(j2, aVar.j, jCreateRow, performanceTime, false);
        } else {
            Table.nativeSetNull(j2, aVar.j, jCreateRow, false);
        }
        OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.k);
        W<EntryRequestSeatTypeInfo> seatTypeInfos = entryRequestFacilityMaster.getSeatTypeInfos();
        if (seatTypeInfos == null || seatTypeInfos.size() != osList2.Y()) {
            osList2.K();
            if (seatTypeInfos != null) {
                for (EntryRequestSeatTypeInfo entryRequestSeatTypeInfo : seatTypeInfos) {
                    Long lValueOf3 = map.get(entryRequestSeatTypeInfo);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestSeatTypeInfoRealmProxy.on(m, entryRequestSeatTypeInfo, map));
                    }
                    osList2.k(lValueOf3.longValue());
                }
            }
        } else {
            int size2 = seatTypeInfos.size();
            for (int i2 = 0; i2 < size2; i2++) {
                EntryRequestSeatTypeInfo entryRequestSeatTypeInfo2 = seatTypeInfos.get(i2);
                Long lValueOf4 = map.get(entryRequestSeatTypeInfo2);
                if (lValueOf4 == null) {
                    lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestSeatTypeInfoRealmProxy.on(m, entryRequestSeatTypeInfo2, map));
                }
                osList2.V(i2, lValueOf4.longValue());
            }
        }
        String caution = entryRequestFacilityMaster.getCaution();
        if (caution != null) {
            Table.nativeSetString(j2, aVar.l, jCreateRow, caution, false);
        } else {
            Table.nativeSetNull(j2, aVar.l, jCreateRow, false);
        }
        String winningNote = entryRequestFacilityMaster.getWinningNote();
        if (winningNote != null) {
            Table.nativeSetString(j2, aVar.m, jCreateRow, winningNote, false);
        } else {
            Table.nativeSetNull(j2, aVar.m, jCreateRow, false);
        }
        String displayText1 = entryRequestFacilityMaster.getDisplayText1();
        if (displayText1 != null) {
            Table.nativeSetString(j2, aVar.n, jCreateRow, displayText1, false);
        } else {
            Table.nativeSetNull(j2, aVar.n, jCreateRow, false);
        }
        String displayText2 = entryRequestFacilityMaster.getDisplayText2();
        if (displayText2 != null) {
            Table.nativeSetString(j2, aVar.o, jCreateRow, displayText2, false);
        } else {
            Table.nativeSetNull(j2, aVar.o, jCreateRow, false);
        }
        String displayText3 = entryRequestFacilityMaster.getDisplayText3();
        if (displayText3 != null) {
            Table.nativeSetString(j2, aVar.p, jCreateRow, displayText3, false);
        } else {
            Table.nativeSetNull(j2, aVar.p, jCreateRow, false);
        }
        String displayText4 = entryRequestFacilityMaster.getDisplayText4();
        if (displayText4 != null) {
            Table.nativeSetString(j2, aVar.q, jCreateRow, displayText4, false);
        } else {
            Table.nativeSetNull(j2, aVar.q, jCreateRow, false);
        }
        String displayText5 = entryRequestFacilityMaster.getDisplayText5();
        if (displayText5 != null) {
            Table.nativeSetString(j2, aVar.r, jCreateRow, displayText5, false);
        } else {
            Table.nativeSetNull(j2, aVar.r, jCreateRow, false);
        }
        String showVenue = entryRequestFacilityMaster.getShowVenue();
        if (showVenue != null) {
            Table.nativeSetString(j2, aVar.s, jCreateRow, showVenue, false);
        } else {
            Table.nativeSetNull(j2, aVar.s, jCreateRow, false);
        }
        String tip = entryRequestFacilityMaster.getTip();
        if (tip != null) {
            Table.nativeSetString(j2, aVar.t, jCreateRow, tip, false);
        } else {
            Table.nativeSetNull(j2, aVar.t, jCreateRow, false);
        }
        Entertainment entertainment = entryRequestFacilityMaster.getEntertainment();
        if (entertainment != null) {
            Long lValueOf5 = map.get(entertainment);
            if (lValueOf5 == null) {
                lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.Cn(m, entertainment, map));
            }
            Table.nativeSetLink(j2, aVar.u, jCreateRow, lValueOf5.longValue(), false);
        } else {
            Table.nativeNullifyLink(j2, aVar.u, jCreateRow);
        }
        ServiceSpot entryRequestVenue = entryRequestFacilityMaster.getEntryRequestVenue();
        if (entryRequestVenue != null) {
            Long lValueOf6 = map.get(entryRequestVenue);
            if (lValueOf6 == null) {
                lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy.vn(m, entryRequestVenue, map));
            }
            Table.nativeSetLink(j2, aVar.v, jCreateRow, lValueOf6.longValue(), false);
        } else {
            Table.nativeNullifyLink(j2, aVar.v, jCreateRow);
        }
        Table.nativeSetLong(j2, aVar.w, jCreateRow, entryRequestFacilityMaster.getWeight(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [io.realm.O1, io.realm.Z, java.lang.Object, jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [io.realm.O1] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r25v0, types: [java.util.Map, java.util.Map<io.realm.Z, java.lang.Long>] */
    public static void Mn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        long j;
        ?? r14;
        long j2;
        Table table;
        long j3;
        long j4;
        long j9;
        ?? r13;
        Table tableN1 = m.n1(EntryRequestFacilityMaster.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestFacilityMaster.class);
        while (it.hasNext()) {
            ?? r15 = (EntryRequestFacilityMaster) it.next();
            if (!map.containsKey(r15)) {
                if ((r15 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(r15)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) r15;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(r15, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(r15, Long.valueOf(jCreateRow));
                Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, r15.getShowId(), false);
                String showName = r15.getShowName();
                if (showName != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, showName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String parkTypeValue = r15.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, parkTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.h);
                W<SeatImage> seatImages = r15.getSeatImages();
                if (seatImages == null || seatImages.size() != osList.Y()) {
                    j = nativePtr;
                    r14 = r15;
                    osList.K();
                    if (seatImages != null) {
                        for (SeatImage seatImage : seatImages) {
                            Long lValueOf = (Long) map.get(seatImage);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SeatImageRealmProxy.jn(m, seatImage, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = seatImages.size();
                    int i = 0;
                    while (i < size) {
                        SeatImage seatImage2 = seatImages.get(i);
                        Long lValueOf2 = (Long) map.get(seatImage2);
                        if (lValueOf2 == null) {
                            r13 = r15;
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SeatImageRealmProxy.jn(m, seatImage2, map));
                        } else {
                            r13 = r15;
                        }
                        osList.V(i, lValueOf2.longValue());
                        i++;
                        r13 = r13;
                        nativePtr = nativePtr;
                    }
                    r13 = r15;
                    j = nativePtr;
                    r14 = r13;
                }
                String description = r14.getDescription();
                if (description != null) {
                    j2 = j;
                    Table.nativeSetString(j2, aVar.i, jCreateRow, description, false);
                } else {
                    j2 = j;
                    Table.nativeSetNull(j2, aVar.i, jCreateRow, false);
                }
                String performanceTime = r14.getPerformanceTime();
                if (performanceTime != null) {
                    Table.nativeSetString(j2, aVar.j, jCreateRow, performanceTime, false);
                } else {
                    Table.nativeSetNull(j2, aVar.j, jCreateRow, false);
                }
                OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.k);
                W<EntryRequestSeatTypeInfo> seatTypeInfos = r14.getSeatTypeInfos();
                if (seatTypeInfos == null || seatTypeInfos.size() != osList2.Y()) {
                    table = tableN1;
                    j3 = j2;
                    j4 = jCreateRow;
                    osList2.K();
                    if (seatTypeInfos != null) {
                        for (EntryRequestSeatTypeInfo entryRequestSeatTypeInfo : seatTypeInfos) {
                            Long lValueOf3 = (Long) map.get(entryRequestSeatTypeInfo);
                            if (lValueOf3 == null) {
                                lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestSeatTypeInfoRealmProxy.on(m, entryRequestSeatTypeInfo, map));
                            }
                            osList2.k(lValueOf3.longValue());
                        }
                    }
                } else {
                    int size2 = seatTypeInfos.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        EntryRequestSeatTypeInfo entryRequestSeatTypeInfo2 = seatTypeInfos.get(i2);
                        Long lValueOf4 = (Long) map.get(entryRequestSeatTypeInfo2);
                        if (lValueOf4 == null) {
                            lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestSeatTypeInfoRealmProxy.on(m, entryRequestSeatTypeInfo2, map));
                        }
                        osList2.V(i2, lValueOf4.longValue());
                        i2++;
                        seatTypeInfos = seatTypeInfos;
                        tableN1 = tableN1;
                        j2 = j2;
                        jCreateRow = jCreateRow;
                    }
                    table = tableN1;
                    j3 = j2;
                    j4 = jCreateRow;
                }
                String caution = r14.getCaution();
                if (caution != null) {
                    nativePtr = j3;
                    j9 = j4;
                    Table.nativeSetString(nativePtr, aVar.l, j9, caution, false);
                } else {
                    nativePtr = j3;
                    j9 = j4;
                    Table.nativeSetNull(nativePtr, aVar.l, j9, false);
                }
                String winningNote = r14.getWinningNote();
                if (winningNote != null) {
                    Table.nativeSetString(nativePtr, aVar.m, j9, winningNote, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.m, j9, false);
                }
                String displayText1 = r14.getDisplayText1();
                if (displayText1 != null) {
                    Table.nativeSetString(nativePtr, aVar.n, j9, displayText1, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.n, j9, false);
                }
                String displayText2 = r14.getDisplayText2();
                if (displayText2 != null) {
                    Table.nativeSetString(nativePtr, aVar.o, j9, displayText2, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.o, j9, false);
                }
                String displayText3 = r14.getDisplayText3();
                if (displayText3 != null) {
                    Table.nativeSetString(nativePtr, aVar.p, j9, displayText3, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.p, j9, false);
                }
                String displayText4 = r14.getDisplayText4();
                if (displayText4 != null) {
                    Table.nativeSetString(nativePtr, aVar.q, j9, displayText4, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.q, j9, false);
                }
                String displayText5 = r14.getDisplayText5();
                if (displayText5 != null) {
                    Table.nativeSetString(nativePtr, aVar.r, j9, displayText5, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.r, j9, false);
                }
                String showVenue = r14.getShowVenue();
                if (showVenue != null) {
                    Table.nativeSetString(nativePtr, aVar.s, j9, showVenue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.s, j9, false);
                }
                String tip = r14.getTip();
                if (tip != null) {
                    Table.nativeSetString(nativePtr, aVar.t, j9, tip, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.t, j9, false);
                }
                Entertainment entertainment = r14.getEntertainment();
                if (entertainment != null) {
                    Long lValueOf5 = (Long) map.get(entertainment);
                    if (lValueOf5 == null) {
                        lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.Cn(m, entertainment, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.u, j9, lValueOf5.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.u, j9);
                }
                ServiceSpot entryRequestVenue = r14.getEntryRequestVenue();
                if (entryRequestVenue != null) {
                    Long lValueOf6 = (Long) map.get(entryRequestVenue);
                    if (lValueOf6 == null) {
                        lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy.vn(m, entryRequestVenue, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.v, j9, lValueOf6.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.v, j9);
                }
                Table.nativeSetLong(nativePtr, aVar.w, j9, r14.getWeight(), false);
                tableN1 = table;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityMasterRealmProxy Nn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(EntryRequestFacilityMaster.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityMasterRealmProxy jp_tokyodisneyresort_portalapp_domain_data_entryrequestfacilitymasterrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityMasterRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_entryrequestfacilitymasterrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster, io.realm.O1
    /* JADX INFO: renamed from: C4 */
    public W<EntryRequestSeatTypeInfo> getSeatTypeInfos() {
        this.u.e().i();
        W<EntryRequestSeatTypeInfo> w = this.w;
        if (w != null) {
            return w;
        }
        W<EntryRequestSeatTypeInfo> w2 = new W<>(EntryRequestSeatTypeInfo.class, this.u.f().G(this.t.k), this.u.e());
        this.w = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster, io.realm.O1
    public void C5(String str) {
        if (!this.u.g()) {
            this.u.e().i();
            if (str == null) {
                this.u.f().n(this.t.m);
                return;
            } else {
                this.u.f().a(this.t.m, str);
                return;
            }
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (str == null) {
                qVarF.b().N(this.t.m, qVarF.T(), true);
            } else {
                qVarF.b().O(this.t.m, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster, io.realm.O1
    /* JADX INFO: renamed from: F5 */
    public W<SeatImage> getSeatImages() {
        this.u.e().i();
        W<SeatImage> w = this.v;
        if (w != null) {
            return w;
        }
        W<SeatImage> w2 = new W<>(SeatImage.class, this.u.f().G(this.t.h), this.u.e());
        this.v = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster, io.realm.O1
    public void G(String str) {
        if (!this.u.g()) {
            this.u.e().i();
            if (str == null) {
                this.u.f().n(this.t.l);
                return;
            } else {
                this.u.f().a(this.t.l, str);
                return;
            }
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (str == null) {
                qVarF.b().N(this.t.l, qVarF.T(), true);
            } else {
                qVarF.b().O(this.t.l, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster, io.realm.O1
    public void G6(W<EntryRequestSeatTypeInfo> w) {
        int i = 0;
        if (this.u.g()) {
            if (!this.u.c() || this.u.d().contains("seatTypeInfos")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.u.e();
                W<EntryRequestSeatTypeInfo> w2 = new W<>();
                for (EntryRequestSeatTypeInfo entryRequestSeatTypeInfo : w) {
                    if (entryRequestSeatTypeInfo == null || AbstractC1490c0.Wm(entryRequestSeatTypeInfo)) {
                        w2.add(entryRequestSeatTypeInfo);
                    } else {
                        w2.add((EntryRequestSeatTypeInfo) m.Z0(entryRequestSeatTypeInfo, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.u.e().i();
        OsList osListG = this.u.f().G(this.t.k);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (EntryRequestSeatTypeInfo) w.get(i);
                this.u.b(z);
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
            Z z2 = (EntryRequestSeatTypeInfo) w.get(i);
            this.u.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster, io.realm.O1
    public void I5(String str) {
        if (!this.u.g()) {
            this.u.e().i();
            if (str == null) {
                this.u.f().n(this.t.r);
                return;
            } else {
                this.u.f().a(this.t.r, str);
                return;
            }
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (str == null) {
                qVarF.b().N(this.t.r, qVarF.T(), true);
            } else {
                qVarF.b().O(this.t.r, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster, io.realm.O1
    /* JADX INFO: renamed from: J */
    public String getCaution() {
        this.u.e().i();
        return this.u.f().O(this.t.l);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.u != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.t = (a) dVar.c();
        J<EntryRequestFacilityMaster> j = new J<>(this);
        this.u = j;
        j.m(dVar.e());
        this.u.n(dVar.f());
        this.u.j(dVar.b());
        this.u.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster, io.realm.O1
    public void M3(String str) {
        if (!this.u.g()) {
            this.u.e().i();
            if (str == null) {
                this.u.f().n(this.t.i);
                return;
            } else {
                this.u.f().a(this.t.i, str);
                return;
            }
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (str == null) {
                qVarF.b().N(this.t.i, qVarF.T(), true);
            } else {
                qVarF.b().O(this.t.i, qVarF.T(), str, true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster, io.realm.O1
    public void M6(ServiceSpot serviceSpot) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.u.e();
        if (!this.u.g()) {
            this.u.e().i();
            if (serviceSpot == 0) {
                this.u.f().J(this.t.v);
                return;
            } else {
                this.u.b(serviceSpot);
                this.u.f().i(this.t.v, ((io.realm.internal.o) serviceSpot).wd().f().T());
                return;
            }
        }
        if (this.u.c()) {
            if (this.u.d().contains("entryRequestVenue")) {
                abstractC1490c0 = serviceSpot;
                return;
            }
            if (serviceSpot != 0) {
                boolean zWm = AbstractC1490c0.Wm(serviceSpot);
                abstractC1490c0 = serviceSpot;
                if (!zWm) {
                    abstractC1490c0 = (ServiceSpot) m.b1(serviceSpot, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.u.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.t.v);
            } else {
                this.u.b(abstractC1490c0);
                qVarF.b().L(this.t.v, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster, io.realm.O1
    /* JADX INFO: renamed from: Q4 */
    public String getDisplayText5() {
        this.u.e().i();
        return this.u.f().O(this.t.r);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster, io.realm.O1
    public void Q5(String str) {
        if (!this.u.g()) {
            this.u.e().i();
            if (str == null) {
                this.u.f().n(this.t.p);
                return;
            } else {
                this.u.f().a(this.t.p, str);
                return;
            }
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (str == null) {
                qVarF.b().N(this.t.p, qVarF.T(), true);
            } else {
                qVarF.b().O(this.t.p, qVarF.T(), str, true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster, io.realm.O1
    public void W2(Entertainment entertainment) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.u.e();
        if (!this.u.g()) {
            this.u.e().i();
            if (entertainment == 0) {
                this.u.f().J(this.t.u);
                return;
            } else {
                this.u.b(entertainment);
                this.u.f().i(this.t.u, ((io.realm.internal.o) entertainment).wd().f().T());
                return;
            }
        }
        if (this.u.c()) {
            if (this.u.d().contains("entertainment")) {
                abstractC1490c0 = entertainment;
                return;
            }
            if (entertainment != 0) {
                boolean zWm = AbstractC1490c0.Wm(entertainment);
                abstractC1490c0 = entertainment;
                if (!zWm) {
                    abstractC1490c0 = (Entertainment) m.b1(entertainment, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.u.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.t.u);
            } else {
                this.u.b(abstractC1490c0);
                qVarF.b().L(this.t.u, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster, io.realm.O1
    /* JADX INFO: renamed from: W3 */
    public String getDescription() {
        this.u.e().i();
        return this.u.f().O(this.t.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster, io.realm.O1
    public void Y3(long j) {
        if (!this.u.g()) {
            this.u.e().i();
            this.u.f().j(this.t.e, j);
        } else if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            qVarF.b().M(this.t.e, qVarF.T(), j, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster, io.realm.O1
    /* JADX INFO: renamed from: Y4 */
    public String getDisplayText4() {
        this.u.e().i();
        return this.u.f().O(this.t.q);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster, io.realm.O1
    public void b6(String str) {
        if (!this.u.g()) {
            this.u.e().i();
            if (str == null) {
                this.u.f().n(this.t.q);
                return;
            } else {
                this.u.f().a(this.t.q, str);
                return;
            }
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (str == null) {
                qVarF.b().N(this.t.q, qVarF.T(), true);
            } else {
                qVarF.b().O(this.t.q, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster, io.realm.O1
    public void c5(W<SeatImage> w) {
        int i = 0;
        if (this.u.g()) {
            if (!this.u.c() || this.u.d().contains("seatImages")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.u.e();
                W<SeatImage> w2 = new W<>();
                for (SeatImage seatImage : w) {
                    if (seatImage == null || AbstractC1490c0.Wm(seatImage)) {
                        w2.add(seatImage);
                    } else {
                        w2.add((SeatImage) m.Z0(seatImage, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.u.e().i();
        OsList osListG = this.u.f().G(this.t.h);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (SeatImage) w.get(i);
                this.u.b(z);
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
            Z z2 = (SeatImage) w.get(i);
            this.u.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster, io.realm.O1
    /* JADX INFO: renamed from: d6 */
    public ServiceSpot getEntryRequestVenue() {
        this.u.e().i();
        if (this.u.f().N(this.t.v)) {
            return null;
        }
        return (ServiceSpot) this.u.e().Q(ServiceSpot.class, this.u.f().q(this.t.v), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster, io.realm.O1
    /* JADX INFO: renamed from: e */
    public long getWeight() {
        this.u.e().i();
        return this.u.f().E(this.t.w);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster, io.realm.O1
    public void h(long j) {
        if (!this.u.g()) {
            this.u.e().i();
            this.u.f().j(this.t.w, j);
        } else if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            qVarF.b().M(this.t.w, qVarF.T(), j, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster, io.realm.O1
    public void h6(String str) {
        if (!this.u.g()) {
            this.u.e().i();
            if (str == null) {
                this.u.f().n(this.t.s);
                return;
            } else {
                this.u.f().a(this.t.s, str);
                return;
            }
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (str == null) {
                qVarF.b().N(this.t.s, qVarF.T(), true);
            } else {
                qVarF.b().O(this.t.s, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster, io.realm.O1
    public void i3(String str) {
        if (!this.u.g()) {
            this.u.e().i();
            if (str == null) {
                this.u.f().n(this.t.f);
                return;
            } else {
                this.u.f().a(this.t.f, str);
                return;
            }
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (str == null) {
                qVarF.b().N(this.t.f, qVarF.T(), true);
            } else {
                qVarF.b().O(this.t.f, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster, io.realm.O1
    /* JADX INFO: renamed from: i4 */
    public String getTip() {
        this.u.e().i();
        return this.u.f().O(this.t.t);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster, io.realm.O1
    /* JADX INFO: renamed from: j4 */
    public String getDisplayText1() {
        this.u.e().i();
        return this.u.f().O(this.t.n);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster, io.realm.O1
    /* JADX INFO: renamed from: k */
    public String getParkTypeValue() {
        this.u.e().i();
        return this.u.f().O(this.t.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster, io.realm.O1
    public void l(String str) {
        if (!this.u.g()) {
            this.u.e().i();
            if (str == null) {
                this.u.f().n(this.t.g);
                return;
            } else {
                this.u.f().a(this.t.g, str);
                return;
            }
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (str == null) {
                qVarF.b().N(this.t.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.t.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster, io.realm.O1
    /* JADX INFO: renamed from: l6 */
    public String getWinningNote() {
        this.u.e().i();
        return this.u.f().O(this.t.m);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster, io.realm.O1
    /* JADX INFO: renamed from: n3 */
    public long getShowId() {
        this.u.e().i();
        return this.u.f().E(this.t.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster, io.realm.O1
    public void p5(String str) {
        if (!this.u.g()) {
            this.u.e().i();
            if (str == null) {
                this.u.f().n(this.t.j);
                return;
            } else {
                this.u.f().a(this.t.j, str);
                return;
            }
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (str == null) {
                qVarF.b().N(this.t.j, qVarF.T(), true);
            } else {
                qVarF.b().O(this.t.j, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster, io.realm.O1
    /* JADX INFO: renamed from: q2 */
    public Entertainment getEntertainment() {
        this.u.e().i();
        if (this.u.f().N(this.t.u)) {
            return null;
        }
        return (Entertainment) this.u.e().Q(Entertainment.class, this.u.f().q(this.t.u), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster, io.realm.O1
    public void q6(String str) {
        if (!this.u.g()) {
            this.u.e().i();
            if (str == null) {
                this.u.f().n(this.t.n);
                return;
            } else {
                this.u.f().a(this.t.n, str);
                return;
            }
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (str == null) {
                qVarF.b().N(this.t.n, qVarF.T(), true);
            } else {
                qVarF.b().O(this.t.n, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster, io.realm.O1
    /* JADX INFO: renamed from: r4 */
    public String getDisplayText3() {
        this.u.e().i();
        return this.u.f().O(this.t.p);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster, io.realm.O1
    public void r6(String str) {
        if (!this.u.g()) {
            this.u.e().i();
            if (str == null) {
                this.u.f().n(this.t.t);
                return;
            } else {
                this.u.f().a(this.t.t, str);
                return;
            }
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (str == null) {
                qVarF.b().N(this.t.t, qVarF.T(), true);
            } else {
                qVarF.b().O(this.t.t, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster, io.realm.O1
    /* JADX INFO: renamed from: s6 */
    public String getShowVenue() {
        this.u.e().i();
        return this.u.f().O(this.t.s);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster, io.realm.O1
    /* JADX INFO: renamed from: t3 */
    public String getShowName() {
        this.u.e().i();
        return this.u.f().O(this.t.f);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.u;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster, io.realm.O1
    public void x6(String str) {
        if (!this.u.g()) {
            this.u.e().i();
            if (str == null) {
                this.u.f().n(this.t.o);
                return;
            } else {
                this.u.f().a(this.t.o, str);
                return;
            }
        }
        if (this.u.c()) {
            io.realm.internal.q qVarF = this.u.f();
            if (str == null) {
                qVarF.b().N(this.t.o, qVarF.T(), true);
            } else {
                qVarF.b().O(this.t.o, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster, io.realm.O1
    /* JADX INFO: renamed from: y5 */
    public String getPerformanceTime() {
        this.u.e().i();
        return this.u.f().O(this.t.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster, io.realm.O1
    /* JADX INFO: renamed from: z4 */
    public String getDisplayText2() {
        this.u.e().i();
        return this.u.f().O(this.t.o);
    }
}
