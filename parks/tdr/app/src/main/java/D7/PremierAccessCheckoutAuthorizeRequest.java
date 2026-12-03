package D7;

import kotlin.Metadata;

/* JADX INFO: renamed from: D7.J, reason: from toString */
/* JADX INFO: compiled from: PremierAccessCheckoutAuthorizeRequest.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0016\u0010\b\"\u0004\b\u0017\u0010\u0014¨\u0006\u0018"}, d2 = {"LD7/J;", "", "", "offerId", "checkoutRequestId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getOfferId", "setOfferId", "(Ljava/lang/String;)V", "b", "getCheckoutRequestId", "setCheckoutRequestId", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PremierAccessCheckoutAuthorizeRequest {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @p050r6.c("offerId")
    private String offerId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @p050r6.c("checkoutRequestId")
    private String checkoutRequestId;

    /* JADX WARN: Illegal instructions before constructor call */
    public PremierAccessCheckoutAuthorizeRequest() {
        String str = null;
        this(str, str, 3, str);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierAccessCheckoutAuthorizeRequest)) {
            return false;
        }
        PremierAccessCheckoutAuthorizeRequest premierAccessCheckoutAuthorizeRequest = (PremierAccessCheckoutAuthorizeRequest) other;
        return kotlin.jvm.internal.t.a(this.offerId, premierAccessCheckoutAuthorizeRequest.offerId) && kotlin.jvm.internal.t.a(this.checkoutRequestId, premierAccessCheckoutAuthorizeRequest.checkoutRequestId);
    }

    public int hashCode() {
        return (this.offerId.hashCode() * 31) + this.checkoutRequestId.hashCode();
    }

    public String toString() {
        return "PremierAccessCheckoutAuthorizeRequest(offerId=" + this.offerId + ", checkoutRequestId=" + this.checkoutRequestId + ")";
    }

    public PremierAccessCheckoutAuthorizeRequest(String str, String str2) {
        kotlin.jvm.internal.t.f(str, "offerId");
        kotlin.jvm.internal.t.f(str2, "checkoutRequestId");
        this.offerId = str;
        this.checkoutRequestId = str2;
    }

    public /* synthetic */ PremierAccessCheckoutAuthorizeRequest(String str, String str2, int i, kotlin.jvm.internal.k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2);
    }
}
