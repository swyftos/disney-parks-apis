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
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassMaster;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassMasterByCategory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterRealmProxy extends PriorityPassMaster implements io.realm.internal.o, InterfaceC1604s3 {
    private static final OsObjectSchemaInfo e = en();
    private a b;
    private J<PriorityPassMaster> c;
    private W<PriorityPassMasterByCategory> d;

    static final class a extends io.realm.internal.c {
        long e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.e = a("categories", "categories", osSchemaInfo.b("PriorityPassMaster"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).e = ((a) cVar).e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterRealmProxy() {
        this.c.k();
    }

    public static PriorityPassMaster an(M m, a aVar, PriorityPassMaster priorityPassMaster, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(priorityPassMaster);
        if (z3 != null) {
            return (PriorityPassMaster) z3;
        }
        jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterRealmProxy jp_tokyodisneyresort_portalapp_domain_data_prioritypassmasterrealmproxyKn = kn(m, new OsObjectBuilder(m.n1(PriorityPassMaster.class), set).o1());
        map.put(priorityPassMaster, jp_tokyodisneyresort_portalapp_domain_data_prioritypassmasterrealmproxyKn);
        W<PriorityPassMasterByCategory> categories = priorityPassMaster.getCategories();
        if (categories != null) {
            W<PriorityPassMasterByCategory> categories2 = jp_tokyodisneyresort_portalapp_domain_data_prioritypassmasterrealmproxyKn.getCategories();
            categories2.clear();
            int i = 0;
            while (i < categories.size()) {
                PriorityPassMasterByCategory priorityPassMasterByCategory = categories.get(i);
                PriorityPassMasterByCategory priorityPassMasterByCategory2 = (PriorityPassMasterByCategory) map.get(priorityPassMasterByCategory);
                if (priorityPassMasterByCategory2 != null) {
                    categories2.add(priorityPassMasterByCategory2);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    categories2.add(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterByCategoryRealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterByCategoryRealmProxy.a) m.Y().h(PriorityPassMasterByCategory.class), priorityPassMasterByCategory, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_data_prioritypassmasterrealmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PriorityPassMaster bn(M m, a aVar, PriorityPassMaster priorityPassMaster, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((priorityPassMaster instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassMaster)) {
            io.realm.internal.o oVar = (io.realm.internal.o) priorityPassMaster;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return priorityPassMaster;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(priorityPassMaster);
        return z2 != null ? (PriorityPassMaster) z2 : an(m, aVar, priorityPassMaster, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PriorityPassMaster dn(PriorityPassMaster priorityPassMaster, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PriorityPassMaster priorityPassMaster2;
        if (i > i2 || priorityPassMaster == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(priorityPassMaster);
        if (aVar == null) {
            priorityPassMaster2 = new PriorityPassMaster();
            map.put(priorityPassMaster, new io.realm.internal.o.a<>(i, priorityPassMaster2));
        } else {
            if (i >= aVar.a) {
                return (PriorityPassMaster) aVar.b;
            }
            PriorityPassMaster priorityPassMaster3 = (PriorityPassMaster) aVar.b;
            aVar.a = i;
            priorityPassMaster2 = priorityPassMaster3;
        }
        if (i == i2) {
            priorityPassMaster2.J1(null);
            return priorityPassMaster2;
        }
        W<PriorityPassMasterByCategory> categories = priorityPassMaster.getCategories();
        W<PriorityPassMasterByCategory> w = new W<>();
        priorityPassMaster2.J1(w);
        int i3 = i + 1;
        int size = categories.size();
        for (int i4 = 0; i4 < size; i4++) {
            w.add(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterByCategoryRealmProxy.en(categories.get(i4), i3, i2, map));
        }
        return priorityPassMaster2;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PriorityPassMaster", false, 1, 0);
        bVar.a("", "categories", RealmFieldType.LIST, "PriorityPassMasterByCategory");
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, PriorityPassMaster priorityPassMaster, Map<Z, Long> map) {
        if ((priorityPassMaster instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassMaster)) {
            io.realm.internal.o oVar = (io.realm.internal.o) priorityPassMaster;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PriorityPassMaster.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PriorityPassMaster.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(priorityPassMaster, Long.valueOf(jCreateRow));
        W<PriorityPassMasterByCategory> categories = priorityPassMaster.getCategories();
        if (categories != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
            for (PriorityPassMasterByCategory priorityPassMasterByCategory : categories) {
                Long lValueOf = map.get(priorityPassMasterByCategory);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterByCategoryRealmProxy.hn(m, priorityPassMasterByCategory, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PriorityPassMaster.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PriorityPassMaster.class);
        while (it.hasNext()) {
            PriorityPassMaster priorityPassMaster = (PriorityPassMaster) it.next();
            if (!map.containsKey(priorityPassMaster)) {
                if ((priorityPassMaster instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassMaster)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) priorityPassMaster;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(priorityPassMaster, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(priorityPassMaster, Long.valueOf(jCreateRow));
                W<PriorityPassMasterByCategory> categories = priorityPassMaster.getCategories();
                if (categories != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                    for (PriorityPassMasterByCategory priorityPassMasterByCategory : categories) {
                        Long lValueOf = map.get(priorityPassMasterByCategory);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterByCategoryRealmProxy.hn(m, priorityPassMasterByCategory, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, PriorityPassMaster priorityPassMaster, Map<Z, Long> map) {
        if ((priorityPassMaster instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassMaster)) {
            io.realm.internal.o oVar = (io.realm.internal.o) priorityPassMaster;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PriorityPassMaster.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PriorityPassMaster.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(priorityPassMaster, Long.valueOf(jCreateRow));
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
        W<PriorityPassMasterByCategory> categories = priorityPassMaster.getCategories();
        if (categories == null || categories.size() != osList.Y()) {
            osList.K();
            if (categories != null) {
                for (PriorityPassMasterByCategory priorityPassMasterByCategory : categories) {
                    Long lValueOf = map.get(priorityPassMasterByCategory);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterByCategoryRealmProxy.jn(m, priorityPassMasterByCategory, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = categories.size();
            for (int i = 0; i < size; i++) {
                PriorityPassMasterByCategory priorityPassMasterByCategory2 = categories.get(i);
                Long lValueOf2 = map.get(priorityPassMasterByCategory2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterByCategoryRealmProxy.jn(m, priorityPassMasterByCategory2, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PriorityPassMaster.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PriorityPassMaster.class);
        while (it.hasNext()) {
            PriorityPassMaster priorityPassMaster = (PriorityPassMaster) it.next();
            if (!map.containsKey(priorityPassMaster)) {
                if ((priorityPassMaster instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassMaster)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) priorityPassMaster;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(priorityPassMaster, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(priorityPassMaster, Long.valueOf(jCreateRow));
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                W<PriorityPassMasterByCategory> categories = priorityPassMaster.getCategories();
                if (categories == null || categories.size() != osList.Y()) {
                    osList.K();
                    if (categories != null) {
                        for (PriorityPassMasterByCategory priorityPassMasterByCategory : categories) {
                            Long lValueOf = map.get(priorityPassMasterByCategory);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterByCategoryRealmProxy.jn(m, priorityPassMasterByCategory, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = categories.size();
                    for (int i = 0; i < size; i++) {
                        PriorityPassMasterByCategory priorityPassMasterByCategory2 = categories.get(i);
                        Long lValueOf2 = map.get(priorityPassMasterByCategory2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterByCategoryRealmProxy.jn(m, priorityPassMasterByCategory2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterRealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PriorityPassMaster.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterRealmProxy jp_tokyodisneyresort_portalapp_domain_data_prioritypassmasterrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_prioritypassmasterrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PriorityPassMaster, io.realm.InterfaceC1604s3
    public void J1(W<PriorityPassMasterByCategory> w) {
        int i = 0;
        if (this.c.g()) {
            if (!this.c.c() || this.c.d().contains("categories")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.c.e();
                W<PriorityPassMasterByCategory> w2 = new W<>();
                for (PriorityPassMasterByCategory priorityPassMasterByCategory : w) {
                    if (priorityPassMasterByCategory == null || AbstractC1490c0.Wm(priorityPassMasterByCategory)) {
                        w2.add(priorityPassMasterByCategory);
                    } else {
                        w2.add((PriorityPassMasterByCategory) m.Z0(priorityPassMasterByCategory, new EnumC1610u[0]));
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
                Z z = (PriorityPassMasterByCategory) w.get(i);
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
            Z z2 = (PriorityPassMasterByCategory) w.get(i);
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
        J<PriorityPassMaster> j = new J<>(this);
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PriorityPassMaster, io.realm.InterfaceC1604s3
    /* JADX INFO: renamed from: y1 */
    public W<PriorityPassMasterByCategory> getCategories() {
        this.c.e().i();
        W<PriorityPassMasterByCategory> w = this.d;
        if (w != null) {
            return w;
        }
        W<PriorityPassMasterByCategory> w2 = new W<>(PriorityPassMasterByCategory.class, this.c.f().G(this.b.e), this.c.e());
        this.d = w2;
        return w2;
    }
}
