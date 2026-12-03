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
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPriceInfo;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPriceRange;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceInfoRealmProxy extends RecommendFoodsPriceInfo implements io.realm.internal.o, InterfaceC1629x3 {
    private static final OsObjectSchemaInfo i = kn();
    private a g;
    private J<RecommendFoodsPriceInfo> h;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;

        a(OsSchemaInfo osSchemaInfo) {
            super(6);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("RecommendFoodsPriceInfo");
            this.e = a("price1", "price1", osObjectSchemaInfoB);
            this.f = a("price2", "price2", osObjectSchemaInfoB);
            this.g = a("price3", "price3", osObjectSchemaInfoB);
            this.h = a("price4", "price4", osObjectSchemaInfoB);
            this.i = a("price5", "price5", osObjectSchemaInfoB);
            this.j = a("priceRange", "priceRange", osObjectSchemaInfoB);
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
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceInfoRealmProxy() {
        this.h.k();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005a  */
    /* JADX WARN: Code duplicated, block: B:17:0x005e  */
    /* JADX WARN: Code duplicated, block: B:19:0x0066  */
    /* JADX WARN: Code duplicated, block: B:20:0x006a  */
    /* JADX WARN: Code duplicated, block: B:23:0x0082  */
    /* JADX WARN: Code duplicated, block: B:24:0x0086  */
    /* JADX WARN: Code duplicated, block: B:26:0x008e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0092  */
    /* JADX WARN: Code duplicated, block: B:30:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00de  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:48:0x0106  */
    /* JADX WARN: Code duplicated, block: B:50:0x010a  */
    public static RecommendFoodsPriceInfo gn(M m, a aVar, RecommendFoodsPriceInfo recommendFoodsPriceInfo, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Set<EnumC1610u> set2;
        Map map2;
        RecommendFoodsPrice price2;
        RecommendFoodsPrice recommendFoodsPrice;
        RecommendFoodsPrice price3;
        RecommendFoodsPrice recommendFoodsPrice2;
        RecommendFoodsPrice price4;
        RecommendFoodsPrice recommendFoodsPrice3;
        RecommendFoodsPrice price5;
        RecommendFoodsPrice recommendFoodsPrice4;
        RecommendFoodsPriceRange priceRange;
        RecommendFoodsPriceRange recommendFoodsPriceRange;
        io.realm.internal.o oVar = map.get(recommendFoodsPriceInfo);
        if (oVar != null) {
            return (RecommendFoodsPriceInfo) oVar;
        }
        jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceInfoRealmProxy jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn = qn(m, new OsObjectBuilder(m.n1(RecommendFoodsPriceInfo.class), set).o1());
        map.put(recommendFoodsPriceInfo, jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn);
        RecommendFoodsPrice price1 = recommendFoodsPriceInfo.getPrice1();
        if (price1 != null) {
            RecommendFoodsPrice recommendFoodsPrice5 = (RecommendFoodsPrice) map.get(price1);
            if (recommendFoodsPrice5 != null) {
                jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn.xc(recommendFoodsPrice5);
            } else {
                m2 = m;
                z2 = z;
                Map map3 = map;
                set2 = set;
                jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn.xc(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.a) m.Y().h(RecommendFoodsPrice.class), price1, z2, map3, set2));
                map2 = map3;
            }
            price2 = recommendFoodsPriceInfo.getPrice2();
            if (price2 == null) {
                jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn.i9(null);
            } else {
                recommendFoodsPrice = (RecommendFoodsPrice) map2.get(price2);
                if (recommendFoodsPrice != null) {
                    jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn.i9(recommendFoodsPrice);
                } else {
                    jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn.i9(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.a) m2.Y().h(RecommendFoodsPrice.class), price2, z2, map2, set2));
                }
            }
            price3 = recommendFoodsPriceInfo.getPrice3();
            if (price3 == null) {
                jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn.Ia(null);
            } else {
                recommendFoodsPrice2 = (RecommendFoodsPrice) map2.get(price3);
                if (recommendFoodsPrice2 != null) {
                    jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn.Ia(recommendFoodsPrice2);
                } else {
                    jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn.Ia(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.a) m2.Y().h(RecommendFoodsPrice.class), price3, z2, map2, set2));
                }
            }
            price4 = recommendFoodsPriceInfo.getPrice4();
            if (price4 == null) {
                jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn.y7(null);
            } else {
                recommendFoodsPrice3 = (RecommendFoodsPrice) map2.get(price4);
                if (recommendFoodsPrice3 != null) {
                    jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn.y7(recommendFoodsPrice3);
                } else {
                    jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn.y7(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.a) m2.Y().h(RecommendFoodsPrice.class), price4, z2, map2, set2));
                }
            }
            price5 = recommendFoodsPriceInfo.getPrice5();
            if (price5 == null) {
                jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn.e7(null);
            } else {
                recommendFoodsPrice4 = (RecommendFoodsPrice) map2.get(price5);
                if (recommendFoodsPrice4 != null) {
                    jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn.e7(recommendFoodsPrice4);
                } else {
                    jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn.e7(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.a) m2.Y().h(RecommendFoodsPrice.class), price5, z2, map2, set2));
                }
            }
            priceRange = recommendFoodsPriceInfo.getPriceRange();
            if (priceRange == null) {
                jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn.El(null);
                return jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn;
            }
            recommendFoodsPriceRange = (RecommendFoodsPriceRange) map2.get(priceRange);
            if (recommendFoodsPriceRange != null) {
                jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn.El(recommendFoodsPriceRange);
                return jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn;
            }
            jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn.El(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRangeRealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRangeRealmProxy.a) m2.Y().h(RecommendFoodsPriceRange.class), priceRange, z2, map2, set2));
            return jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn.xc(null);
        m2 = m;
        z2 = z;
        map2 = map;
        set2 = set;
        price2 = recommendFoodsPriceInfo.getPrice2();
        if (price2 == null) {
            jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn.i9(null);
        } else {
            recommendFoodsPrice = (RecommendFoodsPrice) map2.get(price2);
            if (recommendFoodsPrice != null) {
                jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn.i9(recommendFoodsPrice);
            } else {
                jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn.i9(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.a) m2.Y().h(RecommendFoodsPrice.class), price2, z2, map2, set2));
            }
        }
        price3 = recommendFoodsPriceInfo.getPrice3();
        if (price3 == null) {
            jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn.Ia(null);
        } else {
            recommendFoodsPrice2 = (RecommendFoodsPrice) map2.get(price3);
            if (recommendFoodsPrice2 != null) {
                jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn.Ia(recommendFoodsPrice2);
            } else {
                jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn.Ia(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.a) m2.Y().h(RecommendFoodsPrice.class), price3, z2, map2, set2));
            }
        }
        price4 = recommendFoodsPriceInfo.getPrice4();
        if (price4 == null) {
            jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn.y7(null);
        } else {
            recommendFoodsPrice3 = (RecommendFoodsPrice) map2.get(price4);
            if (recommendFoodsPrice3 != null) {
                jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn.y7(recommendFoodsPrice3);
            } else {
                jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn.y7(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.a) m2.Y().h(RecommendFoodsPrice.class), price4, z2, map2, set2));
            }
        }
        price5 = recommendFoodsPriceInfo.getPrice5();
        if (price5 == null) {
            jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn.e7(null);
        } else {
            recommendFoodsPrice4 = (RecommendFoodsPrice) map2.get(price5);
            if (recommendFoodsPrice4 != null) {
                jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn.e7(recommendFoodsPrice4);
            } else {
                jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn.e7(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.a) m2.Y().h(RecommendFoodsPrice.class), price5, z2, map2, set2));
            }
        }
        priceRange = recommendFoodsPriceInfo.getPriceRange();
        if (priceRange == null) {
            jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn.El(null);
            return jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn;
        }
        recommendFoodsPriceRange = (RecommendFoodsPriceRange) map2.get(priceRange);
        if (recommendFoodsPriceRange != null) {
            jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn.El(recommendFoodsPriceRange);
            return jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn.El(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRangeRealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRangeRealmProxy.a) m2.Y().h(RecommendFoodsPriceRange.class), priceRange, z2, map2, set2));
        return jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxyQn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RecommendFoodsPriceInfo hn(M m, a aVar, RecommendFoodsPriceInfo recommendFoodsPriceInfo, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((recommendFoodsPriceInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(recommendFoodsPriceInfo)) {
            io.realm.internal.o oVar = (io.realm.internal.o) recommendFoodsPriceInfo;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return recommendFoodsPriceInfo;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(recommendFoodsPriceInfo);
        return z2 != null ? (RecommendFoodsPriceInfo) z2 : gn(m, aVar, recommendFoodsPriceInfo, z, map, set);
    }

    public static a in(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RecommendFoodsPriceInfo jn(RecommendFoodsPriceInfo recommendFoodsPriceInfo, int i2, int i3, Map<Z, io.realm.internal.o.a<Z>> map) {
        RecommendFoodsPriceInfo recommendFoodsPriceInfo2;
        if (i2 > i3 || recommendFoodsPriceInfo == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(recommendFoodsPriceInfo);
        if (aVar == null) {
            recommendFoodsPriceInfo2 = new RecommendFoodsPriceInfo();
            map.put(recommendFoodsPriceInfo, new io.realm.internal.o.a<>(i2, recommendFoodsPriceInfo2));
        } else {
            if (i2 >= aVar.a) {
                return (RecommendFoodsPriceInfo) aVar.b;
            }
            RecommendFoodsPriceInfo recommendFoodsPriceInfo3 = (RecommendFoodsPriceInfo) aVar.b;
            aVar.a = i2;
            recommendFoodsPriceInfo2 = recommendFoodsPriceInfo3;
        }
        int i4 = i2 + 1;
        recommendFoodsPriceInfo2.xc(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.dn(recommendFoodsPriceInfo.getPrice1(), i4, i3, map));
        recommendFoodsPriceInfo2.i9(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.dn(recommendFoodsPriceInfo.getPrice2(), i4, i3, map));
        recommendFoodsPriceInfo2.Ia(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.dn(recommendFoodsPriceInfo.getPrice3(), i4, i3, map));
        recommendFoodsPriceInfo2.y7(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.dn(recommendFoodsPriceInfo.getPrice4(), i4, i3, map));
        recommendFoodsPriceInfo2.e7(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.dn(recommendFoodsPriceInfo.getPrice5(), i4, i3, map));
        recommendFoodsPriceInfo2.El(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRangeRealmProxy.en(recommendFoodsPriceInfo.getPriceRange(), i4, i3, map));
        return recommendFoodsPriceInfo2;
    }

    private static OsObjectSchemaInfo kn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "RecommendFoodsPriceInfo", false, 6, 0);
        RealmFieldType realmFieldType = RealmFieldType.OBJECT;
        bVar.a("", "price1", realmFieldType, "RecommendFoodsPrice");
        bVar.a("", "price2", realmFieldType, "RecommendFoodsPrice");
        bVar.a("", "price3", realmFieldType, "RecommendFoodsPrice");
        bVar.a("", "price4", realmFieldType, "RecommendFoodsPrice");
        bVar.a("", "price5", realmFieldType, "RecommendFoodsPrice");
        bVar.a("", "priceRange", realmFieldType, "RecommendFoodsPriceRange");
        return bVar.d();
    }

    public static OsObjectSchemaInfo ln() {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long mn(M m, RecommendFoodsPriceInfo recommendFoodsPriceInfo, Map<Z, Long> map) {
        if ((recommendFoodsPriceInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(recommendFoodsPriceInfo)) {
            io.realm.internal.o oVar = (io.realm.internal.o) recommendFoodsPriceInfo;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(RecommendFoodsPriceInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RecommendFoodsPriceInfo.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(recommendFoodsPriceInfo, Long.valueOf(jCreateRow));
        RecommendFoodsPrice price1 = recommendFoodsPriceInfo.getPrice1();
        if (price1 != null) {
            Long lValueOf = map.get(price1);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.gn(m, price1, map));
            }
            Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
        }
        RecommendFoodsPrice price2 = recommendFoodsPriceInfo.getPrice2();
        if (price2 != null) {
            Long lValueOf2 = map.get(price2);
            if (lValueOf2 == null) {
                lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.gn(m, price2, map));
            }
            Table.nativeSetLink(nativePtr, aVar.f, jCreateRow, lValueOf2.longValue(), false);
        }
        RecommendFoodsPrice price3 = recommendFoodsPriceInfo.getPrice3();
        if (price3 != null) {
            Long lValueOf3 = map.get(price3);
            if (lValueOf3 == null) {
                lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.gn(m, price3, map));
            }
            Table.nativeSetLink(nativePtr, aVar.g, jCreateRow, lValueOf3.longValue(), false);
        }
        RecommendFoodsPrice price4 = recommendFoodsPriceInfo.getPrice4();
        if (price4 != null) {
            Long lValueOf4 = map.get(price4);
            if (lValueOf4 == null) {
                lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.gn(m, price4, map));
            }
            Table.nativeSetLink(nativePtr, aVar.h, jCreateRow, lValueOf4.longValue(), false);
        }
        RecommendFoodsPrice price5 = recommendFoodsPriceInfo.getPrice5();
        if (price5 != null) {
            Long lValueOf5 = map.get(price5);
            if (lValueOf5 == null) {
                lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.gn(m, price5, map));
            }
            Table.nativeSetLink(nativePtr, aVar.i, jCreateRow, lValueOf5.longValue(), false);
        }
        RecommendFoodsPriceRange priceRange = recommendFoodsPriceInfo.getPriceRange();
        if (priceRange != null) {
            Long lValueOf6 = map.get(priceRange);
            if (lValueOf6 == null) {
                lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRangeRealmProxy.hn(m, priceRange, map));
            }
            Table.nativeSetLink(nativePtr, aVar.j, jCreateRow, lValueOf6.longValue(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void nn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(RecommendFoodsPriceInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RecommendFoodsPriceInfo.class);
        while (it.hasNext()) {
            RecommendFoodsPriceInfo recommendFoodsPriceInfo = (RecommendFoodsPriceInfo) it.next();
            if (!map.containsKey(recommendFoodsPriceInfo)) {
                if ((recommendFoodsPriceInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(recommendFoodsPriceInfo)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) recommendFoodsPriceInfo;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(recommendFoodsPriceInfo, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(recommendFoodsPriceInfo, Long.valueOf(jCreateRow));
                RecommendFoodsPrice price1 = recommendFoodsPriceInfo.getPrice1();
                if (price1 != null) {
                    Long lValueOf = map.get(price1);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.gn(m, price1, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
                }
                RecommendFoodsPrice price2 = recommendFoodsPriceInfo.getPrice2();
                if (price2 != null) {
                    Long lValueOf2 = map.get(price2);
                    if (lValueOf2 == null) {
                        lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.gn(m, price2, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.f, jCreateRow, lValueOf2.longValue(), false);
                }
                RecommendFoodsPrice price3 = recommendFoodsPriceInfo.getPrice3();
                if (price3 != null) {
                    Long lValueOf3 = map.get(price3);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.gn(m, price3, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.g, jCreateRow, lValueOf3.longValue(), false);
                }
                RecommendFoodsPrice price4 = recommendFoodsPriceInfo.getPrice4();
                if (price4 != null) {
                    Long lValueOf4 = map.get(price4);
                    if (lValueOf4 == null) {
                        lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.gn(m, price4, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.h, jCreateRow, lValueOf4.longValue(), false);
                }
                RecommendFoodsPrice price5 = recommendFoodsPriceInfo.getPrice5();
                if (price5 != null) {
                    Long lValueOf5 = map.get(price5);
                    if (lValueOf5 == null) {
                        lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.gn(m, price5, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.i, jCreateRow, lValueOf5.longValue(), false);
                }
                RecommendFoodsPriceRange priceRange = recommendFoodsPriceInfo.getPriceRange();
                if (priceRange != null) {
                    Long lValueOf6 = map.get(priceRange);
                    if (lValueOf6 == null) {
                        lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRangeRealmProxy.hn(m, priceRange, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.j, jCreateRow, lValueOf6.longValue(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long on(M m, RecommendFoodsPriceInfo recommendFoodsPriceInfo, Map<Z, Long> map) {
        if ((recommendFoodsPriceInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(recommendFoodsPriceInfo)) {
            io.realm.internal.o oVar = (io.realm.internal.o) recommendFoodsPriceInfo;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(RecommendFoodsPriceInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RecommendFoodsPriceInfo.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(recommendFoodsPriceInfo, Long.valueOf(jCreateRow));
        RecommendFoodsPrice price1 = recommendFoodsPriceInfo.getPrice1();
        if (price1 != null) {
            Long lValueOf = map.get(price1);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.in(m, price1, map));
            }
            Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
        } else {
            Table.nativeNullifyLink(nativePtr, aVar.e, jCreateRow);
        }
        RecommendFoodsPrice price2 = recommendFoodsPriceInfo.getPrice2();
        if (price2 != null) {
            Long lValueOf2 = map.get(price2);
            if (lValueOf2 == null) {
                lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.in(m, price2, map));
            }
            Table.nativeSetLink(nativePtr, aVar.f, jCreateRow, lValueOf2.longValue(), false);
        } else {
            Table.nativeNullifyLink(nativePtr, aVar.f, jCreateRow);
        }
        RecommendFoodsPrice price3 = recommendFoodsPriceInfo.getPrice3();
        if (price3 != null) {
            Long lValueOf3 = map.get(price3);
            if (lValueOf3 == null) {
                lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.in(m, price3, map));
            }
            Table.nativeSetLink(nativePtr, aVar.g, jCreateRow, lValueOf3.longValue(), false);
        } else {
            Table.nativeNullifyLink(nativePtr, aVar.g, jCreateRow);
        }
        RecommendFoodsPrice price4 = recommendFoodsPriceInfo.getPrice4();
        if (price4 != null) {
            Long lValueOf4 = map.get(price4);
            if (lValueOf4 == null) {
                lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.in(m, price4, map));
            }
            Table.nativeSetLink(nativePtr, aVar.h, jCreateRow, lValueOf4.longValue(), false);
        } else {
            Table.nativeNullifyLink(nativePtr, aVar.h, jCreateRow);
        }
        RecommendFoodsPrice price5 = recommendFoodsPriceInfo.getPrice5();
        if (price5 != null) {
            Long lValueOf5 = map.get(price5);
            if (lValueOf5 == null) {
                lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.in(m, price5, map));
            }
            Table.nativeSetLink(nativePtr, aVar.i, jCreateRow, lValueOf5.longValue(), false);
        } else {
            Table.nativeNullifyLink(nativePtr, aVar.i, jCreateRow);
        }
        RecommendFoodsPriceRange priceRange = recommendFoodsPriceInfo.getPriceRange();
        if (priceRange == null) {
            Table.nativeNullifyLink(nativePtr, aVar.j, jCreateRow);
            return jCreateRow;
        }
        Long lValueOf6 = map.get(priceRange);
        if (lValueOf6 == null) {
            lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRangeRealmProxy.jn(m, priceRange, map));
        }
        Table.nativeSetLink(nativePtr, aVar.j, jCreateRow, lValueOf6.longValue(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void pn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(RecommendFoodsPriceInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RecommendFoodsPriceInfo.class);
        while (it.hasNext()) {
            RecommendFoodsPriceInfo recommendFoodsPriceInfo = (RecommendFoodsPriceInfo) it.next();
            if (!map.containsKey(recommendFoodsPriceInfo)) {
                if ((recommendFoodsPriceInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(recommendFoodsPriceInfo)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) recommendFoodsPriceInfo;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(recommendFoodsPriceInfo, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(recommendFoodsPriceInfo, Long.valueOf(jCreateRow));
                RecommendFoodsPrice price1 = recommendFoodsPriceInfo.getPrice1();
                if (price1 != null) {
                    Long lValueOf = map.get(price1);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.in(m, price1, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.e, jCreateRow);
                }
                RecommendFoodsPrice price2 = recommendFoodsPriceInfo.getPrice2();
                if (price2 != null) {
                    Long lValueOf2 = map.get(price2);
                    if (lValueOf2 == null) {
                        lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.in(m, price2, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.f, jCreateRow, lValueOf2.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.f, jCreateRow);
                }
                RecommendFoodsPrice price3 = recommendFoodsPriceInfo.getPrice3();
                if (price3 != null) {
                    Long lValueOf3 = map.get(price3);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.in(m, price3, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.g, jCreateRow, lValueOf3.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.g, jCreateRow);
                }
                RecommendFoodsPrice price4 = recommendFoodsPriceInfo.getPrice4();
                if (price4 != null) {
                    Long lValueOf4 = map.get(price4);
                    if (lValueOf4 == null) {
                        lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.in(m, price4, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.h, jCreateRow, lValueOf4.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.h, jCreateRow);
                }
                RecommendFoodsPrice price5 = recommendFoodsPriceInfo.getPrice5();
                if (price5 != null) {
                    Long lValueOf5 = map.get(price5);
                    if (lValueOf5 == null) {
                        lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRealmProxy.in(m, price5, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.i, jCreateRow, lValueOf5.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.i, jCreateRow);
                }
                RecommendFoodsPriceRange priceRange = recommendFoodsPriceInfo.getPriceRange();
                if (priceRange != null) {
                    Long lValueOf6 = map.get(priceRange);
                    if (lValueOf6 == null) {
                        lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceRangeRealmProxy.jn(m, priceRange, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.j, jCreateRow, lValueOf6.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.j, jCreateRow);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceInfoRealmProxy qn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(RecommendFoodsPriceInfo.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceInfoRealmProxy jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsPriceInfoRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_recommendfoodspriceinforealmproxy;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPriceInfo, io.realm.InterfaceC1629x3
    public void El(RecommendFoodsPriceRange recommendFoodsPriceRange) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.h.e();
        if (!this.h.g()) {
            this.h.e().i();
            if (recommendFoodsPriceRange == 0) {
                this.h.f().J(this.g.j);
                return;
            } else {
                this.h.b(recommendFoodsPriceRange);
                this.h.f().i(this.g.j, ((io.realm.internal.o) recommendFoodsPriceRange).wd().f().T());
                return;
            }
        }
        if (this.h.c()) {
            if (this.h.d().contains("priceRange")) {
                abstractC1490c0 = recommendFoodsPriceRange;
                return;
            }
            if (recommendFoodsPriceRange != 0) {
                boolean zWm = AbstractC1490c0.Wm(recommendFoodsPriceRange);
                abstractC1490c0 = recommendFoodsPriceRange;
                if (!zWm) {
                    abstractC1490c0 = (RecommendFoodsPriceRange) m.Z0(recommendFoodsPriceRange, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.h.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.g.j);
            } else {
                this.h.b(abstractC1490c0);
                qVarF.b().L(this.g.j, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPriceInfo, io.realm.InterfaceC1629x3
    public void Ia(RecommendFoodsPrice recommendFoodsPrice) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.h.e();
        if (!this.h.g()) {
            this.h.e().i();
            if (recommendFoodsPrice == 0) {
                this.h.f().J(this.g.g);
                return;
            } else {
                this.h.b(recommendFoodsPrice);
                this.h.f().i(this.g.g, ((io.realm.internal.o) recommendFoodsPrice).wd().f().T());
                return;
            }
        }
        if (this.h.c()) {
            if (this.h.d().contains("price3")) {
                abstractC1490c0 = recommendFoodsPrice;
                return;
            }
            if (recommendFoodsPrice != 0) {
                boolean zWm = AbstractC1490c0.Wm(recommendFoodsPrice);
                abstractC1490c0 = recommendFoodsPrice;
                if (!zWm) {
                    abstractC1490c0 = (RecommendFoodsPrice) m.Z0(recommendFoodsPrice, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.h.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.g.g);
            } else {
                this.h.b(abstractC1490c0);
                qVarF.b().L(this.g.g, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.h != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.g = (a) dVar.c();
        J<RecommendFoodsPriceInfo> j = new J<>(this);
        this.h = j;
        j.m(dVar.e());
        this.h.n(dVar.f());
        this.h.j(dVar.b());
        this.h.l(dVar.d());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPriceInfo, io.realm.InterfaceC1629x3
    public void e7(RecommendFoodsPrice recommendFoodsPrice) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.h.e();
        if (!this.h.g()) {
            this.h.e().i();
            if (recommendFoodsPrice == 0) {
                this.h.f().J(this.g.i);
                return;
            } else {
                this.h.b(recommendFoodsPrice);
                this.h.f().i(this.g.i, ((io.realm.internal.o) recommendFoodsPrice).wd().f().T());
                return;
            }
        }
        if (this.h.c()) {
            if (this.h.d().contains("price5")) {
                abstractC1490c0 = recommendFoodsPrice;
                return;
            }
            if (recommendFoodsPrice != 0) {
                boolean zWm = AbstractC1490c0.Wm(recommendFoodsPrice);
                abstractC1490c0 = recommendFoodsPrice;
                if (!zWm) {
                    abstractC1490c0 = (RecommendFoodsPrice) m.Z0(recommendFoodsPrice, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.h.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.g.i);
            } else {
                this.h.b(abstractC1490c0);
                qVarF.b().L(this.g.i, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPriceInfo, io.realm.InterfaceC1629x3
    /* JADX INFO: renamed from: gk */
    public RecommendFoodsPrice getPrice1() {
        this.h.e().i();
        if (this.h.f().N(this.g.e)) {
            return null;
        }
        return (RecommendFoodsPrice) this.h.e().Q(RecommendFoodsPrice.class, this.h.f().q(this.g.e), false, Collections.EMPTY_LIST);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPriceInfo, io.realm.InterfaceC1629x3
    public void i9(RecommendFoodsPrice recommendFoodsPrice) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.h.e();
        if (!this.h.g()) {
            this.h.e().i();
            if (recommendFoodsPrice == 0) {
                this.h.f().J(this.g.f);
                return;
            } else {
                this.h.b(recommendFoodsPrice);
                this.h.f().i(this.g.f, ((io.realm.internal.o) recommendFoodsPrice).wd().f().T());
                return;
            }
        }
        if (this.h.c()) {
            if (this.h.d().contains("price2")) {
                abstractC1490c0 = recommendFoodsPrice;
                return;
            }
            if (recommendFoodsPrice != 0) {
                boolean zWm = AbstractC1490c0.Wm(recommendFoodsPrice);
                abstractC1490c0 = recommendFoodsPrice;
                if (!zWm) {
                    abstractC1490c0 = (RecommendFoodsPrice) m.Z0(recommendFoodsPrice, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.h.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.g.f);
            } else {
                this.h.b(abstractC1490c0);
                qVarF.b().L(this.g.f, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPriceInfo, io.realm.InterfaceC1629x3
    /* JADX INFO: renamed from: kj */
    public RecommendFoodsPrice getPrice2() {
        this.h.e().i();
        if (this.h.f().N(this.g.f)) {
            return null;
        }
        return (RecommendFoodsPrice) this.h.e().Q(RecommendFoodsPrice.class, this.h.f().q(this.g.f), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPriceInfo, io.realm.InterfaceC1629x3
    /* JADX INFO: renamed from: lm */
    public RecommendFoodsPrice getPrice3() {
        this.h.e().i();
        if (this.h.f().N(this.g.g)) {
            return null;
        }
        return (RecommendFoodsPrice) this.h.e().Q(RecommendFoodsPrice.class, this.h.f().q(this.g.g), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPriceInfo, io.realm.InterfaceC1629x3
    /* JADX INFO: renamed from: og */
    public RecommendFoodsPrice getPrice5() {
        this.h.e().i();
        if (this.h.f().N(this.g.i)) {
            return null;
        }
        return (RecommendFoodsPrice) this.h.e().Q(RecommendFoodsPrice.class, this.h.f().q(this.g.i), false, Collections.EMPTY_LIST);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.h;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPriceInfo, io.realm.InterfaceC1629x3
    /* JADX INFO: renamed from: wl */
    public RecommendFoodsPrice getPrice4() {
        this.h.e().i();
        if (this.h.f().N(this.g.h)) {
            return null;
        }
        return (RecommendFoodsPrice) this.h.e().Q(RecommendFoodsPrice.class, this.h.f().q(this.g.h), false, Collections.EMPTY_LIST);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPriceInfo, io.realm.InterfaceC1629x3
    public void xc(RecommendFoodsPrice recommendFoodsPrice) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.h.e();
        if (!this.h.g()) {
            this.h.e().i();
            if (recommendFoodsPrice == 0) {
                this.h.f().J(this.g.e);
                return;
            } else {
                this.h.b(recommendFoodsPrice);
                this.h.f().i(this.g.e, ((io.realm.internal.o) recommendFoodsPrice).wd().f().T());
                return;
            }
        }
        if (this.h.c()) {
            if (this.h.d().contains("price1")) {
                abstractC1490c0 = recommendFoodsPrice;
                return;
            }
            if (recommendFoodsPrice != 0) {
                boolean zWm = AbstractC1490c0.Wm(recommendFoodsPrice);
                abstractC1490c0 = recommendFoodsPrice;
                if (!zWm) {
                    abstractC1490c0 = (RecommendFoodsPrice) m.Z0(recommendFoodsPrice, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.h.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.g.e);
            } else {
                this.h.b(abstractC1490c0);
                qVarF.b().L(this.g.e, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPriceInfo, io.realm.InterfaceC1629x3
    public void y7(RecommendFoodsPrice recommendFoodsPrice) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.h.e();
        if (!this.h.g()) {
            this.h.e().i();
            if (recommendFoodsPrice == 0) {
                this.h.f().J(this.g.h);
                return;
            } else {
                this.h.b(recommendFoodsPrice);
                this.h.f().i(this.g.h, ((io.realm.internal.o) recommendFoodsPrice).wd().f().T());
                return;
            }
        }
        if (this.h.c()) {
            if (this.h.d().contains("price4")) {
                abstractC1490c0 = recommendFoodsPrice;
                return;
            }
            if (recommendFoodsPrice != 0) {
                boolean zWm = AbstractC1490c0.Wm(recommendFoodsPrice);
                abstractC1490c0 = recommendFoodsPrice;
                if (!zWm) {
                    abstractC1490c0 = (RecommendFoodsPrice) m.Z0(recommendFoodsPrice, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.h.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.g.h);
            } else {
                this.h.b(abstractC1490c0);
                qVarF.b().L(this.g.h, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPriceInfo, io.realm.InterfaceC1629x3
    /* JADX INFO: renamed from: zm */
    public RecommendFoodsPriceRange getPriceRange() {
        this.h.e().i();
        if (this.h.f().N(this.g.j)) {
            return null;
        }
        return (RecommendFoodsPriceRange) this.h.e().Q(RecommendFoodsPriceRange.class, this.h.f().q(this.g.j), false, Collections.EMPTY_LIST);
    }
}
