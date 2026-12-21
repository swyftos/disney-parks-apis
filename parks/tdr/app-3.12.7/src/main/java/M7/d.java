package M7;

import L7.PremierAccessOfferV2;
import L7.PremierAccessProduct;
import io.realm.W;
import p144kotlin.Metadata;

/* JADX INFO: compiled from: PremierAccessOfferResultV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\u0004\"\u0004\b\t\u0010\u0006R\"\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u001a\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0004\"\u0004\b\u0019\u0010\u0006¨\u0006\u001b"}, d2 = {"LM7/d;", "", "", "d", "()Ljava/lang/String;", "setRequestId", "(Ljava/lang/String;)V", "requestId", "a4", "setFacilityCode", "facilityCode", "Lio/realm/W;", "LL7/h0;", "d4", "()Lio/realm/W;", "setOffers", "(Lio/realm/W;)V", "offers", "LL7/i0;", "e4", "()LL7/i0;", "setProduct", "(LL7/i0;)V", "product", "c4", "setCaution", "caution", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface d {
    /* JADX INFO: renamed from: a4 */
    String getFacilityCode();

    /* JADX INFO: renamed from: c4 */
    String getCaution();

    /* JADX INFO: renamed from: d */
    String getRequestId();

    W<PremierAccessOfferV2> d4();

    /* JADX INFO: renamed from: e4 */
    PremierAccessProduct getProduct();
}
