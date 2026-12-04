package D7;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: renamed from: D7.I, reason: from toString */
/* JADX INFO: compiled from: PremierAccessAvailablePerformanceRequest.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\u0016R(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\r\"\u0004\b \u0010!¨\u0006\""}, d2 = {"LD7/I;", "", "", "facilityCode", "", "encryptTicketNoList", "", "childNum", "<init>", "(Ljava/lang/String;Ljava/util/List;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getFacilityCode", "setFacilityCode", "(Ljava/lang/String;)V", "b", "Ljava/util/List;", "getEncryptTicketNoList", "()Ljava/util/List;", "setEncryptTicketNoList", "(Ljava/util/List;)V", "c", "I", "getChildNum", "setChildNum", "(I)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PremierAccessAvailablePerformanceRequest {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @p050r6.c("facilityCode")
    private String facilityCode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @p050r6.c("encryptTicketNoList")
    private List<String> encryptTicketNoList;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @p050r6.c("childNum")
    private int childNum;

    public PremierAccessAvailablePerformanceRequest() {
        this(null, null, 0, 7, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierAccessAvailablePerformanceRequest)) {
            return false;
        }
        PremierAccessAvailablePerformanceRequest premierAccessAvailablePerformanceRequest = (PremierAccessAvailablePerformanceRequest) other;
        return kotlin.jvm.internal.t.a(this.facilityCode, premierAccessAvailablePerformanceRequest.facilityCode) && kotlin.jvm.internal.t.a(this.encryptTicketNoList, premierAccessAvailablePerformanceRequest.encryptTicketNoList) && this.childNum == premierAccessAvailablePerformanceRequest.childNum;
    }

    public int hashCode() {
        return (((this.facilityCode.hashCode() * 31) + this.encryptTicketNoList.hashCode()) * 31) + Integer.hashCode(this.childNum);
    }

    public String toString() {
        return "PremierAccessAvailablePerformanceRequest(facilityCode=" + this.facilityCode + ", encryptTicketNoList=" + this.encryptTicketNoList + ", childNum=" + this.childNum + ")";
    }

    public PremierAccessAvailablePerformanceRequest(String str, List<String> list, int i) {
        kotlin.jvm.internal.t.f(str, "facilityCode");
        kotlin.jvm.internal.t.f(list, "encryptTicketNoList");
        this.facilityCode = str;
        this.encryptTicketNoList = list;
        this.childNum = i;
    }

    public /* synthetic */ PremierAccessAvailablePerformanceRequest(String str, List list, int i, int i2, kotlin.jvm.internal.k kVar) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? kotlin.collections.q.k() : list, (i2 & 4) != 0 ? 0 : i);
    }
}
