package androidx.compose.animation.core;

import androidx.compose.ui.graphics.BezierKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: Easing.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u0003H\u0002J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0096\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Landroidx/compose/animation/core/CubicBezierEasing;", "Landroidx/compose/animation/core/Easing;", "a", "", "b", "c", "d", "<init>", "(FFFF)V", "min", "max", "transform", "fraction", "throwNoSolution", "", "equals", "", "other", "", "hashCode", "", "toString", "", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CubicBezierEasing implements Easing {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f10a;
    private final float b;
    private final float c;
    private final float d;
    private final float max;
    private final float min;

    static {
    }

    public CubicBezierEasing(float r7, float r8, float r9, float r10) {
        this.f10a = r7;
        this.b = r8;
        this.c = r9;
        this.d = r10;
        if (Float.isNaN(r7) == false) goto L5;
    L11:
        boolean r0 = false;
    L12:
        if (r0 == true) goto L14;
        PreconditionsKt.throwIllegalArgumentException("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: " + r7 + ", " + r8 + ", " + r9 + ", " + r10 + '.');
    L14:
        long r11 = BezierKt.computeCubicVerticalBounds(0.0f, r8, r10, 1.0f, new float[5], 0);
        this.min = Float.intBitsToFloat((int) (r11 >> 32));
        this.max = Float.intBitsToFloat((int) (r11 & 4294967295L));
        return;
    L5:
        if (Float.isNaN(r8) == true) goto L11;
        if (Float.isNaN(r9) == true) goto L11;
        if (Float.isNaN(r10) == true) goto L11;
        r0 = true;
        goto L12
    }

    @Override // androidx.compose.animation.core.Easing
    public float transform(float r6) {
        if (r6 > 0.0f) goto L5;
    L15:
        return r6;
    L5:
        if (r6 >= 1.0f) goto L15;
        float r2 = Math.max(r6, 1.1920929E-7f);
        float r0 = BezierKt.findFirstCubicRoot(0.0f - r2, this.f10a - r2, this.c - r2, 1.0f - r2);
        if (Float.isNaN(r0) == false) goto L9;
        throwNoSolution(r6);
    L9:
        r6 = BezierKt.evaluateCubic(this.b, this.d, r0);
        float r1 = this.min;
        float r5 = this.max;
        if (r6 >= r1) goto L13;
        r6 = r1;
    L13:
        if (r6 <= r5) goto L15;
        return r5;
    }

    private final void throwNoSolution(float r5) {
        throw new IllegalArgumentException("The cubic curve with parameters (" + this.f10a + ", " + this.b + ", " + this.c + ", " + this.d + ") has no solution at " + r5);
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof CubicBezierEasing) == false) goto L14;
        CubicBezierEasing r4 = (CubicBezierEasing) r3;
        if (this.f10a == r4.f10a) goto L7;
        return false;
    L7:
        if (this.b == r4.b) goto L9;
        return false;
    L9:
        if (this.c == r4.c) goto L11;
        return false;
    L11:
        if (this.d != r4.d) goto L19;
        return true;
    L19:
        return false;
    L14:
        return false;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.f10a) * 31) + Float.hashCode(this.b)) * 31) + Float.hashCode(this.c)) * 31) + Float.hashCode(this.d);
    }

    public String toString() {
        return "CubicBezierEasing(a=" + this.f10a + ", b=" + this.b + ", c=" + this.c + ", d=" + this.d + ')';
    }
}
