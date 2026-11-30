package a0;

import a0.s;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B)\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0013\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0018\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0018\u0010\u0014J/\u0010\u0019\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0019\u0010\u0014J'\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001eR\u001a\u0010\"\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u001f\u001a\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001fR\u0014\u0010&\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010%¨\u0006'"}, d2 = {"La0/y3;", "La0/s;", "V", "La0/r3;", "La0/u3;", "animation", "La0/g1;", "repeatMode", "La0/r1;", "initialStartOffset", "<init>", "(La0/u3;La0/g1;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "playTimeNanos", "g", "(J)J", "start", "startVelocity", "end", "h", "(JLa0/s;La0/s;La0/s;)La0/s;", "initialValue", "targetValue", "initialVelocity", "c", "d", "b", "(La0/s;La0/s;La0/s;)J", "a", "La0/u3;", "La0/g1;", "J", "getDurationNanos$animation_core", "()J", "durationNanos", "initialOffsetNanos", "", "()Z", "isInfinite", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class y3<V extends s> implements r3<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final u3<V> animation;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final g1 repeatMode;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final long durationNanos;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final long initialOffsetNanos;

    public /* synthetic */ y3(u3 u3Var, g1 g1Var, long j6, DefaultConstructorMarker defaultConstructorMarker) {
        this(u3Var, g1Var, j6);
    }

    private final long g(long playTimeNanos) {
        long j6 = this.initialOffsetNanos;
        if (playTimeNanos + j6 <= 0) {
            return 0L;
        }
        long j7 = playTimeNanos + j6;
        long j8 = this.durationNanos;
        long j9 = j7 / j8;
        return (this.repeatMode == g1.Restart || j9 % ((long) 2) == 0) ? j7 - (j9 * j8) : ((j9 + 1) * j8) - j7;
    }

    private final V h(long playTimeNanos, V start, V startVelocity, V end) {
        long j6 = this.initialOffsetNanos;
        long j7 = playTimeNanos + j6;
        long j8 = this.durationNanos;
        return j7 > j8 ? this.animation.d(j8 - j6, start, end, startVelocity) : startVelocity;
    }

    @Override // a0.r3
    public boolean a() {
        return true;
    }

    @Override // a0.r3
    public long b(@NotNull V initialValue, @NotNull V targetValue, @NotNull V initialVelocity) {
        return Long.MAX_VALUE;
    }

    @Override // a0.r3
    @NotNull
    public V c(long playTimeNanos, @NotNull V initialValue, @NotNull V targetValue, @NotNull V initialVelocity) {
        return this.animation.c(g(playTimeNanos), initialValue, targetValue, h(playTimeNanos, initialValue, initialVelocity, targetValue));
    }

    @Override // a0.r3
    @NotNull
    public V d(long playTimeNanos, @NotNull V initialValue, @NotNull V targetValue, @NotNull V initialVelocity) {
        return this.animation.d(g(playTimeNanos), initialValue, targetValue, h(playTimeNanos, initialValue, initialVelocity, targetValue));
    }

    private y3(u3<V> u3Var, g1 g1Var, long j6) {
        this.animation = u3Var;
        this.repeatMode = g1Var;
        this.durationNanos = ((long) (u3Var.getDelayMillis() + u3Var.getDurationMillis())) * 1000000;
        this.initialOffsetNanos = j6 * 1000000;
    }
}
