package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.D3;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: RecommendFoodsPrice.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0096\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\t\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsPrice;", "Lio/realm/c0;", "", "price", "", "note", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Integer;", "Fn", "()Ljava/lang/Integer;", "setPrice", "(Ljava/lang/Integer;)V", "b", "Ljava/lang/String;", "ua", "setNote", "(Ljava/lang/String;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class RecommendFoodsPrice extends AbstractC3465c0 implements D3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("price")
    private Integer price;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("note")
    private String note;

    /* JADX WARN: Multi-variable type inference failed */
    public RecommendFoodsPrice() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: Cc, reason: from getter */
    public Integer getPrice() {
        return this.price;
    }

    public Integer Fn() {
        return getPrice();
    }

    public void e0(String str) {
        this.note = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommendFoodsPrice)) {
            return false;
        }
        RecommendFoodsPrice recommendFoodsPrice = (RecommendFoodsPrice) other;
        return C4448t.a(Fn(), recommendFoodsPrice.Fn()) && C4448t.a(ua(), recommendFoodsPrice.ua());
    }

    /* JADX INFO: renamed from: g0, reason: from getter */
    public String getNote() {
        return this.note;
    }

    public int hashCode() {
        return ((Fn() == null ? 0 : Fn().hashCode()) * 31) + (ua() != null ? ua().hashCode() : 0);
    }

    public void oe(Integer num) {
        this.price = num;
    }

    public String toString() {
        return "RecommendFoodsPrice(price=" + Fn() + ", note=" + ua() + ")";
    }

    public String ua() {
        return getNote();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ RecommendFoodsPrice(Integer num, String str, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : str);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RecommendFoodsPrice(Integer num, String str) {
        if (this instanceof o) {
            ((o) this).jj();
        }
        oe(num);
        e0(str);
    }
}
