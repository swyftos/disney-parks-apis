package a0;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0005R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R*\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u000e\u001a\u0004\b\r\u0010\u0010\"\u0004\b\u0017\u0010\u0005R$\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0019\u0010\u0005¨\u0006\u001b"}, d2 = {"La0/n1;", "", "", "finalPosition", "<init>", "(F)V", "lastDisplacement", "lastVelocity", "", "timeElapsed", "La0/z0;", "f", "(FFJ)J", "a", "F", "getFinalPosition", "()F", "d", "", "b", "D", "naturalFreq", "value", "c", "dampingRatio", "e", "stiffness", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSpringSimulation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpringSimulation.kt\nandroidx/compose/animation/core/SpringSimulation\n+ 2 SpringSimulation.kt\nandroidx/compose/animation/core/SpringSimulationKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,152:1\n38#2:153\n53#3,3:154\n*S KotlinDebug\n*F\n+ 1 SpringSimulation.kt\nandroidx/compose/animation/core/SpringSimulation\n*L\n149#1:153\n149#1:154,3\n*E\n"})
public final class n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private float finalPosition;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private double naturalFreq = Math.sqrt(50.0d);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private float dampingRatio = 1.0f;

    public n1(float f6) {
        this.finalPosition = f6;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final float getDampingRatio() {
        return this.dampingRatio;
    }

    public final float b() {
        double d6 = this.naturalFreq;
        return (float) (d6 * d6);
    }

    public final void c(float f6) {
        if (f6 < 0.0f) {
            f1.a("Damping ratio must be non-negative");
        }
        this.dampingRatio = f6;
    }

    public final void d(float f6) {
        this.finalPosition = f6;
    }

    public final void e(float f6) {
        if (b() <= 0.0f) {
            f1.a("Spring stiffness constant must be positive.");
        }
        this.naturalFreq = Math.sqrt(f6);
    }

    public final long f(float lastDisplacement, float lastVelocity, long timeElapsed) {
        double dExp;
        double dExp2;
        float f6 = lastDisplacement - this.finalPosition;
        double d6 = timeElapsed / 1000.0d;
        float f7 = this.dampingRatio;
        double d7 = ((double) f7) * ((double) f7);
        double d8 = this.naturalFreq;
        double d9 = ((double) (-f7)) * d8;
        if (f7 > 1.0f) {
            double dSqrt = d8 * Math.sqrt(d7 - ((double) 1));
            double d10 = d9 + dSqrt;
            double d11 = d9 - dSqrt;
            double d12 = f6;
            double d13 = ((d11 * d12) - ((double) lastVelocity)) / (d11 - d10);
            double d14 = d12 - d13;
            double d15 = d11 * d6;
            double d16 = d6 * d10;
            dExp2 = (Math.exp(d15) * d14) + (Math.exp(d16) * d13);
            dExp = (d14 * d11 * Math.exp(d15)) + (d13 * d10 * Math.exp(d16));
        } else if (f7 == 1.0f) {
            double d17 = f6;
            double d18 = ((double) lastVelocity) + (d8 * d17);
            double d19 = (-d8) * d6;
            double d20 = d17 + (d6 * d18);
            dExp2 = d20 * Math.exp(d19);
            dExp = (d20 * Math.exp(d19) * (-this.naturalFreq)) + (d18 * Math.exp(d19));
        } else {
            double d21 = 1;
            double dSqrt2 = d8 * Math.sqrt(d21 - d7);
            double d22 = f6;
            double d23 = (d21 / dSqrt2) * (((-d9) * d22) + ((double) lastVelocity));
            double d24 = dSqrt2 * d6;
            double d25 = d6 * d9;
            double dExp3 = Math.exp(d25) * ((Math.cos(d24) * d22) + (Math.sin(d24) * d23));
            dExp = (d9 * dExp3) + (Math.exp(d25) * (((-dSqrt2) * d22 * Math.sin(d24)) + (dSqrt2 * d23 * Math.cos(d24))));
            dExp2 = dExp3;
        }
        return z0.a((((long) Float.floatToRawIntBits((float) dExp)) & 4294967295L) | (Float.floatToRawIntBits((float) (dExp2 + ((double) this.finalPosition))) << 32));
    }
}
