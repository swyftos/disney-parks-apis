package a0;

import a0.s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\f\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0010\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\rJ\u001f\u0010\u0011\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017R\u0016\u0010\u0019\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\f\u0010\u0017R\u0016\u0010\u001a\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R\u001a\u0010\u001e\u001a\u00020\u001b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001c\u001a\u0004\b\u0013\u0010\u001d¨\u0006\u001f"}, d2 = {"La0/x3;", "La0/s;", "V", "La0/t3;", "La0/j0;", "floatDecaySpec", "<init>", "(La0/j0;)V", "", "playTimeNanos", "initialValue", "initialVelocity", "c", "(JLa0/s;La0/s;)La0/s;", "e", "(La0/s;La0/s;)J", "b", "d", "(La0/s;La0/s;)La0/s;", "a", "La0/j0;", "getFloatDecaySpec", "()La0/j0;", "La0/s;", "valueVector", "velocityVector", "targetVector", "", "F", "()F", "absVelocityThreshold", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class x3<V extends s> implements t3<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final j0 floatDecaySpec;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private V valueVector;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private V velocityVector;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private V targetVector;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final float absVelocityThreshold;

    public x3(@NotNull j0 j0Var) {
        this.floatDecaySpec = j0Var;
        this.absVelocityThreshold = j0Var.getAbsVelocityThreshold();
    }

    @Override // a0.t3
    /* JADX INFO: renamed from: a, reason: from getter */
    public float getAbsVelocityThreshold() {
        return this.absVelocityThreshold;
    }

    @Override // a0.t3
    @NotNull
    public V b(long playTimeNanos, @NotNull V initialValue, @NotNull V initialVelocity) {
        if (this.velocityVector == null) {
            this.velocityVector = (V) t.g(initialValue);
        }
        V v5 = this.velocityVector;
        if (v5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
            v5 = null;
        }
        int size = v5.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            V v6 = this.velocityVector;
            if (v6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
                v6 = null;
            }
            v6.e(i6, this.floatDecaySpec.b(playTimeNanos, initialValue.a(i6), initialVelocity.a(i6)));
        }
        V v7 = this.velocityVector;
        if (v7 != null) {
            return v7;
        }
        Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
        return null;
    }

    @Override // a0.t3
    @NotNull
    public V c(long playTimeNanos, @NotNull V initialValue, @NotNull V initialVelocity) {
        if (this.valueVector == null) {
            this.valueVector = (V) t.g(initialValue);
        }
        V v5 = this.valueVector;
        if (v5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("valueVector");
            v5 = null;
        }
        int size = v5.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            V v6 = this.valueVector;
            if (v6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("valueVector");
                v6 = null;
            }
            v6.e(i6, this.floatDecaySpec.e(playTimeNanos, initialValue.a(i6), initialVelocity.a(i6)));
        }
        V v7 = this.valueVector;
        if (v7 != null) {
            return v7;
        }
        Intrinsics.throwUninitializedPropertyAccessException("valueVector");
        return null;
    }

    @Override // a0.t3
    @NotNull
    public V d(@NotNull V initialValue, @NotNull V initialVelocity) {
        if (this.targetVector == null) {
            this.targetVector = (V) t.g(initialValue);
        }
        V v5 = this.targetVector;
        if (v5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("targetVector");
            v5 = null;
        }
        int size = v5.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            V v6 = this.targetVector;
            if (v6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("targetVector");
                v6 = null;
            }
            v6.e(i6, this.floatDecaySpec.d(initialValue.a(i6), initialVelocity.a(i6)));
        }
        V v7 = this.targetVector;
        if (v7 != null) {
            return v7;
        }
        Intrinsics.throwUninitializedPropertyAccessException("targetVector");
        return null;
    }

    @Override // a0.t3
    public long e(@NotNull V initialValue, @NotNull V initialVelocity) {
        if (this.velocityVector == null) {
            this.velocityVector = (V) t.g(initialValue);
        }
        V v5 = this.velocityVector;
        if (v5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
            v5 = null;
        }
        int size = v5.getSize();
        long jMax = 0;
        for (int i6 = 0; i6 < size; i6++) {
            jMax = Math.max(jMax, this.floatDecaySpec.c(initialValue.a(i6), initialVelocity.a(i6)));
        }
        return jMax;
    }
}
