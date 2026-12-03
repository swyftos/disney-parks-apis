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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderResponse;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderResponseRealmProxy extends PhotoOrderResponse implements io.realm.internal.o, X0 {
    private static final OsObjectSchemaInfo e = en();
    private a b;
    private J<PhotoOrderResponse> c;
    private W<PhotoOrderHistory> d;

    static final class a extends io.realm.internal.c {
        long e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.e = a("orders", "orders", osSchemaInfo.b("PhotoOrderResponse"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).e = ((a) cVar).e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderResponseRealmProxy() {
        this.c.k();
    }

    public static PhotoOrderResponse an(M m, a aVar, PhotoOrderResponse photoOrderResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(photoOrderResponse);
        if (z3 != null) {
            return (PhotoOrderResponse) z3;
        }
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photoorderresponserealmproxyKn = kn(m, new OsObjectBuilder(m.n1(PhotoOrderResponse.class), set).o1());
        map.put(photoOrderResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_photoorderresponserealmproxyKn);
        W<PhotoOrderHistory> orders = photoOrderResponse.getOrders();
        if (orders != null) {
            W<PhotoOrderHistory> orders2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_photoorderresponserealmproxyKn.getOrders();
            orders2.clear();
            int i = 0;
            while (i < orders.size()) {
                PhotoOrderHistory photoOrderHistory = orders.get(i);
                PhotoOrderHistory photoOrderHistory2 = (PhotoOrderHistory) map.get(photoOrderHistory);
                if (photoOrderHistory2 != null) {
                    orders2.add(photoOrderHistory2);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    orders2.add(jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderHistoryRealmProxy.qn(m2, (jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderHistoryRealmProxy.a) m.Y().h(PhotoOrderHistory.class), photoOrderHistory, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photoorderresponserealmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoOrderResponse bn(M m, a aVar, PhotoOrderResponse photoOrderResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((photoOrderResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoOrderResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoOrderResponse;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return photoOrderResponse;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(photoOrderResponse);
        return z2 != null ? (PhotoOrderResponse) z2 : an(m, aVar, photoOrderResponse, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoOrderResponse dn(PhotoOrderResponse photoOrderResponse, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PhotoOrderResponse photoOrderResponse2;
        if (i > i2 || photoOrderResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(photoOrderResponse);
        if (aVar == null) {
            photoOrderResponse2 = new PhotoOrderResponse();
            map.put(photoOrderResponse, new io.realm.internal.o.a<>(i, photoOrderResponse2));
        } else {
            if (i >= aVar.a) {
                return (PhotoOrderResponse) aVar.b;
            }
            PhotoOrderResponse photoOrderResponse3 = (PhotoOrderResponse) aVar.b;
            aVar.a = i;
            photoOrderResponse2 = photoOrderResponse3;
        }
        if (i == i2) {
            photoOrderResponse2.F8(null);
            return photoOrderResponse2;
        }
        W<PhotoOrderHistory> orders = photoOrderResponse.getOrders();
        W<PhotoOrderHistory> w = new W<>();
        photoOrderResponse2.F8(w);
        int i3 = i + 1;
        int size = orders.size();
        for (int i4 = 0; i4 < size; i4++) {
            w.add(jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderHistoryRealmProxy.sn(orders.get(i4), i3, i2, map));
        }
        return photoOrderResponse2;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PhotoOrderResponse", false, 1, 0);
        bVar.a("", "orders", RealmFieldType.LIST, "PhotoOrderHistory");
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, PhotoOrderResponse photoOrderResponse, Map<Z, Long> map) {
        if ((photoOrderResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoOrderResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoOrderResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoOrderResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoOrderResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoOrderResponse, Long.valueOf(jCreateRow));
        W<PhotoOrderHistory> orders = photoOrderResponse.getOrders();
        if (orders != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
            for (PhotoOrderHistory photoOrderHistory : orders) {
                Long lValueOf = map.get(photoOrderHistory);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderHistoryRealmProxy.vn(m, photoOrderHistory, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoOrderResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoOrderResponse.class);
        while (it.hasNext()) {
            PhotoOrderResponse photoOrderResponse = (PhotoOrderResponse) it.next();
            if (!map.containsKey(photoOrderResponse)) {
                if ((photoOrderResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoOrderResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoOrderResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoOrderResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoOrderResponse, Long.valueOf(jCreateRow));
                W<PhotoOrderHistory> orders = photoOrderResponse.getOrders();
                if (orders != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                    for (PhotoOrderHistory photoOrderHistory : orders) {
                        Long lValueOf = map.get(photoOrderHistory);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderHistoryRealmProxy.vn(m, photoOrderHistory, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, PhotoOrderResponse photoOrderResponse, Map<Z, Long> map) {
        if ((photoOrderResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoOrderResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoOrderResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoOrderResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoOrderResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoOrderResponse, Long.valueOf(jCreateRow));
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
        W<PhotoOrderHistory> orders = photoOrderResponse.getOrders();
        if (orders == null || orders.size() != osList.Y()) {
            osList.K();
            if (orders != null) {
                for (PhotoOrderHistory photoOrderHistory : orders) {
                    Long lValueOf = map.get(photoOrderHistory);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderHistoryRealmProxy.xn(m, photoOrderHistory, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = orders.size();
            for (int i = 0; i < size; i++) {
                PhotoOrderHistory photoOrderHistory2 = orders.get(i);
                Long lValueOf2 = map.get(photoOrderHistory2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderHistoryRealmProxy.xn(m, photoOrderHistory2, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoOrderResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoOrderResponse.class);
        while (it.hasNext()) {
            PhotoOrderResponse photoOrderResponse = (PhotoOrderResponse) it.next();
            if (!map.containsKey(photoOrderResponse)) {
                if ((photoOrderResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoOrderResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoOrderResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoOrderResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoOrderResponse, Long.valueOf(jCreateRow));
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                W<PhotoOrderHistory> orders = photoOrderResponse.getOrders();
                if (orders == null || orders.size() != osList.Y()) {
                    osList.K();
                    if (orders != null) {
                        for (PhotoOrderHistory photoOrderHistory : orders) {
                            Long lValueOf = map.get(photoOrderHistory);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderHistoryRealmProxy.xn(m, photoOrderHistory, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = orders.size();
                    for (int i = 0; i < size; i++) {
                        PhotoOrderHistory photoOrderHistory2 = orders.get(i);
                        Long lValueOf2 = map.get(photoOrderHistory2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderHistoryRealmProxy.xn(m, photoOrderHistory2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderResponseRealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PhotoOrderResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photoorderresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photoorderresponserealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderResponse, io.realm.X0
    public void F8(W<PhotoOrderHistory> w) {
        int i = 0;
        if (this.c.g()) {
            if (!this.c.c() || this.c.d().contains("orders")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.c.e();
                W<PhotoOrderHistory> w2 = new W<>();
                for (PhotoOrderHistory photoOrderHistory : w) {
                    if (photoOrderHistory == null || AbstractC1490c0.Wm(photoOrderHistory)) {
                        w2.add(photoOrderHistory);
                    } else {
                        w2.add((PhotoOrderHistory) m.Z0(photoOrderHistory, new EnumC1610u[0]));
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
                Z z = (PhotoOrderHistory) w.get(i);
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
            Z z2 = (PhotoOrderHistory) w.get(i);
            this.c.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.c != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.b = (a) dVar.c();
        J<PhotoOrderResponse> j = new J<>(this);
        this.c = j;
        j.m(dVar.e());
        this.c.n(dVar.f());
        this.c.j(dVar.b());
        this.c.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderResponse, io.realm.X0
    /* JADX INFO: renamed from: ni */
    public W<PhotoOrderHistory> getOrders() {
        this.c.e().i();
        W<PhotoOrderHistory> w = this.d;
        if (w != null) {
            return w;
        }
        W<PhotoOrderHistory> w2 = new W<>(PhotoOrderHistory.class, this.c.f().G(this.b.e), this.c.e());
        this.d = w2;
        return w2;
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.c;
    }
}
