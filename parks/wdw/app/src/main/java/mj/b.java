package mj;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0080\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001d¨\u0006 "}, d2 = {"Lmj/b;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "duration", ResidentOffersDataFactory.EMPTY_STRING, "durationLevel", "requestSizeLevel", "responseSizeLevel", "<init>", "(JILjava/lang/Integer;Ljava/lang/Integer;)V", ResidentOffersDataFactory.EMPTY_STRING, "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", ResidentOffersDataFactory.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "a", "J", "getDuration", "()J", "b", "I", "getDurationLevel", "c", "Ljava/lang/Integer;", "getRequestSizeLevel", "()Ljava/lang/Integer;", "d", "getResponseSizeLevel", "error-analysis_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long duration;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int durationLevel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private final Integer requestSizeLevel;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private final Integer responseSizeLevel;

    public b(long j, int i, Integer num, Integer num2) {
        this.duration = j;
        this.durationLevel = i;
        this.requestSizeLevel = num;
        this.responseSizeLevel = num2;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof b)) {
            return false;
        }
        b bVar = (b) other;
        return this.duration == bVar.duration && this.durationLevel == bVar.durationLevel && Intrinsics.areEqual(this.requestSizeLevel, bVar.requestSizeLevel) && Intrinsics.areEqual(this.responseSizeLevel, bVar.responseSizeLevel);
    }

    public int hashCode() {
        int iHashCode = (Integer.hashCode(this.durationLevel) + (Long.hashCode(this.duration) * 31)) * 31;
        Integer num = this.requestSizeLevel;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.responseSizeLevel;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ApiErrorCollectionDuration(duration=" + this.duration + ", durationLevel=" + this.durationLevel + ", requestSizeLevel=" + this.requestSizeLevel + ", responseSizeLevel=" + this.responseSizeLevel + ')';
    }
}
