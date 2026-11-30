package a0;

import kotlin.Metadata;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u001am\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00028\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00018\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f\u001a[\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u0003*\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u00032\b\b\u0002\u0010\u0004\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011\u001aI\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u00032\u0006\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\r2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015\u001ak\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00012\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00162\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00028\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0019\u001a5\u0010\u001a\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00162\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"T", "La0/s;", "V", "La0/m;", "value", "velocityVector", "", "lastFrameTimeNanos", "finishedTimeNanos", "", "isRunning", "f", "(La0/m;Ljava/lang/Object;La0/s;JJZ)La0/m;", "", "La0/o;", "velocity", "e", "(La0/m;FFJJZ)La0/m;", "initialValue", "initialVelocity", "a", "(FFJJZ)La0/m;", "La0/w2;", "typeConverter", "b", "(La0/w2;Ljava/lang/Object;Ljava/lang/Object;JJZ)La0/m;", "i", "(La0/w2;Ljava/lang/Object;)La0/s;", "animation-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimationState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationState.kt\nandroidx/compose/animation/core/AnimationStateKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,329:1\n1#2:330\n*E\n"})
public final class n {
    @NotNull
    public static final AnimationState<Float, o> a(float f6, float f7, long j6, long j7, boolean z5) {
        return new AnimationState<>(q3.O(FloatCompanionObject.INSTANCE), Float.valueOf(f6), t.a(f7), j6, j7, z5);
    }

    @NotNull
    public static final <T, V extends s> AnimationState<T, V> b(@NotNull w2<T, V> w2Var, T t5, T t6, long j6, long j7, boolean z5) {
        return new AnimationState<>(w2Var, t5, (s) w2Var.a().invoke(t6), j6, j7, z5);
    }

    public static /* synthetic */ AnimationState c(float f6, float f7, long j6, long j7, boolean z5, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            f7 = 0.0f;
        }
        if ((i6 & 4) != 0) {
            j6 = Long.MIN_VALUE;
        }
        if ((i6 & 8) != 0) {
            j7 = Long.MIN_VALUE;
        }
        if ((i6 & 16) != 0) {
            z5 = false;
        }
        return a(f6, f7, j6, j7, z5);
    }

    public static /* synthetic */ AnimationState d(w2 w2Var, Object obj, Object obj2, long j6, long j7, boolean z5, int i6, Object obj3) {
        if ((i6 & 8) != 0) {
            j6 = Long.MIN_VALUE;
        }
        if ((i6 & 16) != 0) {
            j7 = Long.MIN_VALUE;
        }
        if ((i6 & 32) != 0) {
            z5 = false;
        }
        return b(w2Var, obj, obj2, j6, j7, z5);
    }

    @NotNull
    public static final AnimationState<Float, o> e(@NotNull AnimationState<Float, o> animationState, float f6, float f7, long j6, long j7, boolean z5) {
        return new AnimationState<>(animationState.s(), Float.valueOf(f6), t.a(f7), j6, j7, z5);
    }

    @NotNull
    public static final <T, V extends s> AnimationState<T, V> f(@NotNull AnimationState<T, V> animationState, T t5, @Nullable V v5, long j6, long j7, boolean z5) {
        return new AnimationState<>(animationState.s(), t5, v5, j6, j7, z5);
    }

    public static /* synthetic */ AnimationState g(AnimationState animationState, float f6, float f7, long j6, long j7, boolean z5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f6 = ((Number) animationState.getValue()).floatValue();
        }
        if ((i6 & 2) != 0) {
            f7 = ((o) animationState.z()).getValue();
        }
        if ((i6 & 4) != 0) {
            j6 = animationState.getLastFrameTimeNanos();
        }
        if ((i6 & 8) != 0) {
            j7 = animationState.getFinishedTimeNanos();
        }
        if ((i6 & 16) != 0) {
            z5 = animationState.getIsRunning();
        }
        boolean z6 = z5;
        long j8 = j7;
        return e(animationState, f6, f7, j6, j8, z6);
    }

    public static /* synthetic */ AnimationState h(AnimationState animationState, Object obj, s sVar, long j6, long j7, boolean z5, int i6, Object obj2) {
        if ((i6 & 1) != 0) {
            obj = animationState.getValue();
        }
        if ((i6 & 2) != 0) {
            sVar = t.e(animationState.z());
        }
        if ((i6 & 4) != 0) {
            j6 = animationState.getLastFrameTimeNanos();
        }
        if ((i6 & 8) != 0) {
            j7 = animationState.getFinishedTimeNanos();
        }
        if ((i6 & 16) != 0) {
            z5 = animationState.getIsRunning();
        }
        boolean z6 = z5;
        long j8 = j7;
        return f(animationState, obj, sVar, j6, j8, z6);
    }

    @NotNull
    public static final <T, V extends s> V i(@NotNull w2<T, V> w2Var, T t5) {
        V v5 = (V) w2Var.a().invoke(t5);
        v5.d();
        return v5;
    }
}
