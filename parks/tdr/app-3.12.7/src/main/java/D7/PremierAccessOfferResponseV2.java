package D7;

import L7.PremierAccessOfferV2;
import L7.PremierAccessProduct;
import io.realm.W;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: D7.E, reason: from toString */
/* JADX INFO: compiled from: PremierAccessOfferResponseV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u0010\"\u0004\b\u001f\u0010\u001cR\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0012\"\u0004\b#\u0010$R(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u0010\f\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b0\u0010\u0019\u001a\u0004\b1\u0010\u0010\"\u0004\b2\u0010\u001c¨\u00063"}, d2 = {"LD7/E;", "LM7/d;", "", "requestId", "facilityCode", "", "amount", "Lio/realm/W;", "LL7/h0;", "offers", "LL7/i0;", "product", "caution", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILio/realm/W;LL7/i0;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "d", "setRequestId", "(Ljava/lang/String;)V", "b", "a4", "setFacilityCode", "c", "I", "getAmount", "setAmount", "(I)V", "Lio/realm/W;", "d4", "()Lio/realm/W;", "setOffers", "(Lio/realm/W;)V", "e", "LL7/i0;", "e4", "()LL7/i0;", "setProduct", "(LL7/i0;)V", "f", "c4", "setCaution", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PremierAccessOfferResponseV2 implements M7.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("requestId")
    private String requestId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("facilityCode")
    private String facilityCode;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("amount")
    private int amount;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("offers")
    private W<PremierAccessOfferV2> offers;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("product")
    private PremierAccessProduct product;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("caution")
    private String caution;

    public PremierAccessOfferResponseV2() {
        this(null, null, 0, null, null, null, 63, null);
    }

    @Override // M7.d
    /* JADX INFO: renamed from: a4, reason: from getter */
    public String getFacilityCode() {
        return this.facilityCode;
    }

    @Override // M7.d
    /* JADX INFO: renamed from: c4, reason: from getter */
    public String getCaution() {
        return this.caution;
    }

    @Override // M7.d
    /* JADX INFO: renamed from: d, reason: from getter */
    public String getRequestId() {
        return this.requestId;
    }

    @Override // M7.d
    public W<PremierAccessOfferV2> d4() {
        return this.offers;
    }

    @Override // M7.d
    /* JADX INFO: renamed from: e4, reason: from getter */
    public PremierAccessProduct getProduct() {
        return this.product;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierAccessOfferResponseV2)) {
            return false;
        }
        PremierAccessOfferResponseV2 premierAccessOfferResponseV2 = (PremierAccessOfferResponseV2) other;
        return C4448t.a(this.requestId, premierAccessOfferResponseV2.requestId) && C4448t.a(this.facilityCode, premierAccessOfferResponseV2.facilityCode) && this.amount == premierAccessOfferResponseV2.amount && C4448t.a(this.offers, premierAccessOfferResponseV2.offers) && C4448t.a(this.product, premierAccessOfferResponseV2.product) && C4448t.a(this.caution, premierAccessOfferResponseV2.caution);
    }

    public int hashCode() {
        int iHashCode = ((((((this.requestId.hashCode() * 31) + this.facilityCode.hashCode()) * 31) + Integer.hashCode(this.amount)) * 31) + this.offers.hashCode()) * 31;
        PremierAccessProduct premierAccessProduct = this.product;
        return ((iHashCode + (premierAccessProduct == null ? 0 : premierAccessProduct.hashCode())) * 31) + this.caution.hashCode();
    }

    public String toString() {
        return "PremierAccessOfferResponseV2(requestId=" + this.requestId + ", facilityCode=" + this.facilityCode + ", amount=" + this.amount + ", offers=" + this.offers + ", product=" + this.product + ", caution=" + this.caution + ")";
    }

    public PremierAccessOfferResponseV2(String requestId, String facilityCode, int i10, W<PremierAccessOfferV2> offers, PremierAccessProduct premierAccessProduct, String caution) {
        C4448t.f(requestId, "requestId");
        C4448t.f(facilityCode, "facilityCode");
        C4448t.f(offers, "offers");
        C4448t.f(caution, "caution");
        this.requestId = requestId;
        this.facilityCode = facilityCode;
        this.amount = i10;
        this.offers = offers;
        this.product = premierAccessProduct;
        this.caution = caution;
    }

    public /* synthetic */ PremierAccessOfferResponseV2(String str, String str2, int i10, W w10, PremierAccessProduct premierAccessProduct, String str3, int i11, C4440k c4440k) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? "" : str2, (i11 & 4) != 0 ? 0 : i10, (i11 & 8) != 0 ? new W() : w10, (i11 & 16) != 0 ? null : premierAccessProduct, (i11 & 32) != 0 ? "" : str3);
    }
}
