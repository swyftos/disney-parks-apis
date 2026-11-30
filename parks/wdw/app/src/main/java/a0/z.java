package a0;

import a0.s;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004B9\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0006\u0010\t\u001a\u00028\u0000\u0012\u0006\u0010\n\u001a\u00028\u0001¢\u0006\u0004\b\u000b\u0010\fB;\b\u0016\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\r\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0006\u0010\t\u001a\u00028\u0000\u0012\u0006\u0010\n\u001a\u00028\u0001¢\u0006\u0004\b\u000b\u0010\u000eJ\u0017\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00028\u00012\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R&\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\t\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00028\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001fR\u0017\u0010\n\u001a\u00028\u00018\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001f\u001a\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00028\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001fR\u001a\u0010%\u001a\u00028\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u001c\u001a\u0004\b#\u0010\u001eR\u001a\u0010)\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001b\u0010(R\u001a\u0010.\u001a\u00020*8\u0016X\u0096D¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b\u0015\u0010-¨\u0006/"}, d2 = {"La0/z;", "T", "La0/s;", "V", "La0/f;", "La0/t3;", "animationSpec", "La0/w2;", "typeConverter", "initialValue", "initialVelocityVector", "<init>", "(La0/t3;La0/w2;Ljava/lang/Object;La0/s;)V", "La0/a0;", "(La0/a0;La0/w2;Ljava/lang/Object;La0/s;)V", "", "playTimeNanos", "e", "(J)Ljava/lang/Object;", "g", "(J)La0/s;", "a", "La0/t3;", "b", "La0/w2;", "d", "()La0/w2;", "c", "Ljava/lang/Object;", "getInitialValue", "()Ljava/lang/Object;", "La0/s;", "initialValueVector", "getInitialVelocityVector", "()La0/s;", "f", "endVelocity", "targetValue", "h", "J", "()J", "durationNanos", "", "i", "Z", "()Z", "isInfinite", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class z<T, V extends s> implements f<T, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final t3<V> animationSpec;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final w2<T, V> typeConverter;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final T initialValue;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final V initialValueVector;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final V initialVelocityVector;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final V endVelocity;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final T targetValue;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final long durationNanos;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final boolean isInfinite;

    public z(@NotNull t3<V> t3Var, @NotNull w2<T, V> w2Var, T t5, @NotNull V v5) {
        this.animationSpec = t3Var;
        this.typeConverter = w2Var;
        this.initialValue = t5;
        V v6 = (V) d().a().invoke(t5);
        this.initialValueVector = v6;
        this.initialVelocityVector = (V) t.e(v5);
        this.targetValue = (T) d().b().invoke(t3Var.d(v6, v5));
        this.durationNanos = t3Var.e(v6, v5);
        V v7 = (V) t.e(t3Var.b(getDurationNanos(), v6, v5));
        this.endVelocity = v7;
        int size = v7.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            V v8 = this.endVelocity;
            v8.e(i6, RangesKt.coerceIn(v8.a(i6), -this.animationSpec.getAbsVelocityThreshold(), this.animationSpec.getAbsVelocityThreshold()));
        }
    }

    @Override // a0.f
    /* JADX INFO: renamed from: a, reason: from getter */
    public boolean getIsInfinite() {
        return this.isInfinite;
    }

    @Override // a0.f
    /* JADX INFO: renamed from: c, reason: from getter */
    public long getDurationNanos() {
        return this.durationNanos;
    }

    @Override // a0.f
    @NotNull
    public w2<T, V> d() {
        return this.typeConverter;
    }

    @Override // a0.f
    public T e(long playTimeNanos) {
        return !b(playTimeNanos) ? (T) d().b().invoke(this.animationSpec.c(playTimeNanos, this.initialValueVector, this.initialVelocityVector)) : f();
    }

    @Override // a0.f
    public T f() {
        return this.targetValue;
    }

    @Override // a0.f
    @NotNull
    public V g(long playTimeNanos) {
        return !b(playTimeNanos) ? (V) this.animationSpec.b(playTimeNanos, this.initialValueVector, this.initialVelocityVector) : this.endVelocity;
    }

    public z(@NotNull a0<T> a0Var, @NotNull w2<T, V> w2Var, T t5, @NotNull V v5) {
        this(a0Var.a(w2Var), w2Var, t5, v5);
    }
}
