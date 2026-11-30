package sy;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: sy.b, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lsy/b;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "eventId", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "batchId", "Lsy/c;", "uploadState", "<init>", "(JLjava/lang/String;Lsy/c;)V", "toString", "()Ljava/lang/String;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", "()I", "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "equals", "(Ljava/lang/Object;)Z", "J", "b", "()J", "Ljava/lang/String;", "a", "Lsy/c;", "c", "()Lsy/c;", "lambdareporting_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AnalyticEventBatchUpdate {

    @NotNull
    private final String batchId;
    private final long eventId;

    @NotNull
    private final c uploadState;

    public AnalyticEventBatchUpdate(long j, @NotNull String str, @NotNull c cVar) {
        Intrinsics.checkNotNullParameter(str, "batchId");
        Intrinsics.checkNotNullParameter(cVar, "uploadState");
        this.eventId = j;
        this.batchId = str;
        this.uploadState = cVar;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBatchId() {
        return this.batchId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getEventId() {
        return this.eventId;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final c getUploadState() {
        return this.uploadState;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnalyticEventBatchUpdate)) {
            return false;
        }
        AnalyticEventBatchUpdate analyticEventBatchUpdate = (AnalyticEventBatchUpdate) other;
        return this.eventId == analyticEventBatchUpdate.eventId && Intrinsics.areEqual(this.batchId, analyticEventBatchUpdate.batchId) && this.uploadState == analyticEventBatchUpdate.uploadState;
    }

    public int hashCode() {
        return (((Long.hashCode(this.eventId) * 31) + this.batchId.hashCode()) * 31) + this.uploadState.hashCode();
    }

    @NotNull
    public String toString() {
        return "AnalyticEventBatchUpdate(eventId=" + this.eventId + ", batchId=" + this.batchId + ", uploadState=" + this.uploadState + ")";
    }
}
