package G7;

import O7.PremierAccessOfferV2;
import O7.PremierAccessProduct;
import io.realm.W;
import kotlin.Metadata;

/* JADX INFO: renamed from: G7.E, reason: from toString */
/* JADX INFO: compiled from: PremierAccessOfferResponseV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u0010\"\u0004\b\u001f\u0010\u001cR\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0012\"\u0004\b#\u0010$R(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u0010\f\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0019\u001a\u0004\b/\u0010\u0010\"\u0004\b0\u0010\u001c¨\u00061"}, d2 = {"LG7/E;", "LP7/d;", "", "requestId", "facilityCode", "", "amount", "Lio/realm/W;", "LO7/h0;", "offers", "LO7/i0;", "product", "caution", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILio/realm/W;LO7/i0;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "d", "setRequestId", "(Ljava/lang/String;)V", "b", "a4", "setFacilityCode", "c", "I", "getAmount", "setAmount", "(I)V", "Lio/realm/W;", "e", "()Lio/realm/W;", "setOffers", "(Lio/realm/W;)V", "LO7/i0;", "f", "()LO7/i0;", "setProduct", "(LO7/i0;)V", "c4", "setCaution", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PremierAccessOfferResponseV2 implements P7.d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @p050r6.c("requestId")
    private String requestId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @p050r6.c("facilityCode")
    private String facilityCode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @p050r6.c("amount")
    private int amount;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @p050r6.c("offers")
    private W<PremierAccessOfferV2> offers;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @p050r6.c("product")
    private PremierAccessProduct product;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @p050r6.c("caution")
    private String caution;

    public PremierAccessOfferResponseV2() {
        this(null, null, 0, null, null, null, 63, null);
    }

    @Override // P7.d
    /* JADX INFO: renamed from: a4, reason: from getter */
    public String getFacilityCode() {
        return this.facilityCode;
    }

    @Override // P7.d
    /* JADX INFO: renamed from: c4, reason: from getter */
    public String getCaution() {
        return this.caution;
    }

    @Override // P7.d
    /* JADX INFO: renamed from: d, reason: from getter */
    public String getRequestId() {
        return this.requestId;
    }

    @Override // P7.d
    public W<PremierAccessOfferV2> e() {
        return this.offers;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierAccessOfferResponseV2)) {
            return false;
        }
        PremierAccessOfferResponseV2 premierAccessOfferResponseV2 = (PremierAccessOfferResponseV2) other;
        return kotlin.jvm.internal.t.a(this.requestId, premierAccessOfferResponseV2.requestId) && kotlin.jvm.internal.t.a(this.facilityCode, premierAccessOfferResponseV2.facilityCode) && this.amount == premierAccessOfferResponseV2.amount && kotlin.jvm.internal.t.a(this.offers, premierAccessOfferResponseV2.offers) && kotlin.jvm.internal.t.a(this.product, premierAccessOfferResponseV2.product) && kotlin.jvm.internal.t.a(this.caution, premierAccessOfferResponseV2.caution);
    }

    @Override // P7.d
    /* JADX INFO: renamed from: f, reason: from getter */
    public PremierAccessProduct getProduct() {
        return this.product;
    }

    public int hashCode() {
        int iHashCode = ((((((this.requestId.hashCode() * 31) + this.facilityCode.hashCode()) * 31) + Integer.hashCode(this.amount)) * 31) + this.offers.hashCode()) * 31;
        PremierAccessProduct premierAccessProduct = this.product;
        return ((iHashCode + (premierAccessProduct == null ? 0 : premierAccessProduct.hashCode())) * 31) + this.caution.hashCode();
    }

    public String toString() {
        return "PremierAccessOfferResponseV2(requestId=" + this.requestId + ", facilityCode=" + this.facilityCode + ", amount=" + this.amount + ", offers=" + this.offers + ", product=" + this.product + ", caution=" + this.caution + ")";
    }

    public PremierAccessOfferResponseV2(String str, String str2, int i, W<PremierAccessOfferV2> w, PremierAccessProduct premierAccessProduct, String str3) {
        kotlin.jvm.internal.t.f(str, "requestId");
        kotlin.jvm.internal.t.f(str2, "facilityCode");
        kotlin.jvm.internal.t.f(w, "offers");
        kotlin.jvm.internal.t.f(str3, "caution");
        this.requestId = str;
        this.facilityCode = str2;
        this.amount = i;
        this.offers = w;
        this.product = premierAccessProduct;
        this.caution = str3;
    }

    public /* synthetic */ PremierAccessOfferResponseV2(String str, String str2, int i, W w, PremierAccessProduct premierAccessProduct, String str3, int i2, kotlin.jvm.internal.k kVar) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? new W() : w, (i2 & 16) != 0 ? null : premierAccessProduct, (i2 & 32) != 0 ? "" : str3);
    }
}
