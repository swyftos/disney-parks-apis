package ua;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.random.Random;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\fB\u001f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\f\b\u0002\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000e\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0010R\u0018\u0010\u0006\u001a\u00060\u0004j\u0002`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011¨\u0006\u0013"}, d2 = {"Lua/e;", "Lua/s;", "", "maxNumRetries", "", "Lapptentive/com/android/core/TimeInterval;", "retryDelay", "<init>", "(ID)V", "statusCode", "numRetries", "", "a", "(II)Z", "b", "(I)D", "I", "D", "c", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class e implements s {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int maxNumRetries;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final double retryDelay;

    public e(int i, double d) {
        this.maxNumRetries = i;
        this.retryDelay = d;
    }

    @Override // ua.s
    public boolean a(int statusCode, int numRetries) {
        if (400 <= statusCode && statusCode < 500 && statusCode != 429) {
            return false;
        }
        int i = this.maxNumRetries;
        return i == -1 || numRetries < i;
    }

    @Override // ua.s
    public double b(int numRetries) {
        return (Math.min(600.0d, this.retryDelay * Math.pow(2.0d, numRetries)) / ((double) 2)) * (Random.Default.nextDouble() + 1.0d);
    }

    public /* synthetic */ e(int i, double d, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 5 : i, (i2 & 2) != 0 ? 10.0d : d);
    }
}
