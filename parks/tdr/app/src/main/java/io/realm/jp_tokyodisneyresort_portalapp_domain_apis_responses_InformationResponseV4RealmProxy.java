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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.InformationResponseV4;
import jp.tokyodisneyresort.portalapp.domain.data.InformationV4;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_InformationResponseV4RealmProxy extends InformationResponseV4 implements io.realm.internal.o, D0 {
    private static final OsObjectSchemaInfo e = fn();
    private a b;
    private J<InformationResponseV4> c;
    private W<InformationV4> d;

    static final class a extends io.realm.internal.c {
        long e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.e = a("news", "news", osSchemaInfo.b("InformationResponseV4"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).e = ((a) cVar).e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_InformationResponseV4RealmProxy() {
        this.c.k();
    }

    public static InformationResponseV4 bn(M m, a aVar, InformationResponseV4 informationResponseV4, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(informationResponseV4);
        if (z3 != null) {
            return (InformationResponseV4) z3;
        }
        jp_tokyodisneyresort_portalapp_domain_apis_responses_InformationResponseV4RealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_informationresponsev4realmproxyLn = ln(m, new OsObjectBuilder(m.n1(InformationResponseV4.class), set).o1());
        map.put(informationResponseV4, jp_tokyodisneyresort_portalapp_domain_apis_responses_informationresponsev4realmproxyLn);
        W<InformationV4> news = informationResponseV4.getNews();
        if (news != null) {
            W<InformationV4> news2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_informationresponsev4realmproxyLn.getNews();
            news2.clear();
            int i = 0;
            while (i < news.size()) {
                InformationV4 informationV4 = news.get(i);
                InformationV4 informationV5 = (InformationV4) map.get(informationV4);
                if (informationV5 != null) {
                    news2.add(informationV5);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    news2.add(jp_tokyodisneyresort_portalapp_domain_data_InformationV4RealmProxy.dn(m2, (jp_tokyodisneyresort_portalapp_domain_data_InformationV4RealmProxy.a) m.Y().h(InformationV4.class), informationV4, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_informationresponsev4realmproxyLn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static InformationResponseV4 cn(M m, a aVar, InformationResponseV4 informationResponseV4, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((informationResponseV4 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(informationResponseV4)) {
            io.realm.internal.o oVar = (io.realm.internal.o) informationResponseV4;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return informationResponseV4;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(informationResponseV4);
        return z2 != null ? (InformationResponseV4) z2 : bn(m, aVar, informationResponseV4, z, map, set);
    }

    public static a dn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static InformationResponseV4 en(InformationResponseV4 informationResponseV4, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        InformationResponseV4 informationResponseV5;
        if (i > i2 || informationResponseV4 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(informationResponseV4);
        if (aVar == null) {
            informationResponseV5 = new InformationResponseV4();
            map.put(informationResponseV4, new io.realm.internal.o.a<>(i, informationResponseV5));
        } else {
            if (i >= aVar.a) {
                return (InformationResponseV4) aVar.b;
            }
            InformationResponseV4 informationResponseV6 = (InformationResponseV4) aVar.b;
            aVar.a = i;
            informationResponseV5 = informationResponseV6;
        }
        if (i == i2) {
            informationResponseV5.Sg(null);
            return informationResponseV5;
        }
        W<InformationV4> news = informationResponseV4.getNews();
        W<InformationV4> w = new W<>();
        informationResponseV5.Sg(w);
        int i3 = i + 1;
        int size = news.size();
        for (int i4 = 0; i4 < size; i4++) {
            w.add(jp_tokyodisneyresort_portalapp_domain_data_InformationV4RealmProxy.fn(news.get(i4), i3, i2, map));
        }
        return informationResponseV5;
    }

    private static OsObjectSchemaInfo fn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "InformationResponseV4", false, 1, 0);
        bVar.a("", "news", RealmFieldType.LIST, "InformationV4");
        return bVar.d();
    }

    public static OsObjectSchemaInfo gn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, InformationResponseV4 informationResponseV4, Map<Z, Long> map) {
        if ((informationResponseV4 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(informationResponseV4)) {
            io.realm.internal.o oVar = (io.realm.internal.o) informationResponseV4;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(InformationResponseV4.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(InformationResponseV4.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(informationResponseV4, Long.valueOf(jCreateRow));
        W<InformationV4> news = informationResponseV4.getNews();
        if (news != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
            for (InformationV4 informationV4 : news) {
                Long lValueOf = map.get(informationV4);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_InformationV4RealmProxy.in(m, informationV4, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(InformationResponseV4.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(InformationResponseV4.class);
        while (it.hasNext()) {
            InformationResponseV4 informationResponseV4 = (InformationResponseV4) it.next();
            if (!map.containsKey(informationResponseV4)) {
                if ((informationResponseV4 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(informationResponseV4)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) informationResponseV4;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(informationResponseV4, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(informationResponseV4, Long.valueOf(jCreateRow));
                W<InformationV4> news = informationResponseV4.getNews();
                if (news != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                    for (InformationV4 informationV4 : news) {
                        Long lValueOf = map.get(informationV4);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_InformationV4RealmProxy.in(m, informationV4, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, InformationResponseV4 informationResponseV4, Map<Z, Long> map) {
        if ((informationResponseV4 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(informationResponseV4)) {
            io.realm.internal.o oVar = (io.realm.internal.o) informationResponseV4;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(InformationResponseV4.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(InformationResponseV4.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(informationResponseV4, Long.valueOf(jCreateRow));
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
        W<InformationV4> news = informationResponseV4.getNews();
        if (news == null || news.size() != osList.Y()) {
            osList.K();
            if (news != null) {
                for (InformationV4 informationV4 : news) {
                    Long lValueOf = map.get(informationV4);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_InformationV4RealmProxy.kn(m, informationV4, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = news.size();
            for (int i = 0; i < size; i++) {
                InformationV4 informationV5 = news.get(i);
                Long lValueOf2 = map.get(informationV5);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_InformationV4RealmProxy.kn(m, informationV5, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(InformationResponseV4.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(InformationResponseV4.class);
        while (it.hasNext()) {
            InformationResponseV4 informationResponseV4 = (InformationResponseV4) it.next();
            if (!map.containsKey(informationResponseV4)) {
                if ((informationResponseV4 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(informationResponseV4)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) informationResponseV4;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(informationResponseV4, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(informationResponseV4, Long.valueOf(jCreateRow));
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                W<InformationV4> news = informationResponseV4.getNews();
                if (news == null || news.size() != osList.Y()) {
                    osList.K();
                    if (news != null) {
                        for (InformationV4 informationV4 : news) {
                            Long lValueOf = map.get(informationV4);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_InformationV4RealmProxy.kn(m, informationV4, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = news.size();
                    for (int i = 0; i < size; i++) {
                        InformationV4 informationV5 = news.get(i);
                        Long lValueOf2 = map.get(informationV5);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_InformationV4RealmProxy.kn(m, informationV5, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_InformationResponseV4RealmProxy ln(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(InformationResponseV4.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_InformationResponseV4RealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_informationresponsev4realmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_InformationResponseV4RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_informationresponsev4realmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.InformationResponseV4, io.realm.D0
    /* JADX INFO: renamed from: Gd */
    public W<InformationV4> getNews() {
        this.c.e().i();
        W<InformationV4> w = this.d;
        if (w != null) {
            return w;
        }
        W<InformationV4> w2 = new W<>(InformationV4.class, this.c.f().G(this.b.e), this.c.e());
        this.d = w2;
        return w2;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.c != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.b = (a) dVar.c();
        J<InformationResponseV4> j = new J<>(this);
        this.c = j;
        j.m(dVar.e());
        this.c.n(dVar.f());
        this.c.j(dVar.b());
        this.c.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.InformationResponseV4, io.realm.D0
    public void Sg(W<InformationV4> w) {
        int i = 0;
        if (this.c.g()) {
            if (!this.c.c() || this.c.d().contains("news")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.c.e();
                W<InformationV4> w2 = new W<>();
                for (InformationV4 informationV4 : w) {
                    if (informationV4 == null || AbstractC1490c0.Wm(informationV4)) {
                        w2.add(informationV4);
                    } else {
                        w2.add((InformationV4) m.b1(informationV4, new EnumC1610u[0]));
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
                Z z = (InformationV4) w.get(i);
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
            Z z2 = (InformationV4) w.get(i);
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
