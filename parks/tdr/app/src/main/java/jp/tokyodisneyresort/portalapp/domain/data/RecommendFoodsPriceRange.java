package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1634y3;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: RecommendFoodsPriceRange.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0096\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016¨\u0006\u001a"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPriceRange;", "Lio/realm/c0;", "", "min", "max", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Integer;", "an", "()Ljava/lang/Integer;", "setMin", "(Ljava/lang/Integer;)V", "b", "Zm", "setMax", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class RecommendFoodsPriceRange extends AbstractC1490c0 implements InterfaceC1634y3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("min")
    private Integer min;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("max")
    private Integer max;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public RecommendFoodsPriceRange() {
        Integer num = null;
        this(num, num, 3, num);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public Integer Zm() {
        return getMax();
    }

    public Integer an() {
        return getMin();
    }

    /* JADX INFO: renamed from: bh, reason: from getter */
    public Integer getMax() {
        return this.max;
    }

    public void eb(Integer num) {
        this.max = num;
    }

    /* JADX INFO: renamed from: ei, reason: from getter */
    public Integer getMin() {
        return this.min;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommendFoodsPriceRange)) {
            return false;
        }
        RecommendFoodsPriceRange recommendFoodsPriceRange = (RecommendFoodsPriceRange) other;
        return t.a(an(), recommendFoodsPriceRange.an()) && t.a(Zm(), recommendFoodsPriceRange.Zm());
    }

    public int hashCode() {
        return ((an() == null ? 0 : an().hashCode()) * 31) + (Zm() != null ? Zm().hashCode() : 0);
    }

    public void qe(Integer num) {
        this.min = num;
    }

    public String toString() {
        return "RecommendFoodsPriceRange(min=" + an() + ", max=" + Zm() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ RecommendFoodsPriceRange(Integer num, Integer num2, int i, k kVar) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RecommendFoodsPriceRange(Integer num, Integer num2) {
        if (this instanceof o) {
            ((o) this).Ki();
        }
        qe(num);
        eb(num2);
    }
}
