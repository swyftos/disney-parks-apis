package z;

import kotlin.Metadata;
import kotlin.ranges.RangesKt;
import z.s;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004B9\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0006\u0010\t\u001a\u00028\u0000\u0012\u0006\u0010\n\u001a\u00028\u0001¢\u0006\u0004\b\u000b\u0010\fB;\b\u0016\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\r\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0006\u0010\t\u001a\u00028\u0000\u0012\u0006\u0010\n\u001a\u00028\u0001¢\u0006\u0004\b\u000b\u0010\u000eJ\u0017\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00028\u00012\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R&\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\t\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00028\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001fR\u0017\u0010\n\u001a\u00028\u00018\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001f\u001a\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00028\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001fR\u001a\u0010%\u001a\u00028\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u001c\u001a\u0004\b#\u0010\u001eR\u001a\u0010)\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001b\u0010(R\u001a\u0010.\u001a\u00020*8\u0016X\u0096D¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b\u0015\u0010-¨\u0006/"}, d2 = {"Lz/z;", "T", "Lz/s;", "V", "Lz/f;", "Lz/s3;", "animationSpec", "Lz/v2;", "typeConverter", "initialValue", "initialVelocityVector", "<init>", "(Lz/s3;Lz/v2;Ljava/lang/Object;Lz/s;)V", "Lz/a0;", "(Lz/a0;Lz/v2;Ljava/lang/Object;Lz/s;)V", "", "playTimeNanos", "e", "(J)Ljava/lang/Object;", "g", "(J)Lz/s;", "a", "Lz/s3;", "b", "Lz/v2;", "d", "()Lz/v2;", "c", "Ljava/lang/Object;", "getInitialValue", "()Ljava/lang/Object;", "Lz/s;", "initialValueVector", "getInitialVelocityVector", "()Lz/s;", "f", "endVelocity", "targetValue", "h", "J", "()J", "durationNanos", "", "i", "Z", "()Z", "isInfinite", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class z<T, V extends s> implements f<T, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final s3<V> animationSpec;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final v2<T, V> typeConverter;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final T initialValue;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final V initialValueVector;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final V initialVelocityVector;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final V endVelocity;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final T targetValue;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final long durationNanos;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final boolean isInfinite;

    public z(s3<V> s3Var, v2<T, V> v2Var, T t6, V v6) {
        this.animationSpec = s3Var;
        this.typeConverter = v2Var;
        this.initialValue = t6;
        V v7 = (V) d().a().invoke(t6);
        this.initialValueVector = v7;
        this.initialVelocityVector = (V) t.e(v6);
        this.targetValue = (T) d().b().invoke(s3Var.e(v7, v6));
        this.durationNanos = s3Var.b(v7, v6);
        V v8 = (V) t.e(s3Var.d(getDurationNanos(), v7, v6));
        this.endVelocity = v8;
        int size = v8.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            V v9 = this.endVelocity;
            v9.e(i6, RangesKt.coerceIn(v9.a(i6), -this.animationSpec.getAbsVelocityThreshold(), this.animationSpec.getAbsVelocityThreshold()));
        }
    }

    @Override // z.f
    /* JADX INFO: renamed from: a, reason: from getter */
    public boolean getIsInfinite() {
        return this.isInfinite;
    }

    @Override // z.f
    /* JADX INFO: renamed from: c, reason: from getter */
    public long getDurationNanos() {
        return this.durationNanos;
    }

    @Override // z.f
    public v2<T, V> d() {
        return this.typeConverter;
    }

    @Override // z.f
    public T e(long playTimeNanos) {
        return !b(playTimeNanos) ? (T) d().b().invoke(this.animationSpec.c(playTimeNanos, this.initialValueVector, this.initialVelocityVector)) : f();
    }

    @Override // z.f
    public T f() {
        return this.targetValue;
    }

    @Override // z.f
    public V g(long playTimeNanos) {
        return !b(playTimeNanos) ? (V) this.animationSpec.d(playTimeNanos, this.initialValueVector, this.initialVelocityVector) : this.endVelocity;
    }

    public z(a0<T> a0Var, v2<T, V> v2Var, T t6, V v6) {
        this(a0Var.a(v2Var), v2Var, t6, v6);
    }
}
