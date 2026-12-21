package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.A3;
import io.realm.AbstractC3465c0;
import io.realm.W;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: RecommendFoodsInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\b\u0096\b\u0018\u00002\u00020\u0001Be\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u0011\"\u0004\b!\u0010\u001eR(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001b\u001a\u0004\b)\u0010\u0011\"\u0004\b*\u0010\u001eR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010\u001b\u001a\u0004\b,\u0010\u0011\"\u0004\b-\u0010\u001eR$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b.\u0010\u001b\u001a\u0004\b/\u0010\u0011\"\u0004\b0\u0010\u001eR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010\r\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b7\u0010\u001b\u001a\u0004\b8\u0010\u0011\"\u0004\b9\u0010\u001e¨\u0006:"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsInfo;", "Lio/realm/c0;", "", "menuId", "menuName", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsSalesFacility;", "salesFacilities", "menuImageUrl", "menuDetails", "menuDetailsAnnotation", "Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPriceInfo;", "prices", "analyticsName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPriceInfo;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "In", "setMenuId", "(Ljava/lang/String;)V", "b", "Kn", "setMenuName", "c", "Lio/realm/W;", "Mn", "()Lio/realm/W;", "setSalesFacilities", "(Lio/realm/W;)V", "d", "Jn", "setMenuImageUrl", "e", "Gn", "setMenuDetails", "f", "Hn", "setMenuDetailsAnnotation", "g", "Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPriceInfo;", "Ln", "()Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPriceInfo;", "setPrices", "(Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPriceInfo;)V", "h", "Fn", "setAnalyticsName", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class RecommendFoodsInfo extends AbstractC3465c0 implements A3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("menuId")
    private String menuId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("menuName")
    private String menuName;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("salesFacilities")
    private W<RecommendFoodsSalesFacility> salesFacilities;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("menuImageUrl")
    private String menuImageUrl;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("menuDetails")
    private String menuDetails;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("menuDetailsAnnotation")
    private String menuDetailsAnnotation;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @c("prices")
    private RecommendFoodsPriceInfo prices;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @c("analyticsName")
    private String analyticsName;

    /* JADX WARN: Multi-variable type inference failed */
    public RecommendFoodsInfo() {
        this(null, null, null, null, null, null, null, null, 255, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: Bm, reason: from getter */
    public String getMenuDetails() {
        return this.menuDetails;
    }

    public String Fn() {
        return getAnalyticsName();
    }

    public String Gn() {
        return getMenuDetails();
    }

    public String Hn() {
        return getMenuDetailsAnnotation();
    }

    public String In() {
        return getMenuId();
    }

    /* JADX INFO: renamed from: Jl, reason: from getter */
    public String getMenuId() {
        return this.menuId;
    }

    public String Jn() {
        return getMenuImageUrl();
    }

    public String Kn() {
        return getMenuName();
    }

    public void Ld(String str) {
        this.menuImageUrl = str;
    }

    public RecommendFoodsPriceInfo Ln() {
        return getPrices();
    }

    /* JADX INFO: renamed from: Mg, reason: from getter */
    public String getMenuName() {
        return this.menuName;
    }

    public W<RecommendFoodsSalesFacility> Mn() {
        return getSalesFacilities();
    }

    /* JADX INFO: renamed from: Oi, reason: from getter */
    public String getMenuDetailsAnnotation() {
        return this.menuDetailsAnnotation;
    }

    public void ae(RecommendFoodsPriceInfo recommendFoodsPriceInfo) {
        this.prices = recommendFoodsPriceInfo;
    }

    public void cj(String str) {
        this.menuDetailsAnnotation = str;
    }

    /* JADX INFO: renamed from: d9, reason: from getter */
    public String getMenuImageUrl() {
        return this.menuImageUrl;
    }

    public void di(String str) {
        this.menuName = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommendFoodsInfo)) {
            return false;
        }
        RecommendFoodsInfo recommendFoodsInfo = (RecommendFoodsInfo) other;
        return C4448t.a(In(), recommendFoodsInfo.In()) && C4448t.a(Kn(), recommendFoodsInfo.Kn()) && C4448t.a(Mn(), recommendFoodsInfo.Mn()) && C4448t.a(Jn(), recommendFoodsInfo.Jn()) && C4448t.a(Gn(), recommendFoodsInfo.Gn()) && C4448t.a(Hn(), recommendFoodsInfo.Hn()) && C4448t.a(Ln(), recommendFoodsInfo.Ln()) && C4448t.a(Fn(), recommendFoodsInfo.Fn());
    }

    public int hashCode() {
        return (((((((((((((In().hashCode() * 31) + Kn().hashCode()) * 31) + Mn().hashCode()) * 31) + (Jn() == null ? 0 : Jn().hashCode())) * 31) + (Gn() == null ? 0 : Gn().hashCode())) * 31) + (Hn() == null ? 0 : Hn().hashCode())) * 31) + (Ln() != null ? Ln().hashCode() : 0)) * 31) + Fn().hashCode();
    }

    /* JADX INFO: renamed from: k3, reason: from getter */
    public RecommendFoodsPriceInfo getPrices() {
        return this.prices;
    }

    /* JADX INFO: renamed from: k8, reason: from getter */
    public W getSalesFacilities() {
        return this.salesFacilities;
    }

    public void mh(W w10) {
        this.salesFacilities = w10;
    }

    public void q(String str) {
        this.analyticsName = str;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public String getAnalyticsName() {
        return this.analyticsName;
    }

    public void tg(String str) {
        this.menuDetails = str;
    }

    public String toString() {
        return "RecommendFoodsInfo(menuId=" + In() + ", menuName=" + Kn() + ", salesFacilities=" + Mn() + ", menuImageUrl=" + Jn() + ", menuDetails=" + Gn() + ", menuDetailsAnnotation=" + Hn() + ", prices=" + Ln() + ", analyticsName=" + Fn() + ")";
    }

    public void xm(String str) {
        this.menuId = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ RecommendFoodsInfo(String str, String str2, W w10, String str3, String str4, String str5, RecommendFoodsPriceInfo recommendFoodsPriceInfo, String str6, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? new W() : w10, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? null : recommendFoodsPriceInfo, (i10 & 128) != 0 ? "" : str6);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RecommendFoodsInfo(String menuId, String menuName, W<RecommendFoodsSalesFacility> salesFacilities, String str, String str2, String str3, RecommendFoodsPriceInfo recommendFoodsPriceInfo, String analyticsName) {
        C4448t.f(menuId, "menuId");
        C4448t.f(menuName, "menuName");
        C4448t.f(salesFacilities, "salesFacilities");
        C4448t.f(analyticsName, "analyticsName");
        if (this instanceof o) {
            ((o) this).jj();
        }
        xm(menuId);
        di(menuName);
        mh(salesFacilities);
        Ld(str);
        tg(str2);
        cj(str3);
        ae(recommendFoodsPriceInfo);
        q(analyticsName);
    }
}
