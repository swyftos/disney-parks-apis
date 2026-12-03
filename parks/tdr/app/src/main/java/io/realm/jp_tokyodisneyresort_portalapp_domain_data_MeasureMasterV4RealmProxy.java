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
import jp.tokyodisneyresort.portalapp.domain.data.MeasureMasterByCategory;
import jp.tokyodisneyresort.portalapp.domain.data.MeasureMasterV4;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterV4RealmProxy extends MeasureMasterV4 implements io.realm.internal.o, D2 {
    private static final OsObjectSchemaInfo e = en();
    private a b;
    private J<MeasureMasterV4> c;
    private W<MeasureMasterByCategory> d;

    static final class a extends io.realm.internal.c {
        long e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.e = a("categories", "categories", osSchemaInfo.b("MeasureMasterV4"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).e = ((a) cVar).e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterV4RealmProxy() {
        this.c.k();
    }

    public static MeasureMasterV4 an(M m, a aVar, MeasureMasterV4 measureMasterV4, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(measureMasterV4);
        if (z3 != null) {
            return (MeasureMasterV4) z3;
        }
        jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterV4RealmProxy jp_tokyodisneyresort_portalapp_domain_data_measuremasterv4realmproxyKn = kn(m, new OsObjectBuilder(m.n1(MeasureMasterV4.class), set).o1());
        map.put(measureMasterV4, jp_tokyodisneyresort_portalapp_domain_data_measuremasterv4realmproxyKn);
        W<MeasureMasterByCategory> categories = measureMasterV4.getCategories();
        if (categories != null) {
            W<MeasureMasterByCategory> categories2 = jp_tokyodisneyresort_portalapp_domain_data_measuremasterv4realmproxyKn.getCategories();
            categories2.clear();
            int i = 0;
            while (i < categories.size()) {
                MeasureMasterByCategory measureMasterByCategory = categories.get(i);
                MeasureMasterByCategory measureMasterByCategory2 = (MeasureMasterByCategory) map.get(measureMasterByCategory);
                if (measureMasterByCategory2 != null) {
                    categories2.add(measureMasterByCategory2);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    categories2.add(jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterByCategoryRealmProxy.en(m2, (jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterByCategoryRealmProxy.a) m.Y().h(MeasureMasterByCategory.class), measureMasterByCategory, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_data_measuremasterv4realmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static MeasureMasterV4 bn(M m, a aVar, MeasureMasterV4 measureMasterV4, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((measureMasterV4 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(measureMasterV4)) {
            io.realm.internal.o oVar = (io.realm.internal.o) measureMasterV4;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return measureMasterV4;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(measureMasterV4);
        return z2 != null ? (MeasureMasterV4) z2 : an(m, aVar, measureMasterV4, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static MeasureMasterV4 dn(MeasureMasterV4 measureMasterV4, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        MeasureMasterV4 measureMasterV5;
        if (i > i2 || measureMasterV4 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(measureMasterV4);
        if (aVar == null) {
            measureMasterV5 = new MeasureMasterV4();
            map.put(measureMasterV4, new io.realm.internal.o.a<>(i, measureMasterV5));
        } else {
            if (i >= aVar.a) {
                return (MeasureMasterV4) aVar.b;
            }
            MeasureMasterV4 measureMasterV6 = (MeasureMasterV4) aVar.b;
            aVar.a = i;
            measureMasterV5 = measureMasterV6;
        }
        if (i == i2) {
            measureMasterV5.J1(null);
            return measureMasterV5;
        }
        W<MeasureMasterByCategory> categories = measureMasterV4.getCategories();
        W<MeasureMasterByCategory> w = new W<>();
        measureMasterV5.J1(w);
        int i3 = i + 1;
        int size = categories.size();
        for (int i4 = 0; i4 < size; i4++) {
            w.add(jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterByCategoryRealmProxy.gn(categories.get(i4), i3, i2, map));
        }
        return measureMasterV5;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "MeasureMasterV4", false, 1, 0);
        bVar.a("", "categories", RealmFieldType.LIST, "MeasureMasterByCategory");
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, MeasureMasterV4 measureMasterV4, Map<Z, Long> map) {
        if ((measureMasterV4 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(measureMasterV4)) {
            io.realm.internal.o oVar = (io.realm.internal.o) measureMasterV4;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(MeasureMasterV4.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(MeasureMasterV4.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(measureMasterV4, Long.valueOf(jCreateRow));
        W<MeasureMasterByCategory> categories = measureMasterV4.getCategories();
        if (categories != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
            for (MeasureMasterByCategory measureMasterByCategory : categories) {
                Long lValueOf = map.get(measureMasterByCategory);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterByCategoryRealmProxy.jn(m, measureMasterByCategory, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(MeasureMasterV4.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(MeasureMasterV4.class);
        while (it.hasNext()) {
            MeasureMasterV4 measureMasterV4 = (MeasureMasterV4) it.next();
            if (!map.containsKey(measureMasterV4)) {
                if ((measureMasterV4 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(measureMasterV4)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) measureMasterV4;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(measureMasterV4, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(measureMasterV4, Long.valueOf(jCreateRow));
                W<MeasureMasterByCategory> categories = measureMasterV4.getCategories();
                if (categories != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                    for (MeasureMasterByCategory measureMasterByCategory : categories) {
                        Long lValueOf = map.get(measureMasterByCategory);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterByCategoryRealmProxy.jn(m, measureMasterByCategory, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, MeasureMasterV4 measureMasterV4, Map<Z, Long> map) {
        if ((measureMasterV4 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(measureMasterV4)) {
            io.realm.internal.o oVar = (io.realm.internal.o) measureMasterV4;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(MeasureMasterV4.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(MeasureMasterV4.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(measureMasterV4, Long.valueOf(jCreateRow));
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
        W<MeasureMasterByCategory> categories = measureMasterV4.getCategories();
        if (categories == null || categories.size() != osList.Y()) {
            osList.K();
            if (categories != null) {
                for (MeasureMasterByCategory measureMasterByCategory : categories) {
                    Long lValueOf = map.get(measureMasterByCategory);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterByCategoryRealmProxy.ln(m, measureMasterByCategory, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = categories.size();
            for (int i = 0; i < size; i++) {
                MeasureMasterByCategory measureMasterByCategory2 = categories.get(i);
                Long lValueOf2 = map.get(measureMasterByCategory2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterByCategoryRealmProxy.ln(m, measureMasterByCategory2, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(MeasureMasterV4.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(MeasureMasterV4.class);
        while (it.hasNext()) {
            MeasureMasterV4 measureMasterV4 = (MeasureMasterV4) it.next();
            if (!map.containsKey(measureMasterV4)) {
                if ((measureMasterV4 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(measureMasterV4)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) measureMasterV4;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(measureMasterV4, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(measureMasterV4, Long.valueOf(jCreateRow));
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                W<MeasureMasterByCategory> categories = measureMasterV4.getCategories();
                if (categories == null || categories.size() != osList.Y()) {
                    osList.K();
                    if (categories != null) {
                        for (MeasureMasterByCategory measureMasterByCategory : categories) {
                            Long lValueOf = map.get(measureMasterByCategory);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterByCategoryRealmProxy.ln(m, measureMasterByCategory, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = categories.size();
                    for (int i = 0; i < size; i++) {
                        MeasureMasterByCategory measureMasterByCategory2 = categories.get(i);
                        Long lValueOf2 = map.get(measureMasterByCategory2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterByCategoryRealmProxy.ln(m, measureMasterByCategory2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterV4RealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(MeasureMasterV4.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterV4RealmProxy jp_tokyodisneyresort_portalapp_domain_data_measuremasterv4realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterV4RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_measuremasterv4realmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MeasureMasterV4, io.realm.D2
    public void J1(W<MeasureMasterByCategory> w) {
        int i = 0;
        if (this.c.g()) {
            if (!this.c.c() || this.c.d().contains("categories")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.c.e();
                W<MeasureMasterByCategory> w2 = new W<>();
                for (MeasureMasterByCategory measureMasterByCategory : w) {
                    if (measureMasterByCategory == null || AbstractC1490c0.Wm(measureMasterByCategory)) {
                        w2.add(measureMasterByCategory);
                    } else {
                        w2.add((MeasureMasterByCategory) m.Z0(measureMasterByCategory, new EnumC1610u[0]));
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
                Z z = (MeasureMasterByCategory) w.get(i);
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
            Z z2 = (MeasureMasterByCategory) w.get(i);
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
        J<MeasureMasterV4> j = new J<>(this);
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MeasureMasterV4, io.realm.D2
    /* JADX INFO: renamed from: y1 */
    public W<MeasureMasterByCategory> getCategories() {
        this.c.e().i();
        W<MeasureMasterByCategory> w = this.d;
        if (w != null) {
            return w;
        }
        W<MeasureMasterByCategory> w2 = new W<>(MeasureMasterByCategory.class, this.c.f().G(this.b.e), this.c.e());
        this.d = w2;
        return w2;
    }
}
