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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassEntitlementResponseV6;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessSelectionTime;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassSelectionTime;
import jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionSelectionTime;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_FastPassEntitlementResponseV6RealmProxy extends FastPassEntitlementResponseV6 implements io.realm.internal.o, InterfaceC1631y0 {
    private static final OsObjectSchemaInfo p = kn();
    private a h;
    private J<FastPassEntitlementResponseV6> i;
    private W<FastPassStandardV2> j;
    private W<FastPassNonStandardV3> k;
    private W<PremierAccessContentV3> l;
    private W<SbpAttractionSelectionTime> m;
    private W<PremierAccessSelectionTime> n;
    private W<PriorityPassSelectionTime> o;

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
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("FastPassEntitlementResponseV6");
            this.e = a("currentDateTime", "currentDateTime", osObjectSchemaInfoB);
            this.f = a("standards", "standards", osObjectSchemaInfoB);
            this.g = a("nonStandards", "nonStandards", osObjectSchemaInfoB);
            this.h = a("premierAccesses", "premierAccesses", osObjectSchemaInfoB);
            this.i = a("sbpAttractionsSelectionTime", "sbpAttractionsSelectionTime", osObjectSchemaInfoB);
            this.j = a("premierAccessesSelectionTime", "premierAccessesSelectionTime", osObjectSchemaInfoB);
            this.k = a("priorityPassesSelectionTime", "priorityPassesSelectionTime", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_apis_responses_FastPassEntitlementResponseV6RealmProxy() {
        this.i.k();
    }

    public static FastPassEntitlementResponseV6 gn(M m, a aVar, FastPassEntitlementResponseV6 fastPassEntitlementResponseV6, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(fastPassEntitlementResponseV6);
        if (oVar != null) {
            return (FastPassEntitlementResponseV6) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(FastPassEntitlementResponseV6.class), set);
        osObjectBuilder.d1(aVar.e, fastPassEntitlementResponseV6.getCurrentDateTime());
        jp_tokyodisneyresort_portalapp_domain_apis_responses_FastPassEntitlementResponseV6RealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_fastpassentitlementresponsev6realmproxyQn = qn(m, osObjectBuilder.o1());
        map.put(fastPassEntitlementResponseV6, jp_tokyodisneyresort_portalapp_domain_apis_responses_fastpassentitlementresponsev6realmproxyQn);
        W<FastPassStandardV2> standards = fastPassEntitlementResponseV6.getStandards();
        if (standards != null) {
            W<FastPassStandardV2> standards2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_fastpassentitlementresponsev6realmproxyQn.getStandards();
            standards2.clear();
            for (int i = 0; i < standards.size(); i++) {
                FastPassStandardV2 fastPassStandardV2 = standards.get(i);
                FastPassStandardV2 fastPassStandardV3 = (FastPassStandardV2) map.get(fastPassStandardV2);
                if (fastPassStandardV3 != null) {
                    standards2.add(fastPassStandardV3);
                } else {
                    standards2.add(jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy.hn(m, (jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy.a) m.Y().h(FastPassStandardV2.class), fastPassStandardV2, z, map, set));
                }
            }
        }
        W<FastPassNonStandardV3> nonStandards = fastPassEntitlementResponseV6.getNonStandards();
        if (nonStandards != null) {
            W<FastPassNonStandardV3> nonStandards2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_fastpassentitlementresponsev6realmproxyQn.getNonStandards();
            nonStandards2.clear();
            for (int i2 = 0; i2 < nonStandards.size(); i2++) {
                FastPassNonStandardV3 fastPassNonStandardV3 = nonStandards.get(i2);
                FastPassNonStandardV3 fastPassNonStandardV4 = (FastPassNonStandardV3) map.get(fastPassNonStandardV3);
                if (fastPassNonStandardV4 != null) {
                    nonStandards2.add(fastPassNonStandardV4);
                } else {
                    nonStandards2.add(jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardV3RealmProxy.mn(m, (jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardV3RealmProxy.a) m.Y().h(FastPassNonStandardV3.class), fastPassNonStandardV3, z, map, set));
                }
            }
        }
        W<PremierAccessContentV3> premierAccesses = fastPassEntitlementResponseV6.getPremierAccesses();
        if (premierAccesses != null) {
            W<PremierAccessContentV3> premierAccesses2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_fastpassentitlementresponsev6realmproxyQn.getPremierAccesses();
            premierAccesses2.clear();
            for (int i3 = 0; i3 < premierAccesses.size(); i3++) {
                PremierAccessContentV3 premierAccessContentV3 = premierAccesses.get(i3);
                PremierAccessContentV3 premierAccessContentV4 = (PremierAccessContentV3) map.get(premierAccessContentV3);
                if (premierAccessContentV4 != null) {
                    premierAccesses2.add(premierAccessContentV4);
                } else {
                    premierAccesses2.add(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessContentV3RealmProxy.qn(m, (jp_tokyodisneyresort_portalapp_domain_data_PremierAccessContentV3RealmProxy.a) m.Y().h(PremierAccessContentV3.class), premierAccessContentV3, z, map, set));
                }
            }
        }
        W<SbpAttractionSelectionTime> sbpAttractionsSelectionTime = fastPassEntitlementResponseV6.getSbpAttractionsSelectionTime();
        if (sbpAttractionsSelectionTime != null) {
            W<SbpAttractionSelectionTime> sbpAttractionsSelectionTime2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_fastpassentitlementresponsev6realmproxyQn.getSbpAttractionsSelectionTime();
            sbpAttractionsSelectionTime2.clear();
            for (int i4 = 0; i4 < sbpAttractionsSelectionTime.size(); i4++) {
                SbpAttractionSelectionTime sbpAttractionSelectionTime = sbpAttractionsSelectionTime.get(i4);
                SbpAttractionSelectionTime sbpAttractionSelectionTime2 = (SbpAttractionSelectionTime) map.get(sbpAttractionSelectionTime);
                if (sbpAttractionSelectionTime2 != null) {
                    sbpAttractionsSelectionTime2.add(sbpAttractionSelectionTime2);
                } else {
                    sbpAttractionsSelectionTime2.add(jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionSelectionTimeRealmProxy.kn(m, (jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionSelectionTimeRealmProxy.a) m.Y().h(SbpAttractionSelectionTime.class), sbpAttractionSelectionTime, z, map, set));
                }
            }
        }
        W<PremierAccessSelectionTime> premierAccessesSelectionTime = fastPassEntitlementResponseV6.getPremierAccessesSelectionTime();
        if (premierAccessesSelectionTime != null) {
            W<PremierAccessSelectionTime> premierAccessesSelectionTime2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_fastpassentitlementresponsev6realmproxyQn.getPremierAccessesSelectionTime();
            premierAccessesSelectionTime2.clear();
            for (int i9 = 0; i9 < premierAccessesSelectionTime.size(); i9++) {
                PremierAccessSelectionTime premierAccessSelectionTime = premierAccessesSelectionTime.get(i9);
                PremierAccessSelectionTime premierAccessSelectionTime2 = (PremierAccessSelectionTime) map.get(premierAccessSelectionTime);
                if (premierAccessSelectionTime2 != null) {
                    premierAccessesSelectionTime2.add(premierAccessSelectionTime2);
                } else {
                    premierAccessesSelectionTime2.add(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessSelectionTimeRealmProxy.gn(m, (jp_tokyodisneyresort_portalapp_domain_data_PremierAccessSelectionTimeRealmProxy.a) m.Y().h(PremierAccessSelectionTime.class), premierAccessSelectionTime, z, map, set));
                }
            }
        }
        W<PriorityPassSelectionTime> priorityPassesSelectionTime = fastPassEntitlementResponseV6.getPriorityPassesSelectionTime();
        if (priorityPassesSelectionTime != null) {
            W<PriorityPassSelectionTime> priorityPassesSelectionTime2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_fastpassentitlementresponsev6realmproxyQn.getPriorityPassesSelectionTime();
            priorityPassesSelectionTime2.clear();
            for (int i10 = 0; i10 < priorityPassesSelectionTime.size(); i10++) {
                PriorityPassSelectionTime priorityPassSelectionTime = priorityPassesSelectionTime.get(i10);
                PriorityPassSelectionTime priorityPassSelectionTime2 = (PriorityPassSelectionTime) map.get(priorityPassSelectionTime);
                if (priorityPassSelectionTime2 != null) {
                    priorityPassesSelectionTime2.add(priorityPassSelectionTime2);
                } else {
                    priorityPassesSelectionTime2.add(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.in(m, (jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.a) m.Y().h(PriorityPassSelectionTime.class), priorityPassSelectionTime, z, map, set));
                }
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_fastpassentitlementresponsev6realmproxyQn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FastPassEntitlementResponseV6 hn(M m, a aVar, FastPassEntitlementResponseV6 fastPassEntitlementResponseV6, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((fastPassEntitlementResponseV6 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassEntitlementResponseV6)) {
            io.realm.internal.o oVar = (io.realm.internal.o) fastPassEntitlementResponseV6;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return fastPassEntitlementResponseV6;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(fastPassEntitlementResponseV6);
        return z2 != null ? (FastPassEntitlementResponseV6) z2 : gn(m, aVar, fastPassEntitlementResponseV6, z, map, set);
    }

    public static a in(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FastPassEntitlementResponseV6 jn(FastPassEntitlementResponseV6 fastPassEntitlementResponseV6, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        FastPassEntitlementResponseV6 fastPassEntitlementResponseV7;
        if (i > i2 || fastPassEntitlementResponseV6 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(fastPassEntitlementResponseV6);
        if (aVar == null) {
            fastPassEntitlementResponseV7 = new FastPassEntitlementResponseV6();
            map.put(fastPassEntitlementResponseV6, new io.realm.internal.o.a<>(i, fastPassEntitlementResponseV7));
        } else {
            if (i >= aVar.a) {
                return (FastPassEntitlementResponseV6) aVar.b;
            }
            FastPassEntitlementResponseV6 fastPassEntitlementResponseV8 = (FastPassEntitlementResponseV6) aVar.b;
            aVar.a = i;
            fastPassEntitlementResponseV7 = fastPassEntitlementResponseV8;
        }
        fastPassEntitlementResponseV7.C9(fastPassEntitlementResponseV6.getCurrentDateTime());
        if (i == i2) {
            fastPassEntitlementResponseV7.u8(null);
        } else {
            W<FastPassStandardV2> standards = fastPassEntitlementResponseV6.getStandards();
            W<FastPassStandardV2> w = new W<>();
            fastPassEntitlementResponseV7.u8(w);
            int i3 = i + 1;
            int size = standards.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy.jn(standards.get(i4), i3, i2, map));
            }
        }
        if (i == i2) {
            fastPassEntitlementResponseV7.We(null);
        } else {
            W<FastPassNonStandardV3> nonStandards = fastPassEntitlementResponseV6.getNonStandards();
            W<FastPassNonStandardV3> w2 = new W<>();
            fastPassEntitlementResponseV7.We(w2);
            int i9 = i + 1;
            int size2 = nonStandards.size();
            for (int i10 = 0; i10 < size2; i10++) {
                w2.add(jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardV3RealmProxy.on(nonStandards.get(i10), i9, i2, map));
            }
        }
        if (i == i2) {
            fastPassEntitlementResponseV7.rd(null);
        } else {
            W<PremierAccessContentV3> premierAccesses = fastPassEntitlementResponseV6.getPremierAccesses();
            W<PremierAccessContentV3> w3 = new W<>();
            fastPassEntitlementResponseV7.rd(w3);
            int i11 = i + 1;
            int size3 = premierAccesses.size();
            for (int i12 = 0; i12 < size3; i12++) {
                w3.add(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessContentV3RealmProxy.sn(premierAccesses.get(i12), i11, i2, map));
            }
        }
        if (i == i2) {
            fastPassEntitlementResponseV7.y9(null);
        } else {
            W<SbpAttractionSelectionTime> sbpAttractionsSelectionTime = fastPassEntitlementResponseV6.getSbpAttractionsSelectionTime();
            W<SbpAttractionSelectionTime> w8 = new W<>();
            fastPassEntitlementResponseV7.y9(w8);
            int i13 = i + 1;
            int size4 = sbpAttractionsSelectionTime.size();
            for (int i14 = 0; i14 < size4; i14++) {
                w8.add(jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionSelectionTimeRealmProxy.mn(sbpAttractionsSelectionTime.get(i14), i13, i2, map));
            }
        }
        if (i == i2) {
            fastPassEntitlementResponseV7.la(null);
        } else {
            W<PremierAccessSelectionTime> premierAccessesSelectionTime = fastPassEntitlementResponseV6.getPremierAccessesSelectionTime();
            W<PremierAccessSelectionTime> w9 = new W<>();
            fastPassEntitlementResponseV7.la(w9);
            int i15 = i + 1;
            int size5 = premierAccessesSelectionTime.size();
            for (int i16 = 0; i16 < size5; i16++) {
                w9.add(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessSelectionTimeRealmProxy.in(premierAccessesSelectionTime.get(i16), i15, i2, map));
            }
        }
        if (i == i2) {
            fastPassEntitlementResponseV7.Td(null);
            return fastPassEntitlementResponseV7;
        }
        W<PriorityPassSelectionTime> priorityPassesSelectionTime = fastPassEntitlementResponseV6.getPriorityPassesSelectionTime();
        W<PriorityPassSelectionTime> w10 = new W<>();
        fastPassEntitlementResponseV7.Td(w10);
        int i17 = i + 1;
        int size6 = priorityPassesSelectionTime.size();
        for (int i18 = 0; i18 < size6; i18++) {
            w10.add(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.kn(priorityPassesSelectionTime.get(i18), i17, i2, map));
        }
        return fastPassEntitlementResponseV7;
    }

    private static OsObjectSchemaInfo kn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "FastPassEntitlementResponseV6", false, 7, 0);
        bVar.b("", "currentDateTime", RealmFieldType.DATE, false, false, true);
        RealmFieldType realmFieldType = RealmFieldType.LIST;
        bVar.a("", "standards", realmFieldType, "FastPassStandardV2");
        bVar.a("", "nonStandards", realmFieldType, "FastPassNonStandardV3");
        bVar.a("", "premierAccesses", realmFieldType, "PremierAccessContentV3");
        bVar.a("", "sbpAttractionsSelectionTime", realmFieldType, "SbpAttractionSelectionTime");
        bVar.a("", "premierAccessesSelectionTime", realmFieldType, "PremierAccessSelectionTime");
        bVar.a("", "priorityPassesSelectionTime", realmFieldType, "PriorityPassSelectionTime");
        return bVar.d();
    }

    public static OsObjectSchemaInfo ln() {
        return p;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long mn(M m, FastPassEntitlementResponseV6 fastPassEntitlementResponseV6, Map<Z, Long> map) {
        if ((fastPassEntitlementResponseV6 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassEntitlementResponseV6)) {
            io.realm.internal.o oVar = (io.realm.internal.o) fastPassEntitlementResponseV6;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FastPassEntitlementResponseV6.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FastPassEntitlementResponseV6.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(fastPassEntitlementResponseV6, Long.valueOf(jCreateRow));
        Date currentDateTime = fastPassEntitlementResponseV6.getCurrentDateTime();
        if (currentDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, currentDateTime.getTime(), false);
        }
        W<FastPassStandardV2> standards = fastPassEntitlementResponseV6.getStandards();
        if (standards != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.f);
            for (FastPassStandardV2 fastPassStandardV2 : standards) {
                Long lValueOf = map.get(fastPassStandardV2);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy.mn(m, fastPassStandardV2, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        W<FastPassNonStandardV3> nonStandards = fastPassEntitlementResponseV6.getNonStandards();
        if (nonStandards != null) {
            OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.g);
            for (FastPassNonStandardV3 fastPassNonStandardV3 : nonStandards) {
                Long lValueOf2 = map.get(fastPassNonStandardV3);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardV3RealmProxy.rn(m, fastPassNonStandardV3, map));
                }
                osList2.k(lValueOf2.longValue());
            }
        }
        W<PremierAccessContentV3> premierAccesses = fastPassEntitlementResponseV6.getPremierAccesses();
        if (premierAccesses != null) {
            OsList osList3 = new OsList(tableN1.v(jCreateRow), aVar.h);
            for (PremierAccessContentV3 premierAccessContentV3 : premierAccesses) {
                Long lValueOf3 = map.get(premierAccessContentV3);
                if (lValueOf3 == null) {
                    lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessContentV3RealmProxy.vn(m, premierAccessContentV3, map));
                }
                osList3.k(lValueOf3.longValue());
            }
        }
        W<SbpAttractionSelectionTime> sbpAttractionsSelectionTime = fastPassEntitlementResponseV6.getSbpAttractionsSelectionTime();
        if (sbpAttractionsSelectionTime != null) {
            OsList osList4 = new OsList(tableN1.v(jCreateRow), aVar.i);
            for (SbpAttractionSelectionTime sbpAttractionSelectionTime : sbpAttractionsSelectionTime) {
                Long lValueOf4 = map.get(sbpAttractionSelectionTime);
                if (lValueOf4 == null) {
                    lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionSelectionTimeRealmProxy.pn(m, sbpAttractionSelectionTime, map));
                }
                osList4.k(lValueOf4.longValue());
            }
        }
        W<PremierAccessSelectionTime> premierAccessesSelectionTime = fastPassEntitlementResponseV6.getPremierAccessesSelectionTime();
        if (premierAccessesSelectionTime != null) {
            OsList osList5 = new OsList(tableN1.v(jCreateRow), aVar.j);
            for (PremierAccessSelectionTime premierAccessSelectionTime : premierAccessesSelectionTime) {
                Long lValueOf5 = map.get(premierAccessSelectionTime);
                if (lValueOf5 == null) {
                    lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessSelectionTimeRealmProxy.ln(m, premierAccessSelectionTime, map));
                }
                osList5.k(lValueOf5.longValue());
            }
        }
        W<PriorityPassSelectionTime> priorityPassesSelectionTime = fastPassEntitlementResponseV6.getPriorityPassesSelectionTime();
        if (priorityPassesSelectionTime != null) {
            OsList osList6 = new OsList(tableN1.v(jCreateRow), aVar.k);
            for (PriorityPassSelectionTime priorityPassSelectionTime : priorityPassesSelectionTime) {
                Long lValueOf6 = map.get(priorityPassSelectionTime);
                if (lValueOf6 == null) {
                    lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.nn(m, priorityPassSelectionTime, map));
                }
                osList6.k(lValueOf6.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void nn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(FastPassEntitlementResponseV6.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FastPassEntitlementResponseV6.class);
        while (it.hasNext()) {
            FastPassEntitlementResponseV6 fastPassEntitlementResponseV6 = (FastPassEntitlementResponseV6) it.next();
            if (!map.containsKey(fastPassEntitlementResponseV6)) {
                if ((fastPassEntitlementResponseV6 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassEntitlementResponseV6)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) fastPassEntitlementResponseV6;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(fastPassEntitlementResponseV6, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(fastPassEntitlementResponseV6, Long.valueOf(jCreateRow));
                Date currentDateTime = fastPassEntitlementResponseV6.getCurrentDateTime();
                if (currentDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, currentDateTime.getTime(), false);
                }
                W<FastPassStandardV2> standards = fastPassEntitlementResponseV6.getStandards();
                if (standards != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.f);
                    for (FastPassStandardV2 fastPassStandardV2 : standards) {
                        Long lValueOf = map.get(fastPassStandardV2);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy.mn(m, fastPassStandardV2, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
                W<FastPassNonStandardV3> nonStandards = fastPassEntitlementResponseV6.getNonStandards();
                if (nonStandards != null) {
                    OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.g);
                    for (FastPassNonStandardV3 fastPassNonStandardV3 : nonStandards) {
                        Long lValueOf2 = map.get(fastPassNonStandardV3);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardV3RealmProxy.rn(m, fastPassNonStandardV3, map));
                        }
                        osList2.k(lValueOf2.longValue());
                    }
                }
                W<PremierAccessContentV3> premierAccesses = fastPassEntitlementResponseV6.getPremierAccesses();
                if (premierAccesses != null) {
                    OsList osList3 = new OsList(tableN1.v(jCreateRow), aVar.h);
                    for (PremierAccessContentV3 premierAccessContentV3 : premierAccesses) {
                        Long lValueOf3 = map.get(premierAccessContentV3);
                        if (lValueOf3 == null) {
                            lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessContentV3RealmProxy.vn(m, premierAccessContentV3, map));
                        }
                        osList3.k(lValueOf3.longValue());
                    }
                }
                W<SbpAttractionSelectionTime> sbpAttractionsSelectionTime = fastPassEntitlementResponseV6.getSbpAttractionsSelectionTime();
                if (sbpAttractionsSelectionTime != null) {
                    OsList osList4 = new OsList(tableN1.v(jCreateRow), aVar.i);
                    for (SbpAttractionSelectionTime sbpAttractionSelectionTime : sbpAttractionsSelectionTime) {
                        Long lValueOf4 = map.get(sbpAttractionSelectionTime);
                        if (lValueOf4 == null) {
                            lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionSelectionTimeRealmProxy.pn(m, sbpAttractionSelectionTime, map));
                        }
                        osList4.k(lValueOf4.longValue());
                    }
                }
                W<PremierAccessSelectionTime> premierAccessesSelectionTime = fastPassEntitlementResponseV6.getPremierAccessesSelectionTime();
                if (premierAccessesSelectionTime != null) {
                    OsList osList5 = new OsList(tableN1.v(jCreateRow), aVar.j);
                    for (PremierAccessSelectionTime premierAccessSelectionTime : premierAccessesSelectionTime) {
                        Long lValueOf5 = map.get(premierAccessSelectionTime);
                        if (lValueOf5 == null) {
                            lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessSelectionTimeRealmProxy.ln(m, premierAccessSelectionTime, map));
                        }
                        osList5.k(lValueOf5.longValue());
                    }
                }
                W<PriorityPassSelectionTime> priorityPassesSelectionTime = fastPassEntitlementResponseV6.getPriorityPassesSelectionTime();
                if (priorityPassesSelectionTime != null) {
                    OsList osList6 = new OsList(tableN1.v(jCreateRow), aVar.k);
                    for (PriorityPassSelectionTime priorityPassSelectionTime : priorityPassesSelectionTime) {
                        Long lValueOf6 = map.get(priorityPassSelectionTime);
                        if (lValueOf6 == null) {
                            lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.nn(m, priorityPassSelectionTime, map));
                        }
                        osList6.k(lValueOf6.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long on(M m, FastPassEntitlementResponseV6 fastPassEntitlementResponseV6, Map<Z, Long> map) {
        if ((fastPassEntitlementResponseV6 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassEntitlementResponseV6)) {
            io.realm.internal.o oVar = (io.realm.internal.o) fastPassEntitlementResponseV6;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FastPassEntitlementResponseV6.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FastPassEntitlementResponseV6.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(fastPassEntitlementResponseV6, Long.valueOf(jCreateRow));
        Date currentDateTime = fastPassEntitlementResponseV6.getCurrentDateTime();
        if (currentDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, currentDateTime.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.f);
        W<FastPassStandardV2> standards = fastPassEntitlementResponseV6.getStandards();
        if (standards == null || standards.size() != osList.Y()) {
            osList.K();
            if (standards != null) {
                for (FastPassStandardV2 fastPassStandardV2 : standards) {
                    Long lValueOf = map.get(fastPassStandardV2);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy.on(m, fastPassStandardV2, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = standards.size();
            for (int i = 0; i < size; i++) {
                FastPassStandardV2 fastPassStandardV3 = standards.get(i);
                Long lValueOf2 = map.get(fastPassStandardV3);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy.on(m, fastPassStandardV3, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.g);
        W<FastPassNonStandardV3> nonStandards = fastPassEntitlementResponseV6.getNonStandards();
        if (nonStandards == null || nonStandards.size() != osList2.Y()) {
            osList2.K();
            if (nonStandards != null) {
                for (FastPassNonStandardV3 fastPassNonStandardV3 : nonStandards) {
                    Long lValueOf3 = map.get(fastPassNonStandardV3);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardV3RealmProxy.tn(m, fastPassNonStandardV3, map));
                    }
                    osList2.k(lValueOf3.longValue());
                }
            }
        } else {
            int size2 = nonStandards.size();
            for (int i2 = 0; i2 < size2; i2++) {
                FastPassNonStandardV3 fastPassNonStandardV4 = nonStandards.get(i2);
                Long lValueOf4 = map.get(fastPassNonStandardV4);
                if (lValueOf4 == null) {
                    lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardV3RealmProxy.tn(m, fastPassNonStandardV4, map));
                }
                osList2.V(i2, lValueOf4.longValue());
            }
        }
        OsList osList3 = new OsList(tableN1.v(jCreateRow), aVar.h);
        W<PremierAccessContentV3> premierAccesses = fastPassEntitlementResponseV6.getPremierAccesses();
        if (premierAccesses == null || premierAccesses.size() != osList3.Y()) {
            osList3.K();
            if (premierAccesses != null) {
                for (PremierAccessContentV3 premierAccessContentV3 : premierAccesses) {
                    Long lValueOf5 = map.get(premierAccessContentV3);
                    if (lValueOf5 == null) {
                        lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessContentV3RealmProxy.xn(m, premierAccessContentV3, map));
                    }
                    osList3.k(lValueOf5.longValue());
                }
            }
        } else {
            int size3 = premierAccesses.size();
            for (int i3 = 0; i3 < size3; i3++) {
                PremierAccessContentV3 premierAccessContentV4 = premierAccesses.get(i3);
                Long lValueOf6 = map.get(premierAccessContentV4);
                if (lValueOf6 == null) {
                    lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessContentV3RealmProxy.xn(m, premierAccessContentV4, map));
                }
                osList3.V(i3, lValueOf6.longValue());
            }
        }
        OsList osList4 = new OsList(tableN1.v(jCreateRow), aVar.i);
        W<SbpAttractionSelectionTime> sbpAttractionsSelectionTime = fastPassEntitlementResponseV6.getSbpAttractionsSelectionTime();
        if (sbpAttractionsSelectionTime == null || sbpAttractionsSelectionTime.size() != osList4.Y()) {
            osList4.K();
            if (sbpAttractionsSelectionTime != null) {
                for (SbpAttractionSelectionTime sbpAttractionSelectionTime : sbpAttractionsSelectionTime) {
                    Long lValueOf7 = map.get(sbpAttractionSelectionTime);
                    if (lValueOf7 == null) {
                        lValueOf7 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionSelectionTimeRealmProxy.rn(m, sbpAttractionSelectionTime, map));
                    }
                    osList4.k(lValueOf7.longValue());
                }
            }
        } else {
            int size4 = sbpAttractionsSelectionTime.size();
            for (int i4 = 0; i4 < size4; i4++) {
                SbpAttractionSelectionTime sbpAttractionSelectionTime2 = sbpAttractionsSelectionTime.get(i4);
                Long lValueOf8 = map.get(sbpAttractionSelectionTime2);
                if (lValueOf8 == null) {
                    lValueOf8 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionSelectionTimeRealmProxy.rn(m, sbpAttractionSelectionTime2, map));
                }
                osList4.V(i4, lValueOf8.longValue());
            }
        }
        OsList osList5 = new OsList(tableN1.v(jCreateRow), aVar.j);
        W<PremierAccessSelectionTime> premierAccessesSelectionTime = fastPassEntitlementResponseV6.getPremierAccessesSelectionTime();
        if (premierAccessesSelectionTime == null || premierAccessesSelectionTime.size() != osList5.Y()) {
            osList5.K();
            if (premierAccessesSelectionTime != null) {
                for (PremierAccessSelectionTime premierAccessSelectionTime : premierAccessesSelectionTime) {
                    Long lValueOf9 = map.get(premierAccessSelectionTime);
                    if (lValueOf9 == null) {
                        lValueOf9 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessSelectionTimeRealmProxy.nn(m, premierAccessSelectionTime, map));
                    }
                    osList5.k(lValueOf9.longValue());
                }
            }
        } else {
            int size5 = premierAccessesSelectionTime.size();
            for (int i9 = 0; i9 < size5; i9++) {
                PremierAccessSelectionTime premierAccessSelectionTime2 = premierAccessesSelectionTime.get(i9);
                Long lValueOf10 = map.get(premierAccessSelectionTime2);
                if (lValueOf10 == null) {
                    lValueOf10 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessSelectionTimeRealmProxy.nn(m, premierAccessSelectionTime2, map));
                }
                osList5.V(i9, lValueOf10.longValue());
            }
        }
        OsList osList6 = new OsList(tableN1.v(jCreateRow), aVar.k);
        W<PriorityPassSelectionTime> priorityPassesSelectionTime = fastPassEntitlementResponseV6.getPriorityPassesSelectionTime();
        if (priorityPassesSelectionTime == null || priorityPassesSelectionTime.size() != osList6.Y()) {
            osList6.K();
            if (priorityPassesSelectionTime != null) {
                for (PriorityPassSelectionTime priorityPassSelectionTime : priorityPassesSelectionTime) {
                    Long lValueOf11 = map.get(priorityPassSelectionTime);
                    if (lValueOf11 == null) {
                        lValueOf11 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.pn(m, priorityPassSelectionTime, map));
                    }
                    osList6.k(lValueOf11.longValue());
                }
            }
        } else {
            int size6 = priorityPassesSelectionTime.size();
            for (int i10 = 0; i10 < size6; i10++) {
                PriorityPassSelectionTime priorityPassSelectionTime2 = priorityPassesSelectionTime.get(i10);
                Long lValueOf12 = map.get(priorityPassSelectionTime2);
                if (lValueOf12 == null) {
                    lValueOf12 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.pn(m, priorityPassSelectionTime2, map));
                }
                osList6.V(i10, lValueOf12.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void pn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        long j;
        Table tableN1 = m.n1(FastPassEntitlementResponseV6.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FastPassEntitlementResponseV6.class);
        while (it.hasNext()) {
            FastPassEntitlementResponseV6 fastPassEntitlementResponseV6 = (FastPassEntitlementResponseV6) it.next();
            if (!map.containsKey(fastPassEntitlementResponseV6)) {
                if ((fastPassEntitlementResponseV6 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassEntitlementResponseV6)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) fastPassEntitlementResponseV6;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(fastPassEntitlementResponseV6, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(fastPassEntitlementResponseV6, Long.valueOf(jCreateRow));
                Date currentDateTime = fastPassEntitlementResponseV6.getCurrentDateTime();
                if (currentDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, currentDateTime.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.f);
                W<FastPassStandardV2> standards = fastPassEntitlementResponseV6.getStandards();
                if (standards == null || standards.size() != osList.Y()) {
                    osList.K();
                    if (standards != null) {
                        for (FastPassStandardV2 fastPassStandardV2 : standards) {
                            Long lValueOf = map.get(fastPassStandardV2);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy.on(m, fastPassStandardV2, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int i = 0;
                    for (int size = standards.size(); i < size; size = size) {
                        FastPassStandardV2 fastPassStandardV3 = standards.get(i);
                        Long lValueOf2 = map.get(fastPassStandardV3);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxy.on(m, fastPassStandardV3, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                        i++;
                    }
                }
                OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.g);
                W<FastPassNonStandardV3> nonStandards = fastPassEntitlementResponseV6.getNonStandards();
                if (nonStandards == null || nonStandards.size() != osList2.Y()) {
                    j = nativePtr;
                    osList2.K();
                    if (nonStandards != null) {
                        for (FastPassNonStandardV3 fastPassNonStandardV3 : nonStandards) {
                            Long lValueOf3 = map.get(fastPassNonStandardV3);
                            if (lValueOf3 == null) {
                                lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardV3RealmProxy.tn(m, fastPassNonStandardV3, map));
                            }
                            osList2.k(lValueOf3.longValue());
                        }
                    }
                } else {
                    int size2 = nonStandards.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        FastPassNonStandardV3 fastPassNonStandardV4 = nonStandards.get(i2);
                        Long lValueOf4 = map.get(fastPassNonStandardV4);
                        if (lValueOf4 == null) {
                            lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardV3RealmProxy.tn(m, fastPassNonStandardV4, map));
                        }
                        osList2.V(i2, lValueOf4.longValue());
                        i2++;
                        size2 = size2;
                        nativePtr = nativePtr;
                    }
                    j = nativePtr;
                }
                OsList osList3 = new OsList(tableN1.v(jCreateRow), aVar.h);
                W<PremierAccessContentV3> premierAccesses = fastPassEntitlementResponseV6.getPremierAccesses();
                if (premierAccesses == null || premierAccesses.size() != osList3.Y()) {
                    osList3.K();
                    if (premierAccesses != null) {
                        for (PremierAccessContentV3 premierAccessContentV3 : premierAccesses) {
                            Long lValueOf5 = map.get(premierAccessContentV3);
                            if (lValueOf5 == null) {
                                lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessContentV3RealmProxy.xn(m, premierAccessContentV3, map));
                            }
                            osList3.k(lValueOf5.longValue());
                        }
                    }
                } else {
                    int size3 = premierAccesses.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        PremierAccessContentV3 premierAccessContentV4 = premierAccesses.get(i3);
                        Long lValueOf6 = map.get(premierAccessContentV4);
                        if (lValueOf6 == null) {
                            lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessContentV3RealmProxy.xn(m, premierAccessContentV4, map));
                        }
                        osList3.V(i3, lValueOf6.longValue());
                        i3++;
                        size3 = size3;
                        premierAccesses = premierAccesses;
                    }
                }
                OsList osList4 = new OsList(tableN1.v(jCreateRow), aVar.i);
                W<SbpAttractionSelectionTime> sbpAttractionsSelectionTime = fastPassEntitlementResponseV6.getSbpAttractionsSelectionTime();
                if (sbpAttractionsSelectionTime == null || sbpAttractionsSelectionTime.size() != osList4.Y()) {
                    osList4.K();
                    if (sbpAttractionsSelectionTime != null) {
                        for (SbpAttractionSelectionTime sbpAttractionSelectionTime : sbpAttractionsSelectionTime) {
                            Long lValueOf7 = map.get(sbpAttractionSelectionTime);
                            if (lValueOf7 == null) {
                                lValueOf7 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionSelectionTimeRealmProxy.rn(m, sbpAttractionSelectionTime, map));
                            }
                            osList4.k(lValueOf7.longValue());
                        }
                    }
                } else {
                    int size4 = sbpAttractionsSelectionTime.size();
                    int i4 = 0;
                    while (i4 < size4) {
                        SbpAttractionSelectionTime sbpAttractionSelectionTime2 = sbpAttractionsSelectionTime.get(i4);
                        Long lValueOf8 = map.get(sbpAttractionSelectionTime2);
                        if (lValueOf8 == null) {
                            lValueOf8 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionSelectionTimeRealmProxy.rn(m, sbpAttractionSelectionTime2, map));
                        }
                        osList4.V(i4, lValueOf8.longValue());
                        i4++;
                        size4 = size4;
                        sbpAttractionsSelectionTime = sbpAttractionsSelectionTime;
                    }
                }
                OsList osList5 = new OsList(tableN1.v(jCreateRow), aVar.j);
                W<PremierAccessSelectionTime> premierAccessesSelectionTime = fastPassEntitlementResponseV6.getPremierAccessesSelectionTime();
                if (premierAccessesSelectionTime == null || premierAccessesSelectionTime.size() != osList5.Y()) {
                    osList5.K();
                    if (premierAccessesSelectionTime != null) {
                        for (PremierAccessSelectionTime premierAccessSelectionTime : premierAccessesSelectionTime) {
                            Long lValueOf9 = map.get(premierAccessSelectionTime);
                            if (lValueOf9 == null) {
                                lValueOf9 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessSelectionTimeRealmProxy.nn(m, premierAccessSelectionTime, map));
                            }
                            osList5.k(lValueOf9.longValue());
                        }
                    }
                } else {
                    int size5 = premierAccessesSelectionTime.size();
                    int i9 = 0;
                    while (i9 < size5) {
                        PremierAccessSelectionTime premierAccessSelectionTime2 = premierAccessesSelectionTime.get(i9);
                        Long lValueOf10 = map.get(premierAccessSelectionTime2);
                        if (lValueOf10 == null) {
                            lValueOf10 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessSelectionTimeRealmProxy.nn(m, premierAccessSelectionTime2, map));
                        }
                        osList5.V(i9, lValueOf10.longValue());
                        i9++;
                        size5 = size5;
                        premierAccessesSelectionTime = premierAccessesSelectionTime;
                    }
                }
                OsList osList6 = new OsList(tableN1.v(jCreateRow), aVar.k);
                W<PriorityPassSelectionTime> priorityPassesSelectionTime = fastPassEntitlementResponseV6.getPriorityPassesSelectionTime();
                if (priorityPassesSelectionTime == null || priorityPassesSelectionTime.size() != osList6.Y()) {
                    osList6.K();
                    if (priorityPassesSelectionTime != null) {
                        for (PriorityPassSelectionTime priorityPassSelectionTime : priorityPassesSelectionTime) {
                            Long lValueOf11 = map.get(priorityPassSelectionTime);
                            if (lValueOf11 == null) {
                                lValueOf11 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.pn(m, priorityPassSelectionTime, map));
                            }
                            osList6.k(lValueOf11.longValue());
                        }
                    }
                } else {
                    int size6 = priorityPassesSelectionTime.size();
                    for (int i10 = 0; i10 < size6; i10++) {
                        PriorityPassSelectionTime priorityPassSelectionTime2 = priorityPassesSelectionTime.get(i10);
                        Long lValueOf12 = map.get(priorityPassSelectionTime2);
                        if (lValueOf12 == null) {
                            lValueOf12 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassSelectionTimeRealmProxy.pn(m, priorityPassSelectionTime2, map));
                        }
                        osList6.V(i10, lValueOf12.longValue());
                    }
                }
                nativePtr = j;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_FastPassEntitlementResponseV6RealmProxy qn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(FastPassEntitlementResponseV6.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_FastPassEntitlementResponseV6RealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_fastpassentitlementresponsev6realmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_FastPassEntitlementResponseV6RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_fastpassentitlementresponsev6realmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassEntitlementResponseV6, io.realm.InterfaceC1631y0
    /* JADX INFO: renamed from: Bi */
    public W<PremierAccessContentV3> getPremierAccesses() {
        this.i.e().i();
        W<PremierAccessContentV3> w = this.l;
        if (w != null) {
            return w;
        }
        W<PremierAccessContentV3> w2 = new W<>(PremierAccessContentV3.class, this.i.f().G(this.h.h), this.i.e());
        this.l = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassEntitlementResponseV6, io.realm.InterfaceC1631y0
    public void C9(Date date) {
        if (!this.i.g()) {
            this.i.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'currentDateTime' to null.");
            }
            this.i.f().t(this.h.e, date);
            return;
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'currentDateTime' to null.");
            }
            qVarF.b().J(this.h.e, qVarF.T(), date, true);
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.i != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.h = (a) dVar.c();
        J<FastPassEntitlementResponseV6> j = new J<>(this);
        this.i = j;
        j.m(dVar.e());
        this.i.n(dVar.f());
        this.i.j(dVar.b());
        this.i.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassEntitlementResponseV6, io.realm.InterfaceC1631y0
    /* JADX INFO: renamed from: Lm */
    public W<FastPassNonStandardV3> getNonStandards() {
        this.i.e().i();
        W<FastPassNonStandardV3> w = this.k;
        if (w != null) {
            return w;
        }
        W<FastPassNonStandardV3> w2 = new W<>(FastPassNonStandardV3.class, this.i.f().G(this.h.g), this.i.e());
        this.k = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassEntitlementResponseV6, io.realm.InterfaceC1631y0
    /* JADX INFO: renamed from: Pl */
    public W<SbpAttractionSelectionTime> getSbpAttractionsSelectionTime() {
        this.i.e().i();
        W<SbpAttractionSelectionTime> w = this.m;
        if (w != null) {
            return w;
        }
        W<SbpAttractionSelectionTime> w2 = new W<>(SbpAttractionSelectionTime.class, this.i.f().G(this.h.i), this.i.e());
        this.m = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassEntitlementResponseV6, io.realm.InterfaceC1631y0
    public void Td(W<PriorityPassSelectionTime> w) {
        int i = 0;
        if (this.i.g()) {
            if (!this.i.c() || this.i.d().contains("priorityPassesSelectionTime")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.i.e();
                W<PriorityPassSelectionTime> w2 = new W<>();
                for (PriorityPassSelectionTime priorityPassSelectionTime : w) {
                    if (priorityPassSelectionTime == null || AbstractC1490c0.Wm(priorityPassSelectionTime)) {
                        w2.add(priorityPassSelectionTime);
                    } else {
                        w2.add((PriorityPassSelectionTime) m.Z0(priorityPassSelectionTime, new EnumC1610u[0]));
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
                Z z = (PriorityPassSelectionTime) w.get(i);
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
            Z z2 = (PriorityPassSelectionTime) w.get(i);
            this.i.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassEntitlementResponseV6, io.realm.InterfaceC1631y0
    /* JADX INFO: renamed from: V7 */
    public Date getCurrentDateTime() {
        this.i.e().i();
        return this.i.f().H(this.h.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassEntitlementResponseV6, io.realm.InterfaceC1631y0
    public void We(W<FastPassNonStandardV3> w) {
        int i = 0;
        if (this.i.g()) {
            if (!this.i.c() || this.i.d().contains("nonStandards")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.i.e();
                W<FastPassNonStandardV3> w2 = new W<>();
                for (FastPassNonStandardV3 fastPassNonStandardV3 : w) {
                    if (fastPassNonStandardV3 == null || AbstractC1490c0.Wm(fastPassNonStandardV3)) {
                        w2.add(fastPassNonStandardV3);
                    } else {
                        w2.add((FastPassNonStandardV3) m.Z0(fastPassNonStandardV3, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.i.e().i();
        OsList osListG = this.i.f().G(this.h.g);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (FastPassNonStandardV3) w.get(i);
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
            Z z2 = (FastPassNonStandardV3) w.get(i);
            this.i.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassEntitlementResponseV6, io.realm.InterfaceC1631y0
    public void la(W<PremierAccessSelectionTime> w) {
        int i = 0;
        if (this.i.g()) {
            if (!this.i.c() || this.i.d().contains("premierAccessesSelectionTime")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.i.e();
                W<PremierAccessSelectionTime> w2 = new W<>();
                for (PremierAccessSelectionTime premierAccessSelectionTime : w) {
                    if (premierAccessSelectionTime == null || AbstractC1490c0.Wm(premierAccessSelectionTime)) {
                        w2.add(premierAccessSelectionTime);
                    } else {
                        w2.add((PremierAccessSelectionTime) m.Z0(premierAccessSelectionTime, new EnumC1610u[0]));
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
                Z z = (PremierAccessSelectionTime) w.get(i);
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
            Z z2 = (PremierAccessSelectionTime) w.get(i);
            this.i.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassEntitlementResponseV6, io.realm.InterfaceC1631y0
    /* JADX INFO: renamed from: q8 */
    public W<PremierAccessSelectionTime> getPremierAccessesSelectionTime() {
        this.i.e().i();
        W<PremierAccessSelectionTime> w = this.n;
        if (w != null) {
            return w;
        }
        W<PremierAccessSelectionTime> w2 = new W<>(PremierAccessSelectionTime.class, this.i.f().G(this.h.j), this.i.e());
        this.n = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassEntitlementResponseV6, io.realm.InterfaceC1631y0
    /* JADX INFO: renamed from: q9 */
    public W<PriorityPassSelectionTime> getPriorityPassesSelectionTime() {
        this.i.e().i();
        W<PriorityPassSelectionTime> w = this.o;
        if (w != null) {
            return w;
        }
        W<PriorityPassSelectionTime> w2 = new W<>(PriorityPassSelectionTime.class, this.i.f().G(this.h.k), this.i.e());
        this.o = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassEntitlementResponseV6, io.realm.InterfaceC1631y0
    public void rd(W<PremierAccessContentV3> w) {
        int i = 0;
        if (this.i.g()) {
            if (!this.i.c() || this.i.d().contains("premierAccesses")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.i.e();
                W<PremierAccessContentV3> w2 = new W<>();
                for (PremierAccessContentV3 premierAccessContentV3 : w) {
                    if (premierAccessContentV3 == null || AbstractC1490c0.Wm(premierAccessContentV3)) {
                        w2.add(premierAccessContentV3);
                    } else {
                        w2.add((PremierAccessContentV3) m.Z0(premierAccessContentV3, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.i.e().i();
        OsList osListG = this.i.f().G(this.h.h);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (PremierAccessContentV3) w.get(i);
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
            Z z2 = (PremierAccessContentV3) w.get(i);
            this.i.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassEntitlementResponseV6, io.realm.InterfaceC1631y0
    /* JADX INFO: renamed from: re */
    public W<FastPassStandardV2> getStandards() {
        this.i.e().i();
        W<FastPassStandardV2> w = this.j;
        if (w != null) {
            return w;
        }
        W<FastPassStandardV2> w2 = new W<>(FastPassStandardV2.class, this.i.f().G(this.h.f), this.i.e());
        this.j = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassEntitlementResponseV6, io.realm.InterfaceC1631y0
    public void u8(W<FastPassStandardV2> w) {
        int i = 0;
        if (this.i.g()) {
            if (!this.i.c() || this.i.d().contains("standards")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.i.e();
                W<FastPassStandardV2> w2 = new W<>();
                for (FastPassStandardV2 fastPassStandardV2 : w) {
                    if (fastPassStandardV2 == null || AbstractC1490c0.Wm(fastPassStandardV2)) {
                        w2.add(fastPassStandardV2);
                    } else {
                        w2.add((FastPassStandardV2) m.Z0(fastPassStandardV2, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.i.e().i();
        OsList osListG = this.i.f().G(this.h.f);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (FastPassStandardV2) w.get(i);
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
            Z z2 = (FastPassStandardV2) w.get(i);
            this.i.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.i;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassEntitlementResponseV6, io.realm.InterfaceC1631y0
    public void y9(W<SbpAttractionSelectionTime> w) {
        int i = 0;
        if (this.i.g()) {
            if (!this.i.c() || this.i.d().contains("sbpAttractionsSelectionTime")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.i.e();
                W<SbpAttractionSelectionTime> w2 = new W<>();
                for (SbpAttractionSelectionTime sbpAttractionSelectionTime : w) {
                    if (sbpAttractionSelectionTime == null || AbstractC1490c0.Wm(sbpAttractionSelectionTime)) {
                        w2.add(sbpAttractionSelectionTime);
                    } else {
                        w2.add((SbpAttractionSelectionTime) m.Z0(sbpAttractionSelectionTime, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.i.e().i();
        OsList osListG = this.i.f().G(this.h.i);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (SbpAttractionSelectionTime) w.get(i);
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
            Z z2 = (SbpAttractionSelectionTime) w.get(i);
            this.i.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }
}
