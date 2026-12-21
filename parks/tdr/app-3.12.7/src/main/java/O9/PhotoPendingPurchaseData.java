package O9;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: O9.i, reason: from toString */
/* JADX INFO: compiled from: PhotoPendingPurchaseData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0013\u0010\t¨\u0006\u0015"}, d2 = {"LO9/i;", "", "", "orderUniqueId", "purchaseToken", "productId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "c", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PhotoPendingPurchaseData {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String orderUniqueId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String purchaseToken;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String productId;

    public PhotoPendingPurchaseData(String orderUniqueId, String purchaseToken, String productId) {
        C4448t.f(orderUniqueId, "orderUniqueId");
        C4448t.f(purchaseToken, "purchaseToken");
        C4448t.f(productId, "productId");
        this.orderUniqueId = orderUniqueId;
        this.purchaseToken = purchaseToken;
        this.productId = productId;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getOrderUniqueId() {
        return this.orderUniqueId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getPurchaseToken() {
        return this.purchaseToken;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoPendingPurchaseData)) {
            return false;
        }
        PhotoPendingPurchaseData photoPendingPurchaseData = (PhotoPendingPurchaseData) other;
        return C4448t.a(this.orderUniqueId, photoPendingPurchaseData.orderUniqueId) && C4448t.a(this.purchaseToken, photoPendingPurchaseData.purchaseToken) && C4448t.a(this.productId, photoPendingPurchaseData.productId);
    }

    public int hashCode() {
        return (((this.orderUniqueId.hashCode() * 31) + this.purchaseToken.hashCode()) * 31) + this.productId.hashCode();
    }

    public String toString() {
        return "PhotoPendingPurchaseData(orderUniqueId=" + this.orderUniqueId + ", purchaseToken=" + this.purchaseToken + ", productId=" + this.productId + ")";
    }
}
