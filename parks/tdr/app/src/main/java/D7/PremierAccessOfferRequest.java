package D7;

import java.util.Date;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: renamed from: D7.L, reason: from toString */
/* JADX INFO: compiled from: PremierAccessOfferRequest.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u0018R(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0015\u001a\u0004\b&\u0010\f\"\u0004\b'\u0010\u0018¨\u0006("}, d2 = {"LD7/L;", "", "", "facilityCode", "", "encryptTicketNoList", "Ljava/util/Date;", "targetDateTime", "requestId", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Date;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getFacilityCode", "setFacilityCode", "(Ljava/lang/String;)V", "b", "Ljava/util/List;", "getEncryptTicketNoList", "()Ljava/util/List;", "setEncryptTicketNoList", "(Ljava/util/List;)V", "c", "Ljava/util/Date;", "getTargetDateTime", "()Ljava/util/Date;", "setTargetDateTime", "(Ljava/util/Date;)V", "d", "getRequestId", "setRequestId", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PremierAccessOfferRequest {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @p050r6.c("facilityCode")
    private String facilityCode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @p050r6.c("encryptTicketNoList")
    private List<String> encryptTicketNoList;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @p050r6.c("targetDateTime")
    private Date targetDateTime;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @p050r6.c("requestId")
    private String requestId;

    public PremierAccessOfferRequest() {
        this(null, null, null, null, 15, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierAccessOfferRequest)) {
            return false;
        }
        PremierAccessOfferRequest premierAccessOfferRequest = (PremierAccessOfferRequest) other;
        return kotlin.jvm.internal.t.a(this.facilityCode, premierAccessOfferRequest.facilityCode) && kotlin.jvm.internal.t.a(this.encryptTicketNoList, premierAccessOfferRequest.encryptTicketNoList) && kotlin.jvm.internal.t.a(this.targetDateTime, premierAccessOfferRequest.targetDateTime) && kotlin.jvm.internal.t.a(this.requestId, premierAccessOfferRequest.requestId);
    }

    public int hashCode() {
        int iHashCode = ((((this.facilityCode.hashCode() * 31) + this.encryptTicketNoList.hashCode()) * 31) + this.targetDateTime.hashCode()) * 31;
        String str = this.requestId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "PremierAccessOfferRequest(facilityCode=" + this.facilityCode + ", encryptTicketNoList=" + this.encryptTicketNoList + ", targetDateTime=" + this.targetDateTime + ", requestId=" + this.requestId + ")";
    }

    public PremierAccessOfferRequest(String str, List<String> list, Date date, String str2) {
        kotlin.jvm.internal.t.f(str, "facilityCode");
        kotlin.jvm.internal.t.f(list, "encryptTicketNoList");
        kotlin.jvm.internal.t.f(date, "targetDateTime");
        this.facilityCode = str;
        this.encryptTicketNoList = list;
        this.targetDateTime = date;
        this.requestId = str2;
    }

    public /* synthetic */ PremierAccessOfferRequest(String str, List list, Date date, String str2, int i, kotlin.jvm.internal.k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? kotlin.collections.q.k() : list, (i & 4) != 0 ? new Date() : date, (i & 8) != 0 ? null : str2);
    }
}
