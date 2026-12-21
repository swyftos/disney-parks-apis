package L7;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: L7.X, reason: from toString */
/* JADX INFO: compiled from: PhotoGoogleBillingParam.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0016\u0010\b\"\u0004\b\u0017\u0010\u0014¨\u0006\u0018"}, d2 = {"LL7/X;", "", "", "purchaseToken", "productId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getPurchaseToken", "setPurchaseToken", "(Ljava/lang/String;)V", "b", "getProductId", "setProductId", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PhotoGoogleBillingParam {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("purchaseToken")
    private String purchaseToken;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("productId")
    private String productId;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoGoogleBillingParam() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoGoogleBillingParam)) {
            return false;
        }
        PhotoGoogleBillingParam photoGoogleBillingParam = (PhotoGoogleBillingParam) other;
        return C4448t.a(this.purchaseToken, photoGoogleBillingParam.purchaseToken) && C4448t.a(this.productId, photoGoogleBillingParam.productId);
    }

    public int hashCode() {
        return (this.purchaseToken.hashCode() * 31) + this.productId.hashCode();
    }

    public String toString() {
        return "PhotoGoogleBillingParam(purchaseToken=" + this.purchaseToken + ", productId=" + this.productId + ")";
    }

    public PhotoGoogleBillingParam(String purchaseToken, String productId) {
        C4448t.f(purchaseToken, "purchaseToken");
        C4448t.f(productId, "productId");
        this.purchaseToken = purchaseToken;
        this.productId = productId;
    }

    public /* synthetic */ PhotoGoogleBillingParam(String str, String str2, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2);
    }
}
