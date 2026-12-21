package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3535k3;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: PhotoPrice.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0096\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\r\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\r\"\u0004\b\u001a\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u0017R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000b\"\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPrice;", "Lio/realm/c0;", "", "priceTaxIncluded", "quantityMin", "quantityMax", "", "productId", "<init>", "(IIILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "Fn", "setPriceTaxIncluded", "(I)V", "b", "In", "setQuantityMin", "c", "Hn", "setQuantityMax", "d", "Ljava/lang/String;", "Gn", "setProductId", "(Ljava/lang/String;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PhotoPrice extends AbstractC3465c0 implements InterfaceC3535k3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("priceTaxIncluded")
    private int priceTaxIncluded;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("quantityMin")
    private int quantityMin;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("quantityMax")
    private int quantityMax;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("productId")
    private String productId;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoPrice() {
        this(0, 0, 0, null, 15, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: Ef, reason: from getter */
    public int getQuantityMax() {
        return this.quantityMax;
    }

    public int Fn() {
        return getPriceTaxIncluded();
    }

    public String Gn() {
        return getProductId();
    }

    /* JADX INFO: renamed from: He, reason: from getter */
    public int getQuantityMin() {
        return this.quantityMin;
    }

    public int Hn() {
        return getQuantityMax();
    }

    public int In() {
        return getQuantityMin();
    }

    public void Nj(String str) {
        this.productId = str;
    }

    /* JADX INFO: renamed from: Nk, reason: from getter */
    public int getPriceTaxIncluded() {
        return this.priceTaxIncluded;
    }

    public void Xd(int i10) {
        this.quantityMin = i10;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoPrice)) {
            return false;
        }
        PhotoPrice photoPrice = (PhotoPrice) other;
        return Fn() == photoPrice.Fn() && In() == photoPrice.In() && Hn() == photoPrice.Hn() && C4448t.a(Gn(), photoPrice.Gn());
    }

    /* JADX INFO: renamed from: g9, reason: from getter */
    public String getProductId() {
        return this.productId;
    }

    public int hashCode() {
        return (((((Integer.hashCode(Fn()) * 31) + Integer.hashCode(In())) * 31) + Integer.hashCode(Hn())) * 31) + (Gn() == null ? 0 : Gn().hashCode());
    }

    public void oi(int i10) {
        this.priceTaxIncluded = i10;
    }

    public String toString() {
        return "PhotoPrice(priceTaxIncluded=" + Fn() + ", quantityMin=" + In() + ", quantityMax=" + Hn() + ", productId=" + Gn() + ")";
    }

    public void xe(int i10) {
        this.quantityMax = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PhotoPrice(int i10, int i11, int i12, String str, int i13, C4440k c4440k) {
        this((i13 & 1) != 0 ? 0 : i10, (i13 & 2) != 0 ? 0 : i11, (i13 & 4) != 0 ? 0 : i12, (i13 & 8) != 0 ? null : str);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoPrice(int i10, int i11, int i12, String str) {
        if (this instanceof o) {
            ((o) this).jj();
        }
        oi(i10);
        Xd(i11);
        xe(i12);
        Nj(str);
    }
}
