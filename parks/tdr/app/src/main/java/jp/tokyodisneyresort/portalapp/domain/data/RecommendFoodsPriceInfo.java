package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1629x3;
import io.realm.internal.o;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: RecommendFoodsPriceInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010 \n\u0002\b\u0004\b\u0096\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010\u0018\u001a\u0004\b!\u0010\u001a\"\u0004\b\"\u0010\u001cR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0018\u001a\u0004\b$\u0010\u001a\"\u0004\b%\u0010\u001cR$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0018\u001a\u0004\b'\u0010\u001a\"\u0004\b(\u0010\u001cR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00020/8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u00101¨\u00063"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPriceInfo;", "Lio/realm/c0;", "Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPrice;", "price1", "price2", "price3", "price4", "price5", "Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPriceRange;", "priceRange", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPrice;Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPrice;Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPrice;Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPrice;Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPrice;Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPriceRange;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPrice;", "Zm", "()Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPrice;", "setPrice1", "(Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPrice;)V", "b", "an", "setPrice2", "c", "bn", "setPrice3", "d", "cn", "setPrice4", "e", "dn", "setPrice5", "f", "Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPriceRange;", "fn", "()Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPriceRange;", "setPriceRange", "(Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPriceRange;)V", "", "en", "()Ljava/util/List;", "priceList", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class RecommendFoodsPriceInfo extends AbstractC1490c0 implements InterfaceC1629x3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("price1")
    private RecommendFoodsPrice price1;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("price2")
    private RecommendFoodsPrice price2;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("price3")
    private RecommendFoodsPrice price3;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("price4")
    private RecommendFoodsPrice price4;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("price5")
    private RecommendFoodsPrice price5;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("priceRange")
    private RecommendFoodsPriceRange priceRange;

    /* JADX WARN: Multi-variable type inference failed */
    public RecommendFoodsPriceInfo() {
        this(null, null, null, null, null, null, 63, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void El(RecommendFoodsPriceRange recommendFoodsPriceRange) {
        this.priceRange = recommendFoodsPriceRange;
    }

    public void Ia(RecommendFoodsPrice recommendFoodsPrice) {
        this.price3 = recommendFoodsPrice;
    }

    public RecommendFoodsPrice Zm() {
        return getPrice1();
    }

    public RecommendFoodsPrice an() {
        return getPrice2();
    }

    public RecommendFoodsPrice bn() {
        return getPrice3();
    }

    public RecommendFoodsPrice cn() {
        return getPrice4();
    }

    public RecommendFoodsPrice dn() {
        return getPrice5();
    }

    public void e7(RecommendFoodsPrice recommendFoodsPrice) {
        this.price5 = recommendFoodsPrice;
    }

    public List<RecommendFoodsPrice> en() {
        return q.p(new RecommendFoodsPrice[]{Zm(), an(), bn(), cn(), dn()});
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommendFoodsPriceInfo)) {
            return false;
        }
        RecommendFoodsPriceInfo recommendFoodsPriceInfo = (RecommendFoodsPriceInfo) other;
        return t.a(Zm(), recommendFoodsPriceInfo.Zm()) && t.a(an(), recommendFoodsPriceInfo.an()) && t.a(bn(), recommendFoodsPriceInfo.bn()) && t.a(cn(), recommendFoodsPriceInfo.cn()) && t.a(dn(), recommendFoodsPriceInfo.dn()) && t.a(fn(), recommendFoodsPriceInfo.fn());
    }

    public RecommendFoodsPriceRange fn() {
        return getPriceRange();
    }

    /* JADX INFO: renamed from: gk, reason: from getter */
    public RecommendFoodsPrice getPrice1() {
        return this.price1;
    }

    public int hashCode() {
        return ((((((((((Zm() == null ? 0 : Zm().hashCode()) * 31) + (an() == null ? 0 : an().hashCode())) * 31) + (bn() == null ? 0 : bn().hashCode())) * 31) + (cn() == null ? 0 : cn().hashCode())) * 31) + (dn() == null ? 0 : dn().hashCode())) * 31) + (fn() != null ? fn().hashCode() : 0);
    }

    public void i9(RecommendFoodsPrice recommendFoodsPrice) {
        this.price2 = recommendFoodsPrice;
    }

    /* JADX INFO: renamed from: kj, reason: from getter */
    public RecommendFoodsPrice getPrice2() {
        return this.price2;
    }

    /* JADX INFO: renamed from: lm, reason: from getter */
    public RecommendFoodsPrice getPrice3() {
        return this.price3;
    }

    /* JADX INFO: renamed from: og, reason: from getter */
    public RecommendFoodsPrice getPrice5() {
        return this.price5;
    }

    public String toString() {
        return "RecommendFoodsPriceInfo(price1=" + Zm() + ", price2=" + an() + ", price3=" + bn() + ", price4=" + cn() + ", price5=" + dn() + ", priceRange=" + fn() + ")";
    }

    /* JADX INFO: renamed from: wl, reason: from getter */
    public RecommendFoodsPrice getPrice4() {
        return this.price4;
    }

    public void xc(RecommendFoodsPrice recommendFoodsPrice) {
        this.price1 = recommendFoodsPrice;
    }

    public void y7(RecommendFoodsPrice recommendFoodsPrice) {
        this.price4 = recommendFoodsPrice;
    }

    /* JADX INFO: renamed from: zm, reason: from getter */
    public RecommendFoodsPriceRange getPriceRange() {
        return this.priceRange;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ RecommendFoodsPriceInfo(RecommendFoodsPrice recommendFoodsPrice, RecommendFoodsPrice recommendFoodsPrice2, RecommendFoodsPrice recommendFoodsPrice3, RecommendFoodsPrice recommendFoodsPrice4, RecommendFoodsPrice recommendFoodsPrice5, RecommendFoodsPriceRange recommendFoodsPriceRange, int i, k kVar) {
        this((i & 1) != 0 ? null : recommendFoodsPrice, (i & 2) != 0 ? null : recommendFoodsPrice2, (i & 4) != 0 ? null : recommendFoodsPrice3, (i & 8) != 0 ? null : recommendFoodsPrice4, (i & 16) != 0 ? null : recommendFoodsPrice5, (i & 32) != 0 ? null : recommendFoodsPriceRange);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RecommendFoodsPriceInfo(RecommendFoodsPrice recommendFoodsPrice, RecommendFoodsPrice recommendFoodsPrice2, RecommendFoodsPrice recommendFoodsPrice3, RecommendFoodsPrice recommendFoodsPrice4, RecommendFoodsPrice recommendFoodsPrice5, RecommendFoodsPriceRange recommendFoodsPriceRange) {
        if (this instanceof o) {
            ((o) this).Ki();
        }
        xc(recommendFoodsPrice);
        i9(recommendFoodsPrice2);
        Ia(recommendFoodsPrice3);
        y7(recommendFoodsPrice4);
        e7(recommendFoodsPrice5);
        El(recommendFoodsPriceRange);
    }
}
