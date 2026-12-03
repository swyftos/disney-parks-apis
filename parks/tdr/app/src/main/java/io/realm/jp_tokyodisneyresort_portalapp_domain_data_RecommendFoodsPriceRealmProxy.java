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
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPrice;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy extends RecommendFoodsPrice implements io.realm.internal.o, InterfaceC1639z3 {
    private static final OsObjectSchemaInfo e = en();
    private a c;
    private J<RecommendFoodsPrice> d;

    static final class a extends io.realm.internal.c {
        long e;
        long f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("RecommendFoodsPrice");
            this.e = a("price", "price", osObjectSchemaInfoB);
            this.f = a("note", "note", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy() {
        this.d.k();
    }

    public static RecommendFoodsPrice an(M m, a aVar, RecommendFoodsPrice recommendFoodsPrice, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(recommendFoodsPrice);
        if (oVar != null) {
            return (RecommendFoodsPrice) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(RecommendFoodsPrice.class), set);
        osObjectBuilder.h1(aVar.e, recommendFoodsPrice.getPrice());
        osObjectBuilder.n1(aVar.f, recommendFoodsPrice.getNote());
        jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspricerealmproxyKn = kn(m, osObjectBuilder.o1());
        map.put(recommendFoodsPrice, jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspricerealmproxyKn);
        return jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspricerealmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RecommendFoodsPrice bn(M m, a aVar, RecommendFoodsPrice recommendFoodsPrice, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((recommendFoodsPrice instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(recommendFoodsPrice)) {
            io.realm.internal.o oVar = (io.realm.internal.o) recommendFoodsPrice;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return recommendFoodsPrice;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(recommendFoodsPrice);
        return z2 != null ? (RecommendFoodsPrice) z2 : an(m, aVar, recommendFoodsPrice, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RecommendFoodsPrice dn(RecommendFoodsPrice recommendFoodsPrice, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        RecommendFoodsPrice recommendFoodsPrice2;
        if (i > i2 || recommendFoodsPrice == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(recommendFoodsPrice);
        if (aVar == null) {
            recommendFoodsPrice2 = new RecommendFoodsPrice();
            map.put(recommendFoodsPrice, new io.realm.internal.o.a<>(i, recommendFoodsPrice2));
        } else {
            if (i >= aVar.a) {
                return (RecommendFoodsPrice) aVar.b;
            }
            RecommendFoodsPrice recommendFoodsPrice3 = (RecommendFoodsPrice) aVar.b;
            aVar.a = i;
            recommendFoodsPrice2 = recommendFoodsPrice3;
        }
        recommendFoodsPrice2.ae(recommendFoodsPrice.getPrice());
        recommendFoodsPrice2.e0(recommendFoodsPrice.getNote());
        return recommendFoodsPrice2;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "RecommendFoodsPrice", false, 2, 0);
        bVar.b("", "price", RealmFieldType.INTEGER, false, false, false);
        bVar.b("", "note", RealmFieldType.STRING, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, RecommendFoodsPrice recommendFoodsPrice, Map<Z, Long> map) {
        if ((recommendFoodsPrice instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(recommendFoodsPrice)) {
            io.realm.internal.o oVar = (io.realm.internal.o) recommendFoodsPrice;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(RecommendFoodsPrice.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RecommendFoodsPrice.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(recommendFoodsPrice, Long.valueOf(jCreateRow));
        Integer price = recommendFoodsPrice.getPrice();
        if (price != null) {
            Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, price.longValue(), false);
        }
        String note = recommendFoodsPrice.getNote();
        if (note != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, note, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(RecommendFoodsPrice.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RecommendFoodsPrice.class);
        while (it.hasNext()) {
            RecommendFoodsPrice recommendFoodsPrice = (RecommendFoodsPrice) it.next();
            if (!map.containsKey(recommendFoodsPrice)) {
                if ((recommendFoodsPrice instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(recommendFoodsPrice)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) recommendFoodsPrice;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(recommendFoodsPrice, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(recommendFoodsPrice, Long.valueOf(jCreateRow));
                Integer price = recommendFoodsPrice.getPrice();
                if (price != null) {
                    Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, price.longValue(), false);
                }
                String note = recommendFoodsPrice.getNote();
                if (note != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, note, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, RecommendFoodsPrice recommendFoodsPrice, Map<Z, Long> map) {
        if ((recommendFoodsPrice instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(recommendFoodsPrice)) {
            io.realm.internal.o oVar = (io.realm.internal.o) recommendFoodsPrice;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(RecommendFoodsPrice.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RecommendFoodsPrice.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(recommendFoodsPrice, Long.valueOf(jCreateRow));
        Integer price = recommendFoodsPrice.getPrice();
        if (price != null) {
            Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, price.longValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String note = recommendFoodsPrice.getNote();
        if (note != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, note, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(RecommendFoodsPrice.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RecommendFoodsPrice.class);
        while (it.hasNext()) {
            RecommendFoodsPrice recommendFoodsPrice = (RecommendFoodsPrice) it.next();
            if (!map.containsKey(recommendFoodsPrice)) {
                if ((recommendFoodsPrice instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(recommendFoodsPrice)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) recommendFoodsPrice;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(recommendFoodsPrice, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(recommendFoodsPrice, Long.valueOf(jCreateRow));
                Integer price = recommendFoodsPrice.getPrice();
                if (price != null) {
                    Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, price.longValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String note = recommendFoodsPrice.getNote();
                if (note != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, note, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(RecommendFoodsPrice.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspricerealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspricerealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.d != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.c = (a) dVar.c();
        J<RecommendFoodsPrice> j = new J<>(this);
        this.d = j;
        j.m(dVar.e());
        this.d.n(dVar.f());
        this.d.j(dVar.b());
        this.d.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPrice, io.realm.InterfaceC1639z3
    public void ae(Integer num) {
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPrice, io.realm.InterfaceC1639z3
    public void e0(String str) {
        if (!this.d.g()) {
            this.d.e().i();
            if (str == null) {
                this.d.f().n(this.c.f);
                return;
            } else {
                this.d.f().a(this.c.f, str);
                return;
            }
        }
        if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            if (str == null) {
                qVarF.b().N(this.c.f, qVarF.T(), true);
            } else {
                qVarF.b().O(this.c.f, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPrice, io.realm.InterfaceC1639z3
    /* JADX INFO: renamed from: g0 */
    public String getNote() {
        this.d.e().i();
        return this.d.f().O(this.c.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPrice, io.realm.InterfaceC1639z3
    /* JADX INFO: renamed from: qc */
    public Integer getPrice() {
        this.d.e().i();
        if (this.d.f().k(this.c.e)) {
            return null;
        }
        return Integer.valueOf((int) this.d.f().E(this.c.e));
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.d;
    }
}
