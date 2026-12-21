package io.realm;

import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPriceInfo;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsSalesFacility;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsInfoRealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface A3 {
    /* JADX INFO: renamed from: Bm */
    String getMenuDetails();

    /* JADX INFO: renamed from: Jl */
    String getMenuId();

    void Ld(String str);

    /* JADX INFO: renamed from: Mg */
    String getMenuName();

    /* JADX INFO: renamed from: Oi */
    String getMenuDetailsAnnotation();

    void ae(RecommendFoodsPriceInfo recommendFoodsPriceInfo);

    void cj(String str);

    /* JADX INFO: renamed from: d9 */
    String getMenuImageUrl();

    void di(String str);

    /* JADX INFO: renamed from: k3 */
    RecommendFoodsPriceInfo getPrices();

    /* JADX INFO: renamed from: k8 */
    W<RecommendFoodsSalesFacility> getSalesFacilities();

    void mh(W<RecommendFoodsSalesFacility> w10);

    void q(String str);

    /* JADX INFO: renamed from: r */
    String getAnalyticsName();

    void tg(String str);

    void xm(String str);
}
