package z;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0005R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R*\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u000e\u001a\u0004\b\r\u0010\u0010\"\u0004\b\u0017\u0010\u0005R$\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0019\u0010\u0005¨\u0006\u001b"}, d2 = {"Lz/m1;", "", "", "finalPosition", "<init>", "(F)V", "lastDisplacement", "lastVelocity", "", "timeElapsed", "Lz/z0;", "f", "(FFJ)J", "a", "F", "getFinalPosition", "()F", "d", "", "b", "D", "naturalFreq", "value", "c", "dampingRatio", "e", "stiffness", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSpringSimulation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpringSimulation.kt\nandroidx/compose/animation/core/SpringSimulation\n+ 2 SpringSimulation.kt\nandroidx/compose/animation/core/SpringSimulationKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,152:1\n38#2:153\n53#3,3:154\n*S KotlinDebug\n*F\n+ 1 SpringSimulation.kt\nandroidx/compose/animation/core/SpringSimulation\n*L\n149#1:153\n149#1:154,3\n*E\n"})
public final class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private float finalPosition;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private double naturalFreq = Math.sqrt(50.0d);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private float dampingRatio = 1.0f;

    public m1(float f6) {
        this.finalPosition = f6;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final float getDampingRatio() {
        return this.dampingRatio;
    }

    public final float b() {
        double d7 = this.naturalFreq;
        return (float) (d7 * d7);
    }

    public final void c(float f6) {
        if (f6 < 0.0f) {
            e1.a("Damping ratio must be non-negative");
        }
        this.dampingRatio = f6;
    }

    public final void d(float f6) {
        this.finalPosition = f6;
    }

    public final void e(float f6) {
        if (b() <= 0.0f) {
            e1.a("Spring stiffness constant must be positive.");
        }
        this.naturalFreq = Math.sqrt(f6);
    }

    public final long f(float lastDisplacement, float lastVelocity, long timeElapsed) {
        double dExp;
        double dExp2;
        float f6 = lastDisplacement - this.finalPosition;
        double d7 = timeElapsed / 1000.0d;
        float f7 = this.dampingRatio;
        double d8 = ((double) f7) * ((double) f7);
        double d9 = this.naturalFreq;
        double d10 = ((double) (-f7)) * d9;
        if (f7 > 1.0f) {
            double dSqrt = d9 * Math.sqrt(d8 - ((double) 1));
            double d11 = d10 + dSqrt;
            double d12 = d10 - dSqrt;
            double d13 = f6;
            double d14 = ((d12 * d13) - ((double) lastVelocity)) / (d12 - d11);
            double d15 = d13 - d14;
            double d16 = d12 * d7;
            double d17 = d7 * d11;
            dExp2 = (Math.exp(d16) * d15) + (Math.exp(d17) * d14);
            dExp = (d15 * d12 * Math.exp(d16)) + (d14 * d11 * Math.exp(d17));
        } else if (f7 == 1.0f) {
            double d18 = f6;
            double d19 = ((double) lastVelocity) + (d9 * d18);
            double d20 = (-d9) * d7;
            double d21 = d18 + (d7 * d19);
            dExp2 = d21 * Math.exp(d20);
            dExp = (d21 * Math.exp(d20) * (-this.naturalFreq)) + (d19 * Math.exp(d20));
        } else {
            double d22 = 1;
            double dSqrt2 = d9 * Math.sqrt(d22 - d8);
            double d23 = f6;
            double d24 = (d22 / dSqrt2) * (((-d10) * d23) + ((double) lastVelocity));
            double d25 = dSqrt2 * d7;
            double d26 = d7 * d10;
            double dExp3 = Math.exp(d26) * ((Math.cos(d25) * d23) + (Math.sin(d25) * d24));
            dExp = (d10 * dExp3) + (Math.exp(d26) * (((-dSqrt2) * d23 * Math.sin(d25)) + (dSqrt2 * d24 * Math.cos(d25))));
            dExp2 = dExp3;
        }
        return z0.a((((long) Float.floatToRawIntBits((float) dExp)) & 4294967295L) | (Float.floatToRawIntBits((float) (dExp2 + ((double) this.finalPosition))) << 32));
    }
}
