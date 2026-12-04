package G7;

import O7.SbpAttractionUnavailableFacilityV2;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionOffer;
import kotlin.Metadata;

/* JADX INFO: renamed from: G7.J, reason: from toString */
/* JADX INFO: compiled from: SbpAttractionFacilityResponseV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u0018R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u0014\u0010\u001a\"\u0004\b\u001b\u0010\u001cR(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001c¨\u0006\u001f"}, d2 = {"LG7/J;", "", "", "requestId", "", "Ljp/tokyodisneyresort/portalapp/domain/data/SbpAttractionOffer;", "offers", "LO7/t0;", "unavailableFacilities", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "setRequestId", "(Ljava/lang/String;)V", "Ljava/util/List;", "()Ljava/util/List;", "setOffers", "(Ljava/util/List;)V", "c", "setUnavailableFacilities", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SbpAttractionFacilityResponseV2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @p050r6.c("requestId")
    private String requestId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @p050r6.c("offers")
    private List<? extends SbpAttractionOffer> offers;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @p050r6.c("unavailableFacilities")
    private List<SbpAttractionUnavailableFacilityV2> unavailableFacilities;

    public SbpAttractionFacilityResponseV2() {
        this(null, null, null, 7, null);
    }

    public final List<SbpAttractionOffer> a() {
        return this.offers;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    public final List<SbpAttractionUnavailableFacilityV2> c() {
        return this.unavailableFacilities;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SbpAttractionFacilityResponseV2)) {
            return false;
        }
        SbpAttractionFacilityResponseV2 sbpAttractionFacilityResponseV2 = (SbpAttractionFacilityResponseV2) other;
        return kotlin.jvm.internal.t.a(this.requestId, sbpAttractionFacilityResponseV2.requestId) && kotlin.jvm.internal.t.a(this.offers, sbpAttractionFacilityResponseV2.offers) && kotlin.jvm.internal.t.a(this.unavailableFacilities, sbpAttractionFacilityResponseV2.unavailableFacilities);
    }

    public int hashCode() {
        String str = this.requestId;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.offers.hashCode()) * 31) + this.unavailableFacilities.hashCode();
    }

    public String toString() {
        return "SbpAttractionFacilityResponseV2(requestId=" + this.requestId + ", offers=" + this.offers + ", unavailableFacilities=" + this.unavailableFacilities + ")";
    }

    public SbpAttractionFacilityResponseV2(String str, List<? extends SbpAttractionOffer> list, List<SbpAttractionUnavailableFacilityV2> list2) {
        kotlin.jvm.internal.t.f(list, "offers");
        kotlin.jvm.internal.t.f(list2, "unavailableFacilities");
        this.requestId = str;
        this.offers = list;
        this.unavailableFacilities = list2;
    }

    public /* synthetic */ SbpAttractionFacilityResponseV2(String str, List list, List list2, int i, kotlin.jvm.internal.k kVar) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? kotlin.collections.q.k() : list, (i & 4) != 0 ? kotlin.collections.q.k() : list2);
    }
}
