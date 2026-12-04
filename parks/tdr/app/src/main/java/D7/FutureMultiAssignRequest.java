package D7;

import kotlin.Metadata;

/* JADX INFO: renamed from: D7.i, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: FutureMultiAssignRequest.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\u0005¨\u0006\u0013"}, d2 = {"LD7/i;", "", "", "assignMemberUuid", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getAssignMemberUuid", "setAssignMemberUuid", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FutureMultiAssignRequest {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @p050r6.c("assignMemberUuid")
    private String assignMemberUuid;

    /* JADX WARN: Illegal instructions before constructor call */
    public FutureMultiAssignRequest() {
        String str = null;
        this(str, 1, str);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FutureMultiAssignRequest) && kotlin.jvm.internal.t.a(this.assignMemberUuid, ((FutureMultiAssignRequest) other).assignMemberUuid);
    }

    public int hashCode() {
        String str = this.assignMemberUuid;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "FutureMultiAssignRequest(assignMemberUuid=" + this.assignMemberUuid + ")";
    }

    public FutureMultiAssignRequest(String str) {
        this.assignMemberUuid = str;
    }

    public /* synthetic */ FutureMultiAssignRequest(String str, int i, kotlin.jvm.internal.k kVar) {
        this((i & 1) != 0 ? null : str);
    }
}
