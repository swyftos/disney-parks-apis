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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassSelectionTimeResponse;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassSelectionTime;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassSelectionTimeResponseRealmProxy extends StandbyPassSelectionTimeResponse implements io.realm.internal.o, InterfaceC1582o1 {
    private static final OsObjectSchemaInfo e = en();
    private a b;
    private J<StandbyPassSelectionTimeResponse> c;
    private W<StandbyPassSelectionTime> d;

    static final class a extends io.realm.internal.c {
        long e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.e = a("selectionTimeList", "selectionTimeList", osSchemaInfo.b("StandbyPassSelectionTimeResponse"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).e = ((a) cVar).e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassSelectionTimeResponseRealmProxy() {
        this.c.k();
    }

    public static StandbyPassSelectionTimeResponse an(M m, a aVar, StandbyPassSelectionTimeResponse standbyPassSelectionTimeResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(standbyPassSelectionTimeResponse);
        if (z3 != null) {
            return (StandbyPassSelectionTimeResponse) z3;
        }
        jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassSelectionTimeResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_standbypassselectiontimeresponserealmproxyKn = kn(m, new OsObjectBuilder(m.n1(StandbyPassSelectionTimeResponse.class), set).o1());
        map.put(standbyPassSelectionTimeResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_standbypassselectiontimeresponserealmproxyKn);
        W<StandbyPassSelectionTime> selectionTimeList = standbyPassSelectionTimeResponse.getSelectionTimeList();
        if (selectionTimeList != null) {
            W<StandbyPassSelectionTime> selectionTimeList2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_standbypassselectiontimeresponserealmproxyKn.getSelectionTimeList();
            selectionTimeList2.clear();
            int i = 0;
            while (i < selectionTimeList.size()) {
                StandbyPassSelectionTime standbyPassSelectionTime = selectionTimeList.get(i);
                StandbyPassSelectionTime standbyPassSelectionTime2 = (StandbyPassSelectionTime) map.get(standbyPassSelectionTime);
                if (standbyPassSelectionTime2 != null) {
                    selectionTimeList2.add(standbyPassSelectionTime2);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    selectionTimeList2.add(jp_tokyodisneyresort_portalapp_domain_data_StandbyPassSelectionTimeRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_StandbyPassSelectionTimeRealmProxy.a) m.Y().h(StandbyPassSelectionTime.class), standbyPassSelectionTime, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_standbypassselectiontimeresponserealmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static StandbyPassSelectionTimeResponse bn(M m, a aVar, StandbyPassSelectionTimeResponse standbyPassSelectionTimeResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((standbyPassSelectionTimeResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassSelectionTimeResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) standbyPassSelectionTimeResponse;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return standbyPassSelectionTimeResponse;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(standbyPassSelectionTimeResponse);
        return z2 != null ? (StandbyPassSelectionTimeResponse) z2 : an(m, aVar, standbyPassSelectionTimeResponse, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static StandbyPassSelectionTimeResponse dn(StandbyPassSelectionTimeResponse standbyPassSelectionTimeResponse, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        StandbyPassSelectionTimeResponse standbyPassSelectionTimeResponse2;
        if (i > i2 || standbyPassSelectionTimeResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(standbyPassSelectionTimeResponse);
        if (aVar == null) {
            standbyPassSelectionTimeResponse2 = new StandbyPassSelectionTimeResponse();
            map.put(standbyPassSelectionTimeResponse, new io.realm.internal.o.a<>(i, standbyPassSelectionTimeResponse2));
        } else {
            if (i >= aVar.a) {
                return (StandbyPassSelectionTimeResponse) aVar.b;
            }
            StandbyPassSelectionTimeResponse standbyPassSelectionTimeResponse3 = (StandbyPassSelectionTimeResponse) aVar.b;
            aVar.a = i;
            standbyPassSelectionTimeResponse2 = standbyPassSelectionTimeResponse3;
        }
        if (i == i2) {
            standbyPassSelectionTimeResponse2.yf(null);
            return standbyPassSelectionTimeResponse2;
        }
        W<StandbyPassSelectionTime> selectionTimeList = standbyPassSelectionTimeResponse.getSelectionTimeList();
        W<StandbyPassSelectionTime> w = new W<>();
        standbyPassSelectionTimeResponse2.yf(w);
        int i3 = i + 1;
        int size = selectionTimeList.size();
        for (int i4 = 0; i4 < size; i4++) {
            w.add(jp_tokyodisneyresort_portalapp_domain_data_StandbyPassSelectionTimeRealmProxy.dn(selectionTimeList.get(i4), i3, i2, map));
        }
        return standbyPassSelectionTimeResponse2;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "StandbyPassSelectionTimeResponse", false, 1, 0);
        bVar.a("", "selectionTimeList", RealmFieldType.LIST, "StandbyPassSelectionTime");
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, StandbyPassSelectionTimeResponse standbyPassSelectionTimeResponse, Map<Z, Long> map) {
        if ((standbyPassSelectionTimeResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassSelectionTimeResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) standbyPassSelectionTimeResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(StandbyPassSelectionTimeResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassSelectionTimeResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(standbyPassSelectionTimeResponse, Long.valueOf(jCreateRow));
        W<StandbyPassSelectionTime> selectionTimeList = standbyPassSelectionTimeResponse.getSelectionTimeList();
        if (selectionTimeList != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
            for (StandbyPassSelectionTime standbyPassSelectionTime : selectionTimeList) {
                Long lValueOf = map.get(standbyPassSelectionTime);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_StandbyPassSelectionTimeRealmProxy.gn(m, standbyPassSelectionTime, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(StandbyPassSelectionTimeResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassSelectionTimeResponse.class);
        while (it.hasNext()) {
            StandbyPassSelectionTimeResponse standbyPassSelectionTimeResponse = (StandbyPassSelectionTimeResponse) it.next();
            if (!map.containsKey(standbyPassSelectionTimeResponse)) {
                if ((standbyPassSelectionTimeResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassSelectionTimeResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) standbyPassSelectionTimeResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(standbyPassSelectionTimeResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(standbyPassSelectionTimeResponse, Long.valueOf(jCreateRow));
                W<StandbyPassSelectionTime> selectionTimeList = standbyPassSelectionTimeResponse.getSelectionTimeList();
                if (selectionTimeList != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                    for (StandbyPassSelectionTime standbyPassSelectionTime : selectionTimeList) {
                        Long lValueOf = map.get(standbyPassSelectionTime);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_StandbyPassSelectionTimeRealmProxy.gn(m, standbyPassSelectionTime, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, StandbyPassSelectionTimeResponse standbyPassSelectionTimeResponse, Map<Z, Long> map) {
        if ((standbyPassSelectionTimeResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassSelectionTimeResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) standbyPassSelectionTimeResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(StandbyPassSelectionTimeResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassSelectionTimeResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(standbyPassSelectionTimeResponse, Long.valueOf(jCreateRow));
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
        W<StandbyPassSelectionTime> selectionTimeList = standbyPassSelectionTimeResponse.getSelectionTimeList();
        if (selectionTimeList == null || selectionTimeList.size() != osList.Y()) {
            osList.K();
            if (selectionTimeList != null) {
                for (StandbyPassSelectionTime standbyPassSelectionTime : selectionTimeList) {
                    Long lValueOf = map.get(standbyPassSelectionTime);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_StandbyPassSelectionTimeRealmProxy.in(m, standbyPassSelectionTime, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = selectionTimeList.size();
            for (int i = 0; i < size; i++) {
                StandbyPassSelectionTime standbyPassSelectionTime2 = selectionTimeList.get(i);
                Long lValueOf2 = map.get(standbyPassSelectionTime2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_StandbyPassSelectionTimeRealmProxy.in(m, standbyPassSelectionTime2, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(StandbyPassSelectionTimeResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassSelectionTimeResponse.class);
        while (it.hasNext()) {
            StandbyPassSelectionTimeResponse standbyPassSelectionTimeResponse = (StandbyPassSelectionTimeResponse) it.next();
            if (!map.containsKey(standbyPassSelectionTimeResponse)) {
                if ((standbyPassSelectionTimeResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassSelectionTimeResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) standbyPassSelectionTimeResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(standbyPassSelectionTimeResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(standbyPassSelectionTimeResponse, Long.valueOf(jCreateRow));
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                W<StandbyPassSelectionTime> selectionTimeList = standbyPassSelectionTimeResponse.getSelectionTimeList();
                if (selectionTimeList == null || selectionTimeList.size() != osList.Y()) {
                    osList.K();
                    if (selectionTimeList != null) {
                        for (StandbyPassSelectionTime standbyPassSelectionTime : selectionTimeList) {
                            Long lValueOf = map.get(standbyPassSelectionTime);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_StandbyPassSelectionTimeRealmProxy.in(m, standbyPassSelectionTime, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = selectionTimeList.size();
                    for (int i = 0; i < size; i++) {
                        StandbyPassSelectionTime standbyPassSelectionTime2 = selectionTimeList.get(i);
                        Long lValueOf2 = map.get(standbyPassSelectionTime2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_StandbyPassSelectionTimeRealmProxy.in(m, standbyPassSelectionTime2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassSelectionTimeResponseRealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(StandbyPassSelectionTimeResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassSelectionTimeResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_standbypassselectiontimeresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassSelectionTimeResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_standbypassselectiontimeresponserealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.c != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.b = (a) dVar.c();
        J<StandbyPassSelectionTimeResponse> j = new J<>(this);
        this.c = j;
        j.m(dVar.e());
        this.c.n(dVar.f());
        this.c.j(dVar.b());
        this.c.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassSelectionTimeResponse, io.realm.InterfaceC1582o1
    /* JADX INFO: renamed from: vk */
    public W<StandbyPassSelectionTime> getSelectionTimeList() {
        this.c.e().i();
        W<StandbyPassSelectionTime> w = this.d;
        if (w != null) {
            return w;
        }
        W<StandbyPassSelectionTime> w2 = new W<>(StandbyPassSelectionTime.class, this.c.f().G(this.b.e), this.c.e());
        this.d = w2;
        return w2;
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.c;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassSelectionTimeResponse, io.realm.InterfaceC1582o1
    public void yf(W<StandbyPassSelectionTime> w) {
        int i = 0;
        if (this.c.g()) {
            if (!this.c.c() || this.c.d().contains("selectionTimeList")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.c.e();
                W<StandbyPassSelectionTime> w2 = new W<>();
                for (StandbyPassSelectionTime standbyPassSelectionTime : w) {
                    if (standbyPassSelectionTime == null || AbstractC1490c0.Wm(standbyPassSelectionTime)) {
                        w2.add(standbyPassSelectionTime);
                    } else {
                        w2.add((StandbyPassSelectionTime) m.Z0(standbyPassSelectionTime, new EnumC1610u[0]));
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
                Z z = (StandbyPassSelectionTime) w.get(i);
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
            Z z2 = (StandbyPassSelectionTime) w.get(i);
            this.c.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }
}
