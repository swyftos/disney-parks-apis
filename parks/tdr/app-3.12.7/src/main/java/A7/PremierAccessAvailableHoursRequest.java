package A7;

import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: A7.H, reason: from toString */
/* JADX INFO: compiled from: PremierAccessAvailableHoursRequest.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u0015R(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"LA7/H;", "", "", "facilityCode", "", "encryptTicketNoList", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getFacilityCode", "setFacilityCode", "(Ljava/lang/String;)V", "b", "Ljava/util/List;", "getEncryptTicketNoList", "()Ljava/util/List;", "setEncryptTicketNoList", "(Ljava/util/List;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PremierAccessAvailableHoursRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("facilityCode")
    private String facilityCode;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("encryptTicketNoList")
    private List<String> encryptTicketNoList;

    /* JADX WARN: Multi-variable type inference failed */
    public PremierAccessAvailableHoursRequest() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierAccessAvailableHoursRequest)) {
            return false;
        }
        PremierAccessAvailableHoursRequest premierAccessAvailableHoursRequest = (PremierAccessAvailableHoursRequest) other;
        return C4448t.a(this.facilityCode, premierAccessAvailableHoursRequest.facilityCode) && C4448t.a(this.encryptTicketNoList, premierAccessAvailableHoursRequest.encryptTicketNoList);
    }

    public int hashCode() {
        return (this.facilityCode.hashCode() * 31) + this.encryptTicketNoList.hashCode();
    }

    public String toString() {
        return "PremierAccessAvailableHoursRequest(facilityCode=" + this.facilityCode + ", encryptTicketNoList=" + this.encryptTicketNoList + ")";
    }

    public PremierAccessAvailableHoursRequest(String facilityCode, List<String> encryptTicketNoList) {
        C4448t.f(facilityCode, "facilityCode");
        C4448t.f(encryptTicketNoList, "encryptTicketNoList");
        this.facilityCode = facilityCode;
        this.encryptTicketNoList = encryptTicketNoList;
    }

    public /* synthetic */ PremierAccessAvailableHoursRequest(String str, List list, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? C4423q.k() : list);
    }
}
