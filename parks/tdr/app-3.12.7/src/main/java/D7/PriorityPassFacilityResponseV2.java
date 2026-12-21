package D7;

import L7.PriorityPassUnavailableFacilityV2;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassOffer;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: D7.G, reason: from toString */
/* JADX INFO: compiled from: PriorityPassFacilityResponseV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u0018R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u0014\u0010\u001a\"\u0004\b\u001b\u0010\u001cR(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001c¨\u0006\u001f"}, d2 = {"LD7/G;", "", "", "requestId", "", "Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassOffer;", "offers", "LL7/m0;", "unavailableFacilities", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "setRequestId", "(Ljava/lang/String;)V", "Ljava/util/List;", "()Ljava/util/List;", "setOffers", "(Ljava/util/List;)V", "c", "setUnavailableFacilities", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PriorityPassFacilityResponseV2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("requestId")
    private String requestId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("offers")
    private List<? extends PriorityPassOffer> offers;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("unavailableFacilities")
    private List<PriorityPassUnavailableFacilityV2> unavailableFacilities;

    public PriorityPassFacilityResponseV2() {
        this(null, null, null, 7, null);
    }

    public final List<PriorityPassOffer> a() {
        return this.offers;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    public final List<PriorityPassUnavailableFacilityV2> c() {
        return this.unavailableFacilities;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriorityPassFacilityResponseV2)) {
            return false;
        }
        PriorityPassFacilityResponseV2 priorityPassFacilityResponseV2 = (PriorityPassFacilityResponseV2) other;
        return C4448t.a(this.requestId, priorityPassFacilityResponseV2.requestId) && C4448t.a(this.offers, priorityPassFacilityResponseV2.offers) && C4448t.a(this.unavailableFacilities, priorityPassFacilityResponseV2.unavailableFacilities);
    }

    public int hashCode() {
        String str = this.requestId;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.offers.hashCode()) * 31) + this.unavailableFacilities.hashCode();
    }

    public String toString() {
        return "PriorityPassFacilityResponseV2(requestId=" + this.requestId + ", offers=" + this.offers + ", unavailableFacilities=" + this.unavailableFacilities + ")";
    }

    public PriorityPassFacilityResponseV2(String str, List<? extends PriorityPassOffer> offers, List<PriorityPassUnavailableFacilityV2> unavailableFacilities) {
        C4448t.f(offers, "offers");
        C4448t.f(unavailableFacilities, "unavailableFacilities");
        this.requestId = str;
        this.offers = offers;
        this.unavailableFacilities = unavailableFacilities;
    }

    public /* synthetic */ PriorityPassFacilityResponseV2(String str, List list, List list2, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? C4423q.k() : list, (i10 & 4) != 0 ? C4423q.k() : list2);
    }
}
