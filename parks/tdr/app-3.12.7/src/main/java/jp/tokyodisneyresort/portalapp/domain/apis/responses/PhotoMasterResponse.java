package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC3465c0;
import io.realm.R0;
import io.realm.W;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoCareerCharSet;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoDeliveryTimeBand;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentConvenienceStore;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoProduct;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: PhotoMasterResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0096\b\u0018\u00002\u00020\u0001BG\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0019\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010\u001dR(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0019\u001a\u0004\b%\u0010\u001b\"\u0004\b&\u0010\u001d¨\u0006'"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoMasterResponse;", "Lio/realm/c0;", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoProduct;", "products", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoDeliveryTimeBand;", "deliveryTimeBands", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentConvenienceStore;", "paymentConvenienceStores", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoCareerCharSet;", "photoCareerCharSets", "<init>", "(Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/realm/W;", "In", "()Lio/realm/W;", "setProducts", "(Lio/realm/W;)V", "b", "Fn", "setDeliveryTimeBands", "c", "Gn", "setPaymentConvenienceStores", "d", "Hn", "setPhotoCareerCharSets", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PhotoMasterResponse extends AbstractC3465c0 implements R0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("products")
    private W<PhotoProduct> products;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("deliveryTimeBands")
    private W<PhotoDeliveryTimeBand> deliveryTimeBands;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("paymentConvenienceStores")
    private W<PhotoPaymentConvenienceStore> paymentConvenienceStores;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("photoCareerCharSets")
    private W<PhotoCareerCharSet> photoCareerCharSets;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoMasterResponse() {
        this(null, null, null, null, 15, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public W<PhotoDeliveryTimeBand> Fn() {
        return getDeliveryTimeBands();
    }

    public W<PhotoPaymentConvenienceStore> Gn() {
        return getPaymentConvenienceStores();
    }

    public W<PhotoCareerCharSet> Hn() {
        return getPhotoCareerCharSets();
    }

    public W<PhotoProduct> In() {
        return getProducts();
    }

    /* JADX INFO: renamed from: P8, reason: from getter */
    public W getPaymentConvenienceStores() {
        return this.paymentConvenienceStores;
    }

    public void c6(W w10) {
        this.products = w10;
    }

    public void d8(W w10) {
        this.photoCareerCharSets = w10;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoMasterResponse)) {
            return false;
        }
        PhotoMasterResponse photoMasterResponse = (PhotoMasterResponse) other;
        return C4448t.a(In(), photoMasterResponse.In()) && C4448t.a(Fn(), photoMasterResponse.Fn()) && C4448t.a(Gn(), photoMasterResponse.Gn()) && C4448t.a(Hn(), photoMasterResponse.Hn());
    }

    public int hashCode() {
        return (((((In().hashCode() * 31) + Fn().hashCode()) * 31) + Gn().hashCode()) * 31) + Hn().hashCode();
    }

    /* JADX INFO: renamed from: ne, reason: from getter */
    public W getPhotoCareerCharSets() {
        return this.photoCareerCharSets;
    }

    public void t7(W w10) {
        this.paymentConvenienceStores = w10;
    }

    public String toString() {
        return "PhotoMasterResponse(products=" + In() + ", deliveryTimeBands=" + Fn() + ", paymentConvenienceStores=" + Gn() + ", photoCareerCharSets=" + Hn() + ")";
    }

    /* JADX INFO: renamed from: u6, reason: from getter */
    public W getProducts() {
        return this.products;
    }

    /* JADX INFO: renamed from: wk, reason: from getter */
    public W getDeliveryTimeBands() {
        return this.deliveryTimeBands;
    }

    public void zf(W w10) {
        this.deliveryTimeBands = w10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PhotoMasterResponse(W w10, W w11, W w12, W w13, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? new W() : w10, (i10 & 2) != 0 ? new W() : w11, (i10 & 4) != 0 ? new W() : w12, (i10 & 8) != 0 ? new W() : w13);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoMasterResponse(W<PhotoProduct> products, W<PhotoDeliveryTimeBand> deliveryTimeBands, W<PhotoPaymentConvenienceStore> paymentConvenienceStores, W<PhotoCareerCharSet> photoCareerCharSets) {
        C4448t.f(products, "products");
        C4448t.f(deliveryTimeBands, "deliveryTimeBands");
        C4448t.f(paymentConvenienceStores, "paymentConvenienceStores");
        C4448t.f(photoCareerCharSets, "photoCareerCharSets");
        if (this instanceof o) {
            ((o) this).jj();
        }
        c6(products);
        zf(deliveryTimeBands);
        t7(paymentConvenienceStores);
        d8(photoCareerCharSets);
    }
}
