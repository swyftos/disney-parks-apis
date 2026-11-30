package a0;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0010\u001a7\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a7\u0010\n\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a7\u0010\u0010\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a/\u0010\u0012\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a7\u0010\u0015\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0011\u001aG\u0010\u0017\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"", "stiffness", "dampingRatio", "initialVelocity", "initialDisplacement", "delta", "", "b", "(FFFFF)J", "", "a", "(DDDDD)J", "firstRootReal", "firstRootImaginary", "p0", "v0", "g", "(DDDDD)D", "c", "(DDDD)D", "secondRootReal", "e", "initialPosition", "d", "(DDDDDDD)J", "animation-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSpringEstimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpringEstimation.kt\nandroidx/compose/animation/core/SpringEstimationKt\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,346:1\n345#1:347\n345#1:349\n342#1:351\n345#1:352\n345#1:354\n342#1:356\n150#2:348\n150#2:350\n150#2:353\n150#2:355\n150#2:357\n*S KotlinDebug\n*F\n+ 1 SpringEstimation.kt\nandroidx/compose/animation/core/SpringEstimationKt\n*L\n172#1:347\n173#1:349\n212#1:351\n246#1:352\n247#1:354\n292#1:356\n172#1:348\n173#1:350\n246#1:353\n247#1:355\n345#1:357\n*E\n"})
public final class m1 {
    public static final long a(double d6, double d7, double d8, double d9, double d10) {
        double dSqrt = 2.0d * d7 * Math.sqrt(d6);
        double d11 = (dSqrt * dSqrt) - (4.0d * d6);
        double dSqrt2 = d11 < 0.0d ? 0.0d : Math.sqrt(d11);
        double d12 = -dSqrt;
        return d((d12 + dSqrt2) * 0.5d, (d11 < 0.0d ? Math.sqrt(Math.abs(d11)) : 0.0d) * 0.5d, (d12 - dSqrt2) * 0.5d, d7, d8, d9, d10);
    }

    public static final long b(float f6, float f7, float f8, float f9, float f10) {
        if (f7 == 0.0f) {
            return 9223372036854L;
        }
        return a(f6, f7, f8, f9, f10);
    }

    private static final double c(double d6, double d7, double d8, double d9) {
        double d10 = d9;
        double d11 = d6 * d7;
        double d12 = d8 - d11;
        double dLog = Math.log(Math.abs(d10 / d7)) / d6;
        double dLog2 = Math.log(Math.abs(d10 / d12));
        int i6 = 0;
        double dLog3 = dLog2;
        for (int i7 = 0; i7 < 6; i7++) {
            dLog3 = dLog2 - Math.log(Math.abs(dLog3 / d6));
        }
        double d13 = dLog3 / d6;
        if (!((Double.doubleToRawLongBits(dLog) & Long.MAX_VALUE) < 9218868437227405312L)) {
            dLog = d13;
        } else if ((Double.doubleToRawLongBits(d13) & Long.MAX_VALUE) < 9218868437227405312L) {
            dLog = Math.max(dLog, d13);
        }
        double d14 = (-(d11 + d12)) / (d6 * d12);
        double d15 = d6 * d14;
        double dExp = (Math.exp(d15) * d7) + (d12 * d14 * Math.exp(d15));
        if (Double.isNaN(d14) || d14 <= 0.0d) {
            d10 = -d10;
        } else if (d14 <= 0.0d || (-dExp) >= d10) {
            dLog = (-(2.0d / d6)) - (d7 / d12);
        } else {
            if (d12 < 0.0d && d7 > 0.0d) {
                dLog = 0.0d;
            }
            d10 = -d10;
        }
        double dAbs = Double.MAX_VALUE;
        while (dAbs > 0.001d && i6 < 100) {
            i6++;
            double d16 = d6 * dLog;
            double d17 = d10;
            double dExp2 = dLog - ((((d7 + (d12 * dLog)) * Math.exp(d16)) + d10) / ((((((double) 1) + d16) * d12) + d11) * Math.exp(d16)));
            dAbs = Math.abs(dLog - dExp2);
            dLog = dExp2;
            d10 = d17;
        }
        return dLog;
    }

    private static final long d(double d6, double d7, double d8, double d9, double d10, double d11, double d12) {
        double dG;
        double d13 = d10;
        if (d11 == 0.0d && d13 == 0.0d) {
            return 0L;
        }
        if (d11 < 0.0d) {
            d13 = -d13;
        }
        double d14 = d13;
        double dAbs = Math.abs(d11);
        if (d9 > 1.0d) {
            dG = e(d6, d8, dAbs, d14, d12);
        } else {
            dG = d9 < 1.0d ? g(d6, d7, dAbs, d14, d12) : c(d6, dAbs, d14, d12);
        }
        return (long) (dG * 1000.0d);
    }

    private static final double e(double d6, double d7, double d8, double d9, double d10) {
        double d11 = d10;
        double d12 = d6 - d7;
        double d13 = ((d6 * d8) - d9) / d12;
        double d14 = d8 - d13;
        double dLog = Math.log(Math.abs(d11 / d14)) / d6;
        double dLog2 = Math.log(Math.abs(d11 / d13)) / d7;
        if ((Double.doubleToRawLongBits(dLog) & Long.MAX_VALUE) < 9218868437227405312L) {
            if ((Double.doubleToRawLongBits(dLog2) & Long.MAX_VALUE) < 9218868437227405312L) {
                dLog = Math.max(dLog, dLog2);
            }
        } else {
            dLog = dLog2;
        }
        double d15 = d14 * d6;
        double dLog3 = Math.log(d15 / ((-d13) * d7)) / (d7 - d6);
        if (Double.isNaN(dLog3) || dLog3 <= 0.0d) {
            d11 = -d11;
        } else if (dLog3 <= 0.0d || (-f(d14, d6, dLog3, d13, d7)) >= d11) {
            dLog = Math.log((-((d13 * d7) * d7)) / (d15 * d6)) / d12;
        } else {
            if (d13 > 0.0d && d14 < 0.0d) {
                dLog = 0.0d;
            }
            d11 = -d11;
        }
        double d16 = d13 * d7;
        if (Math.abs((Math.exp(d6 * dLog) * d15) + (Math.exp(d7 * dLog) * d16)) < 1.0E-4d) {
            return dLog;
        }
        double dAbs = Double.MAX_VALUE;
        int i6 = 0;
        while (dAbs > 0.001d && i6 < 100) {
            i6++;
            double d17 = d6 * dLog;
            double d18 = d7 * dLog;
            double dExp = dLog - ((((Math.exp(d17) * d14) + (Math.exp(d18) * d13)) + d11) / ((Math.exp(d17) * d15) + (Math.exp(d18) * d16)));
            dAbs = Math.abs(dLog - dExp);
            dLog = dExp;
        }
        return dLog;
    }

    private static final double f(double d6, double d7, double d8, double d9, double d10) {
        return (d6 * Math.exp(d7 * d8)) + (d9 * Math.exp(d10 * d8));
    }

    private static final double g(double d6, double d7, double d8, double d9, double d10) {
        double d11 = (d9 - (d6 * d8)) / d7;
        return Math.log(d10 / Math.sqrt((d8 * d8) + (d11 * d11))) / d6;
    }
}
