package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: SpringEstimation.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u001a0\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0007\u001a0\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\tH\u0007\u001a8\u0010\u0002\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\tH\u0007\u001a0\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\tH\u0002\u001a(\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\tH\u0002\u001a0\u0010\u0013\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\tH\u0002\u001a@\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\tH\u0002\u001a9\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u001a2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u001aH\u0082\b\u001a\r\u0010\u001c\u001a\u00020\u001d*\u00020\tH\u0082\b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"MAX_LONG_MILLIS", "", "estimateAnimationDurationMillis", "stiffness", "", "dampingRatio", "initialVelocity", "initialDisplacement", "delta", "", "springConstant", "dampingCoefficient", "mass", "estimateUnderDamped", "firstRootReal", "firstRootImaginary", "p0", "v0", "estimateCriticallyDamped", "estimateOverDamped", "secondRootReal", "estimateDurationInternal", "initialPosition", "iterateNewtonsMethod", "x", "fn", "Lkotlin/Function1;", "fnPrime", "isNotFinite", "", "animation-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SpringEstimationKt {
    private static final long MAX_LONG_MILLIS = 9223372036854L;

    public static final long estimateAnimationDurationMillis(float r10, float r11, float r12, float r13, float r14) {
        if (r11 != 0.0f) goto L7;
        return MAX_LONG_MILLIS;
    L7:
        return estimateAnimationDurationMillis(r10, r11, r12, r13, r14);
    }

    public static final long estimateAnimationDurationMillis(double r25, double r27, double r29, double r31, double r33) {
        double r0 = (2.0d * r27) * Math.sqrt(r25);
        double r2 = (r0 * r0) - (4.0d * r25);
        double r4 = 0.0d;
        if (r2 >= 0.0d) goto L5;
        double r7 = 0.0d;
    L6:
        if (r2 >= 0.0d) goto L8;
        r4 = Math.sqrt(Math.abs(r2));
    L8:
        double r1 = -r0;
        return estimateDurationInternal((r1 + r7) * 0.5d, r4 * 0.5d, (r1 - r7) * 0.5d, r27, r29, r31, r33);
    L5:
        r7 = Math.sqrt(r2);
        goto L6
    }

    public static final long estimateAnimationDurationMillis(double r20, double r22, double r24, double r26, double r28, double r30) {
        double r12 = r22 / (Math.sqrt(r20 * r24) * 2.0d);
        double r2 = (r22 * r22) - ((4.0d * r24) * r20);
        double r6 = 1.0d / (2.0d * r24);
        double r4 = 0.0d;
        if (r2 >= 0.0d) goto L5;
        double r9 = 0.0d;
    L6:
        if (r2 >= 0.0d) goto L8;
        r4 = Math.sqrt(Math.abs(r2));
    L8:
        double r0 = -r22;
        return estimateDurationInternal((r0 + r9) * r6, r4 * r6, (r0 - r9) * r6, r12, r26, r28, r30);
    L5:
        r9 = Math.sqrt(r2);
        goto L6
    }

    private static final double estimateUnderDamped(double r2, double r4, double r6, double r8, double r10) {
        double r9 = (r8 - (r2 * r6)) / r4;
        return Math.log(r10 / Math.sqrt((r6 * r6) + (r9 * r9))) / r2;
    }

    private static final double estimateCriticallyDamped(double r20, double r22, double r24, double r26) {
        double r0 = r26;
        double r2 = r20 * r22;
        double r4 = r24 - r2;
        double r6 = Math.log(Math.abs(r0 / r22)) / r20;
        double r8 = Math.log(Math.abs(r0 / r4));
        int r10 = 0;
        double r12 = r8;
        int r11 = 0;
    L4:
        if (r11 >= 6) goto L6;
        r12 = r8 - Math.log(Math.abs(r12 / r20));
        r11 = r11 + 1;
        goto L4
    L6:
        double r13 = r12 / r20;
        if ((Double.doubleToRawLongBits(r6) & Long.MAX_VALUE) >= 9218868437227405312L) goto L9;
        boolean r9 = true;
    L10:
        if (r9 == true) goto L13;
        r6 = r13;
    L19:
        double r14 = (-(r2 + r4)) / (r20 * r4);
        double r15 = r20 * r14;
        double r16 = (Math.exp(r15) * r22) + ((r4 * r14) * Math.exp(r15));
        if (Double.isNaN(r14) == false) goto L22;
    L34:
        r0 = -r0;
    L35:
        double r17 = Double.MAX_VALUE;
    L37:
        if (r17 <= 0.001d) goto L41;
        if (r10 >= 100) goto L41;
        r10 = r10 + 1;
        double r18 = r20 * r6;
        double r25 = r0;
        double r1 = r6 - ((((r22 + (r4 * r6)) * Math.exp(r18)) + r0) / ((((((double) 1) + r18) * r4) + r2) * Math.exp(r18)));
        r17 = Math.abs(r6 - r1);
        r6 = r1;
        r0 = r25;
    L41:
        return r6;
    L22:
        if (r14 <= 0.0d) goto L34;
        if (r14 > 0.0d) goto L27;
    L33:
        r6 = (-(2.0d / r20)) - (r22 / r4);
        goto L35
    L27:
        if ((-r16) >= r0) goto L33;
        if (r4 >= 0.0d) goto L34;
        if (r22 <= 0.0d) goto L34;
        r6 = 0.0d;
        goto L34
    L13:
        if ((Double.doubleToRawLongBits(r13) & Long.MAX_VALUE) >= 9218868437227405312L) goto L15;
        boolean r19 = true;
    L16:
        if (r19 == false) goto L19;
        r6 = Math.max(r6, r13);
        goto L19
    L15:
        r19 = false;
        goto L16
    L9:
        r9 = false;
        goto L10
    }

    private static final double estimateOverDamped(double r24, double r26, double r28, double r30, double r32) {
        double r0 = r32;
        double r4 = r24 - r26;
        double r12 = ((r24 * r28) - r30) / r4;
        double r6 = r28 - r12;
        double r2 = Math.log(Math.abs(r0 / r6)) / r24;
        double r8 = Math.log(Math.abs(r0 / r12)) / r26;
        boolean r11 = true;
        if ((Double.doubleToRawLongBits(r2) & Long.MAX_VALUE) >= 9218868437227405312L) goto L5;
        boolean r10 = true;
    L6:
        if (r10 == true) goto L9;
        r2 = r8;
    L15:
        double r16 = r6 * r24;
        double r13 = Math.log(r16 / ((-r12) * r26)) / (r26 - r24);
        if (Double.isNaN(r13) == false) goto L18;
    L30:
        r0 = -r0;
    L31:
        double r9 = r12 * r26;
        if (Math.abs((Math.exp(r24 * r2) * r16) + (Math.exp(r26 * r2) * r9)) >= 1.0E-4d) goto L34;
        return r2;
    L34:
        double r5 = Double.MAX_VALUE;
        int r14 = 0;
    L36:
        if (r5 <= 0.001d) goto L40;
        if (r14 >= 100) goto L40;
        r14 = r14 + 1;
        double r7 = r24 * r2;
        double r18 = r26 * r2;
        double r15 = r2 - ((((Math.exp(r7) * r6) + (Math.exp(r18) * r12)) + r0) / ((Math.exp(r7) * r16) + (Math.exp(r18) * r9)));
        r5 = Math.abs(r2 - r15);
        r2 = r15;
    L40:
        return r2;
    L18:
        if (r13 <= 0.0d) goto L30;
        if (r13 > 0.0d) goto L23;
    L29:
        r2 = Math.log((-((r12 * r26) * r26)) / (r16 * r24)) / r4;
        goto L31
    L23:
        if ((-estimateOverDamped$xInflection(r6, r24, r13, r12, r26)) >= r0) goto L29;
        if (r12 <= 0.0d) goto L30;
        if (r6 >= 0.0d) goto L30;
        r2 = 0.0d;
        goto L30
    L9:
        if ((Double.doubleToRawLongBits(r8) & Long.MAX_VALUE) < 9218868437227405312L) goto L12;
        r11 = false;
    L12:
        if (r11 == false) goto L15;
        r2 = Math.max(r2, r8);
        goto L15
    L5:
        r10 = false;
        goto L6
    }

    private static final double estimateOverDamped$xInflection(double r0, double r2, double r4, double r6, double r8) {
        return (r0 * Math.exp(r2 * r4)) + (r6 * Math.exp(r8 * r4));
    }

    private static final long estimateDurationInternal(double r12, double r14, double r16, double r18, double r20, double r22, double r24) {
        double r0 = r20;
        if (r22 == 0.0d) goto L5;
    L8:
        if (r22 >= 0.0d) goto L10;
        r0 = -r0;
    L10:
        double r8 = r0;
        double r6 = Math.abs(r22);
        if (r18 <= 1.0d) goto L14;
        double r13 = estimateOverDamped(r12, r16, r6, r8, r24);
    L18:
        return (long) (r13 * 1000.0d);
    L14:
        if (r18 >= 1.0d) goto L16;
        r13 = estimateUnderDamped(r12, r14, r6, r8, r24);
        goto L18
    L16:
        r13 = estimateCriticallyDamped(r12, r6, r8, r24);
        goto L18
    L5:
        if (r0 != 0.0d) goto L8;
        return 0;
    }

    private static final double iterateNewtonsMethod(double r2, Function1<? super Double, Double> r4, Function1<? super Double, Double> r5) {
        return r2 - (((Number) r4.invoke(Double.valueOf(r2))).doubleValue() / ((Number) r5.invoke(Double.valueOf(r2))).doubleValue());
    }

    private static final boolean isNotFinite(double r2) {
        if ((Double.doubleToRawLongBits(r2) & Long.MAX_VALUE) >= 9218868437227405312L) goto L5;
        boolean r3 = true;
    L7:
        return !r3;
    L5:
        r3 = false;
        goto L7
    }
}
