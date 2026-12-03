package io.realm;

import io.realm.internal.OsObject;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Table;
import io.realm.internal.objectstore.OsObjectBuilder;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ApplicationGeneralMasterResponseV8;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2;
import jp.tokyodisneyresort.portalapp.domain.data.MeasureMasterV4;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterV3;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassMaster;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassMaster;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationGeneralMasterResponseV8RealmProxy extends ApplicationGeneralMasterResponseV8 implements io.realm.internal.o, InterfaceC1581o0 {
    private static final OsObjectSchemaInfo h = in();
    private a f;
    private J<ApplicationGeneralMasterResponseV8> g;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;

        a(OsSchemaInfo osSchemaInfo) {
            super(5);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("ApplicationGeneralMasterResponseV8");
            this.e = a("standbyPass", "standbyPass", osObjectSchemaInfoB);
            this.f = a("measure", "measure", osObjectSchemaInfoB);
            this.g = a("entryRequest", "entryRequest", osObjectSchemaInfoB);
            this.h = a("premierAccess", "premierAccess", osObjectSchemaInfoB);
            this.i = a("priorityPass", "priorityPass", osObjectSchemaInfoB);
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
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationGeneralMasterResponseV8RealmProxy() {
        this.g.k();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005a  */
    /* JADX WARN: Code duplicated, block: B:17:0x005e  */
    /* JADX WARN: Code duplicated, block: B:19:0x0066  */
    /* JADX WARN: Code duplicated, block: B:20:0x006a  */
    /* JADX WARN: Code duplicated, block: B:23:0x0084  */
    /* JADX WARN: Code duplicated, block: B:24:0x0088  */
    /* JADX WARN: Code duplicated, block: B:26:0x0090  */
    /* JADX WARN: Code duplicated, block: B:27:0x0094  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:34:0x00be  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e8  */
    public static ApplicationGeneralMasterResponseV8 en(M m, a aVar, ApplicationGeneralMasterResponseV8 applicationGeneralMasterResponseV8, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Set<EnumC1610u> set2;
        Map map2;
        MeasureMasterV4 measure;
        MeasureMasterV4 measureMasterV4;
        EntryRequestMasterV2 entryRequest;
        EntryRequestMasterV2 entryRequestMasterV2;
        PremierAccessMasterV3 premierAccess;
        PremierAccessMasterV3 premierAccessMasterV3;
        PriorityPassMaster priorityPass;
        PriorityPassMaster priorityPassMaster;
        io.realm.internal.o oVar = map.get(applicationGeneralMasterResponseV8);
        if (oVar != null) {
            return (ApplicationGeneralMasterResponseV8) oVar;
        }
        jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationGeneralMasterResponseV8RealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationgeneralmasterresponsev8realmproxyOn = on(m, new OsObjectBuilder(m.n1(ApplicationGeneralMasterResponseV8.class), set).o1());
        map.put(applicationGeneralMasterResponseV8, jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationgeneralmasterresponsev8realmproxyOn);
        StandbyPassMaster standbyPass = applicationGeneralMasterResponseV8.getStandbyPass();
        if (standbyPass != null) {
            StandbyPassMaster standbyPassMaster = (StandbyPassMaster) map.get(standbyPass);
            if (standbyPassMaster != null) {
                jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationgeneralmasterresponsev8realmproxyOn.mg(standbyPassMaster);
            } else {
                m2 = m;
                z2 = z;
                Map map3 = map;
                set2 = set;
                jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationgeneralmasterresponsev8realmproxyOn.mg(jp_tokyodisneyresort_portalapp_domain_data_StandbyPassMasterRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_StandbyPassMasterRealmProxy.a) m.Y().h(StandbyPassMaster.class), standbyPass, z2, map3, set2));
                map2 = map3;
            }
            measure = applicationGeneralMasterResponseV8.getMeasure();
            if (measure == null) {
                jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationgeneralmasterresponsev8realmproxyOn.Da(null);
            } else {
                measureMasterV4 = (MeasureMasterV4) map2.get(measure);
                if (measureMasterV4 != null) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationgeneralmasterresponsev8realmproxyOn.Da(measureMasterV4);
                } else {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationgeneralmasterresponsev8realmproxyOn.Da(jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterV4RealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterV4RealmProxy.a) m2.Y().h(MeasureMasterV4.class), measure, z2, map2, set2));
                }
            }
            entryRequest = applicationGeneralMasterResponseV8.getEntryRequest();
            if (entryRequest == null) {
                jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationgeneralmasterresponsev8realmproxyOn.Nj(null);
            } else {
                entryRequestMasterV2 = (EntryRequestMasterV2) map2.get(entryRequest);
                if (entryRequestMasterV2 != null) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationgeneralmasterresponsev8realmproxyOn.Nj(entryRequestMasterV2);
                } else {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationgeneralmasterresponsev8realmproxyOn.Nj(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestMasterV2RealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_EntryRequestMasterV2RealmProxy.a) m2.Y().h(EntryRequestMasterV2.class), entryRequest, z2, map2, set2));
                }
            }
            premierAccess = applicationGeneralMasterResponseV8.getPremierAccess();
            if (premierAccess == null) {
                jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationgeneralmasterresponsev8realmproxyOn.ob(null);
            } else {
                premierAccessMasterV3 = (PremierAccessMasterV3) map2.get(premierAccess);
                if (premierAccessMasterV3 != null) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationgeneralmasterresponsev8realmproxyOn.ob(premierAccessMasterV3);
                } else {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationgeneralmasterresponsev8realmproxyOn.ob(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterV3RealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterV3RealmProxy.a) m2.Y().h(PremierAccessMasterV3.class), premierAccess, z2, map2, set2));
                }
            }
            priorityPass = applicationGeneralMasterResponseV8.getPriorityPass();
            if (priorityPass == null) {
                jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationgeneralmasterresponsev8realmproxyOn.ji(null);
                return jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationgeneralmasterresponsev8realmproxyOn;
            }
            priorityPassMaster = (PriorityPassMaster) map2.get(priorityPass);
            if (priorityPassMaster != null) {
                jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationgeneralmasterresponsev8realmproxyOn.ji(priorityPassMaster);
                return jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationgeneralmasterresponsev8realmproxyOn;
            }
            jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationgeneralmasterresponsev8realmproxyOn.ji(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterRealmProxy.a) m2.Y().h(PriorityPassMaster.class), priorityPass, z2, map2, set2));
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationgeneralmasterresponsev8realmproxyOn;
        }
        jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationgeneralmasterresponsev8realmproxyOn.mg(null);
        m2 = m;
        z2 = z;
        map2 = map;
        set2 = set;
        measure = applicationGeneralMasterResponseV8.getMeasure();
        if (measure == null) {
            jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationgeneralmasterresponsev8realmproxyOn.Da(null);
        } else {
            measureMasterV4 = (MeasureMasterV4) map2.get(measure);
            if (measureMasterV4 != null) {
                jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationgeneralmasterresponsev8realmproxyOn.Da(measureMasterV4);
            } else {
                jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationgeneralmasterresponsev8realmproxyOn.Da(jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterV4RealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterV4RealmProxy.a) m2.Y().h(MeasureMasterV4.class), measure, z2, map2, set2));
            }
        }
        entryRequest = applicationGeneralMasterResponseV8.getEntryRequest();
        if (entryRequest == null) {
            jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationgeneralmasterresponsev8realmproxyOn.Nj(null);
        } else {
            entryRequestMasterV2 = (EntryRequestMasterV2) map2.get(entryRequest);
            if (entryRequestMasterV2 != null) {
                jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationgeneralmasterresponsev8realmproxyOn.Nj(entryRequestMasterV2);
            } else {
                jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationgeneralmasterresponsev8realmproxyOn.Nj(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestMasterV2RealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_EntryRequestMasterV2RealmProxy.a) m2.Y().h(EntryRequestMasterV2.class), entryRequest, z2, map2, set2));
            }
        }
        premierAccess = applicationGeneralMasterResponseV8.getPremierAccess();
        if (premierAccess == null) {
            jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationgeneralmasterresponsev8realmproxyOn.ob(null);
        } else {
            premierAccessMasterV3 = (PremierAccessMasterV3) map2.get(premierAccess);
            if (premierAccessMasterV3 != null) {
                jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationgeneralmasterresponsev8realmproxyOn.ob(premierAccessMasterV3);
            } else {
                jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationgeneralmasterresponsev8realmproxyOn.ob(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterV3RealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterV3RealmProxy.a) m2.Y().h(PremierAccessMasterV3.class), premierAccess, z2, map2, set2));
            }
        }
        priorityPass = applicationGeneralMasterResponseV8.getPriorityPass();
        if (priorityPass == null) {
            jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationgeneralmasterresponsev8realmproxyOn.ji(null);
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationgeneralmasterresponsev8realmproxyOn;
        }
        priorityPassMaster = (PriorityPassMaster) map2.get(priorityPass);
        if (priorityPassMaster != null) {
            jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationgeneralmasterresponsev8realmproxyOn.ji(priorityPassMaster);
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationgeneralmasterresponsev8realmproxyOn;
        }
        jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationgeneralmasterresponsev8realmproxyOn.ji(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterRealmProxy.a) m2.Y().h(PriorityPassMaster.class), priorityPass, z2, map2, set2));
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationgeneralmasterresponsev8realmproxyOn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ApplicationGeneralMasterResponseV8 fn(M m, a aVar, ApplicationGeneralMasterResponseV8 applicationGeneralMasterResponseV8, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((applicationGeneralMasterResponseV8 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(applicationGeneralMasterResponseV8)) {
            io.realm.internal.o oVar = (io.realm.internal.o) applicationGeneralMasterResponseV8;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return applicationGeneralMasterResponseV8;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(applicationGeneralMasterResponseV8);
        return z2 != null ? (ApplicationGeneralMasterResponseV8) z2 : en(m, aVar, applicationGeneralMasterResponseV8, z, map, set);
    }

    public static a gn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ApplicationGeneralMasterResponseV8 hn(ApplicationGeneralMasterResponseV8 applicationGeneralMasterResponseV8, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        ApplicationGeneralMasterResponseV8 applicationGeneralMasterResponseV9;
        if (i > i2 || applicationGeneralMasterResponseV8 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(applicationGeneralMasterResponseV8);
        if (aVar == null) {
            applicationGeneralMasterResponseV9 = new ApplicationGeneralMasterResponseV8();
            map.put(applicationGeneralMasterResponseV8, new io.realm.internal.o.a<>(i, applicationGeneralMasterResponseV9));
        } else {
            if (i >= aVar.a) {
                return (ApplicationGeneralMasterResponseV8) aVar.b;
            }
            ApplicationGeneralMasterResponseV8 applicationGeneralMasterResponseV10 = (ApplicationGeneralMasterResponseV8) aVar.b;
            aVar.a = i;
            applicationGeneralMasterResponseV9 = applicationGeneralMasterResponseV10;
        }
        int i3 = i + 1;
        applicationGeneralMasterResponseV9.mg(jp_tokyodisneyresort_portalapp_domain_data_StandbyPassMasterRealmProxy.dn(applicationGeneralMasterResponseV8.getStandbyPass(), i3, i2, map));
        applicationGeneralMasterResponseV9.Da(jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterV4RealmProxy.dn(applicationGeneralMasterResponseV8.getMeasure(), i3, i2, map));
        applicationGeneralMasterResponseV9.Nj(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestMasterV2RealmProxy.en(applicationGeneralMasterResponseV8.getEntryRequest(), i3, i2, map));
        applicationGeneralMasterResponseV9.ob(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterV3RealmProxy.dn(applicationGeneralMasterResponseV8.getPremierAccess(), i3, i2, map));
        applicationGeneralMasterResponseV9.ji(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterRealmProxy.dn(applicationGeneralMasterResponseV8.getPriorityPass(), i3, i2, map));
        return applicationGeneralMasterResponseV9;
    }

    private static OsObjectSchemaInfo in() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "ApplicationGeneralMasterResponseV8", false, 5, 0);
        RealmFieldType realmFieldType = RealmFieldType.OBJECT;
        bVar.a("", "standbyPass", realmFieldType, "StandbyPassMaster");
        bVar.a("", "measure", realmFieldType, "MeasureMasterV4");
        bVar.a("", "entryRequest", realmFieldType, "EntryRequestMasterV2");
        bVar.a("", "premierAccess", realmFieldType, "PremierAccessMasterV3");
        bVar.a("", "priorityPass", realmFieldType, "PriorityPassMaster");
        return bVar.d();
    }

    public static OsObjectSchemaInfo jn() {
        return h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long kn(M m, ApplicationGeneralMasterResponseV8 applicationGeneralMasterResponseV8, Map<Z, Long> map) {
        if ((applicationGeneralMasterResponseV8 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(applicationGeneralMasterResponseV8)) {
            io.realm.internal.o oVar = (io.realm.internal.o) applicationGeneralMasterResponseV8;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(ApplicationGeneralMasterResponseV8.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ApplicationGeneralMasterResponseV8.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(applicationGeneralMasterResponseV8, Long.valueOf(jCreateRow));
        StandbyPassMaster standbyPass = applicationGeneralMasterResponseV8.getStandbyPass();
        if (standbyPass != null) {
            Long lValueOf = map.get(standbyPass);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_StandbyPassMasterRealmProxy.gn(m, standbyPass, map));
            }
            Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
        }
        MeasureMasterV4 measure = applicationGeneralMasterResponseV8.getMeasure();
        if (measure != null) {
            Long lValueOf2 = map.get(measure);
            if (lValueOf2 == null) {
                lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterV4RealmProxy.gn(m, measure, map));
            }
            Table.nativeSetLink(nativePtr, aVar.f, jCreateRow, lValueOf2.longValue(), false);
        }
        EntryRequestMasterV2 entryRequest = applicationGeneralMasterResponseV8.getEntryRequest();
        if (entryRequest != null) {
            Long lValueOf3 = map.get(entryRequest);
            if (lValueOf3 == null) {
                lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestMasterV2RealmProxy.hn(m, entryRequest, map));
            }
            Table.nativeSetLink(nativePtr, aVar.g, jCreateRow, lValueOf3.longValue(), false);
        }
        PremierAccessMasterV3 premierAccess = applicationGeneralMasterResponseV8.getPremierAccess();
        if (premierAccess != null) {
            Long lValueOf4 = map.get(premierAccess);
            if (lValueOf4 == null) {
                lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterV3RealmProxy.gn(m, premierAccess, map));
            }
            Table.nativeSetLink(nativePtr, aVar.h, jCreateRow, lValueOf4.longValue(), false);
        }
        PriorityPassMaster priorityPass = applicationGeneralMasterResponseV8.getPriorityPass();
        if (priorityPass != null) {
            Long lValueOf5 = map.get(priorityPass);
            if (lValueOf5 == null) {
                lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterRealmProxy.gn(m, priorityPass, map));
            }
            Table.nativeSetLink(nativePtr, aVar.i, jCreateRow, lValueOf5.longValue(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ln(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(ApplicationGeneralMasterResponseV8.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ApplicationGeneralMasterResponseV8.class);
        while (it.hasNext()) {
            ApplicationGeneralMasterResponseV8 applicationGeneralMasterResponseV8 = (ApplicationGeneralMasterResponseV8) it.next();
            if (!map.containsKey(applicationGeneralMasterResponseV8)) {
                if ((applicationGeneralMasterResponseV8 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(applicationGeneralMasterResponseV8)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) applicationGeneralMasterResponseV8;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(applicationGeneralMasterResponseV8, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(applicationGeneralMasterResponseV8, Long.valueOf(jCreateRow));
                StandbyPassMaster standbyPass = applicationGeneralMasterResponseV8.getStandbyPass();
                if (standbyPass != null) {
                    Long lValueOf = map.get(standbyPass);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_StandbyPassMasterRealmProxy.gn(m, standbyPass, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
                }
                MeasureMasterV4 measure = applicationGeneralMasterResponseV8.getMeasure();
                if (measure != null) {
                    Long lValueOf2 = map.get(measure);
                    if (lValueOf2 == null) {
                        lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterV4RealmProxy.gn(m, measure, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.f, jCreateRow, lValueOf2.longValue(), false);
                }
                EntryRequestMasterV2 entryRequest = applicationGeneralMasterResponseV8.getEntryRequest();
                if (entryRequest != null) {
                    Long lValueOf3 = map.get(entryRequest);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestMasterV2RealmProxy.hn(m, entryRequest, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.g, jCreateRow, lValueOf3.longValue(), false);
                }
                PremierAccessMasterV3 premierAccess = applicationGeneralMasterResponseV8.getPremierAccess();
                if (premierAccess != null) {
                    Long lValueOf4 = map.get(premierAccess);
                    if (lValueOf4 == null) {
                        lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterV3RealmProxy.gn(m, premierAccess, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.h, jCreateRow, lValueOf4.longValue(), false);
                }
                PriorityPassMaster priorityPass = applicationGeneralMasterResponseV8.getPriorityPass();
                if (priorityPass != null) {
                    Long lValueOf5 = map.get(priorityPass);
                    if (lValueOf5 == null) {
                        lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterRealmProxy.gn(m, priorityPass, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.i, jCreateRow, lValueOf5.longValue(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long mn(M m, ApplicationGeneralMasterResponseV8 applicationGeneralMasterResponseV8, Map<Z, Long> map) {
        if ((applicationGeneralMasterResponseV8 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(applicationGeneralMasterResponseV8)) {
            io.realm.internal.o oVar = (io.realm.internal.o) applicationGeneralMasterResponseV8;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(ApplicationGeneralMasterResponseV8.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ApplicationGeneralMasterResponseV8.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(applicationGeneralMasterResponseV8, Long.valueOf(jCreateRow));
        StandbyPassMaster standbyPass = applicationGeneralMasterResponseV8.getStandbyPass();
        if (standbyPass != null) {
            Long lValueOf = map.get(standbyPass);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_StandbyPassMasterRealmProxy.in(m, standbyPass, map));
            }
            Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
        } else {
            Table.nativeNullifyLink(nativePtr, aVar.e, jCreateRow);
        }
        MeasureMasterV4 measure = applicationGeneralMasterResponseV8.getMeasure();
        if (measure != null) {
            Long lValueOf2 = map.get(measure);
            if (lValueOf2 == null) {
                lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterV4RealmProxy.in(m, measure, map));
            }
            Table.nativeSetLink(nativePtr, aVar.f, jCreateRow, lValueOf2.longValue(), false);
        } else {
            Table.nativeNullifyLink(nativePtr, aVar.f, jCreateRow);
        }
        EntryRequestMasterV2 entryRequest = applicationGeneralMasterResponseV8.getEntryRequest();
        if (entryRequest != null) {
            Long lValueOf3 = map.get(entryRequest);
            if (lValueOf3 == null) {
                lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestMasterV2RealmProxy.jn(m, entryRequest, map));
            }
            Table.nativeSetLink(nativePtr, aVar.g, jCreateRow, lValueOf3.longValue(), false);
        } else {
            Table.nativeNullifyLink(nativePtr, aVar.g, jCreateRow);
        }
        PremierAccessMasterV3 premierAccess = applicationGeneralMasterResponseV8.getPremierAccess();
        if (premierAccess != null) {
            Long lValueOf4 = map.get(premierAccess);
            if (lValueOf4 == null) {
                lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterV3RealmProxy.in(m, premierAccess, map));
            }
            Table.nativeSetLink(nativePtr, aVar.h, jCreateRow, lValueOf4.longValue(), false);
        } else {
            Table.nativeNullifyLink(nativePtr, aVar.h, jCreateRow);
        }
        PriorityPassMaster priorityPass = applicationGeneralMasterResponseV8.getPriorityPass();
        if (priorityPass == null) {
            Table.nativeNullifyLink(nativePtr, aVar.i, jCreateRow);
            return jCreateRow;
        }
        Long lValueOf5 = map.get(priorityPass);
        if (lValueOf5 == null) {
            lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterRealmProxy.in(m, priorityPass, map));
        }
        Table.nativeSetLink(nativePtr, aVar.i, jCreateRow, lValueOf5.longValue(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void nn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(ApplicationGeneralMasterResponseV8.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ApplicationGeneralMasterResponseV8.class);
        while (it.hasNext()) {
            ApplicationGeneralMasterResponseV8 applicationGeneralMasterResponseV8 = (ApplicationGeneralMasterResponseV8) it.next();
            if (!map.containsKey(applicationGeneralMasterResponseV8)) {
                if ((applicationGeneralMasterResponseV8 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(applicationGeneralMasterResponseV8)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) applicationGeneralMasterResponseV8;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(applicationGeneralMasterResponseV8, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(applicationGeneralMasterResponseV8, Long.valueOf(jCreateRow));
                StandbyPassMaster standbyPass = applicationGeneralMasterResponseV8.getStandbyPass();
                if (standbyPass != null) {
                    Long lValueOf = map.get(standbyPass);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_StandbyPassMasterRealmProxy.in(m, standbyPass, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.e, jCreateRow);
                }
                MeasureMasterV4 measure = applicationGeneralMasterResponseV8.getMeasure();
                if (measure != null) {
                    Long lValueOf2 = map.get(measure);
                    if (lValueOf2 == null) {
                        lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterV4RealmProxy.in(m, measure, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.f, jCreateRow, lValueOf2.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.f, jCreateRow);
                }
                EntryRequestMasterV2 entryRequest = applicationGeneralMasterResponseV8.getEntryRequest();
                if (entryRequest != null) {
                    Long lValueOf3 = map.get(entryRequest);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestMasterV2RealmProxy.jn(m, entryRequest, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.g, jCreateRow, lValueOf3.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.g, jCreateRow);
                }
                PremierAccessMasterV3 premierAccess = applicationGeneralMasterResponseV8.getPremierAccess();
                if (premierAccess != null) {
                    Long lValueOf4 = map.get(premierAccess);
                    if (lValueOf4 == null) {
                        lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterV3RealmProxy.in(m, premierAccess, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.h, jCreateRow, lValueOf4.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.h, jCreateRow);
                }
                PriorityPassMaster priorityPass = applicationGeneralMasterResponseV8.getPriorityPass();
                if (priorityPass != null) {
                    Long lValueOf5 = map.get(priorityPass);
                    if (lValueOf5 == null) {
                        lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterRealmProxy.in(m, priorityPass, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.i, jCreateRow, lValueOf5.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.i, jCreateRow);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationGeneralMasterResponseV8RealmProxy on(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(ApplicationGeneralMasterResponseV8.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationGeneralMasterResponseV8RealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationgeneralmasterresponsev8realmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationGeneralMasterResponseV8RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationgeneralmasterresponsev8realmproxy;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ApplicationGeneralMasterResponseV8, io.realm.InterfaceC1581o0
    public void Da(MeasureMasterV4 measureMasterV4) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.g.e();
        if (!this.g.g()) {
            this.g.e().i();
            if (measureMasterV4 == 0) {
                this.g.f().J(this.f.f);
                return;
            } else {
                this.g.b(measureMasterV4);
                this.g.f().i(this.f.f, ((io.realm.internal.o) measureMasterV4).wd().f().T());
                return;
            }
        }
        if (this.g.c()) {
            if (this.g.d().contains("measure")) {
                abstractC1490c0 = measureMasterV4;
                return;
            }
            if (measureMasterV4 != 0) {
                boolean zWm = AbstractC1490c0.Wm(measureMasterV4);
                abstractC1490c0 = measureMasterV4;
                if (!zWm) {
                    abstractC1490c0 = (MeasureMasterV4) m.Z0(measureMasterV4, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.g.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.f.f);
            } else {
                this.g.b(abstractC1490c0);
                qVarF.b().L(this.f.f, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.g != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.f = (a) dVar.c();
        J<ApplicationGeneralMasterResponseV8> j = new J<>(this);
        this.g = j;
        j.m(dVar.e());
        this.g.n(dVar.f());
        this.g.j(dVar.b());
        this.g.l(dVar.d());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ApplicationGeneralMasterResponseV8, io.realm.InterfaceC1581o0
    public void Nj(EntryRequestMasterV2 entryRequestMasterV2) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.g.e();
        if (!this.g.g()) {
            this.g.e().i();
            if (entryRequestMasterV2 == 0) {
                this.g.f().J(this.f.g);
                return;
            } else {
                this.g.b(entryRequestMasterV2);
                this.g.f().i(this.f.g, ((io.realm.internal.o) entryRequestMasterV2).wd().f().T());
                return;
            }
        }
        if (this.g.c()) {
            if (this.g.d().contains("entryRequest")) {
                abstractC1490c0 = entryRequestMasterV2;
                return;
            }
            if (entryRequestMasterV2 != 0) {
                boolean zWm = AbstractC1490c0.Wm(entryRequestMasterV2);
                abstractC1490c0 = entryRequestMasterV2;
                if (!zWm) {
                    abstractC1490c0 = (EntryRequestMasterV2) m.Z0(entryRequestMasterV2, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.g.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.f.g);
            } else {
                this.g.b(abstractC1490c0);
                qVarF.b().L(this.f.g, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ApplicationGeneralMasterResponseV8, io.realm.InterfaceC1581o0
    /* JADX INFO: renamed from: T */
    public EntryRequestMasterV2 getEntryRequest() {
        this.g.e().i();
        if (this.g.f().N(this.f.g)) {
            return null;
        }
        return (EntryRequestMasterV2) this.g.e().Q(EntryRequestMasterV2.class, this.g.f().q(this.f.g), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ApplicationGeneralMasterResponseV8, io.realm.InterfaceC1581o0
    /* JADX INFO: renamed from: f0 */
    public PremierAccessMasterV3 getPremierAccess() {
        this.g.e().i();
        if (this.g.f().N(this.f.h)) {
            return null;
        }
        return (PremierAccessMasterV3) this.g.e().Q(PremierAccessMasterV3.class, this.g.f().q(this.f.h), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ApplicationGeneralMasterResponseV8, io.realm.InterfaceC1581o0
    /* JADX INFO: renamed from: j8 */
    public MeasureMasterV4 getMeasure() {
        this.g.e().i();
        if (this.g.f().N(this.f.f)) {
            return null;
        }
        return (MeasureMasterV4) this.g.e().Q(MeasureMasterV4.class, this.g.f().q(this.f.f), false, Collections.EMPTY_LIST);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ApplicationGeneralMasterResponseV8, io.realm.InterfaceC1581o0
    public void ji(PriorityPassMaster priorityPassMaster) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.g.e();
        if (!this.g.g()) {
            this.g.e().i();
            if (priorityPassMaster == 0) {
                this.g.f().J(this.f.i);
                return;
            } else {
                this.g.b(priorityPassMaster);
                this.g.f().i(this.f.i, ((io.realm.internal.o) priorityPassMaster).wd().f().T());
                return;
            }
        }
        if (this.g.c()) {
            if (this.g.d().contains("priorityPass")) {
                abstractC1490c0 = priorityPassMaster;
                return;
            }
            if (priorityPassMaster != 0) {
                boolean zWm = AbstractC1490c0.Wm(priorityPassMaster);
                abstractC1490c0 = priorityPassMaster;
                if (!zWm) {
                    abstractC1490c0 = (PriorityPassMaster) m.Z0(priorityPassMaster, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.g.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.f.i);
            } else {
                this.g.b(abstractC1490c0);
                qVarF.b().L(this.f.i, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ApplicationGeneralMasterResponseV8, io.realm.InterfaceC1581o0
    public void mg(StandbyPassMaster standbyPassMaster) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.g.e();
        if (!this.g.g()) {
            this.g.e().i();
            if (standbyPassMaster == 0) {
                this.g.f().J(this.f.e);
                return;
            } else {
                this.g.b(standbyPassMaster);
                this.g.f().i(this.f.e, ((io.realm.internal.o) standbyPassMaster).wd().f().T());
                return;
            }
        }
        if (this.g.c()) {
            if (this.g.d().contains("standbyPass")) {
                abstractC1490c0 = standbyPassMaster;
                return;
            }
            if (standbyPassMaster != 0) {
                boolean zWm = AbstractC1490c0.Wm(standbyPassMaster);
                abstractC1490c0 = standbyPassMaster;
                if (!zWm) {
                    abstractC1490c0 = (StandbyPassMaster) m.Z0(standbyPassMaster, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.g.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.f.e);
            } else {
                this.g.b(abstractC1490c0);
                qVarF.b().L(this.f.e, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ApplicationGeneralMasterResponseV8, io.realm.InterfaceC1581o0
    /* JADX INFO: renamed from: o0 */
    public StandbyPassMaster getStandbyPass() {
        this.g.e().i();
        if (this.g.f().N(this.f.e)) {
            return null;
        }
        return (StandbyPassMaster) this.g.e().Q(StandbyPassMaster.class, this.g.f().q(this.f.e), false, Collections.EMPTY_LIST);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ApplicationGeneralMasterResponseV8, io.realm.InterfaceC1581o0
    public void ob(PremierAccessMasterV3 premierAccessMasterV3) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.g.e();
        if (!this.g.g()) {
            this.g.e().i();
            if (premierAccessMasterV3 == 0) {
                this.g.f().J(this.f.h);
                return;
            } else {
                this.g.b(premierAccessMasterV3);
                this.g.f().i(this.f.h, ((io.realm.internal.o) premierAccessMasterV3).wd().f().T());
                return;
            }
        }
        if (this.g.c()) {
            if (this.g.d().contains("premierAccess")) {
                abstractC1490c0 = premierAccessMasterV3;
                return;
            }
            if (premierAccessMasterV3 != 0) {
                boolean zWm = AbstractC1490c0.Wm(premierAccessMasterV3);
                abstractC1490c0 = premierAccessMasterV3;
                if (!zWm) {
                    abstractC1490c0 = (PremierAccessMasterV3) m.Z0(premierAccessMasterV3, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.g.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.f.h);
            } else {
                this.g.b(abstractC1490c0);
                qVarF.b().L(this.f.h, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ApplicationGeneralMasterResponseV8, io.realm.InterfaceC1581o0
    /* JADX INFO: renamed from: s4 */
    public PriorityPassMaster getPriorityPass() {
        this.g.e().i();
        if (this.g.f().N(this.f.i)) {
            return null;
        }
        return (PriorityPassMaster) this.g.e().Q(PriorityPassMaster.class, this.g.f().q(this.f.i), false, Collections.EMPTY_LIST);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.g;
    }
}
