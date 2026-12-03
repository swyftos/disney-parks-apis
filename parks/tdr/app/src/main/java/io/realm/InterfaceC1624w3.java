package io.realm;

import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsPriceInfo;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsSalesFacility;

/* JADX INFO: renamed from: io.realm.w3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsInfoRealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface InterfaceC1624w3 {
    void Ei(String str);

    void Hh(String str);

    void Md(RecommendFoodsPriceInfo recommendFoodsPriceInfo);

    void Tg(W<RecommendFoodsSalesFacility> w);

    void Ul(String str);

    /* JADX INFO: renamed from: Yl */
    String getMenuDetails();

    /* JADX INFO: renamed from: Z8 */
    String getMenuImageUrl();

    void bg(String str);

    /* JADX INFO: renamed from: g8 */
    W<RecommendFoodsSalesFacility> getSalesFacilities();

    /* JADX INFO: renamed from: hl */
    String getMenuId();

    /* JADX INFO: renamed from: k3 */
    RecommendFoodsPriceInfo getPrices();

    void q(String str);

    /* JADX INFO: renamed from: qi */
    String getMenuDetailsAnnotation();

    /* JADX INFO: renamed from: r */
    String getAnalyticsName();

    /* JADX INFO: renamed from: ug */
    String getMenuName();

    void xd(String str);
}
