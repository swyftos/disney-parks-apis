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
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestSeatTypeInfo;
import jp.tokyodisneyresort.portalapp.domain.data.SeatImage;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityV2RealmProxy extends EntryRequestFacilityV2 implements io.realm.internal.o, Q1 {
    private static final OsObjectSchemaInfo A = wn();
    private a v;
    private J<EntryRequestFacilityV2> w;
    private W<SeatImage> x;
    private W<EntryRequestSeatTypeInfo> y;
    private W<EntryRequestFacilityStage> z;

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
        long x;
        long y;

        a(OsSchemaInfo osSchemaInfo) {
            super(21);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("EntryRequestFacilityV2");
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
            this.x = a("stages", "stages", osObjectSchemaInfoB);
            this.y = a("hasEntryRequested", "hasEntryRequested", osObjectSchemaInfoB);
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
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityV2RealmProxy() {
        this.w.k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long An(M m, EntryRequestFacilityV2 entryRequestFacilityV2, Map<Z, Long> map) {
        long j;
        long j2;
        long j3;
        long j4;
        long j9;
        if ((entryRequestFacilityV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestFacilityV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestFacilityV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EntryRequestFacilityV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestFacilityV2.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(entryRequestFacilityV2, Long.valueOf(jCreateRow));
        Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, entryRequestFacilityV2.getShowId(), false);
        String showName = entryRequestFacilityV2.getShowName();
        if (showName != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, showName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String parkTypeValue = entryRequestFacilityV2.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, parkTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.h);
        W<SeatImage> seatImages = entryRequestFacilityV2.getSeatImages();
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
        String description = entryRequestFacilityV2.getDescription();
        if (description != null) {
            j2 = j;
            Table.nativeSetString(j2, aVar.i, jCreateRow, description, false);
        } else {
            j2 = j;
            Table.nativeSetNull(j2, aVar.i, jCreateRow, false);
        }
        String performanceTime = entryRequestFacilityV2.getPerformanceTime();
        if (performanceTime != null) {
            Table.nativeSetString(j2, aVar.j, jCreateRow, performanceTime, false);
        } else {
            Table.nativeSetNull(j2, aVar.j, jCreateRow, false);
        }
        OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.k);
        W<EntryRequestSeatTypeInfo> seatTypeInfos = entryRequestFacilityV2.getSeatTypeInfos();
        if (seatTypeInfos == null || seatTypeInfos.size() != osList2.Y()) {
            j3 = j2;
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
            int i2 = 0;
            while (i2 < size2) {
                EntryRequestSeatTypeInfo entryRequestSeatTypeInfo2 = seatTypeInfos.get(i2);
                Long lValueOf4 = map.get(entryRequestSeatTypeInfo2);
                if (lValueOf4 == null) {
                    lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestSeatTypeInfoRealmProxy.on(m, entryRequestSeatTypeInfo2, map));
                }
                osList2.V(i2, lValueOf4.longValue());
                i2++;
                j2 = j2;
            }
            j3 = j2;
        }
        String caution = entryRequestFacilityV2.getCaution();
        if (caution != null) {
            j4 = j3;
            Table.nativeSetString(j4, aVar.l, jCreateRow, caution, false);
        } else {
            j4 = j3;
            Table.nativeSetNull(j4, aVar.l, jCreateRow, false);
        }
        String winningNote = entryRequestFacilityV2.getWinningNote();
        if (winningNote != null) {
            Table.nativeSetString(j4, aVar.m, jCreateRow, winningNote, false);
        } else {
            Table.nativeSetNull(j4, aVar.m, jCreateRow, false);
        }
        String displayText1 = entryRequestFacilityV2.getDisplayText1();
        if (displayText1 != null) {
            Table.nativeSetString(j4, aVar.n, jCreateRow, displayText1, false);
        } else {
            Table.nativeSetNull(j4, aVar.n, jCreateRow, false);
        }
        String displayText2 = entryRequestFacilityV2.getDisplayText2();
        if (displayText2 != null) {
            Table.nativeSetString(j4, aVar.o, jCreateRow, displayText2, false);
        } else {
            Table.nativeSetNull(j4, aVar.o, jCreateRow, false);
        }
        String displayText3 = entryRequestFacilityV2.getDisplayText3();
        if (displayText3 != null) {
            Table.nativeSetString(j4, aVar.p, jCreateRow, displayText3, false);
        } else {
            Table.nativeSetNull(j4, aVar.p, jCreateRow, false);
        }
        String displayText4 = entryRequestFacilityV2.getDisplayText4();
        if (displayText4 != null) {
            Table.nativeSetString(j4, aVar.q, jCreateRow, displayText4, false);
        } else {
            Table.nativeSetNull(j4, aVar.q, jCreateRow, false);
        }
        String displayText5 = entryRequestFacilityV2.getDisplayText5();
        if (displayText5 != null) {
            Table.nativeSetString(j4, aVar.r, jCreateRow, displayText5, false);
        } else {
            Table.nativeSetNull(j4, aVar.r, jCreateRow, false);
        }
        String showVenue = entryRequestFacilityV2.getShowVenue();
        if (showVenue != null) {
            Table.nativeSetString(j4, aVar.s, jCreateRow, showVenue, false);
        } else {
            Table.nativeSetNull(j4, aVar.s, jCreateRow, false);
        }
        String tip = entryRequestFacilityV2.getTip();
        if (tip != null) {
            Table.nativeSetString(j4, aVar.t, jCreateRow, tip, false);
        } else {
            Table.nativeSetNull(j4, aVar.t, jCreateRow, false);
        }
        Entertainment entertainment = entryRequestFacilityV2.getEntertainment();
        if (entertainment != null) {
            Long lValueOf5 = map.get(entertainment);
            if (lValueOf5 == null) {
                lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.Cn(m, entertainment, map));
            }
            Table.nativeSetLink(j4, aVar.u, jCreateRow, lValueOf5.longValue(), false);
        } else {
            Table.nativeNullifyLink(j4, aVar.u, jCreateRow);
        }
        ServiceSpot entryRequestVenue = entryRequestFacilityV2.getEntryRequestVenue();
        if (entryRequestVenue != null) {
            Long lValueOf6 = map.get(entryRequestVenue);
            if (lValueOf6 == null) {
                lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy.vn(m, entryRequestVenue, map));
            }
            Table.nativeSetLink(j4, aVar.v, jCreateRow, lValueOf6.longValue(), false);
        } else {
            Table.nativeNullifyLink(j4, aVar.v, jCreateRow);
        }
        Table.nativeSetLong(j4, aVar.w, jCreateRow, entryRequestFacilityV2.getWeight(), false);
        OsList osList3 = new OsList(tableN1.v(jCreateRow), aVar.x);
        W<EntryRequestFacilityStage> stages = entryRequestFacilityV2.getStages();
        if (stages == null || stages.size() != osList3.Y()) {
            j9 = j4;
            osList3.K();
            if (stages != null) {
                for (EntryRequestFacilityStage entryRequestFacilityStage : stages) {
                    Long lValueOf7 = map.get(entryRequestFacilityStage);
                    if (lValueOf7 == null) {
                        lValueOf7 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityStageRealmProxy.sn(m, entryRequestFacilityStage, map));
                    }
                    osList3.k(lValueOf7.longValue());
                }
            }
        } else {
            int size3 = stages.size();
            int i3 = 0;
            while (i3 < size3) {
                EntryRequestFacilityStage entryRequestFacilityStage2 = stages.get(i3);
                Long lValueOf8 = map.get(entryRequestFacilityStage2);
                if (lValueOf8 == null) {
                    lValueOf8 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityStageRealmProxy.sn(m, entryRequestFacilityStage2, map));
                }
                osList3.V(i3, lValueOf8.longValue());
                i3++;
                stages = stages;
                j4 = j4;
            }
            j9 = j4;
        }
        Table.nativeSetBoolean(j9, aVar.y, jCreateRow, entryRequestFacilityV2.getHasEntryRequested(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Bn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        long j;
        long j2;
        long j3;
        long j4;
        Table table;
        long j9;
        Table tableN1 = m.n1(EntryRequestFacilityV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestFacilityV2.class);
        while (it.hasNext()) {
            EntryRequestFacilityV2 entryRequestFacilityV2 = (EntryRequestFacilityV2) it.next();
            if (!map.containsKey(entryRequestFacilityV2)) {
                if ((entryRequestFacilityV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestFacilityV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entryRequestFacilityV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(entryRequestFacilityV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(entryRequestFacilityV2, Long.valueOf(jCreateRow));
                Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, entryRequestFacilityV2.getShowId(), false);
                String showName = entryRequestFacilityV2.getShowName();
                if (showName != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, showName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String parkTypeValue = entryRequestFacilityV2.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, parkTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.h);
                W<SeatImage> seatImages = entryRequestFacilityV2.getSeatImages();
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
                String description = entryRequestFacilityV2.getDescription();
                if (description != null) {
                    j2 = j;
                    Table.nativeSetString(j2, aVar.i, jCreateRow, description, false);
                } else {
                    j2 = j;
                    Table.nativeSetNull(j2, aVar.i, jCreateRow, false);
                }
                String performanceTime = entryRequestFacilityV2.getPerformanceTime();
                if (performanceTime != null) {
                    Table.nativeSetString(j2, aVar.j, jCreateRow, performanceTime, false);
                } else {
                    Table.nativeSetNull(j2, aVar.j, jCreateRow, false);
                }
                OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.k);
                W<EntryRequestSeatTypeInfo> seatTypeInfos = entryRequestFacilityV2.getSeatTypeInfos();
                if (seatTypeInfos == null || seatTypeInfos.size() != osList2.Y()) {
                    j3 = j2;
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
                    int i2 = 0;
                    while (i2 < size2) {
                        EntryRequestSeatTypeInfo entryRequestSeatTypeInfo2 = seatTypeInfos.get(i2);
                        Long lValueOf4 = map.get(entryRequestSeatTypeInfo2);
                        if (lValueOf4 == null) {
                            lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestSeatTypeInfoRealmProxy.on(m, entryRequestSeatTypeInfo2, map));
                        }
                        osList2.V(i2, lValueOf4.longValue());
                        i2++;
                        j2 = j2;
                    }
                    j3 = j2;
                }
                String caution = entryRequestFacilityV2.getCaution();
                if (caution != null) {
                    j4 = j3;
                    Table.nativeSetString(j4, aVar.l, jCreateRow, caution, false);
                } else {
                    j4 = j3;
                    Table.nativeSetNull(j4, aVar.l, jCreateRow, false);
                }
                String winningNote = entryRequestFacilityV2.getWinningNote();
                if (winningNote != null) {
                    Table.nativeSetString(j4, aVar.m, jCreateRow, winningNote, false);
                } else {
                    Table.nativeSetNull(j4, aVar.m, jCreateRow, false);
                }
                String displayText1 = entryRequestFacilityV2.getDisplayText1();
                if (displayText1 != null) {
                    Table.nativeSetString(j4, aVar.n, jCreateRow, displayText1, false);
                } else {
                    Table.nativeSetNull(j4, aVar.n, jCreateRow, false);
                }
                String displayText2 = entryRequestFacilityV2.getDisplayText2();
                if (displayText2 != null) {
                    Table.nativeSetString(j4, aVar.o, jCreateRow, displayText2, false);
                } else {
                    Table.nativeSetNull(j4, aVar.o, jCreateRow, false);
                }
                String displayText3 = entryRequestFacilityV2.getDisplayText3();
                if (displayText3 != null) {
                    Table.nativeSetString(j4, aVar.p, jCreateRow, displayText3, false);
                } else {
                    Table.nativeSetNull(j4, aVar.p, jCreateRow, false);
                }
                String displayText4 = entryRequestFacilityV2.getDisplayText4();
                if (displayText4 != null) {
                    Table.nativeSetString(j4, aVar.q, jCreateRow, displayText4, false);
                } else {
                    Table.nativeSetNull(j4, aVar.q, jCreateRow, false);
                }
                String displayText5 = entryRequestFacilityV2.getDisplayText5();
                if (displayText5 != null) {
                    Table.nativeSetString(j4, aVar.r, jCreateRow, displayText5, false);
                } else {
                    Table.nativeSetNull(j4, aVar.r, jCreateRow, false);
                }
                String showVenue = entryRequestFacilityV2.getShowVenue();
                if (showVenue != null) {
                    Table.nativeSetString(j4, aVar.s, jCreateRow, showVenue, false);
                } else {
                    Table.nativeSetNull(j4, aVar.s, jCreateRow, false);
                }
                String tip = entryRequestFacilityV2.getTip();
                if (tip != null) {
                    Table.nativeSetString(j4, aVar.t, jCreateRow, tip, false);
                } else {
                    Table.nativeSetNull(j4, aVar.t, jCreateRow, false);
                }
                Entertainment entertainment = entryRequestFacilityV2.getEntertainment();
                if (entertainment != null) {
                    Long lValueOf5 = map.get(entertainment);
                    if (lValueOf5 == null) {
                        lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.Cn(m, entertainment, map));
                    }
                    Table.nativeSetLink(j4, aVar.u, jCreateRow, lValueOf5.longValue(), false);
                } else {
                    Table.nativeNullifyLink(j4, aVar.u, jCreateRow);
                }
                ServiceSpot entryRequestVenue = entryRequestFacilityV2.getEntryRequestVenue();
                if (entryRequestVenue != null) {
                    Long lValueOf6 = map.get(entryRequestVenue);
                    if (lValueOf6 == null) {
                        lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy.vn(m, entryRequestVenue, map));
                    }
                    Table.nativeSetLink(j4, aVar.v, jCreateRow, lValueOf6.longValue(), false);
                } else {
                    Table.nativeNullifyLink(j4, aVar.v, jCreateRow);
                }
                Table.nativeSetLong(j4, aVar.w, jCreateRow, entryRequestFacilityV2.getWeight(), false);
                OsList osList3 = new OsList(tableN1.v(jCreateRow), aVar.x);
                W<EntryRequestFacilityStage> stages = entryRequestFacilityV2.getStages();
                if (stages == null || stages.size() != osList3.Y()) {
                    table = tableN1;
                    j9 = j4;
                    osList3.K();
                    if (stages != null) {
                        for (EntryRequestFacilityStage entryRequestFacilityStage : stages) {
                            Long lValueOf7 = map.get(entryRequestFacilityStage);
                            if (lValueOf7 == null) {
                                lValueOf7 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityStageRealmProxy.sn(m, entryRequestFacilityStage, map));
                            }
                            osList3.k(lValueOf7.longValue());
                        }
                    }
                } else {
                    int size3 = stages.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        EntryRequestFacilityStage entryRequestFacilityStage2 = stages.get(i3);
                        Long lValueOf8 = map.get(entryRequestFacilityStage2);
                        if (lValueOf8 == null) {
                            lValueOf8 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityStageRealmProxy.sn(m, entryRequestFacilityStage2, map));
                        }
                        osList3.V(i3, lValueOf8.longValue());
                        i3++;
                        tableN1 = tableN1;
                        j4 = j4;
                    }
                    table = tableN1;
                    j9 = j4;
                }
                nativePtr = j9;
                Table.nativeSetBoolean(nativePtr, aVar.y, jCreateRow, entryRequestFacilityV2.getHasEntryRequested(), false);
                tableN1 = table;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityV2RealmProxy Cn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(EntryRequestFacilityV2.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_entryrequestfacilityv2realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityV2RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_entryrequestfacilityv2realmproxy;
    }

    public static EntryRequestFacilityV2 sn(M m, a aVar, EntryRequestFacilityV2 entryRequestFacilityV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(entryRequestFacilityV2);
        if (oVar != null) {
            return (EntryRequestFacilityV2) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(EntryRequestFacilityV2.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(entryRequestFacilityV2.getShowId()));
        osObjectBuilder.n1(aVar.f, entryRequestFacilityV2.getShowName());
        osObjectBuilder.n1(aVar.g, entryRequestFacilityV2.getParkTypeValue());
        osObjectBuilder.n1(aVar.i, entryRequestFacilityV2.getDescription());
        osObjectBuilder.n1(aVar.j, entryRequestFacilityV2.getPerformanceTime());
        osObjectBuilder.n1(aVar.l, entryRequestFacilityV2.getCaution());
        osObjectBuilder.n1(aVar.m, entryRequestFacilityV2.getWinningNote());
        osObjectBuilder.n1(aVar.n, entryRequestFacilityV2.getDisplayText1());
        osObjectBuilder.n1(aVar.o, entryRequestFacilityV2.getDisplayText2());
        osObjectBuilder.n1(aVar.p, entryRequestFacilityV2.getDisplayText3());
        osObjectBuilder.n1(aVar.q, entryRequestFacilityV2.getDisplayText4());
        osObjectBuilder.n1(aVar.r, entryRequestFacilityV2.getDisplayText5());
        osObjectBuilder.n1(aVar.s, entryRequestFacilityV2.getShowVenue());
        osObjectBuilder.n1(aVar.t, entryRequestFacilityV2.getTip());
        osObjectBuilder.i1(aVar.w, Long.valueOf(entryRequestFacilityV2.getWeight()));
        osObjectBuilder.b1(aVar.y, Boolean.valueOf(entryRequestFacilityV2.getHasEntryRequested()));
        jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_entryrequestfacilityv2realmproxyCn = Cn(m, osObjectBuilder.o1());
        map.put(entryRequestFacilityV2, jp_tokyodisneyresort_portalapp_domain_data_entryrequestfacilityv2realmproxyCn);
        W<SeatImage> seatImages = entryRequestFacilityV2.getSeatImages();
        if (seatImages != null) {
            W<SeatImage> seatImages2 = jp_tokyodisneyresort_portalapp_domain_data_entryrequestfacilityv2realmproxyCn.getSeatImages();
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
        W<EntryRequestSeatTypeInfo> seatTypeInfos = entryRequestFacilityV2.getSeatTypeInfos();
        if (seatTypeInfos != null) {
            W<EntryRequestSeatTypeInfo> seatTypeInfos2 = jp_tokyodisneyresort_portalapp_domain_data_entryrequestfacilityv2realmproxyCn.getSeatTypeInfos();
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
        Entertainment entertainment = entryRequestFacilityV2.getEntertainment();
        if (entertainment == null) {
            jp_tokyodisneyresort_portalapp_domain_data_entryrequestfacilityv2realmproxyCn.W2(null);
        } else {
            Entertainment entertainment2 = (Entertainment) map.get(entertainment);
            if (entertainment2 != null) {
                jp_tokyodisneyresort_portalapp_domain_data_entryrequestfacilityv2realmproxyCn.W2(entertainment2);
            } else {
                jp_tokyodisneyresort_portalapp_domain_data_entryrequestfacilityv2realmproxyCn.W2(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.vn(m, (jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.a) m.Y().h(Entertainment.class), entertainment, z, map, set));
            }
        }
        ServiceSpot entryRequestVenue = entryRequestFacilityV2.getEntryRequestVenue();
        if (entryRequestVenue == null) {
            jp_tokyodisneyresort_portalapp_domain_data_entryrequestfacilityv2realmproxyCn.M6(null);
        } else {
            ServiceSpot serviceSpot = (ServiceSpot) map.get(entryRequestVenue);
            if (serviceSpot != null) {
                jp_tokyodisneyresort_portalapp_domain_data_entryrequestfacilityv2realmproxyCn.M6(serviceSpot);
            } else {
                jp_tokyodisneyresort_portalapp_domain_data_entryrequestfacilityv2realmproxyCn.M6(jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy.on(m, (jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy.a) m.Y().h(ServiceSpot.class), entryRequestVenue, z, map, set));
            }
        }
        W<EntryRequestFacilityStage> stages = entryRequestFacilityV2.getStages();
        if (stages != null) {
            W<EntryRequestFacilityStage> stages2 = jp_tokyodisneyresort_portalapp_domain_data_entryrequestfacilityv2realmproxyCn.getStages();
            stages2.clear();
            for (int i3 = 0; i3 < stages.size(); i3++) {
                EntryRequestFacilityStage entryRequestFacilityStage = stages.get(i3);
                EntryRequestFacilityStage entryRequestFacilityStage2 = (EntryRequestFacilityStage) map.get(entryRequestFacilityStage);
                if (entryRequestFacilityStage2 != null) {
                    stages2.add(entryRequestFacilityStage2);
                } else {
                    stages2.add(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityStageRealmProxy.ln(m, (jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityStageRealmProxy.a) m.Y().h(EntryRequestFacilityStage.class), entryRequestFacilityStage, z, map, set));
                }
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_data_entryrequestfacilityv2realmproxyCn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntryRequestFacilityV2 tn(M m, a aVar, EntryRequestFacilityV2 entryRequestFacilityV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((entryRequestFacilityV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestFacilityV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestFacilityV2;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return entryRequestFacilityV2;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(entryRequestFacilityV2);
        return z2 != null ? (EntryRequestFacilityV2) z2 : sn(m, aVar, entryRequestFacilityV2, z, map, set);
    }

    public static a un(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntryRequestFacilityV2 vn(EntryRequestFacilityV2 entryRequestFacilityV2, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        EntryRequestFacilityV2 entryRequestFacilityV3;
        if (i > i2 || entryRequestFacilityV2 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(entryRequestFacilityV2);
        if (aVar == null) {
            entryRequestFacilityV3 = new EntryRequestFacilityV2();
            map.put(entryRequestFacilityV2, new io.realm.internal.o.a<>(i, entryRequestFacilityV3));
        } else {
            if (i >= aVar.a) {
                return (EntryRequestFacilityV2) aVar.b;
            }
            EntryRequestFacilityV2 entryRequestFacilityV4 = (EntryRequestFacilityV2) aVar.b;
            aVar.a = i;
            entryRequestFacilityV3 = entryRequestFacilityV4;
        }
        entryRequestFacilityV3.Y3(entryRequestFacilityV2.getShowId());
        entryRequestFacilityV3.i3(entryRequestFacilityV2.getShowName());
        entryRequestFacilityV3.l(entryRequestFacilityV2.getParkTypeValue());
        if (i == i2) {
            entryRequestFacilityV3.c5(null);
        } else {
            W<SeatImage> seatImages = entryRequestFacilityV2.getSeatImages();
            W<SeatImage> w = new W<>();
            entryRequestFacilityV3.c5(w);
            int i3 = i + 1;
            int size = seatImages.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_data_SeatImageRealmProxy.en(seatImages.get(i4), i3, i2, map));
            }
        }
        entryRequestFacilityV3.M3(entryRequestFacilityV2.getDescription());
        entryRequestFacilityV3.p5(entryRequestFacilityV2.getPerformanceTime());
        if (i == i2) {
            entryRequestFacilityV3.G6(null);
        } else {
            W<EntryRequestSeatTypeInfo> seatTypeInfos = entryRequestFacilityV2.getSeatTypeInfos();
            W<EntryRequestSeatTypeInfo> w2 = new W<>();
            entryRequestFacilityV3.G6(w2);
            int i9 = i + 1;
            int size2 = seatTypeInfos.size();
            for (int i10 = 0; i10 < size2; i10++) {
                w2.add(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestSeatTypeInfoRealmProxy.jn(seatTypeInfos.get(i10), i9, i2, map));
            }
        }
        entryRequestFacilityV3.G(entryRequestFacilityV2.getCaution());
        entryRequestFacilityV3.C5(entryRequestFacilityV2.getWinningNote());
        entryRequestFacilityV3.q6(entryRequestFacilityV2.getDisplayText1());
        entryRequestFacilityV3.x6(entryRequestFacilityV2.getDisplayText2());
        entryRequestFacilityV3.Q5(entryRequestFacilityV2.getDisplayText3());
        entryRequestFacilityV3.b6(entryRequestFacilityV2.getDisplayText4());
        entryRequestFacilityV3.I5(entryRequestFacilityV2.getDisplayText5());
        entryRequestFacilityV3.h6(entryRequestFacilityV2.getShowVenue());
        entryRequestFacilityV3.r6(entryRequestFacilityV2.getTip());
        int i11 = i + 1;
        entryRequestFacilityV3.W2(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.xn(entryRequestFacilityV2.getEntertainment(), i11, i2, map));
        entryRequestFacilityV3.M6(jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy.qn(entryRequestFacilityV2.getEntryRequestVenue(), i11, i2, map));
        entryRequestFacilityV3.h(entryRequestFacilityV2.getWeight());
        if (i == i2) {
            entryRequestFacilityV3.gf(null);
        } else {
            W<EntryRequestFacilityStage> stages = entryRequestFacilityV2.getStages();
            W<EntryRequestFacilityStage> w3 = new W<>();
            entryRequestFacilityV3.gf(w3);
            int size3 = stages.size();
            for (int i12 = 0; i12 < size3; i12++) {
                w3.add(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityStageRealmProxy.nn(stages.get(i12), i11, i2, map));
            }
        }
        entryRequestFacilityV3.Bl(entryRequestFacilityV2.getHasEntryRequested());
        return entryRequestFacilityV3;
    }

    private static OsObjectSchemaInfo wn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "EntryRequestFacilityV2", false, 21, 0);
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
        bVar.a("", "stages", realmFieldType3, "EntryRequestFacilityStage");
        bVar.b("", "hasEntryRequested", RealmFieldType.BOOLEAN, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo xn() {
        return A;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long yn(M m, EntryRequestFacilityV2 entryRequestFacilityV2, Map<Z, Long> map) {
        if ((entryRequestFacilityV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestFacilityV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestFacilityV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EntryRequestFacilityV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestFacilityV2.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(entryRequestFacilityV2, Long.valueOf(jCreateRow));
        Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, entryRequestFacilityV2.getShowId(), false);
        String showName = entryRequestFacilityV2.getShowName();
        if (showName != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, showName, false);
        }
        String parkTypeValue = entryRequestFacilityV2.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, parkTypeValue, false);
        }
        W<SeatImage> seatImages = entryRequestFacilityV2.getSeatImages();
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
        String description = entryRequestFacilityV2.getDescription();
        if (description != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, description, false);
        }
        String performanceTime = entryRequestFacilityV2.getPerformanceTime();
        if (performanceTime != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, performanceTime, false);
        }
        W<EntryRequestSeatTypeInfo> seatTypeInfos = entryRequestFacilityV2.getSeatTypeInfos();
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
        String caution = entryRequestFacilityV2.getCaution();
        if (caution != null) {
            Table.nativeSetString(nativePtr, aVar.l, jCreateRow, caution, false);
        }
        String winningNote = entryRequestFacilityV2.getWinningNote();
        if (winningNote != null) {
            Table.nativeSetString(nativePtr, aVar.m, jCreateRow, winningNote, false);
        }
        String displayText1 = entryRequestFacilityV2.getDisplayText1();
        if (displayText1 != null) {
            Table.nativeSetString(nativePtr, aVar.n, jCreateRow, displayText1, false);
        }
        String displayText2 = entryRequestFacilityV2.getDisplayText2();
        if (displayText2 != null) {
            Table.nativeSetString(nativePtr, aVar.o, jCreateRow, displayText2, false);
        }
        String displayText3 = entryRequestFacilityV2.getDisplayText3();
        if (displayText3 != null) {
            Table.nativeSetString(nativePtr, aVar.p, jCreateRow, displayText3, false);
        }
        String displayText4 = entryRequestFacilityV2.getDisplayText4();
        if (displayText4 != null) {
            Table.nativeSetString(nativePtr, aVar.q, jCreateRow, displayText4, false);
        }
        String displayText5 = entryRequestFacilityV2.getDisplayText5();
        if (displayText5 != null) {
            Table.nativeSetString(nativePtr, aVar.r, jCreateRow, displayText5, false);
        }
        String showVenue = entryRequestFacilityV2.getShowVenue();
        if (showVenue != null) {
            Table.nativeSetString(nativePtr, aVar.s, jCreateRow, showVenue, false);
        }
        String tip = entryRequestFacilityV2.getTip();
        if (tip != null) {
            Table.nativeSetString(nativePtr, aVar.t, jCreateRow, tip, false);
        }
        Entertainment entertainment = entryRequestFacilityV2.getEntertainment();
        if (entertainment != null) {
            Long lValueOf3 = map.get(entertainment);
            if (lValueOf3 == null) {
                lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.An(m, entertainment, map));
            }
            Table.nativeSetLink(nativePtr, aVar.u, jCreateRow, lValueOf3.longValue(), false);
        }
        ServiceSpot entryRequestVenue = entryRequestFacilityV2.getEntryRequestVenue();
        if (entryRequestVenue != null) {
            Long lValueOf4 = map.get(entryRequestVenue);
            if (lValueOf4 == null) {
                lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy.tn(m, entryRequestVenue, map));
            }
            Table.nativeSetLink(nativePtr, aVar.v, jCreateRow, lValueOf4.longValue(), false);
        }
        Table.nativeSetLong(nativePtr, aVar.w, jCreateRow, entryRequestFacilityV2.getWeight(), false);
        W<EntryRequestFacilityStage> stages = entryRequestFacilityV2.getStages();
        if (stages != null) {
            OsList osList3 = new OsList(tableN1.v(jCreateRow), aVar.x);
            for (EntryRequestFacilityStage entryRequestFacilityStage : stages) {
                Long lValueOf5 = map.get(entryRequestFacilityStage);
                if (lValueOf5 == null) {
                    lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityStageRealmProxy.qn(m, entryRequestFacilityStage, map));
                }
                osList3.k(lValueOf5.longValue());
            }
        }
        Table.nativeSetBoolean(nativePtr, aVar.y, jCreateRow, entryRequestFacilityV2.getHasEntryRequested(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void zn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(EntryRequestFacilityV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestFacilityV2.class);
        while (it.hasNext()) {
            EntryRequestFacilityV2 entryRequestFacilityV2 = (EntryRequestFacilityV2) it.next();
            if (!map.containsKey(entryRequestFacilityV2)) {
                if ((entryRequestFacilityV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestFacilityV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entryRequestFacilityV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(entryRequestFacilityV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(entryRequestFacilityV2, Long.valueOf(jCreateRow));
                Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, entryRequestFacilityV2.getShowId(), false);
                String showName = entryRequestFacilityV2.getShowName();
                if (showName != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, showName, false);
                }
                String parkTypeValue = entryRequestFacilityV2.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, parkTypeValue, false);
                }
                W<SeatImage> seatImages = entryRequestFacilityV2.getSeatImages();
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
                String description = entryRequestFacilityV2.getDescription();
                if (description != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, description, false);
                }
                String performanceTime = entryRequestFacilityV2.getPerformanceTime();
                if (performanceTime != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, performanceTime, false);
                }
                W<EntryRequestSeatTypeInfo> seatTypeInfos = entryRequestFacilityV2.getSeatTypeInfos();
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
                String caution = entryRequestFacilityV2.getCaution();
                if (caution != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jCreateRow, caution, false);
                }
                String winningNote = entryRequestFacilityV2.getWinningNote();
                if (winningNote != null) {
                    Table.nativeSetString(nativePtr, aVar.m, jCreateRow, winningNote, false);
                }
                String displayText1 = entryRequestFacilityV2.getDisplayText1();
                if (displayText1 != null) {
                    Table.nativeSetString(nativePtr, aVar.n, jCreateRow, displayText1, false);
                }
                String displayText2 = entryRequestFacilityV2.getDisplayText2();
                if (displayText2 != null) {
                    Table.nativeSetString(nativePtr, aVar.o, jCreateRow, displayText2, false);
                }
                String displayText3 = entryRequestFacilityV2.getDisplayText3();
                if (displayText3 != null) {
                    Table.nativeSetString(nativePtr, aVar.p, jCreateRow, displayText3, false);
                }
                String displayText4 = entryRequestFacilityV2.getDisplayText4();
                if (displayText4 != null) {
                    Table.nativeSetString(nativePtr, aVar.q, jCreateRow, displayText4, false);
                }
                String displayText5 = entryRequestFacilityV2.getDisplayText5();
                if (displayText5 != null) {
                    Table.nativeSetString(nativePtr, aVar.r, jCreateRow, displayText5, false);
                }
                String showVenue = entryRequestFacilityV2.getShowVenue();
                if (showVenue != null) {
                    Table.nativeSetString(nativePtr, aVar.s, jCreateRow, showVenue, false);
                }
                String tip = entryRequestFacilityV2.getTip();
                if (tip != null) {
                    Table.nativeSetString(nativePtr, aVar.t, jCreateRow, tip, false);
                }
                Entertainment entertainment = entryRequestFacilityV2.getEntertainment();
                if (entertainment != null) {
                    Long lValueOf3 = map.get(entertainment);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.An(m, entertainment, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.u, jCreateRow, lValueOf3.longValue(), false);
                }
                ServiceSpot entryRequestVenue = entryRequestFacilityV2.getEntryRequestVenue();
                if (entryRequestVenue != null) {
                    Long lValueOf4 = map.get(entryRequestVenue);
                    if (lValueOf4 == null) {
                        lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy.tn(m, entryRequestVenue, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.v, jCreateRow, lValueOf4.longValue(), false);
                }
                Table.nativeSetLong(nativePtr, aVar.w, jCreateRow, entryRequestFacilityV2.getWeight(), false);
                W<EntryRequestFacilityStage> stages = entryRequestFacilityV2.getStages();
                if (stages != null) {
                    OsList osList3 = new OsList(tableN1.v(jCreateRow), aVar.x);
                    for (EntryRequestFacilityStage entryRequestFacilityStage : stages) {
                        Long lValueOf5 = map.get(entryRequestFacilityStage);
                        if (lValueOf5 == null) {
                            lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityStageRealmProxy.qn(m, entryRequestFacilityStage, map));
                        }
                        osList3.k(lValueOf5.longValue());
                    }
                }
                Table.nativeSetBoolean(nativePtr, aVar.y, jCreateRow, entryRequestFacilityV2.getHasEntryRequested(), false);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    public void Bl(boolean z) {
        if (!this.w.g()) {
            this.w.e().i();
            this.w.f().x(this.v.y, z);
        } else if (this.w.c()) {
            io.realm.internal.q qVarF = this.w.f();
            qVarF.b().I(this.v.y, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    /* JADX INFO: renamed from: C4 */
    public W<EntryRequestSeatTypeInfo> getSeatTypeInfos() {
        this.w.e().i();
        W<EntryRequestSeatTypeInfo> w = this.y;
        if (w != null) {
            return w;
        }
        W<EntryRequestSeatTypeInfo> w2 = new W<>(EntryRequestSeatTypeInfo.class, this.w.f().G(this.v.k), this.w.e());
        this.y = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    public void C5(String str) {
        if (!this.w.g()) {
            this.w.e().i();
            if (str == null) {
                this.w.f().n(this.v.m);
                return;
            } else {
                this.w.f().a(this.v.m, str);
                return;
            }
        }
        if (this.w.c()) {
            io.realm.internal.q qVarF = this.w.f();
            if (str == null) {
                qVarF.b().N(this.v.m, qVarF.T(), true);
            } else {
                qVarF.b().O(this.v.m, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    /* JADX INFO: renamed from: F5 */
    public W<SeatImage> getSeatImages() {
        this.w.e().i();
        W<SeatImage> w = this.x;
        if (w != null) {
            return w;
        }
        W<SeatImage> w2 = new W<>(SeatImage.class, this.w.f().G(this.v.h), this.w.e());
        this.x = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    public void G(String str) {
        if (!this.w.g()) {
            this.w.e().i();
            if (str == null) {
                this.w.f().n(this.v.l);
                return;
            } else {
                this.w.f().a(this.v.l, str);
                return;
            }
        }
        if (this.w.c()) {
            io.realm.internal.q qVarF = this.w.f();
            if (str == null) {
                qVarF.b().N(this.v.l, qVarF.T(), true);
            } else {
                qVarF.b().O(this.v.l, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    public void G6(W<EntryRequestSeatTypeInfo> w) {
        int i = 0;
        if (this.w.g()) {
            if (!this.w.c() || this.w.d().contains("seatTypeInfos")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.w.e();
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
        this.w.e().i();
        OsList osListG = this.w.f().G(this.v.k);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (EntryRequestSeatTypeInfo) w.get(i);
                this.w.b(z);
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
            this.w.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    public void I5(String str) {
        if (!this.w.g()) {
            this.w.e().i();
            if (str == null) {
                this.w.f().n(this.v.r);
                return;
            } else {
                this.w.f().a(this.v.r, str);
                return;
            }
        }
        if (this.w.c()) {
            io.realm.internal.q qVarF = this.w.f();
            if (str == null) {
                qVarF.b().N(this.v.r, qVarF.T(), true);
            } else {
                qVarF.b().O(this.v.r, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    /* JADX INFO: renamed from: Id */
    public W<EntryRequestFacilityStage> getStages() {
        this.w.e().i();
        W<EntryRequestFacilityStage> w = this.z;
        if (w != null) {
            return w;
        }
        W<EntryRequestFacilityStage> w2 = new W<>(EntryRequestFacilityStage.class, this.w.f().G(this.v.x), this.w.e());
        this.z = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    /* JADX INFO: renamed from: J */
    public String getCaution() {
        this.w.e().i();
        return this.w.f().O(this.v.l);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.w != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.v = (a) dVar.c();
        J<EntryRequestFacilityV2> j = new J<>(this);
        this.w = j;
        j.m(dVar.e());
        this.w.n(dVar.f());
        this.w.j(dVar.b());
        this.w.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    public void M3(String str) {
        if (!this.w.g()) {
            this.w.e().i();
            if (str == null) {
                this.w.f().n(this.v.i);
                return;
            } else {
                this.w.f().a(this.v.i, str);
                return;
            }
        }
        if (this.w.c()) {
            io.realm.internal.q qVarF = this.w.f();
            if (str == null) {
                qVarF.b().N(this.v.i, qVarF.T(), true);
            } else {
                qVarF.b().O(this.v.i, qVarF.T(), str, true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    public void M6(ServiceSpot serviceSpot) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.w.e();
        if (!this.w.g()) {
            this.w.e().i();
            if (serviceSpot == 0) {
                this.w.f().J(this.v.v);
                return;
            } else {
                this.w.b(serviceSpot);
                this.w.f().i(this.v.v, ((io.realm.internal.o) serviceSpot).wd().f().T());
                return;
            }
        }
        if (this.w.c()) {
            if (this.w.d().contains("entryRequestVenue")) {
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
            io.realm.internal.q qVarF = this.w.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.v.v);
            } else {
                this.w.b(abstractC1490c0);
                qVarF.b().L(this.v.v, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    /* JADX INFO: renamed from: Q4 */
    public String getDisplayText5() {
        this.w.e().i();
        return this.w.f().O(this.v.r);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    public void Q5(String str) {
        if (!this.w.g()) {
            this.w.e().i();
            if (str == null) {
                this.w.f().n(this.v.p);
                return;
            } else {
                this.w.f().a(this.v.p, str);
                return;
            }
        }
        if (this.w.c()) {
            io.realm.internal.q qVarF = this.w.f();
            if (str == null) {
                qVarF.b().N(this.v.p, qVarF.T(), true);
            } else {
                qVarF.b().O(this.v.p, qVarF.T(), str, true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    public void W2(Entertainment entertainment) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.w.e();
        if (!this.w.g()) {
            this.w.e().i();
            if (entertainment == 0) {
                this.w.f().J(this.v.u);
                return;
            } else {
                this.w.b(entertainment);
                this.w.f().i(this.v.u, ((io.realm.internal.o) entertainment).wd().f().T());
                return;
            }
        }
        if (this.w.c()) {
            if (this.w.d().contains("entertainment")) {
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
            io.realm.internal.q qVarF = this.w.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.v.u);
            } else {
                this.w.b(abstractC1490c0);
                qVarF.b().L(this.v.u, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    /* JADX INFO: renamed from: W3 */
    public String getDescription() {
        this.w.e().i();
        return this.w.f().O(this.v.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    public void Y3(long j) {
        if (!this.w.g()) {
            this.w.e().i();
            this.w.f().j(this.v.e, j);
        } else if (this.w.c()) {
            io.realm.internal.q qVarF = this.w.f();
            qVarF.b().M(this.v.e, qVarF.T(), j, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    /* JADX INFO: renamed from: Y4 */
    public String getDisplayText4() {
        this.w.e().i();
        return this.w.f().O(this.v.q);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    public void b6(String str) {
        if (!this.w.g()) {
            this.w.e().i();
            if (str == null) {
                this.w.f().n(this.v.q);
                return;
            } else {
                this.w.f().a(this.v.q, str);
                return;
            }
        }
        if (this.w.c()) {
            io.realm.internal.q qVarF = this.w.f();
            if (str == null) {
                qVarF.b().N(this.v.q, qVarF.T(), true);
            } else {
                qVarF.b().O(this.v.q, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    public void c5(W<SeatImage> w) {
        int i = 0;
        if (this.w.g()) {
            if (!this.w.c() || this.w.d().contains("seatImages")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.w.e();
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
        this.w.e().i();
        OsList osListG = this.w.f().G(this.v.h);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (SeatImage) w.get(i);
                this.w.b(z);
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
            this.w.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    /* JADX INFO: renamed from: d6 */
    public ServiceSpot getEntryRequestVenue() {
        this.w.e().i();
        if (this.w.f().N(this.v.v)) {
            return null;
        }
        return (ServiceSpot) this.w.e().Q(ServiceSpot.class, this.w.f().q(this.v.v), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    /* JADX INFO: renamed from: e */
    public long getWeight() {
        this.w.e().i();
        return this.w.f().E(this.v.w);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    public void gf(W<EntryRequestFacilityStage> w) {
        int i = 0;
        if (this.w.g()) {
            if (!this.w.c() || this.w.d().contains("stages")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.w.e();
                W<EntryRequestFacilityStage> w2 = new W<>();
                for (EntryRequestFacilityStage entryRequestFacilityStage : w) {
                    if (entryRequestFacilityStage == null || AbstractC1490c0.Wm(entryRequestFacilityStage)) {
                        w2.add(entryRequestFacilityStage);
                    } else {
                        w2.add((EntryRequestFacilityStage) m.Z0(entryRequestFacilityStage, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.w.e().i();
        OsList osListG = this.w.f().G(this.v.x);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (EntryRequestFacilityStage) w.get(i);
                this.w.b(z);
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
            Z z2 = (EntryRequestFacilityStage) w.get(i);
            this.w.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    public void h(long j) {
        if (!this.w.g()) {
            this.w.e().i();
            this.w.f().j(this.v.w, j);
        } else if (this.w.c()) {
            io.realm.internal.q qVarF = this.w.f();
            qVarF.b().M(this.v.w, qVarF.T(), j, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    public void h6(String str) {
        if (!this.w.g()) {
            this.w.e().i();
            if (str == null) {
                this.w.f().n(this.v.s);
                return;
            } else {
                this.w.f().a(this.v.s, str);
                return;
            }
        }
        if (this.w.c()) {
            io.realm.internal.q qVarF = this.w.f();
            if (str == null) {
                qVarF.b().N(this.v.s, qVarF.T(), true);
            } else {
                qVarF.b().O(this.v.s, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    public void i3(String str) {
        if (!this.w.g()) {
            this.w.e().i();
            if (str == null) {
                this.w.f().n(this.v.f);
                return;
            } else {
                this.w.f().a(this.v.f, str);
                return;
            }
        }
        if (this.w.c()) {
            io.realm.internal.q qVarF = this.w.f();
            if (str == null) {
                qVarF.b().N(this.v.f, qVarF.T(), true);
            } else {
                qVarF.b().O(this.v.f, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    /* JADX INFO: renamed from: i4 */
    public String getTip() {
        this.w.e().i();
        return this.w.f().O(this.v.t);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    /* JADX INFO: renamed from: j4 */
    public String getDisplayText1() {
        this.w.e().i();
        return this.w.f().O(this.v.n);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    /* JADX INFO: renamed from: k */
    public String getParkTypeValue() {
        this.w.e().i();
        return this.w.f().O(this.v.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    public void l(String str) {
        if (!this.w.g()) {
            this.w.e().i();
            if (str == null) {
                this.w.f().n(this.v.g);
                return;
            } else {
                this.w.f().a(this.v.g, str);
                return;
            }
        }
        if (this.w.c()) {
            io.realm.internal.q qVarF = this.w.f();
            if (str == null) {
                qVarF.b().N(this.v.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.v.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    /* JADX INFO: renamed from: l6 */
    public String getWinningNote() {
        this.w.e().i();
        return this.w.f().O(this.v.m);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    /* JADX INFO: renamed from: n3 */
    public long getShowId() {
        this.w.e().i();
        return this.w.f().E(this.v.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    public void p5(String str) {
        if (!this.w.g()) {
            this.w.e().i();
            if (str == null) {
                this.w.f().n(this.v.j);
                return;
            } else {
                this.w.f().a(this.v.j, str);
                return;
            }
        }
        if (this.w.c()) {
            io.realm.internal.q qVarF = this.w.f();
            if (str == null) {
                qVarF.b().N(this.v.j, qVarF.T(), true);
            } else {
                qVarF.b().O(this.v.j, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    /* JADX INFO: renamed from: q2 */
    public Entertainment getEntertainment() {
        this.w.e().i();
        if (this.w.f().N(this.v.u)) {
            return null;
        }
        return (Entertainment) this.w.e().Q(Entertainment.class, this.w.f().q(this.v.u), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    public void q6(String str) {
        if (!this.w.g()) {
            this.w.e().i();
            if (str == null) {
                this.w.f().n(this.v.n);
                return;
            } else {
                this.w.f().a(this.v.n, str);
                return;
            }
        }
        if (this.w.c()) {
            io.realm.internal.q qVarF = this.w.f();
            if (str == null) {
                qVarF.b().N(this.v.n, qVarF.T(), true);
            } else {
                qVarF.b().O(this.v.n, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    /* JADX INFO: renamed from: r4 */
    public String getDisplayText3() {
        this.w.e().i();
        return this.w.f().O(this.v.p);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    public void r6(String str) {
        if (!this.w.g()) {
            this.w.e().i();
            if (str == null) {
                this.w.f().n(this.v.t);
                return;
            } else {
                this.w.f().a(this.v.t, str);
                return;
            }
        }
        if (this.w.c()) {
            io.realm.internal.q qVarF = this.w.f();
            if (str == null) {
                qVarF.b().N(this.v.t, qVarF.T(), true);
            } else {
                qVarF.b().O(this.v.t, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    /* JADX INFO: renamed from: rj */
    public boolean getHasEntryRequested() {
        this.w.e().i();
        return this.w.f().D(this.v.y);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    /* JADX INFO: renamed from: s6 */
    public String getShowVenue() {
        this.w.e().i();
        return this.w.f().O(this.v.s);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    /* JADX INFO: renamed from: t3 */
    public String getShowName() {
        this.w.e().i();
        return this.w.f().O(this.v.f);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.w;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    public void x6(String str) {
        if (!this.w.g()) {
            this.w.e().i();
            if (str == null) {
                this.w.f().n(this.v.o);
                return;
            } else {
                this.w.f().a(this.v.o, str);
                return;
            }
        }
        if (this.w.c()) {
            io.realm.internal.q qVarF = this.w.f();
            if (str == null) {
                qVarF.b().N(this.v.o, qVarF.T(), true);
            } else {
                qVarF.b().O(this.v.o, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    /* JADX INFO: renamed from: y5 */
    public String getPerformanceTime() {
        this.w.e().i();
        return this.w.f().O(this.v.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2, io.realm.Q1
    /* JADX INFO: renamed from: z4 */
    public String getDisplayText2() {
        this.w.e().i();
        return this.w.f().O(this.v.o);
    }
}
