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
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPriceInfo;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsSalesFacility;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsInfoRealmProxy extends RecommendFoodsInfo implements io.realm.internal.o, InterfaceC1624w3 {
    private static final OsObjectSchemaInfo l = ln();
    private a i;
    private J<RecommendFoodsInfo> j;
    private W<RecommendFoodsSalesFacility> k;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;
        long k;
        long l;

        a(OsSchemaInfo osSchemaInfo) {
            super(8);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("RecommendFoodsInfo");
            this.e = a("menuId", "menuId", osObjectSchemaInfoB);
            this.f = a("menuName", "menuName", osObjectSchemaInfoB);
            this.g = a("salesFacilities", "salesFacilities", osObjectSchemaInfoB);
            this.h = a("menuImageUrl", "menuImageUrl", osObjectSchemaInfoB);
            this.i = a("menuDetails", "menuDetails", osObjectSchemaInfoB);
            this.j = a("menuDetailsAnnotation", "menuDetailsAnnotation", osObjectSchemaInfoB);
            this.k = a("prices", "prices", osObjectSchemaInfoB);
            this.l = a("analyticsName", "analyticsName", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
            aVar2.g = aVar.g;
            aVar2.h = aVar.h;
            aVar2.i = aVar.i;
            aVar2.j = aVar.j;
            aVar2.k = aVar.k;
            aVar2.l = aVar.l;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsInfoRealmProxy() {
        this.j.k();
    }

    public static RecommendFoodsInfo hn(M m, a aVar, RecommendFoodsInfo recommendFoodsInfo, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(recommendFoodsInfo);
        if (z3 != null) {
            return (RecommendFoodsInfo) z3;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(RecommendFoodsInfo.class), set);
        osObjectBuilder.n1(aVar.e, recommendFoodsInfo.getMenuId());
        osObjectBuilder.n1(aVar.f, recommendFoodsInfo.getMenuName());
        osObjectBuilder.n1(aVar.h, recommendFoodsInfo.getMenuImageUrl());
        osObjectBuilder.n1(aVar.i, recommendFoodsInfo.getMenuDetails());
        osObjectBuilder.n1(aVar.j, recommendFoodsInfo.getMenuDetailsAnnotation());
        osObjectBuilder.n1(aVar.l, recommendFoodsInfo.getAnalyticsName());
        jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsInfoRealmProxy jp_tokyodisneyresort_portalapp_domain_data_recommendfoodsinforealmproxyRn = rn(m, osObjectBuilder.o1());
        map.put(recommendFoodsInfo, jp_tokyodisneyresort_portalapp_domain_data_recommendfoodsinforealmproxyRn);
        W<RecommendFoodsSalesFacility> salesFacilities = recommendFoodsInfo.getSalesFacilities();
        if (salesFacilities != null) {
            W<RecommendFoodsSalesFacility> salesFacilities2 = jp_tokyodisneyresort_portalapp_domain_data_recommendfoodsinforealmproxyRn.getSalesFacilities();
            salesFacilities2.clear();
            int i = 0;
            while (i < salesFacilities.size()) {
                RecommendFoodsSalesFacility recommendFoodsSalesFacility = salesFacilities.get(i);
                RecommendFoodsSalesFacility recommendFoodsSalesFacility2 = (RecommendFoodsSalesFacility) map.get(recommendFoodsSalesFacility);
                if (recommendFoodsSalesFacility2 != null) {
                    salesFacilities2.add(recommendFoodsSalesFacility2);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    M m3 = m;
                    boolean z8 = z;
                    Map<Z, io.realm.internal.o> map3 = map;
                    Set<EnumC1610u> set3 = set;
                    RecommendFoodsSalesFacility recommendFoodsSalesFacilityBn = jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsSalesFacilityRealmProxy.bn(m3, (jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsSalesFacilityRealmProxy.a) m.Y().h(RecommendFoodsSalesFacility.class), recommendFoodsSalesFacility, z8, map3, set3);
                    m2 = m3;
                    z2 = z8;
                    map2 = map3;
                    set2 = set3;
                    salesFacilities2.add(recommendFoodsSalesFacilityBn);
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        M m4 = m;
        boolean z9 = z;
        Map<Z, io.realm.internal.o> map4 = map;
        Set<EnumC1610u> set4 = set;
        RecommendFoodsPriceInfo prices = recommendFoodsInfo.getPrices();
        if (prices == null) {
            jp_tokyodisneyresort_portalapp_domain_data_recommendfoodsinforealmproxyRn.Md(null);
            return jp_tokyodisneyresort_portalapp_domain_data_recommendfoodsinforealmproxyRn;
        }
        RecommendFoodsPriceInfo recommendFoodsPriceInfo = (RecommendFoodsPriceInfo) map4.get(prices);
        if (recommendFoodsPriceInfo != null) {
            jp_tokyodisneyresort_portalapp_domain_data_recommendfoodsinforealmproxyRn.Md(recommendFoodsPriceInfo);
            return jp_tokyodisneyresort_portalapp_domain_data_recommendfoodsinforealmproxyRn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_recommendfoodsinforealmproxyRn.Md(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceInfoRealmProxy.hn(m4, (jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceInfoRealmProxy.a) m4.Y().h(RecommendFoodsPriceInfo.class), prices, z9, map4, set4));
        return jp_tokyodisneyresort_portalapp_domain_data_recommendfoodsinforealmproxyRn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RecommendFoodsInfo in(M m, a aVar, RecommendFoodsInfo recommendFoodsInfo, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((recommendFoodsInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(recommendFoodsInfo)) {
            io.realm.internal.o oVar = (io.realm.internal.o) recommendFoodsInfo;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return recommendFoodsInfo;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(recommendFoodsInfo);
        return z2 != null ? (RecommendFoodsInfo) z2 : hn(m, aVar, recommendFoodsInfo, z, map, set);
    }

    public static a jn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RecommendFoodsInfo kn(RecommendFoodsInfo recommendFoodsInfo, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        RecommendFoodsInfo recommendFoodsInfo2;
        if (i > i2 || recommendFoodsInfo == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(recommendFoodsInfo);
        if (aVar == null) {
            recommendFoodsInfo2 = new RecommendFoodsInfo();
            map.put(recommendFoodsInfo, new io.realm.internal.o.a<>(i, recommendFoodsInfo2));
        } else {
            if (i >= aVar.a) {
                return (RecommendFoodsInfo) aVar.b;
            }
            RecommendFoodsInfo recommendFoodsInfo3 = (RecommendFoodsInfo) aVar.b;
            aVar.a = i;
            recommendFoodsInfo2 = recommendFoodsInfo3;
        }
        recommendFoodsInfo2.Ul(recommendFoodsInfo.getMenuId());
        recommendFoodsInfo2.Hh(recommendFoodsInfo.getMenuName());
        if (i == i2) {
            recommendFoodsInfo2.Tg(null);
        } else {
            W<RecommendFoodsSalesFacility> salesFacilities = recommendFoodsInfo.getSalesFacilities();
            W<RecommendFoodsSalesFacility> w = new W<>();
            recommendFoodsInfo2.Tg(w);
            int i3 = i + 1;
            int size = salesFacilities.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsSalesFacilityRealmProxy.dn(salesFacilities.get(i4), i3, i2, map));
            }
        }
        recommendFoodsInfo2.xd(recommendFoodsInfo.getMenuImageUrl());
        recommendFoodsInfo2.bg(recommendFoodsInfo.getMenuDetails());
        recommendFoodsInfo2.Ei(recommendFoodsInfo.getMenuDetailsAnnotation());
        recommendFoodsInfo2.Md(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceInfoRealmProxy.jn(recommendFoodsInfo.getPrices(), i + 1, i2, map));
        recommendFoodsInfo2.q(recommendFoodsInfo.getAnalyticsName());
        return recommendFoodsInfo2;
    }

    private static OsObjectSchemaInfo ln() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "RecommendFoodsInfo", false, 8, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "menuId", realmFieldType, false, false, true);
        bVar.b("", "menuName", realmFieldType, false, false, true);
        bVar.a("", "salesFacilities", RealmFieldType.LIST, "RecommendFoodsSalesFacility");
        bVar.b("", "menuImageUrl", realmFieldType, false, false, false);
        bVar.b("", "menuDetails", realmFieldType, false, false, false);
        bVar.b("", "menuDetailsAnnotation", realmFieldType, false, false, false);
        bVar.a("", "prices", RealmFieldType.OBJECT, "RecommendFoodsPriceInfo");
        bVar.b("", "analyticsName", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo mn() {
        return l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long nn(M m, RecommendFoodsInfo recommendFoodsInfo, Map<Z, Long> map) {
        if ((recommendFoodsInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(recommendFoodsInfo)) {
            io.realm.internal.o oVar = (io.realm.internal.o) recommendFoodsInfo;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(RecommendFoodsInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RecommendFoodsInfo.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(recommendFoodsInfo, Long.valueOf(jCreateRow));
        String menuId = recommendFoodsInfo.getMenuId();
        if (menuId != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, menuId, false);
        }
        String menuName = recommendFoodsInfo.getMenuName();
        if (menuName != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, menuName, false);
        }
        W<RecommendFoodsSalesFacility> salesFacilities = recommendFoodsInfo.getSalesFacilities();
        if (salesFacilities != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.g);
            for (RecommendFoodsSalesFacility recommendFoodsSalesFacility : salesFacilities) {
                Long lValueOf = map.get(recommendFoodsSalesFacility);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsSalesFacilityRealmProxy.gn(m, recommendFoodsSalesFacility, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        String menuImageUrl = recommendFoodsInfo.getMenuImageUrl();
        if (menuImageUrl != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, menuImageUrl, false);
        }
        String menuDetails = recommendFoodsInfo.getMenuDetails();
        if (menuDetails != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, menuDetails, false);
        }
        String menuDetailsAnnotation = recommendFoodsInfo.getMenuDetailsAnnotation();
        if (menuDetailsAnnotation != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, menuDetailsAnnotation, false);
        }
        RecommendFoodsPriceInfo prices = recommendFoodsInfo.getPrices();
        if (prices != null) {
            Long lValueOf2 = map.get(prices);
            if (lValueOf2 == null) {
                lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceInfoRealmProxy.mn(m, prices, map));
            }
            Table.nativeSetLink(nativePtr, aVar.k, jCreateRow, lValueOf2.longValue(), false);
        }
        String analyticsName = recommendFoodsInfo.getAnalyticsName();
        if (analyticsName != null) {
            Table.nativeSetString(nativePtr, aVar.l, jCreateRow, analyticsName, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void on(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(RecommendFoodsInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RecommendFoodsInfo.class);
        while (it.hasNext()) {
            RecommendFoodsInfo recommendFoodsInfo = (RecommendFoodsInfo) it.next();
            if (!map.containsKey(recommendFoodsInfo)) {
                if ((recommendFoodsInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(recommendFoodsInfo)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) recommendFoodsInfo;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(recommendFoodsInfo, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(recommendFoodsInfo, Long.valueOf(jCreateRow));
                String menuId = recommendFoodsInfo.getMenuId();
                if (menuId != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, menuId, false);
                }
                String menuName = recommendFoodsInfo.getMenuName();
                if (menuName != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, menuName, false);
                }
                W<RecommendFoodsSalesFacility> salesFacilities = recommendFoodsInfo.getSalesFacilities();
                if (salesFacilities != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.g);
                    for (RecommendFoodsSalesFacility recommendFoodsSalesFacility : salesFacilities) {
                        Long lValueOf = map.get(recommendFoodsSalesFacility);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsSalesFacilityRealmProxy.gn(m, recommendFoodsSalesFacility, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
                String menuImageUrl = recommendFoodsInfo.getMenuImageUrl();
                if (menuImageUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, menuImageUrl, false);
                }
                String menuDetails = recommendFoodsInfo.getMenuDetails();
                if (menuDetails != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, menuDetails, false);
                }
                String menuDetailsAnnotation = recommendFoodsInfo.getMenuDetailsAnnotation();
                if (menuDetailsAnnotation != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, menuDetailsAnnotation, false);
                }
                RecommendFoodsPriceInfo prices = recommendFoodsInfo.getPrices();
                if (prices != null) {
                    Long lValueOf2 = map.get(prices);
                    if (lValueOf2 == null) {
                        lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceInfoRealmProxy.mn(m, prices, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.k, jCreateRow, lValueOf2.longValue(), false);
                }
                String analyticsName = recommendFoodsInfo.getAnalyticsName();
                if (analyticsName != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jCreateRow, analyticsName, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long pn(M m, RecommendFoodsInfo recommendFoodsInfo, Map<Z, Long> map) {
        if ((recommendFoodsInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(recommendFoodsInfo)) {
            io.realm.internal.o oVar = (io.realm.internal.o) recommendFoodsInfo;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(RecommendFoodsInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RecommendFoodsInfo.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(recommendFoodsInfo, Long.valueOf(jCreateRow));
        String menuId = recommendFoodsInfo.getMenuId();
        if (menuId != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, menuId, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String menuName = recommendFoodsInfo.getMenuName();
        if (menuName != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, menuName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.g);
        W<RecommendFoodsSalesFacility> salesFacilities = recommendFoodsInfo.getSalesFacilities();
        if (salesFacilities == null || salesFacilities.size() != osList.Y()) {
            osList.K();
            if (salesFacilities != null) {
                for (RecommendFoodsSalesFacility recommendFoodsSalesFacility : salesFacilities) {
                    Long lValueOf = map.get(recommendFoodsSalesFacility);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsSalesFacilityRealmProxy.in(m, recommendFoodsSalesFacility, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = salesFacilities.size();
            for (int i = 0; i < size; i++) {
                RecommendFoodsSalesFacility recommendFoodsSalesFacility2 = salesFacilities.get(i);
                Long lValueOf2 = map.get(recommendFoodsSalesFacility2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsSalesFacilityRealmProxy.in(m, recommendFoodsSalesFacility2, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        String menuImageUrl = recommendFoodsInfo.getMenuImageUrl();
        if (menuImageUrl != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, menuImageUrl, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        String menuDetails = recommendFoodsInfo.getMenuDetails();
        if (menuDetails != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, menuDetails, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        }
        String menuDetailsAnnotation = recommendFoodsInfo.getMenuDetailsAnnotation();
        if (menuDetailsAnnotation != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, menuDetailsAnnotation, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
        }
        RecommendFoodsPriceInfo prices = recommendFoodsInfo.getPrices();
        if (prices != null) {
            Long lValueOf3 = map.get(prices);
            if (lValueOf3 == null) {
                lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceInfoRealmProxy.on(m, prices, map));
            }
            Table.nativeSetLink(nativePtr, aVar.k, jCreateRow, lValueOf3.longValue(), false);
        } else {
            Table.nativeNullifyLink(nativePtr, aVar.k, jCreateRow);
        }
        String analyticsName = recommendFoodsInfo.getAnalyticsName();
        if (analyticsName != null) {
            Table.nativeSetString(nativePtr, aVar.l, jCreateRow, analyticsName, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.l, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void qn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table table;
        long j;
        long j2;
        long j3;
        Table tableN1 = m.n1(RecommendFoodsInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RecommendFoodsInfo.class);
        while (it.hasNext()) {
            RecommendFoodsInfo recommendFoodsInfo = (RecommendFoodsInfo) it.next();
            if (!map.containsKey(recommendFoodsInfo)) {
                if ((recommendFoodsInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(recommendFoodsInfo)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) recommendFoodsInfo;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(recommendFoodsInfo, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(recommendFoodsInfo, Long.valueOf(jCreateRow));
                String menuId = recommendFoodsInfo.getMenuId();
                if (menuId != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, menuId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String menuName = recommendFoodsInfo.getMenuName();
                if (menuName != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, menuName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.g);
                W<RecommendFoodsSalesFacility> salesFacilities = recommendFoodsInfo.getSalesFacilities();
                if (salesFacilities == null || salesFacilities.size() != osList.Y()) {
                    table = tableN1;
                    j = nativePtr;
                    j2 = jCreateRow;
                    osList.K();
                    if (salesFacilities != null) {
                        for (RecommendFoodsSalesFacility recommendFoodsSalesFacility : salesFacilities) {
                            Long lValueOf = map.get(recommendFoodsSalesFacility);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsSalesFacilityRealmProxy.in(m, recommendFoodsSalesFacility, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = salesFacilities.size();
                    int i = 0;
                    while (i < size) {
                        RecommendFoodsSalesFacility recommendFoodsSalesFacility2 = salesFacilities.get(i);
                        Long lValueOf2 = map.get(recommendFoodsSalesFacility2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsSalesFacilityRealmProxy.in(m, recommendFoodsSalesFacility2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                        i++;
                        salesFacilities = salesFacilities;
                        tableN1 = tableN1;
                        nativePtr = nativePtr;
                        jCreateRow = jCreateRow;
                    }
                    table = tableN1;
                    j = nativePtr;
                    j2 = jCreateRow;
                }
                String menuImageUrl = recommendFoodsInfo.getMenuImageUrl();
                if (menuImageUrl != null) {
                    nativePtr = j;
                    j3 = j2;
                    Table.nativeSetString(nativePtr, aVar.h, j3, menuImageUrl, false);
                } else {
                    nativePtr = j;
                    j3 = j2;
                    Table.nativeSetNull(nativePtr, aVar.h, j3, false);
                }
                String menuDetails = recommendFoodsInfo.getMenuDetails();
                if (menuDetails != null) {
                    Table.nativeSetString(nativePtr, aVar.i, j3, menuDetails, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, j3, false);
                }
                String menuDetailsAnnotation = recommendFoodsInfo.getMenuDetailsAnnotation();
                if (menuDetailsAnnotation != null) {
                    Table.nativeSetString(nativePtr, aVar.j, j3, menuDetailsAnnotation, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, j3, false);
                }
                RecommendFoodsPriceInfo prices = recommendFoodsInfo.getPrices();
                if (prices != null) {
                    Long lValueOf3 = map.get(prices);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceInfoRealmProxy.on(m, prices, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.k, j3, lValueOf3.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.k, j3);
                }
                String analyticsName = recommendFoodsInfo.getAnalyticsName();
                if (analyticsName != null) {
                    Table.nativeSetString(nativePtr, aVar.l, j3, analyticsName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.l, j3, false);
                }
                tableN1 = table;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsInfoRealmProxy rn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(RecommendFoodsInfo.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsInfoRealmProxy jp_tokyodisneyresort_portalapp_domain_data_recommendfoodsinforealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsInfoRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_recommendfoodsinforealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo, io.realm.InterfaceC1624w3
    public void Ei(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                this.j.f().n(this.i.j);
                return;
            } else {
                this.j.f().a(this.i.j, str);
                return;
            }
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                qVarF.b().N(this.i.j, qVarF.T(), true);
            } else {
                qVarF.b().O(this.i.j, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo, io.realm.InterfaceC1624w3
    public void Hh(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'menuName' to null.");
            }
            this.j.f().a(this.i.f, str);
            return;
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'menuName' to null.");
            }
            qVarF.b().O(this.i.f, qVarF.T(), str, true);
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.j != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.i = (a) dVar.c();
        J<RecommendFoodsInfo> j = new J<>(this);
        this.j = j;
        j.m(dVar.e());
        this.j.n(dVar.f());
        this.j.j(dVar.b());
        this.j.l(dVar.d());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo, io.realm.InterfaceC1624w3
    public void Md(RecommendFoodsPriceInfo recommendFoodsPriceInfo) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.j.e();
        if (!this.j.g()) {
            this.j.e().i();
            if (recommendFoodsPriceInfo == 0) {
                this.j.f().J(this.i.k);
                return;
            } else {
                this.j.b(recommendFoodsPriceInfo);
                this.j.f().i(this.i.k, ((io.realm.internal.o) recommendFoodsPriceInfo).wd().f().T());
                return;
            }
        }
        if (this.j.c()) {
            if (this.j.d().contains("prices")) {
                abstractC1490c0 = recommendFoodsPriceInfo;
                return;
            }
            if (recommendFoodsPriceInfo != 0) {
                boolean zWm = AbstractC1490c0.Wm(recommendFoodsPriceInfo);
                abstractC1490c0 = recommendFoodsPriceInfo;
                if (!zWm) {
                    abstractC1490c0 = (RecommendFoodsPriceInfo) m.Z0(recommendFoodsPriceInfo, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.j.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.i.k);
            } else {
                this.j.b(abstractC1490c0);
                qVarF.b().L(this.i.k, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo, io.realm.InterfaceC1624w3
    public void Tg(W<RecommendFoodsSalesFacility> w) {
        int i = 0;
        if (this.j.g()) {
            if (!this.j.c() || this.j.d().contains("salesFacilities")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.j.e();
                W<RecommendFoodsSalesFacility> w2 = new W<>();
                for (RecommendFoodsSalesFacility recommendFoodsSalesFacility : w) {
                    if (recommendFoodsSalesFacility == null || AbstractC1490c0.Wm(recommendFoodsSalesFacility)) {
                        w2.add(recommendFoodsSalesFacility);
                    } else {
                        w2.add((RecommendFoodsSalesFacility) m.Z0(recommendFoodsSalesFacility, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.j.e().i();
        OsList osListG = this.j.f().G(this.i.g);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RecommendFoodsSalesFacility) w.get(i);
                this.j.b(z);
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
            Z z2 = (RecommendFoodsSalesFacility) w.get(i);
            this.j.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo, io.realm.InterfaceC1624w3
    public void Ul(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'menuId' to null.");
            }
            this.j.f().a(this.i.e, str);
            return;
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'menuId' to null.");
            }
            qVarF.b().O(this.i.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo, io.realm.InterfaceC1624w3
    /* JADX INFO: renamed from: Yl */
    public String getMenuDetails() {
        this.j.e().i();
        return this.j.f().O(this.i.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo, io.realm.InterfaceC1624w3
    /* JADX INFO: renamed from: Z8 */
    public String getMenuImageUrl() {
        this.j.e().i();
        return this.j.f().O(this.i.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo, io.realm.InterfaceC1624w3
    public void bg(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                this.j.f().n(this.i.i);
                return;
            } else {
                this.j.f().a(this.i.i, str);
                return;
            }
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                qVarF.b().N(this.i.i, qVarF.T(), true);
            } else {
                qVarF.b().O(this.i.i, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo, io.realm.InterfaceC1624w3
    /* JADX INFO: renamed from: g8 */
    public W<RecommendFoodsSalesFacility> getSalesFacilities() {
        this.j.e().i();
        W<RecommendFoodsSalesFacility> w = this.k;
        if (w != null) {
            return w;
        }
        W<RecommendFoodsSalesFacility> w2 = new W<>(RecommendFoodsSalesFacility.class, this.j.f().G(this.i.g), this.j.e());
        this.k = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo, io.realm.InterfaceC1624w3
    /* JADX INFO: renamed from: hl */
    public String getMenuId() {
        this.j.e().i();
        return this.j.f().O(this.i.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo, io.realm.InterfaceC1624w3
    /* JADX INFO: renamed from: k3 */
    public RecommendFoodsPriceInfo getPrices() {
        this.j.e().i();
        if (this.j.f().N(this.i.k)) {
            return null;
        }
        return (RecommendFoodsPriceInfo) this.j.e().Q(RecommendFoodsPriceInfo.class, this.j.f().q(this.i.k), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo, io.realm.InterfaceC1624w3
    public void q(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'analyticsName' to null.");
            }
            this.j.f().a(this.i.l, str);
            return;
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'analyticsName' to null.");
            }
            qVarF.b().O(this.i.l, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo, io.realm.InterfaceC1624w3
    /* JADX INFO: renamed from: qi */
    public String getMenuDetailsAnnotation() {
        this.j.e().i();
        return this.j.f().O(this.i.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo, io.realm.InterfaceC1624w3
    /* JADX INFO: renamed from: r */
    public String getAnalyticsName() {
        this.j.e().i();
        return this.j.f().O(this.i.l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo, io.realm.InterfaceC1624w3
    /* JADX INFO: renamed from: ug */
    public String getMenuName() {
        this.j.e().i();
        return this.j.f().O(this.i.f);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.j;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo, io.realm.InterfaceC1624w3
    public void xd(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                this.j.f().n(this.i.h);
                return;
            } else {
                this.j.f().a(this.i.h, str);
                return;
            }
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                qVarF.b().N(this.i.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.i.h, qVarF.T(), str, true);
            }
        }
    }
}
