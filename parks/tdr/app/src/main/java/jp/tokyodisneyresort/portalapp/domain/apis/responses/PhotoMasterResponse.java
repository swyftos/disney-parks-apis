package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC1490c0;
import io.realm.R0;
import io.realm.W;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoCareerCharSet;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoDeliveryTimeBand;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentConvenienceStore;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoProduct;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: PhotoMasterResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0096\b\u0018\u00002\u00020\u0001BG\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0019\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010\u001dR(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0019\u001a\u0004\b%\u0010\u001b\"\u0004\b&\u0010\u001d¨\u0006'"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoMasterResponse;", "Lio/realm/c0;", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoProduct;", "products", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoDeliveryTimeBand;", "deliveryTimeBands", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentConvenienceStore;", "paymentConvenienceStores", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoCareerCharSet;", "photoCareerCharSets", "<init>", "(Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/realm/W;", "cn", "()Lio/realm/W;", "setProducts", "(Lio/realm/W;)V", "b", "Zm", "setDeliveryTimeBands", "c", "an", "setPaymentConvenienceStores", "d", "bn", "setPhotoCareerCharSets", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PhotoMasterResponse extends AbstractC1490c0 implements R0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("products")
    private W<PhotoProduct> products;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("deliveryTimeBands")
    private W<PhotoDeliveryTimeBand> deliveryTimeBands;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("paymentConvenienceStores")
    private W<PhotoPaymentConvenienceStore> paymentConvenienceStores;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("photoCareerCharSets")
    private W<PhotoCareerCharSet> photoCareerCharSets;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoMasterResponse() {
        this(null, null, null, null, 15, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: L8, reason: from getter */
    public W getPaymentConvenienceStores() {
        return this.paymentConvenienceStores;
    }

    /* JADX INFO: renamed from: Wj, reason: from getter */
    public W getDeliveryTimeBands() {
        return this.deliveryTimeBands;
    }

    public void Z7(W w) {
        this.photoCareerCharSets = w;
    }

    /* JADX INFO: renamed from: Zd, reason: from getter */
    public W getPhotoCareerCharSets() {
        return this.photoCareerCharSets;
    }

    public W<PhotoDeliveryTimeBand> Zm() {
        return getDeliveryTimeBands();
    }

    public W<PhotoPaymentConvenienceStore> an() {
        return getPaymentConvenienceStores();
    }

    public W<PhotoCareerCharSet> bn() {
        return getPhotoCareerCharSets();
    }

    public void c6(W w) {
        this.products = w;
    }

    public W<PhotoProduct> cn() {
        return getProducts();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoMasterResponse)) {
            return false;
        }
        PhotoMasterResponse photoMasterResponse = (PhotoMasterResponse) other;
        return t.a(cn(), photoMasterResponse.cn()) && t.a(Zm(), photoMasterResponse.Zm()) && t.a(an(), photoMasterResponse.an()) && t.a(bn(), photoMasterResponse.bn());
    }

    public int hashCode() {
        return (((((cn().hashCode() * 31) + Zm().hashCode()) * 31) + an().hashCode()) * 31) + bn().hashCode();
    }

    public void jf(W w) {
        this.deliveryTimeBands = w;
    }

    public void s7(W w) {
        this.paymentConvenienceStores = w;
    }

    public String toString() {
        return "PhotoMasterResponse(products=" + cn() + ", deliveryTimeBands=" + Zm() + ", paymentConvenienceStores=" + an() + ", photoCareerCharSets=" + bn() + ")";
    }

    /* JADX INFO: renamed from: u6, reason: from getter */
    public W getProducts() {
        return this.products;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PhotoMasterResponse(W w, W w2, W w3, W w8, int i, k kVar) {
        this((i & 1) != 0 ? new W() : w, (i & 2) != 0 ? new W() : w2, (i & 4) != 0 ? new W() : w3, (i & 8) != 0 ? new W() : w8);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoMasterResponse(W<PhotoProduct> w, W<PhotoDeliveryTimeBand> w2, W<PhotoPaymentConvenienceStore> w3, W<PhotoCareerCharSet> w8) {
        t.f(w, "products");
        t.f(w2, "deliveryTimeBands");
        t.f(w3, "paymentConvenienceStores");
        t.f(w8, "photoCareerCharSets");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        c6(w);
        jf(w2);
        s7(w3);
        Z7(w8);
    }
}
