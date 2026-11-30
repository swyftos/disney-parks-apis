package z;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import z.s;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004BG\b\u0000\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0006\u0010\t\u001a\u00028\u0000\u0012\u0006\u0010\n\u001a\u00028\u0000\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\b\f\u0010\rBG\b\u0016\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0006\u0010\t\u001a\u00028\u0000\u0012\u0006\u0010\n\u001a\u00028\u0000\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\b\f\u0010\u000fJ\u0017\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00028\u00012\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR&\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R*\u0010(\u001a\u00028\u00002\u0006\u0010!\u001a\u00028\u00008\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R*\u0010+\u001a\u00028\u00002\u0006\u0010!\u001a\u00028\u00008\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010#\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R\u0016\u0010-\u001a\u00028\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010,R\u0016\u0010/\u001a\u00028\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010,R\u0014\u0010\u000b\u001a\u00028\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010,R\u0016\u00102\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00104\u001a\u0004\u0018\u00018\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010,R\u0014\u00106\u001a\u00028\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u00105R\u0011\u0010\t\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\b3\u0010%R\u0014\u0010\n\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010%R\u0014\u00109\u001a\u0002078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u00108R\u0014\u0010;\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010:¨\u0006<"}, d2 = {"Lz/c2;", "T", "Lz/s;", "V", "Lz/f;", "Lz/q3;", "animationSpec", "Lz/v2;", "typeConverter", "initialValue", "targetValue", "initialVelocityVector", "<init>", "(Lz/q3;Lz/v2;Ljava/lang/Object;Ljava/lang/Object;Lz/s;)V", "Lz/k;", "(Lz/k;Lz/v2;Ljava/lang/Object;Ljava/lang/Object;Lz/s;)V", "", "playTimeNanos", "e", "(J)Ljava/lang/Object;", "g", "(J)Lz/s;", "", "toString", "()Ljava/lang/String;", "a", "Lz/q3;", "getAnimationSpec$animation_core", "()Lz/q3;", "b", "Lz/v2;", "d", "()Lz/v2;", "value", "c", "Ljava/lang/Object;", "getMutableTargetValue$animation_core", "()Ljava/lang/Object;", "k", "(Ljava/lang/Object;)V", "mutableTargetValue", "getMutableInitialValue$animation_core", "j", "mutableInitialValue", "Lz/s;", "initialValueVector", "f", "targetValueVector", "h", "J", "_durationNanos", "i", "_endVelocity", "()Lz/s;", "endVelocity", "", "()Z", "isInfinite", "()J", "durationNanos", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animation.kt\nandroidx/compose/animation/core/TargetBasedAnimation\n+ 2 Preconditions.kt\nandroidx/compose/animation/core/PreconditionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,497:1\n53#2,4:498\n1#3:502\n*S KotlinDebug\n*F\n+ 1 Animation.kt\nandroidx/compose/animation/core/TargetBasedAnimation\n*L\n274#1:498,4\n*E\n"})
public final class c2<T, V extends s> implements f<T, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final q3<V> animationSpec;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final v2<T, V> typeConverter;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private T mutableTargetValue;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private T mutableInitialValue;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private V initialValueVector;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private V targetValueVector;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final V initialVelocityVector;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private long _durationNanos;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private V _endVelocity;

    public c2(q3<V> q3Var, v2<T, V> v2Var, T t6, T t7, V v6) {
        V v7;
        this.animationSpec = q3Var;
        this.typeConverter = v2Var;
        this.mutableTargetValue = t7;
        this.mutableInitialValue = t6;
        this.initialValueVector = (V) d().a().invoke(t6);
        this.targetValueVector = (V) d().a().invoke(t7);
        this.initialVelocityVector = (v6 == null || (v7 = (V) t.e(v6)) == null) ? (V) t.g((s) d().a().invoke(t6)) : v7;
        this._durationNanos = -1L;
    }

    private final V h() {
        V v6 = this._endVelocity;
        if (v6 != null) {
            return v6;
        }
        V v7 = (V) this.animationSpec.d(this.initialValueVector, this.targetValueVector, this.initialVelocityVector);
        this._endVelocity = v7;
        return v7;
    }

    @Override // z.f
    /* JADX INFO: renamed from: a */
    public boolean getIsInfinite() {
        return this.animationSpec.a();
    }

    @Override // z.f
    /* JADX INFO: renamed from: c */
    public long getDurationNanos() {
        if (this._durationNanos < 0) {
            this._durationNanos = this.animationSpec.b(this.initialValueVector, this.targetValueVector, this.initialVelocityVector);
        }
        return this._durationNanos;
    }

    @Override // z.f
    public v2<T, V> d() {
        return this.typeConverter;
    }

    @Override // z.f
    public T e(long playTimeNanos) {
        if (b(playTimeNanos)) {
            return f();
        }
        s sVarE = this.animationSpec.e(playTimeNanos, this.initialValueVector, this.targetValueVector, this.initialVelocityVector);
        int size = sVarE.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            if (Float.isNaN(sVarE.a(i6))) {
                e1.b("AnimationVector cannot contain a NaN. " + sVarE + ". Animation: " + this + ", playTimeNanos: " + playTimeNanos);
            }
        }
        return (T) d().b().invoke(sVarE);
    }

    @Override // z.f
    public T f() {
        return this.mutableTargetValue;
    }

    @Override // z.f
    public V g(long playTimeNanos) {
        return !b(playTimeNanos) ? (V) this.animationSpec.g(playTimeNanos, this.initialValueVector, this.targetValueVector, this.initialVelocityVector) : (V) h();
    }

    public final T i() {
        return this.mutableInitialValue;
    }

    public final void j(T t6) {
        if (Intrinsics.areEqual(t6, this.mutableInitialValue)) {
            return;
        }
        this.mutableInitialValue = t6;
        this.initialValueVector = (V) d().a().invoke(t6);
        this._endVelocity = null;
        this._durationNanos = -1L;
    }

    public final void k(T t6) {
        if (Intrinsics.areEqual(this.mutableTargetValue, t6)) {
            return;
        }
        this.mutableTargetValue = t6;
        this.targetValueVector = (V) d().a().invoke(t6);
        this._endVelocity = null;
        this._durationNanos = -1L;
    }

    public String toString() {
        return "TargetBasedAnimation: " + i() + " -> " + f() + ",initial velocity: " + this.initialVelocityVector + ", duration: " + h.b(this) + " ms,animationSpec: " + this.animationSpec;
    }

    public /* synthetic */ c2(k kVar, v2 v2Var, Object obj, Object obj2, s sVar, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((k<Object>) kVar, (v2<Object, s>) v2Var, obj, obj2, (i6 & 16) != 0 ? null : sVar);
    }

    public c2(k<T> kVar, v2<T, V> v2Var, T t6, T t7, V v6) {
        this(kVar.a(v2Var), v2Var, t6, t7, v6);
    }
}
