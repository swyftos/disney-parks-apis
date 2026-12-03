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
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterByCategoryV2;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterV3;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterV3RealmProxy extends PremierAccessMasterV3 implements io.realm.internal.o, InterfaceC1578n3 {
    private static final OsObjectSchemaInfo e = en();
    private a b;
    private J<PremierAccessMasterV3> c;
    private W<PremierAccessMasterByCategoryV2> d;

    static final class a extends io.realm.internal.c {
        long e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.e = a("categories", "categories", osSchemaInfo.b("PremierAccessMasterV3"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).e = ((a) cVar).e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterV3RealmProxy() {
        this.c.k();
    }

    public static PremierAccessMasterV3 an(M m, a aVar, PremierAccessMasterV3 premierAccessMasterV3, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(premierAccessMasterV3);
        if (z3 != null) {
            return (PremierAccessMasterV3) z3;
        }
        jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterV3RealmProxy jp_tokyodisneyresort_portalapp_domain_data_premieraccessmasterv3realmproxyKn = kn(m, new OsObjectBuilder(m.n1(PremierAccessMasterV3.class), set).o1());
        map.put(premierAccessMasterV3, jp_tokyodisneyresort_portalapp_domain_data_premieraccessmasterv3realmproxyKn);
        W<PremierAccessMasterByCategoryV2> categories = premierAccessMasterV3.getCategories();
        if (categories != null) {
            W<PremierAccessMasterByCategoryV2> categories2 = jp_tokyodisneyresort_portalapp_domain_data_premieraccessmasterv3realmproxyKn.getCategories();
            categories2.clear();
            int i = 0;
            while (i < categories.size()) {
                PremierAccessMasterByCategoryV2 premierAccessMasterByCategoryV2 = categories.get(i);
                PremierAccessMasterByCategoryV2 premierAccessMasterByCategoryV3 = (PremierAccessMasterByCategoryV2) map.get(premierAccessMasterByCategoryV2);
                if (premierAccessMasterByCategoryV3 != null) {
                    categories2.add(premierAccessMasterByCategoryV3);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    categories2.add(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterByCategoryV2RealmProxy.dn(m2, (jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterByCategoryV2RealmProxy.a) m.Y().h(PremierAccessMasterByCategoryV2.class), premierAccessMasterByCategoryV2, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_data_premieraccessmasterv3realmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PremierAccessMasterV3 bn(M m, a aVar, PremierAccessMasterV3 premierAccessMasterV3, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((premierAccessMasterV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessMasterV3)) {
            io.realm.internal.o oVar = (io.realm.internal.o) premierAccessMasterV3;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return premierAccessMasterV3;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(premierAccessMasterV3);
        return z2 != null ? (PremierAccessMasterV3) z2 : an(m, aVar, premierAccessMasterV3, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PremierAccessMasterV3 dn(PremierAccessMasterV3 premierAccessMasterV3, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PremierAccessMasterV3 premierAccessMasterV4;
        if (i > i2 || premierAccessMasterV3 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(premierAccessMasterV3);
        if (aVar == null) {
            premierAccessMasterV4 = new PremierAccessMasterV3();
            map.put(premierAccessMasterV3, new io.realm.internal.o.a<>(i, premierAccessMasterV4));
        } else {
            if (i >= aVar.a) {
                return (PremierAccessMasterV3) aVar.b;
            }
            PremierAccessMasterV3 premierAccessMasterV5 = (PremierAccessMasterV3) aVar.b;
            aVar.a = i;
            premierAccessMasterV4 = premierAccessMasterV5;
        }
        if (i == i2) {
            premierAccessMasterV4.J1(null);
            return premierAccessMasterV4;
        }
        W<PremierAccessMasterByCategoryV2> categories = premierAccessMasterV3.getCategories();
        W<PremierAccessMasterByCategoryV2> w = new W<>();
        premierAccessMasterV4.J1(w);
        int i3 = i + 1;
        int size = categories.size();
        for (int i4 = 0; i4 < size; i4++) {
            w.add(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterByCategoryV2RealmProxy.fn(categories.get(i4), i3, i2, map));
        }
        return premierAccessMasterV4;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PremierAccessMasterV3", false, 1, 0);
        bVar.a("", "categories", RealmFieldType.LIST, "PremierAccessMasterByCategoryV2");
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, PremierAccessMasterV3 premierAccessMasterV3, Map<Z, Long> map) {
        if ((premierAccessMasterV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessMasterV3)) {
            io.realm.internal.o oVar = (io.realm.internal.o) premierAccessMasterV3;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PremierAccessMasterV3.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PremierAccessMasterV3.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(premierAccessMasterV3, Long.valueOf(jCreateRow));
        W<PremierAccessMasterByCategoryV2> categories = premierAccessMasterV3.getCategories();
        if (categories != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
            for (PremierAccessMasterByCategoryV2 premierAccessMasterByCategoryV2 : categories) {
                Long lValueOf = map.get(premierAccessMasterByCategoryV2);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterByCategoryV2RealmProxy.in(m, premierAccessMasterByCategoryV2, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PremierAccessMasterV3.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PremierAccessMasterV3.class);
        while (it.hasNext()) {
            PremierAccessMasterV3 premierAccessMasterV3 = (PremierAccessMasterV3) it.next();
            if (!map.containsKey(premierAccessMasterV3)) {
                if ((premierAccessMasterV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessMasterV3)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) premierAccessMasterV3;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(premierAccessMasterV3, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(premierAccessMasterV3, Long.valueOf(jCreateRow));
                W<PremierAccessMasterByCategoryV2> categories = premierAccessMasterV3.getCategories();
                if (categories != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                    for (PremierAccessMasterByCategoryV2 premierAccessMasterByCategoryV2 : categories) {
                        Long lValueOf = map.get(premierAccessMasterByCategoryV2);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterByCategoryV2RealmProxy.in(m, premierAccessMasterByCategoryV2, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, PremierAccessMasterV3 premierAccessMasterV3, Map<Z, Long> map) {
        if ((premierAccessMasterV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessMasterV3)) {
            io.realm.internal.o oVar = (io.realm.internal.o) premierAccessMasterV3;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PremierAccessMasterV3.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PremierAccessMasterV3.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(premierAccessMasterV3, Long.valueOf(jCreateRow));
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
        W<PremierAccessMasterByCategoryV2> categories = premierAccessMasterV3.getCategories();
        if (categories == null || categories.size() != osList.Y()) {
            osList.K();
            if (categories != null) {
                for (PremierAccessMasterByCategoryV2 premierAccessMasterByCategoryV2 : categories) {
                    Long lValueOf = map.get(premierAccessMasterByCategoryV2);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterByCategoryV2RealmProxy.kn(m, premierAccessMasterByCategoryV2, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = categories.size();
            for (int i = 0; i < size; i++) {
                PremierAccessMasterByCategoryV2 premierAccessMasterByCategoryV3 = categories.get(i);
                Long lValueOf2 = map.get(premierAccessMasterByCategoryV3);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterByCategoryV2RealmProxy.kn(m, premierAccessMasterByCategoryV3, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PremierAccessMasterV3.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PremierAccessMasterV3.class);
        while (it.hasNext()) {
            PremierAccessMasterV3 premierAccessMasterV3 = (PremierAccessMasterV3) it.next();
            if (!map.containsKey(premierAccessMasterV3)) {
                if ((premierAccessMasterV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessMasterV3)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) premierAccessMasterV3;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(premierAccessMasterV3, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(premierAccessMasterV3, Long.valueOf(jCreateRow));
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                W<PremierAccessMasterByCategoryV2> categories = premierAccessMasterV3.getCategories();
                if (categories == null || categories.size() != osList.Y()) {
                    osList.K();
                    if (categories != null) {
                        for (PremierAccessMasterByCategoryV2 premierAccessMasterByCategoryV2 : categories) {
                            Long lValueOf = map.get(premierAccessMasterByCategoryV2);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterByCategoryV2RealmProxy.kn(m, premierAccessMasterByCategoryV2, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = categories.size();
                    for (int i = 0; i < size; i++) {
                        PremierAccessMasterByCategoryV2 premierAccessMasterByCategoryV3 = categories.get(i);
                        Long lValueOf2 = map.get(premierAccessMasterByCategoryV3);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterByCategoryV2RealmProxy.kn(m, premierAccessMasterByCategoryV3, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterV3RealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PremierAccessMasterV3.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterV3RealmProxy jp_tokyodisneyresort_portalapp_domain_data_premieraccessmasterv3realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterV3RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_premieraccessmasterv3realmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterV3, io.realm.InterfaceC1578n3
    public void J1(W<PremierAccessMasterByCategoryV2> w) {
        int i = 0;
        if (this.c.g()) {
            if (!this.c.c() || this.c.d().contains("categories")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.c.e();
                W<PremierAccessMasterByCategoryV2> w2 = new W<>();
                for (PremierAccessMasterByCategoryV2 premierAccessMasterByCategoryV2 : w) {
                    if (premierAccessMasterByCategoryV2 == null || AbstractC1490c0.Wm(premierAccessMasterByCategoryV2)) {
                        w2.add(premierAccessMasterByCategoryV2);
                    } else {
                        w2.add((PremierAccessMasterByCategoryV2) m.Z0(premierAccessMasterByCategoryV2, new EnumC1610u[0]));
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
                Z z = (PremierAccessMasterByCategoryV2) w.get(i);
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
            Z z2 = (PremierAccessMasterByCategoryV2) w.get(i);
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
        J<PremierAccessMasterV3> j = new J<>(this);
        this.c = j;
        j.m(dVar.e());
        this.c.n(dVar.f());
        this.c.j(dVar.b());
        this.c.l(dVar.d());
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.c;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterV3, io.realm.InterfaceC1578n3
    /* JADX INFO: renamed from: y1 */
    public W<PremierAccessMasterByCategoryV2> getCategories() {
        this.c.e().i();
        W<PremierAccessMasterByCategoryV2> w = this.d;
        if (w != null) {
            return w;
        }
        W<PremierAccessMasterByCategoryV2> w2 = new W<>(PremierAccessMasterByCategoryV2.class, this.c.f().G(this.b.e), this.c.e());
        this.d = w2;
        return w2;
    }
}
