package A7;

import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: A7.P, reason: from toString */
/* JADX INFO: compiled from: PriorityPassOffersRequestV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\f\"\u0004\b\u001b\u0010\u0018R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\f\"\u0004\b\u001e\u0010\u0018R(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0015\u001a\u0004\b&\u0010\f\"\u0004\b'\u0010\u0018¨\u0006("}, d2 = {"LA7/P;", "", "", "offerId", "requestId", "targetDateTime", "", "encryptTicketNoList", "facilityCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getOfferId", "setOfferId", "(Ljava/lang/String;)V", "b", "getRequestId", "setRequestId", "c", "getTargetDateTime", "setTargetDateTime", "d", "Ljava/util/List;", "getEncryptTicketNoList", "()Ljava/util/List;", "setEncryptTicketNoList", "(Ljava/util/List;)V", "e", "getFacilityCode", "setFacilityCode", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PriorityPassOffersRequestV2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("offerId")
    private String offerId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("requestId")
    private String requestId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("targetDateTime")
    private String targetDateTime;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("encryptTicketNoList")
    private List<String> encryptTicketNoList;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("facilityCode")
    private String facilityCode;

    public PriorityPassOffersRequestV2() {
        this(null, null, null, null, null, 31, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriorityPassOffersRequestV2)) {
            return false;
        }
        PriorityPassOffersRequestV2 priorityPassOffersRequestV2 = (PriorityPassOffersRequestV2) other;
        return C4448t.a(this.offerId, priorityPassOffersRequestV2.offerId) && C4448t.a(this.requestId, priorityPassOffersRequestV2.requestId) && C4448t.a(this.targetDateTime, priorityPassOffersRequestV2.targetDateTime) && C4448t.a(this.encryptTicketNoList, priorityPassOffersRequestV2.encryptTicketNoList) && C4448t.a(this.facilityCode, priorityPassOffersRequestV2.facilityCode);
    }

    public int hashCode() {
        return (((((((this.offerId.hashCode() * 31) + this.requestId.hashCode()) * 31) + this.targetDateTime.hashCode()) * 31) + this.encryptTicketNoList.hashCode()) * 31) + this.facilityCode.hashCode();
    }

    public String toString() {
        return "PriorityPassOffersRequestV2(offerId=" + this.offerId + ", requestId=" + this.requestId + ", targetDateTime=" + this.targetDateTime + ", encryptTicketNoList=" + this.encryptTicketNoList + ", facilityCode=" + this.facilityCode + ")";
    }

    public PriorityPassOffersRequestV2(String offerId, String requestId, String targetDateTime, List<String> encryptTicketNoList, String facilityCode) {
        C4448t.f(offerId, "offerId");
        C4448t.f(requestId, "requestId");
        C4448t.f(targetDateTime, "targetDateTime");
        C4448t.f(encryptTicketNoList, "encryptTicketNoList");
        C4448t.f(facilityCode, "facilityCode");
        this.offerId = offerId;
        this.requestId = requestId;
        this.targetDateTime = targetDateTime;
        this.encryptTicketNoList = encryptTicketNoList;
        this.facilityCode = facilityCode;
    }

    public /* synthetic */ PriorityPassOffersRequestV2(String str, String str2, String str3, List list, String str4, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? C4423q.k() : list, (i10 & 16) != 0 ? "" : str4);
    }
}
