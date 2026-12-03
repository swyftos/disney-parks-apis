package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1624w3;
import io.realm.W;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: RecommendFoodsInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\b\u0096\b\u0018\u00002\u00020\u0001Be\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u0011\"\u0004\b!\u0010\u001eR(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001b\u001a\u0004\b)\u0010\u0011\"\u0004\b*\u0010\u001eR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010\u001b\u001a\u0004\b,\u0010\u0011\"\u0004\b-\u0010\u001eR$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b.\u0010\u001b\u001a\u0004\b/\u0010\u0011\"\u0004\b0\u0010\u001eR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010\r\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b7\u0010\u001b\u001a\u0004\b8\u0010\u0011\"\u0004\b9\u0010\u001e¨\u0006:"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsInfo;", "Lio/realm/c0;", "", "menuId", "menuName", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsSalesFacility;", "salesFacilities", "menuImageUrl", "menuDetails", "menuDetailsAnnotation", "Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPriceInfo;", "prices", "analyticsName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPriceInfo;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "cn", "setMenuId", "(Ljava/lang/String;)V", "b", "en", "setMenuName", "c", "Lio/realm/W;", "gn", "()Lio/realm/W;", "setSalesFacilities", "(Lio/realm/W;)V", "d", "dn", "setMenuImageUrl", "e", "an", "setMenuDetails", "f", "bn", "setMenuDetailsAnnotation", "g", "Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPriceInfo;", "fn", "()Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPriceInfo;", "setPrices", "(Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPriceInfo;)V", "h", "Zm", "setAnalyticsName", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class RecommendFoodsInfo extends AbstractC1490c0 implements InterfaceC1624w3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("menuId")
    private String menuId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("menuName")
    private String menuName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("salesFacilities")
    private W<RecommendFoodsSalesFacility> salesFacilities;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("menuImageUrl")
    private String menuImageUrl;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("menuDetails")
    private String menuDetails;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("menuDetailsAnnotation")
    private String menuDetailsAnnotation;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @c("prices")
    private RecommendFoodsPriceInfo prices;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @c("analyticsName")
    private String analyticsName;

    /* JADX WARN: Multi-variable type inference failed */
    public RecommendFoodsInfo() {
        this(null, null, null, null, null, null, null, null, 255, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void Ei(String str) {
        this.menuDetailsAnnotation = str;
    }

    public void Hh(String str) {
        this.menuName = str;
    }

    public void Md(RecommendFoodsPriceInfo recommendFoodsPriceInfo) {
        this.prices = recommendFoodsPriceInfo;
    }

    public void Tg(W w) {
        this.salesFacilities = w;
    }

    public void Ul(String str) {
        this.menuId = str;
    }

    /* JADX INFO: renamed from: Yl, reason: from getter */
    public String getMenuDetails() {
        return this.menuDetails;
    }

    /* JADX INFO: renamed from: Z8, reason: from getter */
    public String getMenuImageUrl() {
        return this.menuImageUrl;
    }

    public String Zm() {
        return getAnalyticsName();
    }

    public String an() {
        return getMenuDetails();
    }

    public void bg(String str) {
        this.menuDetails = str;
    }

    public String bn() {
        return getMenuDetailsAnnotation();
    }

    public String cn() {
        return getMenuId();
    }

    public String dn() {
        return getMenuImageUrl();
    }

    public String en() {
        return getMenuName();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommendFoodsInfo)) {
            return false;
        }
        RecommendFoodsInfo recommendFoodsInfo = (RecommendFoodsInfo) other;
        return t.a(cn(), recommendFoodsInfo.cn()) && t.a(en(), recommendFoodsInfo.en()) && t.a(gn(), recommendFoodsInfo.gn()) && t.a(dn(), recommendFoodsInfo.dn()) && t.a(an(), recommendFoodsInfo.an()) && t.a(bn(), recommendFoodsInfo.bn()) && t.a(fn(), recommendFoodsInfo.fn()) && t.a(Zm(), recommendFoodsInfo.Zm());
    }

    public RecommendFoodsPriceInfo fn() {
        return getPrices();
    }

    /* JADX INFO: renamed from: g8, reason: from getter */
    public W getSalesFacilities() {
        return this.salesFacilities;
    }

    public W<RecommendFoodsSalesFacility> gn() {
        return getSalesFacilities();
    }

    public int hashCode() {
        return (((((((((((((cn().hashCode() * 31) + en().hashCode()) * 31) + gn().hashCode()) * 31) + (dn() == null ? 0 : dn().hashCode())) * 31) + (an() == null ? 0 : an().hashCode())) * 31) + (bn() == null ? 0 : bn().hashCode())) * 31) + (fn() != null ? fn().hashCode() : 0)) * 31) + Zm().hashCode();
    }

    /* JADX INFO: renamed from: hl, reason: from getter */
    public String getMenuId() {
        return this.menuId;
    }

    /* JADX INFO: renamed from: k3, reason: from getter */
    public RecommendFoodsPriceInfo getPrices() {
        return this.prices;
    }

    public void q(String str) {
        this.analyticsName = str;
    }

    /* JADX INFO: renamed from: qi, reason: from getter */
    public String getMenuDetailsAnnotation() {
        return this.menuDetailsAnnotation;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public String getAnalyticsName() {
        return this.analyticsName;
    }

    public String toString() {
        return "RecommendFoodsInfo(menuId=" + cn() + ", menuName=" + en() + ", salesFacilities=" + gn() + ", menuImageUrl=" + dn() + ", menuDetails=" + an() + ", menuDetailsAnnotation=" + bn() + ", prices=" + fn() + ", analyticsName=" + Zm() + ")";
    }

    /* JADX INFO: renamed from: ug, reason: from getter */
    public String getMenuName() {
        return this.menuName;
    }

    public void xd(String str) {
        this.menuImageUrl = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ RecommendFoodsInfo(String str, String str2, W w, String str3, String str4, String str5, RecommendFoodsPriceInfo recommendFoodsPriceInfo, String str6, int i, k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? new W() : w, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : recommendFoodsPriceInfo, (i & 128) != 0 ? "" : str6);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RecommendFoodsInfo(String str, String str2, W<RecommendFoodsSalesFacility> w, String str3, String str4, String str5, RecommendFoodsPriceInfo recommendFoodsPriceInfo, String str6) {
        t.f(str, "menuId");
        t.f(str2, "menuName");
        t.f(w, "salesFacilities");
        t.f(str6, "analyticsName");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        Ul(str);
        Hh(str2);
        Tg(w);
        xd(str3);
        bg(str4);
        Ei(str5);
        Md(recommendFoodsPriceInfo);
        q(str6);
    }
}
