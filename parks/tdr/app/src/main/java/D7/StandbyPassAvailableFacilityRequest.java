package D7;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: renamed from: D7.b0, reason: from toString */
/* JADX INFO: compiled from: StandbyPassAvailableFacilityRequest.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0006¨\u0006\u0015"}, d2 = {"LD7/b0;", "", "", "", "encryptTicketNoList", "<init>", "(Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getEncryptTicketNoList", "()Ljava/util/List;", "setEncryptTicketNoList", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StandbyPassAvailableFacilityRequest {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @p050r6.c("encryptTicketNoList")
    private List<String> encryptTicketNoList;

    /* JADX WARN: Illegal instructions before constructor call */
    public StandbyPassAvailableFacilityRequest() {
        List list = null;
        this(list, 1, list);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof StandbyPassAvailableFacilityRequest) && kotlin.jvm.internal.t.a(this.encryptTicketNoList, ((StandbyPassAvailableFacilityRequest) other).encryptTicketNoList);
    }

    public int hashCode() {
        return this.encryptTicketNoList.hashCode();
    }

    public String toString() {
        return "StandbyPassAvailableFacilityRequest(encryptTicketNoList=" + this.encryptTicketNoList + ")";
    }

    public StandbyPassAvailableFacilityRequest(List<String> list) {
        kotlin.jvm.internal.t.f(list, "encryptTicketNoList");
        this.encryptTicketNoList = list;
    }

    public /* synthetic */ StandbyPassAvailableFacilityRequest(List list, int i, kotlin.jvm.internal.k kVar) {
        this((i & 1) != 0 ? kotlin.collections.q.k() : list);
    }
}
