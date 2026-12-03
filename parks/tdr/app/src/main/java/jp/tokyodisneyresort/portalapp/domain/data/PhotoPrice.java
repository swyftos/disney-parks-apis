package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1517g3;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: PhotoPrice.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0096\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\r\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\r\"\u0004\b\u001a\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u0017R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000b\"\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPrice;", "Lio/realm/c0;", "", "priceTaxIncluded", "quantityMin", "quantityMax", "", "productId", "<init>", "(IIILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "Zm", "setPriceTaxIncluded", "(I)V", "b", "cn", "setQuantityMin", "c", "bn", "setQuantityMax", "d", "Ljava/lang/String;", "an", "setProductId", "(Ljava/lang/String;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PhotoPrice extends AbstractC1490c0 implements InterfaceC1517g3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("priceTaxIncluded")
    private int priceTaxIncluded;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("quantityMin")
    private int quantityMin;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("quantityMax")
    private int quantityMax;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("productId")
    private String productId;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoPrice() {
        this(0, 0, 0, null, 15, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void Jd(int i) {
        this.quantityMin = i;
    }

    public void Sh(int i) {
        this.priceTaxIncluded = i;
    }

    public int Zm() {
        return getPriceTaxIncluded();
    }

    public String an() {
        return getProductId();
    }

    public int bn() {
        return getQuantityMax();
    }

    /* JADX INFO: renamed from: c9, reason: from getter */
    public String getProductId() {
        return this.productId;
    }

    public int cn() {
        return getQuantityMin();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoPrice)) {
            return false;
        }
        PhotoPrice photoPrice = (PhotoPrice) other;
        return Zm() == photoPrice.Zm() && cn() == photoPrice.cn() && bn() == photoPrice.bn() && t.a(an(), photoPrice.an());
    }

    public int hashCode() {
        return (((((Integer.hashCode(Zm()) * 31) + Integer.hashCode(cn())) * 31) + Integer.hashCode(bn())) * 31) + (an() == null ? 0 : an().hashCode());
    }

    public void je(int i) {
        this.quantityMax = i;
    }

    public void nj(String str) {
        this.productId = str;
    }

    /* JADX INFO: renamed from: nk, reason: from getter */
    public int getPriceTaxIncluded() {
        return this.priceTaxIncluded;
    }

    /* JADX INFO: renamed from: of, reason: from getter */
    public int getQuantityMax() {
        return this.quantityMax;
    }

    /* JADX INFO: renamed from: se, reason: from getter */
    public int getQuantityMin() {
        return this.quantityMin;
    }

    public String toString() {
        return "PhotoPrice(priceTaxIncluded=" + Zm() + ", quantityMin=" + cn() + ", quantityMax=" + bn() + ", productId=" + an() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PhotoPrice(int i, int i2, int i3, String str, int i4, k kVar) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3, (i4 & 8) != 0 ? null : str);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoPrice(int i, int i2, int i3, String str) {
        if (this instanceof o) {
            ((o) this).Ki();
        }
        Sh(i);
        Jd(i2);
        je(i3);
        nj(str);
    }
}
