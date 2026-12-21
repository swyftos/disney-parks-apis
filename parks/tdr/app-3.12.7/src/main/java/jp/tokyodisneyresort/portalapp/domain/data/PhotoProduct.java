package jp.tokyodisneyresort.portalapp.domain.data;

import L7.U;
import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3541l3;
import io.realm.W;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: PhotoProduct.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000b\"\u0004\b\u0017\u0010\u0018R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0015\u001a\u0004\b \u0010\u000b\"\u0004\b!\u0010\u0018R(\u0010(\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010\"8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006)"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PhotoProduct;", "Lio/realm/c0;", "", "photoCategoryEnumValue", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPrice;", "prices", "imageUrl", "<init>", "(Ljava/lang/String;Lio/realm/W;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Hn", "setPhotoCategoryEnumValue", "(Ljava/lang/String;)V", "b", "Lio/realm/W;", "In", "()Lio/realm/W;", "setPrices", "(Lio/realm/W;)V", "c", "Gn", "setImageUrl", "LL7/U;", "value", "Fn", "()LL7/U;", "setCategory", "(LL7/U;)V", "category", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PhotoProduct extends AbstractC3465c0 implements InterfaceC3541l3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("category")
    private String photoCategoryEnumValue;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("prices")
    private W<PhotoPrice> prices;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("imageUrl")
    private String imageUrl;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoProduct() {
        this(null, null, null, 7, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: A0, reason: from getter */
    public String getImageUrl() {
        return this.imageUrl;
    }

    public void A5(String str) {
        this.photoCategoryEnumValue = str;
    }

    /* JADX INFO: renamed from: D5, reason: from getter */
    public String getPhotoCategoryEnumValue() {
        return this.photoCategoryEnumValue;
    }

    public U Fn() {
        for (U u10 : U.values()) {
            if (C4448t.a(u10.getValue(), Hn())) {
                return u10;
            }
        }
        return null;
    }

    public String Gn() {
        return getImageUrl();
    }

    public String Hn() {
        return getPhotoCategoryEnumValue();
    }

    public W<PhotoPrice> In() {
        return getPrices();
    }

    public void K0(String str) {
        this.imageUrl = str;
    }

    public void M5(W w10) {
        this.prices = w10;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoProduct)) {
            return false;
        }
        PhotoProduct photoProduct = (PhotoProduct) other;
        return C4448t.a(Hn(), photoProduct.Hn()) && C4448t.a(In(), photoProduct.In()) && C4448t.a(Gn(), photoProduct.Gn());
    }

    public int hashCode() {
        return (((Hn().hashCode() * 31) + In().hashCode()) * 31) + (Gn() == null ? 0 : Gn().hashCode());
    }

    /* JADX INFO: renamed from: k3, reason: from getter */
    public W getPrices() {
        return this.prices;
    }

    public String toString() {
        return "PhotoProduct(photoCategoryEnumValue=" + Hn() + ", prices=" + In() + ", imageUrl=" + Gn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PhotoProduct(String str, W w10, String str2, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "CD" : str, (i10 & 2) != 0 ? new W() : w10, (i10 & 4) != 0 ? null : str2);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoProduct(String photoCategoryEnumValue, W<PhotoPrice> prices, String str) {
        C4448t.f(photoCategoryEnumValue, "photoCategoryEnumValue");
        C4448t.f(prices, "prices");
        if (this instanceof o) {
            ((o) this).jj();
        }
        A5(photoCategoryEnumValue);
        M5(prices);
        K0(str);
    }
}
