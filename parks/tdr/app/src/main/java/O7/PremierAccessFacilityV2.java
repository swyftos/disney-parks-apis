package O7;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: renamed from: O7.f0, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: PremierAccessFacilityV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u001aR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0016\u0010 \"\u0004\b!\u0010\"R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0017\u001a\u0004\b\u001b\u0010\u000f\"\u0004\b(\u0010\u001aR(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b\u001e\u0010+\"\u0004\b,\u0010-¨\u0006."}, d2 = {"LO7/f0;", "", "", "facilityCode", "originalFacilityCode", "", "available", "LO7/i0;", "product", "caution", "", "conflicts", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLO7/i0;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "d", "setFacilityCode", "(Ljava/lang/String;)V", "b", "getOriginalFacilityCode", "setOriginalFacilityCode", "c", "Z", "()Z", "setAvailable", "(Z)V", "LO7/i0;", "e", "()LO7/i0;", "setProduct", "(LO7/i0;)V", "setCaution", "f", "Ljava/util/List;", "()Ljava/util/List;", "setConflicts", "(Ljava/util/List;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PremierAccessFacilityV2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @p050r6.c("facilityCode")
    private String facilityCode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @p050r6.c("originalFacilityCode")
    private String originalFacilityCode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @p050r6.c("available")
    private boolean available;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @p050r6.c("product")
    private PremierAccessProduct product;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @p050r6.c("caution")
    private String caution;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @p050r6.c("conflicts")
    private List<String> conflicts;

    public PremierAccessFacilityV2() {
        this(null, null, false, null, null, null, 63, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCaution() {
        return this.caution;
    }

    public final List<String> c() {
        return this.conflicts;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getFacilityCode() {
        return this.facilityCode;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final PremierAccessProduct getProduct() {
        return this.product;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierAccessFacilityV2)) {
            return false;
        }
        PremierAccessFacilityV2 premierAccessFacilityV2 = (PremierAccessFacilityV2) other;
        return kotlin.jvm.internal.t.a(this.facilityCode, premierAccessFacilityV2.facilityCode) && kotlin.jvm.internal.t.a(this.originalFacilityCode, premierAccessFacilityV2.originalFacilityCode) && this.available == premierAccessFacilityV2.available && kotlin.jvm.internal.t.a(this.product, premierAccessFacilityV2.product) && kotlin.jvm.internal.t.a(this.caution, premierAccessFacilityV2.caution) && kotlin.jvm.internal.t.a(this.conflicts, premierAccessFacilityV2.conflicts);
    }

    public int hashCode() {
        int iHashCode = ((((this.facilityCode.hashCode() * 31) + this.originalFacilityCode.hashCode()) * 31) + Boolean.hashCode(this.available)) * 31;
        PremierAccessProduct premierAccessProduct = this.product;
        return ((((iHashCode + (premierAccessProduct == null ? 0 : premierAccessProduct.hashCode())) * 31) + this.caution.hashCode()) * 31) + this.conflicts.hashCode();
    }

    public String toString() {
        return "PremierAccessFacilityV2(facilityCode=" + this.facilityCode + ", originalFacilityCode=" + this.originalFacilityCode + ", available=" + this.available + ", product=" + this.product + ", caution=" + this.caution + ", conflicts=" + this.conflicts + ")";
    }

    public PremierAccessFacilityV2(String str, String str2, boolean z, PremierAccessProduct premierAccessProduct, String str3, List<String> list) {
        kotlin.jvm.internal.t.f(str, "facilityCode");
        kotlin.jvm.internal.t.f(str2, "originalFacilityCode");
        kotlin.jvm.internal.t.f(str3, "caution");
        kotlin.jvm.internal.t.f(list, "conflicts");
        this.facilityCode = str;
        this.originalFacilityCode = str2;
        this.available = z;
        this.product = premierAccessProduct;
        this.caution = str3;
        this.conflicts = list;
    }

    public /* synthetic */ PremierAccessFacilityV2(String str, String str2, boolean z, PremierAccessProduct premierAccessProduct, String str3, List list, int i, kotlin.jvm.internal.k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? null : premierAccessProduct, (i & 16) != 0 ? "" : str3, (i & 32) != 0 ? kotlin.collections.q.k() : list);
    }
}
