package p101h8;

import java.util.Date;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: h8.j, reason: from toString */
/* JADX INFO: compiled from: PriorityPassOffer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0019\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u001a\u0010\rR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u0014\u0010\u001d¨\u0006\u001f"}, d2 = {"Lh8/j;", "", "", "hasOfferChanged", "", "offerId", "facilityCode", "Ljava/util/Date;", "startAt", "endAt", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "b", "()Z", "Ljava/lang/String;", "c", "getFacilityCode", "d", "Ljava/util/Date;", "()Ljava/util/Date;", "e", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PriorityPassOffer {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean hasOfferChanged;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String offerId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String facilityCode;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final Date startAt;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final Date endAt;

    public PriorityPassOffer(boolean z10, String offerId, String facilityCode, Date startAt, Date endAt) {
        C4448t.f(offerId, "offerId");
        C4448t.f(facilityCode, "facilityCode");
        C4448t.f(startAt, "startAt");
        C4448t.f(endAt, "endAt");
        this.hasOfferChanged = z10;
        this.offerId = offerId;
        this.facilityCode = facilityCode;
        this.startAt = startAt;
        this.endAt = endAt;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Date getEndAt() {
        return this.endAt;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getHasOfferChanged() {
        return this.hasOfferChanged;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Date getStartAt() {
        return this.startAt;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriorityPassOffer)) {
            return false;
        }
        PriorityPassOffer priorityPassOffer = (PriorityPassOffer) other;
        return this.hasOfferChanged == priorityPassOffer.hasOfferChanged && C4448t.a(this.offerId, priorityPassOffer.offerId) && C4448t.a(this.facilityCode, priorityPassOffer.facilityCode) && C4448t.a(this.startAt, priorityPassOffer.startAt) && C4448t.a(this.endAt, priorityPassOffer.endAt);
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.hasOfferChanged) * 31) + this.offerId.hashCode()) * 31) + this.facilityCode.hashCode()) * 31) + this.startAt.hashCode()) * 31) + this.endAt.hashCode();
    }

    public String toString() {
        return "PriorityPassOffer(hasOfferChanged=" + this.hasOfferChanged + ", offerId=" + this.offerId + ", facilityCode=" + this.facilityCode + ", startAt=" + this.startAt + ", endAt=" + this.endAt + ")";
    }
}
