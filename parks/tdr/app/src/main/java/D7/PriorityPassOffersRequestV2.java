package D7;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: renamed from: D7.P, reason: from toString */
/* JADX INFO: compiled from: PriorityPassOffersRequestV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\f\"\u0004\b\u001b\u0010\u0018R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\f\"\u0004\b\u001e\u0010\u0018R(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0015\u001a\u0004\b&\u0010\f\"\u0004\b'\u0010\u0018¨\u0006("}, d2 = {"LD7/P;", "", "", "offerId", "requestId", "targetDateTime", "", "encryptTicketNoList", "facilityCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getOfferId", "setOfferId", "(Ljava/lang/String;)V", "b", "getRequestId", "setRequestId", "c", "getTargetDateTime", "setTargetDateTime", "d", "Ljava/util/List;", "getEncryptTicketNoList", "()Ljava/util/List;", "setEncryptTicketNoList", "(Ljava/util/List;)V", "e", "getFacilityCode", "setFacilityCode", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PriorityPassOffersRequestV2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @p050r6.c("offerId")
    private String offerId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @p050r6.c("requestId")
    private String requestId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @p050r6.c("targetDateTime")
    private String targetDateTime;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @p050r6.c("encryptTicketNoList")
    private List<String> encryptTicketNoList;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @p050r6.c("facilityCode")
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
        return kotlin.jvm.internal.t.a(this.offerId, priorityPassOffersRequestV2.offerId) && kotlin.jvm.internal.t.a(this.requestId, priorityPassOffersRequestV2.requestId) && kotlin.jvm.internal.t.a(this.targetDateTime, priorityPassOffersRequestV2.targetDateTime) && kotlin.jvm.internal.t.a(this.encryptTicketNoList, priorityPassOffersRequestV2.encryptTicketNoList) && kotlin.jvm.internal.t.a(this.facilityCode, priorityPassOffersRequestV2.facilityCode);
    }

    public int hashCode() {
        return (((((((this.offerId.hashCode() * 31) + this.requestId.hashCode()) * 31) + this.targetDateTime.hashCode()) * 31) + this.encryptTicketNoList.hashCode()) * 31) + this.facilityCode.hashCode();
    }

    public String toString() {
        return "PriorityPassOffersRequestV2(offerId=" + this.offerId + ", requestId=" + this.requestId + ", targetDateTime=" + this.targetDateTime + ", encryptTicketNoList=" + this.encryptTicketNoList + ", facilityCode=" + this.facilityCode + ")";
    }

    public PriorityPassOffersRequestV2(String str, String str2, String str3, List<String> list, String str4) {
        kotlin.jvm.internal.t.f(str, "offerId");
        kotlin.jvm.internal.t.f(str2, "requestId");
        kotlin.jvm.internal.t.f(str3, "targetDateTime");
        kotlin.jvm.internal.t.f(list, "encryptTicketNoList");
        kotlin.jvm.internal.t.f(str4, "facilityCode");
        this.offerId = str;
        this.requestId = str2;
        this.targetDateTime = str3;
        this.encryptTicketNoList = list;
        this.facilityCode = str4;
    }

    public /* synthetic */ PriorityPassOffersRequestV2(String str, String str2, String str3, List list, String str4, int i, kotlin.jvm.internal.k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? kotlin.collections.q.k() : list, (i & 16) != 0 ? "" : str4);
    }
}
