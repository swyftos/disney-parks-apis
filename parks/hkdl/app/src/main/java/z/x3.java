package z;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import z.s;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B)\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0013\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0018\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0018\u0010\u0014J/\u0010\u0019\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0019\u0010\u0014J'\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001eR\u001a\u0010#\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010 R\u0014\u0010(\u001a\u00020&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010'¨\u0006)"}, d2 = {"Lz/x3;", "Lz/s;", "V", "Lz/q3;", "Lz/t3;", "animation", "Lz/f1;", "repeatMode", "Lz/q1;", "initialStartOffset", "<init>", "(Lz/t3;Lz/f1;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "playTimeNanos", "h", "(J)J", "start", "startVelocity", "end", "i", "(JLz/s;Lz/s;Lz/s;)Lz/s;", "initialValue", "targetValue", "initialVelocity", "e", "g", "b", "(Lz/s;Lz/s;Lz/s;)J", "a", "Lz/t3;", "Lz/f1;", "c", "J", "getDurationNanos$animation_core", "()J", "durationNanos", "d", "initialOffsetNanos", "", "()Z", "isInfinite", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class x3<V extends s> implements q3<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final t3<V> animation;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final f1 repeatMode;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final long durationNanos;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final long initialOffsetNanos;

    public /* synthetic */ x3(t3 t3Var, f1 f1Var, long j6, DefaultConstructorMarker defaultConstructorMarker) {
        this(t3Var, f1Var, j6);
    }

    private final long h(long playTimeNanos) {
        long j6 = this.initialOffsetNanos;
        if (playTimeNanos + j6 <= 0) {
            return 0L;
        }
        long j7 = playTimeNanos + j6;
        long j8 = this.durationNanos;
        long j9 = j7 / j8;
        return (this.repeatMode == f1.Restart || j9 % ((long) 2) == 0) ? j7 - (j9 * j8) : ((j9 + 1) * j8) - j7;
    }

    private final V i(long playTimeNanos, V start, V startVelocity, V end) {
        long j6 = this.initialOffsetNanos;
        long j7 = playTimeNanos + j6;
        long j8 = this.durationNanos;
        return j7 > j8 ? this.animation.g(j8 - j6, start, end, startVelocity) : startVelocity;
    }

    @Override // z.q3
    public boolean a() {
        return true;
    }

    @Override // z.q3
    public long b(V initialValue, V targetValue, V initialVelocity) {
        return Long.MAX_VALUE;
    }

    @Override // z.q3
    public V e(long playTimeNanos, V initialValue, V targetValue, V initialVelocity) {
        return this.animation.e(h(playTimeNanos), initialValue, targetValue, i(playTimeNanos, initialValue, initialVelocity, targetValue));
    }

    @Override // z.q3
    public V g(long playTimeNanos, V initialValue, V targetValue, V initialVelocity) {
        return this.animation.g(h(playTimeNanos), initialValue, targetValue, i(playTimeNanos, initialValue, initialVelocity, targetValue));
    }

    private x3(t3<V> t3Var, f1 f1Var, long j6) {
        this.animation = t3Var;
        this.repeatMode = f1Var;
        this.durationNanos = ((long) (t3Var.getDelayMillis() + t3Var.c())) * 1000000;
        this.initialOffsetNanos = j6 * 1000000;
    }
}
