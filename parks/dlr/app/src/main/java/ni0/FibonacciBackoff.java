package ni0;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: ni0.c, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\b\u0018\u0000 \u00072\u00020\u0001:\u0001\nB\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\bJ\r\u0010\r\u001a\u00020\u0000¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\bJ\u001a\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001a\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0019\u001a\u0004\b\u001b\u0010\bR$\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\r\u0010\u0019\u001a\u0004\b\u001d\u0010\b¨\u0006\u001f"}, d2 = {"Lni0/c;", "", "", "maxRetry", "ceiling", "<init>", "(II)V", "d", "()I", "", "a", "()J", "b", "c", "()Lni0/c;", "", "e", "()Z", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getMaxRetry", "getCeiling", "value", "getRetryCount", "retryCount", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFibonacciBackoff.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FibonacciBackoff.kt\ncom/salesforce/android/smi/remote/internal/api/FibonacciBackoff\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,27:1\n1#2:28\n*E\n"})
public final /* data */ class FibonacciBackoff {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final int maxRetry;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final int ceiling;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int retryCount;

    public FibonacciBackoff(int i, int i2) {
        this.maxRetry = i;
        this.ceiling = i2;
    }

    private final int d() {
        int i = this.retryCount;
        int i2 = this.ceiling;
        return i < i2 ? i : i2;
    }

    public final long a() {
        return RangesKt.coerceAtLeast(((long) ti0.a.b(d(), 0, 0, 6, null)) * 1000, 1000L);
    }

    public final int b() {
        int i = this.retryCount;
        this.retryCount = i + 1;
        return i;
    }

    @NotNull
    public final FibonacciBackoff c() {
        this.retryCount = 0;
        return this;
    }

    public final boolean e() {
        int i = this.maxRetry;
        return i == -1 || this.retryCount < i;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FibonacciBackoff)) {
            return false;
        }
        FibonacciBackoff fibonacciBackoff = (FibonacciBackoff) other;
        return this.maxRetry == fibonacciBackoff.maxRetry && this.ceiling == fibonacciBackoff.ceiling;
    }

    public int hashCode() {
        return (Integer.hashCode(this.maxRetry) * 31) + Integer.hashCode(this.ceiling);
    }

    @NotNull
    public String toString() {
        return "FibonacciBackoff(maxRetry=" + this.maxRetry + ", ceiling=" + this.ceiling + ")";
    }
}
