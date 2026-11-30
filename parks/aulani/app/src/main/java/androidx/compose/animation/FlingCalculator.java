package androidx.compose.animation;

import androidx.compose.ui.unit.Density;
import kotlin.Metadata;

/* JADX INFO: compiled from: FlingCalculator.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0003H\u0002J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u0003J\u000e\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Landroidx/compose/animation/FlingCalculator;", "", "friction", "", "density", "Landroidx/compose/ui/unit/Density;", "<init>", "(FLandroidx/compose/ui/unit/Density;)V", "getDensity", "()Landroidx/compose/ui/unit/Density;", "magicPhysicalCoefficient", "computeDeceleration", "getSplineDeceleration", "", "velocity", "flingDuration", "", "flingDistance", "flingInfo", "Landroidx/compose/animation/FlingCalculator$FlingInfo;", "FlingInfo", "animation"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FlingCalculator {
    public static final int $stable = 0;
    private final Density density;
    private final float friction;
    private final float magicPhysicalCoefficient;

    /* JADX INFO: compiled from: FlingCalculator.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0006J\u000e\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0006J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001c"}, d2 = {"Landroidx/compose/animation/FlingCalculator$FlingInfo;", "", "initialVelocity", "", "distance", "duration", "", "<init>", "(FFJ)V", "getInitialVelocity", "()F", "getDistance", "getDuration", "()J", "position", "time", "velocity", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "animation"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class FlingInfo {
        public static final int $stable = 0;
        private final float distance;
        private final long duration;
        private final float initialVelocity;

        static {
        }

        public static /* synthetic */ FlingInfo copy$default(FlingInfo r0, float r1, float r2, long r3, int r5, Object r6) {
            if ((r5 & 1) == 0) goto L6;
            r1 = r0.initialVelocity;
        L6:
            if ((r5 & 2) == 0) goto L9;
            r2 = r0.distance;
        L9:
            if ((r5 & 4) == 0) goto L12;
            r3 = r0.duration;
        L12:
            return r0.copy(r1, r2, r3);
        }

        public final float component1() {
            return this.initialVelocity;
        }

        public final float component2() {
            return this.distance;
        }

        public final long component3() {
            return this.duration;
        }

        public final FlingInfo copy(float r1, float r2, long r3) {
            return new FlingInfo(r1, r2, r3);
        }

        public boolean equals(Object r6) {
            if (this != r6) goto L6;
            return true;
        L6:
            if ((r6 instanceof FlingInfo) == true) goto L8;
            return false;
        L8:
            FlingInfo r7 = (FlingInfo) r6;
            if (Float.compare(this.initialVelocity, r7.initialVelocity) == 0) goto L12;
            return false;
        L12:
            if (Float.compare(this.distance, r7.distance) == 0) goto L15;
            return false;
        L15:
            if (this.duration == r7.duration) goto L17;
            return false;
        L17:
            return true;
        }

        public int hashCode() {
            return (((Float.hashCode(this.initialVelocity) * 31) + Float.hashCode(this.distance)) * 31) + Long.hashCode(this.duration);
        }

        public String toString() {
            return "FlingInfo(initialVelocity=" + this.initialVelocity + ", distance=" + this.distance + ", duration=" + this.duration + ')';
        }

        public FlingInfo(float r1, float r2, long r3) {
            this.initialVelocity = r1;
            this.distance = r2;
            this.duration = r3;
        }

        public final float getDistance() {
            return this.distance;
        }

        public final long getDuration() {
            return this.duration;
        }

        public final float getInitialVelocity() {
            return this.initialVelocity;
        }

        public final float position(long r5) {
            long r0 = this.duration;
            if (r0 <= 0) goto L5;
            float r6 = r5 / r0;
        L7:
            return (this.distance * Math.signum(this.initialVelocity)) * AndroidFlingSpline.INSTANCE.flingPosition(r6).getDistanceCoefficient();
        L5:
            r6 = 1.0f;
            goto L7
        }

        public final float velocity(long r5) {
            long r0 = this.duration;
            if (r0 <= 0) goto L5;
            float r6 = r5 / r0;
        L7:
            return (((AndroidFlingSpline.INSTANCE.flingPosition(r6).getVelocityCoefficient() * Math.signum(this.initialVelocity)) * this.distance) / this.duration) * 1000.0f;
        L5:
            r6 = 1.0f;
            goto L7
        }
    }

    static {
    }

    public FlingCalculator(float r1, Density r2) {
        this.friction = r1;
        this.density = r2;
        this.magicPhysicalCoefficient = computeDeceleration(r2);
    }

    public final Density getDensity() {
        return this.density;
    }

    private final float computeDeceleration(Density r1) {
        return FlingCalculatorKt.access$computeDeceleration(0.84f, r1.getDensity());
    }

    private final double getSplineDeceleration(float r3) {
        return AndroidFlingSpline.INSTANCE.deceleration(r3, this.friction * this.magicPhysicalCoefficient);
    }

    public final long flingDuration(float r5) {
        return (long) (Math.exp(getSplineDeceleration(r5) / (((double) FlingCalculatorKt.access$getDecelerationRate$p()) - 1.0d)) * 1000.0d);
    }

    public final float flingDistance(float r7) {
        double r0 = getSplineDeceleration(r7);
        double r2 = ((double) FlingCalculatorKt.access$getDecelerationRate$p()) - 1.0d;
        return (float) (((double) (this.friction * this.magicPhysicalCoefficient)) * Math.exp((((double) FlingCalculatorKt.access$getDecelerationRate$p()) / r2) * r0));
    }

    public final FlingInfo flingInfo(float r10) {
        double r0 = getSplineDeceleration(r10);
        double r2 = ((double) FlingCalculatorKt.access$getDecelerationRate$p()) - 1.0d;
        return new FlingInfo(r10, (float) (((double) (this.friction * this.magicPhysicalCoefficient)) * Math.exp((((double) FlingCalculatorKt.access$getDecelerationRate$p()) / r2) * r0)), (long) (Math.exp(r0 / r2) * 1000.0d));
    }
}
