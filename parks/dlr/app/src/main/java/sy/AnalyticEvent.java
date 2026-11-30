package sy;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: sy.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\rR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001e\u0010\r¨\u0006\u001f"}, d2 = {"Lsy/a;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "eventId", "eventTime", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "batchId", "Lsy/c;", "uploadState", "payload", "<init>", "(JJLjava/lang/String;Lsy/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", "()I", "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "equals", "(Ljava/lang/Object;)Z", "J", "b", "()J", "c", "Ljava/lang/String;", "a", "Lsy/c;", "e", "()Lsy/c;", "d", "lambdareporting_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AnalyticEvent {

    @NotNull
    private final String batchId;
    private final long eventId;
    private final long eventTime;

    @NotNull
    private final String payload;

    @NotNull
    private final c uploadState;

    public AnalyticEvent(long j, long j2, @NotNull String str, @NotNull c cVar, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "batchId");
        Intrinsics.checkNotNullParameter(cVar, "uploadState");
        Intrinsics.checkNotNullParameter(str2, "payload");
        this.eventId = j;
        this.eventTime = j2;
        this.batchId = str;
        this.uploadState = cVar;
        this.payload = str2;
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

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getEventTime() {
        return this.eventTime;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getPayload() {
        return this.payload;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final c getUploadState() {
        return this.uploadState;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnalyticEvent)) {
            return false;
        }
        AnalyticEvent analyticEvent = (AnalyticEvent) other;
        return this.eventId == analyticEvent.eventId && this.eventTime == analyticEvent.eventTime && Intrinsics.areEqual(this.batchId, analyticEvent.batchId) && this.uploadState == analyticEvent.uploadState && Intrinsics.areEqual(this.payload, analyticEvent.payload);
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.eventId) * 31) + Long.hashCode(this.eventTime)) * 31) + this.batchId.hashCode()) * 31) + this.uploadState.hashCode()) * 31) + this.payload.hashCode();
    }

    @NotNull
    public String toString() {
        return "AnalyticEvent(eventId=" + this.eventId + ", eventTime=" + this.eventTime + ", batchId=" + this.batchId + ", uploadState=" + this.uploadState + ", payload=" + this.payload + ")";
    }

    public /* synthetic */ AnalyticEvent(long j, long j2, String str, c cVar, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, j2, str, cVar, str2);
    }
}
