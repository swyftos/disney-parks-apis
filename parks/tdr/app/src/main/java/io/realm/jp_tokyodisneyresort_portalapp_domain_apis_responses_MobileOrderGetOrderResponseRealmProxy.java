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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.MobileOrderGetOrderResponse;
import jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_MobileOrderGetOrderResponseRealmProxy extends MobileOrderGetOrderResponse implements io.realm.internal.o, F0 {
    private static final OsObjectSchemaInfo e = en();
    private a b;
    private J<MobileOrderGetOrderResponse> c;
    private W<MobileOrderOrderInfo> d;

    static final class a extends io.realm.internal.c {
        long e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.e = a("orderList", "orderList", osSchemaInfo.b("MobileOrderGetOrderResponse"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).e = ((a) cVar).e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_MobileOrderGetOrderResponseRealmProxy() {
        this.c.k();
    }

    public static MobileOrderGetOrderResponse an(M m, a aVar, MobileOrderGetOrderResponse mobileOrderGetOrderResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(mobileOrderGetOrderResponse);
        if (z3 != null) {
            return (MobileOrderGetOrderResponse) z3;
        }
        jp_tokyodisneyresort_portalapp_domain_apis_responses_MobileOrderGetOrderResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_mobileordergetorderresponserealmproxyKn = kn(m, new OsObjectBuilder(m.n1(MobileOrderGetOrderResponse.class), set).o1());
        map.put(mobileOrderGetOrderResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_mobileordergetorderresponserealmproxyKn);
        W<MobileOrderOrderInfo> orderList = mobileOrderGetOrderResponse.getOrderList();
        if (orderList != null) {
            W<MobileOrderOrderInfo> orderList2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_mobileordergetorderresponserealmproxyKn.getOrderList();
            orderList2.clear();
            int i = 0;
            while (i < orderList.size()) {
                MobileOrderOrderInfo mobileOrderOrderInfo = orderList.get(i);
                MobileOrderOrderInfo mobileOrderOrderInfo2 = (MobileOrderOrderInfo) map.get(mobileOrderOrderInfo);
                if (mobileOrderOrderInfo2 != null) {
                    orderList2.add(mobileOrderOrderInfo2);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    orderList2.add(jp_tokyodisneyresort_portalapp_domain_data_MobileOrderOrderInfoRealmProxy.en(m2, (jp_tokyodisneyresort_portalapp_domain_data_MobileOrderOrderInfoRealmProxy.a) m.Y().h(MobileOrderOrderInfo.class), mobileOrderOrderInfo, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_mobileordergetorderresponserealmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static MobileOrderGetOrderResponse bn(M m, a aVar, MobileOrderGetOrderResponse mobileOrderGetOrderResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((mobileOrderGetOrderResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(mobileOrderGetOrderResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) mobileOrderGetOrderResponse;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return mobileOrderGetOrderResponse;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(mobileOrderGetOrderResponse);
        return z2 != null ? (MobileOrderGetOrderResponse) z2 : an(m, aVar, mobileOrderGetOrderResponse, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static MobileOrderGetOrderResponse dn(MobileOrderGetOrderResponse mobileOrderGetOrderResponse, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        MobileOrderGetOrderResponse mobileOrderGetOrderResponse2;
        if (i > i2 || mobileOrderGetOrderResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(mobileOrderGetOrderResponse);
        if (aVar == null) {
            mobileOrderGetOrderResponse2 = new MobileOrderGetOrderResponse();
            map.put(mobileOrderGetOrderResponse, new io.realm.internal.o.a<>(i, mobileOrderGetOrderResponse2));
        } else {
            if (i >= aVar.a) {
                return (MobileOrderGetOrderResponse) aVar.b;
            }
            MobileOrderGetOrderResponse mobileOrderGetOrderResponse3 = (MobileOrderGetOrderResponse) aVar.b;
            aVar.a = i;
            mobileOrderGetOrderResponse2 = mobileOrderGetOrderResponse3;
        }
        if (i == i2) {
            mobileOrderGetOrderResponse2.sg(null);
            return mobileOrderGetOrderResponse2;
        }
        W<MobileOrderOrderInfo> orderList = mobileOrderGetOrderResponse.getOrderList();
        W<MobileOrderOrderInfo> w = new W<>();
        mobileOrderGetOrderResponse2.sg(w);
        int i3 = i + 1;
        int size = orderList.size();
        for (int i4 = 0; i4 < size; i4++) {
            w.add(jp_tokyodisneyresort_portalapp_domain_data_MobileOrderOrderInfoRealmProxy.gn(orderList.get(i4), i3, i2, map));
        }
        return mobileOrderGetOrderResponse2;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "MobileOrderGetOrderResponse", false, 1, 0);
        bVar.a("", "orderList", RealmFieldType.LIST, "MobileOrderOrderInfo");
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, MobileOrderGetOrderResponse mobileOrderGetOrderResponse, Map<Z, Long> map) {
        if ((mobileOrderGetOrderResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(mobileOrderGetOrderResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) mobileOrderGetOrderResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(MobileOrderGetOrderResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(MobileOrderGetOrderResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(mobileOrderGetOrderResponse, Long.valueOf(jCreateRow));
        W<MobileOrderOrderInfo> orderList = mobileOrderGetOrderResponse.getOrderList();
        if (orderList != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
            for (MobileOrderOrderInfo mobileOrderOrderInfo : orderList) {
                Long lValueOf = map.get(mobileOrderOrderInfo);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_MobileOrderOrderInfoRealmProxy.jn(m, mobileOrderOrderInfo, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(MobileOrderGetOrderResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(MobileOrderGetOrderResponse.class);
        while (it.hasNext()) {
            MobileOrderGetOrderResponse mobileOrderGetOrderResponse = (MobileOrderGetOrderResponse) it.next();
            if (!map.containsKey(mobileOrderGetOrderResponse)) {
                if ((mobileOrderGetOrderResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(mobileOrderGetOrderResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) mobileOrderGetOrderResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(mobileOrderGetOrderResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(mobileOrderGetOrderResponse, Long.valueOf(jCreateRow));
                W<MobileOrderOrderInfo> orderList = mobileOrderGetOrderResponse.getOrderList();
                if (orderList != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                    for (MobileOrderOrderInfo mobileOrderOrderInfo : orderList) {
                        Long lValueOf = map.get(mobileOrderOrderInfo);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_MobileOrderOrderInfoRealmProxy.jn(m, mobileOrderOrderInfo, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, MobileOrderGetOrderResponse mobileOrderGetOrderResponse, Map<Z, Long> map) {
        if ((mobileOrderGetOrderResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(mobileOrderGetOrderResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) mobileOrderGetOrderResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(MobileOrderGetOrderResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(MobileOrderGetOrderResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(mobileOrderGetOrderResponse, Long.valueOf(jCreateRow));
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
        W<MobileOrderOrderInfo> orderList = mobileOrderGetOrderResponse.getOrderList();
        if (orderList == null || orderList.size() != osList.Y()) {
            osList.K();
            if (orderList != null) {
                for (MobileOrderOrderInfo mobileOrderOrderInfo : orderList) {
                    Long lValueOf = map.get(mobileOrderOrderInfo);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_MobileOrderOrderInfoRealmProxy.ln(m, mobileOrderOrderInfo, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = orderList.size();
            for (int i = 0; i < size; i++) {
                MobileOrderOrderInfo mobileOrderOrderInfo2 = orderList.get(i);
                Long lValueOf2 = map.get(mobileOrderOrderInfo2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_MobileOrderOrderInfoRealmProxy.ln(m, mobileOrderOrderInfo2, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(MobileOrderGetOrderResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(MobileOrderGetOrderResponse.class);
        while (it.hasNext()) {
            MobileOrderGetOrderResponse mobileOrderGetOrderResponse = (MobileOrderGetOrderResponse) it.next();
            if (!map.containsKey(mobileOrderGetOrderResponse)) {
                if ((mobileOrderGetOrderResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(mobileOrderGetOrderResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) mobileOrderGetOrderResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(mobileOrderGetOrderResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(mobileOrderGetOrderResponse, Long.valueOf(jCreateRow));
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                W<MobileOrderOrderInfo> orderList = mobileOrderGetOrderResponse.getOrderList();
                if (orderList == null || orderList.size() != osList.Y()) {
                    osList.K();
                    if (orderList != null) {
                        for (MobileOrderOrderInfo mobileOrderOrderInfo : orderList) {
                            Long lValueOf = map.get(mobileOrderOrderInfo);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_MobileOrderOrderInfoRealmProxy.ln(m, mobileOrderOrderInfo, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = orderList.size();
                    for (int i = 0; i < size; i++) {
                        MobileOrderOrderInfo mobileOrderOrderInfo2 = orderList.get(i);
                        Long lValueOf2 = map.get(mobileOrderOrderInfo2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_MobileOrderOrderInfoRealmProxy.ln(m, mobileOrderOrderInfo2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_MobileOrderGetOrderResponseRealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(MobileOrderGetOrderResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_MobileOrderGetOrderResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_mobileordergetorderresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_MobileOrderGetOrderResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_mobileordergetorderresponserealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.c != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.b = (a) dVar.c();
        J<MobileOrderGetOrderResponse> j = new J<>(this);
        this.c = j;
        j.m(dVar.e());
        this.c.n(dVar.f());
        this.c.j(dVar.b());
        this.c.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.MobileOrderGetOrderResponse, io.realm.F0
    /* JADX INFO: renamed from: nl */
    public W<MobileOrderOrderInfo> getOrderList() {
        this.c.e().i();
        W<MobileOrderOrderInfo> w = this.d;
        if (w != null) {
            return w;
        }
        W<MobileOrderOrderInfo> w2 = new W<>(MobileOrderOrderInfo.class, this.c.f().G(this.b.e), this.c.e());
        this.d = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.MobileOrderGetOrderResponse, io.realm.F0
    public void sg(W<MobileOrderOrderInfo> w) {
        int i = 0;
        if (this.c.g()) {
            if (!this.c.c() || this.c.d().contains("orderList")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.c.e();
                W<MobileOrderOrderInfo> w2 = new W<>();
                for (MobileOrderOrderInfo mobileOrderOrderInfo : w) {
                    if (mobileOrderOrderInfo == null || AbstractC1490c0.Wm(mobileOrderOrderInfo)) {
                        w2.add(mobileOrderOrderInfo);
                    } else {
                        w2.add((MobileOrderOrderInfo) m.Z0(mobileOrderOrderInfo, new EnumC1610u[0]));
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
                Z z = (MobileOrderOrderInfo) w.get(i);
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
            Z z2 = (MobileOrderOrderInfo) w.get(i);
            this.c.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.c;
    }
}
