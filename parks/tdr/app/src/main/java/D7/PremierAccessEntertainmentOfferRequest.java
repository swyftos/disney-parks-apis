package D7;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: renamed from: D7.K, reason: from toString */
/* JADX INFO: compiled from: PremierAccessEntertainmentOfferRequest.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0019R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001e\u0010\u000e\"\u0004\b\u001f\u0010\u0019R(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u0010\"\u0004\b)\u0010*R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0016\u001a\u0004\b,\u0010\u000e\"\u0004\b-\u0010\u0019¨\u0006."}, d2 = {"LD7/K;", "", "", "facilityCode", "showNumber", "locationId", "", "encryptTicketNoList", "", "childNum", "requestId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getFacilityCode", "setFacilityCode", "(Ljava/lang/String;)V", "b", "getShowNumber", "setShowNumber", "c", "getLocationId", "setLocationId", "d", "Ljava/util/List;", "getEncryptTicketNoList", "()Ljava/util/List;", "setEncryptTicketNoList", "(Ljava/util/List;)V", "e", "I", "getChildNum", "setChildNum", "(I)V", "f", "getRequestId", "setRequestId", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PremierAccessEntertainmentOfferRequest {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @p050r6.c("facilityCode")
    private String facilityCode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @p050r6.c("showNumber")
    private String showNumber;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @p050r6.c("locationId")
    private String locationId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @p050r6.c("encryptTicketNoList")
    private List<String> encryptTicketNoList;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @p050r6.c("childNum")
    private int childNum;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @p050r6.c("requestId")
    private String requestId;

    public PremierAccessEntertainmentOfferRequest() {
        this(null, null, null, null, 0, null, 63, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierAccessEntertainmentOfferRequest)) {
            return false;
        }
        PremierAccessEntertainmentOfferRequest premierAccessEntertainmentOfferRequest = (PremierAccessEntertainmentOfferRequest) other;
        return kotlin.jvm.internal.t.a(this.facilityCode, premierAccessEntertainmentOfferRequest.facilityCode) && kotlin.jvm.internal.t.a(this.showNumber, premierAccessEntertainmentOfferRequest.showNumber) && kotlin.jvm.internal.t.a(this.locationId, premierAccessEntertainmentOfferRequest.locationId) && kotlin.jvm.internal.t.a(this.encryptTicketNoList, premierAccessEntertainmentOfferRequest.encryptTicketNoList) && this.childNum == premierAccessEntertainmentOfferRequest.childNum && kotlin.jvm.internal.t.a(this.requestId, premierAccessEntertainmentOfferRequest.requestId);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.facilityCode.hashCode() * 31) + this.showNumber.hashCode()) * 31) + this.locationId.hashCode()) * 31) + this.encryptTicketNoList.hashCode()) * 31) + Integer.hashCode(this.childNum)) * 31;
        String str = this.requestId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "PremierAccessEntertainmentOfferRequest(facilityCode=" + this.facilityCode + ", showNumber=" + this.showNumber + ", locationId=" + this.locationId + ", encryptTicketNoList=" + this.encryptTicketNoList + ", childNum=" + this.childNum + ", requestId=" + this.requestId + ")";
    }

    public PremierAccessEntertainmentOfferRequest(String str, String str2, String str3, List<String> list, int i, String str4) {
        kotlin.jvm.internal.t.f(str, "facilityCode");
        kotlin.jvm.internal.t.f(str2, "showNumber");
        kotlin.jvm.internal.t.f(str3, "locationId");
        kotlin.jvm.internal.t.f(list, "encryptTicketNoList");
        this.facilityCode = str;
        this.showNumber = str2;
        this.locationId = str3;
        this.encryptTicketNoList = list;
        this.childNum = i;
        this.requestId = str4;
    }

    public /* synthetic */ PremierAccessEntertainmentOfferRequest(String str, String str2, String str3, List list, int i, String str4, int i2, kotlin.jvm.internal.k kVar) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? kotlin.collections.q.k() : list, (i2 & 16) != 0 ? 0 : i, (i2 & 32) != 0 ? null : str4);
    }
}
