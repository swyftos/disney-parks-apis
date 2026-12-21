package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.B3;
import io.realm.internal.o;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: RecommendFoodsPriceInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010 \n\u0002\b\u0004\b\u0096\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010\u0018\u001a\u0004\b!\u0010\u001a\"\u0004\b\"\u0010\u001cR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0018\u001a\u0004\b$\u0010\u001a\"\u0004\b%\u0010\u001cR$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0018\u001a\u0004\b'\u0010\u001a\"\u0004\b(\u0010\u001cR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00020/8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u00101¨\u00063"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPriceInfo;", "Lio/realm/c0;", "Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPrice;", "price1", "price2", "price3", "price4", "price5", "Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPriceRange;", "priceRange", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPrice;Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPrice;Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPrice;Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPrice;Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPrice;Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPriceRange;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPrice;", "Fn", "()Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPrice;", "setPrice1", "(Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPrice;)V", "b", "Gn", "setPrice2", "c", "Hn", "setPrice3", "d", "In", "setPrice4", "e", "Jn", "setPrice5", "f", "Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPriceRange;", "Ln", "()Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPriceRange;", "setPriceRange", "(Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPriceRange;)V", "", "Kn", "()Ljava/util/List;", "priceList", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class RecommendFoodsPriceInfo extends AbstractC3465c0 implements B3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("price1")
    private RecommendFoodsPrice price1;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("price2")
    private RecommendFoodsPrice price2;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("price3")
    private RecommendFoodsPrice price3;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("price4")
    private RecommendFoodsPrice price4;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("price5")
    private RecommendFoodsPrice price5;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("priceRange")
    private RecommendFoodsPriceRange priceRange;

    /* JADX WARN: Multi-variable type inference failed */
    public RecommendFoodsPriceInfo() {
        this(null, null, null, null, null, null, 63, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public void A7(RecommendFoodsPrice recommendFoodsPrice) {
        this.price4 = recommendFoodsPrice;
    }

    public RecommendFoodsPrice Fn() {
        return getPrice1();
    }

    /* JADX INFO: renamed from: Gg, reason: from getter */
    public RecommendFoodsPrice getPrice5() {
        return this.price5;
    }

    /* JADX INFO: renamed from: Gk, reason: from getter */
    public RecommendFoodsPrice getPrice1() {
        return this.price1;
    }

    public RecommendFoodsPrice Gn() {
        return getPrice2();
    }

    public RecommendFoodsPrice Hn() {
        return getPrice3();
    }

    public RecommendFoodsPrice In() {
        return getPrice4();
    }

    public RecommendFoodsPrice Jn() {
        return getPrice5();
    }

    public void Kc(RecommendFoodsPrice recommendFoodsPrice) {
        this.price1 = recommendFoodsPrice;
    }

    /* JADX INFO: renamed from: Kj, reason: from getter */
    public RecommendFoodsPrice getPrice2() {
        return this.price2;
    }

    public List<RecommendFoodsPrice> Kn() {
        return C4423q.p(Fn(), Gn(), Hn(), In(), Jn());
    }

    public RecommendFoodsPriceRange Ln() {
        return getPriceRange();
    }

    /* JADX INFO: renamed from: Pm, reason: from getter */
    public RecommendFoodsPrice getPrice3() {
        return this.price3;
    }

    public void Sa(RecommendFoodsPrice recommendFoodsPrice) {
        this.price3 = recommendFoodsPrice;
    }

    /* JADX INFO: renamed from: Zl, reason: from getter */
    public RecommendFoodsPrice getPrice4() {
        return this.price4;
    }

    /* JADX INFO: renamed from: dn, reason: from getter */
    public RecommendFoodsPriceRange getPriceRange() {
        return this.priceRange;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommendFoodsPriceInfo)) {
            return false;
        }
        RecommendFoodsPriceInfo recommendFoodsPriceInfo = (RecommendFoodsPriceInfo) other;
        return C4448t.a(Fn(), recommendFoodsPriceInfo.Fn()) && C4448t.a(Gn(), recommendFoodsPriceInfo.Gn()) && C4448t.a(Hn(), recommendFoodsPriceInfo.Hn()) && C4448t.a(In(), recommendFoodsPriceInfo.In()) && C4448t.a(Jn(), recommendFoodsPriceInfo.Jn()) && C4448t.a(Ln(), recommendFoodsPriceInfo.Ln());
    }

    public void f7(RecommendFoodsPrice recommendFoodsPrice) {
        this.price5 = recommendFoodsPrice;
    }

    public int hashCode() {
        return ((((((((((Fn() == null ? 0 : Fn().hashCode()) * 31) + (Gn() == null ? 0 : Gn().hashCode())) * 31) + (Hn() == null ? 0 : Hn().hashCode())) * 31) + (In() == null ? 0 : In().hashCode())) * 31) + (Jn() == null ? 0 : Jn().hashCode())) * 31) + (Ln() != null ? Ln().hashCode() : 0);
    }

    public void hm(RecommendFoodsPriceRange recommendFoodsPriceRange) {
        this.priceRange = recommendFoodsPriceRange;
    }

    public void m9(RecommendFoodsPrice recommendFoodsPrice) {
        this.price2 = recommendFoodsPrice;
    }

    public String toString() {
        return "RecommendFoodsPriceInfo(price1=" + Fn() + ", price2=" + Gn() + ", price3=" + Hn() + ", price4=" + In() + ", price5=" + Jn() + ", priceRange=" + Ln() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ RecommendFoodsPriceInfo(RecommendFoodsPrice recommendFoodsPrice, RecommendFoodsPrice recommendFoodsPrice2, RecommendFoodsPrice recommendFoodsPrice3, RecommendFoodsPrice recommendFoodsPrice4, RecommendFoodsPrice recommendFoodsPrice5, RecommendFoodsPriceRange recommendFoodsPriceRange, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : recommendFoodsPrice, (i10 & 2) != 0 ? null : recommendFoodsPrice2, (i10 & 4) != 0 ? null : recommendFoodsPrice3, (i10 & 8) != 0 ? null : recommendFoodsPrice4, (i10 & 16) != 0 ? null : recommendFoodsPrice5, (i10 & 32) != 0 ? null : recommendFoodsPriceRange);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RecommendFoodsPriceInfo(RecommendFoodsPrice recommendFoodsPrice, RecommendFoodsPrice recommendFoodsPrice2, RecommendFoodsPrice recommendFoodsPrice3, RecommendFoodsPrice recommendFoodsPrice4, RecommendFoodsPrice recommendFoodsPrice5, RecommendFoodsPriceRange recommendFoodsPriceRange) {
        if (this instanceof o) {
            ((o) this).jj();
        }
        Kc(recommendFoodsPrice);
        m9(recommendFoodsPrice2);
        Sa(recommendFoodsPrice3);
        A7(recommendFoodsPrice4);
        f7(recommendFoodsPrice5);
        hm(recommendFoodsPriceRange);
    }
}
