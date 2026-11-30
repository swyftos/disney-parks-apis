package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
import kotlin.Metadata;

/* JADX INFO: compiled from: VectorizedAnimationSpec.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003J%\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u000fR\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0003"}, d2 = {"Landroidx/compose/animation/core/VectorizedDurationBasedAnimationSpec;", "V", "Landroidx/compose/animation/core/AnimationVector;", "Landroidx/compose/animation/core/VectorizedFiniteAnimationSpec;", "durationMillis", "", "getDurationMillis", "()I", "delayMillis", "getDelayMillis", "getDurationNanos", "", "initialValue", "targetValue", "initialVelocity", "(Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)J", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface VectorizedDurationBasedAnimationSpec<V extends AnimationVector> extends VectorizedFiniteAnimationSpec<V> {

    /* JADX INFO: compiled from: VectorizedAnimationSpec.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static <V extends AnimationVector> V getEndVelocity(VectorizedDurationBasedAnimationSpec<V> r0, V r1, V r2, V r3) {
            return (V) VectorizedDurationBasedAnimationSpec.access$getEndVelocity$jd(r0, r1, r2, r3);
        }

        @Deprecated
        public static <V extends AnimationVector> boolean isInfinite(VectorizedDurationBasedAnimationSpec<V> r0) {
            return VectorizedDurationBasedAnimationSpec.access$isInfinite$jd(r0);
        }

        @Deprecated
        public static <V extends AnimationVector> long getDurationNanos(VectorizedDurationBasedAnimationSpec<V> r0, V r1, V r2, V r3) {
            return VectorizedDurationBasedAnimationSpec.access$getDurationNanos$jd(r0, r1, r2, r3);
        }
    }

    int getDelayMillis();

    int getDurationMillis();

    static /* synthetic */ long access$getDurationNanos$jd(VectorizedDurationBasedAnimationSpec r0, AnimationVector r1, AnimationVector r2, AnimationVector r3) {
        return super.getDurationNanos(r1, r2, r3);
    }

    static /* synthetic */ AnimationVector access$getEndVelocity$jd(VectorizedDurationBasedAnimationSpec r0, AnimationVector r1, AnimationVector r2, AnimationVector r3) {
        return super.getEndVelocity(r1, r2, r3);
    }

    static /* synthetic */ boolean access$isInfinite$jd(VectorizedDurationBasedAnimationSpec r0) {
        return super.isInfinite();
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    default long getDurationNanos(V r1, V r2, V r3) {
        return ((long) (getDelayMillis() + getDurationMillis())) * AnimationKt.MillisToNanos;
    }
}
