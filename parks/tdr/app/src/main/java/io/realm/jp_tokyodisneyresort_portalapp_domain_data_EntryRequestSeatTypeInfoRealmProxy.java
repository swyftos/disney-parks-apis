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
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferOption;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestSeatTypeInfo;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_EntryRequestSeatTypeInfoRealmProxy extends EntryRequestSeatTypeInfo implements io.realm.internal.o, W1 {
    private static final OsObjectSchemaInfo l = kn();
    private a i;
    private J<EntryRequestSeatTypeInfo> j;
    private W<EntryRequestOfferOption> k;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;
        long k;
        long l;

        a(OsSchemaInfo osSchemaInfo) {
            super(8);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("EntryRequestSeatTypeInfo");
            this.e = a("showSeatTypeValue", "showSeatTypeValue", osObjectSchemaInfoB);
            this.f = a("caution", "caution", osObjectSchemaInfoB);
            this.g = a("cautionText1", "cautionText1", osObjectSchemaInfoB);
            this.h = a("cautionText2", "cautionText2", osObjectSchemaInfoB);
            this.i = a("cautionText3", "cautionText3", osObjectSchemaInfoB);
            this.j = a("title", "title", osObjectSchemaInfoB);
            this.k = a("seatNumberMessage", "seatNumberMessage", osObjectSchemaInfoB);
            this.l = a("offerOptions", "offerOptions", osObjectSchemaInfoB);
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
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestSeatTypeInfoRealmProxy() {
        this.j.k();
    }

    public static EntryRequestSeatTypeInfo gn(M m, a aVar, EntryRequestSeatTypeInfo entryRequestSeatTypeInfo, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(entryRequestSeatTypeInfo);
        if (z3 != null) {
            return (EntryRequestSeatTypeInfo) z3;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(EntryRequestSeatTypeInfo.class), set);
        osObjectBuilder.n1(aVar.e, entryRequestSeatTypeInfo.getShowSeatTypeValue());
        osObjectBuilder.n1(aVar.f, entryRequestSeatTypeInfo.getCaution());
        osObjectBuilder.n1(aVar.g, entryRequestSeatTypeInfo.getCautionText1());
        osObjectBuilder.n1(aVar.h, entryRequestSeatTypeInfo.getCautionText2());
        osObjectBuilder.n1(aVar.i, entryRequestSeatTypeInfo.getCautionText3());
        osObjectBuilder.n1(aVar.j, entryRequestSeatTypeInfo.getTitle());
        osObjectBuilder.n1(aVar.k, entryRequestSeatTypeInfo.getSeatNumberMessage());
        jp_tokyodisneyresort_portalapp_domain_data_EntryRequestSeatTypeInfoRealmProxy jp_tokyodisneyresort_portalapp_domain_data_entryrequestseattypeinforealmproxyQn = qn(m, osObjectBuilder.o1());
        map.put(entryRequestSeatTypeInfo, jp_tokyodisneyresort_portalapp_domain_data_entryrequestseattypeinforealmproxyQn);
        W<EntryRequestOfferOption> offerOptions = entryRequestSeatTypeInfo.getOfferOptions();
        if (offerOptions != null) {
            W<EntryRequestOfferOption> offerOptions2 = jp_tokyodisneyresort_portalapp_domain_data_entryrequestseattypeinforealmproxyQn.getOfferOptions();
            offerOptions2.clear();
            int i = 0;
            while (i < offerOptions.size()) {
                EntryRequestOfferOption entryRequestOfferOption = offerOptions.get(i);
                EntryRequestOfferOption entryRequestOfferOption2 = (EntryRequestOfferOption) map.get(entryRequestOfferOption);
                if (entryRequestOfferOption2 != null) {
                    offerOptions2.add(entryRequestOfferOption2);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    offerOptions2.add(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferOptionRealmProxy.dn(m2, (jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferOptionRealmProxy.a) m.Y().h(EntryRequestOfferOption.class), entryRequestOfferOption, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_data_entryrequestseattypeinforealmproxyQn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntryRequestSeatTypeInfo hn(M m, a aVar, EntryRequestSeatTypeInfo entryRequestSeatTypeInfo, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((entryRequestSeatTypeInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestSeatTypeInfo)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestSeatTypeInfo;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return entryRequestSeatTypeInfo;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(entryRequestSeatTypeInfo);
        return z2 != null ? (EntryRequestSeatTypeInfo) z2 : gn(m, aVar, entryRequestSeatTypeInfo, z, map, set);
    }

    public static a in(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntryRequestSeatTypeInfo jn(EntryRequestSeatTypeInfo entryRequestSeatTypeInfo, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        EntryRequestSeatTypeInfo entryRequestSeatTypeInfo2;
        if (i > i2 || entryRequestSeatTypeInfo == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(entryRequestSeatTypeInfo);
        if (aVar == null) {
            entryRequestSeatTypeInfo2 = new EntryRequestSeatTypeInfo();
            map.put(entryRequestSeatTypeInfo, new io.realm.internal.o.a<>(i, entryRequestSeatTypeInfo2));
        } else {
            if (i >= aVar.a) {
                return (EntryRequestSeatTypeInfo) aVar.b;
            }
            EntryRequestSeatTypeInfo entryRequestSeatTypeInfo3 = (EntryRequestSeatTypeInfo) aVar.b;
            aVar.a = i;
            entryRequestSeatTypeInfo2 = entryRequestSeatTypeInfo3;
        }
        entryRequestSeatTypeInfo2.K2(entryRequestSeatTypeInfo.getShowSeatTypeValue());
        entryRequestSeatTypeInfo2.G(entryRequestSeatTypeInfo.getCaution());
        entryRequestSeatTypeInfo2.Ll(entryRequestSeatTypeInfo.getCautionText1());
        entryRequestSeatTypeInfo2.xk(entryRequestSeatTypeInfo.getCautionText2());
        entryRequestSeatTypeInfo2.Cj(entryRequestSeatTypeInfo.getCautionText3());
        entryRequestSeatTypeInfo2.i(entryRequestSeatTypeInfo.getTitle());
        entryRequestSeatTypeInfo2.ll(entryRequestSeatTypeInfo.getSeatNumberMessage());
        if (i == i2) {
            entryRequestSeatTypeInfo2.y6(null);
            return entryRequestSeatTypeInfo2;
        }
        W<EntryRequestOfferOption> offerOptions = entryRequestSeatTypeInfo.getOfferOptions();
        W<EntryRequestOfferOption> w = new W<>();
        entryRequestSeatTypeInfo2.y6(w);
        int i3 = i + 1;
        int size = offerOptions.size();
        for (int i4 = 0; i4 < size; i4++) {
            w.add(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferOptionRealmProxy.fn(offerOptions.get(i4), i3, i2, map));
        }
        return entryRequestSeatTypeInfo2;
    }

    private static OsObjectSchemaInfo kn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "EntryRequestSeatTypeInfo", false, 8, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "showSeatTypeValue", realmFieldType, false, false, true);
        bVar.b("", "caution", realmFieldType, false, false, false);
        bVar.b("", "cautionText1", realmFieldType, false, false, false);
        bVar.b("", "cautionText2", realmFieldType, false, false, false);
        bVar.b("", "cautionText3", realmFieldType, false, false, false);
        bVar.b("", "title", realmFieldType, false, false, false);
        bVar.b("", "seatNumberMessage", realmFieldType, false, false, false);
        bVar.a("", "offerOptions", RealmFieldType.LIST, "EntryRequestOfferOption");
        return bVar.d();
    }

    public static OsObjectSchemaInfo ln() {
        return l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long mn(M m, EntryRequestSeatTypeInfo entryRequestSeatTypeInfo, Map<Z, Long> map) {
        if ((entryRequestSeatTypeInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestSeatTypeInfo)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestSeatTypeInfo;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EntryRequestSeatTypeInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestSeatTypeInfo.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(entryRequestSeatTypeInfo, Long.valueOf(jCreateRow));
        String showSeatTypeValue = entryRequestSeatTypeInfo.getShowSeatTypeValue();
        if (showSeatTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, showSeatTypeValue, false);
        }
        String caution = entryRequestSeatTypeInfo.getCaution();
        if (caution != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, caution, false);
        }
        String cautionText1 = entryRequestSeatTypeInfo.getCautionText1();
        if (cautionText1 != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, cautionText1, false);
        }
        String cautionText2 = entryRequestSeatTypeInfo.getCautionText2();
        if (cautionText2 != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, cautionText2, false);
        }
        String cautionText3 = entryRequestSeatTypeInfo.getCautionText3();
        if (cautionText3 != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, cautionText3, false);
        }
        String title = entryRequestSeatTypeInfo.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, title, false);
        }
        String seatNumberMessage = entryRequestSeatTypeInfo.getSeatNumberMessage();
        if (seatNumberMessage != null) {
            Table.nativeSetString(nativePtr, aVar.k, jCreateRow, seatNumberMessage, false);
        }
        W<EntryRequestOfferOption> offerOptions = entryRequestSeatTypeInfo.getOfferOptions();
        if (offerOptions != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.l);
            for (EntryRequestOfferOption entryRequestOfferOption : offerOptions) {
                Long lValueOf = map.get(entryRequestOfferOption);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferOptionRealmProxy.in(m, entryRequestOfferOption, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void nn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(EntryRequestSeatTypeInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestSeatTypeInfo.class);
        while (it.hasNext()) {
            EntryRequestSeatTypeInfo entryRequestSeatTypeInfo = (EntryRequestSeatTypeInfo) it.next();
            if (!map.containsKey(entryRequestSeatTypeInfo)) {
                if ((entryRequestSeatTypeInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestSeatTypeInfo)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entryRequestSeatTypeInfo;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(entryRequestSeatTypeInfo, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(entryRequestSeatTypeInfo, Long.valueOf(jCreateRow));
                String showSeatTypeValue = entryRequestSeatTypeInfo.getShowSeatTypeValue();
                if (showSeatTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, showSeatTypeValue, false);
                }
                String caution = entryRequestSeatTypeInfo.getCaution();
                if (caution != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, caution, false);
                }
                String cautionText1 = entryRequestSeatTypeInfo.getCautionText1();
                if (cautionText1 != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, cautionText1, false);
                }
                String cautionText2 = entryRequestSeatTypeInfo.getCautionText2();
                if (cautionText2 != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, cautionText2, false);
                }
                String cautionText3 = entryRequestSeatTypeInfo.getCautionText3();
                if (cautionText3 != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, cautionText3, false);
                }
                String title = entryRequestSeatTypeInfo.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, title, false);
                }
                String seatNumberMessage = entryRequestSeatTypeInfo.getSeatNumberMessage();
                if (seatNumberMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.k, jCreateRow, seatNumberMessage, false);
                }
                W<EntryRequestOfferOption> offerOptions = entryRequestSeatTypeInfo.getOfferOptions();
                if (offerOptions != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.l);
                    for (EntryRequestOfferOption entryRequestOfferOption : offerOptions) {
                        Long lValueOf = map.get(entryRequestOfferOption);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferOptionRealmProxy.in(m, entryRequestOfferOption, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long on(M m, EntryRequestSeatTypeInfo entryRequestSeatTypeInfo, Map<Z, Long> map) {
        if ((entryRequestSeatTypeInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestSeatTypeInfo)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestSeatTypeInfo;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EntryRequestSeatTypeInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestSeatTypeInfo.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(entryRequestSeatTypeInfo, Long.valueOf(jCreateRow));
        String showSeatTypeValue = entryRequestSeatTypeInfo.getShowSeatTypeValue();
        if (showSeatTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, showSeatTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String caution = entryRequestSeatTypeInfo.getCaution();
        if (caution != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, caution, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String cautionText1 = entryRequestSeatTypeInfo.getCautionText1();
        if (cautionText1 != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, cautionText1, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        String cautionText2 = entryRequestSeatTypeInfo.getCautionText2();
        if (cautionText2 != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, cautionText2, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        String cautionText3 = entryRequestSeatTypeInfo.getCautionText3();
        if (cautionText3 != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, cautionText3, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        }
        String title = entryRequestSeatTypeInfo.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, title, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
        }
        String seatNumberMessage = entryRequestSeatTypeInfo.getSeatNumberMessage();
        if (seatNumberMessage != null) {
            Table.nativeSetString(nativePtr, aVar.k, jCreateRow, seatNumberMessage, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
        }
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.l);
        W<EntryRequestOfferOption> offerOptions = entryRequestSeatTypeInfo.getOfferOptions();
        if (offerOptions == null || offerOptions.size() != osList.Y()) {
            osList.K();
            if (offerOptions != null) {
                for (EntryRequestOfferOption entryRequestOfferOption : offerOptions) {
                    Long lValueOf = map.get(entryRequestOfferOption);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferOptionRealmProxy.kn(m, entryRequestOfferOption, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = offerOptions.size();
            for (int i = 0; i < size; i++) {
                EntryRequestOfferOption entryRequestOfferOption2 = offerOptions.get(i);
                Long lValueOf2 = map.get(entryRequestOfferOption2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferOptionRealmProxy.kn(m, entryRequestOfferOption2, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void pn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(EntryRequestSeatTypeInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestSeatTypeInfo.class);
        while (it.hasNext()) {
            EntryRequestSeatTypeInfo entryRequestSeatTypeInfo = (EntryRequestSeatTypeInfo) it.next();
            if (!map.containsKey(entryRequestSeatTypeInfo)) {
                if ((entryRequestSeatTypeInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestSeatTypeInfo)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entryRequestSeatTypeInfo;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(entryRequestSeatTypeInfo, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(entryRequestSeatTypeInfo, Long.valueOf(jCreateRow));
                String showSeatTypeValue = entryRequestSeatTypeInfo.getShowSeatTypeValue();
                if (showSeatTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, showSeatTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String caution = entryRequestSeatTypeInfo.getCaution();
                if (caution != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, caution, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String cautionText1 = entryRequestSeatTypeInfo.getCautionText1();
                if (cautionText1 != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, cautionText1, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                String cautionText2 = entryRequestSeatTypeInfo.getCautionText2();
                if (cautionText2 != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, cautionText2, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                String cautionText3 = entryRequestSeatTypeInfo.getCautionText3();
                if (cautionText3 != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, cautionText3, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
                }
                String title = entryRequestSeatTypeInfo.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, title, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
                }
                String seatNumberMessage = entryRequestSeatTypeInfo.getSeatNumberMessage();
                if (seatNumberMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.k, jCreateRow, seatNumberMessage, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
                }
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.l);
                W<EntryRequestOfferOption> offerOptions = entryRequestSeatTypeInfo.getOfferOptions();
                if (offerOptions == null || offerOptions.size() != osList.Y()) {
                    osList.K();
                    if (offerOptions != null) {
                        for (EntryRequestOfferOption entryRequestOfferOption : offerOptions) {
                            Long lValueOf = map.get(entryRequestOfferOption);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferOptionRealmProxy.kn(m, entryRequestOfferOption, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = offerOptions.size();
                    for (int i = 0; i < size; i++) {
                        EntryRequestOfferOption entryRequestOfferOption2 = offerOptions.get(i);
                        Long lValueOf2 = map.get(entryRequestOfferOption2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferOptionRealmProxy.kn(m, entryRequestOfferOption2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_EntryRequestSeatTypeInfoRealmProxy qn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(EntryRequestSeatTypeInfo.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_EntryRequestSeatTypeInfoRealmProxy jp_tokyodisneyresort_portalapp_domain_data_entryrequestseattypeinforealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_EntryRequestSeatTypeInfoRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_entryrequestseattypeinforealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestSeatTypeInfo, io.realm.W1
    public void Cj(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                this.j.f().n(this.i.i);
                return;
            } else {
                this.j.f().a(this.i.i, str);
                return;
            }
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                qVarF.b().N(this.i.i, qVarF.T(), true);
            } else {
                qVarF.b().O(this.i.i, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestSeatTypeInfo, io.realm.W1
    public void G(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                this.j.f().n(this.i.f);
                return;
            } else {
                this.j.f().a(this.i.f, str);
                return;
            }
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                qVarF.b().N(this.i.f, qVarF.T(), true);
            } else {
                qVarF.b().O(this.i.f, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestSeatTypeInfo, io.realm.W1
    /* JADX INFO: renamed from: J */
    public String getCaution() {
        this.j.e().i();
        return this.j.f().O(this.i.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestSeatTypeInfo, io.realm.W1
    public void K2(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'showSeatTypeValue' to null.");
            }
            this.j.f().a(this.i.e, str);
            return;
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'showSeatTypeValue' to null.");
            }
            qVarF.b().O(this.i.e, qVarF.T(), str, true);
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.j != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.i = (a) dVar.c();
        J<EntryRequestSeatTypeInfo> j = new J<>(this);
        this.j = j;
        j.m(dVar.e());
        this.j.n(dVar.f());
        this.j.j(dVar.b());
        this.j.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestSeatTypeInfo, io.realm.W1
    public void Ll(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                this.j.f().n(this.i.g);
                return;
            } else {
                this.j.f().a(this.i.g, str);
                return;
            }
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                qVarF.b().N(this.i.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.i.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestSeatTypeInfo, io.realm.W1
    /* JADX INFO: renamed from: Mi */
    public String getCautionText3() {
        this.j.e().i();
        return this.j.f().O(this.i.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestSeatTypeInfo, io.realm.W1
    /* JADX INFO: renamed from: T2 */
    public String getShowSeatTypeValue() {
        this.j.e().i();
        return this.j.f().O(this.i.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestSeatTypeInfo, io.realm.W1
    /* JADX INFO: renamed from: Y5 */
    public W<EntryRequestOfferOption> getOfferOptions() {
        this.j.e().i();
        W<EntryRequestOfferOption> w = this.k;
        if (w != null) {
            return w;
        }
        W<EntryRequestOfferOption> w2 = new W<>(EntryRequestOfferOption.class, this.j.f().G(this.i.l), this.j.e());
        this.k = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestSeatTypeInfo, io.realm.W1
    /* JADX INFO: renamed from: ah */
    public String getCautionText2() {
        this.j.e().i();
        return this.j.f().O(this.i.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestSeatTypeInfo, io.realm.W1
    /* JADX INFO: renamed from: bk */
    public String getCautionText1() {
        this.j.e().i();
        return this.j.f().O(this.i.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestSeatTypeInfo, io.realm.W1
    public void i(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                this.j.f().n(this.i.j);
                return;
            } else {
                this.j.f().a(this.i.j, str);
                return;
            }
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                qVarF.b().N(this.i.j, qVarF.T(), true);
            } else {
                qVarF.b().O(this.i.j, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestSeatTypeInfo, io.realm.W1
    /* JADX INFO: renamed from: j */
    public String getTitle() {
        this.j.e().i();
        return this.j.f().O(this.i.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestSeatTypeInfo, io.realm.W1
    /* JADX INFO: renamed from: k8 */
    public String getSeatNumberMessage() {
        this.j.e().i();
        return this.j.f().O(this.i.k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestSeatTypeInfo, io.realm.W1
    public void ll(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                this.j.f().n(this.i.k);
                return;
            } else {
                this.j.f().a(this.i.k, str);
                return;
            }
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                qVarF.b().N(this.i.k, qVarF.T(), true);
            } else {
                qVarF.b().O(this.i.k, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.j;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestSeatTypeInfo, io.realm.W1
    public void xk(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                this.j.f().n(this.i.h);
                return;
            } else {
                this.j.f().a(this.i.h, str);
                return;
            }
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                qVarF.b().N(this.i.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.i.h, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestSeatTypeInfo, io.realm.W1
    public void y6(W<EntryRequestOfferOption> w) {
        int i = 0;
        if (this.j.g()) {
            if (!this.j.c() || this.j.d().contains("offerOptions")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.j.e();
                W<EntryRequestOfferOption> w2 = new W<>();
                for (EntryRequestOfferOption entryRequestOfferOption : w) {
                    if (entryRequestOfferOption == null || AbstractC1490c0.Wm(entryRequestOfferOption)) {
                        w2.add(entryRequestOfferOption);
                    } else {
                        w2.add((EntryRequestOfferOption) m.Z0(entryRequestOfferOption, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.j.e().i();
        OsList osListG = this.j.f().G(this.i.l);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (EntryRequestOfferOption) w.get(i);
                this.j.b(z);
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
            Z z2 = (EntryRequestOfferOption) w.get(i);
            this.j.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }
}
