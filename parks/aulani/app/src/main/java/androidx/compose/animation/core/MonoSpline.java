package androidx.compose.animation.core;

import kotlin.Metadata;

/* JADX INFO: compiled from: MonoSpline.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0011J \u0010\u0014\u001a\u00020\u00172\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u0011J\u0018\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0003H\u0002J \u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u0011J\u0018\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0011H\u0002R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u000e\u0010\u000e\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Landroidx/compose/animation/core/MonoSpline;", "", "time", "", "y", "", "periodicBias", "", "<init>", "([F[[FF)V", "timePoints", "values", "[[F", "tangents", "slopeTemp", "makeFloatArray", "a", "", "b", "(II)[[F", "getPos", "t", "j", "", "v", "Landroidx/compose/animation/core/AnimationVector;", "index", "getSlope", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MonoSpline {
    public static final int $stable = 8;
    private final float[] slopeTemp;
    private final float[][] tangents;
    private final float[] timePoints;
    private final float[][] values;

    static {
    }

    public MonoSpline(float[] r20, float[][] r21, float r22) {
        int r3 = r20.length;
        int r4 = 0;
        int r5 = r21[0].length;
        this.slopeTemp = new float[r5];
        int r6 = r3 - 1;
        float[][] r7 = makeFloatArray(r6, r5);
        float[][] r8 = makeFloatArray(r3, r5);
        int r9 = 0;
    L3:
        if (r9 >= r5) goto L13;
        int r10 = 0;
    L5:
        if (r10 >= r6) goto L11;
        int r11 = r10 + 1;
        float r12 = r20[r11] - r20[r10];
        float[] r13 = r7[r10];
        float r14 = (r21[r11][r9] - r21[r10][r9]) / r12;
        r13[r9] = r14;
        if (r10 != 0) goto L9;
        r8[r10][r9] = r14;
    L10:
        r10 = r11;
        goto L5
    L9:
        r8[r10][r9] = (r7[r10 - 1][r9] + r14) * 0.5f;
        goto L10
    L11:
        r8[r6][r9] = r7[r3 - 2][r9];
        r9 = r9 + 1;
        goto L3
    L13:
        if (Float.isNaN(r22) == true) goto L17;
        int r15 = 0;
    L15:
        if (r15 >= r5) goto L17;
        float[] r16 = r7[r3 - 2];
        float r17 = r16[r15] * (1 - r22);
        float[] r18 = r7[0];
        float r19 = r17 + (r18[r15] * r22);
        r18[r15] = r19;
        r16[r15] = r19;
        r8[r6][r15] = r19;
        r8[0][r15] = r19;
        r15 = r15 + 1;
    L17:
        int r23 = 0;
    L18:
        if (r23 >= r6) goto L29;
        int r24 = r4;
    L20:
        if (r24 >= r5) goto L28;
        float r110 = r7[r23][r24];
        if (r110 != 0.0f) goto L24;
        r8[r23][r24] = 0.0f;
        r8[r23 + 1][r24] = 0.0f;
        int r111 = r5;
    L27:
        r24 = r24 + 1;
        r5 = r111;
        goto L20
    L24:
        float r112 = r8[r23][r24] / r110;
        int r113 = r23 + 1;
        float r114 = r8[r113][r24] / r110;
        r111 = r5;
        float r25 = (float) Math.hypot(r112, r114);
        if (r25 <= 9.0d) goto L27;
        float r26 = 3.0f / r25;
        float[] r27 = r8[r23];
        float[] r115 = r7[r23];
        r27[r24] = (r112 * r26) * r115[r24];
        r8[r113][r24] = (r26 * r114) * r115[r24];
        goto L27
    L28:
        r23 = r23 + 1;
        r4 = 0;
        goto L18
    L29:
        this.timePoints = r20;
        this.values = r21;
        this.tangents = r8;
    }

    private final float[][] makeFloatArray(int r3, int r4) {
        float[][] r2 = new float[r3][];
        int r0 = 0;
    L3:
        if (r0 >= r3) goto L5;
        r2[r0] = new float[r4];
        r0 = r0 + 1;
        goto L3
    L5:
        return r2;
    }

    public final float getPos(float r17, int r18) {
        float[][] r2 = this.values;
        float[][] r3 = this.tangents;
        float[] r4 = this.timePoints;
        int r5 = r4.length;
        int r6 = 0;
        if (r17 > r4[0]) goto L5;
        int r7 = 0;
    L9:
        if (r7 == (-1)) goto L12;
        float r8 = r2[r7][r18];
        float r9 = r4[r7];
        return r8 + ((r17 - r9) * getSlope(r9, r18));
    L12:
        int r10 = r5 - 1;
    L13:
        if (r6 >= r10) goto L23;
        float[] r11 = this.timePoints;
        float r12 = r11[r6];
        if (r17 == r12) goto L17;
        int r13 = r6 + 1;
        float r14 = r11[r13];
        if (r17 < r14) goto L20;
        r6 = r13;
        goto L13
    L20:
        float r15 = r14 - r12;
        return MonoSplineKt.hermiteInterpolate(r15, (r17 - r12) / r15, r2[r6][r18], r2[r13][r18], r3[r6][r18], r3[r13][r18]);
    L17:
        return r2[r6][r18];
    L23:
        return 0.0f;
    L5:
        r7 = r5 - 1;
        if (r17 >= r4[r7]) goto L9;
        r7 = -1;
        goto L9
    }

    public static /* synthetic */ void getPos$default(MonoSpline r0, float r1, AnimationVector r2, int r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = 0;
    L5:
        r0.getPos(r1, r2, r3);
    }

    public final void getPos(float r17, AnimationVector r18, int r19) {
        float[] r2 = this.timePoints;
        int r3 = r2.length;
        int r5 = 0;
        int r4 = this.values[0].length;
        if (r17 > r2[0]) goto L5;
        int r6 = 0;
    L9:
        if (r6 == (-1)) goto L13;
        getSlope(r2[r6], this.slopeTemp);
    L11:
        if (r5 >= r4) goto L25;
        r18.set$animation_core(r5, this.values[r6][r5] + ((r17 - this.timePoints[r6]) * this.slopeTemp[r5]));
        r5 = r5 + 1;
        goto L11
    L25:
        return;
    L13:
        int r7 = r3 - 1;
        int r8 = r19;
    L14:
        if (r8 >= r7) goto L32;
        float[] r9 = this.timePoints;
        float r10 = r9[r8];
        if (r17 == r10) goto L17;
        int r11 = r8 + 1;
        float r12 = r9[r11];
        if (r17 < r12) goto L21;
        r8 = r11;
        goto L14
    L21:
        float r13 = r12 - r10;
        float r14 = (r17 - r10) / r13;
    L22:
        if (r5 >= r4) goto L33;
        float[][] r15 = this.values;
        float r16 = r15[r8][r5];
        float r110 = r15[r11][r5];
        float[][] r20 = this.tangents;
        r18.set$animation_core(r5, MonoSplineKt.hermiteInterpolate(r13, r14, r16, r110, r20[r8][r5], r20[r11][r5]));
        r5 = r5 + 1;
        goto L22
    L33:
        return;
    L17:
        if (r5 >= r4) goto L34;
        r18.set$animation_core(r5, this.values[r8][r5]);
        r5 = r5 + 1;
        goto L17
    L34:
        return;
    L32:
        return;
    L5:
        r6 = r3 - 1;
        if (r17 >= r2[r6]) goto L9;
        r6 = -1;
        goto L9
    }

    private final void getSlope(float r14, float[] r15) {
        int r1 = 0;
        int r0 = this.values[0].length;
        float[] r2 = this.timePoints;
        int r3 = r2.length;
        float r4 = r2[0];
        int r5 = r3 - 1;
        float r6 = r2[r5];
        if (r14 >= r4) goto L6;
        r14 = r4;
    L6:
        if (r14 > r6) goto L10;
        r6 = r14;
    L10:
        if (r15.length < r0) goto L20;
        int r16 = 0;
    L13:
        if (r16 >= r5) goto L24;
        float[] r7 = this.timePoints;
        int r8 = r16 + 1;
        float r9 = r7[r8];
        if (r6 <= r9) goto L16;
        r16 = r8;
        goto L13
    L16:
        float r10 = r7[r16];
        float r11 = r9 - r10;
        float r12 = (r6 - r10) / r11;
    L17:
        if (r1 >= r0) goto L25;
        float[][] r13 = this.values;
        float r17 = r13[r16][r1];
        float r18 = r13[r8][r1];
        float[][] r19 = this.tangents;
        r15[r1] = MonoSplineKt.hermiteDifferential(r11, r12, r17, r18, r19[r16][r1], r19[r8][r1]) / r11;
        r1 = r1 + 1;
        goto L17
    L25:
        return;
    L24:
        return;
    }

    public static /* synthetic */ void getSlope$default(MonoSpline r0, float r1, AnimationVector r2, int r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = 0;
    L5:
        r0.getSlope(r1, r2, r3);
    }

    public final void getSlope(float r17, AnimationVector r18, int r19) {
        float[] r2 = this.timePoints;
        float[][] r3 = this.values;
        float[][] r0 = this.tangents;
        int r4 = r2.length;
        int r5 = 0;
        int r6 = r3[0].length;
        if (r17 > r2[0]) goto L5;
        int r7 = 0;
    L9:
        if (r7 == (-1)) goto L15;
        float[] r1 = r0[r7];
        if (r1.length < r6) goto L23;
    L13:
        if (r5 >= r6) goto L28;
        r18.set$animation_core(r5, r1[r5]);
        r5 = r5 + 1;
        goto L13
    L28:
        return;
    L23:
        return;
    L15:
        int r8 = r4 - 1;
        int r9 = r19;
    L16:
        if (r9 >= r8) goto L29;
        int r10 = r9 + 1;
        float r11 = r2[r10];
        if (r17 <= r11) goto L19;
        r9 = r10;
        goto L16
    L19:
        float r12 = r2[r9];
        float r13 = r11 - r12;
        float r14 = (r17 - r12) / r13;
    L20:
        if (r5 >= r6) goto L30;
        r18.set$animation_core(r5, MonoSplineKt.hermiteDifferential(r13, r14, r3[r9][r5], r3[r10][r5], r0[r9][r5], r0[r10][r5]) / r13);
        r5 = r5 + 1;
        goto L20
    L30:
        return;
    L29:
        return;
    L5:
        r7 = r4 - 1;
        if (r17 >= r2[r7]) goto L9;
        r7 = -1;
        goto L9
    }

    private final float getSlope(float r13, int r14) {
        float[] r0 = this.timePoints;
        float[][] r1 = this.values;
        float[][] r12 = this.tangents;
        int r2 = r0.length;
        int r3 = 0;
        float r4 = r0[0];
        int r5 = r2 - 1;
        float r6 = r0[r5];
        if (r13 >= r4) goto L6;
        r13 = r4;
    L6:
        if (r13 > r6) goto L9;
        r6 = r13;
    L9:
        if (r3 >= r5) goto L15;
        int r15 = r3 + 1;
        float r7 = r0[r15];
        if (r6 <= r7) goto L12;
        r3 = r15;
        goto L9
    L12:
        float r8 = r1[r3][r14];
        float r9 = r1[r15][r14];
        float r10 = r12[r3][r14];
        float r11 = r12[r15][r14];
        float r16 = r0[r3];
        float r17 = r7 - r16;
        return MonoSplineKt.hermiteDifferential(r17, (r6 - r16) / r17, r8, r9, r10, r11) / r17;
    L15:
        return 0.0f;
    }
}
