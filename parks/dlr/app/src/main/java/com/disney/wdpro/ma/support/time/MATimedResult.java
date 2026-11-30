package com.disney.wdpro.ma.support.time;

import java.time.Duration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0004HÆ\u0003J\u000e\u0010\u000e\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\u000bJ(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00028\u0000HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/support/time/MATimedResult;", "T", "", "duration", "Ljava/time/Duration;", "result", "<init>", "(Ljava/time/Duration;Ljava/lang/Object;)V", "getDuration", "()Ljava/time/Duration;", "getResult", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "copy", "(Ljava/time/Duration;Ljava/lang/Object;)Lcom/disney/wdpro/ma/support/time/MATimedResult;", "equals", "", "other", "hashCode", "", "toString", "", "ma-time_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MATimedResult<T> {

    @NotNull
    private final Duration duration;
    private final T result;

    public MATimedResult(@NotNull Duration duration, T t) {
        Intrinsics.checkNotNullParameter(duration, "duration");
        this.duration = duration;
        this.result = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MATimedResult copy$default(MATimedResult mATimedResult, Duration duration, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            duration = mATimedResult.duration;
        }
        if ((i & 2) != 0) {
            obj = mATimedResult.result;
        }
        return mATimedResult.copy(duration, obj);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Duration getDuration() {
        return this.duration;
    }

    public final T component2() {
        return this.result;
    }

    @NotNull
    public final MATimedResult<T> copy(@NotNull Duration duration, T result) {
        Intrinsics.checkNotNullParameter(duration, "duration");
        return new MATimedResult<>(duration, result);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MATimedResult)) {
            return false;
        }
        MATimedResult mATimedResult = (MATimedResult) other;
        return Intrinsics.areEqual(this.duration, mATimedResult.duration) && Intrinsics.areEqual(this.result, mATimedResult.result);
    }

    @NotNull
    public final Duration getDuration() {
        return this.duration;
    }

    public final T getResult() {
        return this.result;
    }

    public int hashCode() {
        int iHashCode = this.duration.hashCode() * 31;
        T t = this.result;
        return iHashCode + (t == null ? 0 : t.hashCode());
    }

    @NotNull
    public String toString() {
        return "MATimedResult(duration=" + this.duration + ", result=" + this.result + ")";
    }
}
