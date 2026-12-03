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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.MobileOrderAvailableTicketResponse;
import jp.tokyodisneyresort.portalapp.domain.data.MobileOrderAvailableInfo;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_MobileOrderAvailableTicketResponseRealmProxy extends MobileOrderAvailableTicketResponse implements io.realm.internal.o, E0 {
    private static final OsObjectSchemaInfo e = en();
    private a b;
    private J<MobileOrderAvailableTicketResponse> c;
    private W<MobileOrderAvailableInfo> d;

    static final class a extends io.realm.internal.c {
        long e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.e = a("mobileOrderAvailableInfoList", "mobileOrderAvailableInfoList", osSchemaInfo.b("MobileOrderAvailableTicketResponse"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).e = ((a) cVar).e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_MobileOrderAvailableTicketResponseRealmProxy() {
        this.c.k();
    }

    public static MobileOrderAvailableTicketResponse an(M m, a aVar, MobileOrderAvailableTicketResponse mobileOrderAvailableTicketResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(mobileOrderAvailableTicketResponse);
        if (z3 != null) {
            return (MobileOrderAvailableTicketResponse) z3;
        }
        jp_tokyodisneyresort_portalapp_domain_apis_responses_MobileOrderAvailableTicketResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_mobileorderavailableticketresponserealmproxyKn = kn(m, new OsObjectBuilder(m.n1(MobileOrderAvailableTicketResponse.class), set).o1());
        map.put(mobileOrderAvailableTicketResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_mobileorderavailableticketresponserealmproxyKn);
        W<MobileOrderAvailableInfo> mobileOrderAvailableInfoList = mobileOrderAvailableTicketResponse.getMobileOrderAvailableInfoList();
        if (mobileOrderAvailableInfoList != null) {
            W<MobileOrderAvailableInfo> mobileOrderAvailableInfoList2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_mobileorderavailableticketresponserealmproxyKn.getMobileOrderAvailableInfoList();
            mobileOrderAvailableInfoList2.clear();
            int i = 0;
            while (i < mobileOrderAvailableInfoList.size()) {
                MobileOrderAvailableInfo mobileOrderAvailableInfo = mobileOrderAvailableInfoList.get(i);
                MobileOrderAvailableInfo mobileOrderAvailableInfo2 = (MobileOrderAvailableInfo) map.get(mobileOrderAvailableInfo);
                if (mobileOrderAvailableInfo2 != null) {
                    mobileOrderAvailableInfoList2.add(mobileOrderAvailableInfo2);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    mobileOrderAvailableInfoList2.add(jp_tokyodisneyresort_portalapp_domain_data_MobileOrderAvailableInfoRealmProxy.fn(m2, (jp_tokyodisneyresort_portalapp_domain_data_MobileOrderAvailableInfoRealmProxy.a) m.Y().h(MobileOrderAvailableInfo.class), mobileOrderAvailableInfo, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_mobileorderavailableticketresponserealmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static MobileOrderAvailableTicketResponse bn(M m, a aVar, MobileOrderAvailableTicketResponse mobileOrderAvailableTicketResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((mobileOrderAvailableTicketResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(mobileOrderAvailableTicketResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) mobileOrderAvailableTicketResponse;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return mobileOrderAvailableTicketResponse;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(mobileOrderAvailableTicketResponse);
        return z2 != null ? (MobileOrderAvailableTicketResponse) z2 : an(m, aVar, mobileOrderAvailableTicketResponse, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static MobileOrderAvailableTicketResponse dn(MobileOrderAvailableTicketResponse mobileOrderAvailableTicketResponse, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        MobileOrderAvailableTicketResponse mobileOrderAvailableTicketResponse2;
        if (i > i2 || mobileOrderAvailableTicketResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(mobileOrderAvailableTicketResponse);
        if (aVar == null) {
            mobileOrderAvailableTicketResponse2 = new MobileOrderAvailableTicketResponse();
            map.put(mobileOrderAvailableTicketResponse, new io.realm.internal.o.a<>(i, mobileOrderAvailableTicketResponse2));
        } else {
            if (i >= aVar.a) {
                return (MobileOrderAvailableTicketResponse) aVar.b;
            }
            MobileOrderAvailableTicketResponse mobileOrderAvailableTicketResponse3 = (MobileOrderAvailableTicketResponse) aVar.b;
            aVar.a = i;
            mobileOrderAvailableTicketResponse2 = mobileOrderAvailableTicketResponse3;
        }
        if (i == i2) {
            mobileOrderAvailableTicketResponse2.j9(null);
            return mobileOrderAvailableTicketResponse2;
        }
        W<MobileOrderAvailableInfo> mobileOrderAvailableInfoList = mobileOrderAvailableTicketResponse.getMobileOrderAvailableInfoList();
        W<MobileOrderAvailableInfo> w = new W<>();
        mobileOrderAvailableTicketResponse2.j9(w);
        int i3 = i + 1;
        int size = mobileOrderAvailableInfoList.size();
        for (int i4 = 0; i4 < size; i4++) {
            w.add(jp_tokyodisneyresort_portalapp_domain_data_MobileOrderAvailableInfoRealmProxy.hn(mobileOrderAvailableInfoList.get(i4), i3, i2, map));
        }
        return mobileOrderAvailableTicketResponse2;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "MobileOrderAvailableTicketResponse", false, 1, 0);
        bVar.a("", "mobileOrderAvailableInfoList", RealmFieldType.LIST, "MobileOrderAvailableInfo");
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, MobileOrderAvailableTicketResponse mobileOrderAvailableTicketResponse, Map<Z, Long> map) {
        if ((mobileOrderAvailableTicketResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(mobileOrderAvailableTicketResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) mobileOrderAvailableTicketResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(MobileOrderAvailableTicketResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(MobileOrderAvailableTicketResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(mobileOrderAvailableTicketResponse, Long.valueOf(jCreateRow));
        W<MobileOrderAvailableInfo> mobileOrderAvailableInfoList = mobileOrderAvailableTicketResponse.getMobileOrderAvailableInfoList();
        if (mobileOrderAvailableInfoList != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
            for (MobileOrderAvailableInfo mobileOrderAvailableInfo : mobileOrderAvailableInfoList) {
                Long lValueOf = map.get(mobileOrderAvailableInfo);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_MobileOrderAvailableInfoRealmProxy.kn(m, mobileOrderAvailableInfo, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(MobileOrderAvailableTicketResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(MobileOrderAvailableTicketResponse.class);
        while (it.hasNext()) {
            MobileOrderAvailableTicketResponse mobileOrderAvailableTicketResponse = (MobileOrderAvailableTicketResponse) it.next();
            if (!map.containsKey(mobileOrderAvailableTicketResponse)) {
                if ((mobileOrderAvailableTicketResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(mobileOrderAvailableTicketResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) mobileOrderAvailableTicketResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(mobileOrderAvailableTicketResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(mobileOrderAvailableTicketResponse, Long.valueOf(jCreateRow));
                W<MobileOrderAvailableInfo> mobileOrderAvailableInfoList = mobileOrderAvailableTicketResponse.getMobileOrderAvailableInfoList();
                if (mobileOrderAvailableInfoList != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                    for (MobileOrderAvailableInfo mobileOrderAvailableInfo : mobileOrderAvailableInfoList) {
                        Long lValueOf = map.get(mobileOrderAvailableInfo);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_MobileOrderAvailableInfoRealmProxy.kn(m, mobileOrderAvailableInfo, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, MobileOrderAvailableTicketResponse mobileOrderAvailableTicketResponse, Map<Z, Long> map) {
        if ((mobileOrderAvailableTicketResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(mobileOrderAvailableTicketResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) mobileOrderAvailableTicketResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(MobileOrderAvailableTicketResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(MobileOrderAvailableTicketResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(mobileOrderAvailableTicketResponse, Long.valueOf(jCreateRow));
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
        W<MobileOrderAvailableInfo> mobileOrderAvailableInfoList = mobileOrderAvailableTicketResponse.getMobileOrderAvailableInfoList();
        if (mobileOrderAvailableInfoList == null || mobileOrderAvailableInfoList.size() != osList.Y()) {
            osList.K();
            if (mobileOrderAvailableInfoList != null) {
                for (MobileOrderAvailableInfo mobileOrderAvailableInfo : mobileOrderAvailableInfoList) {
                    Long lValueOf = map.get(mobileOrderAvailableInfo);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_MobileOrderAvailableInfoRealmProxy.mn(m, mobileOrderAvailableInfo, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = mobileOrderAvailableInfoList.size();
            for (int i = 0; i < size; i++) {
                MobileOrderAvailableInfo mobileOrderAvailableInfo2 = mobileOrderAvailableInfoList.get(i);
                Long lValueOf2 = map.get(mobileOrderAvailableInfo2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_MobileOrderAvailableInfoRealmProxy.mn(m, mobileOrderAvailableInfo2, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(MobileOrderAvailableTicketResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(MobileOrderAvailableTicketResponse.class);
        while (it.hasNext()) {
            MobileOrderAvailableTicketResponse mobileOrderAvailableTicketResponse = (MobileOrderAvailableTicketResponse) it.next();
            if (!map.containsKey(mobileOrderAvailableTicketResponse)) {
                if ((mobileOrderAvailableTicketResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(mobileOrderAvailableTicketResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) mobileOrderAvailableTicketResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(mobileOrderAvailableTicketResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(mobileOrderAvailableTicketResponse, Long.valueOf(jCreateRow));
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                W<MobileOrderAvailableInfo> mobileOrderAvailableInfoList = mobileOrderAvailableTicketResponse.getMobileOrderAvailableInfoList();
                if (mobileOrderAvailableInfoList == null || mobileOrderAvailableInfoList.size() != osList.Y()) {
                    osList.K();
                    if (mobileOrderAvailableInfoList != null) {
                        for (MobileOrderAvailableInfo mobileOrderAvailableInfo : mobileOrderAvailableInfoList) {
                            Long lValueOf = map.get(mobileOrderAvailableInfo);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_MobileOrderAvailableInfoRealmProxy.mn(m, mobileOrderAvailableInfo, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = mobileOrderAvailableInfoList.size();
                    for (int i = 0; i < size; i++) {
                        MobileOrderAvailableInfo mobileOrderAvailableInfo2 = mobileOrderAvailableInfoList.get(i);
                        Long lValueOf2 = map.get(mobileOrderAvailableInfo2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_MobileOrderAvailableInfoRealmProxy.mn(m, mobileOrderAvailableInfo2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_MobileOrderAvailableTicketResponseRealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(MobileOrderAvailableTicketResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_MobileOrderAvailableTicketResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_mobileorderavailableticketresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_MobileOrderAvailableTicketResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_mobileorderavailableticketresponserealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.c != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.b = (a) dVar.c();
        J<MobileOrderAvailableTicketResponse> j = new J<>(this);
        this.c = j;
        j.m(dVar.e());
        this.c.n(dVar.f());
        this.c.j(dVar.b());
        this.c.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.MobileOrderAvailableTicketResponse, io.realm.E0
    public void j9(W<MobileOrderAvailableInfo> w) {
        int i = 0;
        if (this.c.g()) {
            if (!this.c.c() || this.c.d().contains("mobileOrderAvailableInfoList")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.c.e();
                W<MobileOrderAvailableInfo> w2 = new W<>();
                for (MobileOrderAvailableInfo mobileOrderAvailableInfo : w) {
                    if (mobileOrderAvailableInfo == null || AbstractC1490c0.Wm(mobileOrderAvailableInfo)) {
                        w2.add(mobileOrderAvailableInfo);
                    } else {
                        w2.add((MobileOrderAvailableInfo) m.Z0(mobileOrderAvailableInfo, new EnumC1610u[0]));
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
                Z z = (MobileOrderAvailableInfo) w.get(i);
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
            Z z2 = (MobileOrderAvailableInfo) w.get(i);
            this.c.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.MobileOrderAvailableTicketResponse, io.realm.E0
    /* JADX INFO: renamed from: wc */
    public W<MobileOrderAvailableInfo> getMobileOrderAvailableInfoList() {
        this.c.e().i();
        W<MobileOrderAvailableInfo> w = this.d;
        if (w != null) {
            return w;
        }
        W<MobileOrderAvailableInfo> w2 = new W<>(MobileOrderAvailableInfo.class, this.c.f().G(this.b.e), this.c.e());
        this.d = w2;
        return w2;
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.c;
    }
}
