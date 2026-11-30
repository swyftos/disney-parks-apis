package a50;

import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a50.i, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"La50/i;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", VirtualQueueConstants.QUEUE_ID_PARAM, "Ljava/lang/String;", "getQueueId", "Lj50/a;", "virtualQueuePositionsResponse", "Lj50/a;", "b", "()Lj50/a;", "Lj50/b;", "error", "Lj50/b;", "a", "()Lj50/b;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class JoinVirtualQueueAttempt {
    private final String queueId;
    private final j50.a virtualQueuePositionsResponse;

    public final j50.b a() {
        return null;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final j50.a getVirtualQueuePositionsResponse() {
        return this.virtualQueuePositionsResponse;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JoinVirtualQueueAttempt)) {
            return false;
        }
        JoinVirtualQueueAttempt joinVirtualQueueAttempt = (JoinVirtualQueueAttempt) other;
        return Intrinsics.areEqual(this.queueId, joinVirtualQueueAttempt.queueId) && Intrinsics.areEqual(this.virtualQueuePositionsResponse, joinVirtualQueueAttempt.virtualQueuePositionsResponse) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public int hashCode() {
        String str = this.queueId;
        return (((str == null ? 0 : str.hashCode()) * 31) + 0) * 31;
    }

    public String toString() {
        return "JoinVirtualQueueAttempt(queueId=" + this.queueId + ", virtualQueuePositionsResponse=" + this.virtualQueuePositionsResponse + ", error=" + ((Object) null) + ")";
    }
}
