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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.GetEntryRequestOfferHistoriesResponseV2;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_GetEntryRequestOfferHistoriesResponseV2RealmProxy extends GetEntryRequestOfferHistoriesResponseV2 implements io.realm.internal.o, B0 {
    private static final OsObjectSchemaInfo e = en();
    private a b;
    private J<GetEntryRequestOfferHistoriesResponseV2> c;
    private W<EntryRequestOfferHistoryV2> d;

    static final class a extends io.realm.internal.c {
        long e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.e = a("histories", "histories", osSchemaInfo.b("GetEntryRequestOfferHistoriesResponseV2"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).e = ((a) cVar).e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_GetEntryRequestOfferHistoriesResponseV2RealmProxy() {
        this.c.k();
    }

    public static GetEntryRequestOfferHistoriesResponseV2 an(M m, a aVar, GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(getEntryRequestOfferHistoriesResponseV2);
        if (z3 != null) {
            return (GetEntryRequestOfferHistoriesResponseV2) z3;
        }
        jp_tokyodisneyresort_portalapp_domain_apis_responses_GetEntryRequestOfferHistoriesResponseV2RealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_getentryrequestofferhistoriesresponsev2realmproxyKn = kn(m, new OsObjectBuilder(m.n1(GetEntryRequestOfferHistoriesResponseV2.class), set).o1());
        map.put(getEntryRequestOfferHistoriesResponseV2, jp_tokyodisneyresort_portalapp_domain_apis_responses_getentryrequestofferhistoriesresponsev2realmproxyKn);
        W<EntryRequestOfferHistoryV2> histories = getEntryRequestOfferHistoriesResponseV2.getHistories();
        if (histories != null) {
            W<EntryRequestOfferHistoryV2> histories2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_getentryrequestofferhistoriesresponsev2realmproxyKn.getHistories();
            histories2.clear();
            int i = 0;
            while (i < histories.size()) {
                EntryRequestOfferHistoryV2 entryRequestOfferHistoryV2 = histories.get(i);
                EntryRequestOfferHistoryV2 entryRequestOfferHistoryV3 = (EntryRequestOfferHistoryV2) map.get(entryRequestOfferHistoryV2);
                if (entryRequestOfferHistoryV3 != null) {
                    histories2.add(entryRequestOfferHistoryV3);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    histories2.add(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryV2RealmProxy.Qn(m2, (jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryV2RealmProxy.a) m.Y().h(EntryRequestOfferHistoryV2.class), entryRequestOfferHistoryV2, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_getentryrequestofferhistoriesresponsev2realmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static GetEntryRequestOfferHistoriesResponseV2 bn(M m, a aVar, GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((getEntryRequestOfferHistoriesResponseV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(getEntryRequestOfferHistoriesResponseV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) getEntryRequestOfferHistoriesResponseV2;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return getEntryRequestOfferHistoriesResponseV2;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(getEntryRequestOfferHistoriesResponseV2);
        return z2 != null ? (GetEntryRequestOfferHistoriesResponseV2) z2 : an(m, aVar, getEntryRequestOfferHistoriesResponseV2, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static GetEntryRequestOfferHistoriesResponseV2 dn(GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV2, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV3;
        if (i > i2 || getEntryRequestOfferHistoriesResponseV2 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(getEntryRequestOfferHistoriesResponseV2);
        if (aVar == null) {
            getEntryRequestOfferHistoriesResponseV3 = new GetEntryRequestOfferHistoriesResponseV2();
            map.put(getEntryRequestOfferHistoriesResponseV2, new io.realm.internal.o.a<>(i, getEntryRequestOfferHistoriesResponseV3));
        } else {
            if (i >= aVar.a) {
                return (GetEntryRequestOfferHistoriesResponseV2) aVar.b;
            }
            GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV4 = (GetEntryRequestOfferHistoriesResponseV2) aVar.b;
            aVar.a = i;
            getEntryRequestOfferHistoriesResponseV3 = getEntryRequestOfferHistoriesResponseV4;
        }
        if (i == i2) {
            getEntryRequestOfferHistoriesResponseV3.Q6(null);
            return getEntryRequestOfferHistoriesResponseV3;
        }
        W<EntryRequestOfferHistoryV2> histories = getEntryRequestOfferHistoriesResponseV2.getHistories();
        W<EntryRequestOfferHistoryV2> w = new W<>();
        getEntryRequestOfferHistoriesResponseV3.Q6(w);
        int i3 = i + 1;
        int size = histories.size();
        for (int i4 = 0; i4 < size; i4++) {
            w.add(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryV2RealmProxy.Sn(histories.get(i4), i3, i2, map));
        }
        return getEntryRequestOfferHistoriesResponseV3;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "GetEntryRequestOfferHistoriesResponseV2", false, 1, 0);
        bVar.a("", "histories", RealmFieldType.LIST, "EntryRequestOfferHistoryV2");
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV2, Map<Z, Long> map) {
        if ((getEntryRequestOfferHistoriesResponseV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(getEntryRequestOfferHistoriesResponseV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) getEntryRequestOfferHistoriesResponseV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(GetEntryRequestOfferHistoriesResponseV2.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(GetEntryRequestOfferHistoriesResponseV2.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(getEntryRequestOfferHistoriesResponseV2, Long.valueOf(jCreateRow));
        W<EntryRequestOfferHistoryV2> histories = getEntryRequestOfferHistoriesResponseV2.getHistories();
        if (histories != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
            for (EntryRequestOfferHistoryV2 entryRequestOfferHistoryV2 : histories) {
                Long lValueOf = map.get(entryRequestOfferHistoryV2);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryV2RealmProxy.Vn(m, entryRequestOfferHistoryV2, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(GetEntryRequestOfferHistoriesResponseV2.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(GetEntryRequestOfferHistoriesResponseV2.class);
        while (it.hasNext()) {
            GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV2 = (GetEntryRequestOfferHistoriesResponseV2) it.next();
            if (!map.containsKey(getEntryRequestOfferHistoriesResponseV2)) {
                if ((getEntryRequestOfferHistoriesResponseV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(getEntryRequestOfferHistoriesResponseV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) getEntryRequestOfferHistoriesResponseV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(getEntryRequestOfferHistoriesResponseV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(getEntryRequestOfferHistoriesResponseV2, Long.valueOf(jCreateRow));
                W<EntryRequestOfferHistoryV2> histories = getEntryRequestOfferHistoriesResponseV2.getHistories();
                if (histories != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                    for (EntryRequestOfferHistoryV2 entryRequestOfferHistoryV2 : histories) {
                        Long lValueOf = map.get(entryRequestOfferHistoryV2);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryV2RealmProxy.Vn(m, entryRequestOfferHistoryV2, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV2, Map<Z, Long> map) {
        if ((getEntryRequestOfferHistoriesResponseV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(getEntryRequestOfferHistoriesResponseV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) getEntryRequestOfferHistoriesResponseV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(GetEntryRequestOfferHistoriesResponseV2.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(GetEntryRequestOfferHistoriesResponseV2.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(getEntryRequestOfferHistoriesResponseV2, Long.valueOf(jCreateRow));
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
        W<EntryRequestOfferHistoryV2> histories = getEntryRequestOfferHistoriesResponseV2.getHistories();
        if (histories == null || histories.size() != osList.Y()) {
            osList.K();
            if (histories != null) {
                for (EntryRequestOfferHistoryV2 entryRequestOfferHistoryV2 : histories) {
                    Long lValueOf = map.get(entryRequestOfferHistoryV2);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryV2RealmProxy.Xn(m, entryRequestOfferHistoryV2, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = histories.size();
            for (int i = 0; i < size; i++) {
                EntryRequestOfferHistoryV2 entryRequestOfferHistoryV3 = histories.get(i);
                Long lValueOf2 = map.get(entryRequestOfferHistoryV3);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryV2RealmProxy.Xn(m, entryRequestOfferHistoryV3, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(GetEntryRequestOfferHistoriesResponseV2.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(GetEntryRequestOfferHistoriesResponseV2.class);
        while (it.hasNext()) {
            GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV2 = (GetEntryRequestOfferHistoriesResponseV2) it.next();
            if (!map.containsKey(getEntryRequestOfferHistoriesResponseV2)) {
                if ((getEntryRequestOfferHistoriesResponseV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(getEntryRequestOfferHistoriesResponseV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) getEntryRequestOfferHistoriesResponseV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(getEntryRequestOfferHistoriesResponseV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(getEntryRequestOfferHistoriesResponseV2, Long.valueOf(jCreateRow));
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                W<EntryRequestOfferHistoryV2> histories = getEntryRequestOfferHistoriesResponseV2.getHistories();
                if (histories == null || histories.size() != osList.Y()) {
                    osList.K();
                    if (histories != null) {
                        for (EntryRequestOfferHistoryV2 entryRequestOfferHistoryV2 : histories) {
                            Long lValueOf = map.get(entryRequestOfferHistoryV2);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryV2RealmProxy.Xn(m, entryRequestOfferHistoryV2, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = histories.size();
                    for (int i = 0; i < size; i++) {
                        EntryRequestOfferHistoryV2 entryRequestOfferHistoryV3 = histories.get(i);
                        Long lValueOf2 = map.get(entryRequestOfferHistoryV3);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryV2RealmProxy.Xn(m, entryRequestOfferHistoryV3, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_GetEntryRequestOfferHistoriesResponseV2RealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(GetEntryRequestOfferHistoriesResponseV2.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_GetEntryRequestOfferHistoriesResponseV2RealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_getentryrequestofferhistoriesresponsev2realmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_GetEntryRequestOfferHistoriesResponseV2RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_getentryrequestofferhistoriesresponsev2realmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.c != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.b = (a) dVar.c();
        J<GetEntryRequestOfferHistoriesResponseV2> j = new J<>(this);
        this.c = j;
        j.m(dVar.e());
        this.c.n(dVar.f());
        this.c.j(dVar.b());
        this.c.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.GetEntryRequestOfferHistoriesResponseV2, io.realm.B0
    public void Q6(W<EntryRequestOfferHistoryV2> w) {
        int i = 0;
        if (this.c.g()) {
            if (!this.c.c() || this.c.d().contains("histories")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.c.e();
                W<EntryRequestOfferHistoryV2> w2 = new W<>();
                for (EntryRequestOfferHistoryV2 entryRequestOfferHistoryV2 : w) {
                    if (entryRequestOfferHistoryV2 == null || AbstractC1490c0.Wm(entryRequestOfferHistoryV2)) {
                        w2.add(entryRequestOfferHistoryV2);
                    } else {
                        w2.add((EntryRequestOfferHistoryV2) m.Z0(entryRequestOfferHistoryV2, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.c.e().i();
        OsList osListG = this.c.f().G(this.b.e);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (EntryRequestOfferHistoryV2) w.get(i);
                this.c.b(z);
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
            Z z2 = (EntryRequestOfferHistoryV2) w.get(i);
            this.c.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.GetEntryRequestOfferHistoriesResponseV2, io.realm.B0
    /* JADX INFO: renamed from: S7 */
    public W<EntryRequestOfferHistoryV2> getHistories() {
        this.c.e().i();
        W<EntryRequestOfferHistoryV2> w = this.d;
        if (w != null) {
            return w;
        }
        W<EntryRequestOfferHistoryV2> w2 = new W<>(EntryRequestOfferHistoryV2.class, this.c.f().G(this.b.e), this.c.e());
        this.d = w2;
        return w2;
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.c;
    }
}
