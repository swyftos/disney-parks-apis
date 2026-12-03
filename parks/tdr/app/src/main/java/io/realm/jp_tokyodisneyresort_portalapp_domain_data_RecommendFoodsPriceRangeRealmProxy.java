package io.realm;

import io.realm.internal.OsObject;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Table;
import io.realm.internal.objectstore.OsObjectBuilder;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPriceRange;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRangeRealmProxy extends RecommendFoodsPriceRange implements io.realm.internal.o, InterfaceC1634y3 {
    private static final OsObjectSchemaInfo e = fn();
    private a c;
    private J<RecommendFoodsPriceRange> d;

    static final class a extends io.realm.internal.c {
        long e;
        long f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("RecommendFoodsPriceRange");
            this.e = a("min", "min", osObjectSchemaInfoB);
            this.f = a("max", "max", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRangeRealmProxy() {
        this.d.k();
    }

    public static RecommendFoodsPriceRange bn(M m, a aVar, RecommendFoodsPriceRange recommendFoodsPriceRange, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(recommendFoodsPriceRange);
        if (oVar != null) {
            return (RecommendFoodsPriceRange) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(RecommendFoodsPriceRange.class), set);
        osObjectBuilder.h1(aVar.e, recommendFoodsPriceRange.getMin());
        osObjectBuilder.h1(aVar.f, recommendFoodsPriceRange.getMax());
        jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRangeRealmProxy jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspricerangerealmproxyLn = ln(m, osObjectBuilder.o1());
        map.put(recommendFoodsPriceRange, jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspricerangerealmproxyLn);
        return jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspricerangerealmproxyLn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RecommendFoodsPriceRange cn(M m, a aVar, RecommendFoodsPriceRange recommendFoodsPriceRange, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((recommendFoodsPriceRange instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(recommendFoodsPriceRange)) {
            io.realm.internal.o oVar = (io.realm.internal.o) recommendFoodsPriceRange;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return recommendFoodsPriceRange;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(recommendFoodsPriceRange);
        return z2 != null ? (RecommendFoodsPriceRange) z2 : bn(m, aVar, recommendFoodsPriceRange, z, map, set);
    }

    public static a dn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RecommendFoodsPriceRange en(RecommendFoodsPriceRange recommendFoodsPriceRange, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        RecommendFoodsPriceRange recommendFoodsPriceRange2;
        if (i > i2 || recommendFoodsPriceRange == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(recommendFoodsPriceRange);
        if (aVar == null) {
            recommendFoodsPriceRange2 = new RecommendFoodsPriceRange();
            map.put(recommendFoodsPriceRange, new io.realm.internal.o.a<>(i, recommendFoodsPriceRange2));
        } else {
            if (i >= aVar.a) {
                return (RecommendFoodsPriceRange) aVar.b;
            }
            RecommendFoodsPriceRange recommendFoodsPriceRange3 = (RecommendFoodsPriceRange) aVar.b;
            aVar.a = i;
            recommendFoodsPriceRange2 = recommendFoodsPriceRange3;
        }
        recommendFoodsPriceRange2.qe(recommendFoodsPriceRange.getMin());
        recommendFoodsPriceRange2.eb(recommendFoodsPriceRange.getMax());
        return recommendFoodsPriceRange2;
    }

    private static OsObjectSchemaInfo fn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "RecommendFoodsPriceRange", false, 2, 0);
        RealmFieldType realmFieldType = RealmFieldType.INTEGER;
        bVar.b("", "min", realmFieldType, false, false, false);
        bVar.b("", "max", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo gn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, RecommendFoodsPriceRange recommendFoodsPriceRange, Map<Z, Long> map) {
        if ((recommendFoodsPriceRange instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(recommendFoodsPriceRange)) {
            io.realm.internal.o oVar = (io.realm.internal.o) recommendFoodsPriceRange;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(RecommendFoodsPriceRange.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RecommendFoodsPriceRange.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(recommendFoodsPriceRange, Long.valueOf(jCreateRow));
        Integer min = recommendFoodsPriceRange.getMin();
        if (min != null) {
            Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, min.longValue(), false);
        }
        Integer max = recommendFoodsPriceRange.getMax();
        if (max != null) {
            Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, max.longValue(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(RecommendFoodsPriceRange.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RecommendFoodsPriceRange.class);
        while (it.hasNext()) {
            RecommendFoodsPriceRange recommendFoodsPriceRange = (RecommendFoodsPriceRange) it.next();
            if (!map.containsKey(recommendFoodsPriceRange)) {
                if ((recommendFoodsPriceRange instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(recommendFoodsPriceRange)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) recommendFoodsPriceRange;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(recommendFoodsPriceRange, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(recommendFoodsPriceRange, Long.valueOf(jCreateRow));
                Integer min = recommendFoodsPriceRange.getMin();
                if (min != null) {
                    Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, min.longValue(), false);
                }
                Integer max = recommendFoodsPriceRange.getMax();
                if (max != null) {
                    Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, max.longValue(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, RecommendFoodsPriceRange recommendFoodsPriceRange, Map<Z, Long> map) {
        if ((recommendFoodsPriceRange instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(recommendFoodsPriceRange)) {
            io.realm.internal.o oVar = (io.realm.internal.o) recommendFoodsPriceRange;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(RecommendFoodsPriceRange.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RecommendFoodsPriceRange.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(recommendFoodsPriceRange, Long.valueOf(jCreateRow));
        Integer min = recommendFoodsPriceRange.getMin();
        if (min != null) {
            Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, min.longValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        Integer max = recommendFoodsPriceRange.getMax();
        if (max != null) {
            Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, max.longValue(), false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(RecommendFoodsPriceRange.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RecommendFoodsPriceRange.class);
        while (it.hasNext()) {
            RecommendFoodsPriceRange recommendFoodsPriceRange = (RecommendFoodsPriceRange) it.next();
            if (!map.containsKey(recommendFoodsPriceRange)) {
                if ((recommendFoodsPriceRange instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(recommendFoodsPriceRange)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) recommendFoodsPriceRange;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(recommendFoodsPriceRange, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(recommendFoodsPriceRange, Long.valueOf(jCreateRow));
                Integer min = recommendFoodsPriceRange.getMin();
                if (min != null) {
                    Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, min.longValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                Integer max = recommendFoodsPriceRange.getMax();
                if (max != null) {
                    Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, max.longValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRangeRealmProxy ln(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(RecommendFoodsPriceRange.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRangeRealmProxy jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspricerangerealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRangeRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspricerangerealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.d != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.c = (a) dVar.c();
        J<RecommendFoodsPriceRange> j = new J<>(this);
        this.d = j;
        j.m(dVar.e());
        this.d.n(dVar.f());
        this.d.j(dVar.b());
        this.d.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPriceRange, io.realm.InterfaceC1634y3
    /* JADX INFO: renamed from: bh */
    public Integer getMax() {
        this.d.e().i();
        if (this.d.f().k(this.c.f)) {
            return null;
        }
        return Integer.valueOf((int) this.d.f().E(this.c.f));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPriceRange, io.realm.InterfaceC1634y3
    public void eb(Integer num) {
        if (!this.d.g()) {
            this.d.e().i();
            if (num == null) {
                this.d.f().n(this.c.f);
                return;
            } else {
                this.d.f().j(this.c.f, num.intValue());
                return;
            }
        }
        if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            if (num == null) {
                qVarF.b().N(this.c.f, qVarF.T(), true);
            } else {
                qVarF.b().M(this.c.f, qVarF.T(), num.intValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPriceRange, io.realm.InterfaceC1634y3
    /* JADX INFO: renamed from: ei */
    public Integer getMin() {
        this.d.e().i();
        if (this.d.f().k(this.c.e)) {
            return null;
        }
        return Integer.valueOf((int) this.d.f().E(this.c.e));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPriceRange, io.realm.InterfaceC1634y3
    public void qe(Integer num) {
        if (!this.d.g()) {
            this.d.e().i();
            if (num == null) {
                this.d.f().n(this.c.e);
                return;
            } else {
                this.d.f().j(this.c.e, num.intValue());
                return;
            }
        }
        if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            if (num == null) {
                qVarF.b().N(this.c.e, qVarF.T(), true);
            } else {
                qVarF.b().M(this.c.e, qVarF.T(), num.intValue(), true);
            }
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.d;
    }
}
