package com.disney.wdpro.park.monitor;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.park.monitor.p, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/park/monitor/p;", "", "", "totalTimeInMs", "totalBytes", "", "average", "<init>", "(JJD)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "c", "()J", "b", "D", "a", "()D", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SpeedInfo {
    public static final int $stable = 0;
    private final double average;
    private final long totalBytes;
    private final long totalTimeInMs;

    public SpeedInfo(long j, long j2, double d) {
        this.totalTimeInMs = j;
        this.totalBytes = j2;
        this.average = d;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final double getAverage() {
        return this.average;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getTotalBytes() {
        return this.totalBytes;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getTotalTimeInMs() {
        return this.totalTimeInMs;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpeedInfo)) {
            return false;
        }
        SpeedInfo speedInfo = (SpeedInfo) other;
        return this.totalTimeInMs == speedInfo.totalTimeInMs && this.totalBytes == speedInfo.totalBytes && Double.compare(this.average, speedInfo.average) == 0;
    }

    public int hashCode() {
        return (((Long.hashCode(this.totalTimeInMs) * 31) + Long.hashCode(this.totalBytes)) * 31) + Double.hashCode(this.average);
    }

    @NotNull
    public String toString() {
        return "SpeedInfo(totalTimeInMs=" + this.totalTimeInMs + ", totalBytes=" + this.totalBytes + ", average=" + this.average + ")";
    }
}
