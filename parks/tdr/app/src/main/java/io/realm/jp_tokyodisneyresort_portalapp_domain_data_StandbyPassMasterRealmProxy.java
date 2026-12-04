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
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassCategory;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassMaster;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_StandbyPassMasterRealmProxy extends StandbyPassMaster implements io.realm.internal.o, InterfaceC1530i4 {
    private static final OsObjectSchemaInfo e = en();
    private a b;
    private J<StandbyPassMaster> c;
    private W<StandbyPassCategory> d;

    static final class a extends io.realm.internal.c {
        long e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.e = a("categories", "categories", osSchemaInfo.b("StandbyPassMaster"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).e = ((a) cVar).e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_StandbyPassMasterRealmProxy() {
        this.c.k();
    }

    public static StandbyPassMaster an(M m, a aVar, StandbyPassMaster standbyPassMaster, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(standbyPassMaster);
        if (z3 != null) {
            return (StandbyPassMaster) z3;
        }
        jp_tokyodisneyresort_portalapp_domain_data_StandbyPassMasterRealmProxy jp_tokyodisneyresort_portalapp_domain_data_standbypassmasterrealmproxyKn = kn(m, new OsObjectBuilder(m.n1(StandbyPassMaster.class), set).o1());
        map.put(standbyPassMaster, jp_tokyodisneyresort_portalapp_domain_data_standbypassmasterrealmproxyKn);
        W<StandbyPassCategory> categories = standbyPassMaster.getCategories();
        if (categories != null) {
            W<StandbyPassCategory> categories2 = jp_tokyodisneyresort_portalapp_domain_data_standbypassmasterrealmproxyKn.getCategories();
            categories2.clear();
            int i = 0;
            while (i < categories.size()) {
                StandbyPassCategory standbyPassCategory = categories.get(i);
                StandbyPassCategory standbyPassCategory2 = (StandbyPassCategory) map.get(standbyPassCategory);
                if (standbyPassCategory2 != null) {
                    categories2.add(standbyPassCategory2);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    categories2.add(jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCategoryRealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCategoryRealmProxy.a) m.Y().h(StandbyPassCategory.class), standbyPassCategory, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_data_standbypassmasterrealmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static StandbyPassMaster bn(M m, a aVar, StandbyPassMaster standbyPassMaster, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((standbyPassMaster instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassMaster)) {
            io.realm.internal.o oVar = (io.realm.internal.o) standbyPassMaster;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return standbyPassMaster;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(standbyPassMaster);
        return z2 != null ? (StandbyPassMaster) z2 : an(m, aVar, standbyPassMaster, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static StandbyPassMaster dn(StandbyPassMaster standbyPassMaster, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        StandbyPassMaster standbyPassMaster2;
        if (i > i2 || standbyPassMaster == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(standbyPassMaster);
        if (aVar == null) {
            standbyPassMaster2 = new StandbyPassMaster();
            map.put(standbyPassMaster, new io.realm.internal.o.a<>(i, standbyPassMaster2));
        } else {
            if (i >= aVar.a) {
                return (StandbyPassMaster) aVar.b;
            }
            StandbyPassMaster standbyPassMaster3 = (StandbyPassMaster) aVar.b;
            aVar.a = i;
            standbyPassMaster2 = standbyPassMaster3;
        }
        if (i == i2) {
            standbyPassMaster2.J1(null);
            return standbyPassMaster2;
        }
        W<StandbyPassCategory> categories = standbyPassMaster.getCategories();
        W<StandbyPassCategory> w = new W<>();
        standbyPassMaster2.J1(w);
        int i3 = i + 1;
        int size = categories.size();
        for (int i4 = 0; i4 < size; i4++) {
            w.add(jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCategoryRealmProxy.en(categories.get(i4), i3, i2, map));
        }
        return standbyPassMaster2;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "StandbyPassMaster", false, 1, 0);
        bVar.a("", "categories", RealmFieldType.LIST, "StandbyPassCategory");
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, StandbyPassMaster standbyPassMaster, Map<Z, Long> map) {
        if ((standbyPassMaster instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassMaster)) {
            io.realm.internal.o oVar = (io.realm.internal.o) standbyPassMaster;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(StandbyPassMaster.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassMaster.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(standbyPassMaster, Long.valueOf(jCreateRow));
        W<StandbyPassCategory> categories = standbyPassMaster.getCategories();
        if (categories != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
            for (StandbyPassCategory standbyPassCategory : categories) {
                Long lValueOf = map.get(standbyPassCategory);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCategoryRealmProxy.hn(m, standbyPassCategory, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(StandbyPassMaster.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassMaster.class);
        while (it.hasNext()) {
            StandbyPassMaster standbyPassMaster = (StandbyPassMaster) it.next();
            if (!map.containsKey(standbyPassMaster)) {
                if ((standbyPassMaster instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassMaster)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) standbyPassMaster;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(standbyPassMaster, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(standbyPassMaster, Long.valueOf(jCreateRow));
                W<StandbyPassCategory> categories = standbyPassMaster.getCategories();
                if (categories != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                    for (StandbyPassCategory standbyPassCategory : categories) {
                        Long lValueOf = map.get(standbyPassCategory);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCategoryRealmProxy.hn(m, standbyPassCategory, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, StandbyPassMaster standbyPassMaster, Map<Z, Long> map) {
        if ((standbyPassMaster instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassMaster)) {
            io.realm.internal.o oVar = (io.realm.internal.o) standbyPassMaster;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(StandbyPassMaster.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassMaster.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(standbyPassMaster, Long.valueOf(jCreateRow));
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
        W<StandbyPassCategory> categories = standbyPassMaster.getCategories();
        if (categories == null || categories.size() != osList.Y()) {
            osList.K();
            if (categories != null) {
                for (StandbyPassCategory standbyPassCategory : categories) {
                    Long lValueOf = map.get(standbyPassCategory);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCategoryRealmProxy.jn(m, standbyPassCategory, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = categories.size();
            for (int i = 0; i < size; i++) {
                StandbyPassCategory standbyPassCategory2 = categories.get(i);
                Long lValueOf2 = map.get(standbyPassCategory2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCategoryRealmProxy.jn(m, standbyPassCategory2, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(StandbyPassMaster.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassMaster.class);
        while (it.hasNext()) {
            StandbyPassMaster standbyPassMaster = (StandbyPassMaster) it.next();
            if (!map.containsKey(standbyPassMaster)) {
                if ((standbyPassMaster instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassMaster)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) standbyPassMaster;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(standbyPassMaster, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(standbyPassMaster, Long.valueOf(jCreateRow));
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                W<StandbyPassCategory> categories = standbyPassMaster.getCategories();
                if (categories == null || categories.size() != osList.Y()) {
                    osList.K();
                    if (categories != null) {
                        for (StandbyPassCategory standbyPassCategory : categories) {
                            Long lValueOf = map.get(standbyPassCategory);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCategoryRealmProxy.jn(m, standbyPassCategory, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = categories.size();
                    for (int i = 0; i < size; i++) {
                        StandbyPassCategory standbyPassCategory2 = categories.get(i);
                        Long lValueOf2 = map.get(standbyPassCategory2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCategoryRealmProxy.jn(m, standbyPassCategory2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_StandbyPassMasterRealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(StandbyPassMaster.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_StandbyPassMasterRealmProxy jp_tokyodisneyresort_portalapp_domain_data_standbypassmasterrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_StandbyPassMasterRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_standbypassmasterrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.StandbyPassMaster, io.realm.InterfaceC1530i4
    public void J1(W<StandbyPassCategory> w) {
        int i = 0;
        if (this.c.g()) {
            if (!this.c.c() || this.c.d().contains("categories")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.c.e();
                W<StandbyPassCategory> w2 = new W<>();
                for (StandbyPassCategory standbyPassCategory : w) {
                    if (standbyPassCategory == null || AbstractC1490c0.Wm(standbyPassCategory)) {
                        w2.add(standbyPassCategory);
                    } else {
                        w2.add((StandbyPassCategory) m.Z0(standbyPassCategory, new EnumC1610u[0]));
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
                Z z = (StandbyPassCategory) w.get(i);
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
            Z z2 = (StandbyPassCategory) w.get(i);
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
        J<StandbyPassMaster> j = new J<>(this);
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.StandbyPassMaster, io.realm.InterfaceC1530i4
    /* JADX INFO: renamed from: y1 */
    public W<StandbyPassCategory> getCategories() {
        this.c.e().i();
        W<StandbyPassCategory> w = this.d;
        if (w != null) {
            return w;
        }
        W<StandbyPassCategory> w2 = new W<>(StandbyPassCategory.class, this.c.f().G(this.b.e), this.c.e());
        this.d = w2;
        return w2;
    }
}
