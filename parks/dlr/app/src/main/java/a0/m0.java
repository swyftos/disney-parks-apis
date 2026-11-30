package a0;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0011\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001b¨\u0006\u001e"}, d2 = {"La0/m0;", "La0/i0;", "", "duration", "delay", "La0/e0;", "easing", "<init>", "(IILa0/e0;)V", "", "playTimeNanos", "", "initialValue", "targetValue", "initialVelocity", "e", "(JFFF)F", "c", "(FFF)J", "b", "a", "I", "getDuration", "()I", "getDelay", "La0/e0;", "d", "J", "durationNanos", "delayNanos", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatAnimationSpec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatAnimationSpec.kt\nandroidx/compose/animation/core/FloatTweenSpec\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 3 VectorConverters.kt\nandroidx/compose/animation/core/VectorConvertersKt\n*L\n1#1,260:1\n223#1:261\n223#1:283\n119#2,10:262\n119#2,10:273\n119#2,10:284\n71#3:272\n*S KotlinDebug\n*F\n+ 1 FloatAnimationSpec.kt\nandroidx/compose/animation/core/FloatTweenSpec\n*L\n216#1:261\n244#1:283\n216#1:262,10\n223#1:273,10\n244#1:284,10\n219#1:272\n*E\n"})
public final class m0 implements i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int duration;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int delay;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final e0 easing;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final long durationNanos;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final long delayNanos;

    public m0(int i6, int i7, @NotNull e0 e0Var) {
        this.duration = i6;
        this.delay = i7;
        this.easing = e0Var;
        this.durationNanos = ((long) i6) * 1000000;
        this.delayNanos = ((long) i7) * 1000000;
    }

    @Override // a0.i0
    public float b(long playTimeNanos, float initialValue, float targetValue, float initialVelocity) {
        long j6 = playTimeNanos - this.delayNanos;
        long j7 = this.durationNanos;
        if (j6 < 0) {
            j6 = 0;
        }
        long j8 = j6 > j7 ? j7 : j6;
        if (j8 == 0) {
            return initialVelocity;
        }
        return (e(j8, initialValue, targetValue, initialVelocity) - e(j8 - 1000000, initialValue, targetValue, initialVelocity)) * 1000.0f;
    }

    @Override // a0.i0
    public long c(float initialValue, float targetValue, float initialVelocity) {
        return this.delayNanos + this.durationNanos;
    }

    @Override // a0.i0
    public float e(long playTimeNanos, float initialValue, float targetValue, float initialVelocity) {
        long j6 = playTimeNanos - this.delayNanos;
        long j7 = this.durationNanos;
        if (j6 < 0) {
            j6 = 0;
        }
        if (j6 > j7) {
            j6 = j7;
        }
        float fA = this.easing.a(this.duration == 0 ? 1.0f : j6 / j7);
        return (initialValue * (1 - fA)) + (targetValue * fA);
    }
}
