package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;

/* JADX INFO: compiled from: ArcSpline.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0015B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0005J\u0016\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0005R\u001c\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Landroidx/compose/animation/core/ArcSpline;", "", "arcModes", "", "timePoints", "", "y", "", "<init>", "([I[F[[F)V", "arcs", "Landroidx/compose/animation/core/ArcSpline$Arc;", "[[Landroidx/compose/animation/core/ArcSpline$Arc;", "isExtrapolate", "", "getPos", "", "time", "", "v", "getSlope", "Arc", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ArcSpline {
    public static final int $stable = 8;
    private final Arc[][] arcs;
    private final boolean isExtrapolate;

    /* JADX INFO: compiled from: ArcSpline.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001BA\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0005J\u0011\u0010%\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005H\u0082\bJ\t\u0010&\u001a\u00020\u0005H\u0086\bJ\t\u0010'\u001a\u00020\u0005H\u0086\bJ\u0006\u0010(\u001a\u00020\u0005J\u0006\u0010)\u001a\u00020\u0005J\u000e\u0010*\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005J\u000e\u0010+\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005J\u0010\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u0005H\u0002J-\u0010.\u001a\u00020#2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0000¢\u0006\u0002\b/R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u00020\u00058\u0000X\u0081\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u00020\u00058\u0000X\u0081\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u00020\u001b8\u0000X\u0081\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u00020\u00058\u0000X\u0081\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u00020\u00058\u0000X\u0081\u0004¢\u0006\u0002\n\u0000R\u0015\u0010\u001e\u001a\u00020\u00058À\u0002X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u000eR\u0015\u0010 \u001a\u00020\u00058À\u0002X\u0080\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u000e¨\u00060"}, d2 = {"Landroidx/compose/animation/core/ArcSpline$Arc;", "", "mode", "", "time1", "", "time2", "x1", "y1", "x2", "y2", "<init>", "(IFFFFFF)V", "getTime1", "()F", "getTime2", "arcDistance", "tmpSinAngle", "tmpCosAngle", "lut", "", "oneOverDeltaTime", "arcVelocity", "vertical", "ellipseA", "ellipseB", "isLinear", "", "ellipseCenterX", "ellipseCenterY", "linearDX", "getLinearDX$animation_core", "linearDY", "getLinearDY$animation_core", "setPoint", "", "time", "calcAngle", "calcX", "calcY", "calcDX", "calcDY", "getLinearX", "getLinearY", "lookup", "v", "buildTable", "buildTable$animation_core", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Arc {
        public static final int $stable = 8;
        private float arcDistance;
        private final float arcVelocity;
        public final float ellipseA;
        public final float ellipseB;
        public final float ellipseCenterX;
        public final float ellipseCenterY;
        public final boolean isLinear;
        private final float[] lut;
        private final float oneOverDeltaTime;
        private final float time1;
        private final float time2;
        private float tmpCosAngle;
        private float tmpSinAngle;
        private final float vertical;
        private final float x1;
        private final float x2;
        private final float y1;
        private final float y2;

        static {
        }

        public static final /* synthetic */ float access$getTmpCosAngle$p(Arc r0) {
            return r0.tmpCosAngle;
        }

        public static final /* synthetic */ float access$getTmpSinAngle$p(Arc r0) {
            return r0.tmpSinAngle;
        }

        public Arc(int r8, float r9, float r10, float r11, float r12, float r13, float r14) {
            this.time1 = r9;
            this.time2 = r10;
            this.x1 = r11;
            this.y1 = r12;
            this.x2 = r13;
            this.y2 = r14;
            float r0 = r13 - r11;
            float r1 = r14 - r12;
            boolean r2 = false;
            boolean r3 = true;
            if (r8 != 1) goto L5;
        L14:
            boolean r4 = true;
        L15:
            if (r4 == false) goto L17;
            float r5 = -1.0f;
        L18:
            this.vertical = r5;
            float r6 = 1 / (r10 - r9);
            this.oneOverDeltaTime = r6;
            this.lut = new float[101];
            if (r8 != 3) goto L21;
            r2 = true;
        L21:
            if (r2 == false) goto L23;
        L36:
            float r15 = (float) Math.hypot(r1, r0);
            this.arcDistance = r15;
            this.arcVelocity = r15 * r6;
            this.ellipseCenterX = r0 * r6;
            this.ellipseCenterY = r1 * r6;
            this.ellipseA = Float.NaN;
            this.ellipseB = Float.NaN;
        L37:
            this.isLinear = r3;
            return;
        L23:
            if (Math.abs(r0) < 0.001f) goto L36;
            if (Math.abs(r1) < 0.001f) goto L36;
            this.ellipseA = r0 * r5;
            this.ellipseB = r1 * (-r5);
            if (r4 == false) goto L30;
            float r16 = r13;
        L31:
            this.ellipseCenterX = r16;
            if (r4 == false) goto L34;
            float r17 = r12;
        L35:
            this.ellipseCenterY = r17;
            buildTable$animation_core(r11, r12, r13, r14);
            this.arcVelocity = this.arcDistance * r6;
            r3 = r2;
            goto L37
        L34:
            r17 = r14;
            goto L35
        L30:
            r16 = r11;
            goto L31
        L17:
            r5 = 1.0f;
            goto L18
        L5:
            if (r8 == 4) goto L13;
            if (r8 == 5) goto L10;
        L8:
            r4 = false;
            goto L15
        L10:
            if (r1 >= 0.0f) goto L8;
        L13:
            if (r1 <= 0.0f) goto L8;
            goto L8
        }

        public final float getTime1() {
            return this.time1;
        }

        public final float getTime2() {
            return this.time2;
        }

        public final float getLinearDX$animation_core() {
            return this.ellipseCenterX;
        }

        public final float getLinearDY$animation_core() {
            return this.ellipseCenterY;
        }

        private final float calcAngle(float r3) {
            if (this.vertical != (-1.0f)) goto L5;
            float r0 = this.time2 - r3;
        L7:
            return lookup(r0 * this.oneOverDeltaTime) * 1.5707964f;
        L5:
            r0 = r3 - this.time1;
            goto L7
        }

        public final float calcX() {
            return this.ellipseCenterX + (this.ellipseA * access$getTmpSinAngle$p(this));
        }

        public final float calcY() {
            return this.ellipseCenterY + (this.ellipseB * access$getTmpCosAngle$p(this));
        }

        public final float calcDX() {
            float r0 = this.ellipseA * this.tmpCosAngle;
            return (r0 * this.vertical) * (this.arcVelocity / ((float) Math.hypot(r0, (-this.ellipseB) * this.tmpSinAngle)));
        }

        public final float calcDY() {
            float r0 = this.ellipseA * this.tmpCosAngle;
            float r1 = (-this.ellipseB) * this.tmpSinAngle;
            return (r1 * this.vertical) * (this.arcVelocity / ((float) Math.hypot(r0, r1)));
        }

        public final float getLinearX(float r2) {
            float r3 = (r2 - this.time1) * this.oneOverDeltaTime;
            float r0 = this.x1;
            return r0 + (r3 * (this.x2 - r0));
        }

        public final float getLinearY(float r2) {
            float r3 = (r2 - this.time1) * this.oneOverDeltaTime;
            float r0 = this.y1;
            return r0 + (r3 * (this.y2 - r0));
        }

        private final float lookup(float r3) {
            if (r3 > 0.0f) goto L6;
            return 0.0f;
        L6:
            if (r3 < 1.0f) goto L8;
            return 1.0f;
        L8:
            float r4 = r3 * 100;
            int r0 = (int) r4;
            float r5 = r4 - r0;
            float[] r2 = this.lut;
            float r1 = r2[r0];
            return r1 + (r5 * (r2[r0 + 1] - r1));
        }

        public final void buildTable$animation_core(float r17, float r18, float r19, float r20) {
            float r1 = r19 - r17;
            float r2 = r18 - r20;
            float[] r3 = ArcSplineKt.access$getOurPercentCache$p();
            int r4 = r3.length - 1;
            float r10 = r4;
            float[] r11 = this.lut;
            if (1 > r4) goto L8;
            float r8 = r2;
            int r5 = 1;
            float r6 = 0.0f;
            float r7 = 0.0f;
        L5:
            float r110 = 0.0f;
            double r12 = (float) Math.toRadians((((double) r5) * 90.0d) / ((double) r4));
            float r14 = ((float) Math.sin(r12)) * r1;
            float r13 = ((float) Math.cos(r12)) * r2;
            float r15 = r10;
            r6 = r6 + ((float) Math.hypot(r14 - r7, r13 - r8));
            r3[r5] = r6;
            if (r5 == r4) goto L9;
            r5 = r5 + 1;
            r8 = r13;
            r10 = r15;
            r7 = r14;
        L9:
            this.arcDistance = r6;
            if (1 > r4) goto L15;
            int r0 = 1;
        L12:
            r3[r0] = r3[r0] / r6;
            if (r0 == r4) goto L15;
            r0 = r0 + 1;
        L15:
            int r9 = r11.length;
            int r16 = 0;
        L16:
            if (r16 >= r9) goto L26;
            float r21 = r16 / 100.0f;
            int r22 = ArraysKt.binarySearch$default(r3, r21, 0, 0, 6, null);
            if (r22 < 0) goto L22;
            r11[r16] = r22 / r15;
        L25:
            r16 = r16 + 1;
            goto L16
        L22:
            if (r22 != (-1)) goto L24;
            r11[r16] = r110;
            goto L25
        L24:
            int r23 = -r22;
            int r24 = r23 - 2;
            float r25 = r24;
            float r26 = r3[r24];
            r11[r16] = (r25 + ((r21 - r26) / (r3[r23 - 1] - r26))) / r15;
            goto L25
        L26:
            return;
        L8:
            r15 = r10;
            r110 = 0.0f;
            r6 = 0.0f;
            goto L9
        }

        public final void setPoint(float r5) {
            if (this.vertical != (-1.0f)) goto L5;
            float r0 = this.time2 - r5;
        L6:
            double r1 = lookup(r0 * this.oneOverDeltaTime) * 1.5707964f;
            this.tmpSinAngle = (float) Math.sin(r1);
            this.tmpCosAngle = (float) Math.cos(r1);
            return;
        L5:
            r0 = r5 - this.time1;
            goto L6
        }
    }

    static {
    }

    public ArcSpline(int[] r22, float[] r23, float[][] r24) {
        int r2 = 1;
        this.isExtrapolate = true;
        int r3 = r23.length - 1;
        Arc[][] r4 = new Arc[r3][];
        int r7 = 1;
        int r8 = 1;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L23;
        int r9 = r22[r6];
        int r10 = 3;
        if (r9 == 0) goto L18;
        if (r9 == r2) goto L16;
        if (r9 == 2) goto L15;
        if (r9 == 3) goto L14;
        r10 = 4;
        if (r9 == 4) goto L18;
        r10 = 5;
        if (r9 == 5) goto L18;
        int r13 = r8;
    L19:
        float[] r11 = r24[r6];
        int r12 = r6 + 1;
        float[] r14 = r24[r12];
        float r15 = r23[r6];
        float r16 = r23[r12];
        int r5 = (r11.length % 2) + (r11.length / 2);
        Arc[] r17 = new Arc[r5];
        int r18 = 0;
    L20:
        if (r18 >= r5) goto L22;
        int r19 = r18 * 2;
        int r110 = r18;
        int r111 = r19 + 1;
        r17[r110] = new Arc(r13, r15, r16, r11[r19], r11[r111], r14[r19], r14[r111]);
        r18 = r110 + 1;
        goto L20
    L22:
        r4[r6] = r17;
        r6 = r12;
        r8 = r13;
        r2 = 1;
        goto L3
    L14:
        if (r7 != r2) goto L16;
    L15:
        r7 = 2;
    L17:
        r13 = r7;
    L16:
        r7 = r2;
    L18:
        r13 = r10;
        goto L19
    L23:
        this.arcs = r4;
    }

    public final void getPos(float r12, float[] r13) {
        Arc[][] r0 = this.arcs;
        Arc[][] r1 = r0;
        int r2 = r1.length - 1;
        int r4 = 0;
        float r5 = r0[0][0].getTime1();
        float r6 = r0[r2][0].getTime2();
        int r7 = r13.length;
        if (this.isExtrapolate == true) goto L5;
        r12 = Math.min(Math.max(r12, r5), r6);
    L21:
        int r11 = r1.length;
        int r3 = 0;
        boolean r8 = false;
    L22:
        if (r3 >= r11) goto L46;
        int r9 = 0;
        int r10 = 0;
    L25:
        if (r9 >= (r7 - 1)) goto L34;
        Arc r14 = r0[r3][r10];
        if (r12 > r14.getTime2()) goto L33;
        if (r14.isLinear == false) goto L31;
        r13[r9] = r14.getLinearX(r12);
        r13[r9 + 1] = r14.getLinearY(r12);
    L32:
        r8 = true;
        goto L33
    L31:
        r14.setPoint(r12);
        r13[r9] = r14.ellipseCenterX + (r14.ellipseA * Arc.access$getTmpSinAngle$p(r14));
        r13[r9 + 1] = r14.ellipseCenterY + (r14.ellipseB * Arc.access$getTmpCosAngle$p(r14));
    L33:
        r9 = r9 + 2;
        r10 = r10 + 1;
        goto L25
    L34:
        if (r8 == true) goto L37;
        r3 = r3 + 1;
        goto L22
    L37:
        return;
    L46:
        return;
    L5:
        if (r12 < r5) goto L9;
        if (r12 <= r6) goto L21;
    L9:
        if (r12 <= r6) goto L11;
        r5 = r6;
    L12:
        float r15 = r12 - r5;
        int r16 = 0;
    L14:
        if (r4 >= (r7 - 1)) goto L47;
        Arc r17 = r0[r2][r16];
        if (r17.isLinear == false) goto L18;
        r13[r4] = r17.getLinearX(r5) + (r17.ellipseCenterX * r15);
        r13[r4 + 1] = r17.getLinearY(r5) + (r17.ellipseCenterY * r15);
    L19:
        r4 = r4 + 2;
        r16 = r16 + 1;
        goto L14
    L18:
        r17.setPoint(r5);
        r13[r4] = (r17.ellipseCenterX + (r17.ellipseA * Arc.access$getTmpSinAngle$p(r17))) + (r17.calcDX() * r15);
        r13[r4 + 1] = (r17.ellipseCenterY + (r17.ellipseB * Arc.access$getTmpCosAngle$p(r17))) + (r17.calcDY() * r15);
        goto L19
    L47:
        return;
    L11:
        r2 = 0;
        goto L12
    }

    public final void getSlope(float r11, float[] r12) {
        Arc[][] r10 = this.arcs;
        float r1 = r10[0][0].getTime1();
        Arc[][] r2 = r10;
        float r3 = r10[r2.length - 1][0].getTime2();
        if (r11 >= r1) goto L6;
        r11 = r1;
    L6:
        if (r11 > r3) goto L9;
        r3 = r11;
    L9:
        int r13 = r12.length;
        int r4 = r2.length;
        int r5 = 0;
        boolean r6 = false;
    L10:
        if (r5 >= r4) goto L25;
        int r7 = 0;
        int r8 = 0;
    L13:
        if (r7 >= (r13 - 1)) goto L22;
        Arc r9 = r10[r5][r8];
        if (r3 > r9.getTime2()) goto L21;
        if (r9.isLinear == false) goto L19;
        r12[r7] = r9.ellipseCenterX;
        r12[r7 + 1] = r9.ellipseCenterY;
    L20:
        r6 = true;
        goto L21
    L19:
        r9.setPoint(r3);
        r12[r7] = r9.calcDX();
        r12[r7 + 1] = r9.calcDY();
    L21:
        r7 = r7 + 2;
        r8 = r8 + 1;
        goto L13
    L22:
        if (r6 == true) goto L31;
        r5 = r5 + 1;
        goto L10
    L31:
        return;
    }
}
